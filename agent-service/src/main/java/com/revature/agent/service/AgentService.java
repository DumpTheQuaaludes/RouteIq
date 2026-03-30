package com.revature.agent.service;

import com.revature.agent.entity.Agent;
import com.revature.agent.enums.AgentStatus;
import com.revature.agent.enums.CallCategory;
import com.revature.agent.repository.AgentRepository;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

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

    //get available agents based on a singular category
    public List<Agent> findAvailableAgentsByCategory(CallCategory callCategory)
    {
        return agentRepository.findByAvailableAndCategory(AgentStatus.AVAILABLE, callCategory);
    }


    //get agent by id
    public Agent findAgentById(Long id)
    {
        return agentRepository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatusCode.valueOf(404)));
    }

    //update an agent of a given id with 'status'
    public void updateAgentStatus(Long id, AgentStatus status)
    {
        Agent agent = findAgentById(id);
        agent.setStatus(status);
        agentRepository.save(agent);
    }

    public void addAgent(Agent agent)
    {
        agentRepository.save(agent);
    }


}
