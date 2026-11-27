package com.example.dzirinermine4cce2.Services;

import com.example.dzirinermine4cce2.Domain.Agence;

import java.util.List;

public interface IAgenceService {

    Agence addAgence(Agence agence);
    List<Agence> getAll();
}
