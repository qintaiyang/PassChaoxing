package p047bk;

import com.chaoxing.study.account.AccountManager;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import org.json.JSONException;
import org.json.JSONObject;
import p624he.C33627c;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: bk.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C2988c {

    /* renamed from: a */
    public static volatile C2988c f3189a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: bk.c$a */
    public class a implements InterfaceC40498c<Result> {

        /* renamed from: a */
        public final /* synthetic */ String f3190a;

        public a(final String val$url) {
            this.f3190a = val$url;
        }

        /* renamed from: a */
        public Result m4504a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Result result = new Result();
            try {
                result = C2988c.this.m4503c(C33627c.m135959g(this.f3190a));
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return result;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Result doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Result resultM4504a = m4504a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return resultM4504a;
        }
    }

    /* renamed from: a */
    public static C2988c m4501a() {
        if (f3189a == null) {
            synchronized (C2988c.class) {
                try {
                    if (f3189a == null) {
                        f3189a = new C2988c();
                    }
                } finally {
                }
            }
        }
        return f3189a;
    }

    /* renamed from: c */
    public Result m4503c(String str) {
        Result result = new Result();
        result.setStatus(0);
        result.setMessage("验证镜像cookie失败");
        if (C26117w.m106865q(str)) {
            return result;
        }
        try {
            result.setStatus("0".equals(new JSONObject(str).optString("status")) ? 1 : 0);
            result.setMessage("验证镜像cookie成功");
            return result;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return result;
        }
    }

    /* renamed from: b */
    public void m4502b() {
        if (AccountManager.m97946E().m98018i0()) {
            C40496a.m164887c().mo31222a(new a(C2990e.m4508a(C2987b.m4484e()))).execute();
        }
    }
}
