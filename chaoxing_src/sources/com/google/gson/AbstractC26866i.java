package com.google.gson;

import com.google.gson.internal.C26933k;
import java.io.IOException;
import java.io.StringWriter;
import java.math.BigDecimal;
import java.math.BigInteger;
import p052bx.C3033c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.google.gson.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class AbstractC26866i {
    /* renamed from: a */
    public abstract AbstractC26866i mo108015a();

    /* renamed from: A */
    public boolean m108029A() {
        return this instanceof C26943m;
    }

    /* renamed from: c */
    public BigDecimal mo108016c() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    /* renamed from: d */
    public BigInteger mo108017d() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    /* renamed from: e */
    public boolean mo108018e() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    /* renamed from: f */
    public byte mo108019f() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    @Deprecated
    /* renamed from: h */
    public char mo108020h() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    /* renamed from: i */
    public double mo108021i() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    /* renamed from: k */
    public float mo108022k() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    /* renamed from: l */
    public int mo108023l() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    /* renamed from: s */
    public long mo108024s() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    /* renamed from: t */
    public Number mo108025t() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public String toString() {
        try {
            StringWriter stringWriter = new StringWriter();
            C3033c c3033c = new C3033c(stringWriter);
            c3033c.m4771v0(true);
            C26933k.m108240b(this, c3033c);
            return stringWriter.toString();
        } catch (IOException e11) {
            throw new AssertionError(e11);
        }
    }

    /* renamed from: u */
    public short mo108026u() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    /* renamed from: w */
    public String mo108027w() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    /* renamed from: x */
    public boolean m108034x() {
        return this instanceof C26863f;
    }

    /* renamed from: y */
    public boolean m108035y() {
        return this instanceof C26940j;
    }

    /* renamed from: z */
    public boolean m108036z() {
        return this instanceof C26941k;
    }

    @Deprecated
    public AbstractC26866i() {
    }

    /* renamed from: m */
    public C26863f m108030m() {
        if (m108034x()) {
            return (C26863f) this;
        }
        throw new IllegalStateException("Not a JSON Array: " + this);
    }

    /* renamed from: n */
    public C26940j m108031n() {
        if (m108035y()) {
            return (C26940j) this;
        }
        throw new IllegalStateException("Not a JSON Null: " + this);
    }

    /* renamed from: o */
    public C26941k m108032o() {
        if (m108036z()) {
            return (C26941k) this;
        }
        throw new IllegalStateException("Not a JSON Object: " + this);
    }

    /* renamed from: r */
    public C26943m m108033r() {
        if (m108029A()) {
            return (C26943m) this;
        }
        throw new IllegalStateException("Not a JSON Primitive: " + this);
    }
}
