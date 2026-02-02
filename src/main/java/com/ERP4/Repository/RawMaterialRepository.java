package com.ERP4.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ERP4.Entity.RawMaterial;

@Repository
public interface RawMaterialRepository extends JpaRepository<RawMaterial, Integer> {

	Optional<RawMaterial> findBymaterialName(String materialName);

	Optional<RawMaterial> findBymaterialCode(String materialCode);

}
