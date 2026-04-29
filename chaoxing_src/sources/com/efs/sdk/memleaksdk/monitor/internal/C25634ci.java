package com.efs.sdk.memleaksdk.monitor.internal;

import com.efs.sdk.memleaksdk.monitor.internal.AbstractC25599ba;
import com.efs.sdk.memleaksdk.monitor.internal.AbstractC25627cb;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.C35676v;
import kotlin.jvm.internal.C35682y;
import kotlin.text.C36665e;
import org.jetbrains.annotations.NotNull;

/* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ci */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class C25634ci {

    /* renamed from: a */
    @NotNull
    public static final a f97951a = new a(0);

    /* renamed from: e */
    private static final int f97952e = EnumC25616br.BOOLEAN.f97887i;

    /* renamed from: f */
    private static final int f97953f = EnumC25616br.CHAR.f97887i;

    /* renamed from: g */
    private static final int f97954g = EnumC25616br.FLOAT.f97887i;

    /* renamed from: h */
    private static final int f97955h = EnumC25616br.DOUBLE.f97887i;

    /* renamed from: i */
    private static final int f97956i = EnumC25616br.BYTE.f97887i;

    /* renamed from: j */
    private static final int f97957j = EnumC25616br.SHORT.f97887i;

    /* renamed from: k */
    private static final int f97958k = EnumC25616br.INT.f97887i;

    /* renamed from: l */
    private static final int f97959l = EnumC25616br.LONG.f97887i;

    /* renamed from: b */
    private int f97960b;

    /* renamed from: c */
    private final AbstractC25599ba.a.AbstractC42190a.b f97961c;

    /* renamed from: d */
    private final int f97962d;

    /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ci$a */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(byte b11) {
            this();
        }
    }

    /* renamed from: a */
    private final long m104792a() {
        int iM104794c;
        int i11 = this.f97962d;
        if (i11 == 1) {
            iM104794c = m104794c();
        } else if (i11 == 2) {
            iM104794c = m104796e();
        } else {
            if (i11 != 4) {
                if (i11 == 8) {
                    return m104797f();
                }
                throw new IllegalArgumentException("ID Length must be 1, 2, 4, or 8");
            }
            iM104794c = m104795d();
        }
        return iM104794c;
    }

    public C25634ci(@NotNull AbstractC25599ba.a.AbstractC42190a.b record, int i11) {
        C35645f0.m144276p(record, "record");
        this.f97961c = record;
        this.f97962d = i11;
    }

    /* renamed from: b */
    private final boolean m104793b() {
        byte[] bArr = this.f97961c.f97699a;
        int i11 = this.f97960b;
        byte b11 = bArr[i11];
        this.f97960b = i11 + 1;
        return b11 != ((byte) 0);
    }

    /* renamed from: c */
    private final byte m104794c() {
        byte[] bArr = this.f97961c.f97699a;
        int i11 = this.f97960b;
        byte b11 = bArr[i11];
        this.f97960b = i11 + 1;
        return b11;
    }

    /* renamed from: d */
    private final int m104795d() {
        int iM104768b = C25630ce.m104768b(this.f97961c.f97699a, this.f97960b);
        this.f97960b += 4;
        return iM104768b;
    }

    /* renamed from: e */
    private final short m104796e() {
        short sM104767a = C25630ce.m104767a(this.f97961c.f97699a, this.f97960b);
        this.f97960b += 2;
        return sM104767a;
    }

    /* renamed from: f */
    private final long m104797f() {
        long jM104769c = C25630ce.m104769c(this.f97961c.f97699a, this.f97960b);
        this.f97960b += 8;
        return jM104769c;
    }

    /* renamed from: g */
    private final float m104798g() {
        C35682y c35682y = C35682y.f133730a;
        return Float.intBitsToFloat(m104795d());
    }

    /* renamed from: h */
    private final double m104799h() {
        C35676v c35676v = C35676v.f133712a;
        return Double.longBitsToDouble(m104797f());
    }

    /* renamed from: i */
    private final char m104800i() {
        String str = new String(this.f97961c.f97699a, this.f97960b, 2, C36665e.f136437d);
        this.f97960b += 2;
        return str.charAt(0);
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC25627cb m104801a(@NotNull AbstractC25599ba.a.AbstractC42190a.C42191a.C42192a field) {
        C35645f0.m144276p(field, "field");
        int i11 = field.f97695b;
        if (i11 == 2) {
            return new AbstractC25627cb.i(m104792a());
        }
        if (i11 == f97952e) {
            return new AbstractC25627cb.a(m104793b());
        }
        if (i11 == f97953f) {
            return new AbstractC25627cb.c(m104800i());
        }
        if (i11 == f97954g) {
            return new AbstractC25627cb.f(m104798g());
        }
        if (i11 == f97955h) {
            return new AbstractC25627cb.e(m104799h());
        }
        if (i11 == f97956i) {
            return new AbstractC25627cb.b(m104794c());
        }
        if (i11 == f97957j) {
            return new AbstractC25627cb.j(m104796e());
        }
        if (i11 == f97958k) {
            return new AbstractC25627cb.g(m104795d());
        }
        if (i11 == f97959l) {
            return new AbstractC25627cb.h(m104797f());
        }
        throw new IllegalStateException("Unknown type " + field.f97695b);
    }
}
