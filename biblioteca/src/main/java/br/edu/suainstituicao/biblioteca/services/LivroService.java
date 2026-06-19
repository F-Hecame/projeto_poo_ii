package br.edu.suainstituicao.biblioteca.services;

import br.edu.suainstituicao.biblioteca.entities.Livro;
import br.edu.suainstituicao.biblioteca.repositories.LivroRepository;
import br.edu.suainstituicao.biblioteca.services.exceptions.ResourceNotFoundException;
import org.springframework.stereotype.Service;

import java.time.Year;
import java.util.List;

@Service
public class LivroService {

    private final LivroRepository repository;

    public LivroService(LivroRepository repository) {
        this.repository = repository;
    }

    public List<Livro> findAll() {
        return repository.findAll();
    }

    public Livro findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(id));
    }

    public List<Livro> findByAutorId(Long autorId) {
        return repository.findByAutorId(autorId);
    }

    public Livro insert(Livro obj) {
        validarRegrasDeNegocio(obj);
        return repository.save(obj);
    }

    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException(id);
        }
        repository.deleteById(id);
    }

    public Livro update(Long id, Livro obj) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException(id);
        }
        validarRegrasDeNegocio(obj);
        obj.setId(id);
        return repository.save(obj);
    }

    private void validarRegrasDeNegocio(Livro obj) {
        if (obj.getAnoPublicacao() != null && obj.getAnoPublicacao() > Year.now().getValue()) {
            throw new IllegalArgumentException("O ano de publicação não pode ser maior que o ano atual.");
        }
        if (obj.getNumeroPaginas() != null && obj.getNumeroPaginas() <= 0) {
            throw new IllegalArgumentException("O número de páginas deve ser maior que zero.");
        }
    }
}