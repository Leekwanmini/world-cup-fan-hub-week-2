package com.cpan228.World.Cup.Event.Hub.service;

import com.cpan228.World.Cup.Event.Hub.model.Team;
import com.cpan228.World.Cup.Event.Hub.repository.TeamRepositoryJpa;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TeamService {

    private TeamRepositoryJpa teamRepository;

    public TeamService(TeamRepositoryJpa teamRepository){
        this.teamRepository = teamRepository;

        teamRepository.save(new Team(null, "USA", "M", "CONCACAF", 13, "https://flagcdn.com/w320/us.png"));
        teamRepository.save(new Team(null, "Canada", "M", "CONCACAF", 39, "https://flagcdn.com/w320/ca.png"));
        teamRepository.save(new Team(null, "Mexico", "M", "CONCACAF", 15, "https://flagcdn.com/w320/mx.png"));
        teamRepository.save(new Team(null, "Costa Rica", "M", "CONCACAF", 40, "https://flagcdn.com/w320/cr.png"));
        teamRepository.save(new Team(null, "Panama", "M", "CONCACAF", 41, "https://flagcdn.com/w320/pa.png"));
        teamRepository.save(new Team(null, "Jamaica", "M", "CONCACAF", 42, "https://flagcdn.com/w320/jm.png"));
        teamRepository.save(new Team(null, "Argentina", "M", "CONMEBOL", 3, "https://flagcdn.com/w320/ar.png"));
        teamRepository.save(new Team(null, "Brazil", "M", "CONMEBOL", 6, "https://flagcdn.com/w320/br.png"));
        teamRepository.save(new Team(null, "Uruguay", "M", "CONMEBOL", 11, "https://flagcdn.com/w320/uy.png"));
        teamRepository.save(new Team(null, "Colombia", "M", "CONMEBOL", 14, "https://flagcdn.com/w320/co.png"));
        teamRepository.save(new Team(null, "Ecuador", "M", "CONMEBOL", 29, "https://flagcdn.com/w320/ec.png"));
        teamRepository.save(new Team(null, "Chile", "M", "CONMEBOL", 31, "https://flagcdn.com/w320/cl.png"));
        teamRepository.save(new Team(null, "France", "M", "UEFA", 1, "https://flagcdn.com/w320/fr.png"));
        teamRepository.save(new Team(null, "Germany", "M", "UEFA", 10, "https://flagcdn.com/w320/de.png"));
        teamRepository.save(new Team(null, "Spain", "M", "UEFA", 2, "https://flagcdn.com/w320/es.png"));
        teamRepository.save(new Team(null, "England", "M", "UEFA", 4, "https://flagcdn.com/w320/gb-eng.png"));
        teamRepository.save(new Team(null, "Portugal", "M", "UEFA", 5, "https://flagcdn.com/w320/pt.png"));
        teamRepository.save(new Team(null, "Netherlands", "M", "UEFA", 7, "https://flagcdn.com/w320/nl.png"));
        teamRepository.save(new Team(null, "Italy", "M", "UEFA", 16, "https://flagcdn.com/w320/it.png"));
        teamRepository.save(new Team(null, "Croatia", "M", "UEFA", 12, "https://flagcdn.com/w320/hr.png"));
        teamRepository.save(new Team(null, "Belgium", "M", "UEFA", 9, "https://flagcdn.com/w320/be.png"));
        teamRepository.save(new Team(null, "Denmark", "M", "UEFA", 21, "https://flagcdn.com/w320/dk.png"));
        teamRepository.save(new Team(null, "Switzerland", "M", "UEFA", 19, "https://flagcdn.com/w320/ch.png"));
        teamRepository.save(new Team(null, "Serbia", "M", "UEFA", 25, "https://flagcdn.com/w320/rs.png"));
        teamRepository.save(new Team(null, "Poland", "M", "UEFA", 26, "https://flagcdn.com/w320/pl.png"));
        teamRepository.save(new Team(null, "Sweden", "M", "UEFA", 27, "https://flagcdn.com/w320/se.png"));
        teamRepository.save(new Team(null, "Wales", "M", "UEFA", 28, "https://flagcdn.com/w320/gb-wls.png"));
        teamRepository.save(new Team(null, "Ukraine", "M", "UEFA", 24, "https://flagcdn.com/w320/ua.png"));
        teamRepository.save(new Team(null, "Morocco", "M", "CAF", 8, "https://flagcdn.com/w320/ma.png"));
        teamRepository.save(new Team(null, "Senegal", "M", "CAF", 17, "https://flagcdn.com/w320/sn.png"));
        teamRepository.save(new Team(null, "Egypt", "M", "CAF", 32, "https://flagcdn.com/w320/eg.png"));
        teamRepository.save(new Team(null, "Nigeria", "M", "CAF", 33, "https://flagcdn.com/w320/ng.png"));
        teamRepository.save(new Team(null, "Cameroon", "M", "CAF", 34, "https://flagcdn.com/w320/cm.png"));
        teamRepository.save(new Team(null, "Algeria", "M", "CAF", 35, "https://flagcdn.com/w320/dz.png"));
        teamRepository.save(new Team(null, "Tunisia", "M", "CAF", 36, "https://flagcdn.com/w320/tn.png"));
        teamRepository.save(new Team(null, "Ivory Coast", "M", "CAF", 37, "https://flagcdn.com/w320/ci.png"));
        teamRepository.save(new Team(null, "Ghana", "M", "CAF", 47, "https://flagcdn.com/w320/gh.png"));
        teamRepository.save(new Team(null, "Japan", "M", "AFC", 18, "https://flagcdn.com/w320/jp.png"));
        teamRepository.save(new Team(null, "South Korea", "M", "AFC", 22, "https://flagcdn.com/w320/kr.png"));
        teamRepository.save(new Team(null, "Iran", "M", "AFC", 20, "https://flagcdn.com/w320/ir.png"));
        teamRepository.save(new Team(null, "Australia", "M", "AFC", 23, "https://flagcdn.com/w320/au.png"));
        teamRepository.save(new Team(null, "Saudi Arabia", "M", "AFC", 43, "https://flagcdn.com/w320/sa.png"));
        teamRepository.save(new Team(null, "Qatar", "M", "AFC", 44, "https://flagcdn.com/w320/qa.png"));
        teamRepository.save(new Team(null, "UAE", "M", "AFC", 45, "https://flagcdn.com/w320/ae.png"));
        teamRepository.save(new Team(null, "Iraq", "M", "AFC", 46, "https://flagcdn.com/w320/iq.png"));
        teamRepository.save(new Team(null, "New Zealand", "M", "OFC", 48, "https://flagcdn.com/w320/nz.png"));
        teamRepository.save(new Team(null, "Peru", "M", "CONMEBOL", 30, "https://flagcdn.com/w320/pe.png"));
        teamRepository.save(new Team(null, "Mali", "M", "CAF", 38, "https://flagcdn.com/w320/ml.png"));
    }

    public List<Team> getTeams(){
        return teamRepository.findAll();
    }

    public Team getTeamById(Long id) {
        if (id == null) {
            return null;
        }
        return teamRepository.findById(id).orElse(null);
    }
}