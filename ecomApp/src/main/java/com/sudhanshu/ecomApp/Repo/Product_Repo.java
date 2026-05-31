package com.sudhanshu.ecomApp.Repo;

import com.sudhanshu.ecomApp.Model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Product_Repo extends JpaRepository<Product,Integer> {
}
