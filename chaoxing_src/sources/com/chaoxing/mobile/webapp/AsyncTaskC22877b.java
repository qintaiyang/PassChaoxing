package com.chaoxing.mobile.webapp;

import android.os.AsyncTask;
import com.chaoxing.core.C6759c;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.downloadcenter.download.C12049g;
import com.chaoxing.mobile.downloadcenter.download.DownloadTask;
import com.chaoxing.mobile.downloadspecial.bean.ChapterItem;
import com.chaoxing.mobile.downloadspecial.bean.ChildrenBean;
import com.fanzhou.util.C26107m;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.webapp.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class AsyncTaskC22877b extends AsyncTask<String, Void, Integer> {
    public static final int RESULT_ERROR = 0;
    public static final int RESULT_NEED = 1;
    public static final int RESULT_NOT_NEED = 2;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
    private a onGetSubjectChapterListener;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.b$a */
    public interface a {
        void onResult(int status);

        void onStart();
    }

    private void clearNoDownloadUrlData(List<ChildrenBean> allList, List<ChildrenBean> list) {
        for (int i11 = 0; i11 < list.size(); i11++) {
            ChildrenBean childrenBean = list.get(i11);
            if (childrenBean != null) {
                List<ChildrenBean> children = childrenBean.getChildren();
                if (children != null && !children.isEmpty()) {
                    clearNoDownloadUrlData(allList, children);
                }
                if (!C26117w.m106867s(childrenBean.getDownUrl()) && childrenBean.getLayer() > 1) {
                    allList.add(childrenBean);
                }
            }
        }
    }

    @Override // android.os.AsyncTask
    public /* bridge */ /* synthetic */ Integer doInBackground(String[] strings) {
        NBSRunnableInstrumentation.preRunMethod(this);
        Integer numDoInBackground2 = doInBackground2(strings);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return numDoInBackground2;
    }

    /* renamed from: doInBackground, reason: avoid collision after fix types in other method */
    public Integer doInBackground2(String... strings) {
        NBSRunnableInstrumentation.preRunMethod(this);
        if (strings == null || strings.length != 1 || C26117w.m106867s(strings[0])) {
            NBSRunnableInstrumentation.sufRunMethod(this);
            return 0;
        }
        String str = strings[0];
        String strM106675h = C26107m.m106675h(C21883s.m87213q2(str));
        if (C26117w.m106867s(strM106675h)) {
            NBSRunnableInstrumentation.sufRunMethod(this);
            return 0;
        }
        ChapterItem chapterItem = (ChapterItem) C41243d.m166798a().m107935r(strM106675h, ChapterItem.class);
        if (chapterItem == null || chapterItem.getData() == null || chapterItem.getData().getList() == null || chapterItem.getData().getList().isEmpty()) {
            NBSRunnableInstrumentation.sufRunMethod(this);
            return 0;
        }
        if (chapterItem.getResult() != 1) {
            NBSRunnableInstrumentation.sufRunMethod(this);
            return 0;
        }
        List<DownloadTask> listM46445p = C12049g.m46431n(C6759c.m24570a()).m46445p(str);
        if (listM46445p == null || listM46445p.isEmpty()) {
            NBSRunnableInstrumentation.sufRunMethod(this);
            return 0;
        }
        ArrayList<ChildrenBean> list = chapterItem.getData().getList();
        ArrayList arrayList = new ArrayList();
        clearNoDownloadUrlData(arrayList, list);
        Integer numValueOf = Integer.valueOf(checkIsAllDownload(arrayList, listM46445p));
        NBSRunnableInstrumentation.sufRunMethod(this);
        return numValueOf;
    }

    @Override // android.os.AsyncTask
    public void onPostExecute(Integer aBoolean) {
        super.onPostExecute((AsyncTaskC22877b) aBoolean);
        a aVar = this.onGetSubjectChapterListener;
        if (aVar != null) {
            aVar.onResult(aBoolean.intValue());
        }
    }

    public void setOnGetSubjectChapterListener(a onGetSubjectChapterListener) {
        this.onGetSubjectChapterListener = onGetSubjectChapterListener;
    }

    private int checkIsAllDownload(List<ChildrenBean> list, List<DownloadTask> specialChapier) {
        if (list.size() != specialChapier.size()) {
            return 1;
        }
        Iterator<ChildrenBean> it = list.iterator();
        while (it.hasNext()) {
            int id2 = it.next().getId();
            Iterator<DownloadTask> it2 = specialChapier.iterator();
            while (it2.hasNext()) {
                if (C26117w.m106852d(it2.next().getId(), id2 + "")) {
                    break;
                }
            }
            return 1;
        }
        return 2;
    }

    @Override // android.os.AsyncTask
    public void onPreExecute() {
        super.onPreExecute();
        a aVar = this.onGetSubjectChapterListener;
        if (aVar != null) {
            aVar.onStart();
        }
    }
}
