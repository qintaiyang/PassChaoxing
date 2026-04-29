package com.chaoxing.lib_calculator;

import android.app.Dialog;
import java.util.HashSet;
import java.util.Set;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.lib_calculator.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C7651d {

    /* renamed from: a */
    public Set<Dialog> f24770a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.lib_calculator.d$b */
    public static final class b {

        /* renamed from: a */
        public static final C7651d f24771a = new C7651d();
    }

    public C7651d() {
        this.f24770a = new HashSet();
    }

    /* renamed from: d */
    public static C7651d m28860d() {
        return b.f24771a;
    }

    /* renamed from: a */
    public void m28861a(Dialog dialog) {
        this.f24770a.add(dialog);
    }

    /* renamed from: b */
    public void m28862b() {
        this.f24770a.clear();
    }

    /* renamed from: c */
    public void m28863c() {
        for (Dialog dialog : this.f24770a) {
            if (dialog != null && dialog.isShowing()) {
                dialog.dismiss();
            }
        }
    }
}
