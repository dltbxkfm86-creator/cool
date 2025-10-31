package com.example.demo.api.model.service;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.example.demo.api.model.ado.CommentMapper;
import com.example.demo.api.model.dto.Comment;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ApiService {
	
	private final CommentMapper mapper;
	
	public String requestBusan(int pageNo) {
    	final String SERVICE_KEY = "?serviceKey=3ae66934ffeb3223041b82cedd0b6411c65d28cafa53ea2202c74bf358d2c9fa";
    	StringBuilder sb = new StringBuilder();
    	
    	sb.append("https://apis.data.go.kr/6260000/FoodService/getFoodKr");
    	sb.append(SERVICE_KEY);
    	sb.append("&pageNo="+ pageNo);
    	sb.append("&numOfRows=6");
    	sb.append("&resultType=json");
    	
    	URI uri = null;
    	try {
    		uri= new URI(sb.toString());
    	} catch(URISyntaxException e) {
    		e.printStackTrace();
    	}
    	String apiResponse = new RestTemplate().getForObject(uri, String.class);
    	return apiResponse;
    }
    
    public String requestBusanDetail(int num) {
    	final String SERVICE_KEY = "?serviceKey=3ae66934ffeb3223041b82cedd0b6411c65d28cafa53ea2202c74bf358d2c9fa&pageNo=1";
    	StringBuilder sb = new StringBuilder();
    	sb.append("https://apis.data.go.kr/6260000/FoodService/getFoodKr");
    	sb.append(SERVICE_KEY);
    	sb.append("&pageNo=1");
    	sb.append("&numOfRows=1");
    	sb.append("&resultType=json");
    	sb.append("&UC_SEQ="+num);
    	
    	URI uri = null;
    	try {
    		uri= new URI(sb.toString());
    	} catch(URISyntaxException e) {
    		e.printStackTrace();
    	}
    	String apiResponse = new RestTemplate().getForObject(uri, String.class);
    	return apiResponse;
    }
    
    public void saveComment(Comment comment) {
    	mapper.saveComment(comment);
    }
    
    public List<Comment> selectAll(Long seq) {
    	return mapper.selectComment(seq);
    }
}
