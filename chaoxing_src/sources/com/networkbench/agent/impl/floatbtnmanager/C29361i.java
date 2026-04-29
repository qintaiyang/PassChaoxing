package com.networkbench.agent.impl.floatbtnmanager;

import android.app.Activity;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.floatbtnmanager.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29361i {
    /* renamed from: a */
    public static List<FloatingViewItem> m118181a(Activity activity, C29363k c29363k) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ActionFloatingViewItem(activity, c29363k));
        arrayList.add(new OverviewFloatBtn(activity, c29363k));
        arrayList.add(new ActionFloagintBtn(activity, c29363k));
        arrayList.add(new PageFloatingBtn(activity, c29363k));
        arrayList.add(new ExistFloatingBtn(activity, c29363k));
        return arrayList;
    }
}
