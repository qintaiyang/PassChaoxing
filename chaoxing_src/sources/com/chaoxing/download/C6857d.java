package com.chaoxing.download;

import android.content.Context;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.download.entity.DownloadFileInfo;
import java.net.MalformedURLException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import org.apache.http.Header;
import org.apache.http.client.HttpClient;
import p012ab.C0120c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.download.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C6857d {

    /* renamed from: b */
    public static final int f21466b = 100;

    /* renamed from: c */
    public static final int f21467c = 5;

    /* renamed from: d */
    public static List<C6858e> f21468d = new ArrayList();

    /* renamed from: e */
    public static Queue<C6858e> f21469e = new LinkedList();

    /* renamed from: a */
    public Context f21470a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.download.d$b */
    public class b extends C6856c {
        public b() {
        }

        @Override // com.chaoxing.download.C6856c, com.chaoxing.download.InterfaceC6842a
        /* renamed from: b */
        public void mo23738b(String id2) {
            synchronized (C6857d.class) {
                try {
                    C6858e c6858eM25091k = C6857d.m25091k(C6857d.f21468d, id2);
                    if (c6858eM25091k != null) {
                        C6857d.f21468d.remove(c6858eM25091k);
                        C6857d.this.m25105u();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            super.mo23738b(id2);
        }

        @Override // com.chaoxing.download.C6856c, com.chaoxing.download.InterfaceC6842a
        /* renamed from: d */
        public void mo23739d(String id2) {
            synchronized (C6857d.class) {
                C6857d.f21468d.remove(C6857d.m25091k(C6857d.f21468d, id2));
                C6857d.this.m25105u();
            }
            super.mo23739d(id2);
        }

        @Override // com.chaoxing.download.C6856c, com.chaoxing.download.InterfaceC6842a
        /* renamed from: j */
        public void mo23745j(String id2, Throwable error) {
            synchronized (C6857d.class) {
                C6857d.f21468d.remove(C6857d.m25091k(C6857d.f21468d, id2));
                C6857d.this.m25105u();
            }
            super.mo23745j(id2, error);
        }
    }

    /* renamed from: f */
    public void m25103f(String taskId, String url, String path, InterfaceC6842a... listener) {
        m25102e(taskId, url, path, null, null, listener);
    }

    /* renamed from: u */
    public synchronized void m25105u() {
        C6858e c6858ePoll = f21469e.poll();
        if (c6858ePoll != null) {
            f21468d.add(c6858ePoll);
            c6858ePoll.m25027f(new Void[0]);
        }
    }

    /* renamed from: c */
    public static synchronized void m25086c(String taskId, InterfaceC6842a listener) {
        try {
            C6858e c6858eM25091k = m25091k(f21468d, taskId);
            if (c6858eM25091k == null) {
                c6858eM25091k = m25091k(f21469e, taskId);
            }
            if (c6858eM25091k != null) {
                c6858eM25091k.m25121s(listener);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: g */
    public static synchronized void m25087g(String taskId) {
        C6858e c6858eM25091k = m25091k(f21468d, taskId);
        if (c6858eM25091k != null) {
            c6858eM25091k.mo25033l();
            c6858eM25091k.m25108C().mo23738b(taskId);
            c6858eM25091k.m25115J();
            f21468d.remove(c6858eM25091k);
            return;
        }
        C6858e c6858eM25091k2 = m25091k(f21469e, taskId);
        if (c6858eM25091k2 != null) {
            c6858eM25091k2.mo25033l();
            c6858eM25091k2.m25108C().mo23738b(taskId);
            c6858eM25091k2.m25115J();
            f21469e.remove(c6858eM25091k2);
        }
    }

    /* renamed from: h */
    public static synchronized void m25088h(String taskId) {
        C6858e c6858eM25091k = m25091k(f21468d, taskId);
        if (c6858eM25091k != null) {
            c6858eM25091k.mo25033l();
            c6858eM25091k.m25108C().mo23738b(taskId);
            c6858eM25091k.m25115J();
            f21468d.remove(c6858eM25091k);
            return;
        }
        C6858e c6858eM25091k2 = m25091k(f21469e, taskId);
        if (c6858eM25091k2 != null) {
            c6858eM25091k2.mo25033l();
            c6858eM25091k2.m25108C().mo23738b(taskId);
            c6858eM25091k2.m25115J();
            f21469e.remove(c6858eM25091k2);
        }
    }

    /* renamed from: j */
    public static C6858e m25090j(String taskId) {
        C6858e c6858eM25091k = m25091k(f21468d, taskId);
        return c6858eM25091k == null ? m25091k(f21469e, taskId) : c6858eM25091k;
    }

    /* renamed from: l */
    public static synchronized int m25092l() {
        return f21468d.size();
    }

    /* renamed from: m */
    public static synchronized int m25093m() {
        return f21469e.size();
    }

    /* renamed from: o */
    public static synchronized boolean m25095o(String taskId) {
        return m25098r(f21469e, taskId);
    }

    /* renamed from: p */
    public static synchronized boolean m25096p(String taskId) {
        return m25098r(f21468d, taskId);
    }

    /* renamed from: q */
    public static boolean m25097q(String taskId) {
        return m25098r(f21469e, taskId) || m25098r(f21468d, taskId);
    }

    /* renamed from: r */
    public static synchronized boolean m25098r(Collection<C6858e> tasks, String taskId) {
        return m25091k(tasks, taskId) != null;
    }

    /* renamed from: t */
    public static synchronized void m25099t(String taskId, InterfaceC6842a listener) {
        try {
            C6858e c6858eM25091k = m25091k(f21468d, taskId);
            if (c6858eM25091k == null) {
                c6858eM25091k = m25091k(f21469e, taskId);
            }
            if (c6858eM25091k != null) {
                c6858eM25091k.m25116K(listener);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: v */
    public static synchronized void m25100v() {
        if (f21469e.isEmpty() && f21468d.isEmpty()) {
            return;
        }
        for (C6858e c6858e : f21469e) {
            if (c6858e != null) {
                c6858e.m25108C().mo23738b(c6858e.m25107B());
            }
        }
        f21469e.clear();
        if (!f21468d.isEmpty()) {
            for (C6858e c6858e2 : f21468d) {
                if (c6858e2 != null) {
                    c6858e2.mo25033l();
                }
            }
        }
        f21468d.clear();
    }

    /* renamed from: d */
    public final void m25101d(C6858e task) {
        f21469e.offer(task);
        if (m25092l() < 5) {
            m25105u();
        } else {
            task.m25108C().mo23741f(task.m25107B());
        }
    }

    /* renamed from: s */
    public C6858e m25104s(String taskId, String url, String path, InterfaceC6842a... listener) throws MalformedURLException {
        C6858e c6858e = new C6858e(this.f21470a, taskId, url, path);
        b bVar = new b();
        if (listener != null) {
            for (InterfaceC6842a interfaceC6842a : listener) {
                bVar.m25081a(interfaceC6842a);
            }
        }
        c6858e.m25121s(bVar);
        return c6858e;
    }

    public C6857d(Context context) {
        this.f21470a = context;
    }

    /* renamed from: i */
    public static DownloadFileInfo m25089i(Context context, String id2) {
        return C0120c.m598f(context.getApplicationContext()).m602d(id2);
    }

    /* renamed from: k */
    public static C6858e m25091k(Collection<C6858e> tasks, String taskId) {
        for (C6858e c6858e : tasks) {
            if (c6858e.m25107B().equals(taskId)) {
                return c6858e;
            }
        }
        return null;
    }

    /* renamed from: n */
    public static int m25094n() {
        return m25093m() + m25092l();
    }

    /* renamed from: e */
    public void m25102e(String taskId, String url, String path, HttpClient httpClient, Header[] header, InterfaceC6842a... listener) {
        if (m25094n() >= 100) {
            C6518a.m23606k(this.f21470a, "任务列表已满").m23623s();
            return;
        }
        try {
            synchronized (C6857d.class) {
                try {
                    C6858e c6858eM25104s = m25104s(taskId, url, path, listener);
                    if (httpClient != null) {
                        c6858eM25104s.m25117L(httpClient);
                    }
                    if (header != null) {
                        c6858eM25104s.m25120O(header);
                    }
                    if (m25097q(taskId)) {
                        return;
                    }
                    C0120c c0120cM598f = C0120c.m598f(this.f21470a.getApplicationContext());
                    DownloadFileInfo downloadFileInfo = new DownloadFileInfo();
                    downloadFileInfo.setId(taskId);
                    downloadFileInfo.setUrl(url);
                    c0120cM598f.m606i(downloadFileInfo);
                    m25101d(c6858eM25104s);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (MalformedURLException e11) {
            e11.printStackTrace();
        }
    }
}
