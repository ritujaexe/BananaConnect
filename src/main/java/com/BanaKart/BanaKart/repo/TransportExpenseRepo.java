package com.BanaKart.BanaKart.repo;
import com.BanaKart.BanaKart.model.Domain.TransportExpense; import org.springframework.data.jpa.repository.JpaRepository; import java.util.List;
public interface TransportExpenseRepo extends JpaRepository<TransportExpense,Long> { }
