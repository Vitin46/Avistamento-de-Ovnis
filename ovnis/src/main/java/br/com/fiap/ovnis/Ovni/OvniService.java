package br.com.fiap.ovnis.Ovni;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class OvniService {

    private final OvniRepository ovniRepository;

    // Injeção automática do repositório pelo Spring
    public OvniService(OvniRepository ovniRepository) {
        this.ovniRepository = ovniRepository;
    }

    // Retorna todos os OVNIs
    public List<Ovni> findAll() {
        return ovniRepository.findAll();
    }

    // Salva ou atualiza um OVNI
    public Ovni save(Ovni ovni) {
        return ovniRepository.save(ovni);
    }

    // Deleta um OVNI pelo ID
    public void deleteById(Long id) {
        ovniRepository.deleteById(id);
    }
}
