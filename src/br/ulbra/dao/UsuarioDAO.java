package br.ulbra.dao;
import br.ulbra.model.usuario;
import java.util.List;

public interface UsuarioDAO {
void salvar(usuario usuario);
List <usuario> listar();
usuario buscarPorId(Long id);
void atualizar(usuario usuario);
void deletar(Long id);
}