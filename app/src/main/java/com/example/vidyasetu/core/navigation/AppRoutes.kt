
package com.example.vidyasetu.core.navigation

import android.net.Uri

object NavGraphs {

    const val ONBOARDING = "onboarding_graph"
    const val AUTH = "auth_graph"
    const val MAIN = "main_graph"
}

sealed class AppRoutes(val route: String) {

    // Onboarding

    data object Welcome :
        AppRoutes("welcome")

    data object Onboarding :
        AppRoutes("onboarding")

    data object RoleSelection :
        AppRoutes("role_selection")

    // Authentication

    data object Login :
        AppRoutes("login")

    data object Signup :
        AppRoutes("signup")

    data object ForgotPassword :
        AppRoutes("forgot_password")

    data object ResetPassword :
        AppRoutes("reset_password")

    // Dashboard

    data object Dashboard :
        AppRoutes("dashboard")

    // Profile

    data object Profile :
        AppRoutes("profile")

    data object EditProfile :
        AppRoutes("edit_profile")

    // Institutes

    data object Institutes :
        AppRoutes("institutes")

    data object InstituteDetails :
        AppRoutes("institute_details/{instituteId}") {

        fun createRoute(instituteId: String): String {
            return "institute_details/${Uri.encode(instituteId)}"
        }
    }

    // Courses

    data object Courses :
        AppRoutes("courses")

    data object CourseDetails :
        AppRoutes("course_details/{courseId}") {

        fun createRoute(courseId: String): String {
            return "course_details/${Uri.encode(courseId)}"
        }
    }

    // Admissions

    data object Admissions :
        AppRoutes("admissions")

    data object AdmissionDetails :
        AppRoutes("admission_details/{admissionId}") {

        fun createRoute(admissionId: String): String {
            return "admission_details/${Uri.encode(admissionId)}"
        }
    }

    data object EligibilityChecker :
        AppRoutes("eligibility_checker")

    data object DeadlineTracker :
        AppRoutes("deadline_tracker")

    // Scholarships

    data object Scholarships :
        AppRoutes("scholarships")

    data object ScholarshipDetails :
        AppRoutes("scholarship_details/{scholarshipId}") {

        fun createRoute(scholarshipId: String): String {
            return "scholarship_details/${Uri.encode(scholarshipId)}"
        }
    }

    data object SavedScholarships :
        AppRoutes("saved_scholarships")

    // Academic guidance

    data object AcademicGuidance :
        AppRoutes("academic_guidance")

    data object CareerGuidance :
        AppRoutes("career_guidance")

    // AI Tutor

    data object AiTutor :
        AppRoutes("ai_tutor")

    data object AiChat :
        AppRoutes("ai_chat/{chatId}") {

        fun createRoute(chatId: String): String {
            return "ai_chat/${Uri.encode(chatId)}"
        }
    }

    // Learning

    data object Learning :
        AppRoutes("learning")

    data object Subjects :
        AppRoutes("subjects")

    data object SubjectDetails :
        AppRoutes("subject_details/{subjectId}") {

        fun createRoute(subjectId: String): String {
            return "subject_details/${Uri.encode(subjectId)}"
        }
    }

    data object Materials :
        AppRoutes("materials")

    data object MaterialDetails :
        AppRoutes("material_details/{materialId}") {

        fun createRoute(materialId: String): String {
            return "material_details/${Uri.encode(materialId)}"
        }
    }

    data object Pyqs :
        AppRoutes("pyqs")

    data object Tests :
        AppRoutes("tests")

    data object TestDetails :
        AppRoutes("test_details/{testId}") {

        fun createRoute(testId: String): String {
            return "test_details/${Uri.encode(testId)}"
        }
    }

    data object Progress :
        AppRoutes("progress")

    data object StudyPlanner :
        AppRoutes("study_planner")

    // Communities

    data object Communities :
        AppRoutes("communities")

    data object CommunityDetails :
        AppRoutes("community_details/{communityId}") {

        fun createRoute(communityId: String): String {
            return "community_details/${Uri.encode(communityId)}"
        }
    }

    data object CreatePost :
        AppRoutes("create_post")

    data object PostDetails :
        AppRoutes("post_details/{postId}") {

        fun createRoute(postId: String): String {
            return "post_details/${Uri.encode(postId)}"
        }
    }

    // Mentors

    data object Mentors :
        AppRoutes("mentors")

    data object MentorDetails :
        AppRoutes("mentor_details/{mentorId}") {

        fun createRoute(mentorId: String): String {
            return "mentor_details/${Uri.encode(mentorId)}"
        }
    }

    // Settings

    data object Settings :
        AppRoutes("settings")

    data object Notifications :
        AppRoutes("notifications")

    data object NotificationSettings :
        AppRoutes("notification_settings")

    data object PrivacySettings :
        AppRoutes("privacy_settings")

    data object AppearanceSettings :
        AppRoutes("appearance_settings")

    data object About :
        AppRoutes("about")
}
