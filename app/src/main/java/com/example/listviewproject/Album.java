package com.example.listviewproject;

public class Album extends MainActivity{
    String releaseDate, concept;
    int numberOfTracks, picID;
    double length;
    public Album(int pID, String rD, int nOT, double len, String c)
    {
        picID=pID;
        releaseDate=rD;
        numberOfTracks=nOT;
        length=len;
        concept=c;
    }
    public String getConcept(){
        return concept;
    }
    public String getReleaseDate() {
        return releaseDate;
    }
    public int getNumberOfTracks()
    {
        return numberOfTracks;
    }
    public double getLength(){
        return length;
    }
    public int getPicID(){
        return picID;
    }
}
