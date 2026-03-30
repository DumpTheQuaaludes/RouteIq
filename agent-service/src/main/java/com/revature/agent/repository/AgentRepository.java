package com.revature.agent.repository;

import com.revature.agent.entity.Agent;
import com.revature.agent.enums.AgentStatus;
import com.revature.agent.enums.CallCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AgentRepository extends JpaRepository<Agent, Long>
{
    @Query
    List<Agent> findByAvailableAndCategory(AgentStatus agentStatus, CallCategory callCategory);
}
