package com.endPoint;

import java.util.HashMap;
import java.util.Map;

import org.springframework.boot.actuate.endpoint.annotation.Endpoint;
import org.springframework.boot.actuate.endpoint.annotation.ReadOperation;
import org.springframework.stereotype.Component;

@Endpoint(id="getInfo")
@Component
public class ActuatorClass {

	@ReadOperation
	public Map<String, String> info() {
		Map<String ,String > map=new HashMap<>();
		map.put("name", "swapnil");
		map.put("age", "20");
		map.put("college", "DYPTC");
		return map;
	}
	
}
		