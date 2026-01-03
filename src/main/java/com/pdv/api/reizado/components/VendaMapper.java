package com.pdv.api.reizado.components;

import java.util.List;

import org.springframework.stereotype.Component;

import com.pdv.api.reizado.dto.VendaDTO;
import com.pdv.api.reizado.model.Aposta;
import com.pdv.api.reizado.model.Cliente;
import com.pdv.api.reizado.model.Venda;

@Component
public class VendaMapper {

    public Venda toEntity(VendaDTO dto) {
        Venda venda = new Venda();
        venda.setValor(dto.valor());
        venda.setQtd(dto.qtd());
        venda.setTotal(dto.total());

        // Cliente
        Cliente cliente = new Cliente();
        cliente.setNome(dto.cliente().nome());
        cliente.setTelefone(dto.cliente().telefone());
        cliente.setEmail(dto.cliente().email());
        cliente.setCpf(dto.cliente().cpf());

        venda.setCliente(cliente);

        // Apostas
        List<Aposta> apostas = dto.apostas().stream().map(ap -> {
            Aposta aposta = new Aposta();
            aposta.setBolas(ap.bolas());
            aposta.setVenda(venda);
            return aposta;
        }).toList();

        venda.setApostas(apostas);

        return venda;
    }
}
