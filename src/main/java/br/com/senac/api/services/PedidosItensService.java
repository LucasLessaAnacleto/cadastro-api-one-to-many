package br.com.senac.api.services;

import br.com.senac.api.controllers.dtos.PedidosItensRequestDTO;
import br.com.senac.api.modelos.Pedidos;
import br.com.senac.api.modelos.PedidosItens;
import br.com.senac.api.modelos.Produto;
import br.com.senac.api.repositorios.PedidosItensRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PedidosItensService {

    @Autowired
    private PedidosItensRepositorio pedidosItensRepositorio;

    private PedidosService pedidosService;

    private ProdutoService produtoService;


    public PedidosItensService(PedidosService pedidosService, ProdutoService produtoService) {
        this.pedidosService = pedidosService;
        this.produtoService = produtoService;
    }

    public List<PedidosItens> listar(){
        return pedidosItensRepositorio.findAll();
    }

    public PedidosItens criar(PedidosItensRequestDTO item){
        try {
            Pedidos pedidosResult = pedidosService.listarById(item.getPedidoId());
            Produto produtoResult = produtoService.listarById(item.getProdutoId());

            PedidosItens itemPersist = this.pedidosItensRequestDtoParaPedidoItens(item);
            itemPersist.setPedido(pedidosResult);
            itemPersist.setProduto(produtoResult);

            return pedidosItensRepositorio.save(itemPersist);

        }catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    /*public Produto listerById(Long id) {
        try{
            return produtoService.listarById(id);
        }catch (Exception e){
            throw new RuntimeException(e.getMessage());
        }

    }*/

    private PedidosItens pedidosItensRequestDtoParaPedidoItens(PedidosItensRequestDTO entrada){
        PedidosItens saida = new PedidosItens();

        saida.setQuantidade(entrada.getQtd());
        saida.setValorUnitario(entrada.getValorUnitario());

        return saida;

    }
}
