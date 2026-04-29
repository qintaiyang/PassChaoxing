package com.chaoxing.mobile.study.home.invitecode;

import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.mobile.login.ValidateCodeParams;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppCommonViewer;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.InterfaceC24070g0;
import com.chaoxing.study.account.model.Account;
import com.chaoxing.study.mine.C24702w;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.study.home.invitecode.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22169j {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.invitecode.j$a */
    public class a implements InterfaceC24070g0 {

        /* renamed from: a */
        public final /* synthetic */ InviteCode f81697a;

        public a(final InviteCode val$selectedCode) {
            this.f81697a = val$selectedCode;
        }

        @Override // com.chaoxing.study.account.InterfaceC24070g0
        /* renamed from: a */
        public boolean mo65079a(Account account) {
            account.setInvitecode(this.f81697a.getDwcode());
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.invitecode.j$b */
    public interface b {
        /* renamed from: a */
        void mo88260a(InviteCodeResultData data);

        /* renamed from: b */
        void mo88261b(InviteCodeResultData data);

        /* renamed from: c */
        void mo88262c();

        /* renamed from: d */
        void mo88263d(InviteCodeResultData data);

        /* renamed from: e */
        void mo88264e(ValidateCodeParams params);

        /* renamed from: f */
        void mo88265f(InviteCodeResultData data);
    }

    /* renamed from: a */
    public void m88256a(Activity activity, InviteCodeResultData data, String invitatonCode) {
        Account account = new Account();
        account.setUid(data.getNewfid() + "");
        account.setDxfid(data.getNewdxfid());
        account.setSchoolname(data.getNewfname());
        InviteCodeManager.m88225n().m88229i(activity, account, data.getLoginid(), invitatonCode);
    }

    /* renamed from: b */
    public void m88257b(Activity activity, InviteCodeResultData validResult) {
        if (validResult != null) {
            int toolbarType = validResult.getToolbarType();
            new Intent();
            Intent intent = toolbarType == 2 ? new Intent(activity, (Class<?>) WebAppCommonViewer.class) : new Intent(activity, (Class<?>) WebAppViewerActivity.class);
            WebViewerParams webViewerParams = new WebViewerParams();
            webViewerParams.setUseClientTool(toolbarType);
            webViewerParams.setUrl(validResult.getUrl());
            webViewerParams.setShowCloseBtnOnForwardPage(1);
            intent.putExtra("webViewerParams", webViewerParams);
            activity.startActivity(intent);
            if (validResult.getAbandonFlag() == 1) {
                activity.finish();
            }
        }
    }

    /* renamed from: c */
    public void m88258c(Activity activity, ValidateCodeParams params) {
        String str;
        String str2 = null;
        if (params.getPuid() != 0) {
            str = params.getPuid() + "";
        } else {
            str = null;
        }
        if (params.getUid() != 0) {
            str2 = params.getUid() + "";
        }
        activity.startActivity(C24702w.m101055b(activity, str, str2));
    }

    /* renamed from: d */
    public void m88259d(InviteCodeResult codeResult, b callback) {
        Application applicationM30979m = C8104e.m30969l().m30979m();
        int result = codeResult.getResult();
        if (result == 0) {
            int errorCode = codeResult.getErrorCode();
            if (errorCode == -2) {
                if (callback != null) {
                    callback.mo88265f(codeResult.getData());
                    callback.mo88262c();
                    return;
                }
                return;
            }
            if (errorCode == -3) {
                C6518a.m23606k(applicationM30979m, codeResult.getErrorMsg()).m23623s();
                if (callback != null) {
                    callback.mo88262c();
                }
                AccountManager.m97946E().m98044x0();
                return;
            }
            if (errorCode == -4) {
                C6518a.m23606k(applicationM30979m, codeResult.getErrorMsg()).m23623s();
                if (callback != null) {
                    callback.mo88262c();
                    return;
                }
                return;
            }
            String errorMsg = codeResult.getErrorMsg();
            if (errorMsg == null) {
                errorMsg = "邀请码验证失败";
            }
            C6518a.m23606k(applicationM30979m, errorMsg).m23623s();
            return;
        }
        if (result == 1) {
            InviteCode homeConfig = codeResult.getData().getHomeConfig();
            if (homeConfig != null) {
                AccountManager.m97946E().m98006X0(new a(homeConfig));
                C6518a.m23606k(applicationM30979m, codeResult.getMsg()).m23623s();
            }
            if (callback != null) {
                callback.mo88262c();
                return;
            }
            return;
        }
        if (result == 2) {
            InviteCode homeConfig2 = codeResult.getData().getHomeConfig();
            if (homeConfig2 != null) {
                InviteCodeManager.m88225n().m88226A(applicationM30979m, homeConfig2);
                C6518a.m23606k(applicationM30979m, codeResult.getMsg()).m23623s();
            }
            if (callback != null) {
                callback.mo88260a(codeResult.getData());
                callback.mo88262c();
                return;
            }
            return;
        }
        if (result == 3) {
            AccountManager.m97946E().m97988O0();
            return;
        }
        if (result == 4) {
            if (callback != null) {
                callback.mo88263d(codeResult.getData());
                callback.mo88262c();
                return;
            }
            return;
        }
        if (result == 5) {
            if (callback != null) {
                callback.mo88261b(codeResult.getData());
            }
        } else if (result == 6 && codeResult.getData().getBizType() == 1 && callback != null) {
            callback.mo88264e(codeResult.getData().getParams());
        }
    }
}
