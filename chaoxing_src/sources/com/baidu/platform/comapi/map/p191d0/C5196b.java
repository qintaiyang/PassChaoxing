package com.baidu.platform.comapi.map.p191d0;

import android.view.MotionEvent;
import com.baidu.platform.comapi.map.MapController;
import com.baidu.platform.comapi.map.p191d0.p192e.C5199a;
import com.baidu.platform.comapi.map.p191d0.p192e.C5200b;
import com.baidu.platform.comapi.map.p191d0.p193f.C5202b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.comapi.map.d0.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5196b {

    /* renamed from: a */
    private MapController f15018a;

    /* renamed from: b */
    private C5200b f15019b;

    /* renamed from: c */
    private C5199a f15020c;

    /* renamed from: d */
    C5199a.a f15021d = new a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.platform.comapi.map.d0.b$a */
    public class a implements C5199a.a {
        public a() {
        }

        @Override // com.baidu.platform.comapi.map.p191d0.p192e.C5199a.a
        /* renamed from: a */
        public boolean mo16382a(C5199a c5199a) {
            if (!C5196b.this.f15018a.isTwoTouchClickZoomEnabled()) {
                return false;
            }
            C5196b.this.f15018a.setActingTwoClickZoom(true);
            C5196b.this.f15018a.getGestureMonitor().m16391b(C5196b.this.f15018a.getZoomLevel() - 1.0f);
            C5196b.this.f15018a.mapStatusChangeStart();
            C5196b.this.f15018a.MapMsgProc(8193, 4, 0);
            if (C5196b.this.f15018a.isNaviMode() && C5196b.this.f15018a.getNaviMapViewListener() != null) {
                C5196b.this.f15018a.getNaviMapViewListener().onAction(521, null);
            }
            return true;
        }
    }

    /* renamed from: a */
    public void m16381a(MotionEvent motionEvent) {
        this.f15019b.m16407b(motionEvent);
        this.f15020c.m16402b(motionEvent);
    }

    public C5196b(MapController mapController) {
        this.f15018a = mapController;
        this.f15019b = new C5200b(new C5202b(mapController));
        this.f15020c = new C5199a(this.f15021d, mapController);
    }
}
