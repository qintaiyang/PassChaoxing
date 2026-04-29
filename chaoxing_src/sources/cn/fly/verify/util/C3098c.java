package cn.fly.verify.util;

import android.text.TextUtils;
import cn.fly.verify.C3067i;
import cn.fly.verify.EnumC3072m;
import cn.fly.verify.GetTokenCallback;
import cn.fly.verify.PageCallback;
import cn.fly.verify.VerifyCallback;
import cn.fly.verify.common.exception.VerifyException;

/* renamed from: cn.fly.verify.util.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3098c {
    /* renamed from: a */
    public static void m5734a(PageCallback pageCallback, VerifyCallback verifyCallback, VerifyException verifyException, VerifyException verifyException2) {
        C3067i.m5558a().m5566a(true);
        if (!verifyCallback.isCanceled()) {
            if (verifyException2 != null && verifyException2.getCode() == EnumC3072m.INNER_OTHER_LOGIN.m5629a()) {
                if (!(verifyCallback instanceof GetTokenCallback)) {
                    verifyCallback.onOtherLogin();
                } else {
                    verifyCallback.onFailure(verifyException);
                }
                if (pageCallback != null) {
                    pageCallback.pageCallback(EnumC3072m.C_OTHER_LOGIN.m5629a(), C3107l.m5790a("other_way_login", "other way login"));
                    return;
                }
                return;
            }
            if (verifyException2 != null && verifyException2.getCode() == EnumC3072m.INNER_CANCEL_LOGIN.m5629a()) {
                if (!(verifyCallback instanceof GetTokenCallback)) {
                    verifyCallback.onUserCanceled();
                } else {
                    verifyCallback.onFailure(verifyException);
                }
                if (pageCallback != null) {
                    pageCallback.pageCallback(EnumC3072m.C_CANCEL_LOGIN.m5629a(), C3107l.m5790a("click_return_button", "click return button"));
                    return;
                }
                return;
            }
            if (pageCallback == null) {
                verifyCallback.onFailure(verifyException);
                return;
            }
            boolean zM5579h = C3067i.m5558a().m5579h();
            verifyCallback.onFailure(verifyException);
            if (zM5579h) {
                return;
            }
            String strM5581j = C3067i.m5558a().m5581j();
            if (TextUtils.isEmpty(strM5581j) && !VerifyException.isPrivacy(verifyException)) {
                strM5581j = C3107l.m5799c();
            }
            if (verifyException != null) {
                if (verifyException.getCode() != EnumC3072m.C_ONE_KEY_OBTAIN_OPERATOR_ACCESS_TOKEN_ERR.m5629a() && verifyException.getCode() != EnumC3072m.C_ONE_KEY_OBTAIN_OPERATOR_ACCESS_CODE_ERR.m5629a() && verifyException.getCode() != EnumC3072m.C_ONE_KEY_OBTAIN_CT_OPERATOR_ACCESS_CODE_ERR.m5629a() && verifyException.getCode() != EnumC3072m.C_ONE_KEY_OBTAIN_CU_OPERATOR_ACCESS_CODE_ERR.m5629a() && verifyException.getCode() != EnumC3072m.C_ONE_KEY_OBTAIN_CM_OPERATOR_ACCESS_CODE_ERR.m5629a() && verifyException.getCode() != EnumC3072m.C_ONE_KEY_OBTAIN_CM_OPERATOR_ACCESS_TOKEN_ERR.m5629a() && verifyException.getCode() != EnumC3072m.C_ONE_KEY_OBTAIN_CU_OPERATOR_ACCESS_TOKEN_ERR.m5629a() && verifyException.getCode() != EnumC3072m.C_ONE_KEY_OBTAIN_CT_OPERATOR_ACCESS_TOKEN_ERR.m5629a()) {
                    if (verifyException.getCause() != null) {
                        pageCallback.pageCallback(6119145, C3107l.m5790a("pull_up_page_err", "pull up err") + verifyException.getCause().getMessage());
                        return;
                    }
                    if (verifyException.getMessage() != null) {
                        pageCallback.pageCallback(6119145, C3107l.m5790a("pull_up_page_err", "pull up err") + verifyException.getMessage());
                        return;
                    }
                    return;
                }
                if (TextUtils.equals(strM5581j, "CMCC")) {
                    if (verifyException.getCause() != null) {
                        pageCallback.pageCallback(6119147, C3107l.m5790a("cmcc_pull_up_page_err", "cmcc pull up err") + " " + verifyException.getCause().getMessage());
                        return;
                    }
                    if (verifyException.getMessage() != null) {
                        pageCallback.pageCallback(6119147, C3107l.m5790a("cmcc_pull_up_page_err", "cmcc pull up err") + " " + verifyException.getMessage());
                        return;
                    }
                    return;
                }
                if (TextUtils.equals(strM5581j, "CUCC")) {
                    if (verifyException.getCause() != null) {
                        pageCallback.pageCallback(6119148, C3107l.m5790a("cucc_pull_up_page_err", "cucc pull up err") + " " + verifyException.getCause().getMessage());
                        return;
                    }
                    if (verifyException.getMessage() != null) {
                        pageCallback.pageCallback(6119148, C3107l.m5790a("cucc_pull_up_page_err", "cucc pull up err") + " " + verifyException.getMessage());
                        return;
                    }
                    return;
                }
                if (TextUtils.equals(strM5581j, "CTCC")) {
                    if (verifyException.getCause() != null) {
                        pageCallback.pageCallback(6119149, C3107l.m5790a("ctcc_pull_up_page_err", "ctcc pull up err") + " " + verifyException.getCause().getMessage());
                        return;
                    }
                    if (verifyException.getMessage() != null) {
                        pageCallback.pageCallback(6119149, C3107l.m5790a("ctcc_pull_up_page_err", "ctcc pull up err") + " " + verifyException.getMessage());
                        return;
                    }
                    return;
                }
                return;
            }
            verifyCallback.onFailure(verifyException);
        }
    }
}
