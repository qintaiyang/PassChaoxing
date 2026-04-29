package com.chaoxing.aivoiceui.p209ui;

import androidx.fragment.app.Fragment;
import com.chaoxing.aicore.web.AiWebParams;
import com.chaoxing.aivoiceui.p209ui.dislike.AiDislikeActivity;
import com.chaoxing.aivoiceui.p209ui.dislike.AiDislikeFragment;
import com.chaoxing.aivoiceui.p209ui.dislike.DislikeParam;
import com.chaoxing.aivoiceui.p209ui.learning.clazz.LearningClazzActivity;
import com.chaoxing.aivoiceui.p209ui.learning.clazz.LearningClazzFragment;
import com.chaoxing.aivoiceui.p209ui.learning.feedback.LearningFeedbackActivity;
import com.chaoxing.aivoiceui.p209ui.learning.feedback.LearningFeedbackFragment;
import com.chaoxing.aivoiceui.p209ui.learning.source.LearningSourceCategoryActivity;
import com.chaoxing.aivoiceui.p209ui.learning.source.LearningSourceCategoryFragment;
import com.chaoxing.aivoiceui.p209ui.setting.AiSettingActivity;
import com.chaoxing.aivoiceui.p209ui.setting.AiSettingFragment;
import com.chaoxing.aivoiceui.p209ui.setting.question2.AiCommonQuestionActivity;
import com.chaoxing.aivoiceui.p209ui.setting.question2.AiCommonQuestionFragment2;
import com.chaoxing.aivoiceui.p209ui.setting.skill2.AiSkillStrategyActivity;
import com.chaoxing.aivoiceui.p209ui.setting.skill2.AiSkillStrategyFragment2;
import com.chaoxing.aivoiceui.p209ui.web.AiWebFragment;
import p006a5.C0091a;
import p006a5.C0092b;
import p006a5.C0094d;
import p1147z6.C41879b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aivoiceui.ui.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5992b {
    /* renamed from: a */
    public static AiBottomDialogFragment m20579a(Fragment fragment) {
        if (fragment instanceof AiBottomDialogFragment) {
            return (AiBottomDialogFragment) fragment;
        }
        if (fragment instanceof AiBaseFragment) {
            return ((AiBaseFragment) fragment).m20549l9(fragment.getParentFragment());
        }
        return null;
    }

    /* renamed from: b */
    public static void m20580b(Fragment fragment) {
        if (C0094d.m405e().m19009k().m19057a()) {
            AiCommonQuestionActivity.m21952O4(fragment.requireContext());
            return;
        }
        AiBottomDialogFragment aiBottomDialogFragmentM20579a = m20579a(fragment);
        if (aiBottomDialogFragmentM20579a != null && aiBottomDialogFragmentM20579a.isAdded()) {
            aiBottomDialogFragmentM20579a.m20571i9(AiCommonQuestionFragment2.m21959u9());
        }
    }

    /* renamed from: c */
    public static void m20581c(Fragment fragment, DislikeParam dislikeParam) {
        if (C0094d.m405e().m19009k().m19057a()) {
            AiDislikeActivity.m21667O4(fragment.requireContext(), dislikeParam);
        } else {
            AiBottomDialogFragment aiBottomDialogFragmentM20579a = m20579a(fragment);
            if (aiBottomDialogFragmentM20579a != null && aiBottomDialogFragmentM20579a.isAdded()) {
                aiBottomDialogFragmentM20579a.m20571i9(AiDislikeFragment.m21677w9(dislikeParam));
            }
        }
        C0091a.m357f(C0092b.m378f().m385g());
    }

    /* renamed from: d */
    public static void m20582d(Fragment fragment, String str) {
        if (C0094d.m405e().m19009k().m19057a()) {
            LearningClazzActivity.m21721Q4(fragment.requireContext(), str);
            return;
        }
        AiBottomDialogFragment aiBottomDialogFragmentM20579a = m20579a(fragment);
        if (aiBottomDialogFragmentM20579a != null && aiBottomDialogFragmentM20579a.isAdded()) {
            aiBottomDialogFragmentM20579a.m20571i9(LearningClazzFragment.m21735w9(str));
        }
    }

    /* renamed from: e */
    public static void m20583e(Fragment fragment, String str, String str2) {
        if (C0094d.m405e().m19009k().m19057a()) {
            LearningFeedbackActivity.m21760Q4(fragment.requireContext(), str, str2);
            return;
        }
        AiBottomDialogFragment aiBottomDialogFragmentM20579a = m20579a(fragment);
        if (aiBottomDialogFragmentM20579a != null && aiBottomDialogFragmentM20579a.isAdded()) {
            aiBottomDialogFragmentM20579a.m20571i9(LearningFeedbackFragment.m21767u9(str, str2));
        }
    }

    /* renamed from: f */
    public static void m20584f(Fragment fragment, String str) {
        if (C0094d.m405e().m19009k().m19057a()) {
            LearningSourceCategoryActivity.m21798Q4(fragment.requireContext(), str);
            return;
        }
        AiBottomDialogFragment aiBottomDialogFragmentM20579a = m20579a(fragment);
        if (aiBottomDialogFragmentM20579a != null && aiBottomDialogFragmentM20579a.isAdded()) {
            aiBottomDialogFragmentM20579a.m20571i9(LearningSourceCategoryFragment.m21802t9(str));
        }
    }

    /* renamed from: g */
    public static void m20585g(Fragment fragment) {
        if (C0094d.m405e().m19009k().m19057a()) {
            AiSettingActivity.m21903O4(fragment.requireContext());
            return;
        }
        AiBottomDialogFragment aiBottomDialogFragmentM20579a = m20579a(fragment);
        if (aiBottomDialogFragmentM20579a != null && aiBottomDialogFragmentM20579a.isAdded()) {
            aiBottomDialogFragmentM20579a.m20571i9(AiSettingFragment.m21905G9());
        }
    }

    /* renamed from: h */
    public static void m20586h(Fragment fragment) {
        if (C0094d.m405e().m19009k().m19057a()) {
            AiSkillStrategyActivity.m21986O4(fragment.requireContext());
            return;
        }
        AiBottomDialogFragment aiBottomDialogFragmentM20579a = m20579a(fragment);
        if (aiBottomDialogFragmentM20579a != null && aiBottomDialogFragmentM20579a.isAdded()) {
            aiBottomDialogFragmentM20579a.m20571i9(AiSkillStrategyFragment2.m21998u9());
        }
    }

    /* renamed from: i */
    public static void m20587i(Fragment fragment, String str, String str2) {
        if (C0094d.m405e().m19009k().m19057a()) {
            C41879b.m169325b().mo91651w(fragment.requireContext(), str, str2);
            return;
        }
        AiBottomDialogFragment aiBottomDialogFragmentM20579a = m20579a(fragment);
        if (aiBottomDialogFragmentM20579a != null && aiBottomDialogFragmentM20579a.isAdded()) {
            AiWebParams aiWebParams = new AiWebParams();
            aiWebParams.setTitle(str);
            aiWebParams.setUrl(str2);
            aiBottomDialogFragmentM20579a.m20571i9(AiWebFragment.m22151s9(aiWebParams));
        }
    }
}
