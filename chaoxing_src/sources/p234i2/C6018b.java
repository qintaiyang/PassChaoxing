package p234i2;

import android.text.TextUtils;
import org.json.JSONObject;
import p284n2.C6271d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: i2.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C6018b {

    /* renamed from: a */
    public final String f18721a;

    /* renamed from: b */
    public final String f18722b;

    /* renamed from: a */
    public String m20284a() {
        return this.f18722b;
    }

    /* renamed from: b */
    public String m20285b() {
        return this.f18721a;
    }

    /* renamed from: c */
    public JSONObject m20286c() {
        if (TextUtils.isEmpty(this.f18722b)) {
            return null;
        }
        try {
            return new JSONObject(this.f18722b);
        } catch (Exception e10) {
            C6271d.m20878e(e10);
            return null;
        }
    }

    public String toString() {
        return String.format("<Letter envelop=%s body=%s>", this.f18721a, this.f18722b);
    }

    public C6018b(String str, String str2) {
        this.f18721a = str;
        this.f18722b = str2;
    }
}
