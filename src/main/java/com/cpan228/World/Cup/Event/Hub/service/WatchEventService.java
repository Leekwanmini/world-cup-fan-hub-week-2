package com.cpan228.World.Cup.Event.Hub.service;

import com.cpan228.World.Cup.Event.Hub.model.WatchEvent;
import lombok.Getter;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

import com.cpan228.World.Cup.Event.Hub.repository.WatchEventRepository;

@Service
@Getter
public class WatchEventService {

    private WatchEventRepository watchEventRepository;

    public WatchEventService(WatchEventRepository watchEventRepository){
        this.watchEventRepository = watchEventRepository;
    }

    public List<WatchEvent> getWatchEventList(){
        return watchEventRepository.findAll();
    }

    public void addEvent(WatchEvent watchEvent){
        watchEventRepository.save(watchEvent);
    }
}