package com.umeng.socialize.tracker.utils;

import com.baidu.speech.utils.AsrError;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.socialize.tracker.utils.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public enum EnumC31465a {
    UnKnownCode(5000),
    Timeout(5001),
    NetworkUnavailable(5002),
    SSLException(5003),
    IOException(5004),
    UnKnownHostException(AsrError.ERROR_CLIENT_NEED_HTTPS_URL),
    HttpError(5006),
    EmptyResponse(5007),
    ErrorResponse(5008),
    ErrorMakeRequestBody(5009);


    /* renamed from: k */
    private final int f120872k;

    /* renamed from: b */
    private String m127182b() {
        return "错误码：" + this.f120872k + " 错误信息：";
    }

    /* renamed from: a */
    public String m127183a() {
        if (this == UnKnownCode) {
            return m127182b() + "--未知错误--";
        }
        if (this == Timeout) {
            return m127182b() + "--连接超时--";
        }
        if (this == NetworkUnavailable) {
            return m127182b() + "--网络不可用--";
        }
        if (this == SSLException) {
            return m127182b() + "--SSL证书认证失败--";
        }
        if (this == IOException) {
            return m127182b() + "--IO异常--";
        }
        if (this == HttpError) {
            return m127182b() + "--服务端返回HTTP错误--";
        }
        if (this == EmptyResponse) {
            return m127182b() + "--服务端返回数据为空--";
        }
        if (this == ErrorResponse) {
            return m127182b() + "--服务端返回错误数据--";
        }
        if (this != ErrorMakeRequestBody) {
            return "unknown";
        }
        return m127182b() + "--请求报文构建错误--";
    }

    EnumC31465a(int i11) {
        this.f120872k = i11;
    }
}
