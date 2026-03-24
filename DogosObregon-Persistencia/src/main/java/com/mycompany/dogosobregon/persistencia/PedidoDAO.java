/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.dogosobregon.persistencia;

import com.mycompany.dogosobregon.dominio.Pedido;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceException;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import java.util.Collections;
import java.util.List;

/**
 *
 * @author martinbl
 */
public class PedidoDAO implements IPedidoDAO{
    @Override
    public void guardar(Pedido pedido, EntityManager em) {
        em.persist(pedido);
    }

    @Override
    public void actualizar(Pedido pedido, EntityManager em) {
        em.merge(pedido);
    }

    @Override
    public Pedido buscarPorId(Long id, EntityManager em) {
        return em.find(Pedido.class, id);
    }

    @Override
    public void eliminar(Long id, EntityManager em) {
        // Buscamos la instancia manejada antes de eliminar
        Pedido pedido = em.find(Pedido.class, id);
        if (pedido != null) {
            em.remove(pedido);
        }
    }

    @Override
    public List<Pedido> buscarTodos(EntityManager em) {
        try{
            CriteriaBuilder cb = em.getCriteriaBuilder();
            CriteriaQuery cq = cb.createQuery(Pedido.class);
            Root<Pedido> root = cq.from(Pedido.class);
            
            cq.select(root);
            TypedQuery<Pedido> query = em.createQuery(cq);
            query.setMaxResults(100);
            
            List<Pedido> lista = query.getResultList();
            return lista;
        }
        catch(PersistenceException e){
            System.out.println("Error consultando pedidos: "+ e.getMessage());
            return Collections.emptyList();
        }
        catch(Exception e){
            System.out.println("Error inesperado");
            return Collections.emptyList();
        }
    }
}
