package com.example.tp5impl1.beans;

import com.example.tp5.entities.Produit;
import com.example.tp5.metier.ICatalogueLocal;
import jakarta.ejb.EJB;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Named;

import java.io.Serializable;
import java.util.List;

@Named("catalogueBean")
@RequestScoped
public class Catalogue implements Serializable {

    @EJB
    private ICatalogueLocal metier;

    private Produit produit = new Produit();

    // --- Actions ---

    public List<Produit> getProduits() {
        return metier.getAllProduits();
    }

    public String ajouter() {
        metier.addProduit(produit);
        produit = new Produit();
        return "catalogue?faces-redirect=true";
    }

    public String supprimer(Long id) {
        metier.removeProduit(id);
        return "catalogue?faces-redirect=true";
    }


    public Produit getProduit() {
        return produit;
    }

    public void setProduit(Produit produit) {
        this.produit = produit;
    }
}