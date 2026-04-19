package com.ruoyi.web;

import com.ruoyi.common.constant.HttpStatus;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.system.service.ICompanyService;
import com.ruoyi.system.service.impl.CompanyServiceImpl;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultHandlers;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

@RunWith(SpringRunner.class)
@SpringBootTest
public class CompanyviewControllerTest {
    @Autowired
    private CompanyviewController companyviewController;
    @Autowired
    private ICompanyService companyService;
    private Logger logger = LoggerFactory.getLogger(CompanyviewControllerTest.class);
    //创建MockMvc对象
    private MockMvc mockMvc;
    // Before 就是每次运行测试类之前就会执行下边的函数
    @Before
    public void setup(){
        logger.info("start Companyviewcontroller unittest...");
        //给MockMvc对象实例化
        mockMvc = MockMvcBuilders.standaloneSetup(companyviewController).build();

    }

    @Test
    public void testcompanysignup() throws Exception {
        //完整填写注册表单
        mockMvc.perform(MockMvcRequestBuilders.get("/companysignup")
                .accept(MediaType.APPLICATION_JSON_VALUE)
                .param("companyname","公司注册单元测试公司名称")
                .param("USCC","公司注册单元测试USCC")
                .param("BRN","公司注册单元测试BRN")
                .param("operationstatus","公司注册单元测试状态")
                .param("Comptype","公司注册单元测试")
                .param("busscope","公司注册单元测试")
                .param("indsector","公司注册单元测试")
                .param("Legalrep","公司注册单元测试")
                .param("registercap","公司注册单元测试")
                .param("estabdate","公司注册单元测试")
                .param("operatperiod","公司注册单元测试")
                .param("registerauth","公司注册单元测试")
                .param("registeraddr","公司注册单元测试"))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.content().json("{\"code\":200,\"msg\":\"操作成功\"}"))
                .andDo(MockMvcResultHandlers.print());

    }
    @Test
    public void testupdatecompanydetail() throws Exception{
        //完整修改表单
        mockMvc.perform(MockMvcRequestBuilders.get("/companysignup")
                        .accept(MediaType.APPLICATION_JSON_VALUE)
                        .param("companyname","公司修改单元测试公司名称")
                        .param("USCC","公司修改单元测试USCC")
                        .param("BRN","公司修改单元测试BRN")
                        .param("operationstatus","公司修改单元测试状态")
                        .param("Comptype","公司修改单元测试")
                        .param("busscope","公司修改单元测试")
                        .param("indsector","公司修改单元测试")
                        .param("Legalrep","公司修改单元测试")
                        .param("registercap","公司修改单元测试")
                        .param("estabdate","公司修改单元测试")
                        .param("operatperiod","公司修改单元测试")
                        .param("registerauth","公司修改单元测试")
                        .param("registeraddr","公司修改单元测试"))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.content().json("{\"code\":200,\"msg\":\"操作成功\"}"))
                .andDo(MockMvcResultHandlers.print());


    }
}
