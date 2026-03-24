/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.dogosobregon.persistencia;

import com.mycompany.dogosobregon.dominio.Cliente;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import java.time.LocalDate;
import java.util.List;

/**
 *
 * @author martinbl
 */
public class ClienteDAO implements IClienteDAO {
    @Override
    public void guardar(Cliente cliente, EntityManager em) {
        em.persist(cliente);
    }

    @Override
    public void actualizar(Cliente cliente, EntityManager em) {
        em.merge(cliente);
    }

    @Override
    public Cliente buscarPorId(Long id, EntityManager em) {
        return em.find(Cliente.class, id);
    }

    @Override
    public void eliminar(Long id, EntityManager em) {
        Cliente cliente = em.find(Cliente.class, id);
        if (cliente != null) {
            em.remove(cliente);
        }
    }

    @Override
    public Cliente buscarPorNombre(String nombre, EntityManager em) {
        TypedQuery<Cliente> query = em.createNamedQuery("Cliente.buscarPorNombre", Cliente.class);
        query.setParameter("nombre", nombre);
        return query.getSingleResult();
    }
    
    public List<Cliente> buscarNacidosDespuesDe(LocalDate fecha, EntityManager em){
        TypedQuery<Cliente> query = em.createNamedQuery("Cliente.buscarNacidosDespuesDe", Cliente.class);
        query.setParameter("fecha", fecha);
        return query.getResultList();
    }
    
    public List<Cliente> buscarConRecomendador(EntityManager em){
        TypedQuery<Cliente> query = em.createNamedQuery("Cliente.buscarConRecomendador", Cliente.class);
        return query.getResultList();
    }

    @Override
    public List<Cliente> buscarTodos(EntityManager em) {
        TypedQuery<Cliente> query = em.createQuery("SELECT c FROM CLIENTE c ORDER BY c.id", Cliente.class);
        query.setMaxResults(100);
        return query.getResultList();
    }
}
