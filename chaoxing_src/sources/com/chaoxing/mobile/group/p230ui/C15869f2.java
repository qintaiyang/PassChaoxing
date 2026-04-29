package com.chaoxing.mobile.group.p230ui;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import hk.C33662k;
import org.json.JSONException;
import org.json.JSONObject;
import p1063wv.C41243d;
import p624he.C33627c;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.group.ui.f2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C15869f2 {

    /* renamed from: a */
    public final String f55856a;

    /* renamed from: b */
    public final Context f55857b;

    /* renamed from: c */
    public c f55858c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.f2$a */
    public class a implements InterfaceC40499d<UnReadResult> {
        public a() {
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable pThrowable) {
            if (C15869f2.this.f55858c != null) {
                C15869f2.this.f55858c.onError(pThrowable.getMessage());
            }
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(UnReadResult result) {
            if (result.getResult() == 1) {
                if (C15869f2.this.f55858c != null) {
                    try {
                        C15869f2.this.f55858c.mo52283a(new JSONObject(result.getData()).optInt(C33662k.f128576m));
                        return;
                    } catch (JSONException e11) {
                        e11.printStackTrace();
                        return;
                    }
                }
                return;
            }
            if (C15869f2.this.f55858c != null) {
                C15869f2.this.f55858c.onError(result.getMsg());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.f2$b */
    public class b implements InterfaceC40498c<UnReadResult> {
        public b() {
        }

        /* renamed from: a */
        public UnReadResult m61166a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            UnReadResult unReadResult = new UnReadResult();
            unReadResult.setResult(0);
            unReadResult.setMsg("解析url错误！");
            try {
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            if (C26117w.m106867s(C15869f2.this.f55856a)) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return unReadResult;
            }
            String strM135959g = C33627c.m135959g(C15869f2.this.f55856a);
            if (C26117w.m106867s(strM135959g)) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return unReadResult;
            }
            unReadResult = (UnReadResult) C41243d.m166798a().m107935r(strM135959g, UnReadResult.class);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return unReadResult;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ UnReadResult doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            UnReadResult unReadResultM61166a = m61166a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return unReadResultM61166a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.f2$c */
    public interface c {
        /* renamed from: a */
        void mo52283a(int count);

        /* renamed from: b */
        void mo52284b();

        void onError(String str);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.f2$d */
    public class d {

        /* renamed from: a */
        public int f55861a;

        /* renamed from: b */
        public String f55862b;

        /* renamed from: c */
        public String f55863c;

        public d() {
        }

        /* renamed from: a */
        public String m61167a() {
            return this.f55862b;
        }

        /* renamed from: b */
        public String m61168b() {
            return this.f55863c;
        }

        /* renamed from: c */
        public int m61169c() {
            return this.f55861a;
        }

        /* renamed from: d */
        public void m61170d(String data) {
            this.f55862b = data;
        }

        /* renamed from: e */
        public void m61171e(String msg) {
            this.f55863c = msg;
        }

        /* renamed from: f */
        public void m61172f(int result) {
            this.f55861a = result;
        }
    }

    /* renamed from: d */
    public void m61164d(c onLoadUnReadPariseListener) {
        this.f55858c = onLoadUnReadPariseListener;
    }

    public C15869f2(String url, Context context) {
        this.f55856a = url;
        this.f55857b = context.getApplicationContext();
    }

    /* renamed from: c */
    public void m61163c(LifecycleOwner owner, InterfaceC40499d callback) {
        C40496a.m164887c().mo31222a(new b()).mo31204a(owner, new a());
    }
}
