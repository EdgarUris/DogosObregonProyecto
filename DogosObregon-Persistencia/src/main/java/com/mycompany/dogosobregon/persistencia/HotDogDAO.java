/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.dogosobregon.persistencia;

import com.mycompany.dogosobregon.dominio.HotDog;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceException;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import java.util.Collections;
import java.util.List;

/**
 *
 * @author martinbl
 */
public class HotDogDAO implements IHotDogDAO {
    @Override
    public void guardar(HotDog hotdog, EntityManager em) {
        em.persist(hotdog);
    }

    @Override
    public void actualizar(HotDog hotdog, EntityManager em) {
        em.merge(hotdog);
    }

    @Override
    public HotDog buscarPorId(Long id, EntityManager em) {
        return em.find(HotDog.class, id);
    }

    @Override
    public void eliminar(Long id, EntityManager em) {
        HotDog hotdog = em.find(HotDog.class, id);
        if (hotdog != null) {
            em.remove(hotdog);
        }
    }

    @Override
    public List<HotDog> buscarTodos(EntityManager em) {
        try{
            CriteriaBuilder cb = em.getCriteriaBuilder();
            CriteriaQuery cq = cb.createQuery(HotDog.class);
            Root<HotDog> root = cq.from(HotDog.class);
            
            cq.select(root);
            List<HotDog> lista = em.createQuery(cq).getResultList();
            return lista;
        }
        catch(PersistenceException e){
            System.out.println("Error consultando dogos: "+ e.getMessage());
            return Collections.emptyList();
        }
        catch(Exception e){
            System.out.println("Error inesperado");
            return Collections.emptyList();
        }
    }
}
