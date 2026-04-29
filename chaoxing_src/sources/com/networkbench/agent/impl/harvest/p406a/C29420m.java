package com.networkbench.agent.impl.harvest.p406a;

import android.text.TextUtils;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.agent.impl.util.C29682ag;
import com.networkbench.agent.impl.util.C29696g;
import com.networkbench.agent.impl.util.C29705p;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.harvest.a.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29420m {

    /* renamed from: g */
    private static final C29420m f111128g = new C29420m();

    /* renamed from: m */
    private C29696g f111140m;

    /* renamed from: f */
    private final InterfaceC29242e f111134f = C29243f.m117462a();

    /* renamed from: a */
    public String f111129a = "";

    /* renamed from: b */
    public String f111130b = "";

    /* renamed from: c */
    public boolean f111131c = true;

    /* renamed from: d */
    public String f111132d = "";

    /* renamed from: e */
    public String f111133e = "";

    /* renamed from: h */
    private String f111135h = "";

    /* renamed from: i */
    private boolean f111136i = false;

    /* renamed from: j */
    private Map<String, Object> f111137j = new HashMap();

    /* renamed from: l */
    private long f111139l = System.currentTimeMillis();

    /* renamed from: k */
    private long f111138k = System.nanoTime();

    /* renamed from: a */
    public static C29420m m118433a() {
        return f111128g;
    }

    /* renamed from: b */
    public long m118439b() {
        return this.f111139l + ((System.nanoTime() - this.f111138k) / 1000000);
    }

    /* renamed from: c */
    public C29696g m118440c() {
        try {
        } catch (Throwable th2) {
            C29705p.f112214B.mo117455a("generate encryptContent error:", th2);
        }
        if (TextUtils.isEmpty(this.f111135h)) {
            return null;
        }
        this.f111140m = new C29696g(this.f111135h);
        C29705p.m119822v().m119856a(this.f111140m);
        return this.f111140m;
    }

    /* renamed from: b */
    private String m118434b(String str) {
        Object objM118436d = m118436d(str);
        return objM118436d != null ? objM118436d.toString() : "";
    }

    /* renamed from: d */
    private Object m118436d(String str) {
        if (this.f111137j.containsKey(str)) {
            return this.f111137j.get(str);
        }
        return null;
    }

    /* renamed from: a */
    public void m118437a(String str) {
        try {
            this.f111138k = System.nanoTime();
            this.f111139l = C29682ag.m119681q(str);
        } catch (Throwable th2) {
            this.f111134f.mo117461e("error get dc time stamp, dc value is:" + str + ", error:" + th2.getMessage());
        }
    }

    private C29420m() {
    }

    /* renamed from: a */
    public void m118438a(Map<String, Object> map) {
        this.f111137j = map;
        this.f111130b = m118434b(SocializeProtocolConstants.PROTOCOL_KEY_AK);
        this.f111129a = m118434b("sk");
        this.f111132d = m118434b("so_host");
        this.f111133e = m118434b("tySm2Cert");
        if (C29705p.m119822v().f112239C && TextUtils.isEmpty(this.f111133e)) {
            this.f111134f.mo117457b("tySm2Cert config is empty");
        }
        this.f111131c = m118435c("so_disabled").doubleValue() != 0.0d;
        try {
            this.f111135h = m118434b("tySecretKey");
        } catch (Throwable unused) {
        }
        this.f111136i = m118435c("vd").doubleValue() == 1.0d;
        C29705p.m119822v().f112241E = this.f111136i;
        C29705p.m119822v().m119914d(this.f111135h);
        if (TextUtils.isEmpty(this.f111135h)) {
            return;
        }
        m118440c();
    }

    /* renamed from: c */
    private Double m118435c(String str) {
        try {
            Object objM118436d = m118436d(str);
            if (objM118436d != null) {
                return (Double) objM118436d;
            }
        } catch (Throwable th2) {
            this.f111134f.mo117455a("parseKeyDouble error!", th2);
        }
        return Double.valueOf(0.0d);
    }
}
