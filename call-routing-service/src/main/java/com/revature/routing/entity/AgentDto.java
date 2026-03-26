package com.revature.routing.entity;

import java.util.Objects;

public class AgentDto
{
    private Long id;

    public AgentDto()
    {
    }

    public Long getId()
    {
        return id;
    }

    public void setId(Long id)
    {
        this.id = id;
    }

    @Override
    public boolean equals(Object o)
    {
        if (o == null || getClass() != o.getClass()) return false;
        AgentDto agentDtgo = (AgentDto) o;
        return Objects.equals(id, agentDtgo.id);
    }

    @Override
    public String toString()
    {
        return "AgentDtgo{" +
                "id=" + id +
                '}';
    }

    @Override
    public int hashCode()
    {
        return Objects.hashCode(id);
    }
}
