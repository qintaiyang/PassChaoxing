package com.chaoxing.mobile.downloadspecial;

import com.chaoxing.mobile.downloadspecial.bean.ChapterItem;
import com.chaoxing.mobile.downloadspecial.bean.ChildrenBean;
import com.fanzhou.task.MyAsyncTask;
import com.fanzhou.util.C26107m;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.downloadspecial.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C12080d extends MyAsyncTask<Void, String, ChapterItem> {

    /* renamed from: j */
    public static final int f41618j = 1;

    /* renamed from: h */
    public String f41619h;

    /* renamed from: i */
    public a f41620i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.downloadspecial.d$a */
    public interface a {
        /* renamed from: a */
        void mo46615a(ArrayList<ChildrenBean> lists, String msg);

        void error(String msg);

        void start();
    }

    /* renamed from: w */
    public void m46614w(a getChapterListListener) {
        this.f41620i = getChapterListListener;
    }

    public C12080d(String url) {
        this.f41619h = url;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: e */
    public /* bridge */ /* synthetic */ ChapterItem mo886e(Void[] params) {
        NBSRunnableInstrumentation.preRunMethod(this);
        ChapterItem chapterItemM46612u = m46612u(params);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return chapterItemM46612u;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: p */
    public void mo888p() {
        super.mo888p();
        a aVar = this.f41620i;
        if (aVar != null) {
            aVar.start();
        }
    }

    /* renamed from: u */
    public ChapterItem m46612u(Void... params) {
        NBSRunnableInstrumentation.preRunMethod(this);
        if (C26117w.m106867s(this.f41619h)) {
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }
        String strM106675h = C26107m.m106675h(this.f41619h);
        if (C26117w.m106867s(strM106675h)) {
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }
        ChapterItem chapterItem = (ChapterItem) C41243d.m166798a().m107935r(strM106675h, ChapterItem.class);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return chapterItem;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public void mo887o(ChapterItem chapterItem) {
        super.mo887o(chapterItem);
        if (chapterItem != null) {
            if (chapterItem.getResult() == 1) {
                a aVar = this.f41620i;
                if (aVar != null) {
                    aVar.mo46615a(chapterItem.getData().getList(), chapterItem.getMsg());
                    return;
                }
                return;
            }
            a aVar2 = this.f41620i;
            if (aVar2 != null) {
                aVar2.error(chapterItem.getErrorMsg());
                return;
            }
            return;
        }
        a aVar3 = this.f41620i;
        if (aVar3 != null) {
            aVar3.error("获取章节列表失败!!!");
        }
    }
}
