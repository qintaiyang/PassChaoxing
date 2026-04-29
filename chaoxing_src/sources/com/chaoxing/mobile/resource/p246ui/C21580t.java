package com.chaoxing.mobile.resource.p246ui;

import android.content.Context;
import android.os.Handler;
import androidx.lifecycle.LifecycleOwner;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.app.AppInfo;
import com.chaoxing.mobile.resource.C21225i;
import com.chaoxing.mobile.resource.Folder;
import com.chaoxing.mobile.resource.FolderInfo;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.ResourceClassBridge;
import com.chaoxing.mobile.resource.flower.C21125h;
import com.chaoxing.mobile.resource.flower.SubFlowerData;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.p294to.TMsgList;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.resource.ui.t */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C21580t {

    /* renamed from: f */
    public static C21580t f79397f;

    /* renamed from: c */
    public Folder f79400c;

    /* renamed from: e */
    public Handler f79402e = new Handler();

    /* renamed from: a */
    public ArrayList<Resource> f79398a = new ArrayList<>();

    /* renamed from: d */
    public List<Folder> f79401d = new ArrayList();

    /* renamed from: b */
    public ArrayList<SubFlowerData> f79399b = new ArrayList<>();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.t$a */
    public class a implements InterfaceC40499d<TMsgList<Resource>> {

        /* renamed from: a */
        public final /* synthetic */ Context f79403a;

        /* renamed from: b */
        public final /* synthetic */ g f79404b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.resource.ui.t$a$a, reason: collision with other inner class name */
        public class RunnableC42137a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ TMsgList val$list;

            public RunnableC42137a(final TMsgList val$list) {
                this.val$list = val$list;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                g gVar = a.this.f79404b;
                if (gVar != null) {
                    gVar.mo84453a(this.val$list);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public a(final Context val$mContext, final g val$callBack) {
            this.f79403a = val$mContext;
            this.f79404b = val$callBack;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(TMsgList<Resource> list) {
            if (list != null) {
                if (list.getResult() == 1 && list.getMsg() != null) {
                    List listM85138j = C21580t.this.m85138j(list.getMsg());
                    C21580t.this.f79398a.clear();
                    C21580t.this.f79398a.addAll(listM85138j);
                    list.getMsg().clear();
                    list.getMsg().addAll(listM85138j);
                    C21580t.this.m85150w(this.f79403a);
                }
                C21580t.this.f79402e.post(new RunnableC42137a(list));
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ui.t$b */
    public class b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Context val$context;

        public b(final Context val$context) {
            this.val$context = val$context;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C21580t.this.m85151x(this.val$context);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.t$c */
    public class c extends Thread {
        final /* synthetic */ g val$callBack;
        final /* synthetic */ long[] val$folders;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.resource.ui.t$c$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ List val$resourceList;

            public a(final List val$resourceList) {
                this.val$resourceList = val$resourceList;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (c.this.val$callBack != null) {
                    TMsgList<Resource> tMsgList = new TMsgList<>();
                    tMsgList.setResult(1);
                    tMsgList.setMsg(this.val$resourceList);
                    c.this.val$callBack.mo84453a(tMsgList);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public c(final long[] val$folders, final g val$callBack) {
            this.val$folders = val$folders;
            this.val$callBack = val$callBack;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            C21580t.this.f79402e.post(new a(C21580t.this.m85141n(this.val$folders)));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.t$d */
    public class d implements C21125h.d {

        /* renamed from: a */
        public final /* synthetic */ C21125h.d f79406a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.resource.ui.t$d$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ List val$subjectFlowers;

            public a(final List val$subjectFlowers) {
                this.val$subjectFlowers = val$subjectFlowers;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C21125h.d dVar = d.this.f79406a;
                if (dVar != null) {
                    dVar.mo83488b(this.val$subjectFlowers);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.resource.ui.t$d$b */
        public class b implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ String val$errorMsg;

            public b(final String val$errorMsg) {
                this.val$errorMsg = val$errorMsg;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C21125h.d dVar = d.this.f79406a;
                if (dVar != null) {
                    dVar.mo83487a(this.val$errorMsg);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public d(final C21125h.d val$listener) {
            this.f79406a = val$listener;
        }

        @Override // com.chaoxing.mobile.resource.flower.C21125h.d
        /* renamed from: a */
        public void mo83487a(String errorMsg) {
            C21580t.this.f79402e.post(new b(errorMsg));
        }

        @Override // com.chaoxing.mobile.resource.flower.C21125h.d
        /* renamed from: b */
        public void mo83488b(List<SubFlowerData> subjectFlowers) {
            C21580t.this.f79399b.addAll(subjectFlowers);
            C21580t.this.f79402e.post(new a(subjectFlowers));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.t$e */
    public class e extends Thread {
        final /* synthetic */ f val$callback;
        final /* synthetic */ List val$resource;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.resource.ui.t$e$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ ArrayList val$flowerList;

            public a(final ArrayList val$flowerList) {
                this.val$flowerList = val$flowerList;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                f fVar = e.this.val$callback;
                if (fVar != null) {
                    fVar.mo84454a(this.val$flowerList);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public e(final List val$resource, final f val$callback) {
            this.val$resource = val$resource;
            this.val$callback = val$callback;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            ArrayList arrayList = new ArrayList();
            if (C21580t.this.f79399b != null && this.val$resource != null) {
                for (int i11 = 0; i11 < this.val$resource.size(); i11++) {
                    for (int i12 = 0; i12 < C21580t.this.f79399b.size(); i12++) {
                        if (((Resource) this.val$resource.get(i11)).getKey().equals(((SubFlowerData) C21580t.this.f79399b.get(i12)).getKey())) {
                            arrayList.add((SubFlowerData) C21580t.this.f79399b.get(i12));
                        }
                    }
                }
            }
            C21580t.this.f79402e.post(new a(arrayList));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.t$f */
    public interface f {
        /* renamed from: a */
        void mo84454a(List<SubFlowerData> flowerList);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.t$g */
    public interface g {
        /* renamed from: a */
        void mo84453a(TMsgList<Resource> result);
    }

    /* renamed from: x */
    public final synchronized void m85151x(Context context) {
        m85137i();
        m85149v();
        m85136h(context, this.f79400c);
    }

    /* renamed from: m */
    public static C21580t m85134m() {
        if (f79397f == null) {
            f79397f = new C21580t();
        }
        return f79397f;
    }

    /* renamed from: g */
    public void m85135g() {
        ArrayList<Resource> arrayList = this.f79398a;
        if (arrayList != null && !arrayList.isEmpty()) {
            this.f79398a.clear();
        }
        f79397f = null;
    }

    /* renamed from: i */
    public final void m85137i() {
        this.f79400c = new Folder();
        FolderInfo folderInfo = new FolderInfo();
        Resource resource = new Resource();
        resource.setCfid(-2L);
        this.f79400c.setResource(resource);
        folderInfo.setCfid(-1L);
        this.f79400c.setFolderInfo(folderInfo);
    }

    /* renamed from: j */
    public final List<Resource> m85138j(List<Resource> resourceList) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(resourceList);
        return arrayList;
    }

    /* renamed from: k */
    public Folder m85139k(Folder rootFolder, long cfId) {
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.add(rootFolder);
        while (arrayDeque.size() != 0) {
            try {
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
            } catch (Exception e11) {
                e11.printStackTrace();
                return null;
            }
        }
        return null;
    }

    /* renamed from: l */
    public void m85140l(List<Resource> resource, f callback) {
        new e(resource, callback).start();
    }

    /* renamed from: o */
    public void m85142o(g callBack, long... folders) {
        new c(folders, callBack).start();
    }

    /* renamed from: p */
    public int m85143p(long cfId) {
        if (this.f79400c == null) {
            m85137i();
        }
        Folder folderM85139k = m85139k(this.f79400c, cfId);
        int resourceCount = 0;
        if (folderM85139k == null) {
            return 0;
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.add(folderM85139k);
        while (arrayDeque.size() != 0) {
            Folder folder = (Folder) arrayDeque.poll();
            resourceCount += folder.getResourceCount();
            if (folder.getSubList() != null && !folder.getSubList().isEmpty()) {
                Iterator<Folder> it = folder.getSubList().iterator();
                while (it.hasNext()) {
                    arrayDeque.add(it.next());
                }
            }
        }
        return resourceCount;
    }

    /* renamed from: q */
    public final void m85144q(Context context, Folder parent) {
        for (Folder folder : this.f79401d) {
            if (folder.getResource().getCfid() == parent.getFolderInfo().getCfid()) {
                folder.setResourceCount(m85145r(context, folder).size());
                if (parent.getSubList() == null) {
                    parent.setSubList(new ArrayList());
                }
                parent.getSubList().add(folder);
            }
        }
    }

    /* renamed from: r */
    public final List<Resource> m85145r(Context context, Folder folder) {
        ArrayList arrayList = new ArrayList();
        ArrayList<Resource> arrayList2 = this.f79398a;
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            Iterator<Resource> it = this.f79398a.iterator();
            while (it.hasNext()) {
                Resource next = it.next();
                if (!C26117w.m106852d(next.getCataid(), "100000017") && next.getCfid() == folder.getFolderInfo().getCfid()) {
                    arrayList.add(next);
                }
            }
        }
        return arrayList;
    }

    /* renamed from: s */
    public ArrayList<Resource> m85146s() {
        return this.f79398a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: t */
    public void m85147t(String uid, String puid, final Context mContext, g callBack) {
        new C21225i(AccountManager.m97946E().m97969F()).m83804d((LifecycleOwner) mContext, C21883s.m86821P4(uid, puid), new a(mContext, callBack));
    }

    /* renamed from: v */
    public final void m85149v() {
        this.f79401d = new ArrayList();
        Iterator<Resource> it = this.f79398a.iterator();
        while (it.hasNext()) {
            Resource next = it.next();
            if (C26117w.m106852d(next.getCataid(), "100000017")) {
                Folder folder = new Folder();
                folder.setResource(next);
                folder.setFolderInfo(ResourceClassBridge.m82692k(next));
                this.f79401d.add(folder);
            }
        }
    }

    /* renamed from: w */
    public final void m85150w(final Context context) {
        new Thread(new b(context)).start();
    }

    /* renamed from: h */
    public final void m85136h(Context context, Folder parent) {
        m85144q(context, parent);
        List<Folder> subList = parent.getSubList();
        if (subList != null && !subList.isEmpty()) {
            Iterator<Folder> it = parent.getSubList().iterator();
            while (it.hasNext()) {
                m85136h(context, it.next());
            }
        }
    }

    /* renamed from: n */
    public ArrayList<Resource> m85141n(long... folders) {
        ArrayList<Resource> arrayListM85146s = m85146s();
        if (arrayListM85146s == null) {
            return null;
        }
        ArrayList<Resource> arrayList = new ArrayList<>();
        for (Resource resource : arrayListM85146s) {
            boolean z11 = false;
            for (long j11 : folders) {
                if (resource.getCfid() == j11) {
                    z11 = true;
                }
            }
            if (z11) {
                if (C26117w.m106852d(resource.getCataid(), "100000001")) {
                    if (((AppInfo) resource.getContents()) != null) {
                        arrayList.add(resource);
                    }
                } else {
                    arrayList.add(resource);
                }
            }
        }
        return arrayList;
    }

    /* renamed from: u */
    public void m85148u(Context context, LifecycleOwner owner, C21125h.d listener) {
        ArrayList<Resource> arrayListM85146s = m85146s();
        if (arrayListM85146s != null && !arrayListM85146s.isEmpty()) {
            if (this.f79399b == null) {
                this.f79399b = new ArrayList<>();
            }
            new C21125h(context).m83482e(owner, arrayListM85146s, new d(listener));
        }
    }
}
