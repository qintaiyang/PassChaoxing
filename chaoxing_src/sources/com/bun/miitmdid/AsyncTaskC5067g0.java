package com.bun.miitmdid;

import android.os.AsyncTask;
import com.bun.lib.MsaIdInterface;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

@NBSInstrumented
/* renamed from: com.bun.miitmdid.g0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AsyncTaskC5067g0 extends AsyncTask<Void, Void, Boolean> {

    /* renamed from: a */
    public InterfaceC5071i0 f14880a;

    /* renamed from: b */
    public MsaIdInterface f14881b;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    /* renamed from: a */
    public native Boolean m15154a(Void... voidArr);

    @Override // android.os.AsyncTask
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public native void onPostExecute(Boolean bool);

    public AsyncTaskC5067g0(MsaIdInterface msaIdInterface, InterfaceC5071i0 interfaceC5071i0) {
        this.f14881b = msaIdInterface;
        this.f14880a = interfaceC5071i0;
    }

    @Override // android.os.AsyncTask
    public /* bridge */ /* synthetic */ Boolean doInBackground(Void[] voidArr) {
        NBSRunnableInstrumentation.preRunMethod(this);
        Boolean boolM15154a = m15154a(voidArr);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return boolM15154a;
    }
}
