package mptc.khay.notification;

import lombok.RequiredArgsConstructor;
import org.apache.rocketmq.spring.annotation.RocketMQMessageListener;
import org.apache.rocketmq.spring.core.RocketMQListener;
import org.apache.rocketmq.spring.core.RocketMQTemplate;
import org.springframework.stereotype.Component;
import static java.lang.IO.*;

@Component
@RequiredArgsConstructor
@RocketMQMessageListener(
        topic = "order-event-topic",
        consumerGroup = "${spring.application.name}"
)
public class OrderEventConsumer implements RocketMQListener<String> {

    private final RocketMQTemplate rocketMQTemplate;

    @Override
    public void onMessage(String payload) {
        print("Order event received");
        print("Order event payload:" + payload);
        rocketMQTemplate.convertAndSend("first-topic", payload);
    }

}
