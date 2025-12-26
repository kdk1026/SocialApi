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
public class NaverLoginCallbackResVo extends CommonResVo {

	private String authCode;
	private String state;

}
