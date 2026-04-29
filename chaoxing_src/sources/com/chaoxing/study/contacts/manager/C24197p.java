package com.chaoxing.study.contacts.manager;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.common.C10880b;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.C24201q;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.InterfaceC24198n;
import com.fanzhou.p294to.TDataListNew;
import com.fanzhou.task.C26058b;
import com.fanzhou.task.InterfaceC26057a;
import com.fanzhou.util.C26116v;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import de.C32518b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import ms.C37809d;
import p693js.C35189c;
import p951t.C40111a;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.study.contacts.manager.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C24197p extends C10880b {

    /* renamed from: e */
    public static final String f91111e = "UserLoadManager";

    /* renamed from: f */
    public static C24197p f91112f = null;

    /* renamed from: g */
    public static final int f91113g = 1;

    /* renamed from: h */
    public static final int f91114h = 60000;

    /* renamed from: b */
    public List<i> f91115b;

    /* renamed from: c */
    public Handler f91116c;

    /* renamed from: d */
    public String f91117d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.manager.p$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$event;
        final /* synthetic */ List val$listNeedLoad;
        final /* synthetic */ InterfaceC26057a val$listener;
        final /* synthetic */ g val$loadHolder;
        final /* synthetic */ String val$uids;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.study.contacts.manager.p$a$a, reason: collision with other inner class name */
        public class C42175a implements Observer<C32518b<TDataListNew<ContactPersonInfo>>> {
            public C42175a() {
            }

            @Override // androidx.lifecycle.Observer
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onChanged(@Nullable C32518b<TDataListNew<ContactPersonInfo>> tMsgListApiResponse) {
                if (!tMsgListApiResponse.m132375f()) {
                    C6335d.m22919d().m23008u().mo22909i(C24197p.f91111e, "getPersonsByPostNew.. onChanged = " + tMsgListApiResponse.f125853a);
                    g.m98608d(a.this.val$loadHolder);
                    TDataListNew<ContactPersonInfo> tDataListNew = tMsgListApiResponse.f125855c;
                    if (tDataListNew != null) {
                        if (tDataListNew.getResult() == 1) {
                            List<ContactPersonInfo> data = tDataListNew.getData();
                            if (data != null && !data.isEmpty()) {
                                a.this.val$loadHolder.f91139c.addAll(data);
                            }
                        } else {
                            C6335d.m22919d().m23008u().mo22907e(C24197p.f91111e, "getPersonsByPostNew error = " + tDataListNew.getErrorMsg());
                        }
                    }
                    if (a.this.val$loadHolder.f91138b == a.this.val$loadHolder.f91137a) {
                        a aVar = a.this;
                        C24197p.this.m98595v(8, aVar.val$loadHolder.f91139c, a.this.val$listener);
                    }
                    for (i iVar : a.this.val$listNeedLoad) {
                        iVar.m98616g(false);
                        iVar.m98615f(iVar.m98611b() + 1);
                        iVar.m98614e(System.currentTimeMillis());
                    }
                }
            }
        }

        public a(final String val$event, final String val$uids, final g val$loadHolder, final InterfaceC26057a val$listener, final List val$listNeedLoad) {
            this.val$event = val$event;
            this.val$uids = val$uids;
            this.val$loadHolder = val$loadHolder;
            this.val$listener = val$listener;
            this.val$listNeedLoad = val$listNeedLoad;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C37809d.m155495o(this.val$event, this.val$uids, "", new C42175a());
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.manager.p$b */
    public class b implements InterfaceC40499d<Void> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC26057a f91119a;

        /* renamed from: b */
        public final /* synthetic */ List f91120b;

        public b(final InterfaceC26057a val$listener, final List val$list) {
            this.f91119a = val$listener;
            this.f91120b = val$list;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Void aVoid) {
            InterfaceC26057a interfaceC26057a = this.f91119a;
            if (interfaceC26057a != null) {
                interfaceC26057a.onPostExecute(this.f91120b);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.manager.p$c */
    public class c implements InterfaceC40498c<Void> {

        /* renamed from: a */
        public final /* synthetic */ int f91122a;

        /* renamed from: b */
        public final /* synthetic */ List f91123b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.study.contacts.manager.p$c$a */
        public class a implements InterfaceC40499d<List<ContactPersonInfo>> {
            public a() {
            }

            @Override // p985ud.InterfaceC40499d
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onComplete(List<ContactPersonInfo> insertSuccessData) {
                if (insertSuccessData == null || C24197p.this.f91115b == null) {
                    return;
                }
                C6335d.m22919d().m23008u().mo22909i(C24197p.f91111e, "insertAll onComplete = " + C24197p.this.f91115b.size() + ",insertSuccessDa s713=" + insertSuccessData.size());
                for (ContactPersonInfo contactPersonInfo : insertSuccessData) {
                    contactPersonInfo.setCata(8);
                    int i11 = 0;
                    while (true) {
                        if (i11 >= C24197p.this.f91115b.size()) {
                            break;
                        }
                        i iVar = (i) C24197p.this.f91115b.get(i11);
                        if (iVar != null && TextUtils.equals(contactPersonInfo.getUid(), iVar.m98612c())) {
                            C24197p.this.f91115b.remove(i11);
                            C6335d.m22919d().m23008u().mo22909i(C24197p.f91111e, "remove = " + contactPersonInfo.getUid());
                            break;
                        }
                        i11++;
                    }
                    C24201q.m98625c().m98633i(contactPersonInfo);
                }
                C6335d.m22919d().m23008u().mo22909i(C24197p.f91111e, "insertAll onComplete end = " + C24197p.this.f91115b.size());
            }

            @Override // p985ud.InterfaceC40499d
            public void onError(Throwable throwable) {
            }
        }

        public c(final int val$cata, final List val$list) {
            this.f91122a = val$cata;
            this.f91123b = val$list;
        }

        /* renamed from: a */
        public Void m98599a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C35189c.m139842N(C24197p.this.f36805a).m139913s0(this.f91122a, this.f91123b, new a());
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Void doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidM98599a = m98599a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidM98599a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.manager.p$d */
    public class d extends C26058b {

        /* renamed from: a */
        public final /* synthetic */ h f91126a;

        public d(final h val$lisenter) {
            this.f91126a = val$lisenter;
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            List list = (List) obj;
            if (list == null || list.isEmpty()) {
                this.f91126a.mo40633a();
            } else {
                this.f91126a.mo40634b((ContactPersonInfo) list.get(0));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.manager.p$e */
    public class e implements InterfaceC40499d<ContactPersonInfo> {

        /* renamed from: a */
        public final /* synthetic */ h f91128a;

        /* renamed from: b */
        public final /* synthetic */ String f91129b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.study.contacts.manager.p$e$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            /* renamed from: com.chaoxing.study.contacts.manager.p$e$a$a, reason: collision with other inner class name */
            public class C42176a implements Observer<C32518b<TDataListNew<ContactPersonInfo>>> {
                public C42176a() {
                }

                @Override // androidx.lifecycle.Observer
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public void onChanged(@Nullable C32518b<TDataListNew<ContactPersonInfo>> tMsgApiResponse) {
                    if (tMsgApiResponse.m132376g()) {
                        TDataListNew<ContactPersonInfo> tDataListNew = tMsgApiResponse.f125855c;
                        if (tDataListNew == null) {
                            e.this.f91128a.mo40633a();
                            return;
                        }
                        if (tDataListNew.getResult() == 1 && tDataListNew.getData() != null && tDataListNew.getData().size() > 0) {
                            ContactPersonInfo contactPersonInfo = tDataListNew.getData().get(0);
                            if (contactPersonInfo != null) {
                                C24201q.m98625c().m98633i(contactPersonInfo);
                                e.this.f91128a.mo40634b(contactPersonInfo);
                                contactPersonInfo.setCata(8);
                                C35189c.m139842N(C24197p.this.f36805a).m139925y0(contactPersonInfo);
                                return;
                            }
                            e.this.f91128a.mo40633a();
                            return;
                        }
                        e.this.f91128a.mo40633a();
                    }
                }
            }

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C37809d.m155495o(AccountManager.m97946E().m97969F().getPuid(), "", e.this.f91129b, new C42176a());
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public e(final h val$lisenter, final String val$puid) {
            this.f91128a = val$lisenter;
            this.f91129b = val$puid;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(ContactPersonInfo personInfo) {
            if (personInfo != null) {
                this.f91128a.mo40634b(personInfo);
            } else {
                this.f91128a.mo40633a();
                C24197p.this.f91116c.post(new a());
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.manager.p$f */
    public class f implements InterfaceC40499d<ContactPersonInfo> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f91132a;

        /* renamed from: b */
        public final /* synthetic */ String f91133b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.study.contacts.manager.p$f$a */
        public class a implements Observer<C32518b<TDataListNew<ContactPersonInfo>>> {

            /* renamed from: a */
            public final /* synthetic */ LiveData f91135a;

            public a(final LiveData val$liveData) {
                this.f91135a = val$liveData;
            }

            @Override // androidx.lifecycle.Observer
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onChanged(@Nullable C32518b<TDataListNew<ContactPersonInfo>> tMsgApiResponse) {
                if (!tMsgApiResponse.m132375f()) {
                    f.this.f91132a.removeSource(this.f91135a);
                    if (tMsgApiResponse.m132376g()) {
                        TDataListNew<ContactPersonInfo> tDataListNew = tMsgApiResponse.f125855c;
                        if (tDataListNew == null) {
                            f.this.f91132a.postValue(null);
                            return;
                        }
                        if (tDataListNew.getResult() == 1 && tDataListNew.getData() != null && tDataListNew.getData().size() > 0) {
                            ContactPersonInfo contactPersonInfo = tDataListNew.getData().get(0);
                            if (contactPersonInfo != null) {
                                C24201q.m98625c().m98633i(contactPersonInfo);
                                f.this.f91132a.postValue(contactPersonInfo);
                                contactPersonInfo.setCata(8);
                                C35189c.m139842N(C24197p.this.f36805a).m139925y0(contactPersonInfo);
                                return;
                            }
                            f.this.f91132a.postValue(contactPersonInfo);
                            return;
                        }
                        f.this.f91132a.postValue(null);
                    }
                }
            }
        }

        public f(final MediatorLiveData val$mediatorLiveData, final String val$puid) {
            this.f91132a = val$mediatorLiveData;
            this.f91133b = val$puid;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(ContactPersonInfo personInfo) {
            if (personInfo != null) {
                this.f91132a.postValue(personInfo);
            } else {
                LiveData<C32518b<TDataListNew<ContactPersonInfo>>> liveDataM155494n = C37809d.m155494n(AccountManager.m97946E().m97969F().getPuid(), "", this.f91133b);
                this.f91132a.addSource(liveDataM155494n, new a(liveDataM155494n));
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.manager.p$g */
    public class g {

        /* renamed from: a */
        public int f91137a;

        /* renamed from: b */
        public int f91138b;

        /* renamed from: c */
        public List<ContactPersonInfo> f91139c;

        public g() {
            this.f91137a = 0;
            this.f91138b = 0;
            this.f91139c = new ArrayList();
        }

        /* renamed from: b */
        public static /* synthetic */ int m98606b(g gVar) {
            int i11 = gVar.f91137a;
            gVar.f91137a = i11 + 1;
            return i11;
        }

        /* renamed from: d */
        public static /* synthetic */ int m98608d(g gVar) {
            int i11 = gVar.f91138b;
            gVar.f91138b = i11 + 1;
            return i11;
        }

        public /* synthetic */ g(C24197p c24197p, a aVar) {
            this();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.manager.p$h */
    public interface h {
        /* renamed from: a */
        void mo40633a();

        /* renamed from: b */
        void mo40634b(ContactPersonInfo personInfo);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.manager.p$i */
    public class i {

        /* renamed from: a */
        public String f91141a;

        /* renamed from: b */
        public int f91142b;

        /* renamed from: c */
        public long f91143c;

        /* renamed from: d */
        public boolean f91144d;

        public i() {
        }

        public /* synthetic */ i(C24197p c24197p, a aVar) {
            this();
        }

        /* renamed from: a */
        public long m98610a() {
            return this.f91143c;
        }

        /* renamed from: b */
        public int m98611b() {
            return this.f91142b;
        }

        /* renamed from: c */
        public String m98612c() {
            return this.f91141a;
        }

        /* renamed from: d */
        public boolean m98613d() {
            return this.f91144d;
        }

        /* renamed from: e */
        public void m98614e(long loadFailTime) {
            this.f91143c = loadFailTime;
        }

        /* renamed from: f */
        public void m98615f(int loadFailTimes) {
            this.f91142b = loadFailTimes;
        }

        /* renamed from: g */
        public void m98616g(boolean onLoadding) {
            this.f91144d = onLoadding;
        }

        /* renamed from: h */
        public void m98617h(String uid) {
            this.f91141a = uid;
        }
    }

    /* renamed from: s */
    public static void m98585s() {
        f91112f = null;
    }

    /* renamed from: l */
    public final List<i> m98587l(Collection<String> collUserIds) {
        ArrayList arrayList;
        if (collUserIds == null || collUserIds.isEmpty()) {
            return null;
        }
        synchronized (this.f91115b) {
            try {
                m98596w(collUserIds);
                arrayList = new ArrayList();
                long jCurrentTimeMillis = System.currentTimeMillis();
                for (int i11 = 0; i11 < this.f91115b.size(); i11++) {
                    i iVar = this.f91115b.get(i11);
                    if (iVar != null) {
                        if (jCurrentTimeMillis - iVar.m98610a() > 60000) {
                            iVar.m98615f(0);
                        }
                        if (!iVar.m98613d() && iVar.m98611b() < 1) {
                            arrayList.add(iVar);
                            iVar.m98616g(true);
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return arrayList;
    }

    /* renamed from: n */
    public LiveData<ContactPersonInfo> m98589n(final String puid) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        if (TextUtils.isEmpty(puid)) {
            return mediatorLiveData;
        }
        C40496a.m164886b().mo31222a(new InterfaceC40498c() { // from class: com.chaoxing.study.contacts.manager.n
            @Override // p985ud.InterfaceC40498c
            public final Object doInBackground() {
                return C35189c.m139842N(this.f91107a.f36805a).m139873P(puid);
            }
        }).mo31205b(new f(mediatorLiveData, puid));
        return mediatorLiveData;
    }

    /* renamed from: r */
    public void m98593r(Collection<String> collUserIds, final InterfaceC26057a listener) {
        m98591p(InterfaceC24198n.f91146a, collUserIds, listener);
    }

    /* renamed from: u */
    public void m98594u(List<ContactPersonInfo> list, final String kw2) {
        try {
            System.setProperty("java.util.Arrays.useLegacyMergeSort", C40111a.f146200j);
            Collections.sort(list, new Comparator() { // from class: com.chaoxing.study.contacts.manager.l
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return C26116v.m106844a(((ContactPersonInfo) obj).getFullpinyin()).compareTo(C26116v.m106844a(((ContactPersonInfo) obj2).getFullpinyin()));
                }
            });
            Collections.sort(list, new Comparator() { // from class: com.chaoxing.study.contacts.manager.m
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return C24197p.m98576c(kw2, (ContactPersonInfo) obj, (ContactPersonInfo) obj2);
                }
            });
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22908e(f91111e, "sortPerson error = ", e11);
        }
    }

    /* renamed from: v */
    public final void m98595v(int cata, final List<ContactPersonInfo> list, final InterfaceC26057a listener) {
        if (list == null || list.isEmpty()) {
            if (listener != null) {
                listener.onPostExecute(null);
            }
        } else {
            C6335d.m22919d().m23008u().mo22909i(f91111e, "updateContactPersonInfo list.size = " + list.size());
            C40496a.m164887c().mo31222a(new c(cata, list)).mo31205b(new b(listener, list));
        }
    }

    /* renamed from: w */
    public final void m98596w(Collection<String> collUserIds) {
        int i11;
        if (collUserIds == null || collUserIds.isEmpty()) {
            return;
        }
        for (String str : collUserIds) {
            if (!TextUtils.isEmpty(str)) {
                while (true) {
                    if (i11 >= this.f91115b.size()) {
                        i iVar = new i(this, null);
                        iVar.m98617h(str);
                        this.f91115b.add(iVar);
                        break;
                    }
                    i iVar2 = this.f91115b.get(i11);
                    i11 = (iVar2 == null || TextUtils.isEmpty(iVar2.m98612c()) || !TextUtils.equals(str, iVar2.m98612c())) ? i11 + 1 : 0;
                }
            }
        }
    }

    public C24197p(Context mContext, String puid) {
        super(mContext);
        this.f91115b = Collections.synchronizedList(new ArrayList());
        this.f91116c = new Handler(Looper.getMainLooper());
        this.f91117d = puid;
    }

    /* renamed from: c */
    public static /* synthetic */ int m98576c(String str, ContactPersonInfo contactPersonInfo, ContactPersonInfo contactPersonInfo2) {
        String strM106844a = C26116v.m106844a(contactPersonInfo.getName());
        String strM106844a2 = C26116v.m106844a(contactPersonInfo2.getName());
        String strM106844a3 = C26116v.m106844a(contactPersonInfo.getFullpinyin());
        String strM106844a4 = C26116v.m106844a(contactPersonInfo2.getFullpinyin());
        int iM98586t = m98586t(str, strM106844a, strM106844a2, strM106844a3, strM106844a4);
        if (iM98586t == 0) {
            return strM106844a3.compareTo(strM106844a4);
        }
        return iM98586t;
    }

    /* renamed from: k */
    public static C24197p m98584k(Context mContext) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        C24197p c24197p = f91112f;
        if (c24197p == null || !TextUtils.equals(c24197p.f91117d, puid)) {
            f91112f = new C24197p(mContext.getApplicationContext(), puid);
        }
        return f91112f;
    }

    /* renamed from: t */
    public static int m98586t(String kw2, String lhsTitle, String rhsTitle, String lhsFull, String rhsFull) {
        boolean z11;
        boolean z12;
        if (!TextUtils.isEmpty(kw2)) {
            if (lhsTitle.contains(kw2) && rhsTitle.contains(kw2)) {
                int iIndexOf = lhsTitle.indexOf(kw2);
                int iIndexOf2 = rhsTitle.indexOf(kw2);
                if (iIndexOf != 0 && iIndexOf2 == 0) {
                    return 1;
                }
                if (iIndexOf == 0 && iIndexOf2 != 0) {
                    return -1;
                }
                if (TextUtils.equals(kw2, lhsTitle) && !TextUtils.equals(kw2, rhsTitle)) {
                    return -1;
                }
                if (!TextUtils.equals(kw2, lhsTitle) && TextUtils.equals(kw2, rhsTitle)) {
                    return 1;
                }
                return lhsTitle.indexOf(kw2) - rhsTitle.indexOf(kw2);
            }
            if (lhsTitle.contains(kw2) && !rhsTitle.contains(kw2)) {
                return -1;
            }
            if (!lhsTitle.contains(kw2) && rhsTitle.contains(kw2)) {
                return 1;
            }
            String str = "";
            String strReplace = kw2.replace(" ", "");
            if (lhsTitle.replace(" ", "").contains(strReplace) && rhsTitle.replace(" ", "").contains(strReplace)) {
                int iIndexOf3 = lhsTitle.replace(" ", "").indexOf(strReplace);
                int iIndexOf4 = rhsTitle.replace(" ", "").indexOf(strReplace);
                if (iIndexOf3 != 0 && iIndexOf4 == 0) {
                    return 1;
                }
                if (iIndexOf3 == 0 && iIndexOf4 != 0) {
                    return -1;
                }
                if (TextUtils.equals(kw2, lhsTitle) && !TextUtils.equals(kw2, rhsTitle)) {
                    return -1;
                }
                if (!TextUtils.equals(kw2, lhsTitle) && TextUtils.equals(kw2, rhsTitle)) {
                    return 1;
                }
                return lhsTitle.replace(" ", "").indexOf(strReplace) - rhsTitle.replace(" ", "").indexOf(strReplace);
            }
            if (lhsTitle.replace(" ", "").contains(strReplace) && !rhsTitle.replace(" ", "").contains(strReplace)) {
                return -1;
            }
            if (!lhsTitle.replace(" ", "").contains(strReplace) && rhsTitle.replace(" ", "").contains(strReplace)) {
                return 1;
            }
            if (lhsFull.replace(" ", "").contains(strReplace) && rhsFull.replace(" ", "").contains(strReplace)) {
                int iIndexOf5 = lhsFull.replace(" ", "").indexOf(strReplace);
                int iIndexOf6 = rhsFull.replace(" ", "").indexOf(strReplace);
                if (iIndexOf5 != 0 && iIndexOf6 == 0) {
                    return 1;
                }
                if (iIndexOf5 == 0 && iIndexOf6 != 0) {
                    return -1;
                }
                if (lhsFull.replace(" ", "").length() <= iIndexOf5 + strReplace.length()) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (rhsFull.replace(" ", "").length() <= iIndexOf6 + strReplace.length()) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (z11 && !z12) {
                    return -1;
                }
                if (!z11 && z12) {
                    return 1;
                }
                String[] strArrSplit = lhsFull.split(" ");
                String[] strArrSplit2 = lhsFull.split(" ");
                String str2 = "";
                int i11 = 0;
                while (true) {
                    if (i11 < strArrSplit.length) {
                        str2 = strArrSplit[i11];
                        if (!TextUtils.isEmpty(str2) && str2.contains(strReplace)) {
                            break;
                        }
                        i11++;
                    } else {
                        i11 = 0;
                        break;
                    }
                }
                int i12 = 0;
                while (true) {
                    if (i12 < strArrSplit2.length) {
                        str = strArrSplit2[i12];
                        if (!TextUtils.isEmpty(str) && str.contains(strReplace)) {
                            break;
                        }
                        i12++;
                    } else {
                        i12 = 0;
                        break;
                    }
                }
                if (i11 < i12) {
                    return -1;
                }
                if (i11 > i12) {
                    return 1;
                }
                if (i11 == i12 && !TextUtils.equals(str2, str)) {
                    if (TextUtils.equals(str2, strReplace) && !TextUtils.equals(str, strReplace)) {
                        return -1;
                    }
                    if (!TextUtils.equals(str2, strReplace) && TextUtils.equals(str, strReplace)) {
                        return 1;
                    }
                }
            } else {
                if (lhsFull.replace(" ", "").contains(strReplace) && !rhsFull.replace(" ", "").contains(strReplace)) {
                    return -1;
                }
                if (!lhsFull.replace(" ", "").contains(strReplace) && rhsFull.replace(" ", "").contains(strReplace)) {
                    return 1;
                }
            }
        }
        return 0;
    }

    /* renamed from: m */
    public void m98588m(String event, String uid, final h lisenter) {
        if (!TextUtils.isEmpty(uid) && lisenter != null) {
            ContactPersonInfo contactPersonInfoM139874Q = C35189c.m139842N(this.f36805a).m139874Q(uid);
            if (contactPersonInfoM139874Q != null) {
                lisenter.mo40634b(contactPersonInfoM139874Q);
                return;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(uid);
            m98591p(event, arrayList, new d(lisenter));
        }
    }

    /* renamed from: o */
    public void m98590o(final String puid, final h lisenter) {
        if (!TextUtils.isEmpty(puid) && lisenter != null) {
            C6335d.m22919d().m23008u().mo22909i(f91111e, "loadPersonByPuid = " + puid);
            C40496a.m164886b().mo31222a(new InterfaceC40498c() { // from class: com.chaoxing.study.contacts.manager.o
                @Override // p985ud.InterfaceC40498c
                public final Object doInBackground() {
                    return C35189c.m139842N(this.f91109a.f36805a).m139873P(puid);
                }
            }).mo31205b(new e(lisenter, puid));
        }
    }

    /* renamed from: p */
    public void m98591p(String event, Collection<String> collUserIds, final InterfaceC26057a listener) {
        C6335d.m22919d().m23008u().mo22909i(f91111e, "loadUsersFromWeb 2 agrs...");
        a aVar = null;
        if (collUserIds != null && !collUserIds.isEmpty()) {
            List<i> listM98587l = m98587l(collUserIds);
            if (listM98587l != null && !listM98587l.isEmpty()) {
                g gVar = new g(this, aVar);
                ArrayList arrayList = new ArrayList();
                Iterator<i> it = listM98587l.iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next());
                    if (arrayList.size() == 1000) {
                        m98592q(event, arrayList, listener, gVar);
                        arrayList = new ArrayList();
                    }
                }
                if (!arrayList.isEmpty()) {
                    m98592q(event, arrayList, listener, gVar);
                    return;
                }
                return;
            }
            if (listener != null) {
                listener.onPostExecute(null);
                return;
            }
            return;
        }
        if (listener != null) {
            listener.onPostExecute(null);
        }
    }

    /* renamed from: q */
    public void m98592q(String event, final List<i> listNeedLoad, final InterfaceC26057a listener, final g loadHolder) {
        C6335d.m22919d().m23008u().mo22909i(f91111e, "loadUsersFromWeb...");
        g.m98606b(loadHolder);
        StringBuilder sb2 = new StringBuilder();
        String uid = AccountManager.m97946E().m97969F().getUid();
        if (listNeedLoad != null && listNeedLoad.size() > 0) {
            for (i iVar : listNeedLoad) {
                if (iVar != null && !TextUtils.isEmpty(iVar.m98612c())) {
                    if (iVar.m98612c().startsWith(uid + "/")) {
                        sb2.append(uid);
                        sb2.append(",");
                    } else {
                        sb2.append(iVar.m98612c());
                        sb2.append(",");
                    }
                }
            }
        }
        this.f91116c.post(new a(event, sb2.toString(), loadHolder, listener, listNeedLoad));
    }
}
