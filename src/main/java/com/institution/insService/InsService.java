package com.institution.insService;

import java.awt.print.Pageable;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import com.institution.insDao.InsDao;
import com.institution.insEntity.Institution;
import com.institution.insRepository.InsRepository;

@Service
public class InsService {

	@Autowired
	InsDao id;
	
	public String postData(List<Institution> i) {
		return id.postData(i);
	}
	
	public List<Institution> getData(){
		return id.getData();
	}
	
	public String updateData(Institution i, Integer a) {
		return id.updateData(i,a);
	}
	
	public String updateData1(Institution i, Integer a) {
		return id.updateData1(i, a);
	}
	
	public String deleteData(Integer a) {
		return id.deleteData(a);
	}
	
	public String deleteData1() {
		return id.deleteData1();
	}
	
	public Integer maxFees() {
		List<Institution> x = id.getData();
		
		Integer maxFee = x.stream()
				.map(y->y.getFees())
				.sorted(Comparator.reverseOrder())
				.findFirst()
				.get();
		
		return maxFee;
	}
	
	@Autowired
	InsRepository ir;
	
	public Institution maxInsFees() {
		List<Institution> x = ir.findAll();
		
		return x.stream()
				.sorted(Comparator.comparing(Institution :: getFees).reversed())
				.findFirst()
				.get();
	}
	
	public List<String> studentNames(){
		List<Institution> x = id.getData();
		
		return x.stream()
				.map(y->y.getName())
				.collect(Collectors.toList());
	}
	
	public List<Institution> getDpt(String a){
		List<Institution> x = ir.findAll();
		return x.stream()
				.filter(y-> y.getDpt().equalsIgnoreCase(a))
				.collect(Collectors.toList());
	}
	
	public List<Institution> getInsFeesInRange(Integer a, Integer b){
		List<Institution> x = id.getData();
		return x.stream()
				.filter(y->y.getFees()>a && y.getFees()<b)
				.collect(Collectors.toList());
	}
	
	public Long getCount(String a, String b){
		List<Institution> x = ir.findAll();
		
		return x.stream()
				.filter(y->y.getName().startsWith(a) || y.getName().endsWith(b))
				.count();
	}
	
	public Integer getMaxFees() {
		return id.getMaxFees();
	}
	
	public Institution getMaxFeesIns() {
		return id.getMaxFeesIns();
	}
	
	public List<Institution> getInsAge(){
		return id.getInsAge();
	}
	
	public List<Institution> getFeesIns1(Integer a){
		return id.getFeesIns1(a);
	}
	
	public List<Institution> getFeesIns2(Integer a, Integer b){
		return id.getFeesIns2(a,b);
	}
	
	public List<Institution> getAll(){
		return id.getAll();
	}
	
	public Institution get2maxFeesIns() {
		return id.get2maxFeesIns();
	}
	
	public Integer maxFee() {
		return id.maxFee();
	}
	
	public Institution maxFeeIns() {
		return id.maxFeeIns();
	}
	
	public List<Institution> getInsbetweenAge(Integer a, Integer b){
		return id.getInsbetweenAge(a,b);
	}

	public List<Institution> getInsbetweenFee(Integer a, Integer b) {
		return id.getInsbetweenFee(a,b);
	}

	public List<Institution> getInsbetweenFee1(Integer a, Integer b) {
		return id.getInsbetweenFee1(a,b);
	}

	public List<Institution> getInsFee1(Integer a) {
		return id.getInsFee1(a);
	}

	public String postData1(Institution i) {
		return id.postData1(i);
	}

	public Institution getData1(Integer i) {
		return id.getData1(i);
	}
	
}
