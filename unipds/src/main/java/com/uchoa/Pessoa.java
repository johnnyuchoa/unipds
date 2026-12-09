package com.uchoa;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.Entity;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.Produces;

import java.awt.*;

@Entity
public class Pessoa extends PanacheEntity {
    public   String  nome;
    public  int     anoNascimento;
}
