package com.efs.sdk.memleaksdk.monitor.internal;

/* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ai */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25580ai {

    /* renamed from: a */
    public static final C25580ai f97416a;

    /* renamed from: b */
    public static final C25580ai f97417b;

    /* renamed from: c */
    public static final C25580ai f97418c;

    /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ai$a */
    public static class a extends C25580ai {
        private a() {
            super((byte) 0);
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.C25580ai
        /* renamed from: a */
        public float mo104463a(long j11) {
            return j11;
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.C25580ai
        /* renamed from: b */
        public float mo104464b(long j11) {
            return (j11 / 1024.0f) / 1024.0f;
        }

        public /* synthetic */ a(byte b11) {
            this();
        }
    }

    /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ai$b */
    public static class b extends C25580ai {
        private b() {
            super((byte) 0);
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.C25580ai
        /* renamed from: a */
        public float mo104463a(long j11) {
            return j11 * 1024.0f;
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.C25580ai
        /* renamed from: b */
        public float mo104464b(long j11) {
            return j11 / 1024.0f;
        }

        public /* synthetic */ b(byte b11) {
            this();
        }
    }

    /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ai$c */
    public static class c extends C25580ai {
        private c() {
            super((byte) 0);
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.C25580ai
        /* renamed from: a */
        public float mo104463a(long j11) {
            return j11 * 1024.0f * 1024.0f;
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.C25580ai
        /* renamed from: b */
        public float mo104464b(long j11) {
            return j11;
        }

        public /* synthetic */ c(byte b11) {
            this();
        }
    }

    public /* synthetic */ C25580ai(byte b11) {
        this();
    }

    /* renamed from: a */
    public float mo104463a(long j11) {
        return 0.0f;
    }

    /* renamed from: b */
    public float mo104464b(long j11) {
        return 0.0f;
    }

    static {
        byte b11 = 0;
        f97416a = new a(b11);
        f97417b = new b(b11);
        f97418c = new c(b11);
    }

    private C25580ai() {
    }

    /* renamed from: a */
    public float m104462a(int i11) {
        return mo104463a(i11);
    }
}
