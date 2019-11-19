package com.garden.core.activiti.service.impl;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.garden.core.activiti.common.Constants;
import com.garden.core.activiti.dto.ModelDto;
import com.garden.core.activiti.service.ActModelService;
import lombok.extern.slf4j.Slf4j;
import org.activiti.bpmn.converter.BpmnXMLConverter;
import org.activiti.bpmn.converter.util.InputStreamProvider;
import org.activiti.bpmn.model.BpmnModel;
import org.activiti.engine.RepositoryService;
import org.activiti.engine.impl.util.io.InputStreamSource;
import org.activiti.engine.repository.Deployment;
import org.activiti.engine.repository.Model;
import org.activiti.engine.repository.ProcessDefinition;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.util.List;

/**
 * Created by Garden on 2019/11/15.
 */
@Slf4j
@Service
public class ActModelServiceImpl implements ActModelService{

    @Autowired
    protected RepositoryService repositoryService;
    @Autowired
    private ObjectMapper objectMapper;


    @Override
    public String addModel(ModelDto modelDto) throws UnsupportedEncodingException {
        //保存模型
        //新建一个空模型
        Model model = repositoryService.newModel();
        //封装模型metaInfo信息
        ObjectNode metaInfo = objectMapper.createObjectNode();
        metaInfo.put(Constants.MODEL_DATA_JSON_MODEL_NAME, modelDto.getName());
        metaInfo.put(Constants.MODEL_DATA_JSON_MODEL_DESCRIPTION, modelDto.getDescription());
        metaInfo.put(Constants.MODEL_DATA_JSON_MODEL_REVISION, model.getVersion());
        //设置模型信息[预留多租户字段]
        model.setKey(modelDto.getKey());
        model.setName(modelDto.getName());
        model.setMetaInfo(metaInfo.toString());
        model.setCategory(modelDto.getCategory());
        repositoryService.saveModel(model);
        //保存模型资源
        ObjectNode editorNode = objectMapper.createObjectNode();
        editorNode.put("id", "canvas");
        editorNode.put("resourceId", "canvas");
        ObjectNode stencilset = objectMapper.createObjectNode();
        stencilset.put("namespace", "http://b3mn.org/stencilset/bpmn2.0#");
        editorNode.set("stencilset", stencilset);
        repositoryService.addModelEditorSource(model.getId(), editorNode.toString().getBytes("utf-8"));
        return model.getId();
    }


    @Override
    public String deployById(String id) {
        try {
            Model model = repositoryService.getModel(id);
            //XML文档转化为BpmnModel
            byte[] modelEditorSourceBytes = repositoryService.getModelEditorSource(model.getId());
            InputStream modelEditorSourceIn = new ByteArrayInputStream(modelEditorSourceBytes);
            InputStreamProvider inputStreamProvider  = new InputStreamSource(modelEditorSourceIn);
            BpmnXMLConverter xmlConverter = new BpmnXMLConverter();
            BpmnModel bpmnModel = xmlConverter.convertToBpmnModel(inputStreamProvider, true, false, "UTF-8");
            //BpmnModel转XML流程文档
            byte[] bpmnBytes = xmlConverter.convertToXML(bpmnModel);

            String processName = model.getName();
            if (!StringUtils.endsWith(processName, ".bpmn20.xml")){
                processName += ".bpmn20.xml";
            }
            //部署模型，产生部署记录以及流程定义记录
            ByteArrayInputStream in = new ByteArrayInputStream(bpmnBytes);
            Deployment deployment = repositoryService.createDeployment().name(model.getName()).addInputStream(processName, in).deploy();
            //查询部署结果
            List<ProcessDefinition> list = repositoryService.createProcessDefinitionQuery().deploymentId(deployment.getId()).list();
            System.err.println("部署id：" + deployment.getId());
            System.err.println("部署结果：" + list);
            if (list.size() == 0){
                throw new Exception("部署失败，没有流程");
            }
        } catch (Exception e) {
              //直接throw异常 不进行try-catch
//            throw new Exception("模型图不正确，请检查");
        }
        return repositoryService.createDeployment().deploy().getId();
    }

}
