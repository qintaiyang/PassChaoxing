package com.chaoxing.aicore.config;

import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.config.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5164d {

    /* renamed from: a */
    public final boolean f15207a;

    /* renamed from: b */
    public final boolean f15208b;

    /* renamed from: c */
    public final boolean f15209c;

    /* renamed from: d */
    public final boolean f15210d;

    /* renamed from: e */
    public final boolean f15211e;

    /* renamed from: f */
    public final boolean f15212f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.config.d$b */
    public static class b {

        /* renamed from: a */
        public boolean f15213a;

        /* renamed from: b */
        public boolean f15214b;

        /* renamed from: c */
        public boolean f15215c = true;

        /* renamed from: d */
        public boolean f15216d;

        /* renamed from: e */
        public boolean f15217e;

        /* renamed from: f */
        public boolean f15218f;

        /* renamed from: g */
        public C5164d m15809g() {
            return new C5164d(this);
        }

        /* renamed from: h */
        public b m15810h(boolean fullScreen) {
            this.f15213a = fullScreen;
            return this;
        }

        /* renamed from: i */
        public b m15811i(boolean showAbout) {
            this.f15216d = showAbout;
            return this;
        }

        /* renamed from: j */
        public b m15812j(boolean showPrivacyPolicy) {
            this.f15214b = showPrivacyPolicy;
            return this;
        }

        /* renamed from: k */
        public b m15813k(boolean supportFts) {
            this.f15218f = supportFts;
            return this;
        }

        /* renamed from: l */
        public b m15814l(boolean supportShare) {
            this.f15217e = supportShare;
            return this;
        }

        /* renamed from: m */
        public b m15815m(boolean supportWakeup) {
            this.f15215c = supportWakeup;
            return this;
        }
    }

    public C5164d(@NonNull b builder) {
        this.f15207a = builder.f15213a;
        this.f15208b = builder.f15214b;
        this.f15209c = builder.f15215c;
        this.f15210d = builder.f15216d;
        this.f15211e = builder.f15217e;
        this.f15212f = builder.f15218f;
    }

    /* renamed from: a */
    public boolean m15797a() {
        return this.f15207a;
    }

    /* renamed from: b */
    public boolean m15798b() {
        return this.f15210d;
    }

    /* renamed from: c */
    public boolean m15799c() {
        return this.f15208b;
    }

    /* renamed from: d */
    public boolean m15800d() {
        return this.f15212f;
    }

    /* renamed from: e */
    public boolean m15801e() {
        return this.f15211e;
    }

    /* renamed from: f */
    public boolean m15802f() {
        return this.f15209c;
    }
}
