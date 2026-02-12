package database.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import database.model.UsuarioModel;

public class UsuarioDAO {
	
	private String comandoSelectAll = "select * from public.tb_usuarios";
	
	private String comandoInsert = "insert into public.tb_usuarios(usuario, senha) values(?, ?)";
	
	private String comandoDelete = "delete from public.tb_usuarios where id = ?";
	
	private String comendoUpdate = "update public.tb_usuarios set senha = ? where usuario = ?";
	
	private Connection conexao;
	
	public UsuarioDAO(Connection conexao) throws SQLException {
		this.conexao = conexao;	}
	
	public int insert(UsuarioModel usuarioModel) throws SQLException {
		try (PreparedStatement pstInsert = conexao.prepareStatement(comandoInsert)){
			
			pstInsert.clearParameters();
			pstInsert.setString(1, usuarioModel.getUsuario());
			pstInsert.setString(2, usuarioModel.getSenha());
			return pstInsert.executeUpdate(); 
			
		}
	}
	
	public ArrayList<UsuarioModel> selectAll() throws SQLException {
        ArrayList<UsuarioModel> listaLocal = new ArrayList<>(); 
        
        try (PreparedStatement pstSelectAll = conexao.prepareStatement(comandoSelectAll);
             ResultSet resultado = pstSelectAll.executeQuery()) {
            
            while(resultado.next()) {
                UsuarioModel usuarioModel = new UsuarioModel();
                usuarioModel.setId(resultado.getInt("id"));
                usuarioModel.setUsuario(resultado.getString("usuario"));
                usuarioModel.setSenha(resultado.getString("senha"));
                
                listaLocal.add(usuarioModel);
            }
        }
        return listaLocal;
    }
	
	public int delete(final int id) throws SQLException {
		try(PreparedStatement pstDelete = conexao.prepareStatement(comandoDelete)){
			
			pstDelete.clearParameters();
			pstDelete.setInt(1, id);
			return pstDelete.executeUpdate();
			
		}
	}
	
	public int update(final String senhaUsuarioNova, final String usuarioWhere) throws SQLException {
		try(PreparedStatement pstUpdate = conexao.prepareStatement(comendoUpdate)){
		
			pstUpdate.clearParameters();
			pstUpdate.setString(1, senhaUsuarioNova);
			pstUpdate.setString(2, usuarioWhere);
			return pstUpdate.executeUpdate();
			
		}
		
	}

}
