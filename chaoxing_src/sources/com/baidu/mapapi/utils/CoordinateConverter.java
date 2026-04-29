package com.baidu.mapapi.utils;

import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapsdkplatform.comapi.util.CoordTrans;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class CoordinateConverter {

    /* renamed from: a */
    private LatLng f13763a;

    /* renamed from: b */
    private CoordType f13764b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum CoordType {
        GPS,
        COMMON,
        BD09LL,
        BD09MC
    }

    /* renamed from: a */
    private static LatLng m14720a(LatLng latLng, String str) {
        if (latLng == null) {
            return null;
        }
        return CoordUtil.Coordinate_encryptEx((float) latLng.longitude, (float) latLng.latitude, str);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapapi.utils.CoordinateConverter$a */
    public static /* synthetic */ class C4958a {

        /* renamed from: a */
        static final /* synthetic */ int[] f13765a;

        static {
            int[] iArr = new int[CoordType.values().length];
            f13765a = iArr;
            try {
                iArr[CoordType.COMMON.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f13765a[CoordType.GPS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f13765a[CoordType.BD09LL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f13765a[CoordType.BD09MC.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* renamed from: b */
    private static LatLng m14721b(LatLng latLng) {
        return m14720a(latLng, "bd09mc");
    }

    /* renamed from: c */
    private static LatLng m14722c(LatLng latLng) {
        return m14720a(latLng, "gcj02");
    }

    /* renamed from: d */
    private static LatLng m14723d(LatLng latLng) {
        return m14720a(latLng, "wgs84");
    }

    public LatLng convert() {
        if (this.f13763a == null) {
            return null;
        }
        if (this.f13764b == null) {
            this.f13764b = CoordType.GPS;
        }
        int i11 = C4958a.f13765a[this.f13764b.ordinal()];
        if (i11 == 1) {
            return m14722c(this.f13763a);
        }
        if (i11 == 2) {
            return m14723d(this.f13763a);
        }
        if (i11 == 3) {
            return m14719a(this.f13763a);
        }
        if (i11 != 4) {
            return null;
        }
        return m14721b(this.f13763a);
    }

    public CoordinateConverter coord(LatLng latLng) {
        this.f13763a = latLng;
        return this;
    }

    public CoordinateConverter from(CoordType coordType) {
        this.f13764b = coordType;
        return this;
    }

    /* renamed from: a */
    private static LatLng m14719a(LatLng latLng) {
        if (latLng == null) {
            return null;
        }
        return CoordTrans.baiduToGcj(latLng);
    }
}
