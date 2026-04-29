package p587fw;

import android.content.Context;
import android.text.TextUtils;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.statistics.dao.StatisticInfo;
import com.fanzhou.task.InterfaceC26057a;
import com.fanzhou.task.MyAsyncTask;
import com.fanzhou.util.C26107m;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import ge.InterfaceC33338a;
import p1100xv.C41488a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: fw.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C33170b extends MyAsyncTask<StatisticInfo, String, StatisticInfo> {

    /* renamed from: h */
    public InterfaceC26057a f127519h;

    /* renamed from: i */
    public Context f127520i;

    /* renamed from: v */
    public InterfaceC26057a m134773v() {
        return this.f127519h;
    }

    /* renamed from: x */
    public void m134775x(InterfaceC26057a listener) {
        this.f127519h = listener;
    }

    public C33170b(Context context) {
        this.f127520i = context;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: e */
    public /* bridge */ /* synthetic */ StatisticInfo mo886e(StatisticInfo[] params) {
        NBSRunnableInstrumentation.preRunMethod(this);
        StatisticInfo statisticInfoM134772u = m134772u(params);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return statisticInfoM134772u;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00eb  */
    /* renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public StatisticInfo m134772u(StatisticInfo... params) {
        String strM106676i;
        NBSRunnableInstrumentation.preRunMethod(this);
        StatisticInfo statisticInfo = params[0];
        if (statisticInfo != null && !TextUtils.isEmpty(statisticInfo.getUrl())) {
            C33169a.m134766c(this.f127520i);
            String uid = AccountManager.m97946E().m97969F().getUid();
            String fid = AccountManager.m97946E().m97969F().getFid();
            if (!TextUtils.isEmpty(statisticInfo.getUsername()) && !statisticInfo.getUsername().equalsIgnoreCase("guest")) {
                if (!TextUtils.isEmpty(uid) && uid.equals(statisticInfo.getUsername()) && fid.equals(statisticInfo.getSchoolId())) {
                    if (statisticInfo.getMethod().equals("GET")) {
                        strM106676i = C26107m.m106675h(statisticInfo.getUrl());
                    } else if (statisticInfo.getMethod().equals("POST")) {
                        strM106676i = C26107m.m106676i(statisticInfo.getUrl(), C41488a.m167906f(InterfaceC33338a.f127875a + statisticInfo.getParams()));
                    }
                    if (strM106676i != null) {
                    }
                }
            } else {
                if (statisticInfo.getMethod().equals("GET")) {
                    strM106676i = C26107m.m106675h(statisticInfo.getUrl());
                } else if (statisticInfo.getMethod().equals("POST")) {
                    strM106676i = C26107m.m106676i(statisticInfo.getUrl(), C41488a.m167906f("https://chaoxing.com" + statisticInfo.getParams()));
                } else {
                    strM106676i = null;
                }
                if (strM106676i != null) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return statisticInfo;
                }
            }
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
        return null;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public void mo887o(StatisticInfo result) {
        super.mo887o(result);
        InterfaceC26057a interfaceC26057a = this.f127519h;
        if (interfaceC26057a != null) {
            interfaceC26057a.onPostExecute(result);
        }
    }
}
