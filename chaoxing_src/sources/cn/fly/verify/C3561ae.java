package cn.fly.verify;

import android.content.Context;
import android.view.View;
import cn.fly.verify.datatype.VerifyResult;
import java.util.List;

/* renamed from: cn.fly.verify.ae */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3561ae {

    /* renamed from: a */
    private static C3561ae f6299a;

    /* renamed from: b */
    private C3564ah f6300b;

    /* renamed from: c */
    private a f6301c = new a() { // from class: cn.fly.verify.ae.1
        @Override // cn.fly.verify.C3561ae.a
        /* renamed from: a */
        public void mo8450a() {
            C3561ae.this.f6300b = null;
            C3561ae.this.f6302d = null;
            C3561ae.this.f6303e = null;
            C3585k.m8878a().m8891g();
        }
    };

    /* renamed from: d */
    private List<View> f6302d;

    /* renamed from: e */
    private CustomViewClickListener f6303e;

    /* renamed from: cn.fly.verify.ae$a */
    public interface a {
        /* renamed from: a */
        void mo8450a();
    }

    /* renamed from: a */
    public static C3561ae m8444a() {
        if (f6299a == null) {
            synchronized (C3561ae.class) {
                try {
                    if (f6299a == null) {
                        f6299a = new C3561ae();
                    }
                } finally {
                }
            }
        }
        return f6299a;
    }

    /* renamed from: b */
    public void m8448b() {
        C3564ah c3564ah = this.f6300b;
        if (c3564ah != null) {
            c3564ah.m8756b();
        }
    }

    /* renamed from: c */
    public void m8449c() {
        C3564ah c3564ah = this.f6300b;
        if (c3564ah != null) {
            c3564ah.m8755a();
        }
    }

    private C3561ae() {
    }

    /* renamed from: a */
    public void m8447a(Context context, int i11, boolean z11, boolean z12, AbstractC3570d<VerifyResult> abstractC3570d) {
        String strM8376g;
        if (this.f6300b == null) {
            C3556a c3556aM8858b = C3583i.m8849a().m8858b();
            if (c3556aM8858b != null) {
                strM8376g = c3556aM8858b.m8376g();
                C3634v.m9147a("openOAuthActivity fakeNumber:" + strM8376g);
            } else {
                strM8376g = "";
            }
            C3564ah c3564ah = new C3564ah(i11, z11, z12, abstractC3570d, this.f6301c, strM8376g);
            this.f6300b = c3564ah;
            c3564ah.show(context, null);
        }
    }
}
