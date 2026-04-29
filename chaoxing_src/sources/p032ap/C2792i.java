package p032ap;

import android.app.Application;
import android.content.Context;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Transformations;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.library.async2.CallData;
import com.chaoxing.mobile.clouddisk.C10355f0;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.p246ui.ResourceLog;
import com.chaoxing.study.account.AccountManager;
import java.util.List;
import ml.C37771h;
import p1015vd.C40729a;
import p1015vd.InterfaceC40731c;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ap.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C2792i {
    /* renamed from: a */
    public static /* synthetic */ ResourceLog m2915a(Context context, String str) {
        List<ResourceLog> listM155391u = C37771h.m155367z(context).m155391u(str, "100000002");
        if (listM155391u != null && !listM155391u.isEmpty()) {
            for (ResourceLog resourceLog : listM155391u) {
                if (resourceLog.getResource().getContents() instanceof Course) {
                    return resourceLog;
                }
            }
            return null;
        }
        return null;
    }

    /* renamed from: b */
    public static /* synthetic */ ResourceLog m2916b(CallData callData) {
        if (callData.isSuccess()) {
            return (ResourceLog) callData.getData();
        }
        return null;
    }

    /* renamed from: c */
    public static /* synthetic */ ResourceLog m2917c(CallData callData) {
        if (callData.isSuccess()) {
            return (ResourceLog) callData.getData();
        }
        return null;
    }

    /* renamed from: d */
    public static /* synthetic */ ResourceLog m2918d(Context context, String str) {
        List<ResourceLog> listM155391u = C37771h.m155367z(context).m155391u(str, "100000019");
        if (listM155391u != null && !listM155391u.isEmpty()) {
            for (ResourceLog resourceLog : listM155391u) {
                if (C10355f0.m39479f0(C10355f0.m39488k(resourceLog.getResource()))) {
                    return resourceLog;
                }
            }
            return null;
        }
        return null;
    }

    /* renamed from: e */
    public static LiveData<ResourceLog> m2919e() {
        final Application applicationM30979m = C8104e.m30969l().m30979m();
        final String uid = AccountManager.m97946E().m97969F().getUid();
        return Transformations.map(C40729a.m165577c(new InterfaceC40731c() { // from class: ap.g
            @Override // p1015vd.InterfaceC40731c
            public final Object doInBackground() {
                return C2792i.m2915a(applicationM30979m, uid);
            }
        }).execute(), new InterfaceC39210l() { // from class: ap.h
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return C2792i.m2916b((CallData) obj);
            }
        });
    }

    /* renamed from: f */
    public static Resource m2920f() {
        Application applicationM30979m = C8104e.m30969l().m30979m();
        List<ResourceLog> listM155391u = C37771h.m155367z(applicationM30979m).m155391u(AccountManager.m97946E().m97969F().getUid(), "100000002");
        if (listM155391u != null && !listM155391u.isEmpty()) {
            for (ResourceLog resourceLog : listM155391u) {
                if (resourceLog.getResource().getContents() instanceof Course) {
                    return resourceLog.getResource();
                }
            }
        }
        return null;
    }

    /* renamed from: g */
    public static LiveData<ResourceLog> m2921g() {
        final Application applicationM30979m = C8104e.m30969l().m30979m();
        final String uid = AccountManager.m97946E().m97969F().getUid();
        return Transformations.map(C40729a.m165577c(new InterfaceC40731c() { // from class: ap.e
            @Override // p1015vd.InterfaceC40731c
            public final Object doInBackground() {
                return C2792i.m2918d(applicationM30979m, uid);
            }
        }).execute(), new InterfaceC39210l() { // from class: ap.f
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return C2792i.m2917c((CallData) obj);
            }
        });
    }

    /* renamed from: h */
    public static Resource m2922h() {
        Application applicationM30979m = C8104e.m30969l().m30979m();
        List<ResourceLog> listM155391u = C37771h.m155367z(applicationM30979m).m155391u(AccountManager.m97946E().m97969F().getUid(), "100000019");
        if (listM155391u != null && !listM155391u.isEmpty()) {
            for (ResourceLog resourceLog : listM155391u) {
                if (C10355f0.m39479f0(C10355f0.m39488k(resourceLog.getResource()))) {
                    return resourceLog.getResource();
                }
            }
        }
        return null;
    }
}
