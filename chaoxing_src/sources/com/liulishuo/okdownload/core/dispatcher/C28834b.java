package com.liulishuo.okdownload.core.dispatcher;

import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.liulishuo.okdownload.C28854g;
import com.liulishuo.okdownload.C28856i;
import com.liulishuo.okdownload.StatusUtil;
import com.liulishuo.okdownload.core.AbstractC28827a;
import com.liulishuo.okdownload.core.C28829c;
import com.liulishuo.okdownload.core.cause.EndCause;
import com.liulishuo.okdownload.core.download.C28839e;
import com.networkbench.agent.impl.NBSSpanMetricUnit;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import java.io.File;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import p559ez.InterfaceC32924i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.liulishuo.okdownload.core.dispatcher.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28834b {

    /* renamed from: j */
    public static final String f108502j = "DownloadDispatcher";

    /* renamed from: a */
    @SuppressFBWarnings(justification = "Not so urgency", value = {"IS"})
    public int f108503a;

    /* renamed from: b */
    public final List<C28839e> f108504b;

    /* renamed from: c */
    public final List<C28839e> f108505c;

    /* renamed from: d */
    public final List<C28839e> f108506d;

    /* renamed from: e */
    public final List<C28839e> f108507e;

    /* renamed from: f */
    public final AtomicInteger f108508f;

    /* renamed from: g */
    @Nullable
    public volatile ExecutorService f108509g;

    /* renamed from: h */
    public final AtomicInteger f108510h;

    /* renamed from: i */
    @SuppressFBWarnings(justification = "Not so urgency", value = {"IS"})
    public InterfaceC32924i f108511i;

    public C28834b() {
        this(new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList());
    }

    /* renamed from: A */
    public final synchronized void m115126A() {
        try {
            if (this.f108510h.get() > 0) {
                return;
            }
            if (m115127B() >= this.f108503a) {
                return;
            }
            if (this.f108504b.isEmpty()) {
                return;
            }
            Iterator<C28839e> it = this.f108504b.iterator();
            while (it.hasNext()) {
                C28839e next = it.next();
                it.remove();
                C28854g c28854g = next.task;
                if (m115153x(c28854g)) {
                    C28856i.m115325l().m115327b().m115116a().taskEnd(c28854g, EndCause.FILE_BUSY, null);
                } else {
                    this.f108505c.add(next);
                    m115146q().execute(next);
                    if (m115127B() >= this.f108503a) {
                        return;
                    }
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: e */
    public final synchronized void m115134e(AbstractC28827a[] abstractC28827aArr) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        C28829c.m115075i(f108502j, "start cancel bunch task manually: " + abstractC28827aArr.length);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        try {
            for (AbstractC28827a abstractC28827a : abstractC28827aArr) {
                m115142m(abstractC28827a, arrayList, arrayList2);
            }
        } finally {
            m115147r(arrayList, arrayList2);
            C28829c.m115075i(f108502j, "finish cancel bunch task manually: " + abstractC28827aArr.length + " consume " + (SystemClock.uptimeMillis() - jUptimeMillis) + NBSSpanMetricUnit.Millisecond);
        }
    }

    /* renamed from: f */
    public synchronized boolean m115135f(AbstractC28827a abstractC28827a) {
        ArrayList arrayList;
        ArrayList arrayList2;
        C28829c.m115075i(f108502j, "cancel manually: " + abstractC28827a.mo115043c());
        arrayList = new ArrayList();
        arrayList2 = new ArrayList();
        try {
            m115142m(abstractC28827a, arrayList, arrayList2);
            m115147r(arrayList, arrayList2);
        } catch (Throwable th2) {
            m115147r(arrayList, arrayList2);
            throw th2;
        }
        return arrayList.size() > 0 || arrayList2.size() > 0;
    }

    /* renamed from: i */
    public final synchronized void m115138i(C28854g c28854g) {
        try {
            C28839e c28839eCreate = C28839e.create(c28854g, true, this.f108511i);
            if (m115127B() < this.f108503a) {
                this.f108505c.add(c28839eCreate);
                m115146q().execute(c28839eCreate);
            } else {
                this.f108504b.add(c28839eCreate);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: j */
    public final synchronized void m115139j(C28854g c28854g) {
        C28829c.m115075i(f108502j, "enqueueLocked for single task: " + c28854g);
        if (m115148s(c28854g)) {
            return;
        }
        if (m115150u(c28854g)) {
            return;
        }
        int size = this.f108504b.size();
        m115138i(c28854g);
        if (size != this.f108504b.size()) {
            Collections.sort(this.f108504b);
        }
    }

    /* renamed from: k */
    public final synchronized void m115140k(C28854g[] c28854gArr) {
        try {
            long jUptimeMillis = SystemClock.uptimeMillis();
            C28829c.m115075i(f108502j, "start enqueueLocked for bunch task: " + c28854gArr.length);
            ArrayList<C28854g> arrayList = new ArrayList();
            Collections.addAll(arrayList, c28854gArr);
            if (arrayList.size() > 1) {
                Collections.sort(arrayList);
            }
            int size = this.f108504b.size();
            try {
                C28856i.m115325l().m115331f().m115211f();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                for (C28854g c28854g : arrayList) {
                    if (!m115149t(c28854g, arrayList2) && !m115151v(c28854g, arrayList3, arrayList4)) {
                        m115138i(c28854g);
                    }
                }
                C28856i.m115325l().m115327b().m115117b(arrayList2, arrayList3, arrayList4);
            } catch (UnknownHostException e11) {
                C28856i.m115325l().m115327b().m115119d(new ArrayList(arrayList), e11);
            }
            if (size != this.f108504b.size()) {
                Collections.sort(this.f108504b);
            }
            C28829c.m115075i(f108502j, "end enqueueLocked for bunch task: " + c28854gArr.length + " consume " + (SystemClock.uptimeMillis() - jUptimeMillis) + NBSSpanMetricUnit.Millisecond);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: m */
    public final synchronized void m115142m(@NonNull AbstractC28827a abstractC28827a, @NonNull List<C28839e> list, @NonNull List<C28839e> list2) {
        try {
            Iterator<C28839e> it = this.f108504b.iterator();
            while (it.hasNext()) {
                C28839e next = it.next();
                C28854g c28854g = next.task;
                if (c28854g != abstractC28827a && c28854g.mo115043c() != abstractC28827a.mo115043c()) {
                }
                if (!next.isCanceled() && !next.isFinishing()) {
                    it.remove();
                    list.add(next);
                    return;
                }
                return;
            }
            for (C28839e c28839e : this.f108505c) {
                C28854g c28854g2 = c28839e.task;
                if (c28854g2 == abstractC28827a || c28854g2.mo115043c() == abstractC28827a.mo115043c()) {
                    list.add(c28839e);
                    list2.add(c28839e);
                    return;
                }
            }
            for (C28839e c28839e2 : this.f108506d) {
                C28854g c28854g3 = c28839e2.task;
                if (c28854g3 == abstractC28827a || c28854g3.mo115043c() == abstractC28827a.mo115043c()) {
                    list.add(c28839e2);
                    list2.add(c28839e2);
                    return;
                }
            }
        } finally {
        }
    }

    @Nullable
    /* renamed from: n */
    public synchronized C28854g m115143n(C28854g c28854g) {
        C28829c.m115075i(f108502j, "findSameTask: " + c28854g.mo115043c());
        for (C28839e c28839e : this.f108504b) {
            if (!c28839e.isCanceled() && c28839e.equalsTask(c28854g)) {
                return c28839e.task;
            }
        }
        for (C28839e c28839e2 : this.f108505c) {
            if (!c28839e2.isCanceled() && c28839e2.equalsTask(c28854g)) {
                return c28839e2.task;
            }
        }
        for (C28839e c28839e3 : this.f108506d) {
            if (!c28839e3.isCanceled() && c28839e3.equalsTask(c28854g)) {
                return c28839e3.task;
            }
        }
        return null;
    }

    /* renamed from: o */
    public synchronized void m115144o(C28839e c28839e) {
        try {
            boolean z11 = c28839e.asyncExecuted;
            if (!(this.f108507e.contains(c28839e) ? this.f108507e : z11 ? this.f108505c : this.f108506d).remove(c28839e)) {
                throw new AssertionError("Call wasn't in-flight!");
            }
            if (z11 && c28839e.isCanceled()) {
                this.f108508f.decrementAndGet();
            }
            if (z11) {
                m115126A();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: p */
    public synchronized void m115145p(C28839e c28839e) {
        C28829c.m115075i(f108502j, "flying canceled: " + c28839e.task.mo115043c());
        if (c28839e.asyncExecuted) {
            this.f108508f.incrementAndGet();
        }
    }

    /* renamed from: q */
    public synchronized ExecutorService m115146q() {
        try {
            if (this.f108509g == null) {
                this.f108509g = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), C28829c.m115065E("OkDownload Download", false));
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f108509g;
    }

    /* renamed from: r */
    public final synchronized void m115147r(@NonNull List<C28839e> list, @NonNull List<C28839e> list2) {
        try {
            C28829c.m115075i(f108502j, "handle cancel calls, cancel calls: " + list2.size());
            if (!list2.isEmpty()) {
                for (C28839e c28839e : list2) {
                    if (!c28839e.cancel()) {
                        list.remove(c28839e);
                    }
                }
            }
            C28829c.m115075i(f108502j, "handle cancel calls, callback cancel event: " + list.size());
            if (!list.isEmpty()) {
                if (list.size() <= 1) {
                    C28856i.m115325l().m115327b().m115116a().taskEnd(list.get(0).task, EndCause.CANCELED, null);
                } else {
                    ArrayList arrayList = new ArrayList();
                    Iterator<C28839e> it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(it.next().task);
                    }
                    C28856i.m115325l().m115327b().m115118c(arrayList);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: s */
    public boolean m115148s(@NonNull C28854g c28854g) {
        return m115149t(c28854g, null);
    }

    /* renamed from: u */
    public final boolean m115150u(@NonNull C28854g c28854g) {
        return m115151v(c28854g, null, null);
    }

    /* renamed from: x */
    public synchronized boolean m115153x(@NonNull C28854g c28854g) {
        C28854g c28854g2;
        File fileM115298t;
        C28854g c28854g3;
        File fileM115298t2;
        C28829c.m115075i(f108502j, "is file conflict after run: " + c28854g.mo115043c());
        File fileM115298t3 = c28854g.m115298t();
        if (fileM115298t3 == null) {
            return false;
        }
        for (C28839e c28839e : this.f108506d) {
            if (!c28839e.isCanceled() && (c28854g3 = c28839e.task) != c28854g && (fileM115298t2 = c28854g3.m115298t()) != null && fileM115298t3.equals(fileM115298t2)) {
                return true;
            }
        }
        for (C28839e c28839e2 : this.f108505c) {
            if (!c28839e2.isCanceled() && (c28854g2 = c28839e2.task) != c28854g && (fileM115298t = c28854g2.m115298t()) != null && fileM115298t3.equals(fileM115298t)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: y */
    public synchronized boolean m115154y(C28854g c28854g) {
        C28829c.m115075i(f108502j, "isPending: " + c28854g.mo115043c());
        for (C28839e c28839e : this.f108504b) {
            if (!c28839e.isCanceled() && c28839e.equalsTask(c28854g)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: z */
    public synchronized boolean m115155z(C28854g c28854g) {
        C28829c.m115075i(f108502j, "isRunning: " + c28854g.mo115043c());
        for (C28839e c28839e : this.f108506d) {
            if (!c28839e.isCanceled() && c28839e.equalsTask(c28854g)) {
                return true;
            }
        }
        for (C28839e c28839e2 : this.f108505c) {
            if (!c28839e2.isCanceled() && c28839e2.equalsTask(c28854g)) {
                return true;
            }
        }
        return false;
    }

    public C28834b(List<C28839e> list, List<C28839e> list2, List<C28839e> list3, List<C28839e> list4) {
        this.f108503a = 5;
        this.f108508f = new AtomicInteger();
        this.f108510h = new AtomicInteger();
        this.f108504b = list;
        this.f108505c = list2;
        this.f108506d = list3;
        this.f108507e = list4;
    }

    /* renamed from: B */
    public final int m115127B() {
        return this.f108505c.size() - this.f108508f.get();
    }

    /* renamed from: C */
    public void m115128C(@NonNull InterfaceC32924i interfaceC32924i) {
        this.f108511i = interfaceC32924i;
    }

    /* renamed from: a */
    public void m115130a(AbstractC28827a[] abstractC28827aArr) {
        this.f108510h.incrementAndGet();
        m115134e(abstractC28827aArr);
        this.f108510h.decrementAndGet();
        m115126A();
    }

    /* renamed from: b */
    public boolean m115131b(int i11) {
        this.f108510h.incrementAndGet();
        boolean zM115135f = m115135f(C28854g.m115261W(i11));
        this.f108510h.decrementAndGet();
        m115126A();
        return zM115135f;
    }

    /* renamed from: c */
    public boolean m115132c(AbstractC28827a abstractC28827a) {
        this.f108510h.incrementAndGet();
        boolean zM115135f = m115135f(abstractC28827a);
        this.f108510h.decrementAndGet();
        m115126A();
        return zM115135f;
    }

    /* renamed from: d */
    public void m115133d() {
        this.f108510h.incrementAndGet();
        ArrayList arrayList = new ArrayList();
        Iterator<C28839e> it = this.f108504b.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().task);
        }
        Iterator<C28839e> it2 = this.f108505c.iterator();
        while (it2.hasNext()) {
            arrayList.add(it2.next().task);
        }
        Iterator<C28839e> it3 = this.f108506d.iterator();
        while (it3.hasNext()) {
            arrayList.add(it3.next().task);
        }
        if (!arrayList.isEmpty()) {
            m115134e((AbstractC28827a[]) arrayList.toArray(new C28854g[arrayList.size()]));
        }
        this.f108510h.decrementAndGet();
    }

    /* renamed from: g */
    public void m115136g(C28854g c28854g) {
        this.f108510h.incrementAndGet();
        m115139j(c28854g);
        this.f108510h.decrementAndGet();
    }

    /* renamed from: h */
    public void m115137h(C28854g[] c28854gArr) {
        this.f108510h.incrementAndGet();
        m115140k(c28854gArr);
        this.f108510h.decrementAndGet();
    }

    /* renamed from: l */
    public void m115141l(C28854g c28854g) {
        C28829c.m115075i(f108502j, "execute: " + c28854g);
        synchronized (this) {
            try {
                if (m115148s(c28854g)) {
                    return;
                }
                if (m115150u(c28854g)) {
                    return;
                }
                C28839e c28839eCreate = C28839e.create(c28854g, false, this.f108511i);
                this.f108506d.add(c28839eCreate);
                m115129E(c28839eCreate);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: v */
    public final boolean m115151v(@NonNull C28854g c28854g, @Nullable Collection<C28854g> collection, @Nullable Collection<C28854g> collection2) {
        return m115152w(c28854g, this.f108504b, collection, collection2) || m115152w(c28854g, this.f108505c, collection, collection2) || m115152w(c28854g, this.f108506d, collection, collection2);
    }

    /* renamed from: D */
    public static void m115125D(int i11) {
        C28834b c28834bM115330e = C28856i.m115325l().m115330e();
        if (c28834bM115330e.getClass() == C28834b.class) {
            c28834bM115330e.f108503a = Math.max(1, i11);
            return;
        }
        throw new IllegalStateException("The current dispatcher is " + c28834bM115330e + " not DownloadDispatcher exactly!");
    }

    /* renamed from: E */
    public void m115129E(C28839e c28839e) {
        c28839e.run();
    }

    /* renamed from: t */
    public boolean m115149t(@NonNull C28854g c28854g, @Nullable Collection<C28854g> collection) {
        if (!c28854g.m115279T() || !StatusUtil.m114981f(c28854g)) {
            return false;
        }
        if (c28854g.mo115042b() == null && !C28856i.m115325l().m115331f().m115218m(c28854g)) {
            return false;
        }
        C28856i.m115325l().m115331f().m115219n(c28854g, this.f108511i);
        if (collection != null) {
            collection.add(c28854g);
            return true;
        }
        C28856i.m115325l().m115327b().m115116a().taskEnd(c28854g, EndCause.COMPLETED, null);
        return true;
    }

    /* renamed from: w */
    public boolean m115152w(@NonNull C28854g c28854g, @NonNull Collection<C28839e> collection, @Nullable Collection<C28854g> collection2, @Nullable Collection<C28854g> collection3) {
        C28833a c28833aM115327b = C28856i.m115325l().m115327b();
        Iterator<C28839e> it = collection.iterator();
        while (it.hasNext()) {
            C28839e next = it.next();
            if (!next.isCanceled()) {
                if (next.equalsTask(c28854g)) {
                    if (next.isFinishing()) {
                        C28829c.m115075i(f108502j, "task: " + c28854g.mo115043c() + " is finishing, move it to finishing list");
                        this.f108507e.add(next);
                        it.remove();
                        return false;
                    }
                    if (collection2 != null) {
                        collection2.add(c28854g);
                    } else {
                        c28833aM115327b.m115116a().taskEnd(c28854g, EndCause.SAME_TASK_BUSY, null);
                    }
                    return true;
                }
                File file = next.getFile();
                File fileM115298t = c28854g.m115298t();
                if (file != null && fileM115298t != null && file.equals(fileM115298t)) {
                    if (collection3 != null) {
                        collection3.add(c28854g);
                    } else {
                        c28833aM115327b.m115116a().taskEnd(c28854g, EndCause.FILE_BUSY, null);
                    }
                    return true;
                }
            }
        }
        return false;
    }
}
