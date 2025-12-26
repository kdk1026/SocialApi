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
public class NaverLoginCallbackReqVo {

	private String code;
	private String error;
	private String error_description;
	private String state;

}
