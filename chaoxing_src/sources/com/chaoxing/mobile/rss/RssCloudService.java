package com.chaoxing.mobile.rss;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.task.C26058b;
import com.fanzhou.task.MyAsyncTask;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import p1126yl.C41661q;
import p1126yl.C41666v;
import p1126yl.C41667w;
import p1161zl.C41951d;
import p1161zl.C41953f;
import p1161zl.C41955h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class RssCloudService extends Service {

    /* renamed from: j */
    public static final String f80471j = "com.chaoxing.mobile.rss.RssCloudService";

    /* renamed from: a */
    public Context f80472a;

    /* renamed from: c */
    public C41951d f80474c;

    /* renamed from: d */
    public C21834b f80475d;

    /* renamed from: e */
    public C41953f f80476e;

    /* renamed from: f */
    public C41955h f80477f;

    /* renamed from: g */
    public Set<InterfaceC21836d> f80478g;

    /* renamed from: b */
    public BinderC21835c f80473b = new BinderC21835c();

    /* renamed from: h */
    public final String f80479h = RssCloudService.class.getSimpleName();

    /* renamed from: i */
    public long f80480i = 0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.rss.RssCloudService$b */
    public class C21834b {

        /* renamed from: a */
        public C41661q f80481a;

        /* renamed from: b */
        public C41667w f80482b;

        /* renamed from: c */
        public ConcurrentLinkedQueue<RssActionHistory> f80483c;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.rss.RssCloudService$b$a */
        public class a extends C26058b {

            /* renamed from: a */
            public boolean f80485a;

            public a(boolean saveCloud) {
                this.f80485a = saveCloud;
            }

            @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
            public void onPostExecute(Object obj) {
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                if (!this.f80485a) {
                    Iterator it = C21834b.this.f80483c.iterator();
                    while (it.hasNext()) {
                        RssActionHistory rssActionHistory = (RssActionHistory) it.next();
                        if (rssActionHistory.getAction() == 2) {
                            RssCloudService.this.f80474c.m169868c(rssActionHistory.getUuid(), rssActionHistory.getSchoolId(), rssActionHistory.getOwner());
                        } else {
                            rssActionHistory.getAction();
                        }
                    }
                }
                while (!C21834b.this.f80483c.isEmpty()) {
                    C21834b.this.m86333g();
                }
                if (RssCloudService.this.f80478g == null || !zBooleanValue) {
                    return;
                }
                Iterator it2 = RssCloudService.this.f80478g.iterator();
                while (it2.hasNext()) {
                    ((InterfaceC21836d) it2.next()).m86345a();
                }
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.rss.RssCloudService$b$b */
        public class b extends C26058b {

            /* renamed from: a */
            public RssActionHistory f80487a;

            public b(RssActionHistory actionHistory) {
                this.f80487a = actionHistory;
            }

            @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
            public void onPostExecute(Object obj) {
                int iIntValue = ((Integer) obj).intValue();
                if (iIntValue == 0) {
                    C21834b.this.f80483c.add(this.f80487a);
                    C6335d.m22919d().mo22909i(RssCloudService.this.f80479h, " cloud sync add failed!");
                    return;
                }
                if (iIntValue == 1) {
                    C6335d.m22919d().mo22909i(RssCloudService.this.f80479h, " cloud sync add success!");
                } else if (iIntValue == 2) {
                    C6335d.m22919d().mo22909i(RssCloudService.this.f80479h, " cloud sync add failed, unlogin!");
                    return;
                } else if (iIntValue != 3) {
                    return;
                }
                C6335d.m22919d().mo22909i(RssCloudService.this.f80479h, " cloud sync add failed, already exist!");
                RssCloudService.this.f80476e.m169906a(this.f80487a.getId());
            }
        }

        public C21834b() {
            this.f80483c = new ConcurrentLinkedQueue<>();
        }

        /* renamed from: d */
        public void m86330d(String schoolId, String username) {
            List<RssCollectionsInfo> listM169872g;
            if (RssCloudService.this.f80474c == null || (listM169872g = RssCloudService.this.f80474c.m169872g(schoolId, username)) == null) {
                return;
            }
            for (RssCollectionsInfo rssCollectionsInfo : listM169872g) {
                RssActionHistory rssActionHistory = new RssActionHistory();
                rssActionHistory.setAction(1);
                rssActionHistory.setUuid(rssCollectionsInfo.getSiteId());
                rssActionHistory.setType(rssCollectionsInfo.getResourceType());
                rssActionHistory.setSchoolId(schoolId);
                rssActionHistory.setOwner(username);
                rssActionHistory.setBookname(rssCollectionsInfo.getSiteName());
                rssActionHistory.setActionType(0);
                this.f80483c.add(rssActionHistory);
                RssCloudService.this.f80476e.m169912h(rssActionHistory);
            }
        }

        /* renamed from: f */
        public final void m86332f(final boolean saveCloud, int resType) {
            C41661q c41661q = this.f80481a;
            if ((c41661q == null || c41661q.m106459j() == MyAsyncTask.Status.FINISHED) && !AccountManager.m97946E().m98012c0()) {
                boolean zM86334h = m86334h(AccountManager.m97946E().m97969F().getFid(), AccountManager.m97946E().m97969F().getUid());
                C41661q c41661q2 = new C41661q(RssCloudService.this.f80472a);
                this.f80481a = c41661q2;
                c41661q2.mo890t(new a(saveCloud));
                this.f80481a.m168766B(RssCloudService.this.f80474c);
                C41661q c41661q3 = this.f80481a;
                String fid = AccountManager.m97946E().m97969F().getFid();
                String uid = AccountManager.m97946E().m97969F().getUid();
                c41661q3.m106456f(fid, uid, String.valueOf(zM86334h || !saveCloud), resType + "");
            }
        }

        /* renamed from: g */
        public final void m86333g() {
            String str;
            RssActionHistory rssActionHistoryPoll = this.f80483c.poll();
            if (rssActionHistoryPoll == null) {
                return;
            }
            C41661q c41661q = this.f80481a;
            if (c41661q == null || c41661q.m106459j() == MyAsyncTask.Status.FINISHED) {
                C41667w c41667w = new C41667w();
                this.f80482b = c41667w;
                c41667w.mo890t(new b(rssActionHistoryPoll));
                int type = rssActionHistoryPoll.getType();
                if (rssActionHistoryPoll.getAction() == 1) {
                    if (type == 10 || type == 0) {
                        String uuid = rssActionHistoryPoll.getUuid();
                        if (AccountManager.m97946E().m98012c0() || uuid == null) {
                            return;
                        }
                        this.f80482b.m106456f(C21883s.m87033e2(RssCloudService.this.f80472a, uuid));
                        return;
                    }
                    String cataId = rssActionHistoryPoll.getCataId();
                    str = cataId != null ? cataId : "";
                    String uuid2 = rssActionHistoryPoll.getUuid();
                    if (uuid2 == null) {
                        uuid2 = rssActionHistoryPoll.getDxid();
                    }
                    if (uuid2 != null) {
                        this.f80482b.m106456f(C21883s.m86846R1(RssCloudService.this.f80472a, type, uuid2, str));
                        return;
                    }
                    return;
                }
                if (rssActionHistoryPoll.getAction() == 2) {
                    if (type == 10 || type == 0) {
                        String uuid3 = rssActionHistoryPoll.getUuid();
                        String cataId2 = rssActionHistoryPoll.getCataId();
                        if (AccountManager.m97946E().m98012c0() || uuid3 == null) {
                            return;
                        }
                        this.f80482b.m106456f(C21883s.m86797N8(RssCloudService.this.f80472a, cataId2, uuid3));
                        return;
                    }
                    String cataId3 = rssActionHistoryPoll.getCataId();
                    str = cataId3 != null ? cataId3 : "";
                    String uuid4 = rssActionHistoryPoll.getUuid();
                    if (uuid4 == null) {
                        uuid4 = rssActionHistoryPoll.getDxid();
                    }
                    if (uuid4 != null) {
                        this.f80482b.m106456f(C21883s.m87108j2(RssCloudService.this.f80472a, type, uuid4, str));
                    }
                }
            }
        }

        /* renamed from: h */
        public final boolean m86334h(String schoolId, String username) {
            if (RssCloudService.this.f80477f != null) {
                C41666v c41666vM169932c = RssCloudService.this.f80477f.m169932c(username);
                if (c41666vM169932c == null) {
                    c41666vM169932c = new C41666v();
                    c41666vM169932c.m168812e(1);
                    c41666vM169932c.m168813f(0);
                    c41666vM169932c.m168814g(username);
                    c41666vM169932c.m168815h(0);
                }
                if (c41666vM169932c.m168809b() == 0) {
                    m86330d(schoolId, username);
                    c41666vM169932c.m168813f(1);
                    RssCloudService.this.f80477f.m169934f(c41666vM169932c);
                    return true;
                }
            }
            return false;
        }

        /* renamed from: j */
        public void m86336j(boolean saveCloud, int resType) {
            if (!saveCloud) {
                m86332f(false, resType);
                return;
            }
            RssCloudService.this.f80476e.m169908c();
            this.f80483c.clear();
            m86332f(true, resType);
        }

        /* renamed from: c */
        public void m86329c(String cataId, String uuid, String name, int type) {
            RssActionHistory next;
            if (AccountManager.m97946E().m98012c0()) {
                return;
            }
            RssActionHistory rssActionHistory = new RssActionHistory();
            rssActionHistory.setAction(1);
            rssActionHistory.setId(RssCloudService.this.m86326i());
            if (type == 5) {
                rssActionHistory.setCataId(cataId);
                rssActionHistory.setUuid(uuid);
                rssActionHistory.setType(5);
            } else if (type != 10 && type != 0) {
                rssActionHistory.setDxid(uuid);
                rssActionHistory.setUuid(uuid);
                rssActionHistory.setType(type);
            } else {
                rssActionHistory.setUuid(uuid);
                rssActionHistory.setType(type);
            }
            rssActionHistory.setActionType(0);
            rssActionHistory.setOwner(AccountManager.m97946E().m97969F().getUid());
            Iterator<RssActionHistory> it = this.f80483c.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (next.getUuid().equals(rssActionHistory.getUuid()) && next.getAction() == rssActionHistory.getAction()) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            if (next != null) {
                if (next.getActionType() != rssActionHistory.getActionType()) {
                    this.f80483c.remove(next);
                    RssCloudService.this.f80476e.m169907b(next.getUuid(), next.getOwner(), next.getAction());
                    this.f80483c.add(rssActionHistory);
                    RssCloudService.this.f80476e.m169912h(rssActionHistory);
                }
            } else {
                this.f80483c.add(rssActionHistory);
                RssCloudService.this.f80476e.m169912h(rssActionHistory);
            }
            m86333g();
        }

        /* renamed from: e */
        public void m86331e(String cataId, String uuid, int type) {
            RssActionHistory next;
            if (AccountManager.m97946E().m98012c0()) {
                return;
            }
            C6335d.m22919d().mo22909i(RssCloudService.this.f80479h, "delete " + uuid);
            RssActionHistory rssActionHistory = new RssActionHistory();
            rssActionHistory.setAction(2);
            if (type != 5 && type != 17 && type != 16) {
                if (type != 10 && type != 0) {
                    rssActionHistory.setDxid(uuid);
                    rssActionHistory.setUuid(uuid);
                    rssActionHistory.setType(type);
                } else {
                    rssActionHistory.setCataId(cataId);
                    rssActionHistory.setUuid(uuid);
                    rssActionHistory.setType(type);
                }
            } else {
                rssActionHistory.setUuid(uuid);
                rssActionHistory.setType(type);
            }
            rssActionHistory.setId(RssCloudService.this.m86326i());
            rssActionHistory.setOwner(AccountManager.m97946E().m97969F().getUid());
            rssActionHistory.setActionType(0);
            Iterator<RssActionHistory> it = this.f80483c.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (next.getUuid().equals(rssActionHistory.getUuid()) && next.getType() == rssActionHistory.getType()) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            if (next != null) {
                if (next.getActionType() != rssActionHistory.getActionType()) {
                    this.f80483c.remove(next);
                    RssCloudService.this.f80476e.m169906a(next.getId());
                    this.f80483c.add(rssActionHistory);
                    RssCloudService.this.f80476e.m169912h(rssActionHistory);
                }
            } else {
                this.f80483c.add(rssActionHistory);
                RssCloudService.this.f80476e.m169912h(rssActionHistory);
            }
            m86333g();
        }

        /* renamed from: i */
        public void m86335i(int resType) {
            if (!AccountManager.m97946E().m98012c0()) {
                this.f80483c.clear();
                List<RssActionHistory> listM169910e = RssCloudService.this.f80476e.m169910e(AccountManager.m97946E().m97969F().getUid());
                if (listM169910e != null && listM169910e.size() > 0) {
                    this.f80483c.addAll(listM169910e);
                    if (RssCloudService.this.f80478g != null) {
                        Iterator it = RssCloudService.this.f80478g.iterator();
                        while (it.hasNext()) {
                            ((InterfaceC21836d) it.next()).m86346b();
                        }
                        return;
                    }
                    m86332f(false, resType);
                    return;
                }
                m86332f(true, resType);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.rss.RssCloudService$c */
    public class BinderC21835c extends Binder {
        public BinderC21835c() {
        }

        /* renamed from: a */
        public void m86337a(InterfaceC21836d rssCloudListener) {
            RssCloudService.this.f80478g.add(rssCloudListener);
        }

        /* renamed from: b */
        public void m86338b(String cataId, String uuid, String name, int type) {
            RssCloudService.this.f80475d.m86329c(cataId, uuid, name, type);
        }

        /* renamed from: c */
        public void m86339c(String uuid, int type) {
            RssCloudService.this.f80475d.m86331e("", uuid, type);
        }

        /* renamed from: d */
        public void m86340d(String cataId, String uuid, int type) {
            RssCloudService.this.f80475d.m86331e(cataId, uuid, type);
        }

        /* renamed from: e */
        public Set<InterfaceC21836d> m86341e() {
            return RssCloudService.this.f80478g;
        }

        /* renamed from: f */
        public void m86342f(InterfaceC21836d rssCloudListener) {
            RssCloudService.this.f80478g.remove(rssCloudListener);
        }

        /* renamed from: g */
        public void m86343g(int resType) {
            RssCloudService.this.f80475d.m86335i(resType);
        }

        /* renamed from: h */
        public void m86344h(boolean saveCloud, int resType) {
            RssCloudService.this.f80475d.m86336j(saveCloud, resType);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.rss.RssCloudService$d */
    public interface InterfaceC21836d {
        /* renamed from: a */
        void m86345a();

        /* renamed from: b */
        void m86346b();
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.f80473b;
    }

    /* renamed from: i */
    public final long m86326i() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j11 = this.f80480i;
        if (j11 >= jCurrentTimeMillis) {
            jCurrentTimeMillis = 1 + j11;
        }
        this.f80480i = jCurrentTimeMillis;
        return jCurrentTimeMillis;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        this.f80472a = this;
        this.f80474c = C41951d.m169865o(this);
        this.f80476e = C41953f.m169905g(this);
        this.f80477f = C41955h.m169929d(this.f80472a);
        this.f80475d = new C21834b();
        this.f80478g = new HashSet();
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        this.f80478g.clear();
    }
}
