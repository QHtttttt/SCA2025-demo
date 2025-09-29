package com.tulingxueyuan.order.task;

import com.alibaba.schedulerx.worker.domain.JobContext;
import com.alibaba.schedulerx.worker.processor.JavaProcessor;
import com.alibaba.schedulerx.worker.processor.ProcessResult;
import org.springframework.stereotype.Component;

@Component
public class DemoPrintTask extends JavaProcessor {
    @Override
    public ProcessResult process(JobContext context) throws Exception {
        String params = (context != null) ? context.getJobParameters() : "No parameters (null context)";
        System.out.println(">>> SchedulerX Demo Task Running! 参数: " + params);
        return new ProcessResult(true, "OK");
    }
}
