package p821on;

import android.content.Context;
import androidx.annotation.MainThread;
import androidx.annotation.WorkerThread;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Transformations;
import com.chaoxing.library.async2.CallData;
import com.chaoxing.mobile.login.persistence.C16777b;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.study.home.mainpage2.school.p254db.SchoolAppDatabase;
import com.chaoxing.mobile.study.home.mainpage2.school.p254db.model.SchoolAppCache;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import p1015vd.C40729a;
import p1015vd.InterfaceC40731c;
import pn.InterfaceC39118a;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: on.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C38267j {
    @MainThread
    /* renamed from: k */
    public static LiveData<Boolean> m157992k(final Context context, final String puid) {
        return Transformations.map(C40729a.m165577c(new InterfaceC40731c() { // from class: on.c
            @Override // p1015vd.InterfaceC40731c
            public final Object doInBackground() {
                return C38267j.m157987f(context, puid);
            }
        }).execute(), new C16777b());
    }

    @MainThread
    /* renamed from: m */
    public static LiveData<Boolean> m157994m(final Context context, final String puid, final List<Resource> resList) {
        return Transformations.map(C40729a.m165577c(new InterfaceC40731c() { // from class: on.f
            @Override // p1015vd.InterfaceC40731c
            public final Object doInBackground() {
                return Boolean.valueOf(C38267j.m157993l(context, puid, resList));
            }
        }).execute(), new InterfaceC39210l() { // from class: on.g
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return C38267j.m157985d((CallData) obj);
            }
        });
    }

    @WorkerThread
    /* renamed from: n */
    public static List<Resource> m157995n(Context context, String puid, int count) {
        List<SchoolAppCache> listMo159270e = count > 0 ? m157990i(context, puid).mo159270e(count) : m157990i(context, puid).mo159268c();
        ArrayList arrayList = new ArrayList();
        if (listMo159270e != null) {
            Iterator<SchoolAppCache> it = listMo159270e.iterator();
            while (it.hasNext()) {
                Resource resource = it.next().getResource();
                resource.getContents();
                arrayList.add(resource);
            }
        }
        return arrayList;
    }

    @MainThread
    /* renamed from: o */
    public static LiveData<List<Resource>> m157996o(final Context context, final String puid, final int count) {
        return Transformations.map(C40729a.m165577c(new InterfaceC40731c() { // from class: on.h
            @Override // p1015vd.InterfaceC40731c
            public final Object doInBackground() {
                return C38267j.m157995n(context, puid, count);
            }
        }).execute(), new InterfaceC39210l() { // from class: on.i
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return C38267j.m157988g((CallData) obj);
            }
        });
    }

    @MainThread
    /* renamed from: q */
    public static LiveData<Boolean> m157998q(final Context context, final String puid, final Resource resource) {
        return Transformations.map(C40729a.m165577c(new InterfaceC40731c() { // from class: on.d
            @Override // p1015vd.InterfaceC40731c
            public final Object doInBackground() {
                return Boolean.valueOf(C38267j.m157997p(context, puid, resource));
            }
        }).execute(), new InterfaceC39210l() { // from class: on.e
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return C38267j.m157982a((CallData) obj);
            }
        });
    }

    /* renamed from: r */
    public static SchoolAppCache m157999r(Resource resource) {
        SchoolAppCache schoolAppCache = new SchoolAppCache(resource.getCataid(), resource.getKey());
        schoolAppCache.setPid(resource.getPid());
        schoolAppCache.setTitle(resource.getTitle());
        schoolAppCache.setResource(resource);
        schoolAppCache.setCreateTime(System.currentTimeMillis());
        schoolAppCache.setUpdateTime(System.currentTimeMillis());
        return schoolAppCache;
    }

    /* renamed from: a */
    public static /* synthetic */ Boolean m157982a(CallData callData) {
        boolean z11;
        if (callData.isSuccess() && callData.getData() == Boolean.TRUE) {
            z11 = true;
        } else {
            z11 = false;
        }
        return Boolean.valueOf(z11);
    }

    /* renamed from: d */
    public static /* synthetic */ Boolean m157985d(CallData callData) {
        boolean z11;
        if (callData.isSuccess() && callData.getData() == Boolean.TRUE) {
            z11 = true;
        } else {
            z11 = false;
        }
        return Boolean.valueOf(z11);
    }

    /* renamed from: f */
    public static /* synthetic */ Boolean m157987f(Context context, String str) {
        m157991j(context, str);
        return Boolean.TRUE;
    }

    /* renamed from: g */
    public static /* synthetic */ List m157988g(CallData callData) {
        if (callData.isSuccess() && callData.getData() != null) {
            return (List) callData.getData();
        }
        return Collections.EMPTY_LIST;
    }

    /* renamed from: h */
    public static /* synthetic */ void m157989h(SchoolAppDatabase schoolAppDatabase, List list, AtomicBoolean atomicBoolean) {
        InterfaceC39118a interfaceC39118aMo89769i = schoolAppDatabase.mo89769i();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Resource resource = (Resource) it.next();
            interfaceC39118aMo89769i.mo159271f(resource.getCataid(), resource.getKey());
        }
        atomicBoolean.set(true);
    }

    /* renamed from: i */
    public static InterfaceC39118a m157990i(Context context, String puid) {
        return SchoolAppDatabase.m89768h(context, puid).mo89769i();
    }

    @WorkerThread
    /* renamed from: j */
    public static void m157991j(Context context, String puid) {
        m157990i(context, puid).mo159269d();
    }

    @WorkerThread
    /* renamed from: l */
    public static boolean m157993l(Context context, String puid, final List<Resource> resList) {
        final SchoolAppDatabase schoolAppDatabaseM89768h = SchoolAppDatabase.m89768h(context, puid);
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        schoolAppDatabaseM89768h.runInTransaction(new Runnable() { // from class: on.b
            @Override // java.lang.Runnable
            public final void run() {
                C38267j.m157989h(schoolAppDatabaseM89768h, resList, atomicBoolean);
            }
        });
        return atomicBoolean.get();
    }

    @WorkerThread
    /* renamed from: p */
    public static boolean m157997p(Context context, String puid, Resource resource) {
        m157990i(context, puid).mo159267b(m157999r(resource));
        return true;
    }
}
