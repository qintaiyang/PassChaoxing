package com.chaoxing.mobile.webapp;

import android.content.Context;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.webapp.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23280m {

    /* renamed from: b */
    public static List<C23281n> f85850b = new ArrayList();

    /* renamed from: c */
    public static Queue<C23281n> f85851c = new LinkedList();

    /* renamed from: a */
    public Context f85852a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.m$b */
    public class b extends C23279l {
        public b() {
        }

        @Override // com.chaoxing.mobile.webapp.C23279l, com.chaoxing.mobile.webapp.InterfaceC23282o
        /* renamed from: c */
        public void mo92011c(String id2, int statu, String result) {
            synchronized (C23280m.class) {
                C23280m.f85850b.remove(C23280m.m93253l(C23280m.f85850b, id2));
                C23280m.this.m93263s();
            }
            super.mo92011c(id2, statu, result);
        }

        @Override // com.chaoxing.mobile.webapp.C23279l, com.chaoxing.mobile.webapp.InterfaceC23282o
        /* renamed from: d */
        public void mo92012d(String id2, int status) {
            synchronized (C23280m.class) {
                try {
                    C23281n c23281nM93253l = C23280m.m93253l(C23280m.f85850b, id2);
                    if (c23281nM93253l != null) {
                        C23280m.f85850b.remove(c23281nM93253l);
                        C23280m.this.m93263s();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            super.mo92012d(id2, status);
        }

        @Override // com.chaoxing.mobile.webapp.C23279l, com.chaoxing.mobile.webapp.InterfaceC23282o
        /* renamed from: e */
        public void mo92013e(String id2, Throwable error, int status) {
            synchronized (C23280m.class) {
                C23280m.f85850b.remove(C23280m.m93253l(C23280m.f85850b, id2));
                C23280m.this.m93263s();
            }
            super.mo92013e(id2, error, -1);
        }
    }

    /* renamed from: s */
    public synchronized void m93263s() {
        C23281n c23281nPoll = f85851c.poll();
        if (c23281nPoll != null) {
            f85850b.add(c23281nPoll);
            c23281nPoll.m106456f(new Void[0]);
        }
    }

    /* renamed from: c */
    public static synchronized void m93246c(String taskId, InterfaceC23282o listener) {
        try {
            C23281n c23281nM93253l = m93253l(f85850b, taskId);
            if (c23281nM93253l == null) {
                c23281nM93253l = m93253l(f85851c, taskId);
            }
            if (c23281nM93253l != null) {
                c23281nM93253l.m93271v(listener);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: f */
    public static synchronized void m93247f(String taskId) {
        C23281n c23281nM93253l = m93253l(f85850b, taskId);
        if (c23281nM93253l != null) {
            c23281nM93253l.mo93270m();
            c23281nM93253l.m93275z().mo92012d(taskId, -2);
            c23281nM93253l.m93267C();
            f85850b.remove(c23281nM93253l);
            return;
        }
        C23281n c23281nM93253l2 = m93253l(f85851c, taskId);
        if (c23281nM93253l2 != null) {
            c23281nM93253l2.mo93270m();
            c23281nM93253l2.m93275z().mo92012d(taskId, -2);
            c23281nM93253l2.m93267C();
            f85851c.remove(c23281nM93253l2);
        }
    }

    /* renamed from: g */
    public static synchronized void m93248g(String taskId) {
        C23281n c23281nM93253l = m93253l(f85850b, taskId);
        if (c23281nM93253l != null) {
            c23281nM93253l.mo93270m();
            c23281nM93253l.m93275z().mo92012d(taskId, -2);
            c23281nM93253l.m93267C();
            f85850b.remove(c23281nM93253l);
            return;
        }
        C23281n c23281nM93253l2 = m93253l(f85851c, taskId);
        if (c23281nM93253l2 != null) {
            c23281nM93253l2.mo93270m();
            c23281nM93253l2.m93275z().mo92012d(taskId, -2);
            c23281nM93253l2.m93267C();
            f85851c.remove(c23281nM93253l2);
        }
    }

    /* renamed from: h */
    public static synchronized int m93249h() {
        return f85850b.size();
    }

    /* renamed from: i */
    public static synchronized int m93250i() {
        return f85851c.size();
    }

    /* renamed from: k */
    public static C23281n m93252k(String taskId) {
        C23281n c23281nM93253l = m93253l(f85850b, taskId);
        return c23281nM93253l == null ? m93253l(f85851c, taskId) : c23281nM93253l;
    }

    /* renamed from: m */
    public static synchronized boolean m93254m(String taskId) {
        return m93257p(f85851c, taskId);
    }

    /* renamed from: n */
    public static synchronized boolean m93255n(String taskId) {
        return m93257p(f85850b, taskId);
    }

    /* renamed from: o */
    public static boolean m93256o(String taskId) {
        return m93257p(f85851c, taskId) || m93257p(f85850b, taskId);
    }

    /* renamed from: p */
    public static synchronized boolean m93257p(Collection<C23281n> tasks, String taskId) {
        return m93253l(tasks, taskId) != null;
    }

    /* renamed from: r */
    public static synchronized void m93258r(String taskId, InterfaceC23282o listener) {
        try {
            C23281n c23281nM93253l = m93253l(f85850b, taskId);
            if (c23281nM93253l == null) {
                c23281nM93253l = m93253l(f85851c, taskId);
            }
            if (c23281nM93253l != null) {
                c23281nM93253l.m93268D(listener);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: t */
    public static synchronized void m93259t() {
        if (f85851c.isEmpty() && f85850b.isEmpty()) {
            return;
        }
        for (C23281n c23281n : f85851c) {
            if (c23281n != null) {
                c23281n.m93275z().mo92012d(c23281n.m93274y(), -2);
            }
        }
        f85851c.clear();
        if (!f85850b.isEmpty()) {
            for (C23281n c23281n2 : f85850b) {
                if (c23281n2 != null) {
                    c23281n2.mo93270m();
                }
            }
        }
        f85850b.clear();
    }

    /* renamed from: d */
    public final void m93260d(C23281n task) {
        f85851c.offer(task);
        m93263s();
    }

    /* renamed from: e */
    public void m93261e(String taskId, String url, Map<String, String> textEntry, Map<String, File> fileEntry, Map<String, String> heads, int flag, InterfaceC23282o... listener) throws Throwable {
        synchronized (C23280m.class) {
            try {
                try {
                    C23281n c23281nM93262q = m93262q(taskId, url, textEntry, fileEntry, heads, flag, listener);
                    if (m93256o(taskId)) {
                        return;
                    }
                    m93260d(c23281nM93262q);
                } catch (Throwable th2) {
                    th = th2;
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                throw th;
            }
        }
    }

    /* renamed from: q */
    public C23281n m93262q(String taskId, String url, Map<String, String> textEntry, Map<String, File> fileEntry, Map<String, String> heads, int flag, InterfaceC23282o... listener) {
        C23281n c23281n = new C23281n(taskId, url, textEntry, fileEntry, heads, flag);
        b bVar = new b();
        if (listener != null) {
            for (InterfaceC23282o interfaceC23282o : listener) {
                bVar.m93241f(interfaceC23282o);
            }
        }
        c23281n.m93271v(bVar);
        return c23281n;
    }

    public C23280m(Context context) {
        this.f85852a = context;
    }

    /* renamed from: j */
    public static int m93251j() {
        return m93250i() + m93249h();
    }

    /* renamed from: l */
    public static C23281n m93253l(Collection<C23281n> tasks, String taskId) {
        for (C23281n c23281n : tasks) {
            if (c23281n.m93274y().equals(taskId)) {
                return c23281n;
            }
        }
        return null;
    }
}
