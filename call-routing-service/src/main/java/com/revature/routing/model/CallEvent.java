package com.revature.routing.model;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlProperty;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlRootElement;
import com.revature.routing.enums.CallCategory;

import java.time.LocalDateTime;
import java.util.Objects;

@JacksonXmlRootElement(localName = "CallEvent")
public class CallEvent
{
    @JacksonXmlProperty(localName = "callId")
    private String callId;

    @JacksonXmlProperty(localName = "callCategory")
    private CallCategory callCategory;

    @JacksonXmlProperty(localName = "callNumber")
    private String callNumber;

    @JacksonXmlProperty(localName = "callName")
    private String callName;

    @JacksonXmlProperty(localName = "timestamp")
    private LocalDateTime timestamp;

    public CallEvent()
    {
    }

    public CallEvent(String callId, String callNumber, CallCategory callCategory)
    {
        this.callId = callId;
        this.callNumber = callNumber;
        this.callCategory = callCategory;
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

    @Override
    public boolean equals(Object o)
    {
        if (o == null || getClass() != o.getClass()) return false;
        CallEvent callEvent = (CallEvent) o;
        return Objects.equals(callId, callEvent.callId) && Objects.equals(callNumber, callEvent.callNumber) && callCategory == callEvent.callCategory;
    }

    @Override
    public int hashCode()
    {
        return Objects.hash(callId, callNumber, callCategory);
    }

    @Override
    public String toString()
    {
        return "CallEvent{" +
                "callId='" + callId + '\'' +
                ", callNumber='" + callNumber + '\'' +
                ", callCategory=" + callCategory +
                '}';
    }
}
