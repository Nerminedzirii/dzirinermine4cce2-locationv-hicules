package com.example.dzirinermine4cce2.Services.Impls;
import com.example.dzirinermine4cce2.Domain.Agence;
import com.example.dzirinermine4cce2.Repository.IAgenceRepository;
import com.example.dzirinermine4cce2.Services.IAgenceService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AgenceService implements IAgenceService {

    private final IAgenceRepository iAgenceRepository;

    @Override
    public Agence addAgence(Agence agence) {
        return iAgenceRepository.save(agence);
    }

    @Override
    public List<Agence> getAll() {
        return iAgenceRepository.findAll();
    }
}

