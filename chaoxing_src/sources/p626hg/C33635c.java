package p626hg;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import android.view.View;
import bw.C3030c;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.rss.NPChannelInfo;
import com.chaoxing.mobile.rss.RssChannelInfo;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.image.loader.C25836a;
import com.fanzhou.image.loader.LoadingException;
import com.fanzhou.task.InterfaceC26057a;
import com.fanzhou.task.MyAsyncTask;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p1126yl.C41651g;
import p1126yl.C41654j;
import p1126yl.C41663s;
import p1135yv.InterfaceC41779f;
import p1161zl.C41951d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: hg.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C33635c extends MyAsyncTask<String, RssChannelInfo, List<RssChannelInfo>> {

    /* renamed from: n */
    public static final String f128499n = "c";

    /* renamed from: o */
    public static final int f128500o = 0;

    /* renamed from: p */
    public static final int f128501p = 1;

    /* renamed from: q */
    public static final int f128502q = 2;

    /* renamed from: r */
    public static final int f128503r = 3;

    /* renamed from: h */
    public InterfaceC26057a f128504h;

    /* renamed from: i */
    public C41663s f128505i;

    /* renamed from: j */
    public Context f128506j;

    /* renamed from: k */
    public C41951d f128507k;

    /* renamed from: l */
    public C25836a f128508l = C25836a.m105597h();

    /* renamed from: m */
    public Handler f128509m;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: hg.c$a */
    public class a implements InterfaceC41779f {

        /* renamed from: a */
        public final /* synthetic */ String f128510a;

        public a(final String val$path) {
            this.f128510a = val$path;
        }

        @Override // p1135yv.InterfaceC41779f
        public void onComplete(String imageUri, View view, Bitmap loadedImage) {
            if (loadedImage != null) {
                C26119y.m106935m0(loadedImage, this.f128510a);
                if (C33635c.this.f128509m != null) {
                    C33635c.this.f128509m.obtainMessage(0).sendToTarget();
                }
            }
        }

        @Override // p1135yv.InterfaceC41779f
        public void onCancelled(String imageUri, View view) {
        }

        @Override // p1135yv.InterfaceC41779f
        public void onStarted(String imageUri, View view) {
        }

        @Override // p1135yv.InterfaceC41779f
        public void onFailed(String imageUri, View view, LoadingException loadingException) {
        }
    }

    /* renamed from: D */
    public void m135993D(C41951d collectionsDao) {
        this.f128507k = collectionsDao;
    }

    /* renamed from: E */
    public void m135994E(Handler loadHandler) {
        this.f128509m = loadHandler;
    }

    /* renamed from: y */
    public C41951d m135998y() {
        return this.f128507k;
    }

    /* renamed from: z */
    public Handler m135999z() {
        return this.f128509m;
    }

    public C33635c(Context context, InterfaceC26057a asyncTaskListener) {
        this.f128506j = context;
        this.f128504h = asyncTaskListener;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: A, reason: merged with bridge method [inline-methods] */
    public void mo887o(List<RssChannelInfo> result) {
        super.mo887o(result);
        this.f128504h.onPostExecute(result);
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: B, reason: merged with bridge method [inline-methods] */
    public void mo889q(RssChannelInfo... values) {
        super.mo889q(values);
        this.f128504h.onUpdateProgress(values[0]);
    }

    /* renamed from: C */
    public void m135992C(String schoolId, String username, RssChannelInfo channelInfo) {
        if (m135998y() != null) {
            if (m135998y().m169881q(channelInfo.getUuid(), schoolId, username) != null) {
                channelInfo.setAddState(2);
            } else {
                channelInfo.setAddState(0);
            }
        }
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: e */
    public /* bridge */ /* synthetic */ List<RssChannelInfo> mo886e(String[] params) {
        NBSRunnableInstrumentation.preRunMethod(this);
        List<RssChannelInfo> listM135996w = m135996w(params);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return listM135996w;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: p */
    public void mo888p() {
        super.mo888p();
        this.f128504h.onPreExecute();
    }

    /* renamed from: v */
    public final void m135995v(List<NPChannelInfo> npChannelList, List<RssChannelInfo> rssChannelList) {
        Iterator<NPChannelInfo> it = npChannelList.iterator();
        while (it.hasNext()) {
            rssChannelList.add(C41651g.m168663b(it.next()));
        }
    }

    /* renamed from: w */
    public List<RssChannelInfo> m135996w(String... params) {
        NBSRunnableInstrumentation.preRunMethod(this);
        Handler handler = this.f128509m;
        if (handler != null) {
            handler.obtainMessage(2).sendToTarget();
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        C41663s c41663sM168706j = C41654j.m168706j(params[0], arrayList2);
        this.f128505i = c41663sM168706j;
        if (c41663sM168706j == null) {
            C6335d.m22919d().mo22909i(f128499n, "has no data");
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }
        m135995v(arrayList2, arrayList);
        if (arrayList.size() > 0) {
            for (RssChannelInfo rssChannelInfo : arrayList) {
                m135992C(AccountManager.m97946E().m97969F().getFid(), AccountManager.m97946E().m97969F().getUid(), rssChannelInfo);
                m106464s(rssChannelInfo);
            }
        }
        Handler handler2 = this.f128509m;
        if (handler2 != null) {
            handler2.obtainMessage(1, this.f128505i).sendToTarget();
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
        return arrayList;
    }

    /* renamed from: x */
    public void m135997x(RssChannelInfo channelInfo) {
        if (channelInfo.getImgUrl() != null && !channelInfo.getImgUrl().equals("") && channelInfo.getUuid() != null && !channelInfo.getUuid().equals("")) {
            String strM4694c = C3030c.m4694c(channelInfo.getImgUrl());
            if (!C26117w.m106865q(strM4694c) && !new File(strM4694c).exists()) {
                this.f128508l.m105607l(channelInfo.getImgUrl(), new a(strM4694c));
            }
        }
    }
}
