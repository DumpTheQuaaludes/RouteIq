package com.revature.agent.service;

import com.revature.agent.entity.Agent;
import com.revature.agent.repository.AgentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AgentService
{
    private final AgentRepository agentRepository;

    //dependency injector
    public AgentService(AgentRepository agentRepository)
    {
        this.agentRepository = agentRepository;
    }

    //get all agents
    public List<Agent> findAllAgents()
    {
        return agentRepository.findAll();
    }

}
