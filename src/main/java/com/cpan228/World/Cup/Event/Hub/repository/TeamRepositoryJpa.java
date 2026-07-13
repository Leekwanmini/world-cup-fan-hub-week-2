package com.cpan228.World.Cup.Event.Hub.repository;

import com.cpan228.World.Cup.Event.Hub.model.Team;
import org.springframework.data.repository.CrudRepository;

import java.util.*;

public interface TeamRepositoryJpa extends CrudRepository<Team, Long>{
    @Override
    public List<Team> findAll();
}