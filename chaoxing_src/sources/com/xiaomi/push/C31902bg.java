package com.xiaomi.push;

import android.text.TextUtils;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.LinkedHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.bg */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31902bg extends JSONObject implements InterfaceC31900be {

    /* renamed from: a */
    private static final int f122042a = 2;

    /* renamed from: b */
    private static final int f122043b = 3;

    /* renamed from: a */
    private final LinkedHashMap<String, Integer> f122044a = new LinkedHashMap<>();

    @Override // org.json.JSONObject
    public JSONObject put(String str, int i11) {
        if (!TextUtils.isEmpty(str)) {
            this.f122044a.put(str, Integer.valueOf(str.length() + String.valueOf(i11).length() + f122043b));
        }
        return super.put(str, i11);
    }

    @Override // com.xiaomi.push.InterfaceC31900be
    /* renamed from: a */
    public int mo128785a() {
        int iIntValue = f122042a;
        Iterator<Integer> it = this.f122044a.values().iterator();
        while (it.hasNext()) {
            iIntValue += it.next().intValue();
        }
        return iIntValue + (length() - 1);
    }

    @Override // org.json.JSONObject
    public Object remove(String str) {
        this.f122044a.remove(str);
        return super.remove(str);
    }

    @Override // org.json.JSONObject
    public JSONObject put(String str, long j11) {
        if (!TextUtils.isEmpty(str)) {
            this.f122044a.put(str, Integer.valueOf(str.length() + String.valueOf(j11).length() + f122043b));
        }
        return super.put(str, j11);
    }

    @Override // org.json.JSONObject
    public JSONObject put(String str, double d11) {
        if (!TextUtils.isEmpty(str)) {
            this.f122044a.put(str, Integer.valueOf(str.length() + String.valueOf(d11).length() + f122043b));
        }
        return super.put(str, d11);
    }

    @Override // org.json.JSONObject
    public JSONObject put(String str, Object obj) throws JSONException {
        JSONObject jSONObjectPut = super.put(str, obj);
        if (!TextUtils.isEmpty(str) && obj != null) {
            if (obj instanceof InterfaceC31900be) {
                this.f122044a.put(str, Integer.valueOf(str.length() + ((InterfaceC31900be) obj).mo128785a() + f122043b));
                return jSONObjectPut;
            }
            this.f122044a.put(str, Integer.valueOf(str.length() + String.valueOf(obj).getBytes(StandardCharsets.UTF_8).length + f122043b + f122042a));
        }
        return jSONObjectPut;
    }

    @Override // org.json.JSONObject
    public JSONObject put(String str, boolean z11) {
        if (!TextUtils.isEmpty(str)) {
            this.f122044a.put(str, Integer.valueOf(str.length() + String.valueOf(z11).length() + f122043b));
        }
        return super.put(str, z11);
    }
}
