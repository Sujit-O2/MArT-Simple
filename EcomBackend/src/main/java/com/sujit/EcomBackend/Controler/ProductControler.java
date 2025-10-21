package com.sujit.EcomBackend.Controler;

import com.sujit.EcomBackend.Services.servicesSystem;
import com.sujit.EcomBackend.components.Products;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
@RestController
@CrossOrigin
@RequestMapping("/api")
public class ProductControler {
    @Autowired
    servicesSystem ss;

    @RequestMapping("/products")
    public ResponseEntity<List<Products>> Getp() {

        return new ResponseEntity<>(ss.getValue(), HttpStatus.OK);
    }

    @GetMapping("/product/{pid}")
    public ResponseEntity<Products> GetProductById(@PathVariable int pid) {
        return new ResponseEntity<>(ss.GetValueById(pid),HttpStatus.OK);
    }

    @PostMapping("/product")
    public Products suj(@RequestPart Products product, @RequestPart MultipartFile imageFile) {
        try {
            Products p1p = ss.addproduct(product, imageFile);
            System.out.println(product);
            return p1p;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @PutMapping("/product/{id}")
    public ResponseEntity<String> pps(@PathVariable int id,@RequestPart Products product, @RequestPart MultipartFile imageFile) throws IOException {
        Products pp=ss.updateProduct(id,product,imageFile);
        if(pp!=null){
            return ResponseEntity.ok()
                    .body("Updated");
        }
        else{
            return ResponseEntity.badRequest()
                    .body("Error");
        }

    }

    @DeleteMapping("/product/{id}")
    public ResponseEntity<String> dele(@PathVariable int id) {
        Products p1=ss.GetValueById(id);
        if(p1!=null) {
            ss.deletePdct(p1);
            return ResponseEntity.ok()
                    .body("Deleted");

        }
        else {
            return ResponseEntity.badRequest()
                    .body("Deleted");
        }


    }

    @GetMapping("/product/{id}/image")
    public ResponseEntity<byte[]> gitImgBupid(@PathVariable int id) {
        Products pp = ss.GetValueById(id);
        byte[] imagefile = pp.getImgData();

        return ResponseEntity.ok()
                .body(imagefile);


    }
    @GetMapping("/products/search")
    public ResponseEntity<List<Products>> searching(@RequestParam String keyword){
        System.out.println("sujit swain");
        List<Products> pro=ss.SearchProducts(keyword);
        return ResponseEntity.ok()
                .body(pro);

    }
}

