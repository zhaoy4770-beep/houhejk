package com.ruoyi.dec.service;

import com.ruoyi.dec.domain.DecPrescriptionDetail;
import com.ruoyi.dec.domain.bo.DecPrescriptionDetailBo;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import java.util.Map;

/**
 * sse
 * @author
 */
public interface ISseService {
    SseEmitter subscribe();

    void sendNotification(DecPrescriptionDetail detail);

    void sendMessageCrudDay();

    void sendMessageCrudWeek();

    void sendMessageCrudMonth();

    void sendMessageCrudYear();

    void sendDrugRepercussion(DecPrescriptionDetail detail, String type);

    void sendNotificationLater(DecPrescriptionDetail update);

    void sendRefundMessageCrudDay();

    void sendRefundMessageCrudMonth();

    void sendRefundMessageCrudWeek();

    void sendRefundMessageCrudYear();
}
