package com.chaoxing.mobile.resource;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.IResourceInfo;
import com.chaoxing.mobile.app.AppInfo;
import com.chaoxing.mobile.rss.RssActionHistory;
import com.chaoxing.mobile.rss.RssCollectionsInfo;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.task.C26058b;
import com.fanzhou.task.MyAsyncTask;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import me.C37736a;
import ml.C37773j;
import org.json.JSONObject;
import p1126yl.C41661q;
import p1126yl.C41666v;
import p1126yl.C41667w;
import p1161zl.C41951d;
import p1161zl.C41953f;
import p1161zl.C41955h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ResourceCloudService extends Service {

    /* renamed from: j */
    public static final String f76911j = "com.chaoxing.mobile.resource.ResourceCloudService";

    /* renamed from: a */
    public Context f76912a;

    /* renamed from: c */
    public C41951d f76914c;

    /* renamed from: d */
    public C20951b f76915d;

    /* renamed from: e */
    public C41953f f76916e;

    /* renamed from: f */
    public C41955h f76917f;

    /* renamed from: g */
    public Set<InterfaceC20953d> f76918g;

    /* renamed from: b */
    public BinderC20952c f76913b = new BinderC20952c();

    /* renamed from: h */
    public final String f76919h = ResourceCloudService.class.getSimpleName();

    /* renamed from: i */
    public long f76920i = 0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResourceCloudService$b */
    public class C20951b {

        /* renamed from: a */
        public C41661q f76921a;

        /* renamed from: b */
        public C41667w f76922b;

        /* renamed from: c */
        public ConcurrentLinkedQueue<RssActionHistory> f76923c;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.resource.ResourceCloudService$b$a */
        public class a extends C26058b {

            /* renamed from: a */
            public boolean f76925a;

            public a(boolean saveCloud) {
                this.f76925a = saveCloud;
            }

            @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
            public void onPostExecute(Object obj) {
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                if (!this.f76925a) {
                    Iterator it = C20951b.this.f76923c.iterator();
                    while (it.hasNext()) {
                        RssActionHistory rssActionHistory = (RssActionHistory) it.next();
                        if (rssActionHistory.getAction() == 2) {
                            ResourceCloudService.this.f76914c.m169868c(rssActionHistory.getUuid(), rssActionHistory.getSchoolId(), rssActionHistory.getOwner());
                        } else {
                            rssActionHistory.getAction();
                        }
                    }
                }
                while (!C20951b.this.f76923c.isEmpty()) {
                    C20951b.this.m82730n();
                }
                if (ResourceCloudService.this.f76918g == null || !zBooleanValue) {
                    return;
                }
                Iterator it2 = ResourceCloudService.this.f76918g.iterator();
                while (it2.hasNext()) {
                    ((InterfaceC20953d) it2.next()).mo65840a();
                }
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.resource.ResourceCloudService$b$b */
        public class b extends C26058b {

            /* renamed from: a */
            public RssActionHistory f76927a;

            public b(RssActionHistory actionHistory) {
                this.f76927a = actionHistory;
            }

            @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
            public void onPostExecute(Object obj) {
                int iIntValue = ((Integer) obj).intValue();
                if (iIntValue == 0) {
                    C20951b.this.f76923c.add(this.f76927a);
                    C6335d.m22919d().mo22909i(ResourceCloudService.this.f76919h, " cloud sync add failed!");
                    return;
                }
                if (iIntValue == 1) {
                    C6335d.m22919d().mo22909i(ResourceCloudService.this.f76919h, " cloud sync add success!");
                } else if (iIntValue == 2) {
                    C6335d.m22919d().mo22909i(ResourceCloudService.this.f76919h, " cloud sync add failed, unlogin!");
                    return;
                } else if (iIntValue != 3) {
                    return;
                }
                C6335d.m22919d().mo22909i(ResourceCloudService.this.f76919h, " cloud sync add failed, already exist!");
                ResourceCloudService.this.f76916e.m169906a(this.f76927a.getId());
            }
        }

        /* renamed from: j */
        public final void m82726j(Resource resource, boolean isUpdateSubTable) {
            m82727k(resource, isUpdateSubTable, false);
        }

        public C20951b() {
            this.f76923c = new ConcurrentLinkedQueue<>();
        }

        /* renamed from: f */
        public void m82722f(Resource resource, boolean isUpdateSubTable) {
            RssActionHistory next;
            if (isUpdateSubTable) {
                Object objM82704w = ResourceClassBridge.m82704w(resource);
                if (objM82704w instanceof AppInfo) {
                    AppInfo appInfo = (AppInfo) objM82704w;
                    C37736a c37736aM155211o = C37736a.m155211o(ResourceCloudService.this.f76912a, appInfo.getCataId());
                    if (!c37736aM155211o.m155222r(appInfo.getAid(), appInfo.getOwner(), appInfo.getUnitId())) {
                        c37736aM155211o.m155221q(appInfo);
                    }
                } else if (objM82704w instanceof RssCollectionsInfo) {
                    RssCollectionsInfo rssCollectionsInfo = (RssCollectionsInfo) objM82704w;
                    C41951d c41951dM169865o = C41951d.m169865o(ResourceCloudService.this.f76912a);
                    if (!c41951dM169865o.m169870e(rssCollectionsInfo.getSiteId(), rssCollectionsInfo.getUnitId(), rssCollectionsInfo.getOwner())) {
                        c41951dM169865o.m169882r(rssCollectionsInfo);
                    }
                }
            }
            if (AccountManager.m97946E().m98012c0()) {
                return;
            }
            RssActionHistory rssActionHistory = new RssActionHistory();
            rssActionHistory.setAction(1);
            rssActionHistory.setId(ResourceCloudService.this.m82716i());
            rssActionHistory.setUuid(resource.getKey());
            rssActionHistory.setActionType(0);
            rssActionHistory.setOwner(resource.getOwner());
            Iterator<RssActionHistory> it = this.f76923c.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (next.getUuid().equals(rssActionHistory.getUuid()) && next.getAction() == rssActionHistory.getAction()) {
                    break;
                }
            }
            if (next == null) {
                this.f76923c.add(rssActionHistory);
                ResourceCloudService.this.f76916e.m169912h(rssActionHistory);
            } else if (next.getActionType() != rssActionHistory.getActionType()) {
                this.f76923c.remove(next);
                ResourceCloudService.this.f76916e.m169907b(next.getUuid(), next.getOwner(), next.getAction());
                this.f76923c.add(rssActionHistory);
                ResourceCloudService.this.f76916e.m169912h(rssActionHistory);
            }
            m82731o(resource);
        }

        /* renamed from: h */
        public void m82724h(String schoolId, String username) {
            List<RssCollectionsInfo> listM169872g;
            if (ResourceCloudService.this.f76914c == null || (listM169872g = ResourceCloudService.this.f76914c.m169872g(schoolId, username)) == null) {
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
                this.f76923c.add(rssActionHistory);
                ResourceCloudService.this.f76916e.m169912h(rssActionHistory);
            }
        }

        /* renamed from: k */
        public final void m82727k(Resource resource, boolean isUpdateSubTable, boolean remove) {
            RssActionHistory next;
            if (isUpdateSubTable) {
                Object objM82704w = ResourceClassBridge.m82704w(resource);
                if (objM82704w instanceof AppInfo) {
                    AppInfo appInfo = (AppInfo) objM82704w;
                    C37736a c37736aM155211o = C37736a.m155211o(ResourceCloudService.this.f76912a, appInfo.getCataId());
                    if (c37736aM155211o.m155222r(appInfo.getAid(), appInfo.getOwner(), appInfo.getUnitId())) {
                        c37736aM155211o.m155213h(appInfo.getAid(), appInfo.getOwner(), appInfo.getUnitId());
                    }
                } else if (objM82704w instanceof RssCollectionsInfo) {
                    RssCollectionsInfo rssCollectionsInfo = (RssCollectionsInfo) objM82704w;
                    C41951d c41951dM169865o = C41951d.m169865o(ResourceCloudService.this.f76912a);
                    if (c41951dM169865o.m169870e(rssCollectionsInfo.getSiteId(), rssCollectionsInfo.getUnitId(), rssCollectionsInfo.getOwner())) {
                        c41951dM169865o.m169868c(rssCollectionsInfo.getSiteId(), rssCollectionsInfo.getUnitId(), rssCollectionsInfo.getOwner());
                    }
                }
            }
            if (AccountManager.m97946E().m98012c0()) {
                return;
            }
            RssActionHistory rssActionHistory = new RssActionHistory();
            if (remove) {
                rssActionHistory.setAction(3);
            } else {
                rssActionHistory.setAction(2);
            }
            rssActionHistory.setId(ResourceCloudService.this.m82716i());
            rssActionHistory.setUuid(resource.getKey());
            rssActionHistory.setOwner(resource.getOwner());
            rssActionHistory.setActionType(0);
            Iterator<RssActionHistory> it = this.f76923c.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (next.getUuid().equals(rssActionHistory.getUuid()) && next.getType() == rssActionHistory.getType()) {
                    break;
                }
            }
            if (next == null) {
                this.f76923c.add(rssActionHistory);
                ResourceCloudService.this.f76916e.m169912h(rssActionHistory);
            } else if (next.getActionType() != rssActionHistory.getActionType()) {
                this.f76923c.remove(next);
                ResourceCloudService.this.f76916e.m169906a(next.getId());
                this.f76923c.add(rssActionHistory);
                ResourceCloudService.this.f76916e.m169912h(rssActionHistory);
            }
            m82731o(resource);
        }

        /* renamed from: m */
        public final void m82729m(final boolean saveCloud, int resType) {
            C41661q c41661q = this.f76921a;
            if ((c41661q == null || c41661q.m106459j() == MyAsyncTask.Status.FINISHED) && !AccountManager.m97946E().m98012c0()) {
                boolean zM82732p = m82732p(AccountManager.m97946E().m97969F().getFid(), AccountManager.m97946E().m97969F().getUid());
                C41661q c41661q2 = new C41661q(ResourceCloudService.this.f76912a);
                this.f76921a = c41661q2;
                c41661q2.mo890t(new a(saveCloud));
                this.f76921a.m168766B(ResourceCloudService.this.f76914c);
                C41661q c41661q3 = this.f76921a;
                String fid = AccountManager.m97946E().m97969F().getFid();
                String uid = AccountManager.m97946E().m97969F().getUid();
                c41661q3.m106456f(fid, uid, String.valueOf(zM82732p || !saveCloud), resType + "");
            }
        }

        /* renamed from: n */
        public final void m82730n() {
            String str;
            RssActionHistory rssActionHistoryPoll = this.f76923c.poll();
            if (rssActionHistoryPoll == null) {
                return;
            }
            C41661q c41661q = this.f76921a;
            if (c41661q == null || c41661q.m106459j() == MyAsyncTask.Status.FINISHED) {
                C41667w c41667w = new C41667w();
                this.f76922b = c41667w;
                c41667w.mo890t(new b(rssActionHistoryPoll));
                int type = rssActionHistoryPoll.getType();
                if (rssActionHistoryPoll.getAction() == 1) {
                    if (type == 10 || type == 0) {
                        String uuid = rssActionHistoryPoll.getUuid();
                        if (AccountManager.m97946E().m98012c0() || uuid == null) {
                            return;
                        }
                        this.f76922b.m106456f(C21883s.m87033e2(ResourceCloudService.this.f76912a, uuid));
                        return;
                    }
                    String cataId = rssActionHistoryPoll.getCataId();
                    str = cataId != null ? cataId : "";
                    String uuid2 = rssActionHistoryPoll.getUuid();
                    if (uuid2 == null) {
                        uuid2 = rssActionHistoryPoll.getDxid();
                    }
                    if (uuid2 != null) {
                        this.f76922b.m106456f(C21883s.m86846R1(ResourceCloudService.this.f76912a, type, uuid2, str));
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
                        this.f76922b.m106456f(C21883s.m86797N8(ResourceCloudService.this.f76912a, cataId2, uuid3));
                        return;
                    }
                    String cataId3 = rssActionHistoryPoll.getCataId();
                    str = cataId3 != null ? cataId3 : "";
                    String uuid4 = rssActionHistoryPoll.getUuid();
                    if (uuid4 == null) {
                        uuid4 = rssActionHistoryPoll.getDxid();
                    }
                    if (uuid4 != null) {
                        this.f76922b.m106456f(C21883s.m87108j2(ResourceCloudService.this.f76912a, type, uuid4, str));
                    }
                }
            }
        }

        /* renamed from: o */
        public final void m82731o(Resource resource) {
            int iOptInt;
            RssActionHistory rssActionHistoryPoll = this.f76923c.poll();
            if (rssActionHistoryPoll == null) {
                return;
            }
            C41661q c41661q = this.f76921a;
            if (c41661q == null || c41661q.m106459j() == MyAsyncTask.Status.FINISHED) {
                C41667w c41667w = new C41667w();
                this.f76922b = c41667w;
                c41667w.mo890t(new b(rssActionHistoryPoll));
                if (rssActionHistoryPoll.getAction() != 1) {
                    if (rssActionHistoryPoll.getAction() == 2) {
                        this.f76922b.m106456f(C21883s.m87138l2(resource.getOwner(), resource.getKey(), resource.getCataid()));
                        return;
                    } else {
                        if (rssActionHistoryPoll.getAction() == 3) {
                            this.f76922b.m106456f(C21883s.m86848R3(resource.getKey(), resource.getCataid()));
                            return;
                        }
                        return;
                    }
                }
                HashMap map = new HashMap();
                map.put("content", resource.getContent());
                this.f76922b.m168821y(map);
                try {
                    iOptInt = new JSONObject(resource.getContent()).optInt("_source_");
                } catch (Exception e11) {
                    e11.printStackTrace();
                    iOptInt = 0;
                }
                this.f76922b.m106456f(C21883s.m87114j8(resource.getOwner(), resource.getCataid(), resource.getKey(), resource.getCfid(), iOptInt));
            }
        }

        /* renamed from: p */
        public final boolean m82732p(String schoolId, String username) {
            if (ResourceCloudService.this.f76917f != null) {
                C41666v c41666vM169932c = ResourceCloudService.this.f76917f.m169932c(username);
                if (c41666vM169932c == null) {
                    c41666vM169932c = new C41666v();
                    c41666vM169932c.m168812e(1);
                    c41666vM169932c.m168813f(0);
                    c41666vM169932c.m168814g(username);
                    c41666vM169932c.m168815h(0);
                }
                if (c41666vM169932c.m168809b() == 0) {
                    m82724h(schoolId, username);
                    c41666vM169932c.m168813f(1);
                    ResourceCloudService.this.f76917f.m169934f(c41666vM169932c);
                    return true;
                }
            }
            return false;
        }

        /* renamed from: r */
        public void m82734r(boolean saveCloud, int resType) {
            if (!saveCloud) {
                m82729m(false, resType);
                return;
            }
            ResourceCloudService.this.f76916e.m169908c();
            this.f76923c.clear();
            m82729m(true, resType);
        }

        /* renamed from: e */
        public void m82721e(IResourceInfo channel, long folderId) throws Throwable {
            Resource resourceM82680F = ResourceClassBridge.m82680F(channel, AccountManager.m97946E().m97969F());
            if (resourceM82680F == null) {
                return;
            }
            resourceM82680F.setCfid(folderId);
            resourceM82680F.setOrder(C37773j.m155402w(ResourceCloudService.this.f76912a).m155423x());
            if (!C37773j.m155402w(ResourceCloudService.this.f76912a).m155416p(resourceM82680F.getOwner(), resourceM82680F.getCataid(), resourceM82680F.getKey())) {
                C37773j.m155402w(ResourceCloudService.this.f76912a).m155407g(resourceM82680F);
            }
            if (folderId != -1) {
                Resource resourceM155420t = C37773j.m155402w(ResourceCloudService.this.f76912a).m155420t(AccountManager.m97946E().m97969F().getUid(), "100000017", folderId + "");
                if (resourceM155420t != null) {
                    FolderInfo folderInfoM82692k = ResourceClassBridge.m82692k(resourceM155420t);
                    folderInfoM82692k.setSubsCount(folderInfoM82692k.getSubsCount() + 1);
                    C37773j.m155402w(ResourceCloudService.this.f76912a).m155425z(ResourceClassBridge.m82684c(folderInfoM82692k));
                }
            }
            m82722f(resourceM82680F, false);
        }

        /* renamed from: g */
        public void m82723g(String cataId, String uuid, String name, int type) {
            RssActionHistory next;
            if (AccountManager.m97946E().m98012c0()) {
                return;
            }
            RssActionHistory rssActionHistory = new RssActionHistory();
            rssActionHistory.setAction(1);
            rssActionHistory.setId(ResourceCloudService.this.m82716i());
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
            Iterator<RssActionHistory> it = this.f76923c.iterator();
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
                    this.f76923c.remove(next);
                    ResourceCloudService.this.f76916e.m169907b(next.getUuid(), next.getOwner(), next.getAction());
                    this.f76923c.add(rssActionHistory);
                    ResourceCloudService.this.f76916e.m169912h(rssActionHistory);
                }
            } else {
                this.f76923c.add(rssActionHistory);
                ResourceCloudService.this.f76916e.m169912h(rssActionHistory);
            }
            m82730n();
        }

        /* renamed from: i */
        public void m82725i(IResourceInfo channel) {
            Resource resourceM82680F = ResourceClassBridge.m82680F(channel, AccountManager.m97946E().m97969F());
            if (resourceM82680F == null) {
                return;
            }
            if (C37773j.m155402w(ResourceCloudService.this.f76912a).m155416p(resourceM82680F.getOwner(), resourceM82680F.getCataid(), resourceM82680F.getKey())) {
                C37773j.m155402w(ResourceCloudService.this.f76912a).m155412l(resourceM82680F.getOwner(), resourceM82680F.getCataid(), resourceM82680F.getKey());
            }
            m82726j(resourceM82680F, false);
        }

        /* renamed from: l */
        public void m82728l(String cataId, String uuid, int type) {
            RssActionHistory next;
            if (AccountManager.m97946E().m98012c0()) {
                return;
            }
            C6335d.m22919d().mo22909i(ResourceCloudService.this.f76919h, "delete " + uuid);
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
            rssActionHistory.setId(ResourceCloudService.this.m82716i());
            rssActionHistory.setOwner(AccountManager.m97946E().m97969F().getUid());
            rssActionHistory.setActionType(0);
            Iterator<RssActionHistory> it = this.f76923c.iterator();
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
                    this.f76923c.remove(next);
                    ResourceCloudService.this.f76916e.m169906a(next.getId());
                    this.f76923c.add(rssActionHistory);
                    ResourceCloudService.this.f76916e.m169912h(rssActionHistory);
                }
            } else {
                this.f76923c.add(rssActionHistory);
                ResourceCloudService.this.f76916e.m169912h(rssActionHistory);
            }
            m82730n();
        }

        /* renamed from: q */
        public void m82733q(int resType) {
            if (!AccountManager.m97946E().m98012c0()) {
                this.f76923c.clear();
                List<RssActionHistory> listM169910e = ResourceCloudService.this.f76916e.m169910e(AccountManager.m97946E().m97969F().getUid());
                if (listM169910e != null && listM169910e.size() > 0) {
                    this.f76923c.addAll(listM169910e);
                    if (ResourceCloudService.this.f76918g != null) {
                        Iterator it = ResourceCloudService.this.f76918g.iterator();
                        while (it.hasNext()) {
                            ((InterfaceC20953d) it.next()).mo65841b();
                        }
                        return;
                    }
                    m82729m(false, resType);
                    return;
                }
                m82729m(true, resType);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResourceCloudService$c */
    public class BinderC20952c extends Binder {
        public BinderC20952c() {
        }

        /* renamed from: a */
        public void m82735a(InterfaceC20953d rssCloudListener) {
            ResourceCloudService.this.f76918g.add(rssCloudListener);
        }

        /* renamed from: b */
        public void m82736b(IResourceInfo channel) throws Throwable {
            m82737c(channel, -1L);
        }

        /* renamed from: c */
        public void m82737c(IResourceInfo channel, long folderId) throws Throwable {
            ResourceCloudService.this.f76915d.m82721e(channel, folderId);
        }

        /* renamed from: d */
        public void m82738d(Resource resource) {
            ResourceCloudService.this.f76915d.m82722f(resource, true);
        }

        /* renamed from: e */
        public void m82739e(Resource resource) {
            ResourceCloudService.this.f76915d.m82726j(resource, true);
        }

        /* renamed from: f */
        public void m82740f(IResourceInfo channel) {
            ResourceCloudService.this.f76915d.m82725i(channel);
        }

        /* renamed from: g */
        public void m82741g(Resource resource, boolean remove) {
            ResourceCloudService.this.f76915d.m82727k(resource, true, remove);
        }

        /* renamed from: h */
        public Set<InterfaceC20953d> m82742h() {
            return ResourceCloudService.this.f76918g;
        }

        /* renamed from: i */
        public void m82743i(InterfaceC20953d rssCloudListener) {
            ResourceCloudService.this.f76918g.remove(rssCloudListener);
        }

        /* renamed from: j */
        public void m82744j(int resType) {
            ResourceCloudService.this.f76915d.m82733q(resType);
        }

        /* renamed from: k */
        public void m82745k(boolean saveCloud, int resType) {
            ResourceCloudService.this.f76915d.m82734r(saveCloud, resType);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResourceCloudService$d */
    public interface InterfaceC20953d {
        /* renamed from: a */
        void mo65840a();

        /* renamed from: b */
        void mo65841b();
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.f76913b;
    }

    /* renamed from: i */
    public final long m82716i() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j11 = this.f76920i;
        if (j11 >= jCurrentTimeMillis) {
            jCurrentTimeMillis = 1 + j11;
        }
        this.f76920i = jCurrentTimeMillis;
        return jCurrentTimeMillis;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        this.f76912a = this;
        this.f76914c = C41951d.m169865o(this);
        this.f76916e = C41953f.m169905g(this);
        this.f76917f = C41955h.m169929d(this.f76912a);
        this.f76915d = new C20951b();
        this.f76918g = new HashSet();
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        this.f76918g.clear();
    }
}
