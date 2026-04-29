package com.vivo.push.restructure;

import android.content.Context;
import com.vivo.push.C31812z;
import com.vivo.push.InterfaceC31713k;
import com.vivo.push.p482c.C31647a;
import com.vivo.push.restructure.p488a.p489a.C31728d;
import com.vivo.push.restructure.p490b.C31744d;
import com.vivo.push.restructure.p490b.C31746f;
import com.vivo.push.restructure.p490b.InterfaceC31741a;
import com.vivo.push.restructure.p490b.InterfaceC31742b;
import com.vivo.push.restructure.p491c.C31748b;
import com.vivo.push.restructure.p491c.InterfaceC31747a;
import com.vivo.push.util.C31807z;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.vivo.push.restructure.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31723a {

    /* renamed from: a */
    private Context f121522a;

    /* renamed from: b */
    private InterfaceC31747a f121523b;

    /* renamed from: c */
    private C31728d f121524c;

    /* renamed from: d */
    private InterfaceC31741a f121525d;

    /* renamed from: e */
    private InterfaceC31742b f121526e;

    /* renamed from: f */
    private C31647a f121527f;

    /* renamed from: g */
    private InterfaceC31713k f121528g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.vivo.push.restructure.a$a */
    public static class a {

        /* renamed from: a */
        static C31723a f121529a = new C31723a(0);
    }

    public /* synthetic */ C31723a(byte b11) {
        this();
    }

    /* renamed from: a */
    public static C31723a m127910a() {
        return a.f121529a;
    }

    /* renamed from: b */
    public final synchronized Context m127912b() {
        return this.f121522a;
    }

    /* renamed from: e */
    public final synchronized InterfaceC31741a m127915e() {
        return this.f121525d;
    }

    private C31723a() {
    }

    /* renamed from: a */
    public final synchronized void m127911a(Context context) {
        if (context == null) {
            return;
        }
        this.f121522a = context;
        C31744d c31744d = new C31744d(new C31807z(context));
        this.f121525d = c31744d;
        this.f121523b = new C31748b(c31744d);
        this.f121524c = new C31728d();
        this.f121526e = new C31746f();
        C31647a c31647a = new C31647a(context);
        this.f121527f = c31647a;
        this.f121528g = new C31812z(c31647a, m127915e());
    }

    /* renamed from: c */
    public final InterfaceC31747a m127913c() {
        return this.f121523b;
    }

    /* renamed from: d */
    public final C31728d m127914d() {
        return this.f121524c;
    }

    /* renamed from: f */
    public final InterfaceC31742b m127916f() {
        return this.f121526e;
    }

    /* renamed from: g */
    public final C31647a m127917g() {
        return this.f121527f;
    }

    /* renamed from: h */
    public final InterfaceC31713k m127918h() {
        return this.f121528g;
    }
}
