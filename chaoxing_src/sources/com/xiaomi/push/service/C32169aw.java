package com.xiaomi.push.service;

import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import com.xiaomi.push.C31994er;
import com.xiaomi.push.C32012fi;
import com.xiaomi.push.service.XMPushService;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.service.aw */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32169aw extends XMPushService.AbstractC32134j {

    /* renamed from: a */
    private C31994er f124074a;

    /* renamed from: a */
    private XMPushService f124075a;

    public C32169aw(XMPushService xMPushService, C31994er c31994er) {
        super(4);
        this.f124075a = xMPushService;
        this.f124074a = c31994er;
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC32134j
    /* renamed from: a */
    public void mo129525a() {
        try {
            C31994er c31994er = this.f124074a;
            if (c31994er != null) {
                if (AbstractC32183e.m130962a(c31994er)) {
                    this.f124074a.m129588c(System.currentTimeMillis() - this.f124074a.m129565a());
                }
                this.f124075a.m130677a(this.f124074a);
            }
        } catch (C32012fi e11) {
            AbstractC31818b.m128231a(e11);
            this.f124075a.m130676a(10, e11);
        }
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC32134j
    /* renamed from: a */
    public String mo129524a() {
        return "send a message.";
    }
}
