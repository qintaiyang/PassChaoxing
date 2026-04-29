package com.baidu.location.p106f;

import android.content.Context;
import android.net.wifi.WifiInfo;
import android.telephony.TelephonyManager;
import com.baidu.location.p106f.p107a.C4192a;
import com.baidu.location.p106f.p107a.C4194b;
import java.util.HashSet;
import java.util.List;

/* renamed from: com.baidu.location.f.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4244g {

    /* renamed from: d */
    private static boolean f9874d;

    /* renamed from: e */
    private static C4240e f9875e;

    /* renamed from: a */
    private boolean f9876a = true;

    /* renamed from: b */
    private boolean f9877b = true;

    /* renamed from: c */
    private boolean f9878c = false;

    /* renamed from: com.baidu.location.f.g$a */
    public enum a {
        ONLY_CELL_MODE,
        ONLY_WIFI_MODE,
        GET_ALL_DATA
    }

    /* renamed from: a */
    public C4191a m10475a(C4191a c4191a, TelephonyManager telephonyManager) {
        return C4192a.m10209a().m10239b(c4191a, telephonyManager);
    }

    /* renamed from: b */
    public HashSet<String> m10486b(C4191a c4191a) {
        return C4192a.m10209a().m10245c(c4191a);
    }

    /* renamed from: c */
    public long m10490c() {
        return C4194b.m10249a().m10269c();
    }

    /* renamed from: d */
    public C4191a m10493d(int i9) {
        if (this.f9878c && this.f9876a) {
            return C4192a.m10209a().m10244c(i9);
        }
        return null;
    }

    /* renamed from: e */
    public C4250k m10495e(int i9) {
        if (this.f9878c && this.f9877b) {
            return C4194b.m10249a().m10261a(i9);
        }
        return null;
    }

    /* renamed from: com.baidu.location.f.g$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a */
        static final /* synthetic */ int[] f9879a;

        static {
            int[] iArr = new int[a.values().length];
            f9879a = iArr;
            try {
                iArr[a.ONLY_CELL_MODE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f9879a[a.ONLY_WIFI_MODE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f9879a[a.GET_ALL_DATA.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* renamed from: h */
    public static C4240e m10474h() {
        return f9875e;
    }

    /* renamed from: a */
    public String m10476a(int i9, boolean z9, C4250k c4250k, int i10) {
        return C4194b.m10249a().m10262a(i9, z9, c4250k, i10);
    }

    /* renamed from: b */
    public void m10487b() {
        if (this.f9876a) {
            C4192a.m10209a().m10241b();
        }
        if (this.f9877b) {
            C4194b.m10249a().m10268b();
        }
        this.f9878c = false;
    }

    /* renamed from: c */
    public String m10491c(C4191a c4191a) {
        return C4192a.m10209a().m10240b(c4191a);
    }

    /* renamed from: d */
    public boolean m10494d() {
        return C4192a.m10209a().m10246c();
    }

    /* renamed from: e */
    public String m10496e() {
        return C4194b.m10249a().m10271e();
    }

    /* renamed from: a */
    public String m10477a(WifiInfo wifiInfo, String str) {
        return C4194b.m10249a().m10263a(wifiInfo, str);
    }

    /* renamed from: b */
    public void m10488b(int i9) {
        if (i9 >= 0) {
            C4194b.m10249a().m10265a(i9);
        }
    }

    /* renamed from: c */
    public void m10492c(int i9) {
        C4192a.m10209a().m10242b(Math.max(i9, 29));
    }

    /* renamed from: f */
    public WifiInfo m10497f() {
        return C4194b.m10249a().m10272f();
    }

    /* renamed from: g */
    public C4250k m10498g() {
        return C4194b.m10249a().m10270d();
    }

    /* renamed from: a */
    public String m10478a(C4191a c4191a) {
        return C4192a.m10209a().m10234a(c4191a);
    }

    /* renamed from: b */
    public void m10489b(boolean z9) {
        C4192a.m10209a().m10243b(z9);
    }

    /* renamed from: a */
    public String m10479a(C4250k c4250k, int i9, String str, boolean z9, int i10) {
        return C4194b.m10249a().m10264a(c4250k, i9, str, z9, i10);
    }

    /* renamed from: a */
    public void m10480a(int i9) {
        if (i9 >= 0) {
            C4192a.m10209a().m10235a(i9);
        }
    }

    /* renamed from: a */
    public void m10481a(Context context, List<String> list) {
        if (this.f9876a) {
            C4192a.m10209a().m10236a(context);
        }
        if (this.f9877b) {
            C4194b.m10249a().m10266a(context, list);
        }
        this.f9878c = true;
    }

    /* renamed from: a */
    public void m10482a(C4240e c4240e) {
        f9875e = c4240e;
    }

    /* renamed from: a */
    public void m10483a(a aVar) {
        int i9 = AnonymousClass1.f9879a[aVar.ordinal()];
        if (i9 == 1) {
            this.f9876a = true;
            this.f9877b = false;
            return;
        }
        if (i9 == 2) {
            this.f9876a = false;
            this.f9877b = true;
        } else if (i9 == 3) {
            this.f9876a = true;
            this.f9877b = true;
        } else {
            throw new IllegalArgumentException("Illegal this mode : " + aVar);
        }
    }

    /* renamed from: a */
    public void m10484a(boolean z9) {
        C4192a.m10209a().m10237a(z9);
    }

    /* renamed from: a */
    public static boolean m10473a() {
        return f9874d;
    }

    /* renamed from: a */
    public boolean m10485a(C4191a c4191a, C4191a c4191a2) {
        return C4192a.m10209a().m10238a(c4191a, c4191a2);
    }
}
