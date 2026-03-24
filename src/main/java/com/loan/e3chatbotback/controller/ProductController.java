package com.loan.e3chatbotback.controller;

import com.fasterxml.jackson.annotation.JsonView;
import com.loan.e3chatbotback.dao.ProductDao;
import com.loan.e3chatbotback.model.AppUser;
import com.loan.e3chatbotback.model.Product;
import com.loan.e3chatbotback.security.IsAdmin;
import com.loan.e3chatbotback.security.IsUser;
import com.loan.e3chatbotback.view.ProductView;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@CrossOrigin
public class ProductController {

    @Autowired
    protected ProductDao productDao;

    @GetMapping("/product/list")
    @JsonView(ProductView.class)
    //@PreAuthorize("hasAnyRole('ADMIN','USER')")
    @IsUser
    public ResponseEntity<List<Product>> getAll() {

        return new ResponseEntity<>(productDao.findAll(), HttpStatus.OK);
        //return ResponseEntity.ok(productDao.findAll()); //identique
    }

    @GetMapping("/product/{id}")
    @JsonView(ProductView.class)
    @IsUser
    public ResponseEntity<Product> get(@PathVariable int id) {

        Optional<Product> optionalProduct = productDao.findById(id);

        //si l'id de l'utilisateur n'existe pas en BDD on retourne un code 404
        if(optionalProduct.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        //on retourne l'utilisateur
        return new ResponseEntity<>(optionalProduct.get(), HttpStatus.OK);

        //equivalent expressJS : res.status(200).sendJson(product)

    }

    @DeleteMapping("/product/{id}")
    @IsAdmin
    public ResponseEntity<Void> delete(@PathVariable int id) {

        Optional<Product> optionalProduct = productDao.findById(id);

        //si l'id de l'utilisateur n'existe pas en BDD on retourne un code 404
        if(optionalProduct.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        productDao.deleteById(id);

        return new ResponseEntity<>(HttpStatus.NO_CONTENT);

    }

    @PostMapping("/product")
    @JsonView(ProductView.class)
    @IsAdmin
    public ResponseEntity<Product> create(@RequestBody Product product) {

        productDao.save(product);

        return new ResponseEntity<>(product, HttpStatus.CREATED);
    }

    @PutMapping("/product/{id}")
    @IsAdmin
    public ResponseEntity<Void> update(
            @PathVariable int id,
            @RequestBody Product productToBeUpdated) {

        //on force l'id à être le meme que celui de l'URL
        productToBeUpdated.setId(id);

        //on recupere l'enregistrement actuel en base de données
        Optional<Product> optionalProductDb = productDao.findById(id);

        //si la recette n'existe pas
        if(optionalProductDb.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        productDao.save(productToBeUpdated);

        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
