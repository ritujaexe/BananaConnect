package com.BanaKart.BanaKart.repo;
import com.BanaKart.BanaKart.model.Domain.CompanyRequest; import org.springframework.data.jpa.repository.JpaRepository; import java.util.List;
public interface CompanyRequestRepo extends JpaRepository<CompanyRequest,Long> { }
