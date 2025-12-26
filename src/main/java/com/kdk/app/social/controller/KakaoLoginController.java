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
import com.kdk.app.social.service.KakaoLoginService;
import com.kdk.app.social.vo.kakao.KakaoLoginCallbackReqVo;
import com.kdk.app.social.vo.kakao.KakaoLoginCallbackResVo;
import com.kdk.app.social.vo.kakao.KakaoLoginTokenParamVo;
import com.kdk.app.social.vo.kakao.KakaoLoginTokenResVo;
import com.kdk.app.social.vo.kakao.KakaoLogoutResVo;
import com.kdk.app.social.vo.kakao.KakaoUserAuthParamVo;
import com.kdk.app.social.vo.kakao.KakaoUserMeResVo;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;

/**
 * <pre>
 * -----------------------------------
 * 개정이력
 * -----------------------------------
 * 2025. 9. 14. 김대광	최초작성
 * </pre>
 *
 *
 * @author 김대광
 */
@Slf4j
@Tag(name = "KakaoLogin", description = "카카오 로그인 API")
@RestController
@RequestMapping("/social/kakao/login")
public class KakaoLoginController {

	private final KakaoLoginService kakaoLoginService;

	public KakaoLoginController(KakaoLoginService kakaoLoginService) {
		this.kakaoLoginService = kakaoLoginService;
	}

	@Operation(summary = "카카오 로그인 요청", hidden = true)
	@GetMapping("/auth")
	public RedirectView auth() {
		String url = kakaoLoginService.getOauthauthorizeUrl();
		return new RedirectView(url);
	}

	@Operation(summary = "카카오 로그인 콜백")
	@GetMapping(value = "/callback", produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<KakaoLoginCallbackResVo> callback(KakaoLoginCallbackReqVo reqVo) {
		KakaoLoginCallbackResVo resVo = new KakaoLoginCallbackResVo();

		log.debug("{}", reqVo);

		if ( !StringUtils.isBlank(reqVo.getCode()) ) {
			resVo.setAuthCode(reqVo.getCode());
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

	@Operation(summary = "카카오 로그인 토큰 요청")
	@PostMapping(value = "/token", produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<KakaoLoginTokenResVo> token(@RequestBody KakaoLoginTokenParamVo vo) {
		KakaoLoginTokenResVo resVo = new KakaoLoginTokenResVo();

		try {
			resVo = kakaoLoginService.requestToken(vo);
		} catch (Exception e) {
			log.error("", e);

			resVo.setCode(ResponseCodeEnum.ERROR.getCode());
			resVo.setMessage(ResponseCodeEnum.ERROR.getMessage());
		}

		return ResponseEntity.status(HttpStatus.OK).body(resVo);
	}

	@Operation(summary = "카카오 사용자 정보 요청")
	@PostMapping(value = "/user-info", produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<KakaoUserMeResVo> token(@RequestBody KakaoUserAuthParamVo vo) {
		KakaoUserMeResVo resVo = new KakaoUserMeResVo();

		try {
			resVo = kakaoLoginService.requestUserMe(vo);
		} catch (IOException e) {
			log.error("", e);

			resVo.setCode(ResponseCodeEnum.ERROR.getCode());
			resVo.setMessage(ResponseCodeEnum.ERROR.getMessage());
		}

		return ResponseEntity.status(HttpStatus.OK).body(resVo);
	}

	@Operation(summary = "카카오 로그아웃 (접근 토큰 무효화)")
	@PostMapping(value = "/logout", produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<KakaoLogoutResVo> logout(@RequestBody KakaoUserAuthParamVo vo) {
		KakaoLogoutResVo resVo = new KakaoLogoutResVo();

		try {
			resVo = kakaoLoginService.logout(vo);
		} catch (IOException e) {
			log.error("", e);

			resVo.setCode(ResponseCodeEnum.ERROR.getCode());
			resVo.setMessage(ResponseCodeEnum.ERROR.getMessage());
		}

		return ResponseEntity.status(HttpStatus.OK).body(resVo);
	}

}
