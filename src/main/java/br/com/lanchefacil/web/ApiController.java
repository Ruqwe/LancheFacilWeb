package br.com.lanchefacil.web;

import br.com.lanchefacil.model.*;
import br.com.lanchefacil.repository.*;
import br.com.lanchefacil.service.*;
import jakarta.servlet.http.HttpServletRequest;
import java.math.BigDecimal;
import java.util.*;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class ApiController {
    record Login(String login, String senha) { }
    record NovoProduto(String nome, BigDecimal preco, int idCategoria) { }
    record NovoCliente(String nome, String telefone) { }
    record Item(int idProduto, int quantidade) { }
    record NovoPedido(int idCliente, List<Item> itens) { }

    private final Repository<Produto> produtoRepo = new ProdutoJdbcRepository();
    private final Repository<Categoria> categoriaRepo = new CategoriaJdbcRepository();
    private final ProdutoService produtos = new ProdutoService(produtoRepo, categoriaRepo);
    private final ClienteService clientes = new ClienteService(new ClienteJdbcRepository());
    private final AutenticacaoService auth = new AutenticacaoService(new UsuarioJdbcRepository());
    private final PedidoJdbcRepository pedidos = new PedidoJdbcRepository();

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Login d, HttpServletRequest req) {
        Optional<Usuario> u = auth.autenticar(d.login(), d.senha());
        if (u.isEmpty()) return ResponseEntity.status(401).body(Map.of("erro", "Usuário ou senha inválidos"));
        req.getSession().setAttribute("usuario", u.get());
        req.changeSessionId();
        return ResponseEntity.ok(u.get());
    }
    @PostMapping("/logout")
    public void logout(HttpServletRequest req) { req.getSession().invalidate(); }

    @GetMapping("/categorias") public List<Categoria> categorias() { return categoriaRepo.listar(); }

    @GetMapping("/produtos") public List<Produto> produtos() { return produtos.listar(); }
    @PostMapping("/produtos") public Produto criar(@RequestBody NovoProduto d) {
        return produtos.cadastrar(d.nome(), d.preco(), d.idCategoria());
    }
    @PutMapping("/produtos/{id}") public Produto editar(@PathVariable int id, @RequestBody NovoProduto d) {
        return produtos.atualizar(id, d.nome(), d.preco(), d.idCategoria());
    }
    @DeleteMapping("/produtos/{id}") public void excluirProduto(@PathVariable int id) { produtos.excluir(id); }

    @GetMapping("/clientes") public List<Cliente> clientes() { return clientes.listar(); }
    @PostMapping("/clientes") public Cliente criar(@RequestBody NovoCliente d) {
        return clientes.cadastrar(d.nome(), d.telefone());
    }
    @PutMapping("/clientes/{id}") public Cliente editar(@PathVariable int id, @RequestBody NovoCliente d) {
        return clientes.atualizar(id, d.nome(), d.telefone());
    }
    @DeleteMapping("/clientes/{id}") public void excluirCliente(@PathVariable int id) { clientes.excluir(id); }

    @PostMapping("/pedidos")
    public Map<String, Object> pedido(@RequestBody NovoPedido d) {
        if (d.itens() == null || d.itens().isEmpty()) throw new IllegalArgumentException("Inclua um item");
        Pedido pedido = new Pedido(d.itens().stream().map(i -> new ItemPedido(
                produtoRepo.buscar(i.idProduto()).orElseThrow(() -> new IllegalArgumentException("Produto não encontrado")),
                i.quantidade())).toList());
        return Map.of("id", pedidos.salvar(d.idCliente(), pedido), "total", pedido.total());
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<?> invalido(IllegalArgumentException e) {
        return ResponseEntity.badRequest().body(Map.of("erro", e.getMessage()));
    }
    @ExceptionHandler(IllegalStateException.class)
    public ResponseEntity<?> falha(IllegalStateException e) {
        e.printStackTrace();
        return ResponseEntity.internalServerError().body(Map.of("erro", e.getMessage()));
    }
}
