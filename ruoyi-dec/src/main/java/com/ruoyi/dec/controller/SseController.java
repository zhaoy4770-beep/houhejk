package com.ruoyi.dec.controller;

import com.ruoyi.dec.domain.DecPrescriptionDetail;
import com.ruoyi.dec.service.ISseService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import java.util.Map;

@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/sse")
public class SseController {

    private final ISseService iSseService;

    @GetMapping(path = "/subscribe", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public SseEmitter subscribe() {
        return iSseService.subscribe();
    }

    public void sendNotification(DecPrescriptionDetail detail) {
        iSseService.sendNotification(detail);
    }

    @GetMapping(path = "/sendDay")
    public void sendMessageCrudDay() {
        iSseService.sendMessageCrudDay();
    }

    @GetMapping(path = "/sendRefundDay")
    public void sendRefundMessageCrudDay() {
        iSseService.sendRefundMessageCrudDay();
    }


    @GetMapping(path = "/sendWeek")
    public void sendMessageCrudWeek() {
        iSseService.sendMessageCrudWeek();
    }

    @GetMapping(path = "/sendRefundWeek")
    public void sendRefundMessageCrudWeek() {
        iSseService.sendRefundMessageCrudWeek();
    }

    @GetMapping(path = "/sendMonth")
    public void sendMessageCrudMonth() {
        iSseService.sendMessageCrudMonth();
    }

    @GetMapping(path = "/sendRefundMonth")
    public void sendRefundMessageCrudMonth() {
        iSseService.sendRefundMessageCrudMonth();
    }

    @GetMapping(path = "/sendYear")
    public void sendMessageCrudYear() {
        iSseService.sendMessageCrudYear();
    }

    @GetMapping(path = "/sendRefundYear")
    public void sendRefundMessageCrudYear() {
        iSseService.sendRefundMessageCrudYear();
    }
}
