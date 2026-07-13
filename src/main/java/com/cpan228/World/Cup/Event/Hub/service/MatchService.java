package com.cpan228.World.Cup.Event.Hub.service;

import com.cpan228.World.Cup.Event.Hub.model.Match;
import com.cpan228.World.Cup.Event.Hub.repository.MatchRepository;

import java.time.LocalDateTime;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MatchService {

    private MatchRepository matchRepo;

    public MatchService(MatchRepository matchRepo, TeamService teamService) {
        this.matchRepo = matchRepo;

        Match match1 = new Match();
        match1.setHomeTeam(teamService.getTeamById(1L));
        match1.setAwayTeam(teamService.getTeamById(2L));
        match1.setMatchTime(LocalDateTime.of(2026, 6, 11, 18, 0));
        addMatch(match1);

        Match match2 = new Match();
        match2.setHomeTeam(teamService.getTeamById(3L));
        match2.setAwayTeam(teamService.getTeamById(4L));
        match2.setMatchTime(LocalDateTime.of(2026, 6, 12, 20, 0));
        addMatch(match2);

        Match match3 = new Match();
        match3.setHomeTeam(teamService.getTeamById(5L));
        match3.setAwayTeam(teamService.getTeamById(6L));
        match3.setMatchTime(LocalDateTime.of(2026, 6, 13, 15, 0));
        addMatch(match3);
    }

    public void addMatch(Match match){
        if (match.getStatus() == null || match.getStatus().isEmpty())
            match.setStatus("SCHEDULED");

        matchRepo.save(match);
    }

    public List<Match> getMatchList(){
        return matchRepo.findAll();
    }

    //++added
    public Match getMatchById(Long id){
        return matchRepo.findById(id).orElse(null);
    }
}