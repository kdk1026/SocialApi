package com.kdk.app.social.service;

import java.io.IOException;

import com.kdk.app.social.vo.kakao.KakaoUserAuthParamVo;
import com.kdk.app.social.vo.naver.NaverLoginTokenParamVo;
import com.kdk.app.social.vo.naver.NaverLoginTokenResVo;
import com.kdk.app.social.vo.naver.NaverLogoutResVo;
import com.kdk.app.social.vo.naver.NaverUserAuthParamVo;
import com.kdk.app.social.vo.naver.NaverUserMeResVo;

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
public interface NaverLoginService {

	public String getOauthauthorizeUrl();

	public NaverLoginTokenResVo requestToken(NaverLoginTokenParamVo vo) throws IOException;

	public NaverUserMeResVo requestUserMe(NaverUserAuthParamVo vo) throws IOException;

	/**
	 * 접근 토큰 무효화
	 * @param vo
	 * @return
	 * @throws IOException
	 */
	public NaverLogoutResVo logout(KakaoUserAuthParamVo vo) throws IOException;

}
