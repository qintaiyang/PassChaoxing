package com.baidu.platform.core.share;

import anet.channel.strategy.dispatch.DispatchConstants;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.search.share.LocationShareURLOption;
import com.baidu.platform.base.AbstractC4613c;
import com.baidu.platform.comapi.basestruct.Point;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.baidu.platform.domain.InterfaceC4791c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.core.share.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4777a extends AbstractC4613c {
    /* renamed from: a */
    private void m13449a(LocationShareURLOption locationShareURLOption) {
        this.f12857c.m13495a("qt", "cs");
        Point pointLl2point = CoordUtil.ll2point(locationShareURLOption.mLocation);
        this.f12857c.m13495a(MapBundleKey.MapObjKey.OBJ_GEO, pointLl2point.f12877x + "|" + pointLl2point.f12878y);
        this.f12857c.m13495a(DispatchConstants.TIMESTAMP, locationShareURLOption.mName);
        this.f12857c.m13495a("cnt", locationShareURLOption.mSnippet);
        m12749b(false);
        m12747a(false);
    }

    public C4777a(LocationShareURLOption locationShareURLOption) {
        m13449a(locationShareURLOption);
    }

    @Override // com.baidu.platform.base.AbstractC4613c
    /* renamed from: a */
    public String mo12746a(InterfaceC4791c interfaceC4791c) {
        return interfaceC4791c.mo13478h();
    }
}
