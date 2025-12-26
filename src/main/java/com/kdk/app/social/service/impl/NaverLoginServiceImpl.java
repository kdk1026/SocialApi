package com.kdk.app.social.service.impl;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.kdk.app.common.component.SpringBootProperty;
import com.kdk.app.common.util.RequestUtil;
import com.kdk.app.common.util.spring.ContextUtil;
import com.kdk.app.common.util.spring.RestTemplateUtil;
import com.kdk.app.common.vo.ResponseCodeEnum;
import com.kdk.app.social.service.NaverLoginService;
import com.kdk.app.social.vo.kakao.KakaoUserAuthParamVo;
import com.kdk.app.social.vo.naver.NaverLoginTokenParamVo;
import com.kdk.app.social.vo.naver.NaverLoginTokenReqVo;
import com.kdk.app.social.vo.naver.NaverLoginTokenResVo;
import com.kdk.app.social.vo.naver.NaverLogoutResVo;
import com.kdk.app.social.vo.naver.NaverUserAuthParamVo;
import com.kdk.app.social.vo.naver.NaverUserMeResVo;

import jakarta.servlet.http.HttpServletRequest;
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
@Service
@RequiredArgsConstructor
public class NaverLoginServiceImpl implements NaverLoginService {

	private final SpringBootProperty springBootProperty;

	static final String NAVER_CALLBACK_URI = "/social/naver/login/callback";

	@Override
	public String getOauthauthorizeUrl() {
		final String BASE_URL = "https://nid.naver.com/oauth2.0/authorize";

		HttpServletRequest request = ContextUtil.Request.getRequest();
		String requestDomain = RequestUtil.getBaseDomain(request);

		String state = UUID.randomUUID().toString();

		StringBuilder sb = new StringBuilder();
		sb.append(BASE_URL);
		sb.append("?client_id=").append(springBootProperty.getProperty("naver.client.id"));
		sb.append("&redirect_uri="). append(requestDomain + NAVER_CALLBACK_URI);
		sb.append("&response_type=").append("code");
		sb.append("&state=").append(state);

		request.getSession().setAttribute("state", state);

		return sb.toString();
	}

	@Override
	public NaverLoginTokenResVo requestToken(NaverLoginTokenParamVo vo) throws IOException {
		final String BASE_URL = "https://nid.naver.com/oauth2.0/token";

		// XXX 세션 쿠키 이용한 검증
		// - API 구조에서 세션은 사용안하므로 쿠키 공유 설정만 해서 세션 쿠키로 검증
//		HttpServletRequest request = ContextUtil.Request.getRequest();
//		HttpSession session = request.getSession(false);
//
//		String sessionState = String.valueOf(session.getAttribute("state"));
//		if ( !sessionState.equals(vo.getState()) ) {
//			log.info("세션 불일치");
//			session.removeAttribute("state");
//		}

		NaverLoginTokenReqVo reqVo = new NaverLoginTokenReqVo();
		reqVo.setGrant_type("authorization_code");
		reqVo.setClient_id(springBootProperty.getProperty("naver.client.id"));
		reqVo.setClient_secret(springBootProperty.getProperty("naver.client.secret"));
		reqVo.setCode(vo.getCode());
		reqVo.setState(vo.getState());

		ResponseEntity<Object> restRes = RestTemplateUtil.post(false, BASE_URL, MediaType.APPLICATION_FORM_URLENCODED, null, reqVo, NaverLoginTokenResVo.class);

		NaverLoginTokenResVo resVo = new NaverLoginTokenResVo();

		if ( HttpStatus.OK == restRes.getStatusCode() ) {
			resVo = (NaverLoginTokenResVo) restRes.getBody();

			if ( resVo != null ) {
				resVo.setCode(ResponseCodeEnum.SUCCESS.getCode());
				resVo.setMessage(ResponseCodeEnum.SUCCESS.getMessage());
			} else {
				resVo = new NaverLoginTokenResVo();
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
	public NaverUserMeResVo requestUserMe(NaverUserAuthParamVo vo) throws IOException {
		final String BASE_URL = "https://openapi.naver.com/v1/nid/me";

		Map<String, Object> headerMap = new HashMap<>();
		headerMap.put("Authorization", "Bearer " + vo.getAccessToken());

		ResponseEntity<Object> restRes = RestTemplateUtil.post(false, BASE_URL, null, headerMap, null, NaverUserMeResVo.class);

		NaverUserMeResVo resVo = new NaverUserMeResVo();

		if ( HttpStatus.OK == restRes.getStatusCode() ) {
			resVo = (NaverUserMeResVo) restRes.getBody();

			if ( resVo != null ) {
				resVo.setCode(ResponseCodeEnum.SUCCESS.getCode());
				resVo.setMessage(ResponseCodeEnum.SUCCESS.getMessage());
			} else {
				resVo = new NaverUserMeResVo();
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
	public NaverLogoutResVo logout(KakaoUserAuthParamVo vo) throws IOException {
		final String BASE_URL = "https://nid.naver.com/oauth2.0/token";

		NaverLoginTokenReqVo reqVo = new NaverLoginTokenReqVo();
		reqVo.setGrant_type("delete");
		reqVo.setClient_id(springBootProperty.getProperty("naver.client.id"));
		reqVo.setClient_secret(springBootProperty.getProperty("naver.client.secret"));
		reqVo.setAccess_token(vo.getAccessToken());
		reqVo.setService_provider("NAVER");

		ResponseEntity<Object> restRes = RestTemplateUtil.post(false, BASE_URL, MediaType.APPLICATION_FORM_URLENCODED, null, reqVo, NaverLogoutResVo.class);

		NaverLogoutResVo resVo = new NaverLogoutResVo();

		if ( HttpStatus.OK == restRes.getStatusCode() ) {
			resVo = (NaverLogoutResVo) restRes.getBody();

			if ( resVo != null ) {
				resVo.setCode(ResponseCodeEnum.SUCCESS.getCode());
				resVo.setMessage(ResponseCodeEnum.SUCCESS.getMessage());
			} else {
				resVo = new NaverLogoutResVo();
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
