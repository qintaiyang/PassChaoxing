package com.google.gson;

import com.google.gson.internal.C26928f;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.google.gson.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C26863f extends AbstractC26866i implements Iterable<AbstractC26866i> {

    /* renamed from: a */
    public final ArrayList<AbstractC26866i> f101243a;

    public C26863f() {
        this.f101243a = new ArrayList<>();
    }

    /* renamed from: B */
    public void m108001B(AbstractC26866i abstractC26866i) {
        if (abstractC26866i == null) {
            abstractC26866i = C26940j.f101486a;
        }
        this.f101243a.add(abstractC26866i);
    }

    /* renamed from: C */
    public void m108002C(Boolean bool) {
        this.f101243a.add(bool == null ? C26940j.f101486a : new C26943m(bool));
    }

    /* renamed from: E */
    public void m108003E(Character ch2) {
        this.f101243a.add(ch2 == null ? C26940j.f101486a : new C26943m(ch2));
    }

    /* renamed from: F */
    public void m108004F(Number number) {
        this.f101243a.add(number == null ? C26940j.f101486a : new C26943m(number));
    }

    /* renamed from: G */
    public void m108005G(String str) {
        this.f101243a.add(str == null ? C26940j.f101486a : new C26943m(str));
    }

    /* renamed from: H */
    public void m108006H(C26863f c26863f) {
        this.f101243a.addAll(c26863f.f101243a);
    }

    /* renamed from: I */
    public List<AbstractC26866i> m108007I() {
        return new C26928f(this.f101243a);
    }

    /* renamed from: J */
    public boolean m108008J(AbstractC26866i abstractC26866i) {
        return this.f101243a.contains(abstractC26866i);
    }

    @Override // com.google.gson.AbstractC26866i
    /* renamed from: K, reason: merged with bridge method [inline-methods] */
    public C26863f mo108015a() {
        if (this.f101243a.isEmpty()) {
            return new C26863f();
        }
        C26863f c26863f = new C26863f(this.f101243a.size());
        Iterator<AbstractC26866i> it = this.f101243a.iterator();
        while (it.hasNext()) {
            c26863f.m108001B(it.next().mo108015a());
        }
        return c26863f;
    }

    /* renamed from: L */
    public AbstractC26866i m108010L(int i11) {
        return this.f101243a.get(i11);
    }

    /* renamed from: M */
    public final AbstractC26866i m108011M() {
        int size = this.f101243a.size();
        if (size == 1) {
            return this.f101243a.get(0);
        }
        throw new IllegalStateException("Array must have size 1, but has size " + size);
    }

    /* renamed from: N */
    public AbstractC26866i m108012N(int i11) {
        return this.f101243a.remove(i11);
    }

    /* renamed from: O */
    public boolean m108013O(AbstractC26866i abstractC26866i) {
        return this.f101243a.remove(abstractC26866i);
    }

    /* renamed from: P */
    public AbstractC26866i m108014P(int i11, AbstractC26866i abstractC26866i) {
        ArrayList<AbstractC26866i> arrayList = this.f101243a;
        if (abstractC26866i == null) {
            abstractC26866i = C26940j.f101486a;
        }
        return arrayList.set(i11, abstractC26866i);
    }

    public boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof C26863f) && ((C26863f) obj).f101243a.equals(this.f101243a);
        }
        return true;
    }

    public int hashCode() {
        return this.f101243a.hashCode();
    }

    public boolean isEmpty() {
        return this.f101243a.isEmpty();
    }

    @Override // java.lang.Iterable
    public Iterator<AbstractC26866i> iterator() {
        return this.f101243a.iterator();
    }

    public int size() {
        return this.f101243a.size();
    }

    public C26863f(int i11) {
        this.f101243a = new ArrayList<>(i11);
    }

    @Override // com.google.gson.AbstractC26866i
    /* renamed from: c */
    public BigDecimal mo108016c() {
        return m108011M().mo108016c();
    }

    @Override // com.google.gson.AbstractC26866i
    /* renamed from: d */
    public BigInteger mo108017d() {
        return m108011M().mo108017d();
    }

    @Override // com.google.gson.AbstractC26866i
    /* renamed from: e */
    public boolean mo108018e() {
        return m108011M().mo108018e();
    }

    @Override // com.google.gson.AbstractC26866i
    /* renamed from: f */
    public byte mo108019f() {
        return m108011M().mo108019f();
    }

    @Override // com.google.gson.AbstractC26866i
    @Deprecated
    /* renamed from: h */
    public char mo108020h() {
        return m108011M().mo108020h();
    }

    @Override // com.google.gson.AbstractC26866i
    /* renamed from: i */
    public double mo108021i() {
        return m108011M().mo108021i();
    }

    @Override // com.google.gson.AbstractC26866i
    /* renamed from: k */
    public float mo108022k() {
        return m108011M().mo108022k();
    }

    @Override // com.google.gson.AbstractC26866i
    /* renamed from: l */
    public int mo108023l() {
        return m108011M().mo108023l();
    }

    @Override // com.google.gson.AbstractC26866i
    /* renamed from: s */
    public long mo108024s() {
        return m108011M().mo108024s();
    }

    @Override // com.google.gson.AbstractC26866i
    /* renamed from: t */
    public Number mo108025t() {
        return m108011M().mo108025t();
    }

    @Override // com.google.gson.AbstractC26866i
    /* renamed from: u */
    public short mo108026u() {
        return m108011M().mo108026u();
    }

    @Override // com.google.gson.AbstractC26866i
    /* renamed from: w */
    public String mo108027w() {
        return m108011M().mo108027w();
    }
}
