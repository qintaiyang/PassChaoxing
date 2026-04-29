package com.baidu.platform.comapi.map;

import android.os.Bundle;
import com.baidu.mapsdkplatform.comapi.map.p120z.C4483a;
import com.baidu.platform.comjni.map.basemap.AppBaseMap;
import com.baidu.platform.comjni.map.basemap.InterfaceC4733a;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.comapi.map.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4691q implements InterfaceC4733a {

    /* renamed from: a */
    static final String f13467a = "com.baidu.platform.comapi.map.q";

    /* renamed from: b */
    Map<Long, InnerOverlay> f13468b = new ConcurrentHashMap();

    /* renamed from: c */
    AppBaseMap f13469c;

    /* renamed from: a */
    public void m13223a(InnerOverlay innerOverlay) {
        this.f13468b.put(Long.valueOf(innerOverlay.mLayerID), innerOverlay);
        innerOverlay.SetMapParam(innerOverlay.mLayerID, this.f13469c);
    }

    @Override // com.baidu.platform.comjni.map.basemap.InterfaceC4733a
    public boolean hasLayer(long j9) {
        return this.f13468b.containsKey(Long.valueOf(j9));
    }

    @Override // com.baidu.platform.comjni.map.basemap.InterfaceC4733a
    public int mapLayerDataReq(Bundle bundle, long j9, int i9) {
        long jCurrentTimeMillis = C4686l.f13465a ? System.currentTimeMillis() : 0L;
        InnerOverlay innerOverlay = this.f13468b.get(Long.valueOf(j9));
        if (innerOverlay != null && (innerOverlay instanceof C4483a)) {
            C4483a c4483a = (C4483a) innerOverlay;
            if (c4483a.m11853c()) {
                bundle.putString("statusupdate", innerOverlay.getData());
                if (!c4483a.m11851b()) {
                    c4483a.m11852c(false);
                }
                return c4483a.getType();
            }
        }
        if (innerOverlay == null) {
            return 0;
        }
        String data = innerOverlay.getData();
        if (this.f13469c.LayersIsShow(j9)) {
            bundle.putString("jsondata", data);
            Bundle param = innerOverlay.getParam();
            if (param != null) {
                bundle.putBundle("param", param);
            }
        } else {
            bundle.putString("jsondata", null);
        }
        if (C4686l.f13465a) {
            C4686l.m13216a(f13467a, "MapLayerDataReq:" + j9 + " tag:" + innerOverlay.getLayerTag() + " [" + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms] LayerData:" + data);
        }
        return innerOverlay.getType();
    }

    public C4691q(AppBaseMap appBaseMap) {
        this.f13469c = appBaseMap;
    }

    /* renamed from: a */
    public void m13224a(Overlay overlay) {
        this.f13468b.remove(Long.valueOf(overlay.mLayerID));
    }

    /* renamed from: a */
    public void m13222a() {
        if (this.f13469c != null) {
            for (Long l9 : this.f13468b.keySet()) {
                if (l9.longValue() > 0) {
                    this.f13469c.ClearLayer(l9.longValue());
                    this.f13469c.RemoveLayer(l9.longValue());
                }
            }
        }
        this.f13468b.clear();
    }
}
