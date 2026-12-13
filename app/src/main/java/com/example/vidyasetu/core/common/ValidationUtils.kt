package com.example.vidyasetu.core.common

/**
 * Encapsulates the outcome of a field validation.
 *
 * @property isValid True if validation succeeded, false otherwise.
 * @property errorMessage A localized [UiText] error message when validation fails, or null if valid.
 */
data class ValidationResult(
    val isValid: Boolean,
    val errorMessage: UiText? = null,
)

/**
 * Centralized utility object providing reusable, client-side validation logic across
 * VidyaSetu authentication, registration, student, parent, and teacher profile workflows.
 */
object ValidationUtils {

    // Regex Patterns (sensible, non-overly restrictive)
    private val EMAIL_REGEX = Regex("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")
    private val INDIAN_PHONE_REGEX = Regex("^(?:\\+91|91|0)?[6-9]\\d{9}$")
    private val INDIAN_PINCODE_REGEX = Regex("^[1-9][0-9]{5}$")
    private val NAME_REGEX = Regex("^[a-zA-Z\\s.'-]{2,50}$")

    /**
     * Checks if a string is null, empty, or consists solely of whitespace characters.
     */
    fun isBlank(input: String?): Boolean {
        return input.isNullOrBlank()
    }

    /**
     * Validates that an input field is not empty or whitespace-only.
     */
    fun validateNotBlank(input: String?, fieldName: String): ValidationResult {
        if (isBlank(input)) {
            return ValidationResult(
                isValid = false,
                errorMessage = UiText.DynamicString("$fieldName cannot be empty"),
            )
        }
        return ValidationResult(isValid = true)
    }

    /**
     * Validates an email address.
     */
    fun validateEmail(email: String?): ValidationResult {
        if (isBlank(email)) {
            return ValidationResult(
                isValid = false,
                errorMessage = UiText.DynamicString("Email address is required"),
            )
        }
        val trimmed = email!!.trim()
        if (!EMAIL_REGEX.matches(trimmed)) {
            return ValidationResult(
                isValid = false,
                errorMessage = UiText.DynamicString("Please enter a valid email address"),
            )
        }
        return ValidationResult(isValid = true)
    }

    /**
     * Validates a 10-digit Indian mobile number with optional +91, 91, or 0 prefix.
     */
    fun validatePhone(phone: String?): ValidationResult {
        if (isBlank(phone)) {
            return ValidationResult(
                isValid = false,
                errorMessage = UiText.DynamicString("Mobile number is required"),
            )
        }
        val sanitized = phone!!.trim().replace(" ", "").replace("-", "")
        if (!INDIAN_PHONE_REGEX.matches(sanitized)) {
            return ValidationResult(
                isValid = false,
                errorMessage = UiText.DynamicString("Please enter a valid 10-digit mobile number"),
            )
        }
        return ValidationResult(isValid = true)
    }

    /**
     * Validates password strength (minimum 8 characters, maximum 32 characters, contains at least one letter and one digit).
     */
    fun validatePassword(password: String?): ValidationResult {
        if (isBlank(password)) {
            return ValidationResult(
                isValid = false,
                errorMessage = UiText.DynamicString("Password is required"),
            )
        }
        val pwd = password!!
        if (pwd.length < AppConstants.Validation.MIN_PASSWORD_LENGTH) {
            return ValidationResult(
                isValid = false,
                errorMessage = UiText.DynamicString(
                    "Password must be at least ${AppConstants.Validation.MIN_PASSWORD_LENGTH} characters long",
                ),
            )
        }
        if (pwd.length > AppConstants.Validation.MAX_PASSWORD_LENGTH) {
            return ValidationResult(
                isValid = false,
                errorMessage = UiText.DynamicString(
                    "Password cannot exceed ${AppConstants.Validation.MAX_PASSWORD_LENGTH} characters",
                ),
            )
        }
        val hasLetter = pwd.any { it.isLetter() }
        val hasDigit = pwd.any { it.isDigit() }
        if (!hasLetter || !hasDigit) {
            return ValidationResult(
                isValid = false,
                errorMessage = UiText.DynamicString("Password must contain at least one letter and one number"),
            )
        }
        return ValidationResult(isValid = true)
    }

    /**
     * Validates that the confirm password field matches the primary password.
     */
    fun validateConfirmPassword(password: String?, confirmPassword: String?): ValidationResult {
        if (isBlank(confirmPassword)) {
            return ValidationResult(
                isValid = false,
                errorMessage = UiText.DynamicString("Please confirm your password"),
            )
        }
        if (password != confirmPassword) {
            return ValidationResult(
                isValid = false,
                errorMessage = UiText.DynamicString("Passwords do not match"),
            )
        }
        return ValidationResult(isValid = true)
    }

    /**
     * Validates a person's full name.
     */
    fun validateName(name: String?, fieldName: String = "Name"): ValidationResult {
        if (isBlank(name)) {
            return ValidationResult(
                isValid = false,
                errorMessage = UiText.DynamicString("$fieldName is required"),
            )
        }
        val trimmed = name!!.trim()
        if (trimmed.length < AppConstants.Validation.MIN_NAME_LENGTH) {
            return ValidationResult(
                isValid = false,
                errorMessage = UiText.DynamicString("$fieldName must be at least ${AppConstants.Validation.MIN_NAME_LENGTH} characters"),
            )
        }
        if (trimmed.length > AppConstants.Validation.MAX_NAME_LENGTH) {
            return ValidationResult(
                isValid = false,
                errorMessage = UiText.DynamicString("$fieldName cannot exceed ${AppConstants.Validation.MAX_NAME_LENGTH} characters"),
            )
        }
        if (!NAME_REGEX.matches(trimmed)) {
            return ValidationResult(
                isValid = false,
                errorMessage = UiText.DynamicString("$fieldName contains invalid characters"),
            )
        }
        return ValidationResult(isValid = true)
    }

    /**
     * Validates a 6-digit Indian postal PIN code.
     */
    fun validatePinCode(pinCode: String?): ValidationResult {
        if (isBlank(pinCode)) {
            return ValidationResult(
                isValid = false,
                errorMessage = UiText.DynamicString("PIN code is required"),
            )
        }
        val trimmed = pinCode!!.trim()
        if (!INDIAN_PINCODE_REGEX.matches(trimmed)) {
            return ValidationResult(
                isValid = false,
                errorMessage = UiText.DynamicString("Please enter a valid 6-digit PIN code"),
            )
        }
        return ValidationResult(isValid = true)
    }

    /**
     * Validates generic required profile fields (e.g., School Name, Qualification, Subject).
     */
    fun validateRequiredField(value: String?, fieldName: String): ValidationResult {
        return validateNotBlank(value, fieldName)
    }
}
