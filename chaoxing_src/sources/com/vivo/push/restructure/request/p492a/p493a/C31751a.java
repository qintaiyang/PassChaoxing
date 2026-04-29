package com.vivo.push.restructure.request.p492a.p493a;

import com.vivo.push.restructure.request.p492a.p493a.InterfaceC31753c;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.vivo.push.restructure.request.a.a.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31751a {

    /* renamed from: a */
    private int f121577a;

    /* renamed from: b */
    private int f121578b;

    /* renamed from: c */
    private JSONArray f121579c;

    public C31751a() {
        this.f121577a = 0;
        this.f121579c = new JSONArray();
    }

    /* renamed from: a */
    public final void m127984a(int i11) {
        this.f121579c.put(i11);
    }

    /* renamed from: a */
    public final void m127985a(long j11) {
        this.f121579c.put(j11);
    }

    /* renamed from: b */
    public final long m127989b() throws JSONException {
        int i11 = this.f121577a;
        if (i11 >= this.f121578b) {
            return 0L;
        }
        JSONArray jSONArray = this.f121579c;
        this.f121577a = i11 + 1;
        return jSONArray.getLong(i11);
    }

    /* renamed from: c */
    public final String m127990c() throws JSONException {
        int i11 = this.f121577a;
        if (i11 >= this.f121578b) {
            return null;
        }
        JSONArray jSONArray = this.f121579c;
        this.f121577a = i11 + 1;
        return jSONArray.getString(i11);
    }

    /* renamed from: d */
    public final String m127991d() {
        JSONArray jSONArray = this.f121579c;
        return jSONArray != null ? jSONArray.toString() : "";
    }

    /* renamed from: a */
    public final void m127987a(String str) {
        this.f121579c.put(str);
    }

    public C31751a(String str) throws JSONException {
        this.f121577a = 0;
        JSONArray jSONArray = new JSONArray(str);
        this.f121579c = jSONArray;
        this.f121577a = 0;
        this.f121578b = jSONArray.length();
    }

    /* renamed from: a */
    public final <T extends InterfaceC31753c> void m127988a(List<T> list) {
        if (list != null) {
            this.f121579c.put(list.size());
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                this.f121579c.put(it.next().mo127774a());
            }
            return;
        }
        this.f121579c.put((Object) null);
    }

    /* renamed from: a */
    public final int m127983a() throws JSONException {
        int i11 = this.f121577a;
        if (i11 >= this.f121578b) {
            return 0;
        }
        JSONArray jSONArray = this.f121579c;
        this.f121577a = i11 + 1;
        return jSONArray.getInt(i11);
    }

    /* renamed from: a */
    public final <T extends InterfaceC31753c> void m127986a(InterfaceC31753c.a<T> aVar, List<T> list) throws JSONException {
        T tMo127777a;
        int i11 = this.f121577a;
        if (i11 < this.f121578b ? this.f121579c.isNull(i11) : true) {
            this.f121577a++;
            return;
        }
        JSONArray jSONArray = this.f121579c;
        int i12 = this.f121577a;
        this.f121577a = i12 + 1;
        int i13 = jSONArray.getInt(i12);
        for (int i14 = 0; i14 < i13; i14++) {
            int i15 = this.f121577a;
            if (i15 < this.f121578b) {
                JSONArray jSONArray2 = this.f121579c;
                this.f121577a = i15 + 1;
                tMo127777a = aVar.mo127777a(jSONArray2.getString(i15));
            } else {
                tMo127777a = null;
            }
            list.add(tMo127777a);
        }
    }
}
