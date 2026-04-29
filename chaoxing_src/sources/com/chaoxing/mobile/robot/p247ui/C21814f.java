package com.chaoxing.mobile.robot.p247ui;

import com.airbnb.lottie.LottieAnimationView;
import com.chaoxing.mobile.robot.p247ui.C21817i;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.robot.ui.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C21814f {

    /* renamed from: a */
    public LottieAnimationView f80396a;

    /* renamed from: b */
    public Runnable f80397b = new a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.robot.ui.f$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C21814f.this.m86240b();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: b */
    public final void m86240b() {
        this.f80396a.m9206C();
        this.f80396a.removeCallbacks(this.f80397b);
        this.f80396a.postDelayed(this.f80397b, 5000L);
    }

    /* renamed from: d */
    public void m86242d() {
        this.f80396a.clearAnimation();
        this.f80396a.removeCallbacks(this.f80397b);
    }

    public C21814f(LottieAnimationView emojiView) {
        this.f80396a = emojiView;
    }

    /* renamed from: c */
    public void m86241c(int emojiType) {
        m86242d();
        this.f80396a.setAnimation(C21817i.d.m86261a(emojiType));
        m86240b();
    }
}
