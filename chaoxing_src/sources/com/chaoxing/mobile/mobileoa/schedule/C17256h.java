package com.chaoxing.mobile.mobileoa.schedule;

import android.content.Context;
import ck.C3196a;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.util.C22766f;
import com.chaoxing.study.account.AccountManager;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.mobileoa.schedule.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C17256h {

    /* renamed from: b */
    public static C17256h f61645b;

    /* renamed from: a */
    public Context f61646a;

    /* renamed from: a */
    public static C17256h m66845a(Context context) {
        if (f61645b == null) {
            synchronized (C17256h.class) {
                try {
                    if (f61645b == null) {
                        f61645b = new C17256h(context);
                    }
                } finally {
                }
            }
        }
        return f61645b;
    }

    /* renamed from: b */
    public List<ScheduleInfo> m66846b(int sortFlag) throws Throwable {
        List<ScheduleInfo> listM66794D;
        List<ScheduleInfo> listM66795E;
        List<ScheduleInfo> arrayList = new ArrayList<>();
        if (sortFlag == 0) {
            C6335d.m22919d().mo22909i("scheduleOA", "按默认序");
            listM66794D = C17255g.m66790i(this.f61646a).m66793C(0, AccountManager.m97946E().m97969F().getUid());
            listM66795E = C17255g.m66790i(this.f61646a).m66793C(1, AccountManager.m97946E().m97969F().getUid());
        } else if (sortFlag == 1) {
            C6335d.m22919d().mo22909i("scheduleOA", "按时间排序");
            List<ScheduleInfo> listM66844z = C17255g.m66790i(this.f61646a).m66844z(0, AccountManager.m97946E().m97969F().getUid());
            listM66795E = C17255g.m66790i(this.f61646a).m66795E(1, AccountManager.m97946E().m97969F().getUid());
            listM66794D = C17257i.m66847a(listM66844z);
        } else {
            if (sortFlag == 2) {
                C6335d.m22919d().mo22909i("scheduleOA", "按标签排序");
                arrayList = C17255g.m66790i(this.f61646a).m66805O(AccountManager.m97946E().m97969F().getUid());
            } else if (sortFlag == 3) {
                C6335d.m22919d().mo22909i("scheduleOA", "按优先级排序");
                listM66794D = C17255g.m66790i(this.f61646a).m66794D(0, AccountManager.m97946E().m97969F().getUid());
                listM66795E = C17255g.m66790i(this.f61646a).m66795E(1, AccountManager.m97946E().m97969F().getUid());
            }
            listM66794D = null;
            listM66795E = null;
        }
        if (!C22766f.m91330a(listM66794D)) {
            arrayList.addAll(listM66794D);
        }
        if (!C22766f.m91330a(listM66795E)) {
            arrayList.add(C3196a.m5551a(this.f61646a));
            arrayList.addAll(listM66795E);
        }
        return arrayList;
    }

    public C17256h(Context context) {
        this.f61646a = context;
    }
}
