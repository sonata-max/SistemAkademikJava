/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaaplication_hello;

/**
 *
 * @author sonat
 */
import java.util.ArrayList;

/**
 * @author sonat
 */
public class Student extends Person {

    private String nim;
    private String studyProgram;
    private ArrayList<KRS> krsList;

    // Constructor menerima parameter idCard & name untuk dikirim ke kelas Person
    public Student(String idCard, String name, String nim, String studyProgram) {
        super(idCard, name); // Mengirim data ke constructor Person
        this.nim = nim;
        this.studyProgram = studyProgram;
        this.krsList = new ArrayList<>();
    }

    public String getNim() {
        return nim;
    }

    public void setNim(String nim) {
        this.nim = nim;
    }

    public String getStudyProgram() {
        return studyProgram;
    }

    public void setStudyProgram(String studyProgram) {
        this.studyProgram = studyProgram;
    }

    public void addKRS(KRS krs) {
        krsList.add(krs);
    }
    public ArrayList<KRS> getKRSList() {
    return krsList;
}
    public int getTotalSKS() {

    int total = 0;

    for (KRS krs : krsList) {
        total += krs.getCourse().getSks();
    }

    return total;
}

    @Override
    public String toString() {
        // Mengambil variabel 'name' dari kelas induk (Person)
        return super.name; 
    }
}
 