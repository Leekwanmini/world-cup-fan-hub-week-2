package com.cpan228.World.Cup.Event.Hub.repository;
import com.cpan228.World.Cup.Event.Hub.model.WatchEvent;
import org.springframework.data.repository.CrudRepository;
import java.util.List;

public interface WatchEventRepository extends CrudRepository<WatchEvent, Long> {
    @Override
    List<WatchEvent> findAll();
}