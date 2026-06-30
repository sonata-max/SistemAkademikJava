/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaaplication_hello;

/**
 *
 * @author sonat
 */
class Lecturer extends Person {

    private String nidn;
    private String expertise;

    public Lecturer(String idCard,
                    String name,
                    String nidn,
                    String expertise) {

        super(idCard, name);
        this.nidn = nidn;
        this.expertise = expertise;
    }

    public String getNidn() {
        return nidn;
    }

    public String getExpertise() {
        return expertise;
    }

    @Override
    public String toString() {
        return getName();
    }
}