package com.baidu.platform.core.share;

import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.search.share.LocationShareURLOption;
import com.baidu.platform.base.AbstractC5139c;
import com.baidu.platform.comapi.basestruct.Point;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.baidu.platform.domain.InterfaceC5317c;
import p693js.C35196j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.core.share.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5303a extends AbstractC5139c {
    /* renamed from: a */
    private void m16730a(LocationShareURLOption locationShareURLOption) {
        this.f14584c.m16776a("qt", "cs");
        Point pointLl2point = CoordUtil.ll2point(locationShareURLOption.mLocation);
        this.f14584c.m16776a(MapBundleKey.MapObjKey.OBJ_GEO, pointLl2point.f14604x + "|" + pointLl2point.f14605y);
        this.f14584c.m16776a("t", locationShareURLOption.mName);
        this.f14584c.m16776a(C35196j.f132967g, locationShareURLOption.mSnippet);
        m16030b(false);
        m16028a(false);
    }

    public C5303a(LocationShareURLOption locationShareURLOption) {
        m16730a(locationShareURLOption);
    }

    @Override // com.baidu.platform.base.AbstractC5139c
    /* renamed from: a */
    public String mo16027a(InterfaceC5317c interfaceC5317c) {
        return interfaceC5317c.mo16759h();
    }
}
