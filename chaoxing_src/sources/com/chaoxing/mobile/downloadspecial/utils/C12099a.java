package com.chaoxing.mobile.downloadspecial.utils;

import android.content.Context;
import com.android.common.utils.VersionUtil;
import com.chaoxing.dao.SqliteShelfDao;
import com.chaoxing.document.Book;
import com.chaoxing.mobile.downloadcenter.download.C12049g;
import com.chaoxing.mobile.downloadcenter.download.DownloadState;
import com.chaoxing.mobile.downloadcenter.download.DownloadTask;
import com.chaoxing.mobile.util.C22775j0;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import sa.C40040e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.downloadspecial.utils.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C12099a {

    /* renamed from: a */
    public static final String f41724a = "moveDownloadToBookShelf";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.downloadspecial.utils.a$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Context val$context;

        public a(final Context val$context) {
            this.val$context = val$context;
        }

        @Override // java.lang.Runnable
        public void run() {
            Book bookM162768v;
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                Context applicationContext = this.val$context.getApplicationContext();
                SqliteShelfDao sqliteShelfDao = new SqliteShelfDao(applicationContext);
                List<DownloadTask> listM46438h = C12049g.m46431n(applicationContext).m46438h();
                if (listM46438h != null && !listM46438h.isEmpty()) {
                    Collections.reverse(listM46438h);
                    List<DownloadTask> listM46719b = C12099a.this.m46719b(listM46438h);
                    if (listM46719b.isEmpty()) {
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    }
                    for (DownloadTask downloadTask : listM46719b) {
                        String content = downloadTask.getContent();
                        if (!C26117w.m106867s(content) && (bookM162768v = C40040e.m162768v(content)) != null) {
                            if (downloadTask.getCateId() == 0) {
                                bookM162768v.book_source = 12;
                                if (downloadTask.getDownloadState() != DownloadState.FINISHED) {
                                }
                            } else {
                                bookM162768v.book_source = 13;
                            }
                            bookM162768v.completed = 1;
                            if (!sqliteShelfDao.isExist(bookM162768v.ssid)) {
                                sqliteShelfDao.insert(bookM162768v);
                            }
                        }
                    }
                    C22775j0.m91371j(applicationContext, C12099a.f41724a, VersionUtil.getAppVersionName(applicationContext));
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: e */
    public static C12099a m46717e() {
        return new C12099a();
    }

    /* renamed from: b */
    public final List<DownloadTask> m46719b(List<DownloadTask> tasks) {
        ArrayList arrayList = new ArrayList();
        int i11 = 0;
        while (i11 < tasks.size()) {
            DownloadTask downloadTask = tasks.get(i11);
            if (downloadTask.getCateId() == 1) {
                Iterator it = arrayList.iterator();
                boolean z11 = false;
                while (it.hasNext()) {
                    if (((DownloadTask) it.next()).getEnclosure().equals(downloadTask.getEnclosure())) {
                        z11 = true;
                    }
                }
                if (z11) {
                    Iterator it2 = arrayList.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            DownloadTask downloadTask2 = (DownloadTask) it2.next();
                            if (downloadTask.getEnclosure().equals(downloadTask2.getEnclosure())) {
                                downloadTask2.setSum(downloadTask2.getSum() + 1);
                                if (downloadTask.getDownloadState() == DownloadState.FINISHED) {
                                    downloadTask2.setCount(downloadTask2.getCount() + 1);
                                }
                                downloadTask2.setTotalSize(downloadTask2.getTotalSize() + downloadTask.getFinishedSize());
                                tasks.remove(downloadTask);
                                i11--;
                            }
                        }
                    }
                } else {
                    downloadTask.setSum(1);
                    if (downloadTask.getDownloadState() == DownloadState.FINISHED) {
                        downloadTask.setCount(1);
                    }
                    arrayList.add(downloadTask);
                }
            }
            i11++;
        }
        return tasks;
    }

    /* renamed from: c */
    public void m46720c(Context context) {
        new Thread(new a(context)).start();
    }

    /* renamed from: d */
    public boolean m46721d(Context context) {
        return C26117w.m106867s(C22775j0.m91367f(context, f41724a, ""));
    }

    /* renamed from: f */
    public static void m46718f(Context context) {
        C12049g c12049gM46431n = C12049g.m46431n(context);
        for (DownloadTask downloadTask : c12049gM46431n.m46438h()) {
            if (downloadTask.getDownloadState() == DownloadState.DOWNLOADING || downloadTask.getDownloadState() == DownloadState.INITIALIZE) {
                downloadTask.setDownloadState(DownloadState.PAUSE);
                c12049gM46431n.m46455z(downloadTask);
            }
        }
    }
}
