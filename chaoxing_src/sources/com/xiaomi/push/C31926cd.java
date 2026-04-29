package com.xiaomi.push;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.cd */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
class C31926cd {

    /* renamed from: a */
    private String f122138a;

    /* renamed from: a */
    private final ArrayList<C31925cc> f122139a = new ArrayList<>();

    public C31926cd(String str) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("the host is empty");
        }
        this.f122138a = str;
    }

    /* renamed from: a */
    public synchronized void m128940a(C31925cc c31925cc) {
        int i11 = 0;
        while (true) {
            try {
                if (i11 >= this.f122139a.size()) {
                    break;
                }
                if (this.f122139a.get(i11).m128929a(c31925cc)) {
                    this.f122139a.set(i11, c31925cc);
                    break;
                }
                i11++;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (i11 >= this.f122139a.size()) {
            this.f122139a.add(c31925cc);
        }
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f122138a);
        sb2.append("\n");
        Iterator<C31925cc> it = this.f122139a.iterator();
        while (it.hasNext()) {
            sb2.append(it.next());
        }
        return sb2.toString();
    }

    public C31926cd() {
    }

    /* renamed from: a */
    public synchronized C31925cc m128935a() {
        for (int size = this.f122139a.size() - 1; size >= 0; size--) {
            C31925cc c31925cc = this.f122139a.get(size);
            if (c31925cc.m128928a()) {
                C31929cg.m128947a().m128962a(c31925cc.m128914a());
                return c31925cc;
            }
        }
        return null;
    }

    /* renamed from: a */
    public ArrayList<C31925cc> m128938a() {
        return this.f122139a;
    }

    /* renamed from: a */
    public synchronized void m128941a(boolean z11) {
        try {
            for (int size = this.f122139a.size() - 1; size >= 0; size--) {
                C31925cc c31925cc = this.f122139a.get(size);
                if (z11) {
                    if (c31925cc.m128934c()) {
                        this.f122139a.remove(size);
                    }
                } else if (!c31925cc.mo128933b()) {
                    this.f122139a.remove(size);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: a */
    public String m128937a() {
        return this.f122138a;
    }

    /* renamed from: a */
    public synchronized JSONObject m128939a() {
        JSONObject jSONObject;
        try {
            jSONObject = new JSONObject();
            jSONObject.put("host", this.f122138a);
            JSONArray jSONArray = new JSONArray();
            Iterator<C31925cc> it = this.f122139a.iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next().m128918a());
            }
            jSONObject.put("fbs", jSONArray);
        } catch (Throwable th2) {
            throw th2;
        }
        return jSONObject;
    }

    /* renamed from: a */
    public synchronized C31926cd m128936a(JSONObject jSONObject) {
        this.f122138a = jSONObject.getString("host");
        JSONArray jSONArray = jSONObject.getJSONArray("fbs");
        for (int i11 = 0; i11 < jSONArray.length(); i11++) {
            this.f122139a.add(new C31925cc(this.f122138a).m128913a(jSONArray.getJSONObject(i11)));
        }
        return this;
    }
}
