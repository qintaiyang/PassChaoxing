package com.vivo.push.p485e;

import android.content.Context;
import com.vivo.push.util.ContextDelegate;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.vivo.push.e.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31669b {

    /* renamed from: c */
    private static volatile C31669b f121411c;

    /* renamed from: a */
    private InterfaceC31668a f121412a;

    /* renamed from: b */
    private Context f121413b;

    /* renamed from: a */
    public static synchronized C31669b m127784a() {
        try {
            if (f121411c == null) {
                f121411c = new C31669b();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f121411c;
    }

    private C31669b() {
    }

    /* renamed from: a */
    public final synchronized InterfaceC31668a m127785a(Context context) {
        try {
            InterfaceC31668a interfaceC31668a = this.f121412a;
            if (interfaceC31668a != null) {
                return interfaceC31668a;
            }
            if (context == null) {
                return null;
            }
            if (interfaceC31668a == null) {
                Context context2 = ContextDelegate.getContext(context.getApplicationContext());
                this.f121413b = context2;
                this.f121412a = new C31670c(context2);
            }
            return this.f121412a;
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
