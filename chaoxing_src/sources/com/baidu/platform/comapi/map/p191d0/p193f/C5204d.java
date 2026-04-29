package com.baidu.platform.comapi.map.p191d0.p193f;

import android.graphics.Point;
import android.util.Pair;
import android.view.MotionEvent;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapsdkplatform.comapi.map.C5002s;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.map.InterfaceC5223w;
import com.baidu.platform.comapi.map.MapController;
import com.baidu.platform.comapi.map.MapStatus;
import com.baidu.platform.comapi.map.MapViewInterface;
import com.baidu.platform.comapi.map.p190c0.C5190a;
import com.baidu.platform.comapi.map.p190c0.C5193d;
import com.baidu.platform.comapi.map.p191d0.C5195a;
import com.baidu.platform.comapi.map.p191d0.p192e.C5200b;
import com.baidu.platform.comapi.util.C5231a;
import com.baidu.platform.comapi.util.SysOSUtil;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import p501d1.InterfaceC32369r;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.comapi.map.d0.f.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5204d extends AbstractC5201a {

    /* renamed from: b */
    private GeoPoint f15062b;

    /* renamed from: c */
    private int f15063c;

    /* renamed from: d */
    private float f15064d;

    /* renamed from: e */
    private Queue<C5195a.c> f15065e;

    /* renamed from: f */
    private C5195a.c f15066f;

    /* renamed from: g */
    private C5195a.c f15067g;

    /* renamed from: h */
    private boolean f15068h;

    /* renamed from: i */
    private C5200b f15069i;

    /* renamed from: j */
    private boolean f15070j;

    /* renamed from: k */
    private double f15071k;

    /* renamed from: l */
    private boolean f15072l;

    /* renamed from: m */
    private long f15073m;

    @Override // com.baidu.platform.comapi.map.p191d0.p193f.AbstractC5201a
    /* renamed from: a */
    public void mo16411a(C5200b c5200b) {
        MapViewInterface mapView = this.f15052a.getMapView();
        if (mapView == null) {
            return;
        }
        MapStatus mapStatus = this.f15052a.getMapStatus();
        C5195a.b bVarM16376a = c5200b.f15045a.m16376a();
        this.f15062b = mapView.getProjection().fromPixels((int) bVarM16376a.f15011a, (int) bVarM16376a.f15012b);
        this.f15064d = this.f15052a.getZoomLevel();
        this.f15063c = mapStatus.rotation;
        this.f15071k = 0.0d;
    }

    /* renamed from: b */
    private void m16421b(MapStatus mapStatus) {
        C5200b c5200b = this.f15069i;
        double dAbs = Math.abs(new C5195a.c(new C5195a.a(c5200b.f15046b.f15009a, c5200b.f15047c.f15009a), this.f15069i.f15046b).f15013a);
        C5200b c5200b2 = this.f15069i;
        double dAbs2 = Math.abs(new C5195a.c(new C5195a.a(c5200b2.f15046b.f15010b, c5200b2.f15047c.f15010b), this.f15069i.f15046b).f15013a);
        double d11 = this.f15071k;
        if (d11 == 0.0d || d11 * this.f15067g.f15014b >= 0.0d) {
            if (this.f15070j) {
                mapStatus.rotation = (int) ((this.f15063c + this.f15066f.f15013a) % 360.0d);
            } else {
                double d12 = this.f15067g.f15014b;
                boolean z11 = false;
                boolean z12 = (d12 < 1.0d && dAbs > 60.0d) || (d12 > 1.0d && Math.abs(dAbs - 180.0d) > 60.0d);
                double d13 = this.f15067g.f15014b;
                if ((d13 > 1.0d && dAbs2 > 60.0d) || (d13 < 1.0d && Math.abs(dAbs2 - 180.0d) > 60.0d)) {
                    z11 = true;
                }
                if (z12 || z11) {
                    if (Math.abs(this.f15066f.f15013a) > (MapController.isCompass ? 30 : 10)) {
                        this.f15070j = true;
                        this.f15052a.getGestureMonitor().m16392c();
                        this.f15063c = (int) (this.f15063c - this.f15066f.f15013a);
                        if (MapController.isCompass) {
                            this.f15072l = true;
                            C5231a.m16544a().m16547a(new C5190a());
                        }
                    }
                }
            }
            this.f15071k = this.f15067g.f15014b;
        }
    }

    /* renamed from: c */
    private void m16422c(MapStatus mapStatus) {
        float fLog = this.f15064d + ((float) (Math.log(this.f15066f.f15014b) / Math.log(2.0d)));
        mapStatus.level = fLog;
        if (fLog < 4.0f) {
            fLog = 4.0f;
        }
        mapStatus.level = fLog;
        if (fLog > 22.0f) {
            fLog = 22.0f;
        }
        mapStatus.level = fLog;
    }

    public C5204d(MapController mapController) {
        super(mapController);
        this.f15065e = new LinkedList();
        this.f15068h = false;
        this.f15070j = false;
        this.f15071k = 0.0d;
        this.f15072l = false;
        this.f15073m = 0L;
    }

    @Override // com.baidu.platform.comapi.map.p191d0.p193f.AbstractC5201a
    /* renamed from: a */
    public void mo16413a(C5200b c5200b, MotionEvent motionEvent) {
        this.f15069i = c5200b;
        this.f15066f = new C5195a.c(c5200b.f15045a, c5200b.f15047c);
        this.f15067g = new C5195a.c(c5200b.f15046b, c5200b.f15047c);
        List<InterfaceC5223w> listeners = this.f15052a.getListeners();
        if (listeners != null) {
            C5002s mapStatusInner = this.f15052a.getMapStatusInner();
            float x11 = motionEvent.getX(1) - motionEvent.getX(0);
            float y11 = motionEvent.getY(1) - motionEvent.getY(0);
            Point point = new Point((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
            Point point2 = new Point((int) (motionEvent.getRawX() + x11), (int) (motionEvent.getRawY() + y11));
            for (int i11 = 0; i11 < listeners.size(); i11++) {
                InterfaceC5223w interfaceC5223w = listeners.get(i11);
                if (interfaceC5223w != null && interfaceC5223w.mo14330d(point, point2, mapStatusInner)) {
                    return;
                }
            }
        }
        MapStatus mapStatus = this.f15052a.getMapStatus();
        if (this.f15052a.isEnableZoom()) {
            m16422c(mapStatus);
        }
        if (this.f15052a.is3DGestureEnable() && this.f15052a.getMapControlMode() != MapController.MapControlMode.STREET) {
            if (mapStatus.overlooking == 0 && this.f15052a.isCanTouchMove()) {
                m16419a(mapStatus);
            }
            m16421b(mapStatus);
        }
        this.f15052a.setMapStatus(mapStatus);
        if (this.f15052a.isNaviMode() && this.f15052a.getNaviMapViewListener() != null) {
            this.f15052a.getNaviMapViewListener().onAction(520, null);
        }
        this.f15052a.mapStatusChangeStart();
        if (this.f15065e.size() >= 10) {
            this.f15065e.poll();
        }
        this.f15065e.offer(this.f15067g);
        C5231a.m16544a().m16547a(new C5193d());
        this.f15073m = System.currentTimeMillis();
    }

    /* renamed from: a */
    private void m16419a(MapStatus mapStatus) {
        MapViewInterface mapView;
        C5195a.b bVarM16376a;
        com.baidu.platform.comapi.basestruct.Point pixels;
        C5195a.b bVarM16376a2;
        com.baidu.platform.comapi.basestruct.Point pixels2;
        if (this.f15062b != null) {
            if (Math.abs(this.f15067g.f15015c.f15016a) > 0.0d || Math.abs(this.f15067g.f15015c.f15017b) > 0.0d) {
                C5195a.b bVarM16376a3 = this.f15069i.f15045a.m16376a();
                C5195a.b bVarM16376a4 = this.f15069i.f15047c.m16376a();
                double d11 = bVarM16376a4.f15011a - bVarM16376a3.f15011a;
                double d12 = bVarM16376a4.f15012b - bVarM16376a3.f15012b;
                double dSqrt = Math.sqrt((d11 * d11) + (d12 * d12));
                if ((!MapController.isCompass || dSqrt >= 100.0d) && (mapView = this.f15052a.getMapView()) != null) {
                    if (!MapController.isCompass && !this.f15072l) {
                        MapController mapController = this.f15052a;
                        if (mapController != null && mapController.getPointGesturesCenter() != null) {
                            Point pointGesturesCenter = this.f15052a.getPointGesturesCenter();
                            if (pointGesturesCenter == null) {
                                return;
                            }
                            this.f15062b = mapView.getProjection().fromPixels(pointGesturesCenter.x, pointGesturesCenter.y);
                            bVarM16376a2 = new C5195a.b(pointGesturesCenter.x, pointGesturesCenter.y);
                        } else {
                            MapController mapController2 = this.f15052a;
                            if (mapController2 != null && mapController2.getLatLngGesturesCenter() != null) {
                                GeoPoint geoPointLl2mc = CoordUtil.ll2mc(this.f15052a.getLatLngGesturesCenter());
                                if (geoPointLl2mc == null || (pixels2 = this.f15052a.getMapView().getProjection().toPixels(geoPointLl2mc, null)) == null) {
                                    return;
                                }
                                Point point = new Point(pixels2.getIntX(), pixels2.getIntY());
                                this.f15062b = geoPointLl2mc;
                                bVarM16376a2 = new C5195a.b(point.x, point.y);
                            } else {
                                bVarM16376a2 = this.f15069i.f15047c.m16376a();
                            }
                        }
                        if (bVarM16376a2 == null) {
                            return;
                        }
                        mapStatus.centerPtX = this.f15062b.getLongitude();
                        mapStatus.centerPtY = this.f15062b.getLatitude();
                        mapStatus.xOffset = (float) (bVarM16376a2.f15011a - ((mapStatus.winRound.left + (this.f15052a.getScreenWidth() / 2)) + mapStatus.xScreenOffset));
                        mapStatus.yOffset = ((float) (bVarM16376a2.f15012b - ((mapStatus.winRound.f152660top + (this.f15052a.getScreenHeight() / 2)) + mapStatus.yScreenOffset))) * (-1.0f);
                        return;
                    }
                    this.f15072l = false;
                    C5231a.m16544a().m16547a(new C5190a());
                    MapController mapController3 = this.f15052a;
                    if (mapController3 != null && mapController3.getPointGesturesCenter() != null) {
                        if (this.f15052a.getPointGesturesCenter() == null) {
                            return;
                        } else {
                            bVarM16376a = new C5195a.b(r8.x, r8.y);
                        }
                    } else {
                        MapController mapController4 = this.f15052a;
                        if (mapController4 != null && mapController4.getLatLngGesturesCenter() != null) {
                            GeoPoint geoPointLl2mc2 = CoordUtil.ll2mc(this.f15052a.getLatLngGesturesCenter());
                            if (geoPointLl2mc2 == null || (pixels = this.f15052a.getMapView().getProjection().toPixels(geoPointLl2mc2, null)) == null) {
                                return;
                            }
                            Point point2 = new Point(pixels.getIntX(), pixels.getIntY());
                            this.f15062b = geoPointLl2mc2;
                            bVarM16376a = new C5195a.b(point2.x, point2.y);
                        } else {
                            bVarM16376a = this.f15069i.f15047c.m16376a();
                        }
                    }
                    if (bVarM16376a == null) {
                        return;
                    }
                    this.f15062b = mapView.getProjection().fromPixels((int) bVarM16376a.f15011a, (int) bVarM16376a.f15012b);
                }
            }
        }
    }

    @Override // com.baidu.platform.comapi.map.p191d0.p193f.AbstractC5201a
    /* renamed from: a */
    public void mo16412a(C5200b c5200b, Pair<C5195a.d, C5195a.d> pair) {
        double d11;
        double latitude;
        MapViewInterface mapView = this.f15052a.getMapView();
        if (mapView == null) {
            return;
        }
        MapStatus mapStatus = this.f15052a.getMapStatus();
        int x11 = (int) c5200b.f15048d.getX();
        int y11 = (int) c5200b.f15048d.getY();
        if (x11 < 0) {
            x11 = 0;
        }
        if (y11 < 0) {
            y11 = 0;
        }
        GeoPoint geoPointFromPixels = mapView.getProjection().fromPixels((int) ((this.f15052a.getScreenWidth() / 2) + mapStatus.winRound.left + mapStatus.xScreenOffset), (int) ((this.f15052a.getScreenHeight() / 2) + mapStatus.winRound.f152660top + mapStatus.yScreenOffset));
        if (geoPointFromPixels != null) {
            double longitude = geoPointFromPixels.getLongitude();
            latitude = geoPointFromPixels.getLatitude();
            d11 = longitude;
        } else {
            d11 = 0.0d;
            latitude = 0.0d;
        }
        this.f15052a.MapMsgProc(5, 1, (y11 << 16) | x11, 0, 0, d11, latitude, 0.0d, 0.0d);
        this.f15052a.getGestureMonitor().m16393c(this.f15052a.getZoomLevel());
        if (System.currentTimeMillis() - this.f15073m <= 100) {
            MapController mapController = this.f15052a;
            if (mapController.mIsInertialAnimation && mapController.isEnableZoom()) {
                m16423a(this.f15052a.getMapStatus(), c5200b, pair);
            }
        }
    }

    /* renamed from: a */
    private int m16418a() {
        if (!this.f15070j) {
            return 0;
        }
        LinkedList linkedList = new LinkedList();
        linkedList.addAll(this.f15065e);
        if (linkedList.size() < 2) {
            return 0;
        }
        int i11 = (int) (((C5195a.c) linkedList.get(linkedList.size() - 2)).f15013a * 8.0d);
        if (i11 >= 180) {
            return InterfaceC32369r.f125201f1;
        }
        if (i11 <= -180) {
            return -179;
        }
        return i11;
    }

    /* renamed from: a */
    private void m16420a(MapStatus mapStatus, int i11) {
        if (i11 != 0) {
            mapStatus.rotation = (mapStatus.rotation + i11) % 360;
            this.f15052a.setMapStatusWithAnimation(mapStatus, 600);
        }
    }

    /* renamed from: a */
    public void m16423a(MapStatus mapStatus, C5200b c5200b, Pair<C5195a.d, C5195a.d> pair) {
        double d11;
        if (pair != null) {
            int iM16418a = m16418a();
            C5195a.d dVar = (C5195a.d) pair.first;
            double d12 = dVar.f15016a;
            C5195a.d dVar2 = (C5195a.d) pair.second;
            double d13 = dVar2.f15016a;
            if (d12 * d13 > 0.0d) {
                d11 = 0.0d;
                if (dVar.f15017b * dVar2.f15017b > 0.0d) {
                    m16420a(mapStatus, iM16418a);
                    return;
                }
            } else {
                d11 = 0.0d;
            }
            if (Math.abs(d12 - d13) >= 1.0d && Math.abs(((C5195a.d) pair.first).f15017b - ((C5195a.d) pair.second).f15017b) >= 1.0d) {
                double dAbs = Math.abs(new C5195a.c(new C5195a.a(c5200b.f15046b.f15009a, c5200b.f15047c.f15009a), c5200b.f15046b).f15013a);
                double dAbs2 = Math.abs(new C5195a.c(new C5195a.a(c5200b.f15046b.f15010b, c5200b.f15047c.f15010b), c5200b.f15046b).f15013a);
                double d14 = this.f15071k;
                if (d14 != d11 && d14 * this.f15067g.f15014b < d11) {
                    m16420a(mapStatus, iM16418a);
                    return;
                }
                C5195a.d dVar3 = (C5195a.d) pair.first;
                double d15 = dVar3.f15016a;
                C5195a.d dVar4 = (C5195a.d) pair.second;
                double d16 = dVar4.f15016a;
                double d17 = (d15 * d15) + (d16 * d16);
                double d18 = dVar3.f15017b;
                double d19 = dVar4.f15017b;
                float fSqrt = ((float) Math.sqrt(d17 + (d18 * d18) + (d19 * d19))) * 2.0f;
                if (fSqrt > (SysOSUtil.getInstance().getDensityDPI() * 100) / 320) {
                    mapStatus.hasAnimation = 1;
                    mapStatus.animationTime = 600;
                    C5195a.c cVar = null;
                    C5195a.c cVar2 = null;
                    int i11 = 0;
                    int i12 = 0;
                    for (int i13 = 0; i13 < this.f15065e.size(); i13++) {
                        C5195a.c cVarPoll = this.f15065e.poll();
                        if (cVarPoll != null) {
                            C5195a.c cVar3 = cVar;
                            if (this.f15065e.isEmpty() && Math.abs(cVarPoll.f15014b - 1.0d) < 0.01d) {
                                m16420a(mapStatus, iM16418a);
                                return;
                            } else if (cVarPoll.f15014b > 1.0d) {
                                i11++;
                                cVar = cVarPoll;
                            } else {
                                i12++;
                                cVar2 = cVarPoll;
                                cVar = cVar3;
                            }
                        }
                    }
                    C5195a.c cVar4 = i11 >= i12 ? cVar : cVar2;
                    if (cVar4 != null && Math.abs(cVar4.f15014b - 1.0d) < 0.01d) {
                        m16420a(mapStatus, iM16418a);
                        return;
                    }
                    double d21 = cVar4.f15014b;
                    boolean z11 = (d21 < 1.0d && dAbs > 60.0d) || (d21 > 1.0d && Math.abs(dAbs - 180.0d) > 60.0d);
                    double d22 = cVar4.f15014b;
                    boolean z12 = (d22 > 1.0d && dAbs2 > 60.0d) || (d22 < 1.0d && Math.abs(dAbs2 - 180.0d) > 60.0d);
                    if (z11 || z12) {
                        if (Math.abs(this.f15066f.f15013a) > (MapController.isCompass ? 30 : 15)) {
                            m16420a(mapStatus, iM16418a);
                            return;
                        }
                    }
                    this.f15068h = cVar4.f15014b > 1.0d;
                    float densityDPI = fSqrt / (800000 / SysOSUtil.getInstance().getDensityDPI());
                    float f11 = densityDPI > 2.0f ? 2.0f : densityDPI;
                    if (this.f15068h) {
                        mapStatus.level += f11;
                    } else {
                        mapStatus.level -= f11;
                    }
                    float f12 = mapStatus.level;
                    if (f12 < 4.0f) {
                        f12 = 4.0f;
                    }
                    mapStatus.level = f12;
                    if (f12 > 22.0f) {
                        f12 = 22.0f;
                    }
                    mapStatus.level = f12;
                    if (iM16418a != 0) {
                        mapStatus.rotation = (mapStatus.rotation + iM16418a) % 360;
                    }
                    this.f15052a.setMapStatus(mapStatus);
                    this.f15052a.mIsAnimating = true;
                    return;
                }
                return;
            }
            m16420a(mapStatus, iM16418a);
        }
    }
}
