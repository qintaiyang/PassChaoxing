package com.networkbench.agent.impl.coulometry.p380a.p382b;

import com.networkbench.agent.impl.p391d.C29245h;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.coulometry.a.b.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29170f {

    /* renamed from: a */
    public String f110051a;

    /* renamed from: e */
    private float f110055e;

    /* renamed from: f */
    private float f110056f;

    /* renamed from: d */
    public long f110054d = System.currentTimeMillis();

    /* renamed from: b */
    public List<Float> f110052b = Collections.synchronizedList(new ArrayList());

    /* renamed from: c */
    public List<Float> f110053c = Collections.synchronizedList(new ArrayList());

    /* renamed from: a */
    public void m117133a() {
        Float fValueOf = Float.valueOf(0.0f);
        Iterator<Float> it = this.f110052b.iterator();
        Float fValueOf2 = fValueOf;
        while (it.hasNext()) {
            fValueOf2 = Float.valueOf(fValueOf2.floatValue() + it.next().floatValue());
        }
        Iterator<Float> it2 = this.f110053c.iterator();
        while (it2.hasNext()) {
            fValueOf = Float.valueOf(fValueOf.floatValue() + it2.next().floatValue());
        }
        if (this.f110052b.size() != 0) {
            this.f110055e = ((int) ((fValueOf2.floatValue() / this.f110052b.size()) * 100.0f)) / 100.0f;
        }
        if (this.f110053c.size() != 0) {
            this.f110056f = ((int) ((fValueOf.floatValue() / this.f110053c.size()) * 100.0f)) / 100.0f;
        }
    }

    /* renamed from: b */
    public Float m117134b() {
        float f11 = this.f110055e;
        if (f11 == 0.0f || f11 == -1.0f) {
            return null;
        }
        C29245h.m117499z("processData  : temperature " + this.f110055e);
        return Float.valueOf(this.f110055e);
    }

    /* renamed from: c */
    public Float m117135c() {
        float f11 = this.f110056f;
        if (f11 == 0.0f || f11 == -1.0f) {
            return null;
        }
        C29245h.m117499z("processData  : electric " + this.f110056f);
        return Float.valueOf(this.f110056f);
    }

    public C29170f(String str) {
        this.f110051a = str;
    }
}
