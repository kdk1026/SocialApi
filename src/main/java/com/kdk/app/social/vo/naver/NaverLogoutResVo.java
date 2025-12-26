package com.kdk.app.social.vo.naver;

import com.kdk.app.common.vo.CommonResVo;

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
public class NaverLogoutResVo extends CommonResVo {

	private String access_token;
	private String result;
	private String expires_in;
	private String error;
	private String error_description;

}
