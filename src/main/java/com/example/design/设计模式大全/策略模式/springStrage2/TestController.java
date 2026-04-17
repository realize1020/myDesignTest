package com.example.design.设计模式大全.策略模式.springStrage2;

import com.baomidou.mybatisplus.extension.api.R;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


@RestController
@AllArgsConstructor
public class TestController {

    // 注入策略工厂
    private final QuesHandleStrategyFactory strategyFactory;


    @PutMapping("/ques/deal")
    public ResponseEntity<String> quesDeal(@RequestParam("dealType") String dealType) {
        EamCQuesNotice notice = buildNotice();
        // 策略模式执行
        QuesHandleStrategy handler = strategyFactory.getHandler(dealType);
        String nextStatus = handler.handle(notice);
        return ResponseEntity.ok(nextStatus);
    }

    private EamCQuesNotice buildNotice() {
        EamCQuesNotice notice = new EamCQuesNotice();
        notice.setFid(1L);
        notice.setFquesCode("Q20240701001");
        notice.setFquesDescr("设备异常");
        notice.setFpartName("电机");
        notice.setFquesStatus("NEW");
        notice.setFquesLevel("HIGH");
        notice.setFsourceFunFlag("CHECK_MODULE");
        return notice;
    }
}
