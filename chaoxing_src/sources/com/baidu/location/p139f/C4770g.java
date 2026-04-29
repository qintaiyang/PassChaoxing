package com.baidu.location.p139f;

import android.content.Context;
import android.net.wifi.WifiInfo;
import android.telephony.TelephonyManager;
import com.baidu.location.p139f.p140a.C4718a;
import com.baidu.location.p139f.p140a.C4720b;
import java.util.HashSet;
import java.util.List;

/* renamed from: com.baidu.location.f.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4770g {

    /* renamed from: d */
    private static boolean f11601d;

    /* renamed from: e */
    private static C4766e f11602e;

    /* renamed from: a */
    private boolean f11603a = true;

    /* renamed from: b */
    private boolean f11604b = true;

    /* renamed from: c */
    private boolean f11605c = false;

    /* renamed from: com.baidu.location.f.g$a */
    public enum a {
        ONLY_CELL_MODE,
        ONLY_WIFI_MODE,
        GET_ALL_DATA
    }

    /* renamed from: a */
    public C4717a m13756a(C4717a c4717a, TelephonyManager telephonyManager) {
        return C4718a.m13490a().m13520b(c4717a, telephonyManager);
    }

    /* renamed from: b */
    public HashSet<String> m13767b(C4717a c4717a) {
        return C4718a.m13490a().m13526c(c4717a);
    }

    /* renamed from: c */
    public long m13771c() {
        return C4720b.m13530a().m13550c();
    }

    /* renamed from: d */
    public C4717a m13774d(int i11) {
        if (this.f11605c && this.f11603a) {
            return C4718a.m13490a().m13525c(i11);
        }
        return null;
    }

    /* renamed from: e */
    public C4776k m13776e(int i11) {
        if (this.f11605c && this.f11604b) {
            return C4720b.m13530a().m13542a(i11);
        }
        return null;
    }

    /* renamed from: com.baidu.location.f.g$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a */
        static final /* synthetic */ int[] f11606a;

        static {
            int[] iArr = new int[a.values().length];
            f11606a = iArr;
            try {
                iArr[a.ONLY_CELL_MODE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11606a[a.ONLY_WIFI_MODE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f11606a[a.GET_ALL_DATA.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* renamed from: h */
    public static C4766e m13755h() {
        return f11602e;
    }

    /* renamed from: a */
    public String m13757a(int i11, boolean z11, C4776k c4776k, int i12) {
        return C4720b.m13530a().m13543a(i11, z11, c4776k, i12);
    }

    /* renamed from: b */
    public void m13768b() {
        if (this.f11603a) {
            C4718a.m13490a().m13522b();
        }
        if (this.f11604b) {
            C4720b.m13530a().m13549b();
        }
        this.f11605c = false;
    }

    /* renamed from: c */
    public String m13772c(C4717a c4717a) {
        return C4718a.m13490a().m13521b(c4717a);
    }

    /* renamed from: d */
    public boolean m13775d() {
        return C4718a.m13490a().m13527c();
    }

    /* renamed from: e */
    public String m13777e() {
        return C4720b.m13530a().m13552e();
    }

    /* renamed from: a */
    public String m13758a(WifiInfo wifiInfo, String str) {
        return C4720b.m13530a().m13544a(wifiInfo, str);
    }

    /* renamed from: b */
    public void m13769b(int i11) {
        if (i11 >= 0) {
            C4720b.m13530a().m13546a(i11);
        }
    }

    /* renamed from: c */
    public void m13773c(int i11) {
        C4718a.m13490a().m13523b(Math.max(i11, 29));
    }

    /* renamed from: f */
    public WifiInfo m13778f() {
        return C4720b.m13530a().m13553f();
    }

    /* renamed from: g */
    public C4776k m13779g() {
        return C4720b.m13530a().m13551d();
    }

    /* renamed from: a */
    public String m13759a(C4717a c4717a) {
        return C4718a.m13490a().m13515a(c4717a);
    }

    /* renamed from: b */
    public void m13770b(boolean z11) {
        C4718a.m13490a().m13524b(z11);
    }

    /* renamed from: a */
    public String m13760a(C4776k c4776k, int i11, String str, boolean z11, int i12) {
        return C4720b.m13530a().m13545a(c4776k, i11, str, z11, i12);
    }

    /* renamed from: a */
    public void m13761a(int i11) {
        if (i11 >= 0) {
            C4718a.m13490a().m13516a(i11);
        }
    }

    /* renamed from: a */
    public void m13762a(Context context, List<String> list) {
        if (this.f11603a) {
            C4718a.m13490a().m13517a(context);
        }
        if (this.f11604b) {
            C4720b.m13530a().m13547a(context, list);
        }
        this.f11605c = true;
    }

    /* renamed from: a */
    public void m13763a(C4766e c4766e) {
        f11602e = c4766e;
    }

    /* renamed from: a */
    public void m13764a(a aVar) {
        int i11 = AnonymousClass1.f11606a[aVar.ordinal()];
        if (i11 == 1) {
            this.f11603a = true;
            this.f11604b = false;
            return;
        }
        if (i11 == 2) {
            this.f11603a = false;
            this.f11604b = true;
        } else if (i11 == 3) {
            this.f11603a = true;
            this.f11604b = true;
        } else {
            throw new IllegalArgumentException("Illegal this mode : " + aVar);
        }
    }

    /* renamed from: a */
    public void m13765a(boolean z11) {
        C4718a.m13490a().m13518a(z11);
    }

    /* renamed from: a */
    public static boolean m13754a() {
        return f11601d;
    }

    /* renamed from: a */
    public boolean m13766a(C4717a c4717a, C4717a c4717a2) {
        return C4718a.m13490a().m13519a(c4717a, c4717a2);
    }
}
