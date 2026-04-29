package com.chaoxing.mobile.recent;

import android.content.Context;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.Transformations;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.library.async2.CallData;
import com.chaoxing.mobile.downloadcenter.download.DownloadTask;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.resource.C21228l;
import com.chaoxing.mobile.resource.C21267t;
import com.chaoxing.mobile.resource.ResGroup;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.p246ui.ResourceLog;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.util.C26117w;
import ie.C33960f;
import ie.C33968n;
import ie.InterfaceC33958d;
import java.io.IOException;
import java.util.List;
import ml.C37771h;
import org.json.JSONException;
import org.json.JSONObject;
import p1015vd.C40729a;
import p1015vd.InterfaceC40731c;
import p1063wv.C41243d;
import p748lo.C37487b0;
import p748lo.C37495f0;
import p961t9.C40262a;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.recent.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C20740h {

    /* renamed from: a */
    public static final int f76185a = 200;

    /* renamed from: b */
    public static final C20740h f76186b = new C20740h();

    /* renamed from: q */
    public static ResourceLog m82051q(Context context, Resource resource) {
        if (context == null || AccountManager.m97946E().m98012c0() || resource == null || C26117w.m106865q(resource.getCataid()) || C26117w.m106865q(resource.getContent())) {
            return null;
        }
        ResourceLog resourceLog = new ResourceLog();
        resourceLog.setUserId(AccountManager.m97946E().m97969F().getUid());
        resourceLog.setCataid(resource.getCataid());
        resourceLog.setKey(resource.getKey());
        resourceLog.setTopSign(resource.getTopsign());
        resourceLog.setShowInHp(resource.getShowInHp());
        resourceLog.setSpeTop(resource.getSpeTop());
        Resource parent = resource.getParent();
        List<Resource> subResource = resource.getSubResource();
        resource.setParent(null);
        resource.setSubResource(null);
        if (C26117w.m106852d(resource.getCataid(), "100000002")) {
            Object contents = resource.getContents();
            if ((contents instanceof Clazz) && ((Clazz) contents).comeFrom == 2) {
                return null;
            }
        }
        resourceLog.setResourceJson(C41243d.m166798a().m107913D(resource));
        resource.setParent(parent);
        resource.setSubResource(subResource);
        resourceLog.setUpdateTime(System.currentTimeMillis());
        return resourceLog;
    }

    /* renamed from: a */
    public static /* synthetic */ void m82041a(CallData callData) {
        if (callData == null || !callData.isSuccess() || callData.getData() == null) {
            return;
        }
        C20746n c20746n = (C20746n) callData.getData();
        ResourceLog resourceLogM82088a = c20746n.m82088a();
        if (c20746n.m82089b() || resourceLogM82088a != null) {
            C21228l.m83812a().m83813b();
        }
        if (resourceLogM82088a != null) {
            C20745m.m82080e().m82081c(resourceLogM82088a.getResource());
        }
    }

    /* renamed from: b */
    public static /* synthetic */ C20746n m82042b(Context context, ResourceLog resourceLog, String str) throws Throwable {
        C20746n c20746n = new C20746n();
        ResourceLog resourceLogM155390t = C37771h.m155367z(context).m155390t(resourceLog.getUserId(), resourceLog.getCataid(), resourceLog.getKey());
        if (resourceLogM155390t == null) {
            resourceLog.setOrderNumber(C37771h.m155367z(context).m155368A(resourceLog.getUserId(), 0));
            resourceLog.setShowInHp(0);
            resourceLog.setRecordCount(1);
            C37771h.m155367z(context).m155377g(resourceLog);
            C37771h.m155367z(context).m155380j(str, 200);
            c20746n.m82091d(true);
            return c20746n;
        }
        resourceLog.setTopSign(resourceLogM155390t.getTopSign());
        resourceLog.setShowInHp(resourceLogM155390t.getShowInHp());
        resourceLog.setRecordCount(resourceLogM155390t.getRecordCount() + 1);
        if (resourceLogM155390t.getTopSign() == 0) {
            resourceLog.setOrderNumber(C37771h.m155367z(context).m155368A(resourceLog.getUserId(), 0));
            C37771h.m155367z(context).m155382l(resourceLog.getUserId(), resourceLog.getCataid(), resourceLog.getKey());
            C37771h.m155367z(context).m155377g(resourceLog);
            c20746n.m82091d(true);
        }
        if (resourceLogM155390t.getTopSign() == 1) {
            resourceLog.setShowInHp(1);
            Integer numM155395y = C37771h.m155367z(context).m155395y(resourceLog.getUserId());
            if (numM155395y != null && resourceLogM155390t.getOrderNumber() > numM155395y.intValue()) {
                resourceLog.setOrderNumber(numM155395y.intValue() - 1);
                c20746n.m82090c(resourceLog);
                C37771h.m155367z(context).m155382l(resourceLog.getUserId(), resourceLog.getCataid(), resourceLog.getKey());
                C37771h.m155367z(context).m155377g(resourceLog);
                c20746n.m82090c(resourceLog);
            }
        }
        return c20746n;
    }

    /* renamed from: l */
    public static C20740h m82046l() {
        return f76186b;
    }

    /* renamed from: m */
    public static boolean m82047m(ResourceLog resourceLog) {
        return (resourceLog == null || C33960f.m137127c(resourceLog.getCataid()) || C33960f.m137127c(resourceLog.getKey()) || C33960f.m137127c(resourceLog.getResourceJson())) ? false : true;
    }

    /* renamed from: n */
    public static boolean m82048n(Resource resource) {
        return (resource == null || C33960f.m137127c(resource.getCataid()) || C33960f.m137127c(resource.getKey()) || C33960f.m137127c(resource.getContent())) ? false : true;
    }

    /* renamed from: f */
    public void m82052f(Context context, DownloadTask task) {
        if (context == null || task == null || AccountManager.m97946E().m98012c0()) {
            return;
        }
        String content = task.getContent();
        if (C26117w.m106867s(content)) {
            return;
        }
        try {
            m82057k(context, C21267t.m83997d(new JSONObject(content)));
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: g */
    public void m82053g(Context context, final Group group1) {
        if (context == null || group1 == null || AccountManager.m97946E().m98012c0()) {
            return;
        }
        ResGroup resGroup = (ResGroup) C40262a.m163448a(C40262a.m163454g(group1), ResGroup.class);
        Resource resource = new Resource();
        if (resGroup.getIsFolder() == 0) {
            resource.setCataid("100000013");
        } else {
            resource.setCataid("100000024");
        }
        resource.setKey(resGroup.getBbsid());
        resource.setContent(C41243d.m166798a().m107913D(resGroup));
        m82057k(context, resource);
    }

    /* renamed from: h */
    public void m82054h(Context context, final NoteBook notebook) {
        if (context == null || notebook == null) {
            return;
        }
        Resource resource = new Resource();
        resource.setCataid("100000023");
        resource.setKey(notebook.getCid());
        resource.setContent(C41243d.m166798a().m107913D(notebook));
        m82057k(context, resource);
    }

    /* renamed from: j */
    public LiveData<Integer> m82056j(final Context context, final Resource resource) {
        return Transformations.map(C40729a.m165577c(new InterfaceC40731c() { // from class: com.chaoxing.mobile.recent.e
            @Override // p1015vd.InterfaceC40731c
            public final Object doInBackground() {
                return C20740h.m82043c(context, resource);
            }
        }).execute(), new InterfaceC39210l() { // from class: com.chaoxing.mobile.recent.f
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                CallData callData = (CallData) obj;
                return Integer.valueOf((callData == null || !callData.isSuccess()) ? 0 : ((Integer) callData.getData()).intValue());
            }
        });
    }

    /* renamed from: k */
    public void m82057k(final Context context, final Resource resource) {
        if (context == null || resource == null) {
            return;
        }
        C33968n.m137221b(new InterfaceC33958d() { // from class: com.chaoxing.mobile.recent.g
            @Override // ie.InterfaceC33958d
            public final void run() {
                C20740h.m82045e(this.f76182a, context, resource);
            }
        });
    }

    /* renamed from: c */
    public static /* synthetic */ Integer m82043c(Context context, Resource resource) throws IOException {
        ResourceLog resourceLogM82051q = m82051q(context, resource);
        if (resourceLogM82051q == null) {
            return 0;
        }
        int iM154257A = C37487b0.m154230T().m154257A(context, resourceLogM82051q);
        if (iM154257A == 1) {
            Resource resource2 = resourceLogM82051q.getResource();
            C37495f0.m154285o().m154292g(resource2.getCataid(), resource2.getKey(), resource2.getContent()).execute();
        } else if (iM154257A == 3) {
            Resource resource3 = resourceLogM82051q.getResource();
            C37495f0.m154285o().m154306v(resource3.getCataid(), resource3.getKey(), resource3.getContent()).execute();
        }
        return Integer.valueOf(Math.min(iM154257A, 2));
    }

    /* renamed from: e */
    public static /* synthetic */ void m82045e(C20740h c20740h, Context context, Resource resource) {
        c20740h.getClass();
        ResourceLog resourceLogM82051q = m82051q(context, resource);
        if (resourceLogM82051q != null) {
            c20740h.m82055i(context, resourceLogM82051q);
        }
    }

    /* renamed from: o */
    public static boolean m82049o(Resource res, Resource res2) {
        if (C26117w.m106852d(res.getCataid(), res2.getCataid()) && C26117w.m106852d(res.getKey(), res2.getKey())) {
            return true;
        }
        return false;
    }

    /* renamed from: p */
    public static boolean m82050p(ResourceLog res, ResourceLog res2) {
        if (C26117w.m106852d(res.getCataid(), res2.getCataid()) && C26117w.m106852d(res.getKey(), res2.getKey())) {
            return true;
        }
        return false;
    }

    /* renamed from: i */
    public final void m82055i(Context context, final ResourceLog resourceLog) {
        if (!AccountManager.m97946E().m98012c0() && context != null && resourceLog != null && m82047m(resourceLog)) {
            final String uid = AccountManager.m97946E().m97969F().getUid();
            final Context applicationContext = context.getApplicationContext();
            C40729a.m165576b(new InterfaceC40731c() { // from class: com.chaoxing.mobile.recent.c
                @Override // p1015vd.InterfaceC40731c
                public final Object doInBackground() {
                    return C20740h.m82042b(applicationContext, resourceLog, uid);
                }
            }).execute().observeForever(new Observer() { // from class: com.chaoxing.mobile.recent.d
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    C20740h.m82041a((CallData) obj);
                }
            });
        }
    }
}
