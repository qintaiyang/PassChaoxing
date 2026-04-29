package com.google.gson;

import com.google.gson.internal.LinkedTreeMap;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.google.gson.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C26941k extends AbstractC26866i {

    /* renamed from: a */
    public final LinkedTreeMap<String, AbstractC26866i> f101487a = new LinkedTreeMap<>(false);

    /* renamed from: B */
    public void m108256B(String str, AbstractC26866i abstractC26866i) {
        LinkedTreeMap<String, AbstractC26866i> linkedTreeMap = this.f101487a;
        if (abstractC26866i == null) {
            abstractC26866i = C26940j.f101486a;
        }
        linkedTreeMap.put(str, abstractC26866i);
    }

    /* renamed from: C */
    public void m108257C(String str, Boolean bool) {
        m108256B(str, bool == null ? C26940j.f101486a : new C26943m(bool));
    }

    /* renamed from: E */
    public void m108258E(String str, Character ch2) {
        m108256B(str, ch2 == null ? C26940j.f101486a : new C26943m(ch2));
    }

    /* renamed from: F */
    public void m108259F(String str, Number number) {
        m108256B(str, number == null ? C26940j.f101486a : new C26943m(number));
    }

    /* renamed from: G */
    public void m108260G(String str, String str2) {
        m108256B(str, str2 == null ? C26940j.f101486a : new C26943m(str2));
    }

    /* renamed from: H */
    public Map<String, AbstractC26866i> m108261H() {
        return this.f101487a;
    }

    @Override // com.google.gson.AbstractC26866i
    /* renamed from: I, reason: merged with bridge method [inline-methods] */
    public C26941k mo108015a() {
        C26941k c26941k = new C26941k();
        for (Map.Entry<String, AbstractC26866i> entry : this.f101487a.entrySet()) {
            c26941k.m108256B(entry.getKey(), entry.getValue().mo108015a());
        }
        return c26941k;
    }

    /* renamed from: J */
    public Set<Map.Entry<String, AbstractC26866i>> m108263J() {
        return this.f101487a.entrySet();
    }

    /* renamed from: K */
    public AbstractC26866i m108264K(String str) {
        return this.f101487a.get(str);
    }

    /* renamed from: L */
    public C26863f m108265L(String str) {
        return (C26863f) this.f101487a.get(str);
    }

    /* renamed from: M */
    public C26941k m108266M(String str) {
        return (C26941k) this.f101487a.get(str);
    }

    /* renamed from: N */
    public C26943m m108267N(String str) {
        return (C26943m) this.f101487a.get(str);
    }

    /* renamed from: O */
    public boolean m108268O(String str) {
        return this.f101487a.containsKey(str);
    }

    /* renamed from: P */
    public Set<String> m108269P() {
        return this.f101487a.keySet();
    }

    /* renamed from: Q */
    public AbstractC26866i m108270Q(String str) {
        return this.f101487a.remove(str);
    }

    public boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof C26941k) && ((C26941k) obj).f101487a.equals(this.f101487a);
        }
        return true;
    }

    public int hashCode() {
        return this.f101487a.hashCode();
    }

    public boolean isEmpty() {
        return this.f101487a.size() == 0;
    }

    public int size() {
        return this.f101487a.size();
    }
}
