package com.baidu.location.p143h.p145b;

import com.baidu.location.p143h.p145b.C4798a;

/* renamed from: com.baidu.location.h.b.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4799b {

    /* renamed from: a */
    private static int f11716a = -1;

    /* renamed from: b */
    private static int f11717b = -1;

    /* renamed from: c */
    private static int f11718c = -1;

    /* renamed from: d */
    private static int f11719d = -1;

    /* renamed from: e */
    private static int f11720e = -1;

    /* renamed from: f */
    private static int f11721f = -1;

    /* renamed from: com.baidu.location.h.b.b$1, reason: invalid class name */
    public class AnonymousClass1 {
    }

    /* renamed from: com.baidu.location.h.b.b$a */
    public static class a {

        /* renamed from: a */
        private static final C4799b f11723a = new C4799b(null);
    }

    /* renamed from: com.baidu.location.h.b.b$b */
    public enum b {
        SUBWAY_STATIC,
        TRAFFIC_STATUS,
        VDR_INDOOR_SPEED_STATUS,
        INDOOR_POI_DATA_STATUS,
        OUTDOOR_POI_DATA_STATUS,
        GPS_CHECKER_STATUS
    }

    private C4799b() {
    }

    /* renamed from: a */
    public static C4799b m13833a() {
        return a.f11723a;
    }

    /* renamed from: com.baidu.location.h.b.b$2, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass2 {

        /* renamed from: a */
        static final /* synthetic */ int[] f11722a;

        static {
            int[] iArr = new int[b.values().length];
            f11722a = iArr;
            try {
                iArr[b.SUBWAY_STATIC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11722a[b.TRAFFIC_STATUS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f11722a[b.VDR_INDOOR_SPEED_STATUS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f11722a[b.INDOOR_POI_DATA_STATUS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f11722a[b.OUTDOOR_POI_DATA_STATUS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f11722a[b.GPS_CHECKER_STATUS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public /* synthetic */ C4799b(AnonymousClass1 anonymousClass1) {
        this();
    }

    /* renamed from: a */
    public String m13834a(b bVar) {
        switch (AnonymousClass2.f11722a[bVar.ordinal()]) {
            case 1:
                if (f11716a == 0) {
                    return C4798a.e.f11713b;
                }
                return null;
            case 2:
                if (f11717b == 0) {
                    return C4798a.f.f11715b;
                }
                return null;
            case 3:
                if (f11718c == 0) {
                    return C4798a.c.f11709b;
                }
                return null;
            case 4:
                if (f11719d == 0) {
                    return C4798a.b.f11706a;
                }
                return null;
            case 5:
                if (f11720e == 0) {
                    return C4798a.d.f11710a;
                }
                return null;
            case 6:
                if (f11721f == 0) {
                    return C4798a.a.f11704a;
                }
                return null;
            default:
                return null;
        }
    }
}
