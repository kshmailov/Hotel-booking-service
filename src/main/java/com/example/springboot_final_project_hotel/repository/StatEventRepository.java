package com.example.springboot_final_project_hotel.repository;

import com.example.springboot_final_project_hotel.entity.StatEventDocument;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface StatEventRepository extends MongoRepository<StatEventDocument, String> {
}
