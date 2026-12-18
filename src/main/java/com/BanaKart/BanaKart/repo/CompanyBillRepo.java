package com.BanaKart.BanaKart.repo;
import com.BanaKart.BanaKart.model.Domain.CompanyBill; import org.springframework.data.jpa.repository.JpaRepository; import java.util.List;
public interface CompanyBillRepo extends JpaRepository<CompanyBill,Long> { }
