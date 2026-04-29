package p740le;

import android.content.Context;
import com.chaoxing.mobile.app.AppInfo;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.model.Account;
import com.fanzhou.task.InterfaceC26057a;
import com.fanzhou.task.MyAsyncTask;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import me.C37736a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: le.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C37436a extends MyAsyncTask<AppInfo, Void, Void> {

    /* renamed from: h */
    public Context f138157h;

    /* renamed from: i */
    public InterfaceC26057a f138158i;

    /* renamed from: j */
    public C37736a f138159j;

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: t */
    public void mo890t(InterfaceC26057a asyncTaskListener) {
        this.f138158i = asyncTaskListener;
    }

    public C37436a(Context context, C37736a appDao) {
        this.f138157h = context;
        this.f138159j = appDao;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: e */
    public /* bridge */ /* synthetic */ Void mo886e(AppInfo[] params) {
        NBSRunnableInstrumentation.preRunMethod(this);
        Void voidM153770u = m153770u(params);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return voidM153770u;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: p */
    public void mo888p() {
        super.mo888p();
    }

    /* renamed from: u */
    public Void m153770u(AppInfo... params) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AppInfo appInfo = params[0];
        if (appInfo == null) {
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }
        Account accountM97969F = AccountManager.m97946E().m97969F();
        appInfo.setOwner(accountM97969F.getUid());
        appInfo.setUnitId(accountM97969F.getFid());
        if (!this.f138159j.m155222r(appInfo.getAid(), accountM97969F.getUid(), accountM97969F.getFid())) {
            this.f138159j.m155221q(appInfo);
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
        return null;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public void mo887o(Void result) {
        super.mo887o(result);
        InterfaceC26057a interfaceC26057a = this.f138158i;
        if (interfaceC26057a != null) {
            interfaceC26057a.onPostExecute(result);
        }
        this.f138157h = null;
        this.f138158i = null;
    }
}
