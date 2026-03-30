package com.revature.agent.entity;

import com.revature.agent.enums.CallCategory;
import com.revature.agent.enums.InboundCallStatus;
import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.Objects;

@Entity
public class InboundCall
{
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private String callId;
    private String callNumber;
    private CallCategory callCategory;

    @ManyToOne
    @JoinColumn(name = "assigned_agent_id")
    private Agent assignedAgent;
    private LocalDateTime receivedAt;
    private InboundCallStatus stats;

    public Agent getAssignedAgent()
    {
        return assignedAgent;
    }

    public void setAssignedAgent(Agent assignedAgent)
    {
        this.assignedAgent = assignedAgent;
    }

    public InboundCall()
    {
    }

    public InboundCall(Long id, String callId, String callNumber, CallCategory callCategory, Agent assignedAgent, LocalDateTime receivedAt, InboundCallStatus stats)
    {
        this.id = id;
        this.callId = callId;
        this.callNumber = callNumber;
        this.callCategory = callCategory;
        this.assignedAgent = assignedAgent;
        this.receivedAt = receivedAt;
        this.stats = stats;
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

    public LocalDateTime getReceivedAt()
    {
        return receivedAt;
    }

    public void setReceivedAt(LocalDateTime receivedAt)
    {
        this.receivedAt = receivedAt;
    }

    public InboundCallStatus getStats()
    {
        return stats;
    }

    public void setStats(InboundCallStatus stats)
    {
        this.stats = stats;
    }

    @Override
    public boolean equals(Object o)
    {
        if (o == null || getClass() != o.getClass()) return false;
        InboundCall that = (InboundCall) o;
        return Objects.equals(id, that.id) && Objects.equals(callId, that.callId) && Objects.equals(callNumber, that.callNumber) && callCategory == that.callCategory && Objects.equals(assignedAgent, that.assignedAgent) && Objects.equals(receivedAt, that.receivedAt) && stats == that.stats;
    }

    @Override
    public int hashCode()
    {
        return Objects.hash(id, callId, callNumber, callCategory, assignedAgent, receivedAt, stats);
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
                ", receivedAt=" + receivedAt +
                ", stats=" + stats +
                '}';
    }
}
