 package com.oto.runner;

import java.text.SimpleDateFormat;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.oto.entity.Passport;
import com.oto.entity.Person;
import com.oto.repository.PassportRepository;
import com.oto.repository.PersonRepository;

@Component
public class MyRunner implements CommandLineRunner {

	
	
	@Autowired
	PersonRepository personRepo;
	
	@Autowired
	PassportRepository passportRepo;
	
	@Override
	public void run(String... args) throws Exception {
		Passport passport = new Passport();
		passport.setPassportNo(21119634L);
	    try {
	    	//converting  date to text is  SimpleDateFormat
	    	//converting text to date is Simple Line
	    	SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
	    	java.util.Date expireDate=sdf.parse("31-12-2034");
	    	passport.setExpireDate(expireDate);
	    }
	    catch(Exception ex) {
	    	ex.printStackTrace();
	    }
	    
	    Person person = new Person();
	    person.setId(112011L);//if we want to insert another id and another name with same passport it is not inserted because it doesn't allow the duplicate values
	    person.setPersonName("Anil");
	    person.setPassport(passport);
	    
	    personRepo.save(person);

	}

}
