package dev.java10x.CadastroDeNinja.Missoes;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("missoes")
public class MissaoController {

    MissaoService missaoService;

    public MissaoController(MissaoService missaoService) {
        this.missaoService = missaoService;
    }

    //Create
    @PostMapping("/criar")
    public MissaoModel criarMissoes(@RequestBody MissaoModel missao){
        return missaoService.criarMissao(missao);
    }

    //Read
    @GetMapping("/listar")
    public List<MissaoModel> listarMissoes(){
        return missaoService.listarMissoes();
    }

    //Read
    @GetMapping("/listar/{id}")
    public MissaoModel listarMissoesID(@PathVariable Long id){
        return missaoService.listarMissoesID(id);
    }

    //Update
    @PutMapping("/alterar")
    public String alterarMissoesPorId(){
        return "Missao alterada com sucesso";
    }

    //Delete
    @DeleteMapping("/deletar")
    public String deletarMissoesPorId(){
        return "Missao deletada com sucesso";
    }
}
