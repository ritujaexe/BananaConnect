package com.BanaKart.BanaKart.repo;
import com.BanaKart.BanaKart.model.Domain.Payment; import org.springframework.data.jpa.repository.JpaRepository; import java.util.List;
public interface PaymentRepo extends JpaRepository<Payment,Long> { }
