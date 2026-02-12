package principal;

import java.sql.Connection;
import java.sql.SQLException;

import database.ConnectionFactory;
import database.dao.UsuarioDAO;

public class TesteCrud {

	public static void main(String[] args) {
		
		try {
			Connection conexao = ConnectionFactory.getConnection("localhost", "5432", "crud", "postgres", "05091207");
			if (conexao != null) {
				System.out.println("CONECTADO AO BANCO!");
				
				
				
				UsuarioDAO dao = new UsuarioDAO(conexao);
				/*int rowUpdated = dao.update("rh321", "rh");
				if(rowUpdated > 0) {
					System.out.println("Senha do usuário atualizado!!");
				}*/
				
				
				if (dao.delete(2) > 0) {
					System.out.println("Usuário deletado!");
				} else {
					System.out.println("Usuário não deletado!");
				}
				
				
				/*UsuarioModel usuarioModel = new UsuarioModel();
				usuarioModel.setUsuario("cliente");
				usuarioModel.setSenha("cliente123");
				
				UsuarioDAO dao = new UsuarioDAO(conexao);
				dao.insert(usuarioModel);
				
				ArrayList<UsuarioModel> listaResultado = dao.selectAll();
				for(UsuarioModel usuario : listaResultado) {
					System.out.println(usuario.toString());
				}*/
				
				conexao.close();
				
			} else {
				System.out.println("FALHA!");
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}

	}

}
