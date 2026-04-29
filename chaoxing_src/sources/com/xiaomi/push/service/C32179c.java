package com.xiaomi.push.service;

import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import com.xiaomi.push.C31994er;
import com.xiaomi.push.C32012fi;
import com.xiaomi.push.service.XMPushService;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.service.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
class C32179c extends XMPushService.AbstractC32134j {

    /* renamed from: a */
    private XMPushService f124118a;

    /* renamed from: a */
    private C31994er[] f124119a;

    public C32179c(XMPushService xMPushService, C31994er[] c31994erArr) {
        super(4);
        this.f124118a = xMPushService;
        this.f124119a = c31994erArr;
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC32134j
    /* renamed from: a */
    public void mo129525a() {
        try {
            C31994er[] c31994erArr = this.f124119a;
            if (c31994erArr != null) {
                this.f124118a.m130686a(c31994erArr);
            }
        } catch (C32012fi e11) {
            AbstractC31818b.m128231a(e11);
            this.f124118a.m130676a(10, e11);
        }
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC32134j
    /* renamed from: a */
    public String mo129524a() {
        return "batch send message.";
    }
}
