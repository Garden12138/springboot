package com.garden.core.activiti.job;

import com.garden.SpringbootApplication;
import lombok.extern.slf4j.Slf4j;
import org.activiti.engine.ProcessEngine;
import org.activiti.engine.RepositoryService;
import org.activiti.engine.RuntimeService;
import org.activiti.engine.TaskService;
import org.activiti.engine.repository.Deployment;
import org.activiti.engine.runtime.ProcessInstance;
import org.activiti.engine.task.Task;
import org.activiti.engine.task.TaskQuery;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import javax.annotation.Resource;
import java.util.List;

/**
 * 部署工作流任务类
 * Created by Garden on 2019/11/11.
 */
@RunWith(SpringRunner.class)
@SpringBootTest(classes = SpringbootApplication.class)
@Slf4j
public class TestJob {

    @Resource(name = "activitiProcessEngine")
    private ProcessEngine processEngine;


    /**
     * 部署工作流
     */
    @Test
    public void deploy() {

        //获取仓库服务，管理流程定义
        RepositoryService repositoryService = processEngine.getRepositoryService();
        //创建一个部署的构建器
        Deployment deploy = repositoryService.createDeployment()
                //从类路径中添加资源,一次只能添加一个资源
                .addClasspathResource("processes/leaveBill.bpmn")
                //设置部署的名称
                .name("请假申请单流程")
                //设置部署的类别
                .category("办公类别")
                .deploy();
        log.info("部署的id={}",deploy.getId());
        log.info("部署的名称={}",deploy.getName());
    }


    /**
     * 发起流程
     */
    @Test
    public void startProcess(){
        //指定执行我们刚才部署的工作流程
        String processDefiKey="leaveBill";
        //取运行时服务
        RuntimeService runtimeService = processEngine.getRuntimeService();
        //取得流程实例
        //通过流程定义的key 来执行流程
        ProcessInstance pi = runtimeService.startProcessInstanceByKey(processDefiKey);
        //流程实例id
        log.info("流程实例id={}",pi.getId());
        //输出流程定义的id
        log.info("流程定义id={}",pi.getProcessDefinitionId());
    }

    /**
     * 查询任务
     */
    @Test
    public void queryTask(){
        //任务的办理人
        String assignee="OP.17714";
        //取得任务服务
        TaskService taskService = processEngine.getTaskService();
        //创建一个任务查询对象
        TaskQuery taskQuery = taskService.createTaskQuery();
        //办理人的任务列表,指定办理人
        List<Task> list = taskQuery.taskAssignee(assignee)
                .list();
        //遍历任务列表
        if(list!=null&&list.size()>0){
            for(Task task:list){
                System.out.println("任务的办理人："+task.getAssignee());
                System.out.println("任务的id："+task.getId());
                System.out.println("任务的名称："+task.getName());
            }
        }
    }


    /**
     * 完成任务
     */
    @Test
    public void compileTask(){
        String taskId="304";
        //taskId：任务id
        processEngine.getTaskService().complete(taskId);
        System.out.println("当前任务执行完毕");
    }


}
