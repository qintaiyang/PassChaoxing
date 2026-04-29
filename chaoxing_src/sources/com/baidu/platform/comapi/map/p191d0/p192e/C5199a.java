package com.baidu.platform.comapi.map.p191d0.p192e;

import android.graphics.Point;
import android.view.MotionEvent;
import com.baidu.mapsdkplatform.comapi.map.C5002s;
import com.baidu.platform.comapi.map.InterfaceC5223w;
import com.baidu.platform.comapi.map.MapController;
import com.baidu.platform.comapi.map.p191d0.C5195a;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.comapi.map.d0.e.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5199a {

    /* renamed from: a */
    private long f15040a = 0;

    /* renamed from: b */
    private boolean f15041b = false;

    /* renamed from: c */
    private C5195a.a f15042c;

    /* renamed from: d */
    private MapController f15043d;

    /* renamed from: e */
    private a f15044e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.platform.comapi.map.d0.e.a$a */
    public interface a {
        /* renamed from: a */
        boolean mo16382a(C5199a c5199a);
    }

    /* renamed from: a */
    private void m16400a(MotionEvent motionEvent) {
        if (motionEvent.getPointerCount() != 2 || this.f15042c == null) {
            return;
        }
        C5195a.a aVarM16375a = C5195a.a.m16375a(motionEvent);
        boolean z11 = Math.abs(new C5195a.a(this.f15042c.f15009a, aVarM16375a.f15009a).m16377b()) < 20.0d && Math.abs(new C5195a.a(this.f15042c.f15010b, aVarM16375a.f15010b).m16377b()) < 20.0d;
        boolean z12 = System.currentTimeMillis() - this.f15040a < 200;
        if (this.f15043d != null) {
            float x11 = motionEvent.getX(1) - motionEvent.getX(0);
            float y11 = motionEvent.getY(1) - motionEvent.getY();
            Point point = new Point((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
            Point point2 = new Point((int) (motionEvent.getRawX() + x11), (int) (motionEvent.getRawY() + y11));
            this.f15043d.getMapView();
            if (z11 && z12 && this.f15041b) {
                List<InterfaceC5223w> listeners = this.f15043d.getListeners();
                C5002s mapStatusInner = this.f15043d.getMapStatusInner();
                if (listeners != null) {
                    for (int i11 = 0; i11 < listeners.size(); i11++) {
                        InterfaceC5223w interfaceC5223w = listeners.get(i11);
                        if (interfaceC5223w != null && interfaceC5223w.mo14323b(point, point2, mapStatusInner)) {
                            return;
                        }
                    }
                }
                this.f15044e.mo16382a(this);
            }
        }
    }

    public C5199a(a aVar, MapController mapController) {
        this.f15044e = aVar;
        this.f15043d = mapController;
    }

    /* renamed from: c */
    private void m16401c(MotionEvent motionEvent) {
        if (motionEvent.getPointerCount() != 2) {
            return;
        }
        this.f15042c = C5195a.a.m16375a(motionEvent);
        this.f15041b = true;
    }

    /* renamed from: b */
    public void m16402b(MotionEvent motionEvent) {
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
                m16400a(motionEvent);
                m16399a();
                return;
            }
            m16401c(motionEvent);
            return;
        }
        this.f15040a = System.currentTimeMillis();
    }

    /* renamed from: a */
    private void m16399a() {
        this.f15041b = false;
        this.f15042c = null;
        this.f15040a = 0L;
    }
}
