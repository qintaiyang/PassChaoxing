package com.baidu.platform.core.share;

import com.baidu.mapapi.http.HttpClient;
import com.baidu.mapapi.search.share.PoiDetailShareURLOption;
import com.baidu.platform.base.AbstractC5139c;
import com.baidu.platform.domain.InterfaceC5317c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.core.share.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5304b extends AbstractC5139c {
    /* renamed from: a */
    private void m16731a(PoiDetailShareURLOption poiDetailShareURLOption) {
        this.f14584c.m16776a("url", ("https://wapmap.baidu.com/s?tn=Detail&pid=" + poiDetailShareURLOption.mUid + "&smsf=3") + HttpClient.getPhoneInfo());
        m16030b(false);
        m16028a(false);
    }

    public C5304b(PoiDetailShareURLOption poiDetailShareURLOption) {
        m16731a(poiDetailShareURLOption);
    }

    @Override // com.baidu.platform.base.AbstractC5139c
    /* renamed from: a */
    public String mo16027a(InterfaceC5317c interfaceC5317c) {
        return interfaceC5317c.mo16769r();
    }
}
