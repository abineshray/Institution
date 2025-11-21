package com.institution.insRepository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.institution.insEntity.Institution;

public interface InsRepository extends JpaRepository<Institution, Integer>{
	
	@Query(value = "select max(Fees) from institution.`institution details`", nativeQuery = true)
	public Integer getMaxFees();
	
	@Query(value = "select * from institution.`institution details` where fees = (select max(fees) from institution.`institution details`)", nativeQuery = true)
	public Institution getMaxFeesIns();
	
	@Query(value = "select * from institution.`institution details` where age = 23", nativeQuery = true)
	public List<Institution> getInsAge();
	
	@Query(value = "select * from institution.`institution details` where fees > ?1", nativeQuery = true)
	public List<Institution> getFeesIns1(Integer a);
	
	@Query(value = "select * from institution.`institution details` where fees between ?1 and ?2", nativeQuery = true)
	public List<Institution> getFeesIns2(Integer a, Integer b);
	
	@Query(value = "select i from Institution i")
	public List<Institution> getAll();
	
	@Query(value = "Select i3 from Institution i3 where i3.fees = (SELECT MAX(i.fees) FROM Institution i WHERE i.fees < (SELECT MAX(i2.fees) FROM Institution i2))")
	public Institution get2maxFeesIns();
	
	@Query(value = "Select i2.fees from Institution i2 where fees = (select max(i.fees) from Institution i)")
	public Integer maxFee();
	
	@Query(value = "select i2 from Institution i2 where fees = (select max(i.fees) from Institution i)")
	public Institution maxFeeIns();
	
	@Query(value = "select i from Institution i where i.age between ?1 and ?2")
	public List<Institution> getInsbetweenAge(Integer a, Integer b);
	
	@Query(value = "select i from Institution i where i.fees between ?1 and ?2")
	public List<Institution> getInsbetweenFee(Integer a, Integer b);

	@Query(value = "select * from institution.`institution details` where fees between ?1 and ?2", nativeQuery = true)
	public List<Institution> getInsbetweenFee1(Integer a, Integer b);

	@Query(value = "select * from institution.`institution details` where fees = :a", nativeQuery = true)
	public List<Institution> getInsFee1(@Param("a") Integer a);
	
	
}
