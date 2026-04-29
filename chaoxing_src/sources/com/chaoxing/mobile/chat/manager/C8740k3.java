package com.chaoxing.mobile.chat.manager;

import android.content.Context;
import bf.C2962o;
import com.chaoxing.mobile.common.C10880b;
import org.greenrobot.eventbus.EventBus;
import p514df.C32559k0;
import p740le.AbstractC37441f;
import p811oe.C38140a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.manager.k3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C8740k3 extends C10880b {

    /* renamed from: c */
    public static C8740k3 f28942c;

    /* renamed from: b */
    public a f28943b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.k3$a */
    public class a extends AbstractC37441f<String, C38140a> {
        public a(int maxCacheSize, int keepCacheSize) {
            super(maxCacheSize, keepCacheSize);
        }
    }

    /* renamed from: a */
    public static C8740k3 m33515a(Context mContext) {
        if (f28942c == null) {
            f28942c = new C8740k3(mContext.getApplicationContext());
        }
        return f28942c;
    }

    /* renamed from: b */
    public int m33516b(String redPacketId) {
        C38140a c38140aM153793e = this.f28943b.m153793e(redPacketId);
        if (c38140aM153793e == null) {
            c38140aM153793e = C2962o.m4368j(this.f36805a).m4373i(redPacketId);
            if (c38140aM153793e == null) {
                c38140aM153793e = new C38140a();
                c38140aM153793e.m157016c(redPacketId);
            }
            this.f28943b.mo38185a(redPacketId, c38140aM153793e);
        }
        return c38140aM153793e.m157015b();
    }

    /* renamed from: c */
    public void m33517c(String redPacketId, int status) {
        C38140a c38140a = new C38140a();
        c38140a.m157016c(redPacketId);
        c38140a.m157017d(status);
        C2962o.m4368j(this.f36805a).m4375n(c38140a);
        this.f28943b.mo38185a(redPacketId, c38140a);
        EventBus.getDefault().post(new C32559k0());
    }

    public C8740k3(Context mContext) {
        super(mContext);
        this.f28943b = new a(500, 300);
    }
}
