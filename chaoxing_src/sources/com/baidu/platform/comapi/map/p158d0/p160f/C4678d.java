package com.baidu.platform.comapi.map.p158d0.p160f;

import android.graphics.Point;
import android.util.Pair;
import android.view.MotionEvent;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapsdkplatform.comapi.map.C4476s;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.map.InterfaceC4697w;
import com.baidu.platform.comapi.map.MapController;
import com.baidu.platform.comapi.map.MapStatus;
import com.baidu.platform.comapi.map.MapViewInterface;
import com.baidu.platform.comapi.map.p157c0.C4664a;
import com.baidu.platform.comapi.map.p157c0.C4667d;
import com.baidu.platform.comapi.map.p158d0.C4669a;
import com.baidu.platform.comapi.map.p158d0.p159e.C4674b;
import com.baidu.platform.comapi.util.C4705a;
import com.baidu.platform.comapi.util.SysOSUtil;
import com.chaoxing.aicommon.utils.AiImageUrlBuilder;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import p179d1.InterfaceC5687r;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.comapi.map.d0.f.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4678d extends AbstractC4675a {

    /* renamed from: b */
    private GeoPoint f13335b;

    /* renamed from: c */
    private int f13336c;

    /* renamed from: d */
    private float f13337d;

    /* renamed from: e */
    private Queue<C4669a.c> f13338e;

    /* renamed from: f */
    private C4669a.c f13339f;

    /* renamed from: g */
    private C4669a.c f13340g;

    /* renamed from: h */
    private boolean f13341h;

    /* renamed from: i */
    private C4674b f13342i;

    /* renamed from: j */
    private boolean f13343j;

    /* renamed from: k */
    private double f13344k;

    /* renamed from: l */
    private boolean f13345l;

    /* renamed from: m */
    private long f13346m;

    @Override // com.baidu.platform.comapi.map.p158d0.p160f.AbstractC4675a
    /* renamed from: a */
    public void mo13130a(C4674b c4674b) {
        MapViewInterface mapView = this.f13325a.getMapView();
        if (mapView == null) {
            return;
        }
        MapStatus mapStatus = this.f13325a.getMapStatus();
        C4669a.b bVarM13095a = c4674b.f13318a.m13095a();
        this.f13335b = mapView.getProjection().fromPixels((int) bVarM13095a.f13284a, (int) bVarM13095a.f13285b);
        this.f13337d = this.f13325a.getZoomLevel();
        this.f13336c = mapStatus.rotation;
        this.f13344k = 0.0d;
    }

    /* renamed from: b */
    private void m13140b(MapStatus mapStatus) {
        C4674b c4674b = this.f13342i;
        double dAbs = Math.abs(new C4669a.c(new C4669a.a(c4674b.f13319b.f13282a, c4674b.f13320c.f13282a), this.f13342i.f13319b).f13286a);
        C4674b c4674b2 = this.f13342i;
        double dAbs2 = Math.abs(new C4669a.c(new C4669a.a(c4674b2.f13319b.f13283b, c4674b2.f13320c.f13283b), this.f13342i.f13319b).f13286a);
        double d10 = this.f13344k;
        if (d10 == 0.0d || d10 * this.f13340g.f13287b >= 0.0d) {
            if (this.f13343j) {
                mapStatus.rotation = (int) ((this.f13336c + this.f13339f.f13286a) % 360.0d);
            } else {
                double d11 = this.f13340g.f13287b;
                boolean z9 = false;
                boolean z10 = (d11 < 1.0d && dAbs > 60.0d) || (d11 > 1.0d && Math.abs(dAbs - 180.0d) > 60.0d);
                double d12 = this.f13340g.f13287b;
                if ((d12 > 1.0d && dAbs2 > 60.0d) || (d12 < 1.0d && Math.abs(dAbs2 - 180.0d) > 60.0d)) {
                    z9 = true;
                }
                if (z10 || z9) {
                    if (Math.abs(this.f13339f.f13286a) > (MapController.isCompass ? 30 : 10)) {
                        this.f13343j = true;
                        this.f13325a.getGestureMonitor().m13111c();
                        this.f13336c = (int) (this.f13336c - this.f13339f.f13286a);
                        if (MapController.isCompass) {
                            this.f13345l = true;
                            C4705a.m13263a().m13266a(new C4664a());
                        }
                    }
                }
            }
            this.f13344k = this.f13340g.f13287b;
        }
    }

    /* renamed from: c */
    private void m13141c(MapStatus mapStatus) {
        float fLog = this.f13337d + ((float) (Math.log(this.f13339f.f13287b) / Math.log(2.0d)));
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

    public C4678d(MapController mapController) {
        super(mapController);
        this.f13338e = new LinkedList();
        this.f13341h = false;
        this.f13343j = false;
        this.f13344k = 0.0d;
        this.f13345l = false;
        this.f13346m = 0L;
    }

    @Override // com.baidu.platform.comapi.map.p158d0.p160f.AbstractC4675a
    /* renamed from: a */
    public void mo13132a(C4674b c4674b, MotionEvent motionEvent) {
        this.f13342i = c4674b;
        this.f13339f = new C4669a.c(c4674b.f13318a, c4674b.f13320c);
        this.f13340g = new C4669a.c(c4674b.f13319b, c4674b.f13320c);
        List<InterfaceC4697w> listeners = this.f13325a.getListeners();
        if (listeners != null) {
            C4476s mapStatusInner = this.f13325a.getMapStatusInner();
            float x9 = motionEvent.getX(1) - motionEvent.getX(0);
            float y9 = motionEvent.getY(1) - motionEvent.getY(0);
            Point point = new Point((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
            Point point2 = new Point((int) (motionEvent.getRawX() + x9), (int) (motionEvent.getRawY() + y9));
            for (int i9 = 0; i9 < listeners.size(); i9++) {
                InterfaceC4697w interfaceC4697w = listeners.get(i9);
                if (interfaceC4697w != null && interfaceC4697w.mo11049d(point, point2, mapStatusInner)) {
                    return;
                }
            }
        }
        MapStatus mapStatus = this.f13325a.getMapStatus();
        if (this.f13325a.isEnableZoom()) {
            m13141c(mapStatus);
        }
        if (this.f13325a.is3DGestureEnable() && this.f13325a.getMapControlMode() != MapController.MapControlMode.STREET) {
            if (mapStatus.overlooking == 0 && this.f13325a.isCanTouchMove()) {
                m13138a(mapStatus);
            }
            m13140b(mapStatus);
        }
        this.f13325a.setMapStatus(mapStatus);
        if (this.f13325a.isNaviMode() && this.f13325a.getNaviMapViewListener() != null) {
            this.f13325a.getNaviMapViewListener().onAction(520, null);
        }
        this.f13325a.mapStatusChangeStart();
        if (this.f13338e.size() >= 10) {
            this.f13338e.poll();
        }
        this.f13338e.offer(this.f13340g);
        C4705a.m13263a().m13266a(new C4667d());
        this.f13346m = System.currentTimeMillis();
    }

    /* renamed from: a */
    private void m13138a(MapStatus mapStatus) {
        MapViewInterface mapView;
        C4669a.b bVarM13095a;
        com.baidu.platform.comapi.basestruct.Point pixels;
        C4669a.b bVarM13095a2;
        com.baidu.platform.comapi.basestruct.Point pixels2;
        if (this.f13335b != null) {
            if (Math.abs(this.f13340g.f13288c.f13289a) > 0.0d || Math.abs(this.f13340g.f13288c.f13290b) > 0.0d) {
                C4669a.b bVarM13095a3 = this.f13342i.f13318a.m13095a();
                C4669a.b bVarM13095a4 = this.f13342i.f13320c.m13095a();
                double d10 = bVarM13095a4.f13284a - bVarM13095a3.f13284a;
                double d11 = bVarM13095a4.f13285b - bVarM13095a3.f13285b;
                double dSqrt = Math.sqrt((d10 * d10) + (d11 * d11));
                if ((!MapController.isCompass || dSqrt >= 100.0d) && (mapView = this.f13325a.getMapView()) != null) {
                    if (!MapController.isCompass && !this.f13345l) {
                        MapController mapController = this.f13325a;
                        if (mapController != null && mapController.getPointGesturesCenter() != null) {
                            Point pointGesturesCenter = this.f13325a.getPointGesturesCenter();
                            if (pointGesturesCenter == null) {
                                return;
                            }
                            this.f13335b = mapView.getProjection().fromPixels(pointGesturesCenter.x, pointGesturesCenter.y);
                            bVarM13095a2 = new C4669a.b(pointGesturesCenter.x, pointGesturesCenter.y);
                        } else {
                            MapController mapController2 = this.f13325a;
                            if (mapController2 != null && mapController2.getLatLngGesturesCenter() != null) {
                                GeoPoint geoPointLl2mc = CoordUtil.ll2mc(this.f13325a.getLatLngGesturesCenter());
                                if (geoPointLl2mc == null || (pixels2 = this.f13325a.getMapView().getProjection().toPixels(geoPointLl2mc, null)) == null) {
                                    return;
                                }
                                Point point = new Point(pixels2.getIntX(), pixels2.getIntY());
                                this.f13335b = geoPointLl2mc;
                                bVarM13095a2 = new C4669a.b(point.x, point.y);
                            } else {
                                bVarM13095a2 = this.f13342i.f13320c.m13095a();
                            }
                        }
                        if (bVarM13095a2 == null) {
                            return;
                        }
                        mapStatus.centerPtX = this.f13335b.getLongitude();
                        mapStatus.centerPtY = this.f13335b.getLatitude();
                        mapStatus.xOffset = (float) (bVarM13095a2.f13284a - ((mapStatus.winRound.left + (this.f13325a.getScreenWidth() / 2)) + mapStatus.xScreenOffset));
                        mapStatus.yOffset = ((float) (bVarM13095a2.f13285b - ((mapStatus.winRound.f24896top + (this.f13325a.getScreenHeight() / 2)) + mapStatus.yScreenOffset))) * (-1.0f);
                        return;
                    }
                    this.f13345l = false;
                    C4705a.m13263a().m13266a(new C4664a());
                    MapController mapController3 = this.f13325a;
                    if (mapController3 != null && mapController3.getPointGesturesCenter() != null) {
                        if (this.f13325a.getPointGesturesCenter() == null) {
                            return;
                        } else {
                            bVarM13095a = new C4669a.b(r8.x, r8.y);
                        }
                    } else {
                        MapController mapController4 = this.f13325a;
                        if (mapController4 != null && mapController4.getLatLngGesturesCenter() != null) {
                            GeoPoint geoPointLl2mc2 = CoordUtil.ll2mc(this.f13325a.getLatLngGesturesCenter());
                            if (geoPointLl2mc2 == null || (pixels = this.f13325a.getMapView().getProjection().toPixels(geoPointLl2mc2, null)) == null) {
                                return;
                            }
                            Point point2 = new Point(pixels.getIntX(), pixels.getIntY());
                            this.f13335b = geoPointLl2mc2;
                            bVarM13095a = new C4669a.b(point2.x, point2.y);
                        } else {
                            bVarM13095a = this.f13342i.f13320c.m13095a();
                        }
                    }
                    if (bVarM13095a == null) {
                        return;
                    }
                    this.f13335b = mapView.getProjection().fromPixels((int) bVarM13095a.f13284a, (int) bVarM13095a.f13285b);
                }
            }
        }
    }

    @Override // com.baidu.platform.comapi.map.p158d0.p160f.AbstractC4675a
    /* renamed from: a */
    public void mo13131a(C4674b c4674b, Pair<C4669a.d, C4669a.d> pair) {
        double d10;
        double latitude;
        MapViewInterface mapView = this.f13325a.getMapView();
        if (mapView == null) {
            return;
        }
        MapStatus mapStatus = this.f13325a.getMapStatus();
        int x9 = (int) c4674b.f13321d.getX();
        int y9 = (int) c4674b.f13321d.getY();
        if (x9 < 0) {
            x9 = 0;
        }
        if (y9 < 0) {
            y9 = 0;
        }
        GeoPoint geoPointFromPixels = mapView.getProjection().fromPixels((int) ((this.f13325a.getScreenWidth() / 2) + mapStatus.winRound.left + mapStatus.xScreenOffset), (int) ((this.f13325a.getScreenHeight() / 2) + mapStatus.winRound.f24896top + mapStatus.yScreenOffset));
        if (geoPointFromPixels != null) {
            double longitude = geoPointFromPixels.getLongitude();
            latitude = geoPointFromPixels.getLatitude();
            d10 = longitude;
        } else {
            d10 = 0.0d;
            latitude = 0.0d;
        }
        this.f13325a.MapMsgProc(5, 1, (y9 << 16) | x9, 0, 0, d10, latitude, 0.0d, 0.0d);
        this.f13325a.getGestureMonitor().m13112c(this.f13325a.getZoomLevel());
        if (System.currentTimeMillis() - this.f13346m <= 100) {
            MapController mapController = this.f13325a;
            if (mapController.mIsInertialAnimation && mapController.isEnableZoom()) {
                m13142a(this.f13325a.getMapStatus(), c4674b, pair);
            }
        }
    }

    /* renamed from: a */
    private int m13137a() {
        if (!this.f13343j) {
            return 0;
        }
        LinkedList linkedList = new LinkedList();
        linkedList.addAll(this.f13338e);
        if (linkedList.size() < 2) {
            return 0;
        }
        int i9 = (int) (((C4669a.c) linkedList.get(linkedList.size() - 2)).f13286a * 8.0d);
        if (i9 >= 180) {
            return InterfaceC5687r.f17544f1;
        }
        if (i9 <= -180) {
            return -179;
        }
        return i9;
    }

    /* renamed from: a */
    private void m13139a(MapStatus mapStatus, int i9) {
        if (i9 != 0) {
            mapStatus.rotation = (mapStatus.rotation + i9) % 360;
            this.f13325a.setMapStatusWithAnimation(mapStatus, 600);
        }
    }

    /* renamed from: a */
    public void m13142a(MapStatus mapStatus, C4674b c4674b, Pair<C4669a.d, C4669a.d> pair) {
        double d10;
        if (pair != null) {
            int iM13137a = m13137a();
            C4669a.d dVar = (C4669a.d) pair.first;
            double d11 = dVar.f13289a;
            C4669a.d dVar2 = (C4669a.d) pair.second;
            double d12 = dVar2.f13289a;
            if (d11 * d12 > 0.0d) {
                d10 = 0.0d;
                if (dVar.f13290b * dVar2.f13290b > 0.0d) {
                    m13139a(mapStatus, iM13137a);
                    return;
                }
            } else {
                d10 = 0.0d;
            }
            if (Math.abs(d11 - d12) >= 1.0d && Math.abs(((C4669a.d) pair.first).f13290b - ((C4669a.d) pair.second).f13290b) >= 1.0d) {
                double dAbs = Math.abs(new C4669a.c(new C4669a.a(c4674b.f13319b.f13282a, c4674b.f13320c.f13282a), c4674b.f13319b).f13286a);
                double dAbs2 = Math.abs(new C4669a.c(new C4669a.a(c4674b.f13319b.f13283b, c4674b.f13320c.f13283b), c4674b.f13319b).f13286a);
                double d13 = this.f13344k;
                if (d13 != d10 && d13 * this.f13340g.f13287b < d10) {
                    m13139a(mapStatus, iM13137a);
                    return;
                }
                C4669a.d dVar3 = (C4669a.d) pair.first;
                double d14 = dVar3.f13289a;
                C4669a.d dVar4 = (C4669a.d) pair.second;
                double d15 = dVar4.f13289a;
                double d16 = (d14 * d14) + (d15 * d15);
                double d17 = dVar3.f13290b;
                double d18 = dVar4.f13290b;
                float fSqrt = ((float) Math.sqrt(d16 + (d17 * d17) + (d18 * d18))) * 2.0f;
                if (fSqrt > (SysOSUtil.getInstance().getDensityDPI() * 100) / AiImageUrlBuilder.f15084h) {
                    mapStatus.hasAnimation = 1;
                    mapStatus.animationTime = 600;
                    C4669a.c cVar = null;
                    C4669a.c cVar2 = null;
                    int i9 = 0;
                    int i10 = 0;
                    for (int i11 = 0; i11 < this.f13338e.size(); i11++) {
                        C4669a.c cVarPoll = this.f13338e.poll();
                        if (cVarPoll != null) {
                            C4669a.c cVar3 = cVar;
                            if (this.f13338e.isEmpty() && Math.abs(cVarPoll.f13287b - 1.0d) < 0.01d) {
                                m13139a(mapStatus, iM13137a);
                                return;
                            } else if (cVarPoll.f13287b > 1.0d) {
                                i9++;
                                cVar = cVarPoll;
                            } else {
                                i10++;
                                cVar2 = cVarPoll;
                                cVar = cVar3;
                            }
                        }
                    }
                    C4669a.c cVar4 = i9 >= i10 ? cVar : cVar2;
                    if (cVar4 != null && Math.abs(cVar4.f13287b - 1.0d) < 0.01d) {
                        m13139a(mapStatus, iM13137a);
                        return;
                    }
                    double d19 = cVar4.f13287b;
                    boolean z9 = (d19 < 1.0d && dAbs > 60.0d) || (d19 > 1.0d && Math.abs(dAbs - 180.0d) > 60.0d);
                    double d20 = cVar4.f13287b;
                    boolean z10 = (d20 > 1.0d && dAbs2 > 60.0d) || (d20 < 1.0d && Math.abs(dAbs2 - 180.0d) > 60.0d);
                    if (z9 || z10) {
                        if (Math.abs(this.f13339f.f13286a) > (MapController.isCompass ? 30 : 15)) {
                            m13139a(mapStatus, iM13137a);
                            return;
                        }
                    }
                    this.f13341h = cVar4.f13287b > 1.0d;
                    float densityDPI = fSqrt / (800000 / SysOSUtil.getInstance().getDensityDPI());
                    float f10 = densityDPI > 2.0f ? 2.0f : densityDPI;
                    if (this.f13341h) {
                        mapStatus.level += f10;
                    } else {
                        mapStatus.level -= f10;
                    }
                    float f11 = mapStatus.level;
                    if (f11 < 4.0f) {
                        f11 = 4.0f;
                    }
                    mapStatus.level = f11;
                    if (f11 > 22.0f) {
                        f11 = 22.0f;
                    }
                    mapStatus.level = f11;
                    if (iM13137a != 0) {
                        mapStatus.rotation = (mapStatus.rotation + iM13137a) % 360;
                    }
                    this.f13325a.setMapStatus(mapStatus);
                    this.f13325a.mIsAnimating = true;
                    return;
                }
                return;
            }
            m13139a(mapStatus, iM13137a);
        }
    }
}
