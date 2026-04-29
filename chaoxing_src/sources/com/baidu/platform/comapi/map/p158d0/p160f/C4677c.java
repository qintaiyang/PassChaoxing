package com.baidu.platform.comapi.map.p158d0.p160f;

import android.graphics.Point;
import android.util.Pair;
import android.view.MotionEvent;
import com.baidu.mapsdkplatform.comapi.map.C4476s;
import com.baidu.platform.comapi.map.InterfaceC4697w;
import com.baidu.platform.comapi.map.MapController;
import com.baidu.platform.comapi.map.MapStatus;
import com.baidu.platform.comapi.map.p158d0.C4669a;
import com.baidu.platform.comapi.map.p158d0.p159e.C4674b;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.comapi.map.d0.f.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4677c extends AbstractC4675a {

    /* renamed from: b */
    private boolean f13332b;

    /* renamed from: c */
    private long f13333c;

    /* renamed from: d */
    private MapController f13334d;

    @Override // com.baidu.platform.comapi.map.p158d0.p160f.AbstractC4675a
    /* renamed from: a */
    public void mo13132a(C4674b c4674b, MotionEvent motionEvent) {
        C4669a.a aVar = c4674b.f13319b;
        C4669a.a aVar2 = c4674b.f13320c;
        MapStatus mapStatus = this.f13334d.getMapStatus();
        double d10 = aVar2.f13282a.f13285b - aVar.f13282a.f13285b;
        double d11 = aVar2.f13283b.f13285b - aVar.f13283b.f13285b;
        double d12 = d10 * d11;
        if (d12 > 0.0d) {
            m13136a(d10, mapStatus);
        } else if (d12 == 0.0d) {
            if (d10 != 0.0d) {
                m13136a(d10, mapStatus);
            } else if (d11 != 0.0d) {
                m13136a(d11, mapStatus);
            }
        } else if (Math.abs(d10) > Math.abs(d11)) {
            m13136a(d10, mapStatus);
        } else {
            m13136a(d11, mapStatus);
        }
        float x9 = motionEvent.getX(1) - motionEvent.getX(0);
        float y9 = motionEvent.getY(1) - motionEvent.getY(0);
        Point point = new Point((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
        Point point2 = new Point((int) (motionEvent.getRawX() + x9), (int) (motionEvent.getRawY() + y9));
        List<InterfaceC4697w> listeners = this.f13334d.getListeners();
        if (listeners != null) {
            C4476s mapStatusInner = this.f13334d.getMapStatusInner();
            for (int i9 = 0; i9 < listeners.size(); i9++) {
                InterfaceC4697w interfaceC4697w = listeners.get(i9);
                if (interfaceC4697w != null && interfaceC4697w.mo11033a(point, point2, mapStatusInner)) {
                    return;
                }
            }
        }
        this.f13334d.setMapStatus(mapStatus);
        if (this.f13332b) {
            this.f13332b = false;
            this.f13334d.getGestureMonitor().m13109b();
        }
    }

    public C4677c(MapController mapController) {
        super(mapController);
        this.f13332b = true;
        this.f13334d = mapController;
    }

    @Override // com.baidu.platform.comapi.map.p158d0.p160f.AbstractC4675a
    /* renamed from: a */
    public void mo13131a(C4674b c4674b, Pair<C4669a.d, C4669a.d> pair) {
        MapStatus mapStatus = this.f13334d.getMapStatus();
        if (mapStatus.bOverlookSpringback) {
            if (mapStatus.overlooking > 0) {
                mapStatus.overlooking = 0;
            } else {
                mapStatus.overlooking = mapStatus.minOverlooking;
            }
            this.f13334d.setMapStatusWithAnimation(mapStatus, 200);
        }
    }

    /* renamed from: a */
    private void m13136a(double d10, MapStatus mapStatus) {
        if (this.f13333c == 0) {
            this.f13333c = System.currentTimeMillis();
        }
        this.f13333c = System.currentTimeMillis();
        if (0 > 50 || Math.abs(d10) < 4.0d) {
            return;
        }
        if (d10 > 0.0d) {
            mapStatus.overlooking -= 4;
        } else {
            mapStatus.overlooking = (int) (mapStatus.overlooking + 2.0d);
        }
    }
}
