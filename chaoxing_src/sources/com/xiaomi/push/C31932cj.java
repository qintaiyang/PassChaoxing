package com.xiaomi.push;

import com.meizu.cloud.pushsdk.constants.PushConstants;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Iterator;
import java.util.LinkedList;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.cj */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
class C31932cj implements Comparable<C31932cj> {

    /* renamed from: a */
    protected int f122162a;

    /* renamed from: a */
    private long f122163a;

    /* renamed from: a */
    String f122164a;

    /* renamed from: a */
    private final LinkedList<C31924cb> f122165a;

    public C31932cj() {
        this(null, 0);
    }

    /* renamed from: a */
    public synchronized void m128993a(C31924cb c31924cb) {
        if (c31924cb != null) {
            try {
                this.f122165a.add(c31924cb);
                int iM128909a = c31924cb.m128909a();
                if (iM128909a > 0) {
                    this.f122162a += c31924cb.m128909a();
                } else {
                    int i11 = 0;
                    for (int size = this.f122165a.size() - 1; size >= 0 && this.f122165a.get(size).m128909a() < 0; size--) {
                        i11++;
                    }
                    this.f122162a += iM128909a * i11;
                }
                if (this.f122165a.size() > 30) {
                    this.f122162a -= this.f122165a.remove().m128909a();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public C31932cj(String str) {
        this(str, 0);
    }

    public String toString() {
        return this.f122164a + Constants.COLON_SEPARATOR + this.f122162a;
    }

    public C31932cj(String str, int i11) {
        this.f122165a = new LinkedList<>();
        this.f122163a = 0L;
        this.f122164a = str;
        this.f122162a = i11;
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(C31932cj c31932cj) {
        if (c31932cj == null) {
            return 1;
        }
        return c31932cj.f122162a - this.f122162a;
    }

    /* renamed from: a */
    public synchronized JSONObject m128992a() {
        JSONObject jSONObject;
        try {
            jSONObject = new JSONObject();
            jSONObject.put(PushConstants.PUSH_NOTIFICATION_CREATE_TIMES_TAMP, this.f122163a);
            jSONObject.put("wt", this.f122162a);
            jSONObject.put("host", this.f122164a);
            JSONArray jSONArray = new JSONArray();
            Iterator<C31924cb> it = this.f122165a.iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next().m128911a());
            }
            jSONObject.put("ah", jSONArray);
        } catch (Throwable th2) {
            throw th2;
        }
        return jSONObject;
    }

    /* renamed from: a */
    public synchronized C31932cj m128991a(JSONObject jSONObject) {
        this.f122163a = jSONObject.getLong(PushConstants.PUSH_NOTIFICATION_CREATE_TIMES_TAMP);
        this.f122162a = jSONObject.getInt("wt");
        this.f122164a = jSONObject.getString("host");
        JSONArray jSONArray = jSONObject.getJSONArray("ah");
        for (int i11 = 0; i11 < jSONArray.length(); i11++) {
            this.f122165a.add(new C31924cb().m128910a(jSONArray.getJSONObject(i11)));
        }
        return this;
    }
}
