package com.xiaomi.push.service;

import android.content.Context;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import com.xiaomi.mipush.sdk.ErrorCode;
import com.xiaomi.push.C32012fi;
import com.xiaomi.push.service.C32159am;
import com.xiaomi.push.service.XMPushService;
import com.xiaomi.push.service.XMPushService.C32126b;
import java.util.Collection;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.service.s */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32206s extends XMPushService.AbstractC32134j {

    /* renamed from: a */
    private XMPushService f124194a;

    /* renamed from: a */
    private String f124195a;

    /* renamed from: a */
    private byte[] f124196a;

    /* renamed from: b */
    private String f124197b;

    /* renamed from: c */
    private String f124198c;

    @Override // com.xiaomi.push.service.XMPushService.AbstractC32134j
    /* renamed from: a */
    public void mo129525a() {
        C32159am.b next;
        C32202p c32202pM131097a = C32203q.m131097a((Context) this.f124194a);
        if (c32202pM131097a == null) {
            try {
                c32202pM131097a = C32203q.m131098a(this.f124194a, this.f124195a, this.f124197b, this.f124198c);
            } catch (Exception e11) {
                AbstractC31818b.m128241d("fail to register push account. " + e11);
            }
        }
        if (c32202pM131097a == null) {
            AbstractC31818b.m128241d("no account for registration.");
            C32207t.m131120a(this.f124194a, ErrorCode.ERROR_AUTHERICATION_ERROR, "no account.");
            return;
        }
        AbstractC31818b.m128227a("do registration now.");
        Collection<C32159am.b> collectionM130838a = C32159am.m130833a().m130838a("5");
        if (collectionM130838a.isEmpty()) {
            next = c32202pM131097a.m131094a(this.f124194a);
            C32210w.m131175a(this.f124194a, next);
            C32159am.m130833a().m130844a(next);
        } else {
            next = collectionM130838a.iterator().next();
        }
        if (!this.f124194a.m130693c()) {
            C32207t.m131124a(this.f124195a, this.f124196a);
            this.f124194a.m130684a(true);
            return;
        }
        try {
            C32159am.c cVar = next.f123974a;
            if (cVar == C32159am.c.binded) {
                C32210w.m131177a(this.f124194a, this.f124195a, this.f124196a);
            } else if (cVar == C32159am.c.unbind) {
                C32207t.m131124a(this.f124195a, this.f124196a);
                XMPushService xMPushService = this.f124194a;
                xMPushService.getClass();
                xMPushService.m130678a(xMPushService.new C32126b(next));
            }
        } catch (C32012fi e12) {
            AbstractC31818b.m128241d("meet error, disconnect connection. " + e12);
            this.f124194a.m130676a(10, e12);
        }
    }

    public C32206s(XMPushService xMPushService, String str, String str2, String str3, byte[] bArr) {
        super(9);
        this.f124194a = xMPushService;
        this.f124195a = str;
        this.f124196a = bArr;
        this.f124197b = str2;
        this.f124198c = str3;
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC32134j
    /* renamed from: a */
    public String mo129524a() {
        return "register app";
    }
}
