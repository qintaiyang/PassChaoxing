package com.huawei.hms.hatool;

import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.hatool.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27417f implements InterfaceRunnableC27420g {

    /* renamed from: a */
    private byte[] f103215a;

    /* renamed from: b */
    private String f103216b;

    /* renamed from: c */
    private String f103217c;

    /* renamed from: d */
    private String f103218d;

    /* renamed from: e */
    private String f103219e;

    /* renamed from: f */
    private List<C27407b1> f103220f;

    /* renamed from: a */
    private C27442n0 m110190a(Map<String, String> map) {
        return AbstractC27462w.m110481a(this.f103216b, this.f103215a, map);
    }

    /* renamed from: a */
    private Map<String, String> m110191a() {
        return C27432k.m110282b(this.f103217c, this.f103219e, this.f103218d);
    }

    /* renamed from: b */
    private void m110192b() {
        C27406b0.m110131c().m110132a(new C27413d1(this.f103220f, this.f103217c, this.f103218d, this.f103219e));
    }

    @Override // java.lang.Runnable
    public void run() {
        C27460v.m110474c("hmsSdk", "send data running");
        int iM110338b = m110190a(m110191a()).m110338b();
        if (iM110338b != 200) {
            m110192b();
            return;
        }
        C27460v.m110472b("hmsSdk", "events PostRequest sendevent TYPE : %s, TAG : %s, resultCode: %d ,reqID:" + this.f103218d, this.f103219e, this.f103217c, Integer.valueOf(iM110338b));
    }

    public C27417f(byte[] bArr, String str, String str2, String str3, String str4, List<C27407b1> list) {
        this.f103215a = (byte[]) bArr.clone();
        this.f103216b = str;
        this.f103217c = str2;
        this.f103219e = str3;
        this.f103218d = str4;
        this.f103220f = list;
    }
}
