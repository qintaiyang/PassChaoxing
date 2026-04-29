package com.baidu.platform.comapi.map.p158d0.p159e;

import android.graphics.Point;
import android.view.MotionEvent;
import com.baidu.mapsdkplatform.comapi.map.C4476s;
import com.baidu.platform.comapi.map.InterfaceC4697w;
import com.baidu.platform.comapi.map.MapController;
import com.baidu.platform.comapi.map.p158d0.C4669a;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.comapi.map.d0.e.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4673a {

    /* renamed from: a */
    private long f13313a = 0;

    /* renamed from: b */
    private boolean f13314b = false;

    /* renamed from: c */
    private C4669a.a f13315c;

    /* renamed from: d */
    private MapController f13316d;

    /* renamed from: e */
    private a f13317e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.platform.comapi.map.d0.e.a$a */
    public interface a {
        /* renamed from: a */
        boolean mo13101a(C4673a c4673a);
    }

    /* renamed from: a */
    private void m13119a(MotionEvent motionEvent) {
        if (motionEvent.getPointerCount() != 2 || this.f13315c == null) {
            return;
        }
        C4669a.a aVarM13094a = C4669a.a.m13094a(motionEvent);
        boolean z9 = Math.abs(new C4669a.a(this.f13315c.f13282a, aVarM13094a.f13282a).m13096b()) < 20.0d && Math.abs(new C4669a.a(this.f13315c.f13283b, aVarM13094a.f13283b).m13096b()) < 20.0d;
        boolean z10 = System.currentTimeMillis() - this.f13313a < 200;
        if (this.f13316d != null) {
            float x9 = motionEvent.getX(1) - motionEvent.getX(0);
            float y9 = motionEvent.getY(1) - motionEvent.getY();
            Point point = new Point((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
            Point point2 = new Point((int) (motionEvent.getRawX() + x9), (int) (motionEvent.getRawY() + y9));
            this.f13316d.getMapView();
            if (z9 && z10 && this.f13314b) {
                List<InterfaceC4697w> listeners = this.f13316d.getListeners();
                C4476s mapStatusInner = this.f13316d.getMapStatusInner();
                if (listeners != null) {
                    for (int i9 = 0; i9 < listeners.size(); i9++) {
                        InterfaceC4697w interfaceC4697w = listeners.get(i9);
                        if (interfaceC4697w != null && interfaceC4697w.mo11042b(point, point2, mapStatusInner)) {
                            return;
                        }
                    }
                }
                this.f13317e.mo13101a(this);
            }
        }
    }

    public C4673a(a aVar, MapController mapController) {
        this.f13317e = aVar;
        this.f13316d = mapController;
    }

    /* renamed from: c */
    private void m13120c(MotionEvent motionEvent) {
        if (motionEvent.getPointerCount() != 2) {
            return;
        }
        this.f13315c = C4669a.a.m13094a(motionEvent);
        this.f13314b = true;
    }

    /* renamed from: b */
    public void m13121b(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 5) {
                if (action != 6) {
                    if (action != 261) {
                        if (action != 262) {
                            return;
                        }
                    }
                }
                m13119a(motionEvent);
                m13118a();
                return;
            }
            m13120c(motionEvent);
            return;
        }
        this.f13313a = System.currentTimeMillis();
    }

    /* renamed from: a */
    private void m13118a() {
        this.f13314b = false;
        this.f13315c = null;
        this.f13313a = 0L;
    }
}
