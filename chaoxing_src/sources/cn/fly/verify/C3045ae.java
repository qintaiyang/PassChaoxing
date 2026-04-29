package cn.fly.verify;

import android.content.Context;
import android.view.View;
import cn.fly.verify.datatype.VerifyResult;
import java.util.List;

/* renamed from: cn.fly.verify.ae */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3045ae {

    /* renamed from: a */
    private static C3045ae f4592a;

    /* renamed from: b */
    private C3048ah f4593b;

    /* renamed from: c */
    private a f4594c = new a() { // from class: cn.fly.verify.ae.1
        @Override // cn.fly.verify.C3045ae.a
        /* renamed from: a */
        public void mo5159a() {
            C3045ae.this.f4593b = null;
            C3045ae.this.f4595d = null;
            C3045ae.this.f4596e = null;
            C3069k.m5587a().m5600g();
        }
    };

    /* renamed from: d */
    private List<View> f4595d;

    /* renamed from: e */
    private CustomViewClickListener f4596e;

    /* renamed from: cn.fly.verify.ae$a */
    public interface a {
        /* renamed from: a */
        void mo5159a();
    }

    /* renamed from: a */
    public static C3045ae m5153a() {
        if (f4592a == null) {
            synchronized (C3045ae.class) {
                try {
                    if (f4592a == null) {
                        f4592a = new C3045ae();
                    }
                } finally {
                }
            }
        }
        return f4592a;
    }

    /* renamed from: b */
    public void m5157b() {
        C3048ah c3048ah = this.f4593b;
        if (c3048ah != null) {
            c3048ah.m5465b();
        }
    }

    /* renamed from: c */
    public void m5158c() {
        C3048ah c3048ah = this.f4593b;
        if (c3048ah != null) {
            c3048ah.m5464a();
        }
    }

    private C3045ae() {
    }

    /* renamed from: a */
    public void m5156a(Context context, int i9, boolean z9, boolean z10, AbstractC3054d<VerifyResult> abstractC3054d) {
        String strM5085g;
        if (this.f4593b == null) {
            C3040a c3040aM5567b = C3067i.m5558a().m5567b();
            if (c3040aM5567b != null) {
                strM5085g = c3040aM5567b.m5085g();
                C3118v.m5856a("openOAuthActivity fakeNumber:" + strM5085g);
            } else {
                strM5085g = "";
            }
            C3048ah c3048ah = new C3048ah(i9, z9, z10, abstractC3054d, this.f4594c, strM5085g);
            this.f4593b = c3048ah;
            c3048ah.show(context, null);
        }
    }
}
