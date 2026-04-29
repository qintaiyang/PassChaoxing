package com.efs.sdk.base.core.p285d;

import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.p285d.C25530f;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import p693js.C35196j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.efs.sdk.base.core.d.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class HandlerC25531g extends AbstractHandlerC25525a {

    /* renamed from: b */
    private ConcurrentHashMap<String, a> f97238b = new ConcurrentHashMap<>(10);

    /* renamed from: a */
    public final void m104348a(String str, String str2, String str3) {
        String str4 = str + "_" + str2 + "_" + str3.trim();
        if (!this.f97238b.containsKey(str4) || this.f97238b.get(str4) == null) {
            this.f97238b.putIfAbsent(str4, new a(str, str2, str3));
        }
        this.f97238b.get(str4).f97242d.incrementAndGet();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.efs.sdk.base.core.d.g$a */
    public static class a {

        /* renamed from: a */
        String f97239a;

        /* renamed from: b */
        String f97240b;

        /* renamed from: c */
        String f97241c;

        /* renamed from: d */
        AtomicInteger f97242d = new AtomicInteger(0);

        public a(String str, String str2, String str3) {
            this.f97239a = str;
            this.f97240b = str2;
            this.f97241c = str3;
        }
    }

    @Override // com.efs.sdk.base.core.p285d.AbstractHandlerC25525a
    /* renamed from: a */
    public final void mo104338a() {
        try {
            if (this.f97218a != null && ControllerCenter.getGlobalEnvStruct().isEnableWaStat()) {
                Iterator<Map.Entry<String, a>> it = this.f97238b.entrySet().iterator();
                while (it.hasNext()) {
                    a value = it.next().getValue();
                    int i11 = value.f97242d.get();
                    if (i11 > 0) {
                        ControllerCenter controllerCenter = this.f97218a;
                        String str = value.f97239a;
                        String str2 = value.f97240b;
                        String str3 = value.f97241c;
                        C25526b c25526b = new C25526b("efs_core", "req_succ_rate", C25530f.a.f97237a.f97233a.f97227c);
                        c25526b.put("rep_code", str);
                        c25526b.put("px_code", str2);
                        c25526b.put("path", str3);
                        c25526b.put(C35196j.f132967g, Integer.valueOf(i11));
                        controllerCenter.send(c25526b);
                        value.f97242d.addAndGet(i11 * (-1));
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }
}
