package com.coralline.sea01;

import android.annotation.SuppressLint;
import android.content.Context;
import com.coralline.sea01.C25351s;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.coralline.sea01.n1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25338n1 implements InterfaceC25352s0 {

    /* renamed from: a */
    public final Context f96432a;

    /* renamed from: b */
    public Class<?> f96433b;

    /* renamed from: c */
    public Object f96434c;

    @Override // com.coralline.sea01.InterfaceC25352s0
    /* renamed from: a */
    public boolean mo103490a() {
        return this.f96434c != null;
    }

    @Override // com.coralline.sea01.InterfaceC25352s0
    /* renamed from: a */
    public void mo103489a(InterfaceC25349r0 interfaceC25349r0) {
        Exception e11;
        if (this.f96432a == null || interfaceC25349r0 == null) {
            return;
        }
        Class<?> cls = this.f96433b;
        if (cls == null || this.f96434c == null) {
            e11 = new C25355t0("Xiaomi IdProvider not exists");
        } else {
            try {
                String str = (String) cls.getMethod("getOAID", Context.class).invoke(this.f96434c, this.f96432a);
                if (str == null || str.length() == 0) {
                    throw new C25355t0("OAID query failed");
                }
                ((C25351s.b.a) interfaceC25349r0).m103626a(str);
                return;
            } catch (Exception e12) {
                e11 = e12;
            }
        }
        ((C25351s.b.a) interfaceC25349r0).m103625a(e11);
    }

    @SuppressLint({"PrivateApi"})
    public C25338n1(Context context) throws ClassNotFoundException {
        this.f96432a = context;
        try {
            Class<?> cls = Class.forName("com.android.id.impl.IdProviderImpl");
            this.f96433b = cls;
            this.f96434c = cls.newInstance();
        } catch (Exception unused) {
        }
    }
}
