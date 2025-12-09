package com.institution.insDao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import com.institution.insEntity.Institution;
import com.institution.insRepository.InsRepository;

@Repository
public class InsDao {

	@Autowired
	InsRepository ir;
	
	public String postData(List<Institution> i) {
		ir.saveAll(i);
		return "Posted Successfully";		
	}
	
	public List<Institution> getData(){
		return ir.findAll();
	}
	
	public String updateData(Institution i, Integer a) {
		Institution x = ir.findById(a).get();
		x.setName(i.getName());
		x.setAge(i.getAge());
		x.setGender(i.getGender());
		x.setDpt(i.getDpt());
		x.setLocation(i.getLocation());
		x.setFees(i.getFees());
		ir.save(x);
		return "Updated Successfully";		
	}
	
	public String updateData1(Institution i, Integer a) {
		Institution x = ir.findById(a).get();
		x.setName(i.getName());
		ir.save(x);
		return "Updated Successfully";	
	}
	
	public String deleteData(Integer a) {
		Institution x = ir.findById(a).get();
		ir.delete(x);
		return "Deleted Successfully";
	}
	
	public String deleteData1() {
		ir.deleteAll();
		return "Deleted Successfully";
	}
	
	public Integer getMaxFees() {
		return ir.getMaxFees();
	}
	
	public Institution getMaxFeesIns() {
		return ir.getMaxFeesIns();
	}
	
	public List<Institution> getInsAge(){
		return ir.getInsAge();
	}
	
	public List<Institution> getFeesIns1(Integer a){
		return ir.getFeesIns1(a);
	}
	
	public List<Institution> getFeesIns2(Integer a, Integer b){
		return ir.getFeesIns2(a,b);
	}
	
	public List<Institution> getAll(){
		return ir.getAll();
	}
	
	public Institution get2maxFeesIns() {
		return ir.get2maxFeesIns();
	}
	
	public Integer maxFee() {
		return ir.maxFee();
	}
	
	public Institution maxFeeIns() {
		return ir.maxFeeIns();
	}
	
	public List<Institution> getInsbetweenAge(Integer a, Integer b){
		return ir.getInsbetweenAge(a,b);
	}

	public List<Institution> getInsbetweenFee(Integer a, Integer b) {
		return ir.getInsbetweenFee(a,b);
	}

	public List<Institution> getInsbetweenFee1(Integer a, Integer b) {
		return ir.getInsbetweenFee1(a,b);
	}

	public List<Institution> getInsFee1(Integer a) {
		return ir.getInsFee1(a);
	}

	public String postData1(Institution i) {
		ir.save(i);
		return "Saved Successfully";
	}

	public Institution getData1(Integer i) {
		return ir.findById(i).get();
	}
	
}
