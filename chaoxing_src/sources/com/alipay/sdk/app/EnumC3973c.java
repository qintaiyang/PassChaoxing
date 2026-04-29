package com.alipay.sdk.app;

import com.baidu.platform.comapi.map.NodeType;
import com.baidu.speech.utils.AsrError;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alipay.sdk.app.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public enum EnumC3973c {
    SUCCEEDED(OpenAuthTask.f7936g, "处理成功"),
    FAILED(4000, "系统繁忙，请稍后再试"),
    CANCELED(AsrError.ERROR_SPEECH_TOO_LONG, "用户取消"),
    NETWORK_ERROR(NodeType.E_TRAFFIC_UGC, "网络连接异常"),
    PARAMS_ERROR(4001, "参数错误"),
    DOUBLE_REQUEST(5000, "重复请求"),
    PAY_WAITTING(8000, "支付结果确认中");


    /* renamed from: a */
    public int f7991a;

    /* renamed from: b */
    public String f7992b;

    /* renamed from: a */
    public void m8742a(int i9) {
        this.f7991a = i9;
    }

    /* renamed from: b */
    public int m8744b() {
        return this.f7991a;
    }

    /* renamed from: b */
    public static EnumC3973c m8740b(int i9) {
        return i9 != 4001 ? i9 != 5000 ? i9 != 8000 ? i9 != 9000 ? i9 != 6001 ? i9 != 6002 ? FAILED : NETWORK_ERROR : CANCELED : SUCCEEDED : PAY_WAITTING : DOUBLE_REQUEST : PARAMS_ERROR;
    }

    /* renamed from: a */
    public void m8743a(String str) {
        this.f7992b = str;
    }

    EnumC3973c(int i9, String str) {
        this.f7991a = i9;
        this.f7992b = str;
    }

    /* renamed from: a */
    public String m8741a() {
        return this.f7992b;
    }
}
