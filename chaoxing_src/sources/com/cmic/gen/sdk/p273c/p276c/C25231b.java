package com.cmic.gen.sdk.p273c.p276c;

import com.cmic.gen.sdk.C25198a;
import com.cmic.gen.sdk.p273c.p275b.AbstractC25220a;
import com.cmic.gen.sdk.p273c.p275b.C25224e;
import com.cmic.gen.sdk.p279e.C25244c;
import com.cmic.gen.sdk.p279e.C25258q;
import java.net.SocketException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.cmic.gen.sdk.c.c.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25231b extends C25232c {

    /* renamed from: b */
    private final C25224e f95862b;

    /* renamed from: c */
    private boolean f95863c;

    /* renamed from: a */
    public void m103113a(C25198a c25198a) throws SocketException {
        String[] strArrM103259a;
        AbstractC25220a abstractC25220aM103082c = this.f95862b.m103082c();
        abstractC25220aM103082c.m103062u(c25198a.m102907b("socketip"));
        C25244c.m103188b("GetPrePhonescripParam", "socket socketip = " + c25198a.m102907b("socketip"));
        if (!this.f95863c) {
            if (c25198a.m102909b("isCloseIpv4", false)) {
                strArrM103259a = null;
            } else {
                strArrM103259a = C25258q.m103259a(true);
                abstractC25220aM103082c.m103058q(strArrM103259a[0]);
            }
            if (!c25198a.m102909b("isCloseIpv6", false)) {
                if (strArrM103259a == null) {
                    strArrM103259a = C25258q.m103259a(true);
                }
                abstractC25220aM103082c.m103059r(strArrM103259a[1]);
            }
            this.f95863c = true;
        }
        abstractC25220aM103082c.m103055n(abstractC25220aM103082c.m103102x(c25198a.m102907b("appkey")));
        this.f95862b.m103077a(abstractC25220aM103082c);
        this.f95862b.m103078a(true);
        this.f95864a = this.f95862b.mo103066b().toString();
    }

    public C25231b(String str, C25224e c25224e, String str2, String str3) {
        super(str, c25224e, str2, str3);
        this.f95863c = false;
        this.f95862b = c25224e;
    }
}
