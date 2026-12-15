package dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;

import modelo.Vinilo;

public class ViniloDAO {
	public static void guardar(Vinilo v) // Hay que validar primero que no exista con ese id
	{
		try (Session sesion = HibernateUtil.getSessionFactory().openSession())
		{
			Transaction t = sesion.beginTransaction();
			try {
				sesion.persist(v);
				t.commit();
			} catch (Exception e)
			{
				t.rollback();
				throw (e);
			}
		} catch (Exception e)
		{
			throw new IllegalStateException("Error al guardar el vinilo con id: "+v.getId(), e);
		}
	}
	
	public static void borrar(int id) // No se puede borrar si existe en LineaPedido
	{
		try (Session sesion = HibernateUtil.getSessionFactory().openSession())
		{
			Transaction t = sesion.beginTransaction();
			try {
				Vinilo v = sesion.get(Vinilo.class, id);
				if (v != null)
					sesion.remove(v);
				t.commit();
			} catch (Exception e)
			{
				t.rollback();
				throw (e);
			}
		} catch (Exception e)
		{
			throw new IllegalStateException("Error al borrar el vinilo con id: "+id, e);
		}
	}
	
	public static void actualizar(Vinilo v) // Primero hay que modificar los parámetros
	{
		try (Session sesion = HibernateUtil.getSessionFactory().openSession())
		{
			Transaction t = sesion.beginTransaction();
			try {
				sesion.merge(v);
				t.commit();
			} catch (Exception e)
			{
				t.rollback();
				throw (e);
			}
		} catch (Exception e)
		{
			throw new IllegalStateException("Error al actualizar el vinilo con id: "+v.getId(), e);
		}
	}
	
	public static List<Vinilo> listarTodos() 
	{
		try (Session sesion = HibernateUtil.getSessionFactory().openSession()){
			return(sesion.createQuery("FROM Vinilo v JOIN FETCH v.categoria", Vinilo.class)
					.getResultList());
		} catch (Exception e)
		{
			throw new IllegalStateException("Error al listar los vinilos.", e);
		}
	}
	
	public static Vinilo buscarPorId(int id)
	{
		try (Session sesion = HibernateUtil.getSessionFactory().openSession()){
			return (sesion.createQuery("FROM Vinilo v JOIN FETCH v.categoria c WHERE v.id = :id", Vinilo.class)
					.setParameter("id", id)
					.uniqueResult());
		} catch (Exception e)
		{
			throw new IllegalStateException("Error al buscar el vinilo con id:"+ id, e);
		}
	}
	
	public static List<Vinilo> buscarPorCategoria(int idCategoria)
	{
		try (Session sesion = HibernateUtil.getSessionFactory().openSession())
		{
			return (sesion.createQuery(
					"FROM Vinilo v JOIN FETCH v.categoria c WHERE c.id = :idCategoria", Vinilo.class)
					.setParameter("idCategoria", idCategoria)
					.getResultList());
		} catch (Exception e)
		{
			throw new IllegalStateException("Error al buscar por categoria con id: "+idCategoria, e);
		}
	}
	
	public static List<Vinilo> buscarPorTexto(String texto)
	{
		try (Session sesion = HibernateUtil.getSessionFactory().openSession())
		{
			return (sesion.createQuery(
					"FROM Vinilo v JOIN FETCH v.categoria c " +
			        "WHERE LOWER(v.nombre) LIKE :texto OR LOWER(v.artista) LIKE :texto", Vinilo.class)
					.setParameter("texto", "%" + texto.toLowerCase() + "%")
					.getResultList());
		} catch (Exception e)
		{
			throw new IllegalStateException("Error al buscar por categoria por texto: "+texto, e);
		}
	}
}
