package com.baidu.location.p110h.p112b;

import com.baidu.location.p110h.p112b.C4272a;

/* renamed from: com.baidu.location.h.b.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4273b {

    /* renamed from: a */
    private static int f9989a = -1;

    /* renamed from: b */
    private static int f9990b = -1;

    /* renamed from: c */
    private static int f9991c = -1;

    /* renamed from: d */
    private static int f9992d = -1;

    /* renamed from: e */
    private static int f9993e = -1;

    /* renamed from: f */
    private static int f9994f = -1;

    /* renamed from: com.baidu.location.h.b.b$1, reason: invalid class name */
    public class AnonymousClass1 {
    }

    /* renamed from: com.baidu.location.h.b.b$a */
    public static class a {

        /* renamed from: a */
        private static final C4273b f9996a = new C4273b(null);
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

    private C4273b() {
    }

    /* renamed from: a */
    public static C4273b m10552a() {
        return a.f9996a;
    }

    /* renamed from: com.baidu.location.h.b.b$2, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass2 {

        /* renamed from: a */
        static final /* synthetic */ int[] f9995a;

        static {
            int[] iArr = new int[b.values().length];
            f9995a = iArr;
            try {
                iArr[b.SUBWAY_STATIC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f9995a[b.TRAFFIC_STATUS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f9995a[b.VDR_INDOOR_SPEED_STATUS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f9995a[b.INDOOR_POI_DATA_STATUS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f9995a[b.OUTDOOR_POI_DATA_STATUS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f9995a[b.GPS_CHECKER_STATUS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public /* synthetic */ C4273b(AnonymousClass1 anonymousClass1) {
        this();
    }

    /* renamed from: a */
    public String m10553a(b bVar) {
        switch (AnonymousClass2.f9995a[bVar.ordinal()]) {
            case 1:
                if (f9989a == 0) {
                    return C4272a.e.f9986b;
                }
                return null;
            case 2:
                if (f9990b == 0) {
                    return C4272a.f.f9988b;
                }
                return null;
            case 3:
                if (f9991c == 0) {
                    return C4272a.c.f9982b;
                }
                return null;
            case 4:
                if (f9992d == 0) {
                    return C4272a.b.f9979a;
                }
                return null;
            case 5:
                if (f9993e == 0) {
                    return C4272a.d.f9983a;
                }
                return null;
            case 6:
                if (f9994f == 0) {
                    return C4272a.a.f9977a;
                }
                return null;
            default:
                return null;
        }
    }
}
