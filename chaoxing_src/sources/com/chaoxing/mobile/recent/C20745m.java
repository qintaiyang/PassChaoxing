package com.chaoxing.mobile.recent;

import android.app.Application;
import android.content.Context;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Transformations;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.library.async2.CallData;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.p246ui.ResourceLog;
import com.chaoxing.study.account.AccountManager;
import ie.C33960f;
import java.util.ArrayList;
import java.util.Iterator;
import ml.C37771h;
import p1015vd.C40729a;
import p1015vd.InterfaceC40731c;
import p1063wv.C41243d;
import p748lo.C37487b0;
import p748lo.C37495f0;
import q50.InterfaceC39210l;
import retrofit2.C39533e0;
import retrofit2.InterfaceC39530d;
import retrofit2.InterfaceC39534f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.recent.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C20745m {

    /* renamed from: a */
    public static volatile C20745m f76209a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.recent.m$a */
    public class a implements InterfaceC39534f<String> {
        public a() {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<String> call, Throwable t11) {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<String> call, C39533e0<String> response) {
        }
    }

    /* renamed from: a */
    public static /* synthetic */ ArrayList m82078a(CallData callData) {
        return (callData == null || !callData.isSuccess()) ? new ArrayList() : (ArrayList) callData.getData();
    }

    /* renamed from: b */
    public static /* synthetic */ ArrayList m82079b(Context context, int i11) {
        ArrayList arrayList = new ArrayList();
        Iterator<ResourceLog> it = C37487b0.m154230T().m154277V(context, -1, i11).iterator();
        while (it.hasNext()) {
            Resource resource = it.next().getResource();
            if (C20740h.m82048n(resource)) {
                arrayList.add(resource);
            }
        }
        return arrayList;
    }

    /* renamed from: e */
    public static C20745m m82080e() {
        if (f76209a == null) {
            synchronized (C20745m.class) {
                try {
                    if (f76209a == null) {
                        f76209a = new C20745m();
                    }
                } finally {
                }
            }
        }
        return f76209a;
    }

    /* renamed from: c */
    public void m82081c(Resource resource) {
        if (resource == null) {
            return;
        }
        String cataid = resource.getCataid();
        String key = resource.getKey();
        if (C33960f.m137129e(cataid) || C33960f.m137129e(key)) {
            return;
        }
        C37495f0.m154285o().m154306v(cataid, key, resource.getContent()).mo160392i(new a());
    }

    /* renamed from: g */
    public void m82084g(Resource resource) {
        if (resource == null) {
            return;
        }
        String cataid = resource.getCataid();
        String key = resource.getKey();
        if (C33960f.m137129e(cataid) || C33960f.m137129e(key)) {
            return;
        }
        try {
            C37495f0.m154285o().m154306v(cataid, key, resource.getContent()).execute();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: h */
    public void m82085h(Resource newRecord) throws Throwable {
        if (newRecord != null) {
            try {
                if (!C33960f.m137129e(newRecord.getCataid()) && !C33960f.m137129e(newRecord.getKey())) {
                    int topsign = newRecord.getTopsign();
                    if (topsign == 0) {
                        C37495f0.m154285o().m154298m(newRecord.getCataid(), newRecord.getKey()).mo160392i(new b());
                        return;
                    }
                    String content = "";
                    if (topsign != 1) {
                        if (topsign == 2) {
                            Application applicationM30979m = C8104e.m30969l().m30979m();
                            ResourceLog resourceLogM155390t = C37771h.m155367z(applicationM30979m).m155390t(AccountManager.m97946E().m97969F().getUid(), newRecord.getCataid(), newRecord.getKey());
                            String content2 = newRecord.getContent();
                            if (C33960f.m137127c(content2)) {
                                if (resourceLogM155390t != null && resourceLogM155390t.getResource() != null) {
                                    content = resourceLogM155390t.getResource().getContent();
                                }
                                content2 = content;
                            }
                            if (C33960f.m137127c(content2)) {
                                return;
                            }
                            C37495f0.m154285o().m154310z(newRecord.getCataid(), newRecord.getKey(), content2, 2).mo160392i(new b());
                            return;
                        }
                        return;
                    }
                    Application applicationM30979m2 = C8104e.m30969l().m30979m();
                    ResourceLog resourceLogM155390t2 = C37771h.m155367z(applicationM30979m2).m155390t(AccountManager.m97946E().m97969F().getUid(), newRecord.getCataid(), newRecord.getKey());
                    String content3 = newRecord.getContent();
                    if (C33960f.m137127c(content3)) {
                        if (resourceLogM155390t2 != null && resourceLogM155390t2.getResource() != null) {
                            content = resourceLogM155390t2.getResource().getContent();
                        }
                        content3 = content;
                    }
                    if (C33960f.m137127c(content3)) {
                        return;
                    }
                    if (resourceLogM155390t2 == null || resourceLogM155390t2.getTopSign() != 2) {
                        C37495f0.m154285o().m154292g(newRecord.getCataid(), newRecord.getKey(), content3).mo160392i(new b());
                    } else {
                        C37495f0.m154285o().m154310z(newRecord.getCataid(), newRecord.getKey(), content3, 1).mo160392i(new b());
                    }
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: d */
    public boolean m82082d(Context context, Resource resource, ResourceLog oldLog) throws Throwable {
        Integer numM155395y = C37771h.m155367z(context).m155395y(AccountManager.m97946E().m97969F().getUid());
        boolean z11 = false;
        if (numM155395y != null && oldLog.getOrderNumber() > numM155395y.intValue()) {
            oldLog.setOrderNumber(numM155395y.intValue() - 1);
            oldLog.setUpdateTime(System.currentTimeMillis());
            oldLog.setShowInHp(resource.getShowInHp());
            if (C33960f.m137137m(resource.getContent())) {
                oldLog.setResourceJson(C41243d.m166798a().m107913D(resource));
            }
            if (C37771h.m155367z(context).m155371D(oldLog) > 0) {
                z11 = true;
            }
            m82080e().m82084g(resource);
        }
        return z11;
    }

    /* renamed from: f */
    public LiveData<ArrayList<Resource>> m82083f(Context context, final int recentCount) {
        final Context applicationContext = context.getApplicationContext();
        return Transformations.map(C40729a.m165577c(new InterfaceC40731c() { // from class: com.chaoxing.mobile.recent.k
            @Override // p1015vd.InterfaceC40731c
            public final Object doInBackground() {
                return C20745m.m82079b(applicationContext, recentCount);
            }
        }).execute(), new InterfaceC39210l() { // from class: com.chaoxing.mobile.recent.l
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return C20745m.m82078a((CallData) obj);
            }
        });
    }

    /* renamed from: i */
    public boolean m82086i(Context context, Resource resource, ResourceLog oldLog, int newTopSign) throws Throwable {
        ResourceLog resourceLogM82051q;
        int iM155368A;
        if (AccountManager.m97946E().m98012c0() || resource == null) {
            return false;
        }
        String uid = AccountManager.m97946E().m97969F().getUid();
        if (oldLog != null) {
            int orderNumber = oldLog.getOrderNumber();
            if (newTopSign != oldLog.getTopSign()) {
                if (newTopSign == 0) {
                    orderNumber = C37771h.m155367z(context).m155368A(uid, 0);
                } else if (newTopSign == 1) {
                    orderNumber = C37771h.m155367z(context).m155368A(uid, 1);
                } else if (newTopSign == 2) {
                    orderNumber = C37771h.m155367z(context).m155368A(uid, 2);
                }
            }
            oldLog.setOrderNumber(orderNumber);
            oldLog.setTopSign(newTopSign);
            oldLog.setUpdateTime(System.currentTimeMillis());
            oldLog.setShowInHp(resource.getShowInHp());
            if (C33960f.m137137m(resource.getContent())) {
                oldLog.setResourceJson(C41243d.m166798a().m107913D(resource));
            }
            int iM155371D = C37771h.m155367z(context).m155371D(oldLog);
            if (newTopSign == 0) {
                C37771h.m155367z(context).m155380j(uid, 200);
            }
            if (iM155371D <= 0) {
                return false;
            }
            return true;
        }
        if (!C33960f.m137137m(resource.getContent()) || (resourceLogM82051q = C20740h.m82051q(context, resource)) == null) {
            return false;
        }
        if (newTopSign == 1) {
            iM155368A = C37771h.m155367z(context).m155368A(uid, 1);
        } else if (newTopSign == 2) {
            iM155368A = C37771h.m155367z(context).m155368A(uid, 2);
        } else {
            iM155368A = C37771h.m155367z(context).m155368A(uid, 0);
        }
        resourceLogM82051q.setTopSign(newTopSign);
        resourceLogM82051q.setOrderNumber(iM155368A);
        resourceLogM82051q.setUserId(uid);
        resourceLogM82051q.setRecordCount(1);
        resourceLogM82051q.setUpdateTime(System.currentTimeMillis());
        long jM155377g = C37771h.m155367z(context).m155377g(resourceLogM82051q);
        if (newTopSign == 0) {
            C37771h.m155367z(context).m155380j(uid, 200);
        }
        if (jM155377g <= 0) {
            return false;
        }
        return true;
    }

    /* renamed from: j */
    public boolean m82087j(Context context, ResourceLog resourceLog, int newTopSign) {
        if (AccountManager.m97946E().m98012c0() || resourceLog == null || resourceLog.getResource() == null) {
            return false;
        }
        Context applicationContext = context.getApplicationContext();
        String uid = AccountManager.m97946E().m97969F().getUid();
        Resource resource = resourceLog.getResource();
        return m82086i(context, resource, C37771h.m155367z(applicationContext).m155390t(uid, resource.getCataid(), resource.getKey()), newTopSign);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.recent.m$b */
    public static class b<T> implements InterfaceC39534f<T> {
        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<T> call, Throwable t11) {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<T> call, C39533e0<T> response) {
        }
    }
}
