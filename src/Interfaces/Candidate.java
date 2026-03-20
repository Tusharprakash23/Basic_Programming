package Interfaces;

public class Candidate implements Journey {
    public Candidate(String name, String modeOftravel){
        this.name=name;
        this.modeOftravel=modeOftravel;
    }
    public void travel(){
        System.out.println(name + " is travelling by" + modeOftravel);
    }

    private String name;
    private String modeOftravel;
}
