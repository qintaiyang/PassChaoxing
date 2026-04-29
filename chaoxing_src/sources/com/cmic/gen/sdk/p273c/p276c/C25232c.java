package com.cmic.gen.sdk.p273c.p276c;

import android.net.Network;
import com.cmic.gen.sdk.auth.C25209c;
import com.cmic.gen.sdk.p273c.p275b.AbstractC25227h;
import com.cmic.gen.sdk.p273c.p275b.C25225f;
import com.cmic.gen.sdk.p279e.C25247f;
import java.util.HashMap;
import java.util.Map;
import org.apache.http.protocol.HTTP;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.cmic.gen.sdk.c.c.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25232c {

    /* renamed from: a */
    String f95864a;

    /* renamed from: b */
    private final String f95865b;

    /* renamed from: c */
    private final Map<String, String> f95866c;

    /* renamed from: d */
    private final String f95867d;

    /* renamed from: e */
    private boolean f95868e;

    /* renamed from: f */
    private final String f95869f;

    /* renamed from: g */
    private Network f95870g;

    /* renamed from: h */
    private long f95871h;

    /* renamed from: i */
    private final String f95872i;

    /* renamed from: j */
    private int f95873j;

    /* renamed from: k */
    private final AbstractC25227h f95874k;

    private C25232c(String str, Map<String, String> map, AbstractC25227h abstractC25227h, String str2, String str3) {
        this.f95868e = false;
        this.f95865b = str;
        this.f95874k = abstractC25227h;
        map = map == null ? new HashMap<>() : map;
        this.f95866c = map;
        this.f95864a = abstractC25227h == null ? "" : abstractC25227h.mo103066b().toString();
        this.f95867d = str2;
        this.f95869f = str3;
        this.f95872i = abstractC25227h != null ? abstractC25227h.mo103040a() : "";
        map.put("interfaceVersion", "1.0");
        if (abstractC25227h instanceof C25225f) {
            map.put("timestamp", ((C25225f) abstractC25227h).m103085c());
        }
        m103114l();
    }

    /* renamed from: a */
    public void m103118a(String str, String str2) {
        this.f95866c.put(str, str2);
    }

    /* renamed from: l */
    private void m103114l() {
        this.f95866c.put("sdkVersion", C25209c.SDK_VERSION);
        this.f95866c.put("Content-Type", "application/json");
        this.f95866c.put("CMCC-EncryptType", "STD");
        this.f95866c.put("traceId", this.f95869f);
        this.f95866c.put("appid", this.f95872i);
        this.f95866c.put("connection", HTTP.CONN_KEEP_ALIVE);
    }

    /* renamed from: a */
    public String m103115a() {
        return this.f95865b;
    }

    /* renamed from: b */
    public boolean m103120b() {
        return this.f95868e;
    }

    /* renamed from: c */
    public Map<String, String> m103121c() {
        return this.f95866c;
    }

    /* renamed from: d */
    public String m103122d() {
        return this.f95864a;
    }

    /* renamed from: e */
    public String m103123e() {
        return this.f95867d;
    }

    /* renamed from: f */
    public String m103124f() {
        return this.f95869f;
    }

    /* renamed from: g */
    public boolean m103125g() {
        return !C25247f.m103195a(this.f95869f) || this.f95865b.contains("logReport") || this.f95865b.contains("uniConfig");
    }

    /* renamed from: h */
    public Network m103126h() {
        return this.f95870g;
    }

    /* renamed from: i */
    public long m103127i() {
        return this.f95871h;
    }

    /* renamed from: j */
    public boolean m103128j() {
        int i11 = this.f95873j;
        this.f95873j = i11 + 1;
        return i11 < 2;
    }

    /* renamed from: k */
    public AbstractC25227h m103129k() {
        return this.f95874k;
    }

    /* renamed from: a */
    public void m103119a(boolean z11) {
        this.f95868e = z11;
    }

    /* renamed from: a */
    public void m103117a(Network network) {
        this.f95870g = network;
    }

    /* renamed from: a */
    public void m103116a(long j11) {
        this.f95871h = j11;
    }

    public C25232c(String str, AbstractC25227h abstractC25227h, String str2, String str3) {
        this(str, null, abstractC25227h, str2, str3);
    }
}
