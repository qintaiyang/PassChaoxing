package com.chaoxing.mobile.resource;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.chaoxing.mobile.resource.C21586v;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.model.Account;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import ml.C37773j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.resource.w */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C21591w {

    /* renamed from: i */
    public static C21591w f79670i;

    /* renamed from: j */
    public static Handler f79671j = new Handler(Looper.getMainLooper());

    /* renamed from: k */
    public static final Map<Long, Integer> f79672k = new HashMap();

    /* renamed from: d */
    public Folder f79676d;

    /* renamed from: e */
    public boolean f79677e;

    /* renamed from: f */
    public boolean f79678f;

    /* renamed from: h */
    public boolean f79680h;

    /* renamed from: a */
    public List<Resource> f79673a = new ArrayList();

    /* renamed from: b */
    public Set<d> f79674b = new HashSet();

    /* renamed from: c */
    public List<Folder> f79675c = new ArrayList();

    /* renamed from: g */
    public C21586v.w f79679g = new a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.w$a */
    public class a implements C21586v.w {
        public a() {
        }

        @Override // com.chaoxing.mobile.resource.C21586v.w
        /* renamed from: b */
        public void mo65712b(Context appContext, List<Resource> resourceList, Account user) {
            C21591w.this.f79673a.clear();
            C21591w.this.f79673a.addAll(resourceList);
            resourceList.clear();
            if (!C21591w.this.f79678f) {
                C21591w.this.m85362t(appContext);
                return;
            }
            C21591w.this.f79677e = false;
            C21591w.this.f79678f = false;
            C21591w.this.m85361s(appContext);
        }

        @Override // com.chaoxing.mobile.resource.C21586v.w
        /* renamed from: a */
        public void mo65711a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.w$b */
    public class b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Context val$context;

        public b(final Context val$context) {
            this.val$context = val$context;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C21591w.this.m85363u(this.val$context);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.w$c */
    public class c implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Iterator it = C21591w.this.f79674b.iterator();
            while (it.hasNext()) {
                d dVar = (d) it.next();
                if (dVar == null) {
                    it.remove();
                } else {
                    dVar.onUpdate();
                }
            }
            C21591w.this.f79677e = false;
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.w$d */
    public interface d {
        void onUpdate();
    }

    /* renamed from: h */
    public final void m85351h() {
        this.f79680h = true;
        f79672k.clear();
        Iterator<Folder> it = this.f79675c.iterator();
        while (it.hasNext()) {
            FolderInfo folderInfo = it.next().getFolderInfo();
            f79672k.put(Long.valueOf(folderInfo.getCfid()), Integer.valueOf(m85352i(folderInfo.getCfid())));
        }
        this.f79680h = false;
    }

    /* renamed from: m */
    public final Folder m85356m(Folder rootFolder, long cfId) {
        if (rootFolder == null) {
            return null;
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.add(rootFolder);
        while (arrayDeque.size() != 0) {
            Folder folder = (Folder) arrayDeque.poll();
            if (folder.getFolderInfo().getCfid() == cfId) {
                return folder;
            }
            if (folder.getSubList() != null && !folder.getSubList().isEmpty()) {
                Iterator<Folder> it = folder.getSubList().iterator();
                while (it.hasNext()) {
                    arrayDeque.add(it.next());
                }
            }
        }
        return null;
    }

    /* renamed from: u */
    public final synchronized void m85363u(Context context) {
        m85354k();
        m85360r();
        m85353j(context, this.f79676d);
        m85351h();
        f79671j.post(new c());
    }

    /* renamed from: n */
    public static C21591w m85350n() {
        if (f79670i == null) {
            synchronized (C21591w.class) {
                try {
                    if (f79670i == null) {
                        f79670i = new C21591w();
                    }
                } finally {
                }
            }
        }
        return f79670i;
    }

    /* renamed from: i */
    public final int m85352i(long cfId) {
        Folder folderM85356m = m85356m(this.f79676d, cfId);
        int resourceCount = 0;
        if (folderM85356m != null) {
            ArrayDeque arrayDeque = new ArrayDeque();
            arrayDeque.add(folderM85356m);
            while (arrayDeque.size() != 0) {
                Folder folder = (Folder) arrayDeque.poll();
                resourceCount += folder.getResourceCount();
                if (folder.getSubList() != null && !folder.getSubList().isEmpty()) {
                    for (Folder folder2 : folder.getSubList()) {
                        if (folder2 != null) {
                            arrayDeque.add(folder2);
                        }
                    }
                }
            }
        }
        return resourceCount;
    }

    /* renamed from: k */
    public final void m85354k() {
        this.f79676d = new Folder();
        FolderInfo folderInfo = new FolderInfo();
        Resource resource = new Resource();
        resource.setCfid(-2L);
        this.f79676d.setResource(resource);
        folderInfo.setCfid(-1L);
        this.f79676d.setFolderInfo(folderInfo);
    }

    /* renamed from: l */
    public Folder m85355l(long cfid) {
        if (this.f79676d == null) {
            return null;
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.add(this.f79676d);
        while (arrayDeque.size() != 0) {
            Folder folder = (Folder) arrayDeque.poll();
            if (folder.getFolderInfo().getCfid() == cfid) {
                return folder;
            }
            if (folder.getSubList() != null && !folder.getSubList().isEmpty()) {
                Iterator<Folder> it = folder.getSubList().iterator();
                while (it.hasNext()) {
                    arrayDeque.add(it.next());
                }
            }
        }
        return null;
    }

    /* renamed from: o */
    public int m85357o(long cfId) {
        Integer num;
        if (this.f79680h || (num = f79672k.get(Long.valueOf(cfId))) == null) {
            return 0;
        }
        return num.intValue();
    }

    /* renamed from: p */
    public final void m85358p(Context context, Folder parent) {
        for (Folder folder : this.f79675c) {
            if (folder.getResource().getCfid() == parent.getFolderInfo().getCfid()) {
                folder.setResourceCount(m85359q(context, folder).size());
                if (parent.getSubList() == null) {
                    parent.setSubList(new ArrayList());
                }
                parent.getSubList().add(folder);
            }
        }
    }

    /* renamed from: q */
    public final List<Resource> m85359q(Context context, Folder folder) {
        ArrayList arrayList = new ArrayList();
        List<Resource> listM155421u = C37773j.m155402w(context).m155421u(AccountManager.m97946E().m97969F().getUid(), folder.getFolderInfo().getCfid());
        if (listM155421u != null && !listM155421u.isEmpty()) {
            for (Resource resource : listM155421u) {
                if (!C26117w.m106852d(resource.getCataid(), "100000017")) {
                    arrayList.add(resource);
                }
            }
        }
        return arrayList;
    }

    /* renamed from: r */
    public final void m85360r() {
        this.f79675c = new ArrayList();
        for (Resource resource : this.f79673a) {
            if (C26117w.m106852d(resource.getCataid(), "100000017")) {
                Folder folder = new Folder();
                folder.setResource(resource);
                folder.setFolderInfo(ResourceClassBridge.m82692k(resource));
                this.f79675c.add(folder);
            }
        }
    }

    /* renamed from: s */
    public void m85361s(final Context context) {
        if (this.f79677e) {
            this.f79678f = true;
        } else {
            this.f79677e = true;
            C21586v.m85230F().m85261P(context, this.f79679g);
        }
    }

    /* renamed from: t */
    public final void m85362t(final Context context) {
        new Thread(new b(context)).start();
    }

    /* renamed from: v */
    public void m85364v(d onMessageUpdatedListener) {
        this.f79674b.remove(onMessageUpdatedListener);
    }

    /* renamed from: w */
    public void m85365w(d onMessageUpdatedListener) {
        this.f79674b.add(onMessageUpdatedListener);
    }

    /* renamed from: j */
    public final void m85353j(Context context, Folder parent) {
        m85358p(context, parent);
        List<Folder> subList = parent.getSubList();
        if (subList != null && !subList.isEmpty()) {
            Iterator<Folder> it = parent.getSubList().iterator();
            while (it.hasNext()) {
                m85353j(context, it.next());
            }
        }
    }
}
