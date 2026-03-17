package Fusion.Internship.Repository;

import Fusion.Internship.Entities.Orders;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrdersRepository extends JpaRepository<Orders, UUID> {
} 