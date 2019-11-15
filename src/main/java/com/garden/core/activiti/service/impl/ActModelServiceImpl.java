package com.garden.core.activiti.service.impl;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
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
    public void deployById(String id) {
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
            if (list.size() == 0){
                throw new Exception("部署失败，没有流程");
            }
        } catch (Exception e) {
              //直接throw异常 不进行try-catch
//            throw new Exception("模型图不正确，请检查");
        }
    }

}
