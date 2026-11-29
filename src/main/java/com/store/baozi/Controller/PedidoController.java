package com.store.baozi.Controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.store.baozi.model.Cliente;
import com.store.baozi.model.Pedido;
import com.store.baozi.model.Produto;
import com.store.baozi.repository.ClienteRepository;
import com.store.baozi.repository.PedidoRepository;
import com.store.baozi.repository.ProdutoRepository;

@RestController
@RequestMapping({"/pedidos"})
public class PedidoController {

	private PedidoRepository repository;
	private ClienteRepository clienteRepository;
	private ProdutoRepository produtoRepository;
	PedidoController(PedidoRepository pedidoRepository, ClienteRepository clienteRepository, ProdutoRepository produtoRepository) {
		this.repository = pedidoRepository;
		this.clienteRepository = clienteRepository;
		this.produtoRepository = produtoRepository;
}
	
	@PostMapping
	public Pedido create(@RequestBody Pedido pedido) {
		Cliente cliente = clienteRepository.findById(pedido.getCliente().getId()).get();
		Produto produto = produtoRepository.findById(pedido.getProduto().getId()).get();

		pedido.setCliente(cliente);
		pedido.setProduto(produto);

		return repository.save(pedido);
	}
	
	@GetMapping(path = { "/{id}" })
	public ResponseEntity<?> findById(@PathVariable long id) {
		return repository.findById(id)
				.map(record -> ResponseEntity.ok().body(record))
				.orElse(ResponseEntity.notFound().build());
	}
	
	@GetMapping
	public List<?> findAll() {
		return repository.findAll();
	}
	
	@DeleteMapping(path = { "/{id}" })
	public ResponseEntity<?> delete(@PathVariable long id) {
		return repository.findById(id).map(record -> {
			repository.deleteById(id);
			return ResponseEntity.ok().build();
		}).orElse(ResponseEntity.notFound().build());
	}
	
}
