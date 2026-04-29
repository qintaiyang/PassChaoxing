package com.tencent.connect.api;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import com.iflytek.cloud.SpeechUtility;
import com.tencent.connect.C30317a;
import com.tencent.connect.auth.C30327c;
import com.tencent.connect.auth.QQToken;
import com.tencent.connect.common.BaseApi;
import com.tencent.connect.common.Constants;
import com.tencent.open.apireq.BaseResp;
import com.tencent.open.apireq.IApiCallback;
import com.tencent.open.log.SLog;
import com.tencent.open.utils.C30424l;
import com.tencent.tauth.IUiListener;
import com.tencent.tauth.UiError;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class QQAuthManage extends BaseApi {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Resp extends BaseResp {
    }

    /* renamed from: a */
    private int m122770a(Activity activity) {
        if (!C30424l.m123256c(activity)) {
            SLog.m123118i("QQAuthManage", "gotoManagePage: not installed all qq");
            return -1000;
        }
        if (!C30424l.m123252b(activity)) {
            SLog.m123118i("QQAuthManage", "gotoManagePage: only support mobile qq");
            return -1002;
        }
        if (C30424l.m123254c(activity, "8.6.0") >= 0) {
            return 0;
        }
        SLog.m123118i("QQAuthManage", "gotoManagePage: low version");
        return -1001;
    }

    public void gotoManagePage(final Activity activity, final IApiCallback iApiCallback) {
        SLog.m123118i("QQAuthManage", "gotoManagePage");
        final Resp resp = new Resp();
        if (C30317a.m122763a("QQAuthManage", null)) {
            resp.setCode(-1003);
            iApiCallback.onResp(resp);
            return;
        }
        int iM122770a = m122770a(activity);
        if (iM122770a != 0) {
            resp.setCode(iM122770a);
            iApiCallback.onResp(resp);
        } else {
            if (this.f115527c.isSessionValid() && this.f115527c.getOpenId() != null) {
                this.f115526b.m122858a(new IUiListener() { // from class: com.tencent.connect.api.QQAuthManage.1
                    @Override // com.tencent.tauth.IUiListener
                    public void onComplete(Object obj) {
                        if (obj instanceof JSONObject) {
                            if (((JSONObject) obj).optInt(SpeechUtility.TAG_RESOURCE_RET, -1) == 0) {
                                QQAuthManage.this.m122771a(activity, iApiCallback);
                                return;
                            }
                            SLog.m123118i("QQAuthManage", "gotoManagePage: checkLogin not login");
                            resp.setCode(-2001);
                            iApiCallback.onResp(resp);
                        }
                    }

                    @Override // com.tencent.tauth.IUiListener
                    public void onError(UiError uiError) {
                        resp.setCode(uiError.errorCode);
                        resp.setErrorMsg(uiError.errorMessage);
                        SLog.m123116e("QQAuthManage", "gotoManagePage: checkLogin error. " + resp);
                        iApiCallback.onResp(resp);
                    }

                    @Override // com.tencent.tauth.IUiListener
                    public void onCancel() {
                    }

                    @Override // com.tencent.tauth.IUiListener
                    public void onWarning(int i11) {
                    }
                });
                return;
            }
            SLog.m123118i("QQAuthManage", "gotoManagePage: not login");
            resp.setCode(-2001);
            iApiCallback.onResp(resp);
        }
    }

    public QQAuthManage(C30327c c30327c, QQToken qQToken) {
        super(c30327c, qQToken);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m122771a(Activity activity, IApiCallback iApiCallback) {
        SLog.m123118i("QQAuthManage", "doGotoMangePage");
        StringBuilder sb2 = new StringBuilder("mqqapi://opensdk/open_auth_manage");
        m122931a(sb2, activity);
        Intent intent = new Intent();
        intent.setData(Uri.parse(sb2.toString()));
        intent.putExtra(Constants.PARAM_PKG_NAME, activity.getPackageName());
        intent.setPackage("com.tencent.mobileqq");
        intent.setFlags(335544320);
        activity.startActivity(intent);
        iApiCallback.onResp(new Resp());
    }
}
