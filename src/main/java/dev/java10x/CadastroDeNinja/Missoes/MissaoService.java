package dev.java10x.CadastroDeNinja.Missoes;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MissaoService {

    private MissaoRepository missaoRepository;

    public MissaoService(MissaoRepository missaoRepository) {
        this.missaoRepository = missaoRepository;
    }

    public List<MissaoModel> listarMissoes(){
        return missaoRepository.findAll();
    }

    public MissaoModel listarMissoesPorId(Long id){
        Optional<MissaoModel> missoesPorId = missaoRepository.findById(id);
        return missoesPorId.orElse(null);
    }

    public MissaoModel criarMissao(MissaoModel missao){
        return missaoRepository.save(missao);
    }

    public void deletarMissaoPorId(Long id){
        missaoRepository.deleteById(id);
    }
}
