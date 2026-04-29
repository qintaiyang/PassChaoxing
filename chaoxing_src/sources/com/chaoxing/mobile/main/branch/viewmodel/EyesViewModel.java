package com.chaoxing.mobile.main.branch.viewmodel;

import android.content.Context;
import androidx.lifecycle.ViewModel;
import java.util.ArrayList;
import java.util.List;
import mm.C37783a;
import p887qj.C39292a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class EyesViewModel extends ViewModel {
    /* renamed from: d */
    public List<String> m65672d() {
        ArrayList arrayList = new ArrayList();
        for (int i11 = 4; i11 <= 12; i11++) {
            arrayList.add((i11 * 10) + "分钟");
        }
        return arrayList;
    }

    /* renamed from: g */
    public void m65675g(Context context, int timePosition) {
        C39292a.m159901a().m159905e(context, (timePosition + 4) * 600000);
    }

    /* renamed from: a */
    public boolean m65669a(Context context) {
        boolean zM65673e = m65673e(context.getApplicationContext());
        if (zM65673e) {
            C37783a.m155428b().m155433g(context);
        } else {
            C37783a.m155428b().m155432f();
        }
        m65674f(context, !zM65673e);
        return !zM65673e;
    }

    /* renamed from: b */
    public int m65670b(Context context) {
        return (int) ((C39292a.m159901a().m159903c(context) / 1000) / 60);
    }

    /* renamed from: c */
    public int m65671c(Context context) {
        return (int) (((C39292a.m159901a().m159903c(context) / 1000) / 600) - 4);
    }

    /* renamed from: e */
    public boolean m65673e(Context context) {
        return C39292a.m159901a().m159902b(context.getApplicationContext());
    }

    /* renamed from: f */
    public void m65674f(Context context, boolean state) {
        C39292a.m159901a().m159906f(context.getApplicationContext(), state);
    }
}
