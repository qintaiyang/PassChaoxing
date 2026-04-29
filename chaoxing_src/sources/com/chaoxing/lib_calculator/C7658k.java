package com.chaoxing.lib_calculator;

import android.widget.PopupWindow;
import java.util.HashSet;
import java.util.Set;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.lib_calculator.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C7658k {

    /* renamed from: a */
    public Set<PopupWindow> f24827a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.lib_calculator.k$b */
    public static final class b {

        /* renamed from: a */
        public static final C7658k f24828a = new C7658k();
    }

    public C7658k() {
        this.f24827a = new HashSet();
    }

    /* renamed from: d */
    public static C7658k m28965d() {
        return b.f24828a;
    }

    /* renamed from: a */
    public void m28966a(PopupWindow popupWindow) {
        this.f24827a.add(popupWindow);
    }

    /* renamed from: b */
    public final void m28967b() {
        this.f24827a.clear();
    }

    /* renamed from: c */
    public void m28968c() {
        for (PopupWindow popupWindow : this.f24827a) {
            if (popupWindow != null && popupWindow.isShowing()) {
                popupWindow.dismiss();
            }
        }
        m28967b();
    }

    /* renamed from: e */
    public boolean m28969e() {
        Set<PopupWindow> set = this.f24827a;
        return (set == null || set.isEmpty()) ? false : true;
    }
}
