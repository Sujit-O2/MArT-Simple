package com.sujit.EcomBackend.Services;

import com.sujit.EcomBackend.Repo.productRepo;
import com.sujit.EcomBackend.components.Products;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Service
public class servicesSystem {
    @Autowired
    productRepo pp;

    public List<Products> getValue(){
        return pp.findAll();

    }
    public Products GetValueById(int id){
        return pp.findById(id).orElse(new Products());
    }



    public Products addproduct(Products  pp, MultipartFile imgfile) throws IOException {
        pp.setImagename(imgfile.getOriginalFilename());
        pp.setImageT(imgfile.getContentType());
        pp.setImgData(imgfile.getBytes());
        this.pp.save(pp);
        return pp;
    }



    public void deletePdct(Products pp) {

        this.pp.delete(pp);
    }

    public Products updateProduct(int id, Products product, MultipartFile imageFile) throws IOException {
       product.setImgData(imageFile.getBytes());
       product.setImagename(imageFile.getOriginalFilename());
       product.setImageT(imageFile.getContentType());
        return pp.save(product);
    }

    public List<Products> SearchProducts(String keyword) {
        return  pp.findByBrand(keyword);
    }
}
