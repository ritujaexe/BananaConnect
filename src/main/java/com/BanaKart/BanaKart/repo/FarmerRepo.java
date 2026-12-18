package com.BanaKart.BanaKart.repo;
import com.BanaKart.BanaKart.model.Domain.Farmer; import org.springframework.data.jpa.repository.JpaRepository; import java.util.List;
public interface FarmerRepo extends JpaRepository<Farmer,Long> { }
