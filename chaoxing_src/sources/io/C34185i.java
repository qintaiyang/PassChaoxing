package io;

import android.app.Application;
import android.content.Context;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.library.async2.CallData;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.mobile.resource.p246ui.ResourceLog;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.model.Account;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import ml.C37771h;
import p1015vd.C40729a;
import p1015vd.InterfaceC40731c;
import p748lo.C37487b0;
import p748lo.C37495f0;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import q50.InterfaceC39210l;
import retrofit2.C39533e0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C34185i {
    /* renamed from: e */
    public static boolean m137391e(List<ResourceLog> addList) {
        DataModel<String> dataModelM160413a;
        if (addList == null || addList.isEmpty()) {
            return true;
        }
        try {
            C39533e0<DataModel<String>> c39533e0Execute = C37495f0.m154285o().m154293h(addList).execute();
            if (c39533e0Execute != null && c39533e0Execute.m160417g() && (dataModelM160413a = c39533e0Execute.m160413a()) != null) {
                if (dataModelM160413a.getResult() == 1) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        return false;
    }

    /* renamed from: g */
    public static boolean m137393g(List<ResourceLog> sortList) {
        if (sortList == null || sortList.isEmpty()) {
            return true;
        }
        try {
            C39533e0<Boolean> c39533e0Execute = C37495f0.m154285o().m154288C(sortList).execute();
            if (c39533e0Execute != null && c39533e0Execute.m160417g()) {
                if (c39533e0Execute.m160413a() == Boolean.TRUE) {
                    return true;
                }
            }
            return false;
        } catch (IOException e11) {
            e11.printStackTrace();
            return false;
        }
    }

    /* renamed from: h */
    public static boolean m137394h(List<ResourceLog> delList) {
        DataModel<String> dataModelM160413a;
        if (delList == null || delList.isEmpty()) {
            return true;
        }
        try {
            C39533e0<DataModel<String>> c39533e0Execute = C37495f0.m154285o().m154295j(delList).execute();
            if (c39533e0Execute != null && c39533e0Execute.m160417g() && (dataModelM160413a = c39533e0Execute.m160413a()) != null) {
                if (dataModelM160413a.getResult() == 1) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th2) {
            th2.printStackTrace();
            return false;
        }
    }

    /* renamed from: l */
    public static boolean m137398l(List<ResourceLog> delList, List<ResourceLog> recordList) {
        try {
            Application applicationM30979m = C8104e.m30969l().m30979m();
            if (delList != null && !delList.isEmpty()) {
                C37487b0.m154230T().m154272P(applicationM30979m, delList);
            }
            C37771h c37771h = new C37771h(applicationM30979m);
            if (c37771h.m155387q(AccountManager.m97946E().m97969F().getUid()) > 0) {
                for (int i11 = 0; i11 < recordList.size(); i11++) {
                    ResourceLog resourceLog = recordList.get(i11);
                    resourceLog.setOrderNumber(i11);
                    resourceLog.setShowInHp(1);
                }
                c37771h.m155378h(recordList);
                return true;
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        return false;
    }

    /* renamed from: c */
    public static /* synthetic */ void m137389c(List list, MutableLiveData mutableLiveData, List list2, List list3) {
        if (list == null || list.isEmpty()) {
            mutableLiveData.postValue(Boolean.valueOf(m137397k(list3, list2)));
        } else {
            mutableLiveData.postValue(Boolean.valueOf(m137398l(list2, list)));
        }
    }

    /* renamed from: i */
    public static LiveData<Boolean> m137395i(final List<ResourceLog> addList, final List<ResourceLog> delList, final List<ResourceLog> sortList) {
        final MutableLiveData mutableLiveData = new MutableLiveData();
        new Thread(new Runnable() { // from class: io.g
            @Override // java.lang.Runnable
            public final void run() {
                C34185i.m137389c(sortList, mutableLiveData, delList, addList);
            }
        }).start();
        return mutableLiveData;
    }

    /* renamed from: a */
    public static /* synthetic */ Boolean m137387a(List list, List list2, List list3) {
        if (m137391e(list) && m137394h(list2)) {
            return Boolean.valueOf(m137393g(list3));
        }
        return Boolean.TRUE;
    }

    /* renamed from: d */
    public static /* synthetic */ Boolean m137390d(Context context, Account account, List list) throws InterruptedException {
        if (C37771h.m155367z(context).m155387q(account.getUid()) > 0) {
            for (int i11 = 0; i11 < list.size(); i11++) {
                ResourceLog resourceLog = (ResourceLog) list.get(i11);
                resourceLog.setOrderNumber(i11);
                resourceLog.setShowInHp(1);
            }
            C37771h.m155367z(context).m155378h(list);
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    /* renamed from: f */
    public static void m137392f(final List<ResourceLog> addList, final List<ResourceLog> delList, final List<ResourceLog> sortList) {
        C40496a.m164887c().mo31222a(new InterfaceC40498c() { // from class: io.h
            @Override // p985ud.InterfaceC40498c
            public final Object doInBackground() {
                return C34185i.m137387a(addList, delList, sortList);
            }
        }).execute();
    }

    /* renamed from: j */
    public static LiveData<Boolean> m137396j(final Context appContext, final List<ResourceLog> recordList) {
        final Account accountM97969F = AccountManager.m97946E().m97969F();
        return Transformations.map(C40729a.m165577c(new InterfaceC40731c() { // from class: io.e
            @Override // p1015vd.InterfaceC40731c
            public final Object doInBackground() {
                return C34185i.m137390d(appContext, accountM97969F, recordList);
            }
        }).execute(), new InterfaceC39210l() { // from class: io.f
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                CallData callData = (CallData) obj;
                return Boolean.valueOf(callData != null && callData.isSuccess() && callData.getData() == Boolean.TRUE);
            }
        });
    }

    /* renamed from: k */
    public static boolean m137397k(List<ResourceLog> addList, List<ResourceLog> delList) {
        try {
            Application applicationM30979m = C8104e.m30969l().m30979m();
            if (delList != null && !delList.isEmpty()) {
                C37487b0.m154230T().m154272P(applicationM30979m, delList);
            }
            if (addList != null && !addList.isEmpty()) {
                Iterator<ResourceLog> it = addList.iterator();
                while (it.hasNext()) {
                    C37487b0.m154230T().m154257A(applicationM30979m, it.next());
                }
                return true;
            }
            return true;
        } catch (Throwable th2) {
            th2.printStackTrace();
            return false;
        }
    }
}
