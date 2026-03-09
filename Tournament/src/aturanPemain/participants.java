/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aturanPemain;
import exception.InvalidRosterException;
/**
 *
 * @author Lab Informatika
 */
public abstract class participants {
    protected String teamName;
    protected int totalPoints;
    protected int totalRoster;
    
    public participants(String teamName, int totalPoints, int totalRoster){
    this.teamName = teamName;
    setTotalPoints(totalPoints);
    this.totalRoster = totalRoster;
    }
    
    public String getName(){return teamName;}
    public int getTotalPoints(){return totalPoints;}
    public int getTotalRoster(){return totalRoster;}
    
    public void setTotalPoints(int points){
        if(points < 0){
            throw new IllegalArgumentException("Poin tidak boleh minus!");
        }
        this.totalPoints = points;
    }
    
    public abstract void calculateBonus();
    public abstract void validateRoster() throws InvalidRosterException;
    public abstract void prepareArena();
}

