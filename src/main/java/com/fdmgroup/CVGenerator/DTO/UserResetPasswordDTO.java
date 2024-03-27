package com.fdmgroup.CVGenerator.DTO;

import com.fdmgroup.CVGenerator.model.enums.SecretQuestions;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * DTO for password reset via secret question/answer.
 * Request body should look like: <br />
 * { <br />
 *     "secretQuestion":"{secret question enum {@link SecretQuestions}
 *     }", <br />
 *     "secretAnswer":"{secret answer}", <br />
 *     "newPassword":"{new password}", <br />
 *     "confirmNewPassword":"{confirmed new password}" <br />
 * }
 */
@Getter
@Setter
@NoArgsConstructor
public class UserResetPasswordDTO {
    private SecretQuestions secretQuestion;
    private String secretAnswer;
    private String newPassword;
    private String confirmNewPassword;
}
