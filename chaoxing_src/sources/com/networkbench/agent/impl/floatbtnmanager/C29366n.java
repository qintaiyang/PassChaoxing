package com.networkbench.agent.impl.floatbtnmanager;

import android.view.View;
import android.view.WindowManager;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.floatbtnmanager.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29366n {

    /* renamed from: a */
    private final View f110952a;

    /* renamed from: b */
    private final WindowManager.LayoutParams f110953b;

    /* renamed from: c */
    private final int f110954c;

    /* renamed from: d */
    private final int f110955d;

    /* renamed from: a */
    public View m118197a() {
        return this.f110952a;
    }

    /* renamed from: b */
    public int m118198b() {
        return this.f110954c;
    }

    /* renamed from: c */
    public int m118199c() {
        return this.f110955d;
    }

    /* renamed from: d */
    public WindowManager.LayoutParams m118200d() {
        return this.f110953b;
    }

    public C29366n(View view, WindowManager.LayoutParams layoutParams) {
        this.f110952a = view;
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        this.f110955d = iArr[0];
        this.f110954c = iArr[1];
        this.f110953b = layoutParams;
    }
}
