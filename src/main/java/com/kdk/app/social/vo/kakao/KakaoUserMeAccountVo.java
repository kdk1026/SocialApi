package com.kdk.app.social.vo.kakao;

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
public class KakaoUserMeAccountVo {

	private boolean profile_needs_agreement;
	private boolean profile_nickname_needs_agreement;
	private boolean profile_image_needs_agreement;
	private KakaoUserMeAccountProfileVo profile;
	private boolean name_needs_agreement;
	private String name;
	private boolean email_needs_agreement;
	private boolean is_email_valid;
	private boolean is_email_verified;
	private String email;
	private boolean age_range_needs_agreement;
	private String age_range;
	private boolean birthyear_needs_agreement;
	private String birthyear;
	private boolean birthday_needs_agreement;
	private String birthday;
	private String birthday_type;
	private boolean is_leap_month;
	private boolean gender_needs_agreement;
	private String gender;
	private boolean phone_number_needs_agreement;
	private String phone_number;
	private boolean ci_needs_agreement;
	private String ci;
	private String ci_authenticated_at;

}
