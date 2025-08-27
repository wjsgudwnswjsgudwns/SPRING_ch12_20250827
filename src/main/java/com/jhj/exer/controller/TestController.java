package com.jhj.exer.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class TestController {

	@RequestMapping(value = "/")
	public String hello() {
		
		return "hello"; // 반환하는 문자열 -> 실제 실행되는 jsp 파일
	}
	
	@RequestMapping(value = "/record/kbo")
	public String kbo(Model model) {
		//kbo.jsp가 받을 데이터를 model 객체로 전달
		String rank1 = "LG"; // DB에서 가져온 데이터
		String rank2 = "한화"; // DB에서 가져온 데이터
		model.addAttribute("rank1", rank1);
		//([view(jsp)에서 사용하는 데이터 이름 문자열,[Object 타입 -> 실제 보내주는 데이터]]
		model.addAttribute("rank2", rank2);
		
		return "record/kbo"; // 반환하는 문자열 -> 실제 실행되는 jsp 파일
	}
	
	@RequestMapping(value = "/record/mlb")
	public ModelAndView mlb() {
		
		String rank1 = "LA"; // DB에서 가져온 데이터
		String rank2 = "SF"; // DB에서 가져온 데이터
		
		ModelAndView mv = new ModelAndView();
		mv.addObject("rank1", rank1); //model 객체에 데이터 보내기
		mv.addObject("rank2", rank2); //model 객체에 데이터 보내기
		
		mv.setViewName("record/mlb"); // view(jsp)의 이름 설정
		
		return mv; // 반환하는 문자열 -> 실제 실행되는 jsp 파일
	}
}
