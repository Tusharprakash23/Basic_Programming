package Interfaces;

public class CandidateJourney {
    public static void main(String[] args) {
        Journey journey = new Candidate("Ajay" , "Bus");

        journey.travel();

        Candidate candidate = new Candidate("Ajay" , "Bus");
        candidate.travel();
    }
}
