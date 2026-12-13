package com.example.demo.repo;



import com.example.demo.model.shortentable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;


public interface urlrepo extends JpaRepository<shortentable,Integer> {

    @Query("select s.long_url from shortentable s where s.short_code=?1")
    Optional<String> findBycode(String code);
}
