package com.chaoxing.mobile.main.branch.viewmodel;

import android.app.Application;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import com.chaoxing.mobile.main.branch.helper.C16944b;
import java.util.ArrayList;
import java.util.List;
import mm.C37783a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class YoungsterViewModel extends AndroidViewModel {
    /* renamed from: c */
    public List<String> m65680c() {
        ArrayList arrayList = new ArrayList();
        List<Integer> listM65583d = C16944b.m65580c().m65583d();
        for (int i11 = 0; i11 < listM65583d.size(); i11++) {
            arrayList.add(listM65583d.get(i11) + "分钟");
        }
        return arrayList;
    }

    public YoungsterViewModel(@NonNull Application application) {
        super(application);
    }

    /* renamed from: a */
    public int m65678a(Context context) {
        return C16944b.m65580c().m65585f(context);
    }

    /* renamed from: b */
    public int m65679b(Context context) {
        return m65681d(C16944b.m65580c().m65585f(context));
    }

    /* renamed from: d */
    public int m65681d(int time) {
        return C16944b.m65580c().m65584e(time);
    }

    /* renamed from: e */
    public int m65682e(int position) {
        return C16944b.m65580c().m65586g(position);
    }

    /* renamed from: f */
    public boolean m65683f(Context context) {
        return C16944b.m65580c().m65587h(context.getApplicationContext());
    }

    /* renamed from: g */
    public boolean m65684g(Context context) {
        boolean zM65683f = m65683f(context.getApplicationContext());
        if (zM65683f) {
            C37783a.m155428b().m155433g(context);
        } else {
            C37783a.m155428b().m155432f();
        }
        m65686i(context, !zM65683f);
        return !zM65683f;
    }

    /* renamed from: h */
    public void m65685h(Context context, int timePosition) {
        C16944b.m65580c().m65589j(context, C16944b.m65580c().m65586g(timePosition));
    }

    /* renamed from: i */
    public void m65686i(Context context, boolean state) {
        C16944b.m65580c().m65590k(context.getApplicationContext(), state);
    }
}
