package com.ilive.train.mq;

import org.springframework.cloud.stream.annotation.Input;
import org.springframework.cloud.stream.annotation.Output;
import org.springframework.messaging.MessageChannel;

public interface MqBindings {

    String STATUSCHANGE_IN_0 = "statusChange-in-0";

    @Input(STATUSCHANGE_IN_0)
    MessageChannel statusChange();

}
