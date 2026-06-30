/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaaplication_hello;

/**
 *
 * @author sonat
 */
public class Course {

    private String kodeMK;
    private String namaMK;
    private int sks;
    private Lecturer lecturer;

 public Course(String kodeMK, String namaMK, int sks) {
    this.kodeMK = kodeMK;
    this.namaMK = namaMK;
    this.sks = sks;
    this.lecturer = null;
}
    public String getKodeMK(){
        return kodeMK;
    }

    public String getNamaMK(){
        return namaMK;
    }

    public int getSks(){
        return sks;
    }
    public Lecturer getLecturer() {
    return lecturer;
}

public void setLecturer(Lecturer lecturer) {
    this.lecturer = lecturer;
}
    @Override
    public String toString() {
        return namaMK;
    }
}