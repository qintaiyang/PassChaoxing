package com.chaoxing.aicore.persistent.message.model;

import android.text.TextUtils;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import org.json.JSONObject;
import p978u5.AbstractC40442a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiErrorMessage extends AbstractC40442a {

    /* renamed from: I */
    public ErrorType f17089I;

    /* renamed from: J */
    public String f17090J;

    @Override // p978u5.AbstractC40454m
    /* renamed from: E */
    public boolean mo19404E() {
        return false;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum ErrorType {
        force_stop,
        data_error,
        request_error,
        not_support;

        public static ErrorType getErrorType(int index) {
            ErrorType[] errorTypeArrValues = values();
            if (index >= 0 && index < errorTypeArrValues.length) {
                return errorTypeArrValues[index];
            }
            return null;
        }
    }

    /* renamed from: A0 */
    public void m19433A0(ErrorType errorType) {
        this.f17089I = errorType;
    }

    @Override // p978u5.AbstractC40454m
    /* renamed from: u0 */
    public String mo19406u0() {
        if (this.f17089I == null) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(PushMessageHelper.ERROR_TYPE, this.f17089I.ordinal());
            jSONObject.put("error_name", this.f17089I.name());
            if (!TextUtils.isEmpty(this.f17090J)) {
                jSONObject.put("content", this.f17090J);
            }
            return jSONObject.toString();
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: w0 */
    public String m19435w0() {
        return this.f17090J;
    }

    /* renamed from: x0 */
    public String m19436x0() {
        if (!TextUtils.isEmpty(this.f17090J)) {
            return this.f17090J;
        }
        ErrorType errorType = this.f17089I;
        return errorType == ErrorType.data_error ? "数据异常" : errorType == ErrorType.request_error ? "请求失败" : errorType == ErrorType.not_support ? "当前版本不支持该类型，请升级客户端" : "已停止回答";
    }

    /* renamed from: y0 */
    public ErrorType m19437y0() {
        return this.f17089I;
    }

    /* renamed from: z0 */
    public void m19438z0(String content) {
        this.f17090J = content;
    }

    public AiErrorMessage() {
        this.f147684b = MessageType.ERROR;
    }

    @Override // p978u5.AbstractC40454m
    /* renamed from: v0 */
    public String mo19434v0() {
        return m19436x0();
    }
}
