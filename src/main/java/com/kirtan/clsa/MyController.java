package com.kirtan.clsa;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MyController {
	
	private BooksRepository brepo;
	private RetValsRepository rrepo;
	
	public MyController(BooksRepository br, RetValsRepository rrp) {
		this.brepo = br;
		this.rrepo = rrp;
	}

	@GetMapping("/sendval")
	public RetVals insVals() {
		int id = 1026;
		int ida = 1;
		RetVals r = new RetVals();
		Books b = brepo.findById(id).get();
		RetVals rv = rrepo.findById(ida).get();
		String aa = b.toString();
		rv.setValsent(aa);
		rv.setSname("ServiceOne");
		rrepo.save(rv);
		r = rv;
		return r;
	}
}
