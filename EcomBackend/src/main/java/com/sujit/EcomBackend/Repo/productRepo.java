package com.sujit.EcomBackend.Repo;

import com.sujit.EcomBackend.components.Products;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface productRepo extends JpaRepository<Products,Integer> {
    @Query("SELECT p from Products p WHERE "+
    "LOWER(p.name) LIKE LOWER(CONCAT('%' ,:keyword ,'%'))  ")
    public List<Products> findByBrand(String keyword);
//    JPQL

}
