package com.chaoxing.mobile;

import com.fanzhou.task.InterfaceC26057a;
import com.fanzhou.task.MyAsyncTask;
import com.fanzhou.util.C26107m;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.File;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.t */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C22703t extends MyAsyncTask<String, Void, Boolean> {

    /* renamed from: h */
    public InterfaceC26057a f83860h;

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: i */
    public InterfaceC26057a mo64960i() {
        return this.f83860h;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: t */
    public void mo890t(InterfaceC26057a asyncTaskListener) {
        this.f83860h = asyncTaskListener;
    }

    /* renamed from: v */
    public final boolean m90978v(String url, String filePath) {
        File file = new File(filePath + ".temp");
        File file2 = new File(filePath);
        if (file2.exists()) {
            file2.delete();
        }
        for (int i11 = 0; i11 < 3; i11++) {
            try {
                if (C26107m.m106668a(url, file) > 0) {
                    file.renameTo(file2);
                    return true;
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        file.delete();
        return false;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: e */
    public /* bridge */ /* synthetic */ Boolean mo886e(String[] params) {
        NBSRunnableInstrumentation.preRunMethod(this);
        Boolean boolM90977u = m90977u(params);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return boolM90977u;
    }

    /* renamed from: u */
    public Boolean m90977u(String... params) {
        NBSRunnableInstrumentation.preRunMethod(this);
        String str = params[0];
        String str2 = params[1];
        if (str != null && str2 != null && !str.equals("") && !str2.equals("")) {
            if (m90978v(str, str2)) {
                Boolean bool = Boolean.TRUE;
                NBSRunnableInstrumentation.sufRunMethod(this);
                return bool;
            }
            Boolean bool2 = Boolean.FALSE;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return bool2;
        }
        Boolean bool3 = Boolean.FALSE;
        NBSRunnableInstrumentation.sufRunMethod(this);
        return bool3;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public void mo887o(Boolean result) {
        super.mo887o(result);
        InterfaceC26057a interfaceC26057a = this.f83860h;
        if (interfaceC26057a != null) {
            interfaceC26057a.onPostExecute(result);
        }
        this.f83860h = null;
    }
}
