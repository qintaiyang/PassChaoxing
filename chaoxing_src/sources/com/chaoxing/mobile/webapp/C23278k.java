package com.chaoxing.mobile.webapp;

import android.text.TextUtils;
import com.fanzhou.task.InterfaceC26057a;
import com.fanzhou.task.MyAsyncTask;
import com.fanzhou.util.C26107m;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import ge.InterfaceC33338a;
import java.util.Map;
import p1100xv.C41488a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.webapp.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23278k extends MyAsyncTask<String, Void, String> {

    /* renamed from: h */
    public InterfaceC26057a f85847h;

    /* renamed from: i */
    public Map<String, String> f85848i;

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: i */
    public InterfaceC26057a mo64960i() {
        return this.f85847h;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: t */
    public void mo890t(InterfaceC26057a asyncTaskListener) {
        this.f85847h = asyncTaskListener;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public void mo887o(String result) {
        InterfaceC26057a interfaceC26057a = this.f85847h;
        if (interfaceC26057a != null) {
            interfaceC26057a.onPostExecute(result);
        }
        this.f85847h = null;
    }

    /* renamed from: w */
    public void m93239w(Map<String, String> paramList) {
        this.f85848i = paramList;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: e */
    public /* bridge */ /* synthetic */ String mo886e(String[] params) {
        NBSRunnableInstrumentation.preRunMethod(this);
        String strM93237u = m93237u(params);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return strM93237u;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: p */
    public void mo888p() {
        super.mo888p();
        InterfaceC26057a interfaceC26057a = this.f85847h;
        if (interfaceC26057a != null) {
            interfaceC26057a.onPreExecute();
        }
    }

    /* renamed from: u */
    public String m93237u(String... params) {
        String str;
        NBSRunnableInstrumentation.preRunMethod(this);
        String str2 = params[0];
        if (params.length > 1) {
            str = params[1];
        } else {
            str = null;
        }
        if (str2 == null) {
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }
        String strM93240x = m93240x(str2, str);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return strM93240x;
    }

    /* renamed from: x */
    public final String m93240x(String url, String postParams) {
        if (TextUtils.isEmpty(postParams)) {
            if (this.f85848i == null) {
                return C26107m.m106675h(url);
            }
        } else {
            this.f85848i = C41488a.m167906f(InterfaceC33338a.f127875a + postParams);
        }
        return C26107m.m106676i(url, this.f85848i);
    }
}
