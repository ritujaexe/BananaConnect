package com.BanaKart.BanaKart.repo;
import com.BanaKart.BanaKart.model.Domain.Dealer; import org.springframework.data.jpa.repository.JpaRepository; import java.util.List;
public interface DealerRepo extends JpaRepository<Dealer,Long> { }
