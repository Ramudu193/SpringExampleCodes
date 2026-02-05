package com.example.second;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public  class SalesDepartment implements Department1{
   
	@Override
	public void work() {
		System.out.println("Employee should work under sales department and match the target");
	}
}
