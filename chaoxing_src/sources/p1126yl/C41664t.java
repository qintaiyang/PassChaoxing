package p1126yl;

import android.content.Context;
import com.chaoxing.mobile.rss.RssChannelItemInfo;
import com.chaoxing.mobile.rss.RssSiteInfo;
import com.fanzhou.task.InterfaceC26057a;
import com.fanzhou.task.MyAsyncTask;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import ie.C33960f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p1161zl.C41954g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: yl.t */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C41664t extends MyAsyncTask<String, RssChannelItemInfo, Void> {

    /* renamed from: h */
    public Context f151230h;

    /* renamed from: i */
    public InterfaceC26057a f151231i;

    /* renamed from: j */
    public boolean f151232j;

    /* renamed from: k */
    public C41954g f151233k;

    /* renamed from: l */
    public C41663s f151234l;

    /* renamed from: m */
    public int f151235m;

    /* renamed from: n */
    public int f151236n;

    /* renamed from: o */
    public boolean f151237o;

    public C41664t(Context context) {
        this(context, false);
    }

    public C41664t(Context context, boolean more) {
        this.f151235m = 1;
        this.f151236n = 20;
        this.f151230h = context;
        this.f151232j = more;
    }

    /* renamed from: w */
    private boolean m168790w() {
        List<RssSiteInfo> listM169920h;
        C41954g c41954g = this.f151233k;
        if (c41954g == null) {
            return false;
        }
        int iM169919f = c41954g.m169919f();
        if (this.f151234l == null) {
            int i11 = this.f151236n;
            int i12 = iM169919f % i11;
            int i13 = iM169919f / i11;
            if (i12 != 0) {
                i13++;
            }
            C41663s c41663s = new C41663s();
            this.f151234l = c41663s;
            c41663s.m168789j(i13);
        }
        if (this.f151232j) {
            listM169920h = this.f151233k.m169920h(this.f151235m - 1, this.f151236n);
        } else {
            C41954g c41954g2 = this.f151233k;
            int i14 = this.f151235m;
            int i15 = this.f151236n;
            if (i14 * i15 <= iM169919f) {
                iM169919f = i14 * i15;
            }
            listM169920h = c41954g2.m169922j(iM169919f);
        }
        if (listM169920h == null) {
            return false;
        }
        Iterator<RssSiteInfo> it = listM169920h.iterator();
        while (it.hasNext()) {
            m106464s(C41651g.m168673l(it.next()));
        }
        return true;
    }

    /* renamed from: A */
    public void m168791A(C41954g siteDao) {
        this.f151233k = siteDao;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: p */
    public void mo888p() {
        InterfaceC26057a interfaceC26057a = this.f151231i;
        if (interfaceC26057a != null) {
            interfaceC26057a.onPreExecute();
        }
        this.f151237o = C33960f.m137136l(this.f151230h);
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: t */
    public void mo890t(InterfaceC26057a asyncTaskListener) {
        this.f151231i = asyncTaskListener;
    }

    /* renamed from: u */
    public final boolean m168792u(String url) {
        ArrayList<RssChannelItemInfo> arrayList = new ArrayList();
        C41663s c41663sM168715s = C41654j.m168715s(url, arrayList);
        if (c41663sM168715s.m168780a() > 0) {
            this.f151234l = c41663sM168715s;
        }
        if (arrayList.size() == 0) {
            return false;
        }
        for (RssChannelItemInfo rssChannelItemInfo : arrayList) {
            if (this.f151233k != null) {
                this.f151233k.m169926n(C41651g.m168665d(rssChannelItemInfo));
            }
        }
        arrayList.clear();
        return true;
    }

    /* renamed from: z */
    public void m168796z(int nowPage) {
        this.f151235m = nowPage;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: e */
    public /* bridge */ /* synthetic */ Void mo886e(String[] params) {
        NBSRunnableInstrumentation.preRunMethod(this);
        Void voidM168793v = m168793v(params);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return voidM168793v;
    }

    /* renamed from: v */
    public Void m168793v(String... params) {
        NBSRunnableInstrumentation.preRunMethod(this);
        String str = params[0];
        if (this.f151237o && this.f151232j) {
            m168792u(str);
            m168790w();
        } else {
            m168790w();
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
        return null;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: x, reason: merged with bridge method [inline-methods] */
    public void mo887o(Void result) {
        super.mo887o(result);
        InterfaceC26057a interfaceC26057a = this.f151231i;
        if (interfaceC26057a != null) {
            interfaceC26057a.onPostExecute(this.f151234l);
        }
        this.f151231i = null;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public void mo889q(RssChannelItemInfo... values) {
        InterfaceC26057a interfaceC26057a;
        if (!m106460k() && (interfaceC26057a = this.f151231i) != null) {
            interfaceC26057a.onUpdateProgress(values[0]);
        }
    }
}
