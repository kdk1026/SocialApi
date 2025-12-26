package com.kdk.app.social.vo.kakao;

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
public class KakaoUserMeResVo extends CommonResVo {

	private String id;
	private String has_signed_up;
	private String connected_at;
	private String synched_at;
	private KakaoUserMePropertiesVo properties;
	private KakaoUserMeAccountVo kakao_account;
	private KakaoUserMePartnerVo for_partner;

}
