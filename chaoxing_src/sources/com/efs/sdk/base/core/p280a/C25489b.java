package com.efs.sdk.base.core.p280a;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.p285d.C25526b;
import com.efs.sdk.base.core.p285d.C25530f;
import com.efs.sdk.base.core.util.concurrent.InterfaceC25544c;
import com.efs.sdk.base.http.AbsHttpListener;
import com.efs.sdk.base.http.HttpResponse;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.efs.sdk.base.core.a.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class C25489b extends AbsHttpListener {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.efs.sdk.base.core.a.b$a */
    public static class a {

        /* renamed from: a */
        private static final C25489b f97090a = new C25489b(0);
    }

    public /* synthetic */ C25489b(byte b11) {
        this();
    }

    @Override // com.efs.sdk.base.core.util.concurrent.InterfaceC25543b
    /* renamed from: a */
    public final /* bridge */ /* synthetic */ void mo104248a(@NonNull InterfaceC25544c<HttpResponse> interfaceC25544c, @Nullable HttpResponse httpResponse) {
        HttpResponse httpResponse2 = httpResponse;
        if (httpResponse2 != null) {
            C25488a.m104239a();
            C25488a.m104241a(httpResponse2);
        }
    }

    private C25489b() {
    }

    @Override // com.efs.sdk.base.http.AbsHttpListener
    public final void onError(@Nullable HttpResponse httpResponse) {
        if (httpResponse == null) {
            return;
        }
        m104247a(httpResponse);
    }

    /* renamed from: a */
    public static C25489b m104246a() {
        return a.f97090a;
    }

    @Override // com.efs.sdk.base.http.AbsHttpListener
    public final void onSuccess(@NonNull HttpResponse httpResponse) throws NumberFormatException {
        m104247a(httpResponse);
        if (((Map) httpResponse.extra).containsKey("cver")) {
            String str = (String) ((Map) httpResponse.extra).get("cver");
            if (!TextUtils.isEmpty(str)) {
                int i11 = Integer.parseInt(str);
                C25530f c25530f = C25530f.a.f97237a;
                if (c25530f.f97234b != null && ControllerCenter.getGlobalEnvStruct().isEnableWaStat()) {
                    C25526b c25526b = new C25526b("efs_core", "config_coverage", c25530f.f97233a.f97227c);
                    c25526b.put("cver", Integer.valueOf(i11));
                    c25530f.f97234b.send(c25526b);
                }
            }
        }
    }

    /* renamed from: a */
    private static void m104247a(@NonNull HttpResponse httpResponse) {
        C25530f.a.f97237a.m104346a(String.valueOf(httpResponse.getHttpCode()), httpResponse.getBizCode(), httpResponse.getReqUrl());
    }
}
