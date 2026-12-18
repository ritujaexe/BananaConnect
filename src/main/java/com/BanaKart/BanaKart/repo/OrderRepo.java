package com.BanaKart.BanaKart.repo;
import com.BanaKart.BanaKart.model.Domain.Order; import org.springframework.data.jpa.repository.JpaRepository; import java.util.List;
public interface OrderRepo extends JpaRepository<Order,Long> { }
