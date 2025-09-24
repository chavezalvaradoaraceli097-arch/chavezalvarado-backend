package com.chavezalvarado.service.implementaciones;

import com.chavezalvarado.model.Proveedor;
import com.chavezalvarado.repository.IGenericRepository;
import com.chavezalvarado.repository.IProveedorRepository;
import com.chavezalvarado.service.IProveedorService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProveedorService  extends GenericService<Proveedor, Integer> implements IProveedorService{
    private final IProveedorRepository repo;
    @Override
    protected IGenericRepository<Proveedor, Integer> getRepo() {
        return repo;
    }
}
