package com.vikas.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.vikas.entity.Shipment;

@Repository
public interface ShipmentRepo extends JpaRepository<Shipment, Long>{

	@Query("SELECT s FROM Shipment s WHERE s.customer_id = :customer_id AND s.status = :status")
    List<Shipment> findShipmentsByCustomerAndStatus(@Param("customer_id") String customer_id, @Param("status") String status);
	@Query("SELECT s FROM Shipment s WHERE s.customer_id = :customer_id")
	List<Shipment> findAllByCustomer_id(@Param("customer_id") String customer_id);
	
	@Query("SELECT s FROM Shipment s WHERE s.driver_id = :driver_id")
	List<Shipment> findAllByDriver_id(@Param("driver_id")String driver_id);
	@Query("SELECT s FROM Shipment s WHERE s.driver_id = :driver_id AND s.status = :status")
	List<Shipment> findAllByDriver_idAndStatus(@Param("driver_id")String driver_id, @Param("status")String status);


}
