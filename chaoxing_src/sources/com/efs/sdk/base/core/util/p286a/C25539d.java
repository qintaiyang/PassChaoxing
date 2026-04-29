package com.efs.sdk.base.core.util.p286a;

import androidx.annotation.NonNull;
import com.efs.sdk.base.core.util.concurrent.InterfaceC25543b;
import com.efs.sdk.base.http.AbsHttpListener;
import com.efs.sdk.base.http.HttpEnv;
import com.efs.sdk.base.http.HttpResponse;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.efs.sdk.base.core.util.a.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class C25539d {

    /* renamed from: a */
    public C25537b f97276a;

    /* renamed from: b */
    private List<InterfaceC25543b<HttpResponse>> f97277b;

    /* renamed from: a */
    public final C25539d m104393a(@NonNull Map<String, String> map) {
        this.f97276a.f97269b = map;
        return this;
    }

    /* renamed from: a */
    public final C25539d m104392a(String str, String str2) {
        C25537b c25537b = this.f97276a;
        if (c25537b.f97273f == null) {
            c25537b.f97273f = new HashMap(5);
        }
        this.f97276a.f97273f.put(str, str2);
        return this;
    }

    public C25539d(@NonNull String str) {
        C25537b c25537b = new C25537b();
        this.f97276a = c25537b;
        c25537b.f97268a = str;
    }

    /* renamed from: a */
    public final C25539d m104391a(@NonNull AbsHttpListener absHttpListener) {
        if (this.f97277b == null) {
            this.f97277b = new ArrayList(5);
        }
        this.f97277b.add(absHttpListener);
        return this;
    }

    /* renamed from: a */
    public final C25538c m104390a() {
        C25538c c25538c = new C25538c(this.f97276a);
        List<InterfaceC25543b<HttpResponse>> list = this.f97277b;
        if (list != null && list.size() > 0) {
            c25538c.m104399a(this.f97277b);
        }
        List<InterfaceC25543b<HttpResponse>> httpListenerList = HttpEnv.getInstance().getHttpListenerList();
        if (httpListenerList != null && httpListenerList.size() > 0) {
            c25538c.m104399a(httpListenerList);
        }
        return c25538c;
    }
}
