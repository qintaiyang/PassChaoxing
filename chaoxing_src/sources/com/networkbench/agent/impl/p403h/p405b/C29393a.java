package com.networkbench.agent.impl.p403h.p405b;

import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import com.networkbench.agent.impl.util.Logger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.h.b.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29393a {

    /* renamed from: a */
    private static final String f111046a = "NBSAgent.NBSViewsParser";

    /* renamed from: b */
    private List<View> f111047b;

    /* renamed from: c */
    private List<WindowManager.LayoutParams> f111048c;

    /* renamed from: b */
    private List<View> m118323b() {
        ArrayList arrayList = new ArrayList();
        for (View view : m118325a()) {
            if (view != null && view.getVisibility() == 0) {
                arrayList.add(view);
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public void m118326a(View view) {
    }

    /* renamed from: a */
    public List<View> m118325a() {
        ArrayList arrayList = new ArrayList();
        Iterator<View> it = this.f111047b.iterator();
        while (it.hasNext()) {
            arrayList.addAll(m118324b(it.next()));
        }
        return arrayList;
    }

    public C29393a(List<View> list, List<WindowManager.LayoutParams> list2) {
        this.f111047b = list;
        this.f111048c = list2;
    }

    /* renamed from: a */
    private Bitmap m118322a(int i11, int i12) {
        return Bitmap.createBitmap(i11, i12, Bitmap.Config.ARGB_8888);
    }

    /* renamed from: b */
    private List<View> m118324b(View view) {
        ArrayList arrayList = new ArrayList();
        if (view == null) {
            Logger.debug(f111046a, "parser error, currentView == null");
            return arrayList;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                arrayList.addAll(m118324b(viewGroup.getChildAt(i11)));
            }
            return arrayList;
        }
        arrayList.add(view);
        m118326a(view);
        return arrayList;
    }
}
