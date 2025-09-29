package com.tulingxueyuan.order.controller;

import com.tulingxueyuan.order.feignService.StockFeignService;
import com.tulingxueyuan.order.pojo.Order;
import com.tulingxueyuan.order.service.OrderService;
import com.tulingxueyuan.order.task.DemoPrintTask;
import com.alibaba.schedulerx.worker.processor.ProcessResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


@RefreshScope
@RestController
@RequestMapping("/order")
public class OrderController {

    @Autowired
    private StockFeignService stockFeignService;

    @Autowired
    private OrderService orderService;

    @Value("${author:unknown}")
    private String author;

    // ====== SchedulerX Demo 任务（你之前加的）======
    @Autowired
    private DemoPrintTask demoPrintTask;

    /**
     * 最小化验证：手动触发一次 DemoPrintTask 的 process。
     * 注意：真正由 SchedulerX 调度时会传入 JobContext，这里为了最小验证，直接传 null 。
     *
     * curl "http://192.168.44.1:8010/order/job/run?params=testParam"
     */
    @GetMapping("/job/run")
    public String runJob(@RequestParam(required = false) String params) throws Exception {
        // 真实调度时 SchedulerX 会构造 JobContext 并注入；这里最小验证直接传 null
        ProcessResult result = demoPrintTask.process(null);
        return "Schedulex demo task executed";
    }


    @RequestMapping("/add")
    public String add() {
        Order order = new Order();
        order.setProductId(9);
        order.setStatus(0);
        order.setTotalAmount(100);

        orderService.create(order);
        return "下单成功";
    }

    /**
     * 简单的测试接口
     * curl -i "http://192.168.44.1:8010/order/test"
     */
    @RequestMapping("/test")
    public String test() throws InterruptedException {
        Thread.sleep(1000);
        return "下单成功";
    }
}