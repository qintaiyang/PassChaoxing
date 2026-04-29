package com.unicom.xiaowo.account.shield;

import android.content.Context;
import android.text.TextUtils;
import com.taobao.agoo.p442a.p443a.AbstractC30272b;
import com.unicom.xiaowo.account.shield.p477c.C31578c;
import com.unicom.xiaowo.account.shield.p479e.C31582a;
import com.unicom.xiaowo.account.shield.p479e.C31584c;
import com.unicom.xiaowo.account.shield.p479e.C31588g;
import com.unicom.xiaowo.account.shield.p479e.C31589h;
import com.unicom.xiaowo.account.shield.p479e.C31591j;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class UniAccountHelper {
    private static volatile UniAccountHelper s_instance;
    private Context mContext;

    public static UniAccountHelper getInstance() {
        if (s_instance == null) {
            synchronized (UniAccountHelper.class) {
                try {
                    if (s_instance == null) {
                        s_instance = new UniAccountHelper();
                    }
                } finally {
                }
            }
        }
        return s_instance;
    }

    private void initFail(ResultListener resultListener, String str) {
        C31588g.m127562b(str);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(AbstractC30272b.JSON_ERRORCODE, 1);
            jSONObject.put("resultMsg", str);
            jSONObject.put("resultData", "");
            jSONObject.put("traceId", "");
            jSONObject.put("operatorType", "CU");
            if (resultListener != null) {
                resultListener.onResult(jSONObject.toString());
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    public Context getApplicationContext() {
        return this.mContext;
    }

    public boolean init(Context context, String str, String str2) {
        if (context == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            C31588g.m127562b("初始化参数不能为空");
            return false;
        }
        if (this.mContext != null) {
            C31588g.m127562b("重复初始化");
            return true;
        }
        this.mContext = context.getApplicationContext();
        C31589h.m127565a(str);
        C31589h.m127568b(str2);
        C31578c.m127529a().m127534a(this.mContext, str, str2);
        C31589h.m127576f(C31591j.m127598b(this.mContext));
        C31589h.m127578g(C31582a.m127542a(this.mContext));
        return true;
    }

    public void login(int i11, ResultListener resultListener) {
        if (this.mContext == null || TextUtils.isEmpty(C31589h.m127563a()) || TextUtils.isEmpty(C31589h.m127566b())) {
            initFail(resultListener, "sdk未初始化");
        } else {
            C31589h.m127564a(i11);
            C31578c.m127529a().m127533a(this.mContext, i11, 1, resultListener);
        }
    }

    public void mobileAuth(int i11, ResultListener resultListener) {
        if (this.mContext == null || TextUtils.isEmpty(C31589h.m127563a()) || TextUtils.isEmpty(C31589h.m127566b())) {
            initFail(resultListener, "sdk未初始化");
        } else {
            C31589h.m127564a(i11);
            C31578c.m127529a().m127533a(this.mContext, i11, 2, resultListener);
        }
    }

    private UniAccountHelper() {
    }

    public String getSdkVersion() {
        return C31578c.m127531b();
    }

    public void releaseNetwork() {
        C31584c.m127548a().m127555b();
    }

    public void setLogEnable(boolean z11) {
        C31578c.m127529a().m127535a(z11);
    }
}
