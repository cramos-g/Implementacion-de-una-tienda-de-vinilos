package dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;

import modelo.Usuario;

public class UsuarioDAO {
	public static void guardar(Usuario u)
	{
		try (Session sesion = HibernateUtil.getSessionFactory().openSession())
		{
			Transaction t = sesion.beginTransaction();
			try {
				sesion.persist(u);
				t.commit();
			} catch (Exception e)
			{
				t.rollback();
				throw (e);
			}
		} catch (Exception e)
		{
			throw new IllegalStateException("Error al guardar el usuario con nombre: "+u.getNombre(), e);
		}
	}
	
	public static void borrar(int id) // Primero borrar pedidos
	{
		try (Session sesion = HibernateUtil.getSessionFactory().openSession())
		{
			Transaction t = sesion.beginTransaction();
			try {
				Usuario u = sesion.get(Usuario.class, id);
				if (u != null)
					sesion.remove(u);
				t.commit();
			} catch (Exception e)
			{
				t.rollback();
				throw (e);
			}
		} catch (Exception e)
		{
			throw new IllegalStateException("Error al borrar el usuario con id: "+id, e);
		}
	}
	
	public static void actualizar(Usuario u) // Primero hay que modificar los parametros
	{
		try (Session sesion = HibernateUtil.getSessionFactory().openSession())
		{
			Transaction t = sesion.beginTransaction();
			try {
				sesion.merge(u);
				t.commit();
			} catch (Exception e)
			{
				t.rollback();
				throw (e);
			}
		} catch (Exception e)
		{
			throw new IllegalStateException("Error al actualizar el usuario con nombre: "+u.getNombre(), e);
		}
	}
	
	public static List<Usuario> listarTodos() 
	{
		try (Session sesion = HibernateUtil.getSessionFactory().openSession()){
			return(sesion.createQuery("FROM Usuario", Usuario.class).getResultList());
		} catch (Exception e)
		{
			throw new IllegalStateException("Error al listar los usuarios.", e);
		}
	}
	
	public static Usuario buscarPorId(int id)
	{
		try (Session sesion = HibernateUtil.getSessionFactory().openSession()){
			return (sesion.get(Usuario.class, id));
		} catch (Exception e)
		{
			throw new IllegalStateException("Error al buscar el usuario con id:"+ id, e);
		}
	}
	
	public static Usuario buscarPorEmail(String email)
	{
		try (Session sesion = HibernateUtil.getSessionFactory().openSession()){
			return (sesion.createQuery(
					"FROM Usuario u WHERE u.email = :email", Usuario.class)
					.setParameter("email", email)
					.uniqueResult());
		} catch (Exception e)
		{
			throw new IllegalStateException("Error al buscar el usuario con email:"+ email, e);
		}
	}
}
