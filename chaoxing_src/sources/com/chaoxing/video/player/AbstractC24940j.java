package com.chaoxing.video.player;

import android.os.Handler;
import android.os.Message;
import com.chaoxing.video.database.SSVideoPlayListBean;
import com.chaoxing.video.document.VideoSeriesInfo;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.List;
import p694jt.C35200b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.video.player.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public abstract class AbstractC24940j {

    /* renamed from: f */
    public static final int f95010f = 0;

    /* renamed from: a */
    public b f95011a;

    /* renamed from: b */
    public c f95012b;

    /* renamed from: c */
    public VideoSeriesInfo f95013c;

    /* renamed from: d */
    public boolean f95014d = true;

    /* renamed from: e */
    public Handler f95015e = new a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.video.player.j$a */
    public class a extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            Object obj;
            NBSRunnableInstrumentation.preRunMethod(this);
            if (msg.what == 0 && (obj = msg.obj) != null && AbstractC24940j.this.f95011a != null) {
                List<SSVideoPlayListBean> list = (List) obj;
                if (list.size() > 0) {
                    AbstractC24940j abstractC24940j = AbstractC24940j.this;
                    abstractC24940j.f95011a.mo101838A2(list, abstractC24940j.f95013c, msg.arg1, msg.arg2);
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.video.player.j$b */
    public interface b {
        /* renamed from: A2 */
        void mo101838A2(List<SSVideoPlayListBean> playList, VideoSeriesInfo videoSeriesInfo, int totalPages, int nowPage);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.video.player.j$c */
    public class c extends Thread {
        private boolean stop = false;
        private String url;

        public c(String url) {
            this.url = url;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            ArrayList arrayList = new ArrayList();
            C35200b c35200bMo102069d = AbstractC24940j.this.mo102069d(this.url, arrayList);
            if (this.stop) {
                return;
            }
            AbstractC24940j.this.f95015e.obtainMessage(0, c35200bMo102069d.m139992d(), c35200bMo102069d.m139990b(), arrayList).sendToTarget();
        }
    }

    /* renamed from: d */
    public abstract C35200b mo102069d(String url, List<SSVideoPlayListBean> playList);

    /* renamed from: g */
    public abstract String mo102070g(int page);

    /* renamed from: a */
    public b m102126a() {
        return this.f95011a;
    }

    /* renamed from: b */
    public VideoSeriesInfo m102127b() {
        return this.f95013c;
    }

    /* renamed from: c */
    public boolean m102128c() {
        return this.f95014d;
    }

    /* renamed from: h */
    public void m102131h(boolean canDownload) {
        this.f95014d = canDownload;
    }

    /* renamed from: i */
    public void m102132i(b loadPlayListListener) {
        this.f95011a = loadPlayListListener;
    }

    /* renamed from: j */
    public void m102133j(VideoSeriesInfo videoSeries) {
        this.f95013c = videoSeries;
    }

    /* renamed from: k */
    public void m102134k() {
        c cVar = this.f95012b;
        if (cVar != null) {
            cVar.stop = true;
        }
    }

    /* renamed from: e */
    public void m102129e(int page) {
        m102130f(mo102070g(page));
    }

    /* renamed from: f */
    public void m102130f(String url) {
        m102134k();
        c cVar = new c(url);
        this.f95012b = cVar;
        cVar.start();
    }
}
