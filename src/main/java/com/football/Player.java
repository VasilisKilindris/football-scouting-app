package com.football;

//Εισαγωγή της LocalDate για αναπαράσταση ημερομηνίας γέννησης
import java.time.LocalDate;

public class Player {
    private int id;
    private String name;
    private LocalDate birthDate;
    private String nationality;
    private int heightCm;
    private int weightKg;
    private String foot;
    private String position;
    private int currentTeamId;

    //Κατασκευαστής με όλα τα πεδία
    public Player(int id, String name, LocalDate birthDate, String nationality, int heightCm,
                  int weightKg, String foot, String position, int currentTeamId) {
        this.id = id;
        this.name = name;
        this.birthDate = birthDate;
        this.nationality = nationality;
        this.heightCm = heightCm;
        this.weightKg = weightKg;
        this.foot = foot;
        this.position = position;
        this.currentTeamId = currentTeamId;
    }

    //Κατασκευαστής χωρίς ID (για νεόυς παίκτες)
    public Player(String name, LocalDate birthDate, String nationality, int heightCm,
                  int weightKg, String foot, String position, int currentTeamId) {
            //Καλεί τον πλήρη κατασκευαστή με id = 0 (placeholder)        
        this(0, name, birthDate, nationality, heightCm, weightKg, foot, position, currentTeamId);
    }

    //Επιστροφή παραμέτρων
    public int getId() { return id; }
    public String getName() { return name; }
    public LocalDate getBirthDate() { return birthDate; }
    public String getNationality() { return nationality; }
    public int getHeightCm() { return heightCm; }
    public int getWeightKg() { return weightKg; }
    public String getFoot() { return foot; }
    public String getPosition() { return position; }
    public int getCurrentTeamId() { return currentTeamId; }
}
