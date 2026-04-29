package tv;

import android.webkit.URLUtil;
import com.fanzhou.task.InterfaceC26057a;
import com.fanzhou.task.MyAsyncTask;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.net.URI;
import java.net.URL;
import okhttp3.Response;
import p678j9.C35095f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: tv.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C40382f extends MyAsyncTask<String, Void, String> {

    /* renamed from: h */
    public InterfaceC26057a f147140h;

    /* renamed from: i */
    public String f147141i;

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: p */
    public void mo888p() {
        InterfaceC26057a interfaceC26057a = this.f147140h;
        if (interfaceC26057a != null) {
            interfaceC26057a.onPreExecute();
        }
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: t */
    public void mo890t(InterfaceC26057a asyncTaskListener) {
        this.f147140h = asyncTaskListener;
    }

    /* renamed from: v */
    public String m163994v() {
        return this.f147141i;
    }

    public C40382f(String taskId, InterfaceC26057a asyncTaskListener) {
        this.f147140h = asyncTaskListener;
        this.f147141i = taskId;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: e */
    public /* bridge */ /* synthetic */ String mo886e(String[] params) {
        NBSRunnableInstrumentation.preRunMethod(this);
        String strM163993u = m163993u(params);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return strM163993u;
    }

    /* renamed from: u */
    public String m163993u(String... params) {
        NBSRunnableInstrumentation.preRunMethod(this);
        String strM163997y = m163997y(params[0]);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return strM163997y;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public void mo887o(String result) {
        super.mo887o(result);
        InterfaceC26057a interfaceC26057a = this.f147140h;
        if (interfaceC26057a != null) {
            interfaceC26057a.onPostExecute(result);
        }
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: x, reason: merged with bridge method [inline-methods] */
    public void mo889q(Void... values) {
        InterfaceC26057a interfaceC26057a;
        if (!m106460k() && (interfaceC26057a = this.f147140h) != null) {
            interfaceC26057a.onUpdateProgress(values[0]);
        }
    }

    /* renamed from: y */
    public final String m163997y(String pdzUrl) {
        try {
            Response responseExecute = C35095f.m139230l(pdzUrl).m139278o().m139204q(false).m139209v().execute();
            try {
                if (responseExecute.code() == 302) {
                    String strHeader = responseExecute.header("Location");
                    if (!URLUtil.isValidUrl(strHeader)) {
                        URI uriCreate = URI.create(pdzUrl);
                        pdzUrl = new URL(uriCreate.getScheme(), uriCreate.getHost(), strHeader).toString();
                    } else {
                        pdzUrl = strHeader;
                    }
                    m163997y(pdzUrl);
                }
                responseExecute.close();
                return pdzUrl;
            } finally {
            }
        } catch (Exception e11) {
            e11.printStackTrace();
            return pdzUrl;
        }
    }
}
