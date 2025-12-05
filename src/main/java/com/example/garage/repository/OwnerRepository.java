package com.example.garage.repository;

import java.util.List;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.stereotype.Repository;
import com.example.garage.models.Owner;

@Repository
public class OwnerRepository {

    @Autowired
    private MongoTemplate mongo;

    // get all owners from DB
    public List<Owner> getAllOwners() {
        return mongo.findAll(Owner.class);
    }

    // get owner by ID from DB
    public Owner getOwnerById(Long id) {
        return mongo.findById(id, Owner.class);
    }

    // add a new owner to DB
    public boolean addOwner(Owner owner) {
        Owner result = mongo.save(owner);
        return result != null;
    }

    // delete owner by ID from DB
    public boolean deleteOwnerById(Long id) {
        Query query = new Query();
        query.addCriteria(Criteria.where("id").is(id));
        Owner result = mongo.findAndRemove(query, Owner.class);
        return result != null;

    }
}