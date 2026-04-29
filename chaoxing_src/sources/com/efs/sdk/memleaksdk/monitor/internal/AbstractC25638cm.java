package com.efs.sdk.memleaksdk.monitor.internal;

import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;

/* renamed from: com.efs.sdk.memleaksdk.monitor.internal.cm */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public abstract class AbstractC25638cm {

    /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.cm$a */
    public static final class a extends AbstractC25638cm {

        /* renamed from: a */
        public final long f98009a;

        /* renamed from: b */
        public final int f98010b;

        /* renamed from: c */
        final int f98011c;

        /* renamed from: d */
        private final long f98012d;

        /* renamed from: e */
        private final long f98013e;

        public a(long j11, long j12, int i11, long j13, int i12) {
            super((byte) 0);
            this.f98012d = j11;
            this.f98009a = j12;
            this.f98010b = i11;
            this.f98013e = j13;
            this.f98011c = i12;
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.AbstractC25638cm
        /* renamed from: a */
        public long mo104818a() {
            return this.f98012d;
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.AbstractC25638cm
        /* renamed from: b */
        public long mo104819b() {
            return this.f98013e;
        }
    }

    /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.cm$b */
    public static final class b extends AbstractC25638cm {

        /* renamed from: a */
        public final long f98014a;

        /* renamed from: b */
        private final long f98015b;

        /* renamed from: c */
        private final long f98016c;

        public b(long j11, long j12, long j13) {
            super((byte) 0);
            this.f98015b = j11;
            this.f98014a = j12;
            this.f98016c = j13;
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.AbstractC25638cm
        /* renamed from: a */
        public long mo104818a() {
            return this.f98015b;
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.AbstractC25638cm
        /* renamed from: b */
        public long mo104819b() {
            return this.f98016c;
        }
    }

    /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.cm$c */
    public static final class c extends AbstractC25638cm {

        /* renamed from: a */
        public final long f98017a;

        /* renamed from: b */
        private final long f98018b;

        /* renamed from: c */
        private final long f98019c;

        public c(long j11, long j12, long j13) {
            super((byte) 0);
            this.f98018b = j11;
            this.f98017a = j12;
            this.f98019c = j13;
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.AbstractC25638cm
        /* renamed from: a */
        public long mo104818a() {
            return this.f98018b;
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.AbstractC25638cm
        /* renamed from: b */
        public long mo104819b() {
            return this.f98019c;
        }
    }

    /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.cm$d */
    public static final class d extends AbstractC25638cm {

        /* renamed from: a */
        private final byte f98020a;

        /* renamed from: b */
        private final long f98021b;

        /* renamed from: c */
        private final long f98022c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(long j11, @NotNull EnumC25616br primitiveType, long j12) {
            super((byte) 0);
            C35645f0.m144276p(primitiveType, "primitiveType");
            this.f98021b = j11;
            this.f98022c = j12;
            this.f98020a = (byte) primitiveType.ordinal();
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.AbstractC25638cm
        /* renamed from: a */
        public long mo104818a() {
            return this.f98021b;
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.AbstractC25638cm
        /* renamed from: b */
        public long mo104819b() {
            return this.f98022c;
        }

        @NotNull
        /* renamed from: c */
        public final EnumC25616br m104820c() {
            return EnumC25616br.values()[this.f98020a];
        }
    }

    private AbstractC25638cm() {
    }

    /* renamed from: a */
    public abstract long mo104818a();

    /* renamed from: b */
    public abstract long mo104819b();

    public /* synthetic */ AbstractC25638cm(byte b11) {
        this();
    }
}
