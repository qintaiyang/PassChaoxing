package com.vivo.push.restructure.p488a.p489a;

import com.vivo.push.util.C31788g;
import com.vivo.push.util.C31802u;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.vivo.push.restructure.a.a.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
abstract class AbstractC31725a<T> {

    /* renamed from: a */
    protected T f121530a;

    /* renamed from: b */
    private String f121531b;

    /* renamed from: e */
    private InterfaceC31733i f121534e;

    /* renamed from: g */
    private AbstractC31725a f121536g;

    /* renamed from: c */
    private long f121532c = -1;

    /* renamed from: d */
    private int f121533d = -1;

    /* renamed from: f */
    private boolean f121535f = false;

    /* renamed from: a */
    public abstract int mo127933a(T t11);

    /* renamed from: a */
    public final void m127936a(AbstractC31725a abstractC31725a) {
        if (this != abstractC31725a) {
            this.f121536g = abstractC31725a;
        }
    }

    /* renamed from: a */
    public final void m127935a(long j11) {
        this.f121532c = j11;
    }

    /* renamed from: b */
    public synchronized String mo127937b() {
        JSONObject jSONObject;
        jSONObject = new JSONObject();
        try {
            jSONObject.put("name", this.f121531b);
            jSONObject.put("code", this.f121533d);
            jSONObject.put("cost", this.f121532c);
        } catch (Exception e11) {
            C31802u.m128136a("AbstractMessageNodeMoni", e11);
        }
        return jSONObject.toString();
    }

    /* renamed from: c */
    public final JSONArray m127938c() {
        JSONArray jSONArray = new JSONArray();
        for (AbstractC31725a<T> abstractC31725a = this; abstractC31725a != null; abstractC31725a = abstractC31725a.f121536g) {
            try {
                jSONArray.put(abstractC31725a.mo127937b());
            } catch (Exception e11) {
                C31802u.m128136a("AbstractMessageNodeMoni", e11);
            }
        }
        return jSONArray;
    }

    public AbstractC31725a(String str, T t11, InterfaceC31733i interfaceC31733i) {
        this.f121531b = str;
        this.f121530a = t11;
        this.f121534e = interfaceC31733i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m127932d() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f121533d = mo127933a((AbstractC31725a<T>) this.f121530a);
        this.f121532c = System.currentTimeMillis() - jCurrentTimeMillis;
        int i11 = this.f121533d;
        if (i11 != 0) {
            InterfaceC31733i interfaceC31733i = this.f121534e;
            if (interfaceC31733i != null) {
                interfaceC31733i.mo127944a(this, this.f121530a, i11);
                return;
            }
            return;
        }
        AbstractC31725a abstractC31725a = this.f121536g;
        if (abstractC31725a != null) {
            abstractC31725a.m127934a();
            return;
        }
        InterfaceC31733i interfaceC31733i2 = this.f121534e;
        if (interfaceC31733i2 != null) {
            interfaceC31733i2.mo127945a((InterfaceC31733i) this.f121530a);
        }
    }

    /* renamed from: a */
    public final void m127934a() {
        if (this.f121535f) {
            C31788g.m128092a().execute(new RunnableC31726b(this));
        } else {
            m127932d();
        }
    }
}
