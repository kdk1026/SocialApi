package com.kdk.app.social.service;

import java.io.IOException;

import com.kdk.app.social.vo.kakao.KakaoLoginTokenParamVo;
import com.kdk.app.social.vo.kakao.KakaoLoginTokenResVo;
import com.kdk.app.social.vo.kakao.KakaoLogoutResVo;
import com.kdk.app.social.vo.kakao.KakaoUserAuthParamVo;
import com.kdk.app.social.vo.kakao.KakaoUserMeResVo;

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
public interface KakaoLoginService {

	public String getOauthauthorizeUrl();

	public KakaoLoginTokenResVo requestToken(KakaoLoginTokenParamVo vo) throws IOException;

	public KakaoUserMeResVo requestUserMe(KakaoUserAuthParamVo vo) throws IOException;

	/**
	 * 접근 토큰 무효화
	 * @param vo
	 * @return
	 * @throws IOException
	 */
	public KakaoLogoutResVo logout(KakaoUserAuthParamVo vo) throws IOException;

}
