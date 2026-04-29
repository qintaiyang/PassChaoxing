package p643i2;

import android.text.TextUtils;
import org.json.JSONObject;
import p774n2.C37848d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: i2.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C33804b {

    /* renamed from: a */
    public final String f129168a;

    /* renamed from: b */
    public final String f129169b;

    /* renamed from: a */
    public String m136813a() {
        return this.f129169b;
    }

    /* renamed from: b */
    public String m136814b() {
        return this.f129168a;
    }

    /* renamed from: c */
    public JSONObject m136815c() {
        if (TextUtils.isEmpty(this.f129169b)) {
            return null;
        }
        try {
            return new JSONObject(this.f129169b);
        } catch (Exception e11) {
            C37848d.m155690e(e11);
            return null;
        }
    }

    public String toString() {
        return String.format("<Letter envelop=%s body=%s>", this.f129168a, this.f129169b);
    }

    public C33804b(String str, String str2) {
        this.f129168a = str;
        this.f129169b = str2;
    }
}
