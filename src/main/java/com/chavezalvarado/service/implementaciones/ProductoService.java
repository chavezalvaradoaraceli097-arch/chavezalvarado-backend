package com.chavezalvarado.service.implementaciones;

import com.chavezalvarado.model.Producto;
import com.chavezalvarado.repository.IGenericRepository;
import com.chavezalvarado.repository.IProductoRepository;
import com.chavezalvarado.service.IProductoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProductoService extends GenericService<Producto, Integer> implements IProductoService {
    private final IProductoRepository repo;
    @Override
    protected IGenericRepository<Producto, Integer> getRepo() {
        return repo;
    }
}
