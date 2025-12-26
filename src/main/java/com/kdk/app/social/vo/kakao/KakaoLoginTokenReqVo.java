package com.kdk.app.social.vo.kakao;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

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
@Getter
@Setter
@ToString
public class KakaoLoginTokenReqVo {

	private String grant_type;
	private String client_id;
	private String redirect_uri;
	private String code;
	private String client_secret;

}
