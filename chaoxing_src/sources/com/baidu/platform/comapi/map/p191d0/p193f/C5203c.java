package com.baidu.platform.comapi.map.p191d0.p193f;

import android.graphics.Point;
import android.util.Pair;
import android.view.MotionEvent;
import com.baidu.mapsdkplatform.comapi.map.C5002s;
import com.baidu.platform.comapi.map.InterfaceC5223w;
import com.baidu.platform.comapi.map.MapController;
import com.baidu.platform.comapi.map.MapStatus;
import com.baidu.platform.comapi.map.p191d0.C5195a;
import com.baidu.platform.comapi.map.p191d0.p192e.C5200b;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.comapi.map.d0.f.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5203c extends AbstractC5201a {

    /* renamed from: b */
    private boolean f15059b;

    /* renamed from: c */
    private long f15060c;

    /* renamed from: d */
    private MapController f15061d;

    @Override // com.baidu.platform.comapi.map.p191d0.p193f.AbstractC5201a
    /* renamed from: a */
    public void mo16413a(C5200b c5200b, MotionEvent motionEvent) {
        C5195a.a aVar = c5200b.f15046b;
        C5195a.a aVar2 = c5200b.f15047c;
        MapStatus mapStatus = this.f15061d.getMapStatus();
        double d11 = aVar2.f15009a.f15012b - aVar.f15009a.f15012b;
        double d12 = aVar2.f15010b.f15012b - aVar.f15010b.f15012b;
        double d13 = d11 * d12;
        if (d13 > 0.0d) {
            m16417a(d11, mapStatus);
        } else if (d13 == 0.0d) {
            if (d11 != 0.0d) {
                m16417a(d11, mapStatus);
            } else if (d12 != 0.0d) {
                m16417a(d12, mapStatus);
            }
        } else if (Math.abs(d11) > Math.abs(d12)) {
            m16417a(d11, mapStatus);
        } else {
            m16417a(d12, mapStatus);
        }
        float x11 = motionEvent.getX(1) - motionEvent.getX(0);
        float y11 = motionEvent.getY(1) - motionEvent.getY(0);
        Point point = new Point((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
        Point point2 = new Point((int) (motionEvent.getRawX() + x11), (int) (motionEvent.getRawY() + y11));
        List<InterfaceC5223w> listeners = this.f15061d.getListeners();
        if (listeners != null) {
            C5002s mapStatusInner = this.f15061d.getMapStatusInner();
            for (int i11 = 0; i11 < listeners.size(); i11++) {
                InterfaceC5223w interfaceC5223w = listeners.get(i11);
                if (interfaceC5223w != null && interfaceC5223w.mo14314a(point, point2, mapStatusInner)) {
                    return;
                }
            }
        }
        this.f15061d.setMapStatus(mapStatus);
        if (this.f15059b) {
            this.f15059b = false;
            this.f15061d.getGestureMonitor().m16390b();
        }
    }

    public C5203c(MapController mapController) {
        super(mapController);
        this.f15059b = true;
        this.f15061d = mapController;
    }

    @Override // com.baidu.platform.comapi.map.p191d0.p193f.AbstractC5201a
    /* renamed from: a */
    public void mo16412a(C5200b c5200b, Pair<C5195a.d, C5195a.d> pair) {
        MapStatus mapStatus = this.f15061d.getMapStatus();
        if (mapStatus.bOverlookSpringback) {
            if (mapStatus.overlooking > 0) {
                mapStatus.overlooking = 0;
            } else {
                mapStatus.overlooking = mapStatus.minOverlooking;
            }
            this.f15061d.setMapStatusWithAnimation(mapStatus, 200);
        }
    }

    /* renamed from: a */
    private void m16417a(double d11, MapStatus mapStatus) {
        if (this.f15060c == 0) {
            this.f15060c = System.currentTimeMillis();
        }
        this.f15060c = System.currentTimeMillis();
        if (0 > 50 || Math.abs(d11) < 4.0d) {
            return;
        }
        if (d11 > 0.0d) {
            mapStatus.overlooking -= 4;
        } else {
            mapStatus.overlooking = (int) (mapStatus.overlooking + 2.0d);
        }
    }
}
