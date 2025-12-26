package com.kdk.app.social.controller;

import java.io.IOException;

import org.apache.commons.lang3.StringUtils;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.view.RedirectView;

import com.kdk.app.common.vo.ResponseCodeEnum;
import com.kdk.app.social.service.NaverLoginService;
import com.kdk.app.social.vo.kakao.KakaoUserAuthParamVo;
import com.kdk.app.social.vo.naver.NaverLoginCallbackReqVo;
import com.kdk.app.social.vo.naver.NaverLoginCallbackResVo;
import com.kdk.app.social.vo.naver.NaverLoginTokenParamVo;
import com.kdk.app.social.vo.naver.NaverLoginTokenResVo;
import com.kdk.app.social.vo.naver.NaverLogoutResVo;
import com.kdk.app.social.vo.naver.NaverUserAuthParamVo;
import com.kdk.app.social.vo.naver.NaverUserMeResVo;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * <pre>
 * -----------------------------------
 * 개정이력
 * -----------------------------------
 * 2025. 12. 26. 김대광	최초작성
 * </pre>
 *
 *
 * @author 김대광
 */
@Slf4j
@Tag(name = "naverLogin", description = "네이버 로그인 API")
@RestController
@RequestMapping("/social/naver/login")
@RequiredArgsConstructor
public class NaverLoginController {

	private final NaverLoginService naverLoginService;

	@Operation(summary = "네이버 로그인 요청", hidden = true)
	@GetMapping("/auth")
	public RedirectView auth() {
		String url = naverLoginService.getOauthauthorizeUrl();
		return new RedirectView(url);
	}

	@Operation(summary = "네이버 로그인 콜백")
	@GetMapping(value = "/callback", produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<NaverLoginCallbackResVo> callback(NaverLoginCallbackReqVo reqVo) {
		NaverLoginCallbackResVo resVo = new NaverLoginCallbackResVo();

		log.debug("{}", reqVo);

		if ( !StringUtils.isBlank(reqVo.getCode()) ) {
			resVo.setAuthCode(reqVo.getCode());
			resVo.setState(reqVo.getState());
			resVo.setCode(ResponseCodeEnum.SUCCESS.getCode());
			resVo.setMessage(ResponseCodeEnum.SUCCESS.getMessage());
		} else {
			String authError = reqVo.getError();

			if ( !StringUtils.isBlank(authError) ) {
				resVo.setCode(reqVo.getError());
				resVo.setMessage(reqVo.getError_description());
			} else {
				resVo.setCode(ResponseCodeEnum.ERROR.getCode());
				resVo.setMessage(ResponseCodeEnum.ERROR.getMessage());
			}
		}

        return ResponseEntity.status(HttpStatus.OK).body(resVo);
	}

	@Operation(summary = "네이버 로그인 토큰 요청")
	@PostMapping(value = "/token", produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<NaverLoginTokenResVo> token(@RequestBody NaverLoginTokenParamVo vo) {
		NaverLoginTokenResVo resVo = new NaverLoginTokenResVo();

		try {
			resVo = naverLoginService.requestToken(vo);
		} catch (Exception e) {
			log.error("", e);

			resVo.setCode(ResponseCodeEnum.ERROR.getCode());
			resVo.setMessage(ResponseCodeEnum.ERROR.getMessage());
		}

		return ResponseEntity.status(HttpStatus.OK).body(resVo);
	}

	@Operation(summary = "네이버 사용자 정보 요청")
	@PostMapping(value = "/user-info", produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<NaverUserMeResVo> token(@RequestBody NaverUserAuthParamVo vo) {
		NaverUserMeResVo resVo = new NaverUserMeResVo();

		try {
			resVo = naverLoginService.requestUserMe(vo);
		} catch (IOException e) {
			log.error("", e);

			resVo.setCode(ResponseCodeEnum.ERROR.getCode());
			resVo.setMessage(ResponseCodeEnum.ERROR.getMessage());
		}

		return ResponseEntity.status(HttpStatus.OK).body(resVo);
	}

	@Operation(summary = "네이버 로그아웃 (접근 토큰 무효화)")
	@PostMapping(value = "/logout", produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<NaverLogoutResVo> logout(@RequestBody KakaoUserAuthParamVo vo) {
		NaverLogoutResVo resVo = new NaverLogoutResVo();

		try {
			resVo = naverLoginService.logout(vo);
		} catch (IOException e) {
			log.error("", e);

			resVo.setCode(ResponseCodeEnum.ERROR.getCode());
			resVo.setMessage(ResponseCodeEnum.ERROR.getMessage());
		}

		return ResponseEntity.status(HttpStatus.OK).body(resVo);
	}

}
