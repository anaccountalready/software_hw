package com.ruoyi.web;


import com.ruoyi.common.core.domain.AjaxResult;
import org.junit.Test;
import org.junit.Before;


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



//@RunWith(SpringJUnit4ClassRunner.class)
@RunWith(SpringRunner.class)
@SpringBootTest
public class MyloginViewControllerTest {

    @Autowired
    //需要先这个，是用在42行给MockMvc对象实例化
    private MyloginViewController myloginViewController;
    //日志
    private Logger logger =  LoggerFactory.getLogger(MyloginViewControllerTest.class);

    //创建MockMvc对象
    private MockMvc mockMvc;
    // Before 就是每次运行测试类之前就会执行下边的函数
    @Before
    public void setup(){
        logger.info("start myloginviewcontroller unittest...");
        //给MockMvc对象实例化
        mockMvc = MockMvcBuilders.standaloneSetup(myloginViewController).build();
    }
    @Test
    public void testMylogin() throws Exception {
        //未进行注册的

        mockMvc.perform(MockMvcRequestBuilders.get("/mylogin")
                //设置返回类型
                .accept(MediaType.APPLICATION_JSON_VALUE)
                // 添加请求参数
                .param("loginphone","111")
                .param("loginpwd","1")
                .param("loginrule","hrlogin"))
                //ResultActions.andExpect添加执行完成后的断言
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.content().json("{\"code\":1,\"msg\":\"请进行注册\"}"))
                //添加一个结果处理器，表示要对结果做点什么事情，下面是将测试结果打印出来
                .andDo(MockMvcResultHandlers.print()
        );
        //没有选择身份的
        mockMvc.perform(MockMvcRequestBuilders.get("/mylogin")
                        //设置返回类型
                        .accept(MediaType.APPLICATION_JSON_VALUE)
                        // 添加请求参数
                        .param("loginphone","111")
                        .param("loginpwd","1")
                        .param("loginrule",""))
                //ResultActions.andExpect添加执行完成后的断言
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.content().json("{\"code\":1,\"msg\":\"登录出现了非HR和seeker用户\"}"))
                //添加一个结果处理器，表示要对结果做点什么事情，下面是将测试结果打印出来
                .andDo(MockMvcResultHandlers.print()
                );
        //密码错误的
        mockMvc.perform(MockMvcRequestBuilders.get("/mylogin")
                        //设置返回类型
                        .accept(MediaType.APPLICATION_JSON_VALUE)
                        // 添加请求参数
                        .param("loginphone","1")
                        .param("loginpwd","123")
                        .param("loginrule","hrlogin"))
                //ResultActions.andExpect添加执行完成后的断言
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.content().json("{\"code\":1,\"msg\":\"密码错误\"}"))
                //添加一个结果处理器，表示要对结果做点什么事情，下面是将测试结果打印出来
                .andDo(MockMvcResultHandlers.print()
                );
        //正常登录
        mockMvc.perform(MockMvcRequestBuilders.get("/mylogin")
                        //设置返回类型
                        .accept(MediaType.APPLICATION_JSON_VALUE)
                        // 添加请求参数
                        .param("loginphone","1")
                        .param("loginpwd","1")
                        .param("loginrule","hrlogin"))
                //ResultActions.andExpect添加执行完成后的断言
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.content().json("{\"code\":200,\"msg\":\"eyJhbGciOiJIUzUxMiJ9.eyJyb2xlaWQiOjEsImxvZ2lucm9sZSI6ImhybG9naW4ifQ.fEZDkD-D77Fgd8LZJFLF1DCzjA2_SksRqqTgJKPNeVyRtzBbUmsODI3qFzo2reOHIcIZCHw9AYuZMC43AOk_TQ\"}"))
                //添加一个结果处理器，表示要对结果做点什么事情，下面是将测试结果打印出来
                .andDo(MockMvcResultHandlers.print()
                );
    }
    //返回当前登录用户的角色和id
    //("/mycheckloginuser")
    @Test
    public void testmycheckloginuser() throws Exception {
        //没有登录用户
        mockMvc.perform(MockMvcRequestBuilders.get("/mycheckloginuser")
                        //设置返回类型
                        .accept(MediaType.APPLICATION_JSON_VALUE)
                        // 添加请求参数
                        .param("token","notoken"))
                //ResultActions.andExpect添加执行完成后的断言
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.content().json("{\"code\":1,\"msg\":\"请先进行登录\"}"))
                //添加一个结果处理器，表示要对结果做点什么事情，下面是将测试结果打印出来
                .andDo(MockMvcResultHandlers.print()
                );
        //有登录用户
        mockMvc.perform(MockMvcRequestBuilders.get("/mycheckloginuser")
                        //设置返回类型
                        .accept(MediaType.APPLICATION_JSON_VALUE)
                        // 添加请求参数
                        .param("token","eyJhbGciOiJIUzUxMiJ9.eyJyb2xlaWQiOjEsImxvZ2lucm9sZSI6ImhybG9naW4ifQ.fEZDkD-D77Fgd8LZJFLF1DCzjA2_SksRqqTgJKPNeVyRtzBbUmsODI3qFzo2reOHIcIZCHw9AYuZMC43AOk_TQ"))
                //ResultActions.andExpect添加执行完成后的断言
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.content().json("{\"code\":200,\"msg\":\"hrlogin\",\"data\":1}"))
                //添加一个结果处理器，表示要对结果做点什么事情，下面是将测试结果打印出来
                .andDo(MockMvcResultHandlers.print()
                );


    }
    //返回当前登录用户姓名
    @Test
    public void mylogingetusername() throws Exception {
        //有登录用户
        mockMvc.perform(MockMvcRequestBuilders.get("/mylogingetusername")
                        //设置返回类型
                        .accept(MediaType.APPLICATION_JSON_VALUE)
                        // 添加请求参数
                        .param("token","eyJhbGciOiJIUzUxMiJ9.eyJyb2xlaWQiOjEsImxvZ2lucm9sZSI6ImVtcGxveWVlbG9naW4ifQ.PIEd5-axEyIIs8WkNI-SoaErjcEgVrcvkAsVDBlqpAw4CgZ6uclEkkB8qQIMfyW4Uzcukh-Wk_lR0131FuTmqw"))
                //ResultActions.andExpect添加执行完成后的断言
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.content().json("{\"code\":200,\"msg\":\"1\",\"data\":\"seekerlogin\"}"))
                //添加一个结果处理器，表示要对结果做点什么事情，下面是将测试结果打印出来
                .andDo(MockMvcResultHandlers.print()
                );
    }
}
