package p050bq;

import ae.C0133a;
import android.content.Context;
import android.text.TextUtils;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.monitor.bean.UserEvent;
import com.chaoxing.monitor.bean.UserEventExt;
import com.chaoxing.monitor.utils.C23437d;
import com.chaoxing.monitor.utils.C23438e;
import ie.C33967m;
import java.util.ArrayList;
import p496cq.C32291a;
import p695ju.C35204b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: bq.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C3012b {

    /* renamed from: a */
    public static C3012b f3261a;

    /* renamed from: a */
    public static C3012b m4571a() {
        if (f3261a == null) {
            f3261a = new C3012b();
        }
        return f3261a;
    }

    /* renamed from: b */
    public static void m4572b(Context context, String event_id, long event_time, String event_ext) {
        try {
            UserEventExt userEventExt = (UserEventExt) C0133a.m637b(event_ext, UserEventExt.class);
            if (TextUtils.isEmpty(event_id) || event_time == 0 || userEventExt == null) {
                return;
            }
            C32291a.f124570a = C23437d.m94069b();
            String strMo46722a = C35204b.m140025b() != null ? C35204b.m140025b().mo46722a() : null;
            if (TextUtils.isEmpty(strMo46722a)) {
                return;
            }
            if (C32291a.f124570a.containsKey(strMo46722a)) {
                if (C32291a.f124570a.get(strMo46722a) != null && r1.size() <= C3011a.f3255b) {
                    C32291a.f124570a.get(strMo46722a).add(new UserEvent(event_id, event_time, userEventExt));
                }
            } else {
                ArrayList arrayList = new ArrayList();
                arrayList.add(new UserEvent(event_id, event_time, userEventExt));
                C32291a.f124570a.put(strMo46722a, arrayList);
            }
            C33967m.m137219z(context, C23438e.f86714a, C0133a.m642g(C32291a.f124570a));
        } catch (Exception e11) {
            C6335d.m22919d().mo22909i("ChaoxingMonitor", e11.getMessage());
        }
    }

    /* renamed from: c */
    public static void m4573c(Context context, String event_id, String event_name, long event_time) {
        String strMo46722a;
        try {
            if (!TextUtils.isEmpty(event_id) && event_time != 0) {
                C32291a.f124570a = C23437d.m94069b();
                if (C35204b.m140025b() != null) {
                    strMo46722a = C35204b.m140025b().mo46722a();
                } else {
                    strMo46722a = null;
                }
                if (!TextUtils.isEmpty(strMo46722a)) {
                    if (C32291a.f124570a.containsKey(strMo46722a)) {
                        if (C32291a.f124570a.get(strMo46722a) != null && r0.size() <= C3011a.f3255b) {
                            C32291a.f124570a.get(strMo46722a).add(new UserEvent(event_id, event_time));
                        }
                    } else {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(new UserEvent(event_id, event_time));
                        C32291a.f124570a.put(strMo46722a, arrayList);
                    }
                    C33967m.m137219z(context, C23438e.f86714a, C0133a.m642g(C32291a.f124570a));
                }
            }
        } catch (Exception e11) {
            C6335d.m22919d().mo22909i("ChaoxingMonitor", e11.getMessage());
        }
    }
}
