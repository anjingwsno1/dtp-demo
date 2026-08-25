package com.anjingwsno1.dtpdemo.controller;

import lombok.extern.slf4j.Slf4j;
import org.dromara.dynamictp.core.DtpRegistry;
import org.dromara.dynamictp.core.executor.DtpExecutor;
import org.dromara.dynamictp.core.support.task.runnable.NamedRunnable;
import org.slf4j.MDC;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.UUID;
import java.util.concurrent.ThreadPoolExecutor;

@Slf4j
@RestController
public class TestController {
    @Resource
    private ThreadPoolExecutor dtpExecutor1;

    @GetMapping("/dtp-nacos-cloud-example/test")
    public String test() throws InterruptedException {
        task();
        return "success";
    }

    public void task() throws InterruptedException {
        MDC.put("traceId", UUID.randomUUID().toString());
        DtpExecutor dtpExecutor2 = DtpRegistry.getDtpExecutor("dtpExecutor2");
        for (int i = 0; i < 10 ; i++) {
            Thread.sleep(100);
            dtpExecutor1.execute(() -> {
                log.info("I am dynamic-tp-test-1 task,mdc: {}",MDC.get("traceId"));
            });
            dtpExecutor2.execute(NamedRunnable.of(() -> {
                try{
                    Thread.sleep(100);
                }catch (InterruptedException e){
                    e.printStackTrace();
                }
                log.info("I am dynamic-tp-test-2 task,mdc: {}",MDC.get("traceId"));
            },"task-"+i));
        }
    }
}
