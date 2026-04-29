package com.coralline.sea01;

import android.util.Pair;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.coralline.sea01.w */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25363w {

    /* renamed from: b */
    public static C25363w f96530b;

    /* renamed from: a */
    public JSONObject f96531a = new JSONObject();

    /* renamed from: a */
    public static synchronized C25363w m103662a() {
        try {
            if (f96530b == null) {
                f96530b = new C25363w();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f96530b;
    }

    /* renamed from: a */
    public void m103663a(Object obj) {
        if (obj == null) {
            return;
        }
        Iterator it = ((ArrayList) obj).iterator();
        while (it.hasNext()) {
            try {
                this.f96531a.put((String) it.next(), 0);
            } catch (JSONException unused) {
            }
        }
    }

    /* renamed from: b */
    public void m103664b(Object obj) {
        if (obj == null) {
            return;
        }
        Pair pair = (Pair) obj;
        try {
            this.f96531a.put((String) pair.first, pair.second);
        } catch (JSONException unused) {
        }
    }
}
