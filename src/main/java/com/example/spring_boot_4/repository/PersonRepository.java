package com.example.spring_boot_4.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.spring_boot_4.entity.Person;

@Repository
public interface PersonRepository extends JpaRepository<Person,Long> {

}
