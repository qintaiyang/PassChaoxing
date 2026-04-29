package com.baidu.platform.core.district;

import com.baidu.platform.base.AbstractC5139c;
import com.baidu.platform.domain.InterfaceC5317c;
import com.meizu.cloud.pushsdk.notification.model.NotifyType;
import com.tencent.connect.common.Constants;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.core.district.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5272c extends AbstractC5139c {
    /* renamed from: b */
    private void m16642b(String str) {
        this.f14584c.m16776a("qt", SocializeProtocolConstants.PROTOCOL_KEY_EXTEND);
        this.f14584c.m16776a("num", Constants.DEFAULT_UIN);
        this.f14584c.m16776a(NotifyType.LIGHTS, "10");
        this.f14584c.m16776a("ie", "utf-8");
        this.f14584c.m16776a("oue", "1");
        this.f14584c.m16776a(com.taobao.accs.common.Constants.SEND_TYPE_RES, "api");
        this.f14584c.m16776a("fromproduct", "android_map_sdk");
        this.f14584c.m16776a("uid", str);
    }

    public C5272c(String str) {
        m16642b(str);
    }

    @Override // com.baidu.platform.base.AbstractC5139c
    /* renamed from: a */
    public String mo16027a(InterfaceC5317c interfaceC5317c) {
        return interfaceC5317c.mo16767p();
    }
}
