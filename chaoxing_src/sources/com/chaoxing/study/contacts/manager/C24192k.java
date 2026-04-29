package com.chaoxing.study.contacts.manager;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.common.C10880b;
import com.chaoxing.mobile.common.C10881c;
import com.chaoxing.ocr.p261ui.camera.C23470c;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.C24201q;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.InterfaceC24198n;
import com.fanzhou.p294to.TDataListNew;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import de.C32518b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import ms.C37809d;
import org.greenrobot.eventbus.EventBus;
import p693js.C35189c;
import p723ks.C37259d;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.study.contacts.manager.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C24192k extends C10880b {

    /* renamed from: h */
    public static final String f91058h = "UserInfoLoadManager";

    /* renamed from: i */
    public static C24192k f91059i = null;

    /* renamed from: j */
    public static Executor f91060j = C10881c.m41487g();

    /* renamed from: k */
    public static Executor f91061k = C10881c.m41481a();

    /* renamed from: l */
    public static final int f91062l = 1;

    /* renamed from: m */
    public static final int f91063m = 60000;

    /* renamed from: n */
    public static final int f91064n = 300;

    /* renamed from: o */
    public static final int f91065o = 2000;

    /* renamed from: p */
    public static final int f91066p = 1;

    /* renamed from: q */
    public static final int f91067q = 2;

    /* renamed from: b */
    public k f91068b;

    /* renamed from: c */
    public long f91069c;

    /* renamed from: d */
    public long f91070d;

    /* renamed from: e */
    public C35189c f91071e;

    /* renamed from: f */
    public MutableLiveData<List<ContactPersonInfo>> f91072f;

    /* renamed from: g */
    public Handler f91073g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.manager.k$a */
    public class a extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            String str;
            NBSRunnableInstrumentation.preRunMethod(this);
            Object obj = msg.obj;
            if (obj instanceof String) {
                str = (String) obj;
            } else {
                str = null;
            }
            int i11 = msg.what;
            if (i11 != 1) {
                if (i11 == 2) {
                    if (TextUtils.isEmpty(str)) {
                        str = "UserInfoLoadManager.HANDLER_LOAD_IN_WEB";
                    }
                    C24192k.this.m98536q(str);
                }
            } else {
                if (TextUtils.isEmpty(str)) {
                    str = "UserInfoLoadManager.HANDLER_LOAD_IN_DB";
                }
                C24192k.this.m98535p(str);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.manager.k$b */
    public class b implements Observer<List<ContactPersonInfo>> {

        /* renamed from: a */
        public final /* synthetic */ MutableLiveData f91074a;

        /* renamed from: b */
        public final /* synthetic */ List f91075b;

        public b(final MutableLiveData val$liveData, final List val$listUid) {
            this.f91074a = val$liveData;
            this.f91075b = val$listUid;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<ContactPersonInfo> contactPersonInfos) {
            if (!this.f91074a.hasObservers()) {
                C24192k.this.f91072f.removeObserver(this);
                return;
            }
            ArrayList arrayList = new ArrayList(contactPersonInfos);
            ArrayList arrayList2 = new ArrayList();
            int i11 = 0;
            while (i11 < this.f91075b.size()) {
                String str = (String) this.f91075b.get(i11);
                int i12 = 0;
                while (true) {
                    if (i12 < arrayList.size()) {
                        ContactPersonInfo contactPersonInfo = (ContactPersonInfo) arrayList.get(i12);
                        if (TextUtils.equals(str, contactPersonInfo.getUid())) {
                            arrayList2.add(contactPersonInfo);
                            arrayList.remove(i12);
                            this.f91075b.remove(i11);
                            i11--;
                            break;
                        }
                        i12++;
                    }
                }
                i11++;
            }
            if (!arrayList2.isEmpty()) {
                this.f91074a.postValue(arrayList2);
            }
            if (this.f91075b.isEmpty()) {
                C24192k.this.f91072f.removeObserver(this);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.manager.k$c */
    public class c implements Observer<List<ContactPersonInfo>> {

        /* renamed from: a */
        public final /* synthetic */ MutableLiveData f91077a;

        /* renamed from: b */
        public final /* synthetic */ List f91078b;

        public c(final MutableLiveData val$liveData, final List val$listPuid) {
            this.f91077a = val$liveData;
            this.f91078b = val$listPuid;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<ContactPersonInfo> contactPersonInfos) {
            if (!this.f91077a.hasObservers()) {
                C24192k.this.f91072f.removeObserver(this);
                return;
            }
            ArrayList arrayList = new ArrayList(contactPersonInfos);
            ArrayList arrayList2 = new ArrayList();
            int i11 = 0;
            while (i11 < this.f91078b.size()) {
                String str = (String) this.f91078b.get(i11);
                int i12 = 0;
                while (true) {
                    if (i12 < arrayList.size()) {
                        ContactPersonInfo contactPersonInfo = (ContactPersonInfo) arrayList.get(i12);
                        if (TextUtils.equals(str, contactPersonInfo.getPuid())) {
                            arrayList2.add(contactPersonInfo);
                            arrayList.remove(i12);
                            this.f91078b.remove(i11);
                            i11--;
                            break;
                        }
                        i12++;
                    }
                }
                i11++;
            }
            if (!arrayList2.isEmpty()) {
                this.f91077a.postValue(arrayList2);
            }
            if (this.f91078b.isEmpty()) {
                C24192k.this.f91072f.removeObserver(this);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.manager.k$d */
    public class d implements Observer<List<ContactPersonInfo>> {

        /* renamed from: a */
        public final /* synthetic */ MutableLiveData f91080a;

        /* renamed from: b */
        public final /* synthetic */ String f91081b;

        public d(final MutableLiveData val$liveData, final String val$uid) {
            this.f91080a = val$liveData;
            this.f91081b = val$uid;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<ContactPersonInfo> contactPersonInfos) {
            if (!this.f91080a.hasObservers()) {
                C24192k.this.f91072f.removeObserver(this);
                return;
            }
            ArrayList arrayList = new ArrayList(contactPersonInfos);
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                ContactPersonInfo contactPersonInfo = (ContactPersonInfo) arrayList.get(i11);
                if (TextUtils.equals(this.f91081b, contactPersonInfo.getUid())) {
                    this.f91080a.postValue(contactPersonInfo);
                    C24192k.this.f91072f.removeObserver(this);
                    return;
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.manager.k$e */
    public class e implements Observer<List<ContactPersonInfo>> {

        /* renamed from: a */
        public final /* synthetic */ MutableLiveData f91083a;

        /* renamed from: b */
        public final /* synthetic */ String f91084b;

        public e(final MutableLiveData val$liveData, final String val$puid) {
            this.f91083a = val$liveData;
            this.f91084b = val$puid;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<ContactPersonInfo> contactPersonInfos) {
            if (!this.f91083a.hasObservers()) {
                C24192k.this.f91072f.removeObserver(this);
                return;
            }
            ArrayList arrayList = new ArrayList(contactPersonInfos);
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                ContactPersonInfo contactPersonInfo = (ContactPersonInfo) arrayList.get(i11);
                if (TextUtils.equals(this.f91084b, contactPersonInfo.getPuid())) {
                    this.f91083a.postValue(contactPersonInfo);
                    C24192k.this.f91072f.removeObserver(this);
                    return;
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.manager.k$f */
    public class f implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$event;
        final /* synthetic */ List val$listNeedLoad;

        public f(final List val$listNeedLoad, final String val$event) {
            this.val$listNeedLoad = val$listNeedLoad;
            this.val$event = val$event;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ArrayList arrayList = new ArrayList(this.val$listNeedLoad);
            ArrayList arrayList2 = new ArrayList();
            for (int size = this.val$listNeedLoad.size() - 1; size >= 0; size--) {
                j jVar = (j) this.val$listNeedLoad.get(size);
                if (!TextUtils.isEmpty(jVar.f91098a)) {
                    arrayList2.add(jVar.f91098a);
                    this.val$listNeedLoad.remove(size);
                }
            }
            List<ContactPersonInfo> listM139879V = C24192k.this.f91071e.m139879V(arrayList2);
            if (listM139879V != null && !listM139879V.isEmpty()) {
                C24192k.this.f91072f.postValue(listM139879V);
                Iterator<ContactPersonInfo> it = listM139879V.iterator();
                while (it.hasNext()) {
                    C24201q.m98625c().m98633i(it.next());
                }
            }
            ArrayList arrayList3 = new ArrayList();
            for (int size2 = this.val$listNeedLoad.size() - 1; size2 >= 0; size2--) {
                j jVar2 = (j) this.val$listNeedLoad.get(size2);
                if (!TextUtils.isEmpty(jVar2.f91099b)) {
                    arrayList3.add(jVar2.f91099b);
                }
            }
            List<ContactPersonInfo> listM139878U = C24192k.this.f91071e.m139878U(arrayList3);
            if (listM139878U != null && !listM139878U.isEmpty()) {
                C24192k.this.f91072f.postValue(listM139878U);
                Iterator<ContactPersonInfo> it2 = listM139878U.iterator();
                while (it2.hasNext()) {
                    C24201q.m98625c().m98633i(it2.next());
                }
            }
            C24192k.this.f91068b.m98566i(listM139879V);
            C24192k.this.f91068b.m98566i(listM139878U);
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                ((j) it3.next()).f91102e = 3;
            }
            C24192k.this.f91073g.sendMessageDelayed(C24192k.this.m98529j(this.val$event, 2), C23470c.f86893b);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.manager.k$g */
    public class g implements Observer<C32518b<TDataListNew<ContactPersonInfo>>> {

        /* renamed from: a */
        public final /* synthetic */ List f91086a;

        /* renamed from: b */
        public final /* synthetic */ List f91087b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.study.contacts.manager.k$g$a */
        public class a implements InterfaceC40498c<Object> {

            /* renamed from: a */
            public final /* synthetic */ List f91089a;

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            /* renamed from: com.chaoxing.study.contacts.manager.k$g$a$a, reason: collision with other inner class name */
            public class C42174a implements InterfaceC40499d<List<ContactPersonInfo>> {
                public C42174a() {
                }

                @Override // p985ud.InterfaceC40499d
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public void onComplete(List<ContactPersonInfo> insertSuccessData) {
                    if (insertSuccessData != null) {
                        C6335d.m22919d().m23008u().mo22909i(C24192k.f91058h, "insertAll713 = " + insertSuccessData.size());
                        for (ContactPersonInfo contactPersonInfo : insertSuccessData) {
                            contactPersonInfo.setCata(8);
                            C24201q.m98625c().m98633i(contactPersonInfo);
                        }
                        C24192k.this.f91068b.m98566i(insertSuccessData);
                    }
                    C24192k.this.f91072f.postValue(a.this.f91089a);
                }

                @Override // p985ud.InterfaceC40499d
                public void onError(Throwable throwable) {
                    C24192k.this.f91072f.postValue(a.this.f91089a);
                }
            }

            public a(final List val$list) {
                this.f91089a = val$list;
            }

            @Override // p985ud.InterfaceC40498c
            public Object doInBackground() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C24192k.this.f91071e.m139913s0(8, this.f91089a, new C42174a());
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
        }

        public g(final List val$listNeedLoadUids, final List val$listNeedLoadPuids) {
            this.f91086a = val$listNeedLoadUids;
            this.f91087b = val$listNeedLoadPuids;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TDataListNew<ContactPersonInfo>> tMsgListApiResponse) {
            TDataListNew<ContactPersonInfo> tDataListNew;
            if (tMsgListApiResponse.m132376g()) {
                C6335d.m22919d().m23008u().mo22909i(C24192k.f91058h, "getPersonsByPostNew.. onChanged = " + tMsgListApiResponse.f125853a);
                TDataListNew<ContactPersonInfo> tDataListNew2 = tMsgListApiResponse.f125855c;
                if (tDataListNew2 != null) {
                    if (tDataListNew2.getResult() == 1) {
                        List<ContactPersonInfo> data = tDataListNew2.getData();
                        if (data != null && !data.isEmpty()) {
                            C40496a.m164886b().mo31222a(new a(data)).execute();
                        }
                    } else {
                        C6335d.m22919d().m23008u().mo22907e(C24192k.f91058h, "error = " + tDataListNew2.getErrorMsg());
                    }
                }
                ArrayList<j> arrayList = new ArrayList();
                List list = this.f91086a;
                if (list != null) {
                    arrayList.addAll(list);
                }
                List list2 = this.f91087b;
                if (list2 != null) {
                    arrayList.addAll(list2);
                }
                for (j jVar : arrayList) {
                    jVar.f91102e = 0;
                    j.m98553g(jVar);
                    jVar.f91101d = System.currentTimeMillis();
                }
                return;
            }
            if (tMsgListApiResponse.m132373d() && (tDataListNew = tMsgListApiResponse.f125855c) != null) {
                C6335d.m22919d().m23008u().mo22907e(C24192k.f91058h, "error = " + tDataListNew.getErrorMsg());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.manager.k$h */
    public class h implements InterfaceC40498c<Object> {

        /* renamed from: a */
        public final /* synthetic */ List f91092a;

        public h(final List val$list) {
            this.f91092a = val$list;
        }

        @Override // p985ud.InterfaceC40498c
        public Object doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C24192k.this.f91071e.m139906o0(8, this.f91092a, "loadUsersFromWebByUid");
            EventBus.getDefault().post(new C37259d(this.f91092a));
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.manager.k$i */
    public interface i {
        /* renamed from: a */
        void m98545a();

        /* renamed from: b */
        void m98546b(ContactPersonInfo personInfo);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.manager.k$j */
    public class j {

        /* renamed from: g */
        public static final int f91094g = 0;

        /* renamed from: h */
        public static final int f91095h = 2;

        /* renamed from: i */
        public static final int f91096i = 3;

        /* renamed from: j */
        public static final int f91097j = 4;

        /* renamed from: a */
        public String f91098a;

        /* renamed from: b */
        public String f91099b;

        /* renamed from: c */
        public int f91100c;

        /* renamed from: d */
        public long f91101d;

        /* renamed from: e */
        public int f91102e;

        public j() {
            this.f91102e = 0;
        }

        /* renamed from: g */
        public static /* synthetic */ int m98553g(j jVar) {
            int i11 = jVar.f91100c;
            jVar.f91100c = i11 + 1;
            return i11;
        }

        public /* synthetic */ j(C24192k c24192k, a aVar) {
            this();
        }
    }

    /* renamed from: t */
    public static void m98528t() {
        f91059i = null;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.manager.k$k */
    public class k {

        /* renamed from: a */
        public List<j> f91104a;

        public k() {
            this.f91104a = Collections.synchronizedList(new ArrayList());
        }

        /* renamed from: g */
        public final synchronized List<j> m98564g(int loadStatus, int newStatus) {
            ArrayList arrayList;
            try {
                arrayList = new ArrayList();
                long jCurrentTimeMillis = System.currentTimeMillis();
                for (int i11 = 0; i11 < this.f91104a.size(); i11++) {
                    j jVar = this.f91104a.get(i11);
                    if (jVar != null) {
                        if (jCurrentTimeMillis - jVar.f91101d > 60000) {
                            jVar.f91100c = 0;
                        }
                        if (jVar.f91102e == loadStatus && jVar.f91100c < 1) {
                            arrayList.add(jVar);
                            if (newStatus >= 0) {
                                jVar.f91102e = newStatus;
                            }
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
            return arrayList;
        }

        /* renamed from: h */
        public final synchronized void m98565h(ContactPersonInfo personInfo) {
            int i11 = 0;
            int i12 = 0;
            while (i11 < this.f91104a.size()) {
                try {
                    j jVar = this.f91104a.get(i11);
                    if (TextUtils.equals(jVar.f91098a, personInfo.getUid()) || TextUtils.equals(jVar.f91099b, personInfo.getPuid())) {
                        int i13 = i11 - 1;
                        this.f91104a.remove(i11);
                        i12++;
                        if (i12 == 2) {
                            return;
                        } else {
                            i11 = i13;
                        }
                    }
                    i11++;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        /* renamed from: i */
        public final synchronized void m98566i(List<ContactPersonInfo> personInfoList) {
            if (personInfoList != null) {
                if (!personInfoList.isEmpty()) {
                    for (int i11 = 0; i11 < personInfoList.size(); i11++) {
                        m98565h(personInfoList.get(i11));
                    }
                }
            }
        }

        /* renamed from: j */
        public final synchronized void m98567j(String puid) {
            for (int i11 = 0; i11 < this.f91104a.size(); i11++) {
                if (TextUtils.equals(this.f91104a.get(i11).f91099b, puid)) {
                    this.f91104a.remove(i11);
                    return;
                }
            }
        }

        /* renamed from: k */
        public final synchronized void m98568k(String uid) {
            for (int i11 = 0; i11 < this.f91104a.size(); i11++) {
                if (TextUtils.equals(this.f91104a.get(i11).f91098a, uid)) {
                    this.f91104a.remove(i11);
                    return;
                }
            }
        }

        /* renamed from: l */
        public final synchronized void m98569l(j userLoadBean) {
            this.f91104a.remove(userLoadBean);
        }

        /* renamed from: m */
        public final synchronized void m98570m(String puid) {
            for (int i11 = 0; i11 < this.f91104a.size(); i11++) {
                j jVar = this.f91104a.get(i11);
                if (jVar != null && !TextUtils.isEmpty(jVar.f91099b) && TextUtils.equals(puid, jVar.f91099b)) {
                    return;
                }
            }
            j jVar2 = new j(C24192k.this, null);
            jVar2.f91099b = puid;
            this.f91104a.add(jVar2);
        }

        /* renamed from: n */
        public final synchronized void m98571n(Collection<String> collPuids) {
            int i11;
            if (collPuids != null) {
                try {
                    if (!collPuids.isEmpty()) {
                        for (String str : collPuids) {
                            if (!TextUtils.isEmpty(str)) {
                                while (true) {
                                    if (i11 >= this.f91104a.size()) {
                                        j jVar = new j(C24192k.this, null);
                                        jVar.f91099b = str;
                                        this.f91104a.add(jVar);
                                        break;
                                    }
                                    j jVar2 = this.f91104a.get(i11);
                                    i11 = (jVar2 == null || TextUtils.isEmpty(jVar2.f91099b) || !TextUtils.equals(str, jVar2.f91099b)) ? i11 + 1 : 0;
                                }
                            }
                        }
                    }
                } finally {
                }
            }
        }

        /* renamed from: o */
        public final synchronized void m98572o(String uid) {
            for (int i11 = 0; i11 < this.f91104a.size(); i11++) {
                j jVar = this.f91104a.get(i11);
                if (jVar != null && !TextUtils.isEmpty(jVar.f91098a) && TextUtils.equals(uid, jVar.f91098a)) {
                    return;
                }
            }
            j jVar2 = new j(C24192k.this, null);
            jVar2.f91098a = uid;
            this.f91104a.add(jVar2);
        }

        /* renamed from: p */
        public final synchronized void m98573p(Collection<String> collUserIds) {
            int i11;
            if (collUserIds != null) {
                try {
                    if (!collUserIds.isEmpty()) {
                        for (String str : collUserIds) {
                            if (!TextUtils.isEmpty(str)) {
                                while (true) {
                                    if (i11 >= this.f91104a.size()) {
                                        j jVar = new j(C24192k.this, null);
                                        jVar.f91098a = str;
                                        this.f91104a.add(jVar);
                                        break;
                                    }
                                    j jVar2 = this.f91104a.get(i11);
                                    i11 = (jVar2 == null || TextUtils.isEmpty(jVar2.f91098a) || !TextUtils.equals(str, jVar2.f91098a)) ? i11 + 1 : 0;
                                }
                            }
                        }
                    }
                } finally {
                }
            }
        }

        public /* synthetic */ k(C24192k c24192k, a aVar) {
            this();
        }
    }

    /* renamed from: i */
    public static C24192k m98527i(Context mContext) {
        if (f91059i == null) {
            f91059i = new C24192k(mContext.getApplicationContext());
        }
        return f91059i;
    }

    /* renamed from: k */
    public LiveData<ContactPersonInfo> m98530k(String event, String puid) {
        MutableLiveData mutableLiveData = new MutableLiveData();
        if (TextUtils.isEmpty(puid)) {
            mutableLiveData.postValue(null);
            return mutableLiveData;
        }
        ContactPersonInfo contactPersonInfoM98631g = C24201q.m98625c().m98631g(puid);
        if (contactPersonInfoM98631g != null) {
            mutableLiveData.postValue(contactPersonInfoM98631g);
            return mutableLiveData;
        }
        mutableLiveData.postValue(null);
        this.f91068b.m98570m(puid);
        this.f91073g.sendMessageDelayed(m98529j(event, 1), 300L);
        this.f91072f.observeForever(new e(mutableLiveData, puid));
        return mutableLiveData;
    }

    /* renamed from: l */
    public LiveData<ContactPersonInfo> m98531l(String uid) {
        MutableLiveData mutableLiveData = new MutableLiveData();
        if (TextUtils.isEmpty(uid)) {
            mutableLiveData.postValue(null);
            return mutableLiveData;
        }
        ContactPersonInfo contactPersonInfoM98629e = C24201q.m98625c().m98629e(uid);
        if (contactPersonInfoM98629e != null) {
            mutableLiveData.postValue(contactPersonInfoM98629e);
            return mutableLiveData;
        }
        mutableLiveData.postValue(null);
        this.f91068b.m98572o(uid);
        this.f91073g.sendEmptyMessageDelayed(1, 300L);
        this.f91072f.observeForever(new d(mutableLiveData, uid));
        return mutableLiveData;
    }

    /* renamed from: m */
    public LiveData<List<ContactPersonInfo>> m98532m(Collection<String> collPuids) {
        MutableLiveData mutableLiveData = new MutableLiveData();
        if (collPuids != null && !collPuids.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList(collPuids);
            for (int size = arrayList2.size() - 1; size >= 0; size--) {
                ContactPersonInfo contactPersonInfoM98631g = C24201q.m98625c().m98631g((String) arrayList2.get(size));
                if (contactPersonInfoM98631g != null) {
                    arrayList2.remove(size);
                    arrayList.add(contactPersonInfoM98631g);
                }
            }
            if (!arrayList.isEmpty()) {
                mutableLiveData.postValue(arrayList);
            }
            this.f91068b.m98571n(arrayList2);
            if (!arrayList2.isEmpty()) {
                this.f91073g.sendEmptyMessageDelayed(1, 300L);
                this.f91072f.observeForever(new c(mutableLiveData, arrayList2));
            }
        }
        return mutableLiveData;
    }

    /* renamed from: n */
    public LiveData<List<ContactPersonInfo>> m98533n(String event, Collection<String> collUserIds) {
        MutableLiveData mutableLiveData = new MutableLiveData();
        if (collUserIds != null && !collUserIds.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList(collUserIds);
            for (int size = arrayList2.size() - 1; size >= 0; size--) {
                ContactPersonInfo contactPersonInfoM98629e = C24201q.m98625c().m98629e((String) arrayList2.get(size));
                if (contactPersonInfoM98629e != null) {
                    arrayList2.remove(size);
                    arrayList.add(contactPersonInfoM98629e);
                }
            }
            this.f91068b.m98573p(arrayList2);
            if (!arrayList.isEmpty()) {
                mutableLiveData.postValue(arrayList);
            }
            if (!arrayList2.isEmpty()) {
                this.f91073g.sendMessageDelayed(m98529j(event, 1), 300L);
                this.f91072f.observeForever(new b(mutableLiveData, arrayList2));
            }
        }
        return mutableLiveData;
    }

    /* renamed from: o */
    public LiveData<List<ContactPersonInfo>> m98534o(Collection<String> collUserIds) {
        return m98533n(InterfaceC24198n.f91171z, collUserIds);
    }

    /* renamed from: r */
    public final void m98537r(final List<j> listNeedLoad) {
        StringBuilder sb2 = new StringBuilder();
        if (listNeedLoad != null && listNeedLoad.size() > 0) {
            for (j jVar : listNeedLoad) {
                sb2.append(TextUtils.isEmpty(jVar.f91098a) ? "" : jVar.f91098a);
                sb2.append(",");
            }
        }
        C37809d.m155493m(sb2.toString(), "", new Observer() { // from class: com.chaoxing.study.contacts.manager.j
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                C24192k.m98519a(this.f91056a, listNeedLoad, (C32518b) obj);
            }
        });
    }

    public C24192k(Context mContext) {
        super(mContext);
        this.f91068b = new k(this, null);
        this.f91072f = new MutableLiveData<>();
        this.f91073g = new a(Looper.getMainLooper());
        this.f91071e = C35189c.m139842N(mContext);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static /* synthetic */ void m98519a(C24192k c24192k, List list, C32518b c32518b) {
        List<ContactPersonInfo> data;
        c24192k.getClass();
        C6335d.m22919d().m23008u().mo22909i(f91058h, "loadUsersFromWebByUid..");
        if (c32518b.m132376g()) {
            TDataListNew tDataListNew = (TDataListNew) c32518b.f125855c;
            if (tDataListNew != null && tDataListNew.getResult() == 1 && (data = tDataListNew.getData()) != null && !data.isEmpty()) {
                for (ContactPersonInfo contactPersonInfo : data) {
                    contactPersonInfo.setCata(8);
                    C24201q.m98625c().m98633i(contactPersonInfo);
                }
                c24192k.f91068b.m98566i(data);
                c24192k.f91072f.postValue(data);
                C40496a.m164886b().mo31222a(c24192k.new h(data)).execute();
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                j jVar = (j) it.next();
                jVar.f91102e = 0;
                j.m98553g(jVar);
                jVar.f91101d = System.currentTimeMillis();
            }
        }
    }

    /* renamed from: j */
    public final Message m98529j(String event, int what) {
        Message messageObtain = Message.obtain();
        messageObtain.what = what;
        messageObtain.obj = event;
        return messageObtain;
    }

    /* renamed from: p */
    public final void m98535p(String event) {
        if (System.currentTimeMillis() - this.f91069c >= 300) {
            List listM98564g = this.f91068b.m98564g(0, 2);
            if (listM98564g != null && !listM98564g.isEmpty()) {
                C6335d.m22919d().m23008u().mo22909i(f91058h, "loadUserInfosFromDb = " + event);
                this.f91069c = System.currentTimeMillis();
                f91061k.execute(new f(listM98564g, event));
                return;
            }
            return;
        }
        this.f91073g.sendMessageDelayed(m98529j(event, 1), 300L);
    }

    /* renamed from: q */
    public final void m98536q(String event) {
        if (System.currentTimeMillis() - this.f91070d >= C23470c.f86893b) {
            List listM98564g = this.f91068b.m98564g(3, 4);
            if (listM98564g != null && !listM98564g.isEmpty()) {
                C6335d.m22919d().m23008u().mo22909i(f91058h, "loadUserInfosFromWeb = " + event);
                this.f91070d = System.currentTimeMillis();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                for (int size = listM98564g.size() - 1; size >= 0; size--) {
                    j jVar = (j) listM98564g.get(size);
                    if (!TextUtils.isEmpty(jVar.f91098a)) {
                        arrayList.add(jVar);
                        if (arrayList.size() + arrayList2.size() >= 1000) {
                            m98538s(event, arrayList, arrayList2);
                            arrayList = new ArrayList();
                            arrayList2 = new ArrayList();
                        }
                    } else if (!TextUtils.isEmpty(jVar.f91099b)) {
                        arrayList2.add(jVar);
                        if (arrayList.size() + arrayList2.size() >= 1000) {
                            m98538s(event, arrayList, arrayList2);
                            arrayList = new ArrayList();
                            arrayList2 = new ArrayList();
                        }
                    }
                }
                m98538s(event, arrayList, arrayList2);
                return;
            }
            return;
        }
        this.f91073g.sendMessageDelayed(m98529j(event, 2), C23470c.f86893b);
    }

    /* renamed from: s */
    public final void m98538s(String event, List<j> listNeedLoadUids, List<j> listNeedLoadPuids) {
        String string;
        C6335d.m22919d().m23008u().mo22909i(f91058h, "loadUsersFromWebByUidAndPuid...");
        String uid = AccountManager.m97946E().m97969F().getUid();
        String string2 = null;
        if (listNeedLoadUids != null && listNeedLoadUids.size() > 0) {
            StringBuilder sb2 = new StringBuilder();
            for (j jVar : listNeedLoadUids) {
                if (jVar != null && !TextUtils.isEmpty(jVar.f91098a)) {
                    if (jVar.f91098a.startsWith(uid + "/")) {
                        sb2.append(uid);
                        sb2.append(",");
                    } else {
                        sb2.append(jVar.f91098a);
                        sb2.append(",");
                    }
                }
            }
            string = sb2.toString();
        } else {
            string = null;
        }
        if (listNeedLoadPuids != null && listNeedLoadPuids.size() > 0) {
            StringBuilder sb3 = new StringBuilder();
            for (j jVar2 : listNeedLoadPuids) {
                if (jVar2 != null && !TextUtils.isEmpty(jVar2.f91099b)) {
                    sb3.append(jVar2.f91099b);
                    sb3.append(",");
                }
            }
            string2 = sb3.toString();
        }
        if (TextUtils.isEmpty(string) && TextUtils.isEmpty(string2)) {
            C6335d.m22919d().m23008u().mo22909i(f91058h, "load data is null");
        } else {
            C37809d.m155495o(event, string, string2, new g(listNeedLoadUids, listNeedLoadPuids));
        }
    }
}
