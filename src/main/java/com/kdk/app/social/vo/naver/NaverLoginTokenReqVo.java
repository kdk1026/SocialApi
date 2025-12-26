package com.kdk.app.social.vo.naver;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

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
@Getter
@Setter
@ToString
public class NaverLoginTokenReqVo {

	private String grant_type;
	private String client_id;
	private String client_secret;
	private String code;
	private String state;
	/**
	 * 삭제시
	 */
	private String access_token;
	/**
	 * 삭제시
	 */
	private String service_provider;

}
