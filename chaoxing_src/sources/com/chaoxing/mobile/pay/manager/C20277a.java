package com.chaoxing.mobile.pay.manager;

import ae.C0133a;
import android.content.Context;
import ax.C2815a;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.common.C10880b;
import com.chaoxing.mobile.util.C22775j0;
import com.fanzhou.p294to.TData;
import com.google.gson.C26941k;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import p624he.C33627c;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.pay.manager.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C20277a extends C10880b {

    /* renamed from: b */
    public static C20277a f74804b = null;

    /* renamed from: c */
    public static final String f74805c = "rights";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.pay.manager.a$a */
    public class a implements InterfaceC40499d<TData<C26941k>> {
        public a() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(TData<C26941k> tData) {
            C26941k data;
            if (tData == null || tData.getResult() != 1 || (data = tData.getData()) == null) {
                return;
            }
            C26941k c26941kM108266M = data.m108266M("rights");
            if (c26941kM108266M != null) {
                C22775j0.m91371j(C20277a.this.f36805a, "rights", c26941kM108266M.m108267N("personRight").mo108027w());
            }
            data.m108266M("curUserConfig");
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.pay.manager.a$b */
    public class b implements InterfaceC40498c<TData<C26941k>> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.pay.manager.a$b$a */
        public class a extends C2815a<TData<C26941k>> {
            public a() {
            }
        }

        public b() {
        }

        /* renamed from: a */
        public TData<C26941k> m80304a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                TData<C26941k> tData = (TData) C0133a.m638c(C33627c.m135959g(C21883s.m87054f8()), new a().m2969g());
                NBSRunnableInstrumentation.sufRunMethod(this);
                return tData;
            } catch (Exception e11) {
                e11.printStackTrace();
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ TData<C26941k> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            TData<C26941k> tDataM80304a = m80304a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return tDataM80304a;
        }
    }

    /* renamed from: b */
    public static C20277a m80301b(Context context) {
        if (f74804b == null) {
            f74804b = new C20277a(context.getApplicationContext());
        }
        return f74804b;
    }

    public C20277a(Context mContext) {
        super(mContext);
    }

    /* renamed from: c */
    public void m80302c() {
        C40496a.m164887c().mo31222a(new b()).mo31205b(new a());
    }
}
