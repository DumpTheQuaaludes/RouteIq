package com.revature.routing.listener;

import com.revature.routing.model.CallEvent;
import org.springframework.jms.annotation.JmsListener;
import org.springframework.stereotype.Component;

@Component
public class CallEventListener
{
    @JmsListener(destination = "call.inbound.queue")
    public void handleCallEvent(CallEvent event)
    {
        System.out.println("Received call event"+ event);
    }

}
