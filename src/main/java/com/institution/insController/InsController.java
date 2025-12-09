package com.institution.insController;

import java.util.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.institution.insEntity.Institution;
import com.institution.insService.InsService;

@CrossOrigin("*")
@RequestMapping("/institution")
@RestController
public class InsController {

	@Autowired
	InsService is;
	
	@PostMapping(value = "postData")
	public String postData(@RequestBody List<Institution> i) {
		return is.postData(i);
	}
	
	@PostMapping(value = "postData1")
	public String postData1(@RequestBody Institution i) {
		return is.postData1(i);
	}
	
	@GetMapping(value = "getData")
	public List<Institution> getData(){
		return is.getData();
	}
	
	@GetMapping(value = "getData1/{i}")
	public Institution getData1(@PathVariable Integer i) {
		return is.getData1(i);
	}
	
	@PutMapping(value = "updateData/{a}")
	public String updateData(@RequestBody Institution i, @PathVariable Integer a) {
		return is.updateData(i,a);
	}
	
	@PatchMapping(value = "updateData1/{a}")
	public String updateData1(@RequestBody Institution i, @PathVariable Integer a) {
		return is.updateData1(i, a);
	}
	
	@DeleteMapping(value = "deleteData/{a}")
	public String deleteData(@PathVariable Integer a) {
		return is.deleteData(a);
	}
	
	@DeleteMapping(value = "deleteData1")
	public String deleteData1() {
		return is.deleteData1();
	}
	
	@GetMapping(value = "maxFees")
	public Integer maxFees() {
		return is.maxFees();
	}
	
	@GetMapping(value = "maxInsFees")
	public Institution maxInsFees() {
		return is.maxInsFees();
	}
	
	@GetMapping(value = "studentNames")
	public List<String> studentNames(){
		return is.studentNames();
	}
	
	@GetMapping(value = "getDpt/{a}")
	public List<Institution> getDpt(@PathVariable String a){
		return is.getDpt(a);
	}
	
	@GetMapping(value = "getInsFeesInRange/{a}/{b}")
	public List<Institution> getInsFeesInRange(@PathVariable Integer a, @PathVariable Integer b){
		return is.getInsFeesInRange(a,b);
	}
	
	@GetMapping(value = "getCount/{a}/{b}")
	public Long getCount(@PathVariable String a, @PathVariable String b){
		return is.getCount(a,b);
	}
	
	@GetMapping(value = "getMaxFees")
	public Integer getMaxFees() {
		return is.getMaxFees();
	}
	
	@GetMapping(value = "getMaxFeesIns")
	public Institution getMaxFeesIns() {
		return is.getMaxFeesIns();
	}
	
	@GetMapping(value = "getInsAge")
	public List<Institution> getInsAge(){
		return is.getInsAge();
	}
	
	@GetMapping(value = "getFeesIns1/{a}")
	public List<Institution> getFeesIns1(@PathVariable Integer a){
		return is.getFeesIns1(a);
	}
	
	@GetMapping(value = "getFeesIns2/{a}/{b}")
	public List<Institution> getFeesIns2(@PathVariable Integer a, @PathVariable Integer b){
		return is.getFeesIns2(a,b);
	}
	
	@GetMapping(value = "getAll")
	public List<Institution> getAll(){
		return is.getAll();
	}
	
	@GetMapping(value = "get2maxFeesIns")
	public Institution get2maxFeesIns() {
		return is.get2maxFeesIns();
	}
	
	@GetMapping(value = "maxFee")
	public Integer maxFee() {
		return is.maxFee();
	}
	
	@GetMapping(value = "maxFeeIns")
	public Institution maxFeeIns() {
		return is.maxFeeIns();
	}
	
	@GetMapping(value = "getInsbetweenAge/{a}/{b}")
	public List<Institution> getInsbetweenAge(@PathVariable Integer a, @PathVariable Integer b){
		return is.getInsbetweenAge(a,b);
	}
	
	@GetMapping(value = "getInsbetweenFee")
	public List<Institution> getInsbetweenFee(@RequestParam Integer a, @RequestParam Integer b){
		return is.getInsbetweenFee(a,b);
	}
	
	@GetMapping(value = "getInsbetweenFee1")
	public List<Institution> getInsbetweenFee1(@RequestParam Integer a, @RequestParam Integer b){
		return is.getInsbetweenFee1(a, b);
	}
	
	@GetMapping(value = "getInsFee1")
	public List<Institution> getInsFee1(@RequestParam Integer a){
		return is.getInsFee1(a);
	}
	
}
