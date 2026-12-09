package dao;

import java.util.List;

import org.hibernate.Session;

import modelo.Categoria;

public class CategoriaDAO {
	// Este DAO no actualiza, crea o borra. Las categorías se gestionan mediante el script.
	
	public static List<Categoria> listarTodas() 
	{
		try (Session sesion = HibernateUtil.getSessionFactory().openSession()){
			return(sesion.createQuery("FROM Categoria", Categoria.class).getResultList());
		} catch (Exception e)
		{
			throw new IllegalStateException("Error al listar las categorías.", e);
		}
	}
	
	public static Categoria buscarPorId(int id)
	{
		try (Session sesion = HibernateUtil.getSessionFactory().openSession()){
			return (sesion.get(Categoria.class, id));
		} catch (Exception e)
		{
			throw new IllegalStateException("Error al buscar la categoría con id:"+ id, e);
		}
	}
}
