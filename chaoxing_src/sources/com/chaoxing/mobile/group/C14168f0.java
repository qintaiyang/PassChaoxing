package com.chaoxing.mobile.group;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.chaoxing.core.util.C6782k;
import com.fanzhou.C25727R;
import com.fanzhou.p294to.TData;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import p1063wv.C41243d;
import p624he.C33627c;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.group.f0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C14168f0 {

    /* renamed from: a */
    public Context f48674a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.f0$a */
    public class a implements InterfaceC40498c<TData<PraiseResult>> {

        /* renamed from: a */
        public final /* synthetic */ String f48675a;

        public a(final String val$url) {
            this.f48675a = val$url;
        }

        /* renamed from: a */
        public TData<PraiseResult> m54601a() {
            TData<PraiseResult> tDataM54599c;
            NBSRunnableInstrumentation.preRunMethod(this);
            String str = this.f48675a;
            try {
            } catch (Exception e11) {
                e11.printStackTrace();
                C14168f0 c14168f0 = C14168f0.this;
                tDataM54599c = c14168f0.m54599c(c14168f0.f48674a, e11, null);
            }
            if (C26117w.m106865q(str)) {
                C14168f0 c14168f02 = C14168f0.this;
                TData<PraiseResult> tDataM54599c2 = c14168f02.m54599c(c14168f02.f48674a, null, C14168f0.this.f48674a.getString(C25727R.string.exception_url_is_empty));
                NBSRunnableInstrumentation.sufRunMethod(this);
                return tDataM54599c2;
            }
            String strM135959g = C33627c.m135959g(str);
            if (C6782k.m24737l(strM135959g)) {
                C14168f0 c14168f03 = C14168f0.this;
                TData<PraiseResult> tDataM54599c3 = c14168f03.m54599c(c14168f03.f48674a, null, C14168f0.this.f48674a.getString(C25727R.string.exception_data_get_error));
                NBSRunnableInstrumentation.sufRunMethod(this);
                return tDataM54599c3;
            }
            tDataM54599c = (TData) C41243d.m166798a().m107936s(strM135959g, C14168f0.m54598e(TData.class, PraiseResult.class));
            NBSRunnableInstrumentation.sufRunMethod(this);
            return tDataM54599c;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ TData<PraiseResult> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            TData<PraiseResult> tDataM54601a = m54601a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return tDataM54601a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.f0$b */
    public class b implements ParameterizedType {

        /* renamed from: a */
        public final /* synthetic */ Type[] f48677a;

        /* renamed from: b */
        public final /* synthetic */ Class f48678b;

        @Override // java.lang.reflect.ParameterizedType
        public Type getOwnerType() {
            return null;
        }

        public b(final Type[] val$args, final Class val$raw) {
            this.f48677a = val$args;
            this.f48678b = val$raw;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type[] getActualTypeArguments() {
            return this.f48677a;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getRawType() {
            return this.f48678b;
        }
    }

    /* renamed from: e */
    public static ParameterizedType m54598e(final Class raw, final Type... args) {
        return new b(args, raw);
    }

    /* renamed from: c */
    public final TData<PraiseResult> m54599c(Context context, Exception e11, String errorMsg) {
        TData<PraiseResult> tData = new TData<>();
        tData.setResult(0);
        if (e11 != null) {
            tData.setErrorMsg(C26119y.m106895L(context, e11));
            return tData;
        }
        tData.setErrorMsg(errorMsg);
        return tData;
    }

    public C14168f0(Context context) {
        this.f48674a = context;
    }

    /* renamed from: d */
    public void m54600d(LifecycleOwner owner, String url, InterfaceC40499d callback) {
        C40496a.m164887c().mo31222a(new a(url)).mo31204a(owner, callback);
    }
}
