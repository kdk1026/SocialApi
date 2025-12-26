package com.kdk.app.social.service.impl;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.kdk.app.common.component.SpringBootProperty;
import com.kdk.app.common.util.RequestUtil;
import com.kdk.app.common.util.spring.ContextUtil;
import com.kdk.app.common.util.spring.RestTemplateUtil;
import com.kdk.app.common.vo.ResponseCodeEnum;
import com.kdk.app.social.service.KakaoLoginService;
import com.kdk.app.social.vo.kakao.KakaoLoginTokenParamVo;
import com.kdk.app.social.vo.kakao.KakaoLoginTokenReqVo;
import com.kdk.app.social.vo.kakao.KakaoLoginTokenResVo;
import com.kdk.app.social.vo.kakao.KakaoLogoutResVo;
import com.kdk.app.social.vo.kakao.KakaoUserAuthParamVo;
import com.kdk.app.social.vo.kakao.KakaoUserMeResVo;

import jakarta.servlet.http.HttpServletRequest;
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
@Service
public class KakaoLoginServiceImpl implements KakaoLoginService {

	private final SpringBootProperty springBootProperty;

	public KakaoLoginServiceImpl(SpringBootProperty springBootProperty) {
		this.springBootProperty = springBootProperty;
	}

	static final String KAKAO_CALLBACK_URI = "/social/kakao/login/callback";

	@Override
	public String getOauthauthorizeUrl() {
		final String BASE_URL = "https://kauth.kakao.com/oauth/authorize";

		HttpServletRequest request = ContextUtil.Request.getRequest();
		String requestDomain = RequestUtil.getBaseDomain(request);

		StringBuilder sb = new StringBuilder();
		sb.append(BASE_URL);
		sb.append("?client_id=").append(springBootProperty.getProperty("kakao.client.id"));
		sb.append("&redirect_uri="). append(requestDomain + KAKAO_CALLBACK_URI);
		sb.append("&response_type=").append("code");

		return sb.toString();
	}

	@Override
	public KakaoLoginTokenResVo requestToken(KakaoLoginTokenParamVo vo) throws IOException {
		final String BASE_URL = "https://kauth.kakao.com/oauth/token";

		HttpServletRequest request = ContextUtil.Request.getRequest();
		String requestDomain = RequestUtil.getBaseDomain(request);

		KakaoLoginTokenReqVo reqVo = new KakaoLoginTokenReqVo();
		reqVo.setGrant_type("authorization_code");
		reqVo.setClient_id(springBootProperty.getProperty("kakao.client.id"));
		reqVo.setRedirect_uri(requestDomain + KAKAO_CALLBACK_URI);
		reqVo.setCode(vo.getCode());

		ResponseEntity<Object> restRes = RestTemplateUtil.post(false, BASE_URL, MediaType.APPLICATION_FORM_URLENCODED, null, reqVo, KakaoLoginTokenResVo.class);

		KakaoLoginTokenResVo resVo = new KakaoLoginTokenResVo();

		if ( HttpStatus.OK == restRes.getStatusCode() ) {
			resVo = (KakaoLoginTokenResVo) restRes.getBody();

			if ( resVo != null ) {
				resVo.setCode(ResponseCodeEnum.SUCCESS.getCode());
				resVo.setMessage(ResponseCodeEnum.SUCCESS.getMessage());
			} else {
				resVo = new KakaoLoginTokenResVo();
				resVo.setCode(ResponseCodeEnum.ERROR.getCode());
				resVo.setMessage(ResponseCodeEnum.ERROR.getMessage());
			}
		} else {
			resVo.setCode(ResponseCodeEnum.ERROR.getCode());
			resVo.setMessage(ResponseCodeEnum.ERROR.getMessage());
		}

		return resVo;
	}

	@Override
	public KakaoUserMeResVo requestUserMe(KakaoUserAuthParamVo vo) throws IOException {
		final String BASE_URL = "https://kapi.kakao.com/v2/user/me";

		Map<String, Object> headerMap = new HashMap<>();
		headerMap.put("Authorization", "Bearer " + vo.getAccessToken());
		headerMap.put("Content-Type", "application/x-www-form-urlencoded;charset=utf-8");

		ResponseEntity<Object> restRes = RestTemplateUtil.post(false, BASE_URL, null, headerMap, null, KakaoUserMeResVo.class);

		KakaoUserMeResVo resVo = new KakaoUserMeResVo();

		if ( HttpStatus.OK == restRes.getStatusCode() ) {
			resVo = (KakaoUserMeResVo) restRes.getBody();

			if ( resVo != null ) {
				resVo.setCode(ResponseCodeEnum.SUCCESS.getCode());
				resVo.setMessage(ResponseCodeEnum.SUCCESS.getMessage());
			} else {
				resVo = new KakaoUserMeResVo();
				resVo.setCode(ResponseCodeEnum.ERROR.getCode());
				resVo.setMessage(ResponseCodeEnum.ERROR.getMessage());
			}
		} else {
			resVo.setCode(ResponseCodeEnum.ERROR.getCode());
			resVo.setMessage(ResponseCodeEnum.ERROR.getMessage());
		}

		return resVo;
	}

	@Override
	public KakaoLogoutResVo logout(KakaoUserAuthParamVo vo) throws IOException {
		final String BASE_URL = "https://kapi.kakao.com/v1/user/logout";

		Map<String, Object> headerMap = new HashMap<>();
		headerMap.put("Authorization", "Bearer " + vo.getAccessToken());

		ResponseEntity<Object> restRes = RestTemplateUtil.post(false, BASE_URL, MediaType.APPLICATION_FORM_URLENCODED, headerMap, null, KakaoLogoutResVo.class);

		KakaoLogoutResVo resVo = new KakaoLogoutResVo();

		if ( HttpStatus.OK == restRes.getStatusCode() ) {
			resVo = (KakaoLogoutResVo) restRes.getBody();

			if ( resVo != null ) {
				resVo.setCode(ResponseCodeEnum.SUCCESS.getCode());
				resVo.setMessage(ResponseCodeEnum.SUCCESS.getMessage());
			} else {
				resVo = new KakaoLogoutResVo();
				resVo.setCode(ResponseCodeEnum.ERROR.getCode());
				resVo.setMessage(ResponseCodeEnum.ERROR.getMessage());
			}
		} else {
			resVo.setCode(ResponseCodeEnum.ERROR.getCode());
			resVo.setMessage(ResponseCodeEnum.ERROR.getMessage());
		}

		return resVo;
	}

}
