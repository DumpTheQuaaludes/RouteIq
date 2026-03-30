package com.revature.agent.entity;

import com.revature.agent.enums.AgentStatus;
import com.revature.agent.enums.CallCategory;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import javax.annotation.processing.Generated;
import java.util.Objects;

@Entity
public class Agent
{
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private String name;
    private String email;
    AgentStatus status;
    CallCategory category;

    public Agent()
    {
    }

    public Agent(Long id, String name, String email, AgentStatus status, CallCategory category)
    {
        this.id = id;
        this.name = name;
        this.email = email;
        this.status = status;
        this.category = category;
    }

    public Long getId()
    {
        return id;
    }

    public void setId(Long id)
    {
        this.id = id;
    }

    public String getName()
    {
        return name;
    }

    public void setName(String name)
    {
        this.name = name;
    }

    public String getEmail()
    {
        return email;
    }

    public void setEmail(String email)
    {
        this.email = email;
    }

    public AgentStatus getStatus()
    {
        return status;
    }

    public void setStatus(AgentStatus status)
    {
        this.status = status;
    }

    public CallCategory getCategory()
    {
        return category;
    }

    public void setCategory(CallCategory category)
    {
        this.category = category;
    }

    @Override
    public boolean equals(Object o)
    {
        if (o == null || getClass() != o.getClass()) return false;
        Agent agent = (Agent) o;
        return Objects.equals(id, agent.id) && Objects.equals(name, agent.name) && Objects.equals(email, agent.email) && status == agent.status && category == agent.category;
    }

    @Override
    public int hashCode()
    {
        return Objects.hash(id, name, email, status, category);
    }

    @Override
    public String toString()
    {
        return "Agent{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", status=" + status +
                ", category=" + category +
                '}';
    }
}
