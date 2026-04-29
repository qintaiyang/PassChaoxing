package p740le;

import android.content.Context;
import com.chaoxing.mobile.app.AppInfo;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.model.Account;
import com.fanzhou.task.InterfaceC26057a;
import com.fanzhou.task.MyAsyncTask;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.List;
import me.C37736a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: le.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C37438c extends MyAsyncTask<Integer, AppInfo, List<AppInfo>> {

    /* renamed from: l */
    public static final String f138163l = "c";

    /* renamed from: h */
    public Context f138164h;

    /* renamed from: i */
    public C37736a f138165i;

    /* renamed from: j */
    public InterfaceC26057a f138166j;

    /* renamed from: k */
    public boolean f138167k = false;

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: p */
    public void mo888p() {
        InterfaceC26057a interfaceC26057a = this.f138166j;
        if (interfaceC26057a != null) {
            interfaceC26057a.onPreExecute();
        }
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: t */
    public void mo890t(InterfaceC26057a asyncTaskListener) {
        this.f138166j = asyncTaskListener;
    }

    /* renamed from: x */
    public void m153778x(C37736a appDao) {
        this.f138165i = appDao;
    }

    /* renamed from: y */
    public void m153779y(boolean isDesc) {
        this.f138167k = isDesc;
    }

    public C37438c(Context context) {
        this.f138164h = context;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: e */
    public /* bridge */ /* synthetic */ List<AppInfo> mo886e(Integer[] params) {
        NBSRunnableInstrumentation.preRunMethod(this);
        List<AppInfo> listM153775u = m153775u(params);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return listM153775u;
    }

    /* renamed from: u */
    public List<AppInfo> m153775u(Integer... params) {
        NBSRunnableInstrumentation.preRunMethod(this);
        if (params != null && params.length != 0) {
            int[] iArr = new int[params.length];
            for (int i11 = 0; i11 < params.length; i11++) {
                Integer num = params[i11];
                num.intValue();
                iArr[i11] = num.intValue();
            }
            Account accountM97969F = AccountManager.m97946E().m97969F();
            List<AppInfo> listM155218m = this.f138165i.m155218m(accountM97969F.getUid(), accountM97969F.getFid(), this.f138167k);
            if (listM155218m != null && !listM155218m.isEmpty()) {
                for (AppInfo appInfo : listM155218m) {
                    if (m106460k()) {
                        break;
                    }
                    m106464s(appInfo);
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM155218m;
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
        return null;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public void mo887o(List<AppInfo> apps) {
        super.mo887o(apps);
        InterfaceC26057a interfaceC26057a = this.f138166j;
        if (interfaceC26057a != null) {
            interfaceC26057a.onPostExecute(apps);
        }
        this.f138164h = null;
        this.f138166j = null;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public void mo889q(AppInfo... values) {
        if (!m106460k()) {
            AppInfo appInfo = values[0];
            InterfaceC26057a interfaceC26057a = this.f138166j;
            if (interfaceC26057a != null) {
                interfaceC26057a.onUpdateProgress(appInfo);
            }
        }
    }
}
