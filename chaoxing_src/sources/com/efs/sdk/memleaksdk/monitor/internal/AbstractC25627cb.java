package com.efs.sdk.memleaksdk.monitor.internal;

import androidx.collection.C0990a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: com.efs.sdk.memleaksdk.monitor.internal.cb */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public abstract class AbstractC25627cb {

    /* renamed from: a */
    @NotNull
    public static final d f97916a = new d(0);

    /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.cb$a */
    public static final class a extends AbstractC25627cb {

        /* renamed from: b */
        final boolean f97917b;

        public a(boolean z11) {
            super((byte) 0);
            this.f97917b = z11;
        }

        public boolean equals(@Nullable Object obj) {
            if (this != obj) {
                return (obj instanceof a) && this.f97917b == ((a) obj).f97917b;
            }
            return true;
        }

        public int hashCode() {
            boolean z11 = this.f97917b;
            if (z11) {
                return 1;
            }
            return z11 ? 1 : 0;
        }

        @NotNull
        public String toString() {
            return "BooleanHolder(value=" + this.f97917b + ")";
        }
    }

    /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.cb$b */
    public static final class b extends AbstractC25627cb {

        /* renamed from: b */
        private final byte f97918b;

        public b(byte b11) {
            super((byte) 0);
            this.f97918b = b11;
        }

        public boolean equals(@Nullable Object obj) {
            if (this != obj) {
                return (obj instanceof b) && this.f97918b == ((b) obj).f97918b;
            }
            return true;
        }

        public int hashCode() {
            return this.f97918b;
        }

        @NotNull
        public String toString() {
            return "ByteHolder(value=" + ((int) this.f97918b) + ")";
        }
    }

    /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.cb$c */
    public static final class c extends AbstractC25627cb {

        /* renamed from: b */
        private final char f97919b;

        public c(char c11) {
            super((byte) 0);
            this.f97919b = c11;
        }

        public boolean equals(@Nullable Object obj) {
            if (this != obj) {
                return (obj instanceof c) && this.f97919b == ((c) obj).f97919b;
            }
            return true;
        }

        public int hashCode() {
            return this.f97919b;
        }

        @NotNull
        public String toString() {
            return "CharHolder(value=" + this.f97919b + ")";
        }
    }

    /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.cb$d */
    public static final class d {
        private d() {
        }

        public /* synthetic */ d(byte b11) {
            this();
        }
    }

    /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.cb$e */
    public static final class e extends AbstractC25627cb {

        /* renamed from: b */
        private final double f97920b;

        public e(double d11) {
            super((byte) 0);
            this.f97920b = d11;
        }

        public boolean equals(@Nullable Object obj) {
            if (this != obj) {
                return (obj instanceof e) && Double.compare(this.f97920b, ((e) obj).f97920b) == 0;
            }
            return true;
        }

        public int hashCode() {
            return C25571a0.m104445a(this.f97920b);
        }

        @NotNull
        public String toString() {
            return "DoubleHolder(value=" + this.f97920b + ")";
        }
    }

    /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.cb$f */
    public static final class f extends AbstractC25627cb {

        /* renamed from: b */
        private final float f97921b;

        public f(float f11) {
            super((byte) 0);
            this.f97921b = f11;
        }

        public boolean equals(@Nullable Object obj) {
            if (this != obj) {
                return (obj instanceof f) && Float.compare(this.f97921b, ((f) obj).f97921b) == 0;
            }
            return true;
        }

        public int hashCode() {
            return Float.floatToIntBits(this.f97921b);
        }

        @NotNull
        public String toString() {
            return "FloatHolder(value=" + this.f97921b + ")";
        }
    }

    /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.cb$g */
    public static final class g extends AbstractC25627cb {

        /* renamed from: b */
        final int f97922b;

        public g(int i11) {
            super((byte) 0);
            this.f97922b = i11;
        }

        public boolean equals(@Nullable Object obj) {
            if (this != obj) {
                return (obj instanceof g) && this.f97922b == ((g) obj).f97922b;
            }
            return true;
        }

        public int hashCode() {
            return this.f97922b;
        }

        @NotNull
        public String toString() {
            return "IntHolder(value=" + this.f97922b + ")";
        }
    }

    /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.cb$h */
    public static final class h extends AbstractC25627cb {

        /* renamed from: b */
        final long f97923b;

        public h(long j11) {
            super((byte) 0);
            this.f97923b = j11;
        }

        public boolean equals(@Nullable Object obj) {
            if (this != obj) {
                return (obj instanceof h) && this.f97923b == ((h) obj).f97923b;
            }
            return true;
        }

        public int hashCode() {
            return C0990a.m1535a(this.f97923b);
        }

        @NotNull
        public String toString() {
            return "LongHolder(value=" + this.f97923b + ")";
        }
    }

    /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.cb$i */
    public static final class i extends AbstractC25627cb {

        /* renamed from: b */
        public final long f97924b;

        public i(long j11) {
            super((byte) 0);
            this.f97924b = j11;
        }

        /* renamed from: a */
        public final boolean m104760a() {
            return this.f97924b == 0;
        }

        public boolean equals(@Nullable Object obj) {
            if (this != obj) {
                return (obj instanceof i) && this.f97924b == ((i) obj).f97924b;
            }
            return true;
        }

        public int hashCode() {
            return C0990a.m1535a(this.f97924b);
        }

        @NotNull
        public String toString() {
            return "ReferenceHolder(value=" + this.f97924b + ")";
        }
    }

    /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.cb$j */
    public static final class j extends AbstractC25627cb {

        /* renamed from: b */
        private final short f97925b;

        public j(short s11) {
            super((byte) 0);
            this.f97925b = s11;
        }

        public boolean equals(@Nullable Object obj) {
            if (this != obj) {
                return (obj instanceof j) && this.f97925b == ((j) obj).f97925b;
            }
            return true;
        }

        public int hashCode() {
            return this.f97925b;
        }

        @NotNull
        public String toString() {
            return "ShortHolder(value=" + ((int) this.f97925b) + ")";
        }
    }

    private AbstractC25627cb() {
    }

    public /* synthetic */ AbstractC25627cb(byte b11) {
        this();
    }
}
