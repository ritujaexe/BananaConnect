package com.BanaKart.BanaKart.repo;
import com.BanaKart.BanaKart.model.Domain.Driver; import org.springframework.data.jpa.repository.JpaRepository; import java.util.List;
public interface DriverRepo extends JpaRepository<Driver,Long> { }
