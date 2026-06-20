package com.ashok.it.mymartuserservice.Repository;

import com.ashok.it.mymartuserservice.Entity.Address;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AddressRepository extends JpaRepository<Address, Long> {

    List<Address> findByUserId(Long userId);

    void deleteByUserId(Long userId);
}
