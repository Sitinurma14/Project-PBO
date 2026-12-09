/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.projekpbo;

import java.io.Serializable;

/**
 *
 * @author AXIOO
 */
public abstract class Civitas implements Serializable {
    private static final long serialVersionUID = 1L;

    protected String nama;
    protected String statusPeran;

    public Civitas(String nama, String statusPeran) {
        this.nama = nama;
        this.statusPeran = statusPeran;
    }

    public abstract void tampilkanIdentitas();
}