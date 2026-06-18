package com.ktdsuniversity.edu.members.web;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.ktdsuniversity.edu.members.service.MembersService;
import com.ktdsuniversity.edu.members.vo.MembersVO;
import com.ktdsuniversity.edu.members.vo.request.LoginVO;
import com.ktdsuniversity.edu.members.vo.request.RegistVO;
import com.ktdsuniversity.edu.members.vo.request.UpdateVO;
import com.ktdsuniversity.edu.members.vo.response.DuplicateResultVO;
import com.ktdsuniversity.edu.members.vo.response.SearchResultMVO;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

@Controller
public class MembersController {

	@Autowired
	private MembersService membersService;

	@ResponseBody
	@GetMapping("/regist/check/duplicate/{email}")
	public DuplicateResultVO doCheckDuplicateEmailAction(@PathVariable String email) {

		MembersVO membersVO = this.membersService.findMemberByEmail(email);
		DuplicateResultVO result = new DuplicateResultVO();

		result.setEmail(email);
		result.setDuplicate(membersVO != null);

		return result;
	}

	@GetMapping("/regist")
	public String viewRegistPage() {
		return "members/regist";
	}

	@PostMapping("/regist")
	public String doRegistAction(@Valid @ModelAttribute RegistVO registVO, BindingResult bindingResult, Model model) {

		if (bindingResult.hasErrors()) {

			model.addAttribute("inputData", registVO);
			return "members/regist";
		}

		boolean createResult = this.membersService.createNewMember(registVO);
		System.out.println("회원 가입 결과? " + createResult);

		return "redirect:/member";

	}

	@GetMapping("/member/view/{email}")
	public String viewMemberPage(@PathVariable String email, Model model) {
		MembersVO searchReuslt = this.membersService.findMemberByEmail(email);

		model.addAttribute("member", searchReuslt);
		return "members/view";
	}

	@GetMapping("/member/update/{email}")
	public String viewUpdatePage(@PathVariable String email, Model model) {
		MembersVO searchReuslt = this.membersService.findMemberByEmail(email);
		model.addAttribute("member", searchReuslt);
		return "members/update";
	}

	@PostMapping("/member/update/{email}")
	public String doUpdateAction(@PathVariable String email, UpdateVO updateVO) {
		updateVO.setEmail(email);
		boolean updateResult = this.membersService.updateMemberByEmail(updateVO);
		System.out.println("수정 결과? " + updateResult);
		return "redirect:/member/view/" + email;
	}

	@GetMapping("/member/delete")
	public String doDeleteAction(@RequestParam String email) {
		System.out.println("SASD" + email);
		boolean updateResult = this.membersService.deleteMemberByEmail(email);
		System.out.println("삭제 결과? " + updateResult);
		return "redirect:/regist";
	}

	@GetMapping("/member")
	public String viewListMember(Model model) {
		SearchResultMVO searchResultM = this.membersService.findAllMembers();

		List<MembersVO> list = searchResultM.getResult();

		int count = searchResultM.getCount();

		model.addAttribute("searchResultM", list);
		model.addAttribute("searchCountM", count);

		return "members/list";
	}

	@GetMapping("/login")
	public String viewLoginPage() {
		return "members/login";
	}

	@PostMapping("/login")
	public String doLoginAction(@Valid @ModelAttribute LoginVO loginVO, BindingResult bindingResult, Model model,
			@RequestParam(required = false, defaultValue = "/list") String go, HttpServletRequest request) {

		if (bindingResult.hasErrors()) {
			model.addAttribute("loginData", loginVO);
			return "members/login";
		}
		String userIp = request.getRemoteAddr();
		loginVO.setIp(userIp);

		MembersVO member = this.membersService.findMemberByEmailAndPassword(loginVO);

		request.getSession().invalidate();

		HttpSession session = request.getSession(true);
		session.setAttribute("__LOGIN_DATA__", member);

		return "redirect:" + go;
	}

}
