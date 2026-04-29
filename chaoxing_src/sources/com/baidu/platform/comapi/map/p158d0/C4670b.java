package com.baidu.platform.comapi.map.p158d0;

import android.view.MotionEvent;
import com.baidu.platform.comapi.map.MapController;
import com.baidu.platform.comapi.map.p158d0.p159e.C4673a;
import com.baidu.platform.comapi.map.p158d0.p159e.C4674b;
import com.baidu.platform.comapi.map.p158d0.p160f.C4676b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.comapi.map.d0.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4670b {

    /* renamed from: a */
    private MapController f13291a;

    /* renamed from: b */
    private C4674b f13292b;

    /* renamed from: c */
    private C4673a f13293c;

    /* renamed from: d */
    C4673a.a f13294d = new a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.platform.comapi.map.d0.b$a */
    public class a implements C4673a.a {
        public a() {
        }

        @Override // com.baidu.platform.comapi.map.p158d0.p159e.C4673a.a
        /* renamed from: a */
        public boolean mo13101a(C4673a c4673a) {
            if (!C4670b.this.f13291a.isTwoTouchClickZoomEnabled()) {
                return false;
            }
            C4670b.this.f13291a.setActingTwoClickZoom(true);
            C4670b.this.f13291a.getGestureMonitor().m13110b(C4670b.this.f13291a.getZoomLevel() - 1.0f);
            C4670b.this.f13291a.mapStatusChangeStart();
            C4670b.this.f13291a.MapMsgProc(8193, 4, 0);
            if (C4670b.this.f13291a.isNaviMode() && C4670b.this.f13291a.getNaviMapViewListener() != null) {
                C4670b.this.f13291a.getNaviMapViewListener().onAction(521, null);
            }
            return true;
        }
    }

    /* renamed from: a */
    public void m13100a(MotionEvent motionEvent) {
        this.f13292b.m13126b(motionEvent);
        this.f13293c.m13121b(motionEvent);
    }

    public C4670b(MapController mapController) {
        this.f13291a = mapController;
        this.f13292b = new C4674b(new C4676b(mapController));
        this.f13293c = new C4673a(this.f13294d, mapController);
    }
}
