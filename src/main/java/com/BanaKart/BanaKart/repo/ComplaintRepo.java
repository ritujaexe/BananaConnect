package com.BanaKart.BanaKart.repo;
import com.BanaKart.BanaKart.model.Domain.Complaint; import org.springframework.data.jpa.repository.JpaRepository; import java.util.List;
public interface ComplaintRepo extends JpaRepository<Complaint,Long> { }
