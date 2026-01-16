package com.profile.model;

import java.io.Serializable;

public class Profile implements Serializable {
    private String name;
    private String studentId;
    private String program;
    private String email;
    private String hobbies;
    private String intro;

    public Profile() {}

    public Profile(String name, String studentId, String program, String email, String hobbies, String intro) {
        this.name = name;
        this.studentId = studentId;
        this.program = program;
        this.email = email;
        this.hobbies = hobbies;
        this.intro = intro;
    }

    public String getName() { return name; }
    public String getStudentId() { return studentId; }
    public String getProgram() { return program; }
    public String getEmail() { return email; }
    public String getHobbies() { return hobbies; }
    public String getIntro() { return intro; }

    public void setName(String name) { this.name = name; }
    public void setStudentId(String studentId) { this.studentId = studentId; }
    public void setProgram(String program) { this.program = program; }
    public void setEmail(String email) { this.email = email; }
    public void setHobbies(String hobbies) { this.hobbies = hobbies; }
    public void setIntro(String intro) { this.intro = intro; }
}
