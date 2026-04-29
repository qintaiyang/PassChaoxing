package com.baidu.platform.comapi.map;

import android.os.Bundle;
import com.baidu.mapsdkplatform.comapi.map.p153z.C5009a;
import com.baidu.platform.comjni.map.basemap.AppBaseMap;
import com.baidu.platform.comjni.map.basemap.InterfaceC5259a;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.comapi.map.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C5217q implements InterfaceC5259a {

    /* renamed from: a */
    static final String f15194a = "com.baidu.platform.comapi.map.q";

    /* renamed from: b */
    Map<Long, InnerOverlay> f15195b = new ConcurrentHashMap();

    /* renamed from: c */
    AppBaseMap f15196c;

    /* renamed from: a */
    public void m16504a(InnerOverlay innerOverlay) {
        this.f15195b.put(Long.valueOf(innerOverlay.mLayerID), innerOverlay);
        innerOverlay.SetMapParam(innerOverlay.mLayerID, this.f15196c);
    }

    @Override // com.baidu.platform.comjni.map.basemap.InterfaceC5259a
    public boolean hasLayer(long j11) {
        return this.f15195b.containsKey(Long.valueOf(j11));
    }

    @Override // com.baidu.platform.comjni.map.basemap.InterfaceC5259a
    public int mapLayerDataReq(Bundle bundle, long j11, int i11) {
        long jCurrentTimeMillis = C5212l.f15192a ? System.currentTimeMillis() : 0L;
        InnerOverlay innerOverlay = this.f15195b.get(Long.valueOf(j11));
        if (innerOverlay != null && (innerOverlay instanceof C5009a)) {
            C5009a c5009a = (C5009a) innerOverlay;
            if (c5009a.m15134c()) {
                bundle.putString("statusupdate", innerOverlay.getData());
                if (!c5009a.m15132b()) {
                    c5009a.m15133c(false);
                }
                return c5009a.getType();
            }
        }
        if (innerOverlay == null) {
            return 0;
        }
        String data = innerOverlay.getData();
        if (this.f15196c.LayersIsShow(j11)) {
            bundle.putString("jsondata", data);
            Bundle param = innerOverlay.getParam();
            if (param != null) {
                bundle.putBundle(RemoteMessageConst.MessageBody.PARAM, param);
            }
        } else {
            bundle.putString("jsondata", null);
        }
        if (C5212l.f15192a) {
            C5212l.m16497a(f15194a, "MapLayerDataReq:" + j11 + " tag:" + innerOverlay.getLayerTag() + " [" + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms] LayerData:" + data);
        }
        return innerOverlay.getType();
    }

    public C5217q(AppBaseMap appBaseMap) {
        this.f15196c = appBaseMap;
    }

    /* renamed from: a */
    public void m16505a(Overlay overlay) {
        this.f15195b.remove(Long.valueOf(overlay.mLayerID));
    }

    /* renamed from: a */
    public void m16503a() {
        if (this.f15196c != null) {
            for (Long l11 : this.f15195b.keySet()) {
                if (l11.longValue() > 0) {
                    this.f15196c.ClearLayer(l11.longValue());
                    this.f15196c.RemoveLayer(l11.longValue());
                }
            }
        }
        this.f15195b.clear();
    }
}
