package com.efs.sdk.memleaksdk.monitor.internal;

import androidx.collection.C0990a;
import java.util.List;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ba */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public abstract class AbstractC25599ba {

    /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ba$a */
    public static abstract class a extends AbstractC25599ba {

        /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ba$a$a, reason: collision with other inner class name */
        public static abstract class AbstractC42190a extends a {

            /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ba$a$a$a, reason: collision with other inner class name */
            public static final class C42191a extends AbstractC42190a {

                /* renamed from: a */
                private final long f97685a;

                /* renamed from: b */
                private final int f97686b;

                /* renamed from: c */
                private final long f97687c;

                /* renamed from: d */
                private final long f97688d;

                /* renamed from: e */
                private final long f97689e;

                /* renamed from: f */
                private final long f97690f;

                /* renamed from: g */
                private final int f97691g;

                /* renamed from: h */
                @NotNull
                private final List<b> f97692h;

                /* renamed from: i */
                @NotNull
                private final List<C42192a> f97693i;

                /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ba$a$a$a$a, reason: collision with other inner class name */
                public static final class C42192a {

                    /* renamed from: a */
                    final long f97694a;

                    /* renamed from: b */
                    public final int f97695b;

                    public boolean equals(@Nullable Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        if (!(obj instanceof C42192a)) {
                            return false;
                        }
                        C42192a c42192a = (C42192a) obj;
                        return this.f97694a == c42192a.f97694a && this.f97695b == c42192a.f97695b;
                    }

                    public int hashCode() {
                        return (C0990a.m1535a(this.f97694a) * 31) + this.f97695b;
                    }

                    @NotNull
                    public String toString() {
                        return "FieldRecord(nameStringId=" + this.f97694a + ", type=" + this.f97695b + ")";
                    }

                    public C42192a(long j11, int i11) {
                        this.f97694a = j11;
                        this.f97695b = i11;
                    }
                }

                /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ba$a$a$a$b */
                public static final class b {

                    /* renamed from: a */
                    final long f97696a;

                    /* renamed from: b */
                    @NotNull
                    final AbstractC25627cb f97697b;

                    /* renamed from: c */
                    private final int f97698c;

                    public b(long j11, int i11, @NotNull AbstractC25627cb value) {
                        C35645f0.m144276p(value, "value");
                        this.f97696a = j11;
                        this.f97698c = i11;
                        this.f97697b = value;
                    }

                    public boolean equals(@Nullable Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        if (!(obj instanceof b)) {
                            return false;
                        }
                        b bVar = (b) obj;
                        return this.f97696a == bVar.f97696a && this.f97698c == bVar.f97698c && C35645f0.m144267g(this.f97697b, bVar.f97697b);
                    }

                    public int hashCode() {
                        int iM1535a = ((C0990a.m1535a(this.f97696a) * 31) + this.f97698c) * 31;
                        AbstractC25627cb abstractC25627cb = this.f97697b;
                        return iM1535a + (abstractC25627cb != null ? abstractC25627cb.hashCode() : 0);
                    }

                    @NotNull
                    public String toString() {
                        return "StaticFieldRecord(nameStringId=" + this.f97696a + ", type=" + this.f97698c + ", value=" + this.f97697b + ")";
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C42191a(long j11, int i11, long j12, long j13, long j14, long j15, int i12, @NotNull List<b> staticFields, @NotNull List<C42192a> fields) {
                    super((byte) 0);
                    C35645f0.m144276p(staticFields, "staticFields");
                    C35645f0.m144276p(fields, "fields");
                    this.f97685a = j11;
                    this.f97686b = i11;
                    this.f97687c = j12;
                    this.f97688d = j13;
                    this.f97689e = j14;
                    this.f97690f = j15;
                    this.f97691g = i12;
                    this.f97692h = staticFields;
                    this.f97693i = fields;
                }
            }

            /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ba$a$a$b */
            public static final class b extends AbstractC42190a {

                /* renamed from: a */
                @NotNull
                public final byte[] f97699a;

                /* renamed from: b */
                private final long f97700b;

                /* renamed from: c */
                private final int f97701c;

                /* renamed from: d */
                private final long f97702d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(long j11, int i11, long j12, @NotNull byte[] fieldValues) {
                    super((byte) 0);
                    C35645f0.m144276p(fieldValues, "fieldValues");
                    this.f97700b = j11;
                    this.f97701c = i11;
                    this.f97702d = j12;
                    this.f97699a = fieldValues;
                }
            }

            /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ba$a$a$c */
            public static final class c extends AbstractC42190a {

                /* renamed from: a */
                @NotNull
                public final long[] f97703a;

                /* renamed from: b */
                private final long f97704b;

                /* renamed from: c */
                private final int f97705c;

                /* renamed from: d */
                private final long f97706d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public c(long j11, int i11, long j12, @NotNull long[] elementIds) {
                    super((byte) 0);
                    C35645f0.m144276p(elementIds, "elementIds");
                    this.f97704b = j11;
                    this.f97705c = i11;
                    this.f97706d = j12;
                    this.f97703a = elementIds;
                }
            }

            /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ba$a$a$d */
            public static abstract class d extends AbstractC42190a {

                /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ba$a$a$d$a, reason: collision with other inner class name */
                public static final class C42193a extends d {

                    /* renamed from: a */
                    @NotNull
                    final boolean[] f97707a;

                    /* renamed from: b */
                    private final long f97708b;

                    /* renamed from: c */
                    private final int f97709c;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C42193a(long j11, int i11, @NotNull boolean[] array) {
                        super((byte) 0);
                        C35645f0.m144276p(array, "array");
                        this.f97708b = j11;
                        this.f97709c = i11;
                        this.f97707a = array;
                    }
                }

                /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ba$a$a$d$b */
                public static final class b extends d {

                    /* renamed from: a */
                    @NotNull
                    final byte[] f97710a;

                    /* renamed from: b */
                    private final long f97711b;

                    /* renamed from: c */
                    private final int f97712c;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public b(long j11, int i11, @NotNull byte[] array) {
                        super((byte) 0);
                        C35645f0.m144276p(array, "array");
                        this.f97711b = j11;
                        this.f97712c = i11;
                        this.f97710a = array;
                    }
                }

                /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ba$a$a$d$c */
                public static final class c extends d {

                    /* renamed from: a */
                    @NotNull
                    final char[] f97713a;

                    /* renamed from: b */
                    private final long f97714b;

                    /* renamed from: c */
                    private final int f97715c;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public c(long j11, int i11, @NotNull char[] array) {
                        super((byte) 0);
                        C35645f0.m144276p(array, "array");
                        this.f97714b = j11;
                        this.f97715c = i11;
                        this.f97713a = array;
                    }
                }

                /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ba$a$a$d$d, reason: collision with other inner class name */
                public static final class C42194d extends d {

                    /* renamed from: a */
                    @NotNull
                    final double[] f97716a;

                    /* renamed from: b */
                    private final long f97717b;

                    /* renamed from: c */
                    private final int f97718c;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C42194d(long j11, int i11, @NotNull double[] array) {
                        super((byte) 0);
                        C35645f0.m144276p(array, "array");
                        this.f97717b = j11;
                        this.f97718c = i11;
                        this.f97716a = array;
                    }
                }

                /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ba$a$a$d$e */
                public static final class e extends d {

                    /* renamed from: a */
                    @NotNull
                    final float[] f97719a;

                    /* renamed from: b */
                    private final long f97720b;

                    /* renamed from: c */
                    private final int f97721c;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public e(long j11, int i11, @NotNull float[] array) {
                        super((byte) 0);
                        C35645f0.m144276p(array, "array");
                        this.f97720b = j11;
                        this.f97721c = i11;
                        this.f97719a = array;
                    }
                }

                /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ba$a$a$d$f */
                public static final class f extends d {

                    /* renamed from: a */
                    @NotNull
                    final int[] f97722a;

                    /* renamed from: b */
                    private final long f97723b;

                    /* renamed from: c */
                    private final int f97724c;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public f(long j11, int i11, @NotNull int[] array) {
                        super((byte) 0);
                        C35645f0.m144276p(array, "array");
                        this.f97723b = j11;
                        this.f97724c = i11;
                        this.f97722a = array;
                    }
                }

                /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ba$a$a$d$g */
                public static final class g extends d {

                    /* renamed from: a */
                    @NotNull
                    final long[] f97725a;

                    /* renamed from: b */
                    private final long f97726b;

                    /* renamed from: c */
                    private final int f97727c;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public g(long j11, int i11, @NotNull long[] array) {
                        super((byte) 0);
                        C35645f0.m144276p(array, "array");
                        this.f97726b = j11;
                        this.f97727c = i11;
                        this.f97725a = array;
                    }
                }

                /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ba$a$a$d$h */
                public static final class h extends d {

                    /* renamed from: a */
                    @NotNull
                    final short[] f97728a;

                    /* renamed from: b */
                    private final long f97729b;

                    /* renamed from: c */
                    private final int f97730c;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public h(long j11, int i11, @NotNull short[] array) {
                        super((byte) 0);
                        C35645f0.m144276p(array, "array");
                        this.f97729b = j11;
                        this.f97730c = i11;
                        this.f97728a = array;
                    }
                }

                private d() {
                    super((byte) 0);
                }

                public /* synthetic */ d(byte b11) {
                    this();
                }
            }

            private AbstractC42190a() {
                super((byte) 0);
            }

            public /* synthetic */ AbstractC42190a(byte b11) {
                this();
            }
        }

        private a() {
            super((byte) 0);
        }

        public /* synthetic */ a(byte b11) {
            this();
        }
    }

    private AbstractC25599ba() {
    }

    public /* synthetic */ AbstractC25599ba(byte b11) {
        this();
    }
}
