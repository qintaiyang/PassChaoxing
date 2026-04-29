package com.networkbench.agent.impl.socket;

import android.text.TextUtils;
import com.networkbench.agent.impl.p391d.C29244g;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.socket.r */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29649r {

    /* renamed from: c */
    private static final ConcurrentHashMap<String, a> f112019c = new ConcurrentHashMap<>();

    /* renamed from: a */
    public static final ConcurrentHashMap<String, b> f112017a = new ConcurrentHashMap<>();

    /* renamed from: b */
    public static final Map<String, String> f112018b = new ConcurrentHashMap();

    /* renamed from: d */
    private static final InterfaceC29242e f112020d = new C29244g();

    /* renamed from: e */
    private static final C29646o f112021e = new C29646o();

    /* renamed from: a */
    public static void m119219a(String str, int i11) {
        if (TextUtils.isEmpty(str) || i11 < 0) {
            return;
        }
        f112017a.put(str, new b(i11));
    }

    /* renamed from: b */
    public static void m119222b(String str, int i11) {
        if (TextUtils.isEmpty(str) || i11 < 0) {
            return;
        }
        ConcurrentHashMap<String, a> concurrentHashMap = f112019c;
        if (concurrentHashMap.get(str) == null) {
            concurrentHashMap.put(str, new a(i11));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.networkbench.agent.impl.socket.r$a */
    public static class a {

        /* renamed from: a */
        int f112022a;

        /* renamed from: b */
        boolean f112023b = false;

        public a(int i11) {
            this.f112022a = i11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.networkbench.agent.impl.socket.r$b */
    public static class b {

        /* renamed from: a */
        public int f112024a;

        /* renamed from: b */
        public boolean f112025b = false;

        public b(int i11) {
            this.f112024a = i11;
        }
    }

    /* renamed from: a */
    public static int m119217a(String str) {
        if (str == null) {
            return -1;
        }
        ConcurrentHashMap<String, b> concurrentHashMap = f112017a;
        if (concurrentHashMap.get(str) == null || concurrentHashMap.get(str).f112025b) {
            return -1;
        }
        concurrentHashMap.get(str).f112025b = true;
        return concurrentHashMap.get(str).f112024a;
    }

    /* renamed from: b */
    public static int m119221b(String str) {
        if (str == null) {
            return -1;
        }
        ConcurrentHashMap<String, a> concurrentHashMap = f112019c;
        if (concurrentHashMap.get(str) == null || concurrentHashMap.get(str).f112023b) {
            return -1;
        }
        concurrentHashMap.get(str).f112023b = true;
        return concurrentHashMap.get(str).f112022a;
    }

    /* renamed from: a */
    public static C29646o m119218a() {
        return f112021e;
    }

    /* renamed from: a */
    public static void m119220a(String str, int i11, int i12) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        f112020d.mo117454a("hostName:" + str + ", firstPackageTime:" + i11 + ", remainPackageTime:" + i12);
        C29646o c29646o = f112021e;
        if (c29646o.m119197a(str)) {
            c29646o.m119198b(str).m119193a(i11);
            c29646o.m119198b(str).m119195b(i12);
        } else {
            c29646o.m119196a(str, i11, i12);
        }
    }
}
