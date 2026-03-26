package com.revature.routing.entity;

import com.revature.routing.enums.CallCategory;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class InboundCall
{
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private String callId;
    private String callNumber;
    private CallCategory callCategory;
    private AgentDto assignedAgent;

}
