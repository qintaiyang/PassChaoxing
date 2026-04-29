package anet.channel;

import anet.channel.entity.C2640c;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anet.channel.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class C2630e {

    /* renamed from: a */
    private final Map<SessionRequest, List<Session>> f2083a = new HashMap();

    /* renamed from: b */
    private final ReentrantReadWriteLock f2084b;

    /* renamed from: c */
    private final ReentrantReadWriteLock.ReadLock f2085c;

    /* renamed from: d */
    private final ReentrantReadWriteLock.WriteLock f2086d;

    /* renamed from: a */
    public void m2426a(SessionRequest sessionRequest, Session session) {
        if (sessionRequest == null || sessionRequest.m2368a() == null || session == null) {
            return;
        }
        this.f2086d.lock();
        try {
            List<Session> arrayList = this.f2083a.get(sessionRequest);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                this.f2083a.put(sessionRequest, arrayList);
            }
            if (arrayList.indexOf(session) == -1) {
                arrayList.add(session);
                Collections.sort(arrayList);
            }
            this.f2086d.unlock();
        } catch (Throwable th2) {
            this.f2086d.unlock();
            throw th2;
        }
    }

    /* renamed from: b */
    public void m2427b(SessionRequest sessionRequest, Session session) {
        this.f2086d.lock();
        try {
            List<Session> list = this.f2083a.get(sessionRequest);
            if (list != null) {
                list.remove(session);
                if (list.size() == 0) {
                    this.f2083a.remove(sessionRequest);
                }
            }
        } finally {
            this.f2086d.unlock();
        }
    }

    /* renamed from: c */
    public boolean m2428c(SessionRequest sessionRequest, Session session) {
        this.f2085c.lock();
        try {
            List<Session> list = this.f2083a.get(sessionRequest);
            boolean z11 = false;
            if (list != null) {
                if (list.indexOf(session) != -1) {
                    z11 = true;
                }
            }
            return z11;
        } finally {
            this.f2085c.unlock();
        }
    }

    public C2630e() {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.f2084b = reentrantReadWriteLock;
        this.f2085c = reentrantReadWriteLock.readLock();
        this.f2086d = reentrantReadWriteLock.writeLock();
    }

    /* renamed from: a */
    public List<Session> m2425a(SessionRequest sessionRequest) {
        this.f2085c.lock();
        try {
            List<Session> list = this.f2083a.get(sessionRequest);
            if (list != null) {
                return new ArrayList(list);
            }
            return Collections.EMPTY_LIST;
        } finally {
            this.f2085c.unlock();
        }
    }

    /* renamed from: a */
    public Session m2423a(SessionRequest sessionRequest, int i11) {
        this.f2085c.lock();
        try {
            List<Session> list = this.f2083a.get(sessionRequest);
            Session session = null;
            if (list != null && !list.isEmpty()) {
                for (Session session2 : list) {
                    if (session2 != null && session2.isAvailable() && (i11 == C2640c.f2115c || session2.f1962j.getType() == i11)) {
                        session = session2;
                        break;
                    }
                }
            }
            return session;
        } finally {
            this.f2085c.unlock();
        }
    }

    /* renamed from: a */
    public List<SessionRequest> m2424a() {
        List<SessionRequest> arrayList = Collections.EMPTY_LIST;
        this.f2085c.lock();
        try {
            if (!this.f2083a.isEmpty()) {
                arrayList = new ArrayList<>(this.f2083a.keySet());
            }
            return arrayList;
        } finally {
            this.f2085c.unlock();
        }
    }
}
