package com.chaoxing.aicore.config;

import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.config.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5690d {

    /* renamed from: a */
    public final boolean f16934a;

    /* renamed from: b */
    public final boolean f16935b;

    /* renamed from: c */
    public final boolean f16936c;

    /* renamed from: d */
    public final boolean f16937d;

    /* renamed from: e */
    public final boolean f16938e;

    /* renamed from: f */
    public final boolean f16939f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.config.d$b */
    public static class b {

        /* renamed from: a */
        public boolean f16940a;

        /* renamed from: b */
        public boolean f16941b;

        /* renamed from: c */
        public boolean f16942c = true;

        /* renamed from: d */
        public boolean f16943d;

        /* renamed from: e */
        public boolean f16944e;

        /* renamed from: f */
        public boolean f16945f;

        /* renamed from: g */
        public C5690d m19069g() {
            return new C5690d(this);
        }

        /* renamed from: h */
        public b m19070h(boolean fullScreen) {
            this.f16940a = fullScreen;
            return this;
        }

        /* renamed from: i */
        public b m19071i(boolean showAbout) {
            this.f16943d = showAbout;
            return this;
        }

        /* renamed from: j */
        public b m19072j(boolean showPrivacyPolicy) {
            this.f16941b = showPrivacyPolicy;
            return this;
        }

        /* renamed from: k */
        public b m19073k(boolean supportFts) {
            this.f16945f = supportFts;
            return this;
        }

        /* renamed from: l */
        public b m19074l(boolean supportShare) {
            this.f16944e = supportShare;
            return this;
        }

        /* renamed from: m */
        public b m19075m(boolean supportWakeup) {
            this.f16942c = supportWakeup;
            return this;
        }
    }

    public C5690d(@NonNull b builder) {
        this.f16934a = builder.f16940a;
        this.f16935b = builder.f16941b;
        this.f16936c = builder.f16942c;
        this.f16937d = builder.f16943d;
        this.f16938e = builder.f16944e;
        this.f16939f = builder.f16945f;
    }

    /* renamed from: a */
    public boolean m19057a() {
        return this.f16934a;
    }

    /* renamed from: b */
    public boolean m19058b() {
        return this.f16937d;
    }

    /* renamed from: c */
    public boolean m19059c() {
        return this.f16935b;
    }

    /* renamed from: d */
    public boolean m19060d() {
        return this.f16939f;
    }

    /* renamed from: e */
    public boolean m19061e() {
        return this.f16938e;
    }

    /* renamed from: f */
    public boolean m19062f() {
        return this.f16936c;
    }
}
