package com.umeng.message.proguard;

import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.h9 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31119h9 {

    /* renamed from: a */
    public final EnumC31232s1 f119944a;

    /* renamed from: b */
    public final JSONObject f119945b;

    /* renamed from: c */
    public final String f119946c;

    /* renamed from: d */
    public final int f119947d;

    /* renamed from: e */
    public final boolean f119948e;

    /* renamed from: f */
    public int f119949f;

    /* renamed from: g */
    public int f119950g;

    /* renamed from: h */
    public int f119951h;

    /* renamed from: i */
    public long f119952i;

    /* renamed from: j */
    public long f119953j;

    /* renamed from: k */
    public long f119954k;

    /* renamed from: l */
    public long f119955l;

    /* renamed from: m */
    public float f119956m;

    /* renamed from: n */
    public float f119957n;

    /* renamed from: o */
    public float f119958o;

    /* renamed from: p */
    public float f119959p;

    /* renamed from: q */
    public float f119960q;

    /* renamed from: r */
    public float f119961r;

    /* renamed from: s */
    public float f119962s;

    /* renamed from: t */
    public float f119963t;

    public C31119h9(JSONObject jSONObject) {
        this.f119949f = -1;
        this.f119950g = -1;
        this.f119951h = -1;
        this.f119952i = -1L;
        this.f119953j = -1L;
        this.f119954k = -1L;
        this.f119955l = -1L;
        this.f119956m = -1.0f;
        this.f119957n = -1.0f;
        this.f119958o = -1.0f;
        this.f119959p = -1.0f;
        this.f119960q = -1.0f;
        this.f119961r = -1.0f;
        this.f119962s = -1.0f;
        this.f119963t = -1.0f;
        this.f119945b = jSONObject;
        this.f119947d = jSONObject.optInt("code", -1);
        this.f119944a = AbstractC31135j3.m126758a(this);
        int iM126749a = AbstractC31121i0.m126749a(jSONObject.optInt("style", -1));
        this.f119948e = iM126749a != 0 && (iM126749a == 5 || iM126749a == 6);
    }

    public C31119h9(EnumC31232s1 enumC31232s1, String str) {
        this.f119949f = -1;
        this.f119950g = -1;
        this.f119951h = -1;
        this.f119952i = -1L;
        this.f119953j = -1L;
        this.f119954k = -1L;
        this.f119955l = -1L;
        this.f119956m = -1.0f;
        this.f119957n = -1.0f;
        this.f119958o = -1.0f;
        this.f119959p = -1.0f;
        this.f119960q = -1.0f;
        this.f119961r = -1.0f;
        this.f119962s = -1.0f;
        this.f119963t = -1.0f;
        this.f119945b = new JSONObject();
        this.f119944a = enumC31232s1;
        this.f119947d = -1;
        this.f119946c = str;
        this.f119948e = false;
    }
}
