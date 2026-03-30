package com.urbancompany.clone.repository;

import com.urbancompany.clone.model.HomeService;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface HomeServiceRepository extends JpaRepository<HomeService, Long> {
    List<HomeService> findByCategoryId(Long categoryId);
}
