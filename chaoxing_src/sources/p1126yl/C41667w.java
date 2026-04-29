package p1126yl;

import android.text.TextUtils;
import com.fanzhou.task.InterfaceC26057a;
import com.fanzhou.task.MyAsyncTask;
import com.fanzhou.util.C26107m;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import ge.InterfaceC33338a;
import java.io.IOException;
import java.util.Map;
import okhttp3.FormBody;
import org.json.JSONException;
import org.json.JSONObject;
import p1100xv.C41488a;
import p678j9.C35095f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: yl.w */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C41667w extends MyAsyncTask<String, Void, Integer> {

    /* renamed from: h */
    public InterfaceC26057a f151248h;

    /* renamed from: i */
    public Map<String, String> f151249i;

    /* renamed from: j */
    public boolean f151250j;

    /* renamed from: A */
    public int m168816A(String url, Map<String, String> paramsList) {
        String strM139179k;
        FormBody.Builder builder = new FormBody.Builder();
        for (Map.Entry<String, String> entry : paramsList.entrySet()) {
            builder.add(entry.getKey(), entry.getValue());
        }
        try {
            strM139179k = C35095f.m139230l(url).m139280q(builder.build()).m139277n().m139179k();
        } catch (IOException e11) {
            e11.printStackTrace();
            strM139179k = null;
        }
        return m168818v(strM139179k);
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: i */
    public InterfaceC26057a mo64960i() {
        return this.f151248h;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: t */
    public void mo890t(InterfaceC26057a asyncTaskListener) {
        this.f151248h = asyncTaskListener;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public void mo887o(Integer result) {
        InterfaceC26057a interfaceC26057a = this.f151248h;
        if (interfaceC26057a != null) {
            interfaceC26057a.onPostExecute(result);
        }
        this.f151248h = null;
    }

    /* renamed from: x */
    public void m168820x(boolean isSetCookies) {
        this.f151250j = isSetCookies;
    }

    /* renamed from: y */
    public void m168821y(Map<String, String> paramList) {
        this.f151249i = paramList;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: e */
    public /* bridge */ /* synthetic */ Integer mo886e(String[] params) {
        NBSRunnableInstrumentation.preRunMethod(this);
        Integer numM168817u = m168817u(params);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return numM168817u;
    }

    /* renamed from: u */
    public Integer m168817u(String... params) {
        String str;
        int iM168816A;
        NBSRunnableInstrumentation.preRunMethod(this);
        String str2 = params[0];
        if (params.length > 1) {
            str = params[1];
        } else {
            str = null;
        }
        if (str2 == null) {
            NBSRunnableInstrumentation.sufRunMethod(this);
            return 0;
        }
        Map<String, String> map = this.f151249i;
        if (map == null) {
            iM168816A = m168822z(str2, str);
        } else {
            iM168816A = m168816A(str2, map);
        }
        Integer numValueOf = Integer.valueOf(iM168816A);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return numValueOf;
    }

    /* renamed from: v */
    public final int m168818v(String jsonStr) {
        if (!C26117w.m106867s(jsonStr)) {
            try {
                return new JSONObject(jsonStr).optInt("result");
            } catch (JSONException e11) {
                e11.printStackTrace();
                return 0;
            }
        }
        return 0;
    }

    /* renamed from: z */
    public int m168822z(String url, String postParams) {
        if (TextUtils.isEmpty(postParams)) {
            return m168818v(C26107m.m106675h(url));
        }
        return m168816A(url, C41488a.m167906f(InterfaceC33338a.f127875a + postParams));
    }
}
