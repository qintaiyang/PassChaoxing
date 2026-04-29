package anet.channel;

import anet.channel.entity.C2445c;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anet.channel.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class C2435e {

    /* renamed from: a */
    private final Map<SessionRequest, List<Session>> f1353a = new HashMap();

    /* renamed from: b */
    private final ReentrantReadWriteLock f1354b;

    /* renamed from: c */
    private final ReentrantReadWriteLock.ReadLock f1355c;

    /* renamed from: d */
    private final ReentrantReadWriteLock.WriteLock f1356d;

    /* renamed from: a */
    public void m1490a(SessionRequest sessionRequest, Session session) {
        if (sessionRequest == null || sessionRequest.m1432a() == null || session == null) {
            return;
        }
        this.f1356d.lock();
        try {
            List<Session> arrayList = this.f1353a.get(sessionRequest);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                this.f1353a.put(sessionRequest, arrayList);
            }
            if (arrayList.indexOf(session) == -1) {
                arrayList.add(session);
                Collections.sort(arrayList);
            }
            this.f1356d.unlock();
        } catch (Throwable th) {
            this.f1356d.unlock();
            throw th;
        }
    }

    /* renamed from: b */
    public void m1491b(SessionRequest sessionRequest, Session session) {
        this.f1356d.lock();
        try {
            List<Session> list = this.f1353a.get(sessionRequest);
            if (list != null) {
                list.remove(session);
                if (list.size() == 0) {
                    this.f1353a.remove(sessionRequest);
                }
            }
        } finally {
            this.f1356d.unlock();
        }
    }

    /* renamed from: c */
    public boolean m1492c(SessionRequest sessionRequest, Session session) {
        this.f1355c.lock();
        try {
            List<Session> list = this.f1353a.get(sessionRequest);
            boolean z9 = false;
            if (list != null) {
                if (list.indexOf(session) != -1) {
                    z9 = true;
                }
            }
            return z9;
        } finally {
            this.f1355c.unlock();
        }
    }

    public C2435e() {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.f1354b = reentrantReadWriteLock;
        this.f1355c = reentrantReadWriteLock.readLock();
        this.f1356d = reentrantReadWriteLock.writeLock();
    }

    /* renamed from: a */
    public List<Session> m1489a(SessionRequest sessionRequest) {
        this.f1355c.lock();
        try {
            List<Session> list = this.f1353a.get(sessionRequest);
            if (list != null) {
                return new ArrayList(list);
            }
            return Collections.EMPTY_LIST;
        } finally {
            this.f1355c.unlock();
        }
    }

    /* renamed from: a */
    public Session m1487a(SessionRequest sessionRequest, int i9) {
        this.f1355c.lock();
        try {
            List<Session> list = this.f1353a.get(sessionRequest);
            Session session = null;
            if (list != null && !list.isEmpty()) {
                for (Session session2 : list) {
                    if (session2 != null && session2.isAvailable() && (i9 == C2445c.f1385c || session2.f1232j.getType() == i9)) {
                        session = session2;
                        break;
                    }
                }
            }
            return session;
        } finally {
            this.f1355c.unlock();
        }
    }

    /* renamed from: a */
    public List<SessionRequest> m1488a() {
        List<SessionRequest> arrayList = Collections.EMPTY_LIST;
        this.f1355c.lock();
        try {
            if (!this.f1353a.isEmpty()) {
                arrayList = new ArrayList<>(this.f1353a.keySet());
            }
            return arrayList;
        } finally {
            this.f1355c.unlock();
        }
    }
}
