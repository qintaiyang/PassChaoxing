package com.chaoxing.bookshelf;

import android.content.Context;
import android.os.AsyncTask;
import com.chaoxing.dao.InterfaceC6834g;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.bookshelf.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AsyncTaskC6662o extends AsyncTask {
    private Context mContext;
    private InterfaceC6834g mShelfDao;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
    private a syncListener;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.bookshelf.o$a */
    public interface a {
        /* renamed from: a */
        void mo23859a();
    }

    public AsyncTaskC6662o(Context context, InterfaceC6834g shelfDao) {
        this.mContext = context.getApplicationContext();
        this.mShelfDao = shelfDao;
    }

    @Override // android.os.AsyncTask
    public void onPostExecute(Object o11) {
        a aVar = this.syncListener;
        if (aVar != null) {
            aVar.mo23859a();
        }
    }

    public void setSyncListener(a syncListener) {
        this.syncListener = syncListener;
    }

    @Override // android.os.AsyncTask
    public Object doInBackground(Object[] objects) throws Throwable {
        NBSRunnableInstrumentation.preRunMethod(this);
        C6661n.m24289c().m24296i(this.mContext);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return null;
    }
}
