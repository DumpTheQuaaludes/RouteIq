package com.revature.routing.listener;

import com.revature.routing.model.CallEvent;
import com.revature.routing.service.RoutingService;
import org.springframework.jms.annotation.JmsListener;
import org.springframework.stereotype.Component;

@Component
public class CallEventListener
{
    private final RoutingService routingService;

    public CallEventListener(RoutingService routingService)
    {
        this.routingService = routingService;
    }

    @JmsListener(destination = "call.inbound.queue")
    public void handleCallEvent(CallEvent event)
    {
        routingService.routeCall(event);
    }

}
