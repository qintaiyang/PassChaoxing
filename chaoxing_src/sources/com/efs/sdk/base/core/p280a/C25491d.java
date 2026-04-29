package com.efs.sdk.base.core.p280a;

import android.os.Message;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.efs.sdk.base.core.config.remote.C25520b;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.p281b.HandlerC25494c;
import com.efs.sdk.base.core.p285d.C25530f;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.core.util.concurrent.InterfaceC25544c;
import com.efs.sdk.base.core.util.p286a.C25537b;
import com.efs.sdk.base.http.AbsHttpListener;
import com.efs.sdk.base.http.HttpResponse;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.efs.sdk.base.core.a.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class C25491d extends AbsHttpListener {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.efs.sdk.base.core.a.d$a */
    public static class a {

        /* renamed from: a */
        private static final C25491d f97106a = new C25491d(0);
    }

    public /* synthetic */ C25491d(byte b11) {
        this();
    }

    @Override // com.efs.sdk.base.core.util.concurrent.InterfaceC25543b
    /* renamed from: a */
    public final /* synthetic */ void mo104248a(@NonNull InterfaceC25544c<HttpResponse> interfaceC25544c, @Nullable HttpResponse httpResponse) {
        HttpResponse httpResponse2 = httpResponse;
        if (httpResponse2 != null) {
            C25537b c25537b = (C25537b) interfaceC25544c;
            ((Map) httpResponse2.extra).putAll(c25537b.f97273f);
            c25537b.f97273f.clear();
            C25488a.m104239a();
            C25488a.m104241a(httpResponse2);
        }
    }

    private C25491d() {
    }

    /* renamed from: c */
    private static void m104256c(HttpResponse httpResponse) {
        int i11;
        if (((Map) httpResponse.extra).containsKey("cver")) {
            String str = (String) ((Map) httpResponse.extra).get("cver");
            if (!TextUtils.isEmpty(str) && (i11 = Integer.parseInt(str)) > C25520b.m104308a().f97192d.mConfigVersion) {
                C25520b.m104308a().m104322a(i11);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x005f  */
    @Override // com.efs.sdk.base.http.AbsHttpListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onSuccess(@NonNull HttpResponse httpResponse) {
        if (!((Map) httpResponse.extra).containsKey("flow_limit") || !Boolean.FALSE.toString().equals(((Map) httpResponse.extra).get("flow_limit"))) {
            String str = ((Map) httpResponse.extra).containsKey("type") ? (String) ((Map) httpResponse.extra).get("type") : "";
            if (((Map) httpResponse.extra).containsKey("size")) {
                String str2 = (String) ((Map) httpResponse.extra).get("size");
                int i11 = !TextUtils.isEmpty(str2) ? Integer.parseInt(str2) : 0;
                HandlerC25494c handlerC25494cM104260a = HandlerC25494c.m104260a();
                Message messageObtain = Message.obtain();
                messageObtain.what = 0;
                messageObtain.obj = str;
                messageObtain.arg1 = i11;
                handlerC25494cM104260a.sendMessage(messageObtain);
            }
        }
        m104255b(httpResponse);
        C25530f.a.f97237a.f97235c.f97228b.incrementAndGet();
        m104256c(httpResponse);
        m104254a(httpResponse);
    }

    /* renamed from: b */
    private static void m104255b(HttpResponse httpResponse) {
        C25530f.a.f97237a.m104346a(String.valueOf(httpResponse.getHttpCode()), httpResponse.getBizCode(), httpResponse.getReqUrl());
    }

    @Override // com.efs.sdk.base.http.AbsHttpListener
    public final void onError(@Nullable HttpResponse httpResponse) {
        m104254a(httpResponse);
        if (httpResponse == null) {
            return;
        }
        m104255b(httpResponse);
        m104256c(httpResponse);
    }

    /* renamed from: a */
    public static C25491d m104253a() {
        return a.f97106a;
    }

    /* renamed from: a */
    private static void m104254a(@Nullable HttpResponse httpResponse) {
        String str;
        if (ControllerCenter.getGlobalEnvStruct().isDebug()) {
            if (httpResponse == null) {
                str = "upload result : false";
            } else {
                str = "upload result : " + httpResponse.succ + ", resp is " + httpResponse.toString();
            }
            Log.m104359i("efs.px.api", str);
        }
    }
}
