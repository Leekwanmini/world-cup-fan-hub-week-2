package com.cpan228.World.Cup.Event.Hub.repository;
import com.cpan228.World.Cup.Event.Hub.model.Match;
import org.springframework.data.repository.CrudRepository;
import java.util.*;

public interface MatchRepository extends CrudRepository<Match, Long>{
    @Override
    public List<Match> findAll();
}
