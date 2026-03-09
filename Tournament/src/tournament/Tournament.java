/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tournament;
import exception.InvalidRosterException;
import aturanPemain.participants;
import Team.FpsTeam;
import Team.MobaTeam;
/**
 *
 * @author Lab Informatika
 */
public class Tournament {
    public static void registerTeam(participants t){
        System.out.println("Memulai registrasi team dengan nama " + t.getName());
        t.prepareArena();
        
        try{
            t.validateRoster();
            System.out.println("Status: Lolos Verifikasi");
        }catch(InvalidRosterException e){
            System.err.println("Status: Tidak Lolos Verifikasi - " + e.getMessage());
        }
        System.out.println();
    }
    
    public static void main(String[] args) {
        participants t1 = new MobaTeam("KertaNegara", 60, 5);
        participants t2 = new FpsTeam("Rex Regum Qeon", 70, 3);
        participants t3 = new MobaTeam("Alter Ego", 10, 5);
        
        registerTeam(t1);
        registerTeam(t2);
        registerTeam(t3);
        
    }
    
}
