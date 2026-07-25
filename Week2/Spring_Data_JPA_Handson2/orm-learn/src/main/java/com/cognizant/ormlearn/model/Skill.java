/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.persistence.Column
 *  javax.persistence.Entity
 *  javax.persistence.FetchType
 *  javax.persistence.GeneratedValue
 *  javax.persistence.GenerationType
 *  javax.persistence.Id
 *  javax.persistence.ManyToMany
 *  javax.persistence.Table
 */
package com.cognizant.ormlearn.model;

import com.cognizant.ormlearn.model.Employee;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.ManyToMany;
import javax.persistence.Table;

@Entity
@Table(name="skill")
public class Skill {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    @Column(name="skill_id")
    private int id;
    @Column(name="skill_name")
    private String name;
    @ManyToMany(mappedBy="skills", fetch=FetchType.LAZY)
    private List<Employee> employees;

    public int getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public List<Employee> getEmployees() {
        return this.employees;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEmployees(List<Employee> employees) {
        this.employees = employees;
    }

    public String toString() {
        return "Skill{id=" + this.id + ", name='" + this.name + "'}";
    }
}
