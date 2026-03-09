/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Team;
import aturanPemain.participants;
import exception.InvalidRosterException;

/**
 *
 * @author Lab Informatika
 */
public class FpsTeam extends participants{
    public FpsTeam(String teamName, int totalPoints, int totalRoster){
        super(teamName, totalPoints, totalRoster);
    }
    
    @Override
    public void validateRoster() throws InvalidRosterException{
        if(getTotalRoster() > 5){
        throw new InvalidRosterException("Roster bernama" + getName() + " tidak memenuhi ketentuan roster");
    }
        if(getTotalRoster() < 4){
        throw new InvalidRosterException("Roster bernama" + getName() + " tidak memenuhi ketentuan roster");
}
}
    @Override
    public void calculateBonus(){
        if(getTotalPoints() > 50){
            System.out.println("Bonus FPS: Senjata Emas untuk " + getName());
    }
    }
    
    @Override
    public void prepareArena(){
        System.out.println("Mempersiapkan Map Taktikal FPS untuk tim " + getName());
    }
}
