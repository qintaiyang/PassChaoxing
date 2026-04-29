package com.chaoxing.aivoiceui.p176ui;

import a5.a;
import a5.b;
import a5.d;
import androidx.fragment.app.Fragment;
import com.chaoxing.aicore.web.AiWebParams;
import com.chaoxing.aivoiceui.p176ui.dislike.AiDislikeActivity;
import com.chaoxing.aivoiceui.p176ui.dislike.AiDislikeFragment;
import com.chaoxing.aivoiceui.p176ui.dislike.DislikeParam;
import com.chaoxing.aivoiceui.p176ui.learning.clazz.LearningClazzActivity;
import com.chaoxing.aivoiceui.p176ui.learning.clazz.LearningClazzFragment;
import com.chaoxing.aivoiceui.p176ui.learning.feedback.LearningFeedbackActivity;
import com.chaoxing.aivoiceui.p176ui.learning.feedback.LearningFeedbackFragment;
import com.chaoxing.aivoiceui.p176ui.learning.source.LearningSourceCategoryActivity;
import com.chaoxing.aivoiceui.p176ui.learning.source.LearningSourceCategoryFragment;
import com.chaoxing.aivoiceui.p176ui.setting.AiSettingActivity;
import com.chaoxing.aivoiceui.p176ui.setting.AiSettingFragment;
import com.chaoxing.aivoiceui.p176ui.setting.question2.AiCommonQuestionActivity;
import com.chaoxing.aivoiceui.p176ui.setting.question2.AiCommonQuestionFragment2;
import com.chaoxing.aivoiceui.p176ui.setting.skill2.AiSkillStrategyActivity;
import com.chaoxing.aivoiceui.p176ui.setting.skill2.AiSkillStrategyFragment2;
import com.chaoxing.aivoiceui.p176ui.web.AiWebFragment;
import p414z6.C7910b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aivoiceui.ui.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5466b {
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static AiBottomDialogFragment m17320a(Fragment fragment) {
        if (fragment instanceof AiBottomDialogFragment) {
            return (AiBottomDialogFragment) fragment;
        }
        if (fragment instanceof AiBaseFragment) {
            return ((AiBaseFragment) fragment).m17290l9(fragment.getParentFragment());
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [androidx.fragment.app.Fragment, com.chaoxing.aivoiceui.ui.AiBottomDialogFragment, com.chaoxing.aivoiceui.ui.HubBottomSheetDialogFragment] */
    /* renamed from: b */
    public static void m17321b(Fragment fragment) {
        if (d.e().m15749k().m15797a()) {
            AiCommonQuestionActivity.m18710O4(fragment.requireContext());
            return;
        }
        ?? M17320a = m17320a(fragment);
        if (M17320a != 0 && M17320a.isAdded()) {
            M17320a.m17312i9(AiCommonQuestionFragment2.m18717u9());
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [androidx.fragment.app.Fragment, com.chaoxing.aivoiceui.ui.AiBottomDialogFragment, com.chaoxing.aivoiceui.ui.HubBottomSheetDialogFragment] */
    /* renamed from: c */
    public static void m17322c(Fragment fragment, DislikeParam dislikeParam) {
        if (d.e().m15749k().m15797a()) {
            AiDislikeActivity.m18418O4(fragment.requireContext(), dislikeParam);
        } else {
            ?? M17320a = m17320a(fragment);
            if (M17320a != 0 && M17320a.isAdded()) {
                M17320a.m17312i9(AiDislikeFragment.m18428w9(dislikeParam));
            }
        }
        a.f(b.f().g());
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [androidx.fragment.app.Fragment, com.chaoxing.aivoiceui.ui.AiBottomDialogFragment, com.chaoxing.aivoiceui.ui.HubBottomSheetDialogFragment] */
    /* renamed from: d */
    public static void m17323d(Fragment fragment, String str) {
        if (d.e().m15749k().m15797a()) {
            LearningClazzActivity.m18472Q4(fragment.requireContext(), str);
            return;
        }
        ?? M17320a = m17320a(fragment);
        if (M17320a != 0 && M17320a.isAdded()) {
            M17320a.m17312i9(LearningClazzFragment.m18486w9(str));
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [androidx.fragment.app.Fragment, com.chaoxing.aivoiceui.ui.AiBottomDialogFragment, com.chaoxing.aivoiceui.ui.HubBottomSheetDialogFragment] */
    /* renamed from: e */
    public static void m17324e(Fragment fragment, String str, String str2) {
        if (d.e().m15749k().m15797a()) {
            LearningFeedbackActivity.m18512Q4(fragment.requireContext(), str, str2);
            return;
        }
        ?? M17320a = m17320a(fragment);
        if (M17320a != 0 && M17320a.isAdded()) {
            M17320a.m17312i9(LearningFeedbackFragment.m18519u9(str, str2));
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [androidx.fragment.app.Fragment, com.chaoxing.aivoiceui.ui.AiBottomDialogFragment, com.chaoxing.aivoiceui.ui.HubBottomSheetDialogFragment] */
    /* renamed from: f */
    public static void m17325f(Fragment fragment, String str) {
        if (d.e().m15749k().m15797a()) {
            LearningSourceCategoryActivity.m18552Q4(fragment.requireContext(), str);
            return;
        }
        ?? M17320a = m17320a(fragment);
        if (M17320a != 0 && M17320a.isAdded()) {
            M17320a.m17312i9(LearningSourceCategoryFragment.m18556t9(str));
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [androidx.fragment.app.Fragment, com.chaoxing.aivoiceui.ui.AiBottomDialogFragment, com.chaoxing.aivoiceui.ui.HubBottomSheetDialogFragment] */
    /* renamed from: g */
    public static void m17326g(Fragment fragment) {
        if (d.e().m15749k().m15797a()) {
            AiSettingActivity.m18661O4(fragment.requireContext());
            return;
        }
        ?? M17320a = m17320a(fragment);
        if (M17320a != 0 && M17320a.isAdded()) {
            M17320a.m17312i9(AiSettingFragment.m18663G9());
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [androidx.fragment.app.Fragment, com.chaoxing.aivoiceui.ui.AiBottomDialogFragment, com.chaoxing.aivoiceui.ui.HubBottomSheetDialogFragment] */
    /* renamed from: h */
    public static void m17327h(Fragment fragment) {
        if (d.e().m15749k().m15797a()) {
            AiSkillStrategyActivity.m18747O4(fragment.requireContext());
            return;
        }
        ?? M17320a = m17320a(fragment);
        if (M17320a != 0 && M17320a.isAdded()) {
            M17320a.m17312i9(AiSkillStrategyFragment2.m18759u9());
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [androidx.fragment.app.Fragment, com.chaoxing.aivoiceui.ui.AiBottomDialogFragment, com.chaoxing.aivoiceui.ui.HubBottomSheetDialogFragment] */
    /* renamed from: i */
    public static void m17328i(Fragment fragment, String str, String str2) {
        if (d.e().m15749k().m15797a()) {
            C7910b.m26178b().mo26173w(fragment.requireContext(), str, str2);
            return;
        }
        ?? M17320a = m17320a(fragment);
        if (M17320a != 0 && M17320a.isAdded()) {
            AiWebParams aiWebParams = new AiWebParams();
            aiWebParams.setTitle(str);
            aiWebParams.setUrl(str2);
            M17320a.m17312i9(AiWebFragment.m18912s9(aiWebParams));
        }
    }
}
