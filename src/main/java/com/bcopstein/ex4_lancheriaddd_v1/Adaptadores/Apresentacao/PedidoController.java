package com.bcopstein.ex4_lancheriaddd_v1.Adaptadores.Apresentacao;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.bcopstein.ex4_lancheriaddd_v1.Aplicacao.CancelaPedidoUC;
import com.bcopstein.ex4_lancheriaddd_v1.Aplicacao.PagaPedidoUC;
import com.bcopstein.ex4_lancheriaddd_v1.Aplicacao.RecuperaPedidosEntreguesUC;
import com.bcopstein.ex4_lancheriaddd_v1.Aplicacao.RecuperaStatusPedidoUC;
import com.bcopstein.ex4_lancheriaddd_v1.Aplicacao.SubmetePedidoUC;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Pedido;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Pedido.Status;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {
    private final SubmetePedidoUC submetePedidoUC;
    private final RecuperaStatusPedidoUC recuperaStatusPedidoUC;
    private final RecuperaPedidosEntreguesUC recuperaPedidosEntreguesUC;
    private final CancelaPedidoUC cancelaPedidoUC;
    private final PagaPedidoUC pagaPedidoUC;

    @GetMapping("")
    @CrossOrigin("*")
    public String boasVindas() {
        return "Bem vindo a central de pedidos: Para submeter um pedido: /submetePedido";
    }

    public PedidoController(SubmetePedidoUC submetePedidoUC, 
                            RecuperaStatusPedidoUC recuperaStatusPedidoUC, 
                            RecuperaPedidosEntreguesUC recuperaPedidosEntreguesUC,
                            CancelaPedidoUC cancelaPedidoUC,
                            PagaPedidoUC pagaPedidoUC){
        this.submetePedidoUC = submetePedidoUC;
        this.recuperaStatusPedidoUC = recuperaStatusPedidoUC;
        this.recuperaPedidosEntreguesUC = recuperaPedidosEntreguesUC;
        this.cancelaPedidoUC = cancelaPedidoUC;
        this.pagaPedidoUC = pagaPedidoUC;
    }

    public record ItemPedidoDTO(long idProduto, int quantidade) {}
    public record NovoPedidoDTO(String enderecoEntrega, List<ItemPedidoDTO> itens) {}

    /*
    exemplo para dar post no postman
    {
    "enderecoEntrega": "Av. Ipiranga, 6681 - Porto Alegre",
    "itens": [
        { "idProduto": 1, "quantidade": 1 },
        { "idProduto": 2, "quantidade": 2 }
    ]
    }
     */
    @PostMapping("/submetePedido")
    @CrossOrigin("*")
    public ResponseEntity<?> submetePedido(@RequestBody NovoPedidoDTO dto) {
        try {
            //poe como "9001" por enquanto o cpf do cliente
            var resultado = submetePedidoUC.run("9001", dto.enderecoEntrega(), dto.itens());
            return ResponseEntity.ok(resultado);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PostMapping("/cancelaPedido/{id}")
    @CrossOrigin("*")
    public ResponseEntity<String> cancelaPedido(@PathVariable("id") long pedidoId){
        try {
            cancelaPedidoUC.run(pedidoId);
            return ResponseEntity.ok("Pedido cancelado com sucesso");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PostMapping("/pagaPedido/{id}")
    @CrossOrigin("*")
    public ResponseEntity<String> pagaPedido(@PathVariable("id") long pedidoId){
        try {
            pagaPedidoUC.run(pedidoId);
            return ResponseEntity.ok("Pedido pago com sucesso");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/recuperaStatusPedido/{id}")
    @CrossOrigin("*")
    public ResponseEntity<Status> recuperaStatusPedido(@PathVariable(value = "id") long id){
        Status statusPedido = recuperaStatusPedidoUC.run(id);

        if (statusPedido == null){
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(statusPedido);
    }

    @GetMapping("/entregues")
    @CrossOrigin("*")
    public ResponseEntity<List<Pedido>> recuperaPedidosEntregues(
    @RequestParam("dataInicial") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime dataInicial,
    @RequestParam("dataFinal") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime dataFinal) {

        if (dataInicial.isAfter(dataFinal)){
            return ResponseEntity.badRequest().build();
        }

        List<Pedido> pedidosEntregues = recuperaPedidosEntreguesUC.run(dataInicial, dataFinal);

        if (pedidosEntregues == null || pedidosEntregues.isEmpty()){
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(pedidosEntregues);
    }
}
