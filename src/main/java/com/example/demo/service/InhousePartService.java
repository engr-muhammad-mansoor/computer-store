package com.example.demo.service;

import com.example.demo.domain.InhousePart;

import java.util.List;

/**
 *
 *
 *
 *
 */
public interface InhousePartService {
    public List<InhousePart> findAll();
    public InhousePart findById(int theId);
    public void save (InhousePart thePart);
    public void deleteById(int theId);

    InhousePart findByPartIdAndName(int partId, String name);

    InhousePart findByPartIdOrName(int partId, String name);

    InhousePart findByPartIdAndNameIgnoreCase(int partId, String name);
}
