package cn.fly.verify.util;

import android.text.TextUtils;
import cn.fly.verify.C3583i;
import cn.fly.verify.EnumC3588m;
import cn.fly.verify.GetTokenCallback;
import cn.fly.verify.PageCallback;
import cn.fly.verify.VerifyCallback;
import cn.fly.verify.common.exception.VerifyException;

/* renamed from: cn.fly.verify.util.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3614c {
    /* renamed from: a */
    public static void m9025a(PageCallback pageCallback, VerifyCallback verifyCallback, VerifyException verifyException, VerifyException verifyException2) {
        C3583i.m8849a().m8857a(true);
        if (!verifyCallback.isCanceled()) {
            if (verifyException2 != null && verifyException2.getCode() == EnumC3588m.INNER_OTHER_LOGIN.m8920a()) {
                if (!(verifyCallback instanceof GetTokenCallback)) {
                    verifyCallback.onOtherLogin();
                } else {
                    verifyCallback.onFailure(verifyException);
                }
                if (pageCallback != null) {
                    pageCallback.pageCallback(EnumC3588m.C_OTHER_LOGIN.m8920a(), C3623l.m9081a("other_way_login", "other way login"));
                    return;
                }
                return;
            }
            if (verifyException2 != null && verifyException2.getCode() == EnumC3588m.INNER_CANCEL_LOGIN.m8920a()) {
                if (!(verifyCallback instanceof GetTokenCallback)) {
                    verifyCallback.onUserCanceled();
                } else {
                    verifyCallback.onFailure(verifyException);
                }
                if (pageCallback != null) {
                    pageCallback.pageCallback(EnumC3588m.C_CANCEL_LOGIN.m8920a(), C3623l.m9081a("click_return_button", "click return button"));
                    return;
                }
                return;
            }
            if (pageCallback == null) {
                verifyCallback.onFailure(verifyException);
                return;
            }
            boolean zM8870h = C3583i.m8849a().m8870h();
            verifyCallback.onFailure(verifyException);
            if (zM8870h) {
                return;
            }
            String strM8872j = C3583i.m8849a().m8872j();
            if (TextUtils.isEmpty(strM8872j) && !VerifyException.isPrivacy(verifyException)) {
                strM8872j = C3623l.m9090c();
            }
            if (verifyException != null) {
                if (verifyException.getCode() != EnumC3588m.C_ONE_KEY_OBTAIN_OPERATOR_ACCESS_TOKEN_ERR.m8920a() && verifyException.getCode() != EnumC3588m.C_ONE_KEY_OBTAIN_OPERATOR_ACCESS_CODE_ERR.m8920a() && verifyException.getCode() != EnumC3588m.C_ONE_KEY_OBTAIN_CT_OPERATOR_ACCESS_CODE_ERR.m8920a() && verifyException.getCode() != EnumC3588m.C_ONE_KEY_OBTAIN_CU_OPERATOR_ACCESS_CODE_ERR.m8920a() && verifyException.getCode() != EnumC3588m.C_ONE_KEY_OBTAIN_CM_OPERATOR_ACCESS_CODE_ERR.m8920a() && verifyException.getCode() != EnumC3588m.C_ONE_KEY_OBTAIN_CM_OPERATOR_ACCESS_TOKEN_ERR.m8920a() && verifyException.getCode() != EnumC3588m.C_ONE_KEY_OBTAIN_CU_OPERATOR_ACCESS_TOKEN_ERR.m8920a() && verifyException.getCode() != EnumC3588m.C_ONE_KEY_OBTAIN_CT_OPERATOR_ACCESS_TOKEN_ERR.m8920a()) {
                    if (verifyException.getCause() != null) {
                        pageCallback.pageCallback(6119145, C3623l.m9081a("pull_up_page_err", "pull up err") + verifyException.getCause().getMessage());
                        return;
                    }
                    if (verifyException.getMessage() != null) {
                        pageCallback.pageCallback(6119145, C3623l.m9081a("pull_up_page_err", "pull up err") + verifyException.getMessage());
                        return;
                    }
                    return;
                }
                if (TextUtils.equals(strM8872j, "CMCC")) {
                    if (verifyException.getCause() != null) {
                        pageCallback.pageCallback(6119147, C3623l.m9081a("cmcc_pull_up_page_err", "cmcc pull up err") + " " + verifyException.getCause().getMessage());
                        return;
                    }
                    if (verifyException.getMessage() != null) {
                        pageCallback.pageCallback(6119147, C3623l.m9081a("cmcc_pull_up_page_err", "cmcc pull up err") + " " + verifyException.getMessage());
                        return;
                    }
                    return;
                }
                if (TextUtils.equals(strM8872j, "CUCC")) {
                    if (verifyException.getCause() != null) {
                        pageCallback.pageCallback(6119148, C3623l.m9081a("cucc_pull_up_page_err", "cucc pull up err") + " " + verifyException.getCause().getMessage());
                        return;
                    }
                    if (verifyException.getMessage() != null) {
                        pageCallback.pageCallback(6119148, C3623l.m9081a("cucc_pull_up_page_err", "cucc pull up err") + " " + verifyException.getMessage());
                        return;
                    }
                    return;
                }
                if (TextUtils.equals(strM8872j, "CTCC")) {
                    if (verifyException.getCause() != null) {
                        pageCallback.pageCallback(6119149, C3623l.m9081a("ctcc_pull_up_page_err", "ctcc pull up err") + " " + verifyException.getCause().getMessage());
                        return;
                    }
                    if (verifyException.getMessage() != null) {
                        pageCallback.pageCallback(6119149, C3623l.m9081a("ctcc_pull_up_page_err", "ctcc pull up err") + " " + verifyException.getMessage());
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
