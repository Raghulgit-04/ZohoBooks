
package com.reconciliation_api.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.reconciliation_api.entity.Warehouse;
import org.springframework.stereotype.Repository;
@Repository
public interface WarehouseRepository extends JpaRepository<Warehouse, Long> {

}
