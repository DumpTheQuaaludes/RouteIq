package com.revature.routing.service;

import com.revature.routing.entity.InboundCall;
import com.revature.routing.model.CallEvent;
import com.revature.routing.repository.InboundCallRepository;
import org.springframework.stereotype.Service;

@Service
public class RoutingService
{
    private final InboundCallRepository inboundCallRepository;

    public RoutingService(InboundCallRepository inboundCallRepository)
    {        this.inboundCallRepository = inboundCallRepository;
    }

    public void routeCall(CallEvent event)
    {
        InboundCall call = new InboundCall();
        call.setCallId(event.getCallId());
        call.setCallNumber(event.getCallNumber());
        call.setCallCategory(event.getCallCategory());

        //TODO
        inboundCallRepository.save(call);
    }

}
