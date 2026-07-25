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
 *  javax.persistence.JoinColumn
 *  javax.persistence.JoinTable
 *  javax.persistence.ManyToMany
 *  javax.persistence.ManyToOne
 *  javax.persistence.Table
 *  javax.persistence.Temporal
 *  javax.persistence.TemporalType
 */
package com.cognizant.ormlearn.model;

import com.cognizant.ormlearn.model.Department;
import com.cognizant.ormlearn.model.Skill;
import java.util.Date;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinTable;
import javax.persistence.ManyToMany;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

@Entity
@Table(name="employee")
public class Employee {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    @Column(name="emp_id")
    private int id;
    @Column(name="emp_name")
    private String name;
    @Column(name="emp_salary")
    private double salary;
    @Column(name="emp_permanent")
    private boolean permanent;
    @Temporal(value=TemporalType.DATE)
    @Column(name="emp_date_of_joining")
    private Date dateOfJoining;
    @ManyToOne(fetch=FetchType.EAGER)
    @JoinColumn(name="dept_id")
    private Department department;
    @ManyToMany(fetch=FetchType.LAZY)
    @JoinTable(name="employee_skill", joinColumns={@JoinColumn(name="emp_id")}, inverseJoinColumns={@JoinColumn(name="skill_id")})
    private List<Skill> skills;

    public int getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public double getSalary() {
        return this.salary;
    }

    public boolean isPermanent() {
        return this.permanent;
    }

    public Date getDateOfJoining() {
        return this.dateOfJoining;
    }

    public Department getDepartment() {
        return this.department;
    }

    public List<Skill> getSkills() {
        return this.skills;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public void setPermanent(boolean permanent) {
        this.permanent = permanent;
    }

    public void setDateOfJoining(Date dateOfJoining) {
        this.dateOfJoining = dateOfJoining;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }

    public void setSkills(List<Skill> skills) {
        this.skills = skills;
    }

    public String toString() {
        return "Employee{id=" + this.id + ", name='" + this.name + '\'' + ", salary=" + this.salary + ", permanent=" + this.permanent + ", dateOfJoining=" + this.dateOfJoining + ", department=" + (this.department != null ? this.department.getName() : "null") + '}';
    }
}
