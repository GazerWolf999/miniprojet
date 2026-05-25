package modeler;

public class Matiere {

    private int id;
    private String nom;
    private String specialite;
    private int coefficient;
    private int heures;
    private int absences;
    private String enseignant;

    public Matiere(int id, String nom, String specialite, int coefficient, int heures, int absences, String enseignant) {
        this.id = id;
        this.nom = nom;
        this.specialite = specialite;
        this.coefficient = coefficient;
        this.heures = heures;
        this.absences = absences;
        this.enseignant = enseignant;
    }

    public Matiere() {}

    // Getters & Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getSpecialite() { return specialite; }
    public void setSpecialite(String specialite) { this.specialite = specialite; }

    public int getCoefficient() { return coefficient; }
    public void setCoefficient(int coefficient) { this.coefficient = coefficient; }

    public int getHeures() { return heures; }
    public void setHeures(int heures) { this.heures = heures; }

    public int getAbsences() { return absences; }
    public void setAbsences(int absences) { this.absences = absences; }

    public String getEnseignant() { return enseignant; }
    public void setEnseignant(String enseignant) { this.enseignant = enseignant; }
}
