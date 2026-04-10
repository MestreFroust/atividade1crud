package br.ulbra.controller;
import br.ulbra.dao.UsuarioDAOimpl;
import br.ulbra.model.usuario;
import br.ulbra.service.UsuarioService;
import java.util.List;
public class UsuarioController {
private UsuarioService service;
public UsuarioController() {
this.service = new UsuarioService(new UsuarioDAOimpl());
}
public String cadastrar(String nome, String email) {
try {
usuario usuario = new usuario();
usuario.setNome(nome);
usuario.setEmail(email);
service.cadastrar(usuario);
return "Usuário cadastrado com sucesso";
} catch (Exception e) {
return "Erro:" + e.getMessage();
}
}
public List <usuario> listar() {
return service.listar();
}
public String atualizar(Long id, String nome, String email) {
try {
usuario usuario = new usuario(id, nome, email);
service.atualizar(usuario);
return "Atualizado com sucesso";
} catch (Exception e) {
return "Erro:" + e.getMessage();
}
}

public String deletar(Long id) {
try {
service.deletar(id);
return "Deletado com sucesso";
} catch (Exception e) {
return "Erro:" + e.getMessage();
}
}
}