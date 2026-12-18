package com.BanaKart.BanaKart.repo;
import com.BanaKart.BanaKart.model.Domain.User; import org.springframework.data.jpa.repository.JpaRepository; import java.util.List;
public interface UserRepo extends JpaRepository<User,Long> { }
