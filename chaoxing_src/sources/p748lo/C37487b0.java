package p748lo;

import android.content.Context;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Transformations;
import com.chaoxing.library.async2.CallData;
import com.chaoxing.mobile.recent.C20740h;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.p246ui.ResourceLog;
import com.chaoxing.study.account.AccountManager;
import com.umeng.analytics.MobclickAgent;
import ie.C33960f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Objects;
import ml.C37771h;
import p1015vd.C40729a;
import p1015vd.InterfaceC40731c;
import p519dn.C32633a;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: lo.b0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C37487b0 {

    /* renamed from: a */
    public static volatile C37487b0 f138382a;

    /* JADX WARN: Removed duplicated region for block: B:15:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006c  */
    /* renamed from: A */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int m154257A(Context context, ResourceLog record) {
        int i11 = 0;
        if (context != null && !AccountManager.m97946E().m98012c0()) {
            MobclickAgent.onEvent(context, "addRecentToTop");
            String uid = AccountManager.m97946E().m97969F().getUid();
            ResourceLog resourceLogM155390t = C37771h.m155367z(context).m155390t(uid, record.getCataid(), record.getKey());
            if (resourceLogM155390t == null) {
                i11 = 1;
                if (i11 == 1 && i11 != 3) {
                    return i11;
                }
                record.setOrderNumber(C37771h.m155367z(context).m155368A(uid, 1));
                record.setTopSign(1);
                record.setShowInHp(1);
                record.setUpdateTime(System.currentTimeMillis());
                if (resourceLogM155390t == null) {
                    C37771h.m155367z(context).m155371D(record);
                    return i11;
                }
                C37771h.m155367z(context).m155377g(record);
            } else {
                int topSign = resourceLogM155390t.getTopSign();
                if (topSign == 2) {
                    i11 = 2;
                } else if (topSign == 1) {
                    i11 = 3;
                } else if (topSign == 0) {
                }
                if (i11 == 1) {
                }
                record.setOrderNumber(C37771h.m155367z(context).m155368A(uid, 1));
                record.setTopSign(1);
                record.setShowInHp(1);
                record.setUpdateTime(System.currentTimeMillis());
                if (resourceLogM155390t == null) {
                }
            }
        }
        return i11;
    }

    /* renamed from: L */
    public boolean m154268L(Context context, List<ResourceLog> commonRecords) throws Throwable {
        if (context == null || AccountManager.m97946E().m98012c0()) {
            return false;
        }
        Context applicationContext = context.getApplicationContext();
        String uid = AccountManager.m97946E().m97969F().getUid();
        int iM155368A = C37771h.m155367z(applicationContext).m155368A(uid, 0);
        for (ResourceLog resourceLog : commonRecords) {
            if (!C33960f.m137127c(resourceLog.getCataid()) && !C33960f.m137127c(resourceLog.getKey()) && !C33960f.m137127c(resourceLog.getResourceJson())) {
                resourceLog.setTopSign(0);
                resourceLog.setShowInHp(0);
                ResourceLog resourceLogM155390t = C37771h.m155367z(applicationContext).m155390t(resourceLog.getUserId(), resourceLog.getCataid(), resourceLog.getKey());
                if (resourceLogM155390t != null) {
                    resourceLog.setRecordCount(resourceLogM155390t.getRecordCount() + 1);
                    C37771h.m155367z(applicationContext).m155382l(resourceLog.getUserId(), resourceLog.getCataid(), resourceLog.getKey());
                }
                resourceLog.setOrderNumber(iM155368A);
                C37771h.m155367z(applicationContext).m155377g(resourceLog);
                iM155368A--;
            }
        }
        C37771h.m155367z(context).m155380j(uid, 200);
        return true;
    }

    /* renamed from: O */
    public boolean m154271O(Context context, ResourceLog commonRecord) throws Throwable {
        boolean z11 = false;
        if (context != null && !AccountManager.m97946E().m98012c0()) {
            if (!C20740h.m82047m(commonRecord)) {
                return false;
            }
            Context applicationContext = context.getApplicationContext();
            int iM155368A = C37771h.m155367z(applicationContext).m155368A(commonRecord.getUserId(), 0);
            ResourceLog resourceLogM155390t = C37771h.m155367z(applicationContext).m155390t(commonRecord.getUserId(), commonRecord.getCataid(), commonRecord.getKey());
            commonRecord.setOrderNumber(iM155368A);
            commonRecord.setTopSign(0);
            commonRecord.setShowInHp(0);
            commonRecord.setUpdateTime(System.currentTimeMillis());
            z11 = true;
            commonRecord.setRecordCount(resourceLogM155390t != null ? resourceLogM155390t.getRecordCount() + 1 : 1);
            if (resourceLogM155390t != null) {
                C37771h.m155367z(applicationContext).m155382l(commonRecord.getUserId(), commonRecord.getCataid(), commonRecord.getKey());
            }
            C37771h.m155367z(applicationContext).m155377g(commonRecord);
            C37771h.m155367z(context).m155380j(commonRecord.getUserId(), 200);
        }
        return z11;
    }

    /* renamed from: T */
    public static C37487b0 m154230T() {
        if (f138382a == null) {
            synchronized (C37487b0.class) {
                try {
                    if (f138382a == null) {
                        f138382a = new C37487b0();
                    }
                } finally {
                }
            }
        }
        return f138382a;
    }

    /* renamed from: a */
    public static /* synthetic */ List m154231a(CallData callData) {
        return (callData == null || !callData.isSuccess()) ? new ArrayList() : (List) callData.getData();
    }

    /* renamed from: i */
    public static /* synthetic */ List m154239i(CallData callData) {
        return (callData == null || !callData.isSuccess()) ? new ArrayList() : (List) callData.getData();
    }

    /* renamed from: n */
    public static /* synthetic */ List m154244n(CallData callData) {
        return (callData == null || !callData.isSuccess()) ? new ArrayList() : (List) callData.getData();
    }

    /* renamed from: r */
    public static /* synthetic */ Boolean m154248r(Context context, ResourceLog resourceLog, int i11) throws Throwable {
        if (context == null || AccountManager.m97946E().m98012c0()) {
            return Boolean.FALSE;
        }
        if (C33960f.m137127c(resourceLog.getCataid()) || C33960f.m137127c(resourceLog.getKey()) || C33960f.m137127c(resourceLog.getResourceJson())) {
            return Boolean.FALSE;
        }
        Context applicationContext = context.getApplicationContext();
        ResourceLog resourceLogM155390t = C37771h.m155367z(applicationContext).m155390t(resourceLog.getUserId(), resourceLog.getCataid(), resourceLog.getKey());
        if (resourceLogM155390t != null && i11 != resourceLogM155390t.getTopSign()) {
            if (i11 == 1) {
                C37771h.m155367z(applicationContext).m155382l(resourceLog.getUserId(), resourceLog.getCataid(), resourceLog.getKey());
                resourceLog.setOrderNumber(C37771h.m155367z(applicationContext).m155368A(resourceLog.getUserId(), 1));
                resourceLog.setTopSign(i11);
                resourceLog.setShowInHp(1);
                C37771h.m155367z(applicationContext).m155377g(resourceLog);
            } else {
                C37771h.m155367z(applicationContext).m155382l(resourceLog.getUserId(), resourceLog.getCataid(), resourceLog.getKey());
                resourceLog.setOrderNumber(C37771h.m155367z(applicationContext).m155368A(resourceLog.getUserId(), 2));
                resourceLog.setTopSign(i11);
                resourceLog.setShowInHp(1);
                C37771h.m155367z(applicationContext).m155377g(resourceLog);
            }
        }
        return Boolean.TRUE;
    }

    /* renamed from: u */
    public static /* synthetic */ C32633a m154251u(CallData callData) {
        return (callData == null || callData.getData() == null) ? new C32633a() : (C32633a) callData.getData();
    }

    /* renamed from: C */
    public LiveData<Boolean> m154259C(final Context context, final List<ResourceLog> commonRecords) {
        return Transformations.map(C40729a.m165576b(new InterfaceC40731c() { // from class: lo.n
            @Override // p1015vd.InterfaceC40731c
            public final Object doInBackground() {
                return Boolean.valueOf(this.f138415a.m154268L(context, commonRecords));
            }
        }).execute(), new InterfaceC39210l() { // from class: lo.o
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                CallData callData = (CallData) obj;
                return Boolean.valueOf((callData == null || !callData.isSuccess()) ? false : ((Boolean) callData.getData()).booleanValue());
            }
        });
    }

    /* renamed from: E */
    public LiveData<Boolean> m154261E(final Context context, final ResourceLog commonRecord) {
        return Transformations.map(C40729a.m165577c(new InterfaceC40731c() { // from class: lo.b
            @Override // p1015vd.InterfaceC40731c
            public final Object doInBackground() {
                return Boolean.valueOf(this.f138379a.m154271O(context, commonRecord));
            }
        }).execute(), new InterfaceC39210l() { // from class: lo.m
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                CallData callData = (CallData) obj;
                return Boolean.valueOf((callData == null || !callData.isSuccess()) ? false : ((Boolean) callData.getData()).booleanValue());
            }
        });
    }

    /* renamed from: F */
    public LiveData<Boolean> m154262F(final Context context, final List<ResourceLog> commonUseList) {
        return Transformations.map(C40729a.m165577c(new InterfaceC40731c() { // from class: lo.g
            @Override // p1015vd.InterfaceC40731c
            public final Object doInBackground() {
                return Boolean.valueOf(this.f138406a.m154272P(context, commonUseList));
            }
        }).execute(), new InterfaceC39210l() { // from class: lo.h
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                CallData callData = (CallData) obj;
                return Boolean.valueOf((callData == null || !callData.isSuccess()) ? false : ((Boolean) callData.getData()).booleanValue());
            }
        });
    }

    /* renamed from: K */
    public LiveData<Boolean> m154267K(final Context context, final ResourceLog resourceLog, final int topSign) {
        return Transformations.map(C40729a.m165576b(new InterfaceC40731c() { // from class: lo.i
            @Override // p1015vd.InterfaceC40731c
            public final Object doInBackground() {
                return C37487b0.m154248r(context, resourceLog, topSign);
            }
        }).execute(), new InterfaceC39210l() { // from class: lo.j
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                CallData callData = (CallData) obj;
                return Boolean.valueOf(callData != null && callData.isSuccess() && callData.getData() == Boolean.TRUE);
            }
        });
    }

    /* renamed from: P */
    public boolean m154272P(Context context, List<ResourceLog> commonUseList) {
        if (context == null || AccountManager.m97946E().m98012c0()) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        for (ResourceLog resourceLog : commonUseList) {
            if (C20740h.m82047m(resourceLog)) {
                arrayList.add(resourceLog);
            }
        }
        if (arrayList.isEmpty()) {
            return true;
        }
        Context applicationContext = context.getApplicationContext();
        return C37771h.m155367z(applicationContext).m155384n(AccountManager.m97946E().m97969F().getUid(), arrayList);
    }

    /* renamed from: R */
    public final void m154274R(List<ResourceLog> recordList) {
        ArrayList arrayList = new ArrayList();
        for (ResourceLog resourceLog : recordList) {
            if (C20740h.m82047m(resourceLog) && !"100000017".equals(resourceLog.getCataid())) {
                Resource resource = resourceLog.getResource();
                if (C20740h.m82048n(resource)) {
                    Iterator it = arrayList.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (C20740h.m82050p(resourceLog, (ResourceLog) it.next())) {
                                break;
                            }
                        } else {
                            resourceLog.setResource(resource);
                            arrayList.add(resourceLog);
                            break;
                        }
                    }
                }
            }
        }
        recordList.clear();
        recordList.addAll(arrayList);
    }

    /* renamed from: U */
    public List<ResourceLog> m154276U(Context context, int recentUseCount) {
        ArrayList arrayList = new ArrayList();
        if (recentUseCount <= 0 && recentUseCount != -1) {
            return arrayList;
        }
        List<ResourceLog> listM155393w = C37771h.m155367z(context).m155393w(AccountManager.m97946E().m97969F().getUid(), recentUseCount);
        if (listM155393w != null) {
            arrayList.addAll(listM155393w);
        }
        m154274R(arrayList);
        return arrayList;
    }

    /* renamed from: b */
    public static /* synthetic */ Boolean m154232b(Context context, String str, ResourceLog resourceLog) throws Throwable {
        ResourceLog resourceLogM155390t = C37771h.m155367z(context).m155390t(str, resourceLog.getCataid(), resourceLog.getKey());
        if (resourceLogM155390t != null) {
            boolean z11 = true;
            if (resourceLogM155390t.getTopSign() == 1) {
                int iIntValue = C37771h.m155367z(context).m155395y(str).intValue();
                if (resourceLogM155390t.getOrderNumber() == iIntValue) {
                    return Boolean.TRUE;
                }
                resourceLog.setOrderNumber(iIntValue - 1);
                resourceLog.setShowInHp(1);
                resourceLog.setRecordCount(resourceLog.getRecordCount() + 1);
                resourceLog.setUpdateTime(System.currentTimeMillis());
                if (C37771h.m155367z(context).m155371D(resourceLog) <= 0) {
                    z11 = false;
                }
                return Boolean.valueOf(z11);
            }
        }
        return Boolean.FALSE;
    }

    /* renamed from: c */
    public static /* synthetic */ Boolean m154233c(Context context, String str, ResourceLog resourceLog) {
        boolean z11;
        if (C37771h.m155367z(context).m155382l(str, resourceLog.getCataid(), resourceLog.getKey()) > 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        return Boolean.valueOf(z11);
    }

    /* renamed from: v */
    public static /* synthetic */ C32633a m154252v(C37487b0 c37487b0, Context context, int i11, int i12) {
        c37487b0.getClass();
        C37771h.m155367z(context).m155379i();
        List<ResourceLog> listM154275S = c37487b0.m154275S(context, -1);
        int size = listM154275S.size();
        if (listM154275S.size() > i11) {
            listM154275S = listM154275S.subList(0, i11);
        }
        ArrayList arrayList = new ArrayList();
        if (i12 != 0) {
            arrayList.addAll(c37487b0.m154276U(context, i12));
        }
        C32633a c32633a = new C32633a();
        c32633a.m132632e(listM154275S);
        c32633a.m132634g(arrayList);
        c32633a.m132633f(size);
        return c32633a;
    }

    /* renamed from: y */
    public static /* synthetic */ Boolean m154255y(Context context) {
        boolean z11;
        if (C37771h.m155367z(context).m155385o(AccountManager.m97946E().m97969F().getUid()) > 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        return Boolean.valueOf(z11);
    }

    /* renamed from: B */
    public LiveData<Integer> m154258B(Context context, final ResourceLog record) {
        final Context applicationContext = context.getApplicationContext();
        return Transformations.map(C40729a.m165576b(new InterfaceC40731c() { // from class: lo.r
            @Override // p1015vd.InterfaceC40731c
            public final Object doInBackground() {
                return Integer.valueOf(this.f138421a.m154257A(applicationContext, record));
            }
        }).execute(), new InterfaceC39210l() { // from class: lo.s
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                CallData callData = (CallData) obj;
                return Integer.valueOf((callData == null || !callData.isSuccess()) ? 0 : ((Integer) callData.getData()).intValue());
            }
        });
    }

    /* renamed from: D */
    public LiveData<Boolean> m154260D(Context context, final List<ResourceLog> records) {
        final Context applicationContext = context.getApplicationContext();
        return Transformations.map(C40729a.m165577c(new InterfaceC40731c() { // from class: lo.e
            @Override // p1015vd.InterfaceC40731c
            public final Object doInBackground() {
                return Boolean.valueOf(this.f138392a.m154269M(applicationContext, records));
            }
        }).execute(), new InterfaceC39210l() { // from class: lo.f
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                CallData callData = (CallData) obj;
                return Boolean.valueOf((callData == null || !callData.isSuccess()) ? false : ((Boolean) callData.getData()).booleanValue());
            }
        });
    }

    /* renamed from: G */
    public LiveData<List<ResourceLog>> m154263G(Context context, final int count) {
        final Context applicationContext = context.getApplicationContext();
        return Transformations.map(C40729a.m165577c(new InterfaceC40731c() { // from class: lo.c
            @Override // p1015vd.InterfaceC40731c
            public final Object doInBackground() {
                return this.f138383a.m154275S(applicationContext, count);
            }
        }).execute(), new InterfaceC39210l() { // from class: lo.d
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return C37487b0.m154231a((CallData) obj);
            }
        });
    }

    /* renamed from: H */
    public LiveData<List<ResourceLog>> m154264H(Context context, final int count) {
        final Context applicationContext = context.getApplicationContext();
        return Transformations.map(C40729a.m165577c(new InterfaceC40731c() { // from class: lo.x
            @Override // p1015vd.InterfaceC40731c
            public final Object doInBackground() {
                return this.f138432a.m154276U(applicationContext, count);
            }
        }).execute(), new InterfaceC39210l() { // from class: lo.y
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return C37487b0.m154244n((CallData) obj);
            }
        });
    }

    /* renamed from: I */
    public LiveData<List<ResourceLog>> m154265I(Context context, final int commonCount, final int recentCount) {
        final Context applicationContext = context.getApplicationContext();
        return Transformations.map(C40729a.m165577c(new InterfaceC40731c() { // from class: lo.t
            @Override // p1015vd.InterfaceC40731c
            public final Object doInBackground() {
                return this.f138424a.m154277V(applicationContext, commonCount, recentCount);
            }
        }).execute(), new InterfaceC39210l() { // from class: lo.u
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return C37487b0.m154239i((CallData) obj);
            }
        });
    }

    /* renamed from: J */
    public LiveData<Boolean> m154266J(Context context, final ResourceLog record) {
        final Context applicationContext = context.getApplicationContext();
        final String uid = AccountManager.m97946E().m97969F().getUid();
        return Transformations.map(C40729a.m165577c(new InterfaceC40731c() { // from class: lo.k
            @Override // p1015vd.InterfaceC40731c
            public final Object doInBackground() {
                return C37487b0.m154232b(applicationContext, uid, record);
            }
        }).execute(), new InterfaceC39210l() { // from class: lo.l
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                CallData callData = (CallData) obj;
                return Boolean.valueOf((callData == null || !callData.isSuccess()) ? false : ((Boolean) callData.getData()).booleanValue());
            }
        });
    }

    /* renamed from: M */
    public boolean m154269M(Context context, List<ResourceLog> records) {
        Context applicationContext = context.getApplicationContext();
        return C37771h.m155367z(applicationContext).m155384n(AccountManager.m97946E().m97969F().getUid(), records);
    }

    /* renamed from: N */
    public LiveData<Boolean> m154270N(Context context) {
        final Context applicationContext = context.getApplicationContext();
        return Transformations.map(C40729a.m165577c(new InterfaceC40731c() { // from class: lo.z
            @Override // p1015vd.InterfaceC40731c
            public final Object doInBackground() {
                return C37487b0.m154255y(applicationContext);
            }
        }).execute(), new InterfaceC39210l() { // from class: lo.a0
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                CallData callData = (CallData) obj;
                return Boolean.valueOf((callData == null || !callData.isSuccess()) ? false : ((Boolean) callData.getData()).booleanValue());
            }
        });
    }

    /* renamed from: Q */
    public LiveData<Boolean> m154273Q(Context context, final ResourceLog record) {
        final Context applicationContext = context.getApplicationContext();
        final String uid = AccountManager.m97946E().m97969F().getUid();
        return Transformations.map(C40729a.m165577c(new InterfaceC40731c() { // from class: lo.p
            @Override // p1015vd.InterfaceC40731c
            public final Object doInBackground() {
                return C37487b0.m154233c(applicationContext, uid, record);
            }
        }).execute(), new InterfaceC39210l() { // from class: lo.q
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                CallData callData = (CallData) obj;
                return Boolean.valueOf((callData == null || !callData.isSuccess()) ? false : ((Boolean) callData.getData()).booleanValue());
            }
        });
    }

    /* renamed from: S */
    public List<ResourceLog> m154275S(Context context, int commonUseCount) {
        Context applicationContext = context.getApplicationContext();
        List<ResourceLog> listM155394x = C37771h.m155367z(applicationContext).m155394x(AccountManager.m97946E().m97969F().getUid(), -1);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ListIterator<ResourceLog> listIterator = listM155394x.listIterator();
        while (listIterator.hasNext()) {
            ResourceLog next = listIterator.next();
            if (next.getTopSign() > 0 && next.getSpeTop() == 1) {
                arrayList.add(next);
                listIterator.remove();
            } else if (next.getTopSign() == 2) {
                arrayList3.add(next);
                listIterator.remove();
            } else if (next.getShowInHp() == 1) {
                arrayList2.add(next);
                listIterator.remove();
            }
        }
        List<ResourceLog> arrayList4 = new ArrayList<>();
        arrayList4.addAll(arrayList);
        arrayList4.addAll(arrayList3);
        arrayList4.addAll(arrayList2);
        arrayList4.addAll(listM155394x);
        if (commonUseCount > 0 && arrayList4.size() > commonUseCount) {
            arrayList4 = arrayList4.subList(0, commonUseCount);
        }
        m154274R(arrayList4);
        return arrayList4;
    }

    /* renamed from: V */
    public List<ResourceLog> m154277V(Context context, int commonUseCount, int recentUseCount) {
        Context applicationContext = context.getApplicationContext();
        C37771h.m155367z(applicationContext).m155379i();
        ArrayList arrayList = new ArrayList();
        if (commonUseCount > 0 || commonUseCount == -1) {
            arrayList.addAll(m154275S(applicationContext, commonUseCount));
        }
        if (recentUseCount <= 0 && recentUseCount != -1) {
            return arrayList;
        }
        arrayList.addAll(m154276U(applicationContext, recentUseCount));
        return arrayList;
    }

    /* renamed from: W */
    public LiveData<C32633a> m154278W(Context context, final int commonCount, final int recentCount) {
        final Context applicationContext = context.getApplicationContext();
        return Transformations.map(C40729a.m165576b(new InterfaceC40731c() { // from class: lo.v
            @Override // p1015vd.InterfaceC40731c
            public final Object doInBackground() {
                return C37487b0.m154252v(this.f138428a, applicationContext, commonCount, recentCount);
            }
        }).execute(), new InterfaceC39210l() { // from class: lo.w
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return C37487b0.m154251u((CallData) obj);
            }
        });
    }

    /* renamed from: X */
    public boolean m154279X(Context context, List<Resource> resourceList) throws InterruptedException {
        ResourceLog next;
        if (AccountManager.m97946E().m98012c0()) {
            return false;
        }
        Context applicationContext = context.getApplicationContext();
        String uid = AccountManager.m97946E().m97969F().getUid();
        List<ResourceLog> listM155394x = C37771h.m155367z(applicationContext).m155394x(uid, -1);
        if (listM155394x.size() != resourceList.size()) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        for (Resource resource : resourceList) {
            Iterator<ResourceLog> it = listM155394x.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Objects.equals(resource.getCataid(), next.getCataid()) && Objects.equals(resource.getKey(), next.getKey())) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            if (next == null) {
                return false;
            }
            arrayList.add(next);
        }
        if (C37771h.m155367z(applicationContext).m155387q(uid) <= 0) {
            return false;
        }
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            ResourceLog resourceLog = (ResourceLog) arrayList.get(i11);
            resourceLog.setOrderNumber(i11);
            resourceLog.setShowInHp(1);
        }
        C37771h.m155367z(applicationContext).m155378h(arrayList);
        return true;
    }
}
