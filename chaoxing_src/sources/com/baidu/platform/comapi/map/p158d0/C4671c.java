package com.baidu.platform.comapi.map.p158d0;

import com.baidu.geofence.GeoFence;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.map.MapController;
import com.baidu.platform.comapi.map.MapViewInterface;
import com.chaoxing.aicore.persistent.guide.AiChannelData;
import java.util.IllegalFormatException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.comapi.map.d0.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4671c {

    /* renamed from: a */
    private float f13296a;

    /* renamed from: b */
    private StringBuffer f13297b = new StringBuffer();

    /* renamed from: c */
    private StringBuffer f13298c = new StringBuffer();

    /* renamed from: d */
    private MapController f13299d;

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
    private void m13104d(float f10) {
        this.f13296a = f10;
    }

    /* renamed from: a */
    public void m13107a() {
        m13102a(b.FLING);
    }

    /* renamed from: b */
    public void m13110b(float f10) {
        m13102a(b.TWO_CLICK_ZOOM_OUT);
        m13104d(f10);
    }

    /* renamed from: c */
    public void m13112c(float f10) {
        if (m13106f(f10)) {
            m13102a(b.ZOOM_OUT);
        }
        if (m13105e(f10)) {
            m13102a(b.ZOOM_IN);
        }
        m13104d(f10);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.platform.comapi.map.d0.c$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        static final /* synthetic */ int[] f13300a;

        static {
            int[] iArr = new int[b.values().length];
            f13300a = iArr;
            try {
                iArr[b.MOVE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f13300a[b.FLING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f13300a[b.ZOOM_OUT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f13300a[b.ZOOM_IN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f13300a[b.ROTATE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f13300a[b.DOUBLE_CLICK_ZOOM_IN.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f13300a[b.TWO_CLICK_ZOOM_OUT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f13300a[b.MOVE_OVERLOOK.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    /* renamed from: e */
    private boolean m13105e(float f10) {
        return f10 < this.f13296a;
    }

    /* renamed from: f */
    private boolean m13106f(float f10) {
        return f10 > this.f13296a;
    }

    /* renamed from: a */
    public void m13108a(float f10) {
        m13102a(b.DOUBLE_CLICK_ZOOM_IN);
        m13104d(f10);
    }

    /* renamed from: d */
    public void m13113d() {
        m13102a(b.MOVE);
    }

    public C4671c(MapController mapController) {
        this.f13299d = mapController;
    }

    /* renamed from: b */
    public void m13109b() {
        m13102a(b.MOVE_OVERLOOK);
    }

    /* renamed from: a */
    private void m13102a(b bVar) {
        MapViewInterface mapView;
        String strM13103b;
        MapController mapController = this.f13299d;
        if (mapController == null || (mapView = mapController.getMapView()) == null) {
            return;
        }
        GeoPoint mapCenter = mapView.getMapCenter();
        try {
            strM13103b = String.format("(%s,%d,%d,%d,%d)", m13103b(bVar), Double.valueOf(mapCenter.getLongitudeE6()), Double.valueOf(mapCenter.getLatitudeE6()), Integer.valueOf((int) mapView.getZoomLevel()), Long.valueOf(System.currentTimeMillis()));
        } catch (IllegalFormatException unused) {
            strM13103b = m13103b(bVar);
        }
        StringBuffer stringBuffer = this.f13297b;
        if (stringBuffer == null) {
            return;
        }
        stringBuffer.append(strM13103b);
        StringBuffer stringBuffer2 = this.f13298c;
        if (stringBuffer2 == null) {
            return;
        }
        stringBuffer2.append(m13103b(bVar));
    }

    /* renamed from: b */
    private String m13103b(b bVar) {
        switch (a.f13300a[bVar.ordinal()]) {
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
                return GeoFence.BUNDLE_KEY_LOCERRORCODE;
            case 7:
                return GeoFence.BUNDLE_KEY_FENCE;
            case 8:
                return AiChannelData.channel_writing;
            default:
                return "";
        }
    }

    /* renamed from: c */
    public void m13111c() {
        m13102a(b.ROTATE);
    }
}
