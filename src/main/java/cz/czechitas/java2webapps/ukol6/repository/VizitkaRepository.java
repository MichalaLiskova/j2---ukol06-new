package cz.czechitas.java2webapps.ukol6.repository;

import cz.czechitas.java2webapps.ukol6.entity.Vizitka;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository

public interface VizitkaRepository extends CrudRepository<Vizitka, Integer> {
    Vizitka getById(Integer id);
}


//Crud - je základní typ cz.czechitas.java2webapps.ukol6.repository s kterým mohu pracovat
//toto je pro přístup do databáze