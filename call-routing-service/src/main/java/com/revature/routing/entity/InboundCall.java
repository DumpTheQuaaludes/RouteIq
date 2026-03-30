package com.revature.routing.entity;

import com.revature.routing.enums.CallCategory;
import jakarta.persistence.*;

import java.util.Objects;

@Entity
public class InboundCall
{
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private String callId;
    private String callNumber;

    @Enumerated(EnumType.STRING)
    private CallCategory callCategory;
    private Long assignedAgent;

    public InboundCall()
    {
    }

    public InboundCall(Long id, String callId, String callNumber, CallCategory callCategory, Long assignedAgent)
    {
        this.id = id;
        this.callId = callId;
        this.callNumber = callNumber;
        this.callCategory = callCategory;
        this.assignedAgent = assignedAgent;
    }

    public Long getId()
    {
        return id;
    }

    public void setId(Long id)
    {
        this.id = id;
    }

    public String getCallId()
    {
        return callId;
    }

    public void setCallId(String callId)
    {
        this.callId = callId;
    }

    public String getCallNumber()
    {
        return callNumber;
    }

    public void setCallNumber(String callNumber)
    {
        this.callNumber = callNumber;
    }

    public CallCategory getCallCategory()
    {
        return callCategory;
    }

    public void setCallCategory(CallCategory callCategory)
    {
        this.callCategory = callCategory;
    }

    public Long getAssignedAgent()
    {
        return assignedAgent;
    }

    public void setAssignedAgent(Long assignedAgent)
    {
        this.assignedAgent = assignedAgent;
    }

    @Override
    public boolean equals(Object o)
    {
        if (o == null || getClass() != o.getClass()) return false;
        InboundCall that = (InboundCall) o;
        return Objects.equals(id, that.id) && Objects.equals(callId, that.callId) && Objects.equals(callNumber, that.callNumber) && callCategory == that.callCategory && Objects.equals(assignedAgent, that.assignedAgent);
    }

    @Override
    public int hashCode()
    {
        return Objects.hash(id, callId, callNumber, callCategory, assignedAgent);
    }

    @Override
    public String toString()
    {
        return "InboundCall{" +
                "id=" + id +
                ", callId='" + callId + '\'' +
                ", callNumber='" + callNumber + '\'' +
                ", callCategory=" + callCategory +
                ", assignedAgent=" + assignedAgent +
                '}';
    }
}
