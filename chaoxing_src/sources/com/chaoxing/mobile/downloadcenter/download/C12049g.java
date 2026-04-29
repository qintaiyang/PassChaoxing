package com.chaoxing.mobile.downloadcenter.download;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.URLUtil;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.core.C6759c;
import com.chaoxing.mobile.webapp.C22888d;
import com.fanzhou.util.C26099e;
import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import org.greenrobot.eventbus.EventBus;
import p516dh.C32591b;
import p878q9.C39258a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.downloadcenter.download.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C12049g {

    /* renamed from: d */
    public static final String f41455d = "DownloadTaskManager";

    /* renamed from: e */
    public static C12049g f41456e;

    /* renamed from: f */
    public static int f41457f;

    /* renamed from: g */
    public static C12045c f41458g;

    /* renamed from: a */
    public Context f41459a;

    /* renamed from: b */
    public HashMap<DownloadTask, AsyncTaskC12048f> f41460b = new HashMap<>();

    /* renamed from: c */
    public HashMap<DownloadTask, CopyOnWriteArraySet<InterfaceC12047e>> f41461c = new HashMap<>();

    /* renamed from: f */
    public static boolean m46430f(String filePath) {
        File file = new File(filePath);
        if (file.exists()) {
            return file.delete();
        }
        return false;
    }

    /* renamed from: n */
    public static synchronized C12049g m46431n(Context context) {
        try {
            if (f41456e == null) {
                f41456e = new C12049g(context);
            }
            if (f41458g == null) {
                f41458g = new C12045c(context.getApplicationContext(), "download.db");
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f41456e;
    }

    /* renamed from: a */
    public void m46432a(DownloadTask task) {
        if (task != null) {
            m46444o(task).clear();
        }
    }

    /* renamed from: c */
    public void m46434c(Context context, String id2) throws InterruptedException {
        File file;
        DownloadTask downloadTaskM46413f0 = f41458g.m46413f0(id2);
        if (downloadTaskM46413f0 != null) {
            AsyncTaskC12048f asyncTaskC12048f = this.f41460b.get(downloadTaskM46413f0);
            if (asyncTaskC12048f != null) {
                asyncTaskC12048f.pauseDownload();
            }
            if (downloadTaskM46413f0.getCateId() == 0) {
                file = new File(C12046d.m46429d(context).getDirectory(), downloadTaskM46413f0.getId());
                File file2 = new File(downloadTaskM46413f0.getFilePath() + File.separator + downloadTaskM46413f0.getId() + ".zip");
                if (file2.exists()) {
                    C26099e.m106604b(file2);
                }
            } else if (downloadTaskM46413f0.getCateId() == 1) {
                file = new File(C12046d.m46427b(context).getDirectory(), downloadTaskM46413f0.getId());
                File file3 = new File(C12046d.m46426a(context).getDirectory(), downloadTaskM46413f0.getId() + ".zip");
                if (file3.exists()) {
                    C26099e.m106604b(file3);
                }
            } else {
                file = null;
            }
            if (file != null && file.exists()) {
                C26099e.m106604b(file);
            }
            m46435d(downloadTaskM46413f0);
        }
    }

    /* renamed from: e */
    public void m46436e(DownloadTask downloadTask) {
        m46430f(downloadTask.getFilePath() + File.separator + downloadTask.getFileName());
    }

    /* renamed from: g */
    public boolean m46437g(DownloadTask downloadTask) {
        return this.f41460b.containsKey(downloadTask);
    }

    /* renamed from: h */
    public List<DownloadTask> m46438h() {
        return f41458g.m46411D();
    }

    /* renamed from: i */
    public void m46439i() {
        f41458g.m46425v();
    }

    /* renamed from: j */
    public List<DownloadTask> m46440j() {
        return f41458g.m46419l0();
    }

    /* renamed from: k */
    public List<DownloadTask> m46441k() {
        return f41458g.m46420m0();
    }

    /* renamed from: m */
    public List<DownloadTask> m46443m() {
        return f41458g.m46417i0();
    }

    /* renamed from: o */
    public CopyOnWriteArraySet<InterfaceC12047e> m46444o(DownloadTask downloadTask) {
        CopyOnWriteArraySet<InterfaceC12047e> copyOnWriteArraySet = this.f41461c.get(downloadTask);
        return copyOnWriteArraySet != null ? copyOnWriteArraySet : new CopyOnWriteArraySet<>();
    }

    /* renamed from: p */
    public List<DownloadTask> m46445p(String parentID) {
        return f41458g.m46412c0(parentID);
    }

    /* renamed from: q */
    public void m46446q(DownloadTask downloadTask) {
        f41458g.m46418j(downloadTask);
    }

    /* renamed from: r */
    public boolean m46447r(String url) {
        DownloadTask downloadTaskM46423p = f41458g.m46423p(url);
        if (downloadTaskM46423p == null || downloadTaskM46423p.getDownloadState() != DownloadState.FINISHED) {
            return false;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(downloadTaskM46423p.getFilePath());
        sb2.append(File.separator);
        sb2.append(downloadTaskM46423p.getFileName());
        return new File(sb2.toString()).exists();
    }

    /* renamed from: s */
    public void m46448s(DownloadTask downloadTask) {
        if (this.f41460b.containsKey(downloadTask)) {
            this.f41460b.get(downloadTask).pauseDownload();
        }
    }

    /* renamed from: t */
    public DownloadTask m46449t(String url) {
        return f41458g.m46423p(url);
    }

    /* renamed from: u */
    public DownloadTask m46450u(String id2) {
        return f41458g.m46413f0(id2);
    }

    /* renamed from: v */
    public void m46451v(DownloadTask downloadTask, InterfaceC12047e listener) {
        if (this.f41461c.get(downloadTask) == null) {
            CopyOnWriteArraySet<InterfaceC12047e> copyOnWriteArraySet = new CopyOnWriteArraySet<>();
            copyOnWriteArraySet.add(listener);
            this.f41461c.put(downloadTask, copyOnWriteArraySet);
        } else {
            this.f41461c.get(downloadTask).add(listener);
            C6335d.m22919d().mo22905d(f41455d, downloadTask.getFileName() + " addListener ");
        }
    }

    /* renamed from: w */
    public void m46452w(DownloadTask downloadTask) {
        this.f41461c.remove(downloadTask);
    }

    @Deprecated
    /* renamed from: y */
    public void m46454y(DownloadTask downloadTask) {
        this.f41460b.get(downloadTask).stopDownload();
        this.f41460b.remove(downloadTask);
    }

    /* renamed from: z */
    public void m46455z(DownloadTask downloadTask) {
        f41458g.m46422o0(downloadTask);
    }

    public C12049g(Context context) {
        this.f41459a = context.getApplicationContext();
    }

    /* renamed from: b */
    public void m46433b(DownloadTask downloadTask) {
        if (!TextUtils.isEmpty(downloadTask.getId())) {
            if (downloadTask.getFilePath() == null || downloadTask.getFilePath().trim().length() == 0) {
                downloadTask.setFilePath(C39258a.m159707i(this.f41459a, "download", new String[0]).getDirectory().getAbsolutePath());
            }
            if (downloadTask.getFileName() != null && downloadTask.getFileName().trim().length() != 0) {
                if (downloadTask.getUrl() != null && (URLUtil.isHttpUrl(downloadTask.getUrl()) || URLUtil.isHttpsUrl(downloadTask.getUrl()))) {
                    if (f41457f > 0 && this.f41460b.size() > f41457f) {
                        if (downloadTask.equals(m46449t(downloadTask.getUrl()))) {
                            downloadTask.setDownloadState(DownloadState.INITIALIZE);
                            m46455z(downloadTask);
                            return;
                        }
                        return;
                    }
                    if (this.f41461c.get(downloadTask) == null) {
                        this.f41461c.put(downloadTask, new CopyOnWriteArraySet<>());
                    }
                    DownloadTask downloadTaskM46450u = m46450u(downloadTask.getId());
                    if (downloadTaskM46450u == null || !downloadTask.equals(downloadTaskM46450u)) {
                        m46446q(downloadTask);
                    }
                    downloadTask.setDownloadState(DownloadState.INITIALIZE);
                    m46455z(downloadTask);
                    AsyncTaskC12048f asyncTaskC12048f = new AsyncTaskC12048f(this, downloadTask);
                    this.f41460b.put(downloadTask, asyncTaskC12048f);
                    asyncTaskC12048f.startDownload();
                    return;
                }
                C6335d.m22919d().mo22911w(f41455d, "invalid http url: " + downloadTask.getUrl());
                throw new IllegalArgumentException("invalid http url");
            }
            C6335d.m22919d().mo22911w(f41455d, "file name is invalid. file name : " + downloadTask.getFileName());
            throw new IllegalArgumentException("file name is invalid");
        }
        throw new IllegalArgumentException("task id is null");
    }

    /* renamed from: d */
    public void m46435d(DownloadTask downloadTask) throws InterruptedException {
        if (downloadTask.getDownloadState() != DownloadState.FINISHED) {
            Iterator<InterfaceC12047e> it = m46444o(downloadTask).iterator();
            while (it.hasNext()) {
                it.next().mo735c(downloadTask.getId());
            }
            m46444o(downloadTask).clear();
            AsyncTaskC12048f asyncTaskC12048f = this.f41460b.get(downloadTask);
            if (asyncTaskC12048f != null) {
                asyncTaskC12048f.pauseDownload();
            }
        }
        this.f41460b.remove(downloadTask);
        Iterator<Map.Entry<DownloadTask, AsyncTaskC12048f>> it2 = this.f41460b.entrySet().iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            DownloadTask key = it2.next().getKey();
            if (key.getId().equals(downloadTask.getId())) {
                this.f41460b.remove(key);
                break;
            }
        }
        this.f41461c.remove(downloadTask);
        if (downloadTask.getCateId() == 0) {
            C32591b.m132518l(C6759c.m24570a()).m132522j(downloadTask.getId());
            EventBus.getDefault().post(new C22888d(downloadTask.getId()));
        } else {
            C32591b.m132518l(C6759c.m24570a()).m132522j(downloadTask.getEnclosure());
            EventBus.getDefault().post(new C22888d(downloadTask.getEnclosure()));
        }
        f41458g.m46415h(downloadTask);
    }

    /* renamed from: l */
    public final long m46442l(File file) {
        long length;
        if (file.isFile()) {
            return file.length();
        }
        File[] fileArrListFiles = file.listFiles();
        long j11 = 0;
        if (fileArrListFiles != null) {
            for (int i11 = 0; i11 < fileArrListFiles.length; i11++) {
                if (fileArrListFiles[i11].isDirectory()) {
                    length = m46442l(fileArrListFiles[i11]);
                } else {
                    length = fileArrListFiles[i11].length();
                }
                j11 += length;
            }
        }
        return j11;
    }

    /* renamed from: x */
    public void m46453x(DownloadTask downloadTask) {
        if (!TextUtils.isEmpty(downloadTask.getId())) {
            if (downloadTask.getFilePath() == null || downloadTask.getFilePath().trim().length() == 0) {
                downloadTask.setFilePath(C39258a.m159707i(this.f41459a, "download", new String[0]).getDirectory().getAbsolutePath());
            }
            if (downloadTask.getFileName() != null && downloadTask.getFileName().trim().length() != 0) {
                if (downloadTask.getUrl() != null && (URLUtil.isHttpUrl(downloadTask.getUrl()) || URLUtil.isHttpsUrl(downloadTask.getUrl()))) {
                    if (this.f41460b.containsKey(downloadTask)) {
                        C6335d.m22919d().mo22911w(f41455d, "task existed");
                        return;
                    }
                    if (f41457f > 0 && this.f41460b.size() > f41457f) {
                        if (!downloadTask.equals(m46449t(downloadTask.getUrl()))) {
                            m46446q(downloadTask);
                            return;
                        }
                        return;
                    }
                    if (this.f41461c.get(downloadTask) == null) {
                        this.f41461c.put(downloadTask, new CopyOnWriteArraySet<>());
                    }
                    DownloadTask downloadTaskM46450u = m46450u(downloadTask.getId());
                    if (downloadTaskM46450u == null || !downloadTask.equals(downloadTaskM46450u)) {
                        m46446q(downloadTask);
                    }
                    downloadTask.setDownloadState(DownloadState.INITIALIZE);
                    m46455z(downloadTask);
                    AsyncTaskC12048f asyncTaskC12048f = new AsyncTaskC12048f(this, downloadTask);
                    this.f41460b.put(downloadTask, asyncTaskC12048f);
                    asyncTaskC12048f.startDownload();
                    return;
                }
                C6335d.m22919d().mo22911w(f41455d, "invalid http url: " + downloadTask.getUrl());
                throw new IllegalArgumentException("invalid http url");
            }
            C6335d.m22919d().mo22911w(f41455d, "file name is invalid. file name : " + downloadTask.getFileName());
            throw new IllegalArgumentException("file name is invalid");
        }
        throw new IllegalArgumentException("task id is null");
    }
}
