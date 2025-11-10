package com.vehicleapp.repository;

import com.vehicleapp.entity.Vehicle;
import com.vehicleapp.enums.SubscriptionType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VehicleRepository extends JpaRepository<Vehicle, Long> {

    @Query("SELECT v FROM Vehicle v WHERE v.dealer.subscriptionType = :subscriptionType")
    List<Vehicle> findByDealerSubscriptionType(SubscriptionType subscriptionType);
}
