package com.baidu.platform.comapi.map.p191d0;

import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.map.MapController;
import com.baidu.platform.comapi.map.MapViewInterface;
import java.util.IllegalFormatException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.comapi.map.d0.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5197c {

    /* renamed from: a */
    private float f15023a;

    /* renamed from: b */
    private StringBuffer f15024b = new StringBuffer();

    /* renamed from: c */
    private StringBuffer f15025c = new StringBuffer();

    /* renamed from: d */
    private MapController f15026d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.platform.comapi.map.d0.c$b */
    public enum b {
        ZOOM_OUT,
        ZOOM_IN,
        FLING,
        MOVE,
        ROTATE,
        DOUBLE_CLICK_ZOOM_IN,
        TWO_CLICK_ZOOM_OUT,
        MOVE_OVERLOOK
    }

    /* renamed from: d */
    private void m16385d(float f11) {
        this.f15023a = f11;
    }

    /* renamed from: a */
    public void m16388a() {
        m16383a(b.FLING);
    }

    /* renamed from: b */
    public void m16391b(float f11) {
        m16383a(b.TWO_CLICK_ZOOM_OUT);
        m16385d(f11);
    }

    /* renamed from: c */
    public void m16393c(float f11) {
        if (m16387f(f11)) {
            m16383a(b.ZOOM_OUT);
        }
        if (m16386e(f11)) {
            m16383a(b.ZOOM_IN);
        }
        m16385d(f11);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.platform.comapi.map.d0.c$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        static final /* synthetic */ int[] f15027a;

        static {
            int[] iArr = new int[b.values().length];
            f15027a = iArr;
            try {
                iArr[b.MOVE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15027a[b.FLING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f15027a[b.ZOOM_OUT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f15027a[b.ZOOM_IN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f15027a[b.ROTATE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f15027a[b.DOUBLE_CLICK_ZOOM_IN.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f15027a[b.TWO_CLICK_ZOOM_OUT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f15027a[b.MOVE_OVERLOOK.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    /* renamed from: e */
    private boolean m16386e(float f11) {
        return f11 < this.f15023a;
    }

    /* renamed from: f */
    private boolean m16387f(float f11) {
        return f11 > this.f15023a;
    }

    /* renamed from: a */
    public void m16389a(float f11) {
        m16383a(b.DOUBLE_CLICK_ZOOM_IN);
        m16385d(f11);
    }

    /* renamed from: d */
    public void m16394d() {
        m16383a(b.MOVE);
    }

    public C5197c(MapController mapController) {
        this.f15026d = mapController;
    }

    /* renamed from: b */
    public void m16390b() {
        m16383a(b.MOVE_OVERLOOK);
    }

    /* renamed from: a */
    private void m16383a(b bVar) {
        MapViewInterface mapView;
        String strM16384b;
        MapController mapController = this.f15026d;
        if (mapController == null || (mapView = mapController.getMapView()) == null) {
            return;
        }
        GeoPoint mapCenter = mapView.getMapCenter();
        try {
            strM16384b = String.format("(%s,%d,%d,%d,%d)", m16384b(bVar), Double.valueOf(mapCenter.getLongitudeE6()), Double.valueOf(mapCenter.getLatitudeE6()), Integer.valueOf((int) mapView.getZoomLevel()), Long.valueOf(System.currentTimeMillis()));
        } catch (IllegalFormatException unused) {
            strM16384b = m16384b(bVar);
        }
        StringBuffer stringBuffer = this.f15024b;
        if (stringBuffer == null) {
            return;
        }
        stringBuffer.append(strM16384b);
        StringBuffer stringBuffer2 = this.f15025c;
        if (stringBuffer2 == null) {
            return;
        }
        stringBuffer2.append(m16384b(bVar));
    }

    /* renamed from: b */
    private String m16384b(b bVar) {
        switch (a.f15027a[bVar.ordinal()]) {
            case 1:
            case 2:
                return "0";
            case 3:
                return "1";
            case 4:
                return "2";
            case 5:
                return "3";
            case 6:
                return "4";
            case 7:
                return "5";
            case 8:
                return "6";
            default:
                return "";
        }
    }

    /* renamed from: c */
    public void m16392c() {
        m16383a(b.ROTATE);
    }
}
