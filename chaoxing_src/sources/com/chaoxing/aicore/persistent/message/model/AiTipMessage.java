package com.chaoxing.aicore.persistent.message.model;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;
import p978u5.AbstractC40454m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiTipMessage extends AbstractC40454m {

    /* renamed from: I */
    public Type f17091I = Type.clear_context;

    @Override // p978u5.AbstractC40454m
    /* renamed from: E */
    public boolean mo19404E() {
        return false;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum Type {
        clear_context;

        public static Type find(String name) {
            for (Type type : values()) {
                if (TextUtils.equals(type.name(), name)) {
                    return type;
                }
            }
            return null;
        }
    }

    @Override // p978u5.AbstractC40454m
    /* renamed from: u0 */
    public String mo19406u0() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", this.f17091I.name());
            return jSONObject.toString();
        } catch (JSONException unused) {
            return "";
        }
    }

    /* renamed from: w0 */
    public Type m19439w0() {
        return this.f17091I;
    }

    /* renamed from: x0 */
    public void m19440x0(Type type) {
        this.f17091I = type;
    }

    public AiTipMessage() {
        this.f147684b = MessageType.TIP;
    }
}
