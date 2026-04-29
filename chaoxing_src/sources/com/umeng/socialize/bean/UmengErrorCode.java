package com.umeng.socialize.bean;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public enum UmengErrorCode {
    UnKnowCode(2000),
    AuthorizeFailed(2002),
    ShareFailed(2003),
    RequestForUserProfileFailed(2004),
    ShareDataNil(2004),
    ShareDataTypeIllegal(2004),
    NotInstall(2008);


    /* renamed from: a */
    private final int f120655a;

    /* renamed from: a */
    private String m127080a() {
        return "错误码：" + this.f120655a + " 错误信息：";
    }

    public String getMessage() {
        if (this == UnKnowCode) {
            return m127080a() + "未知错误----";
        }
        if (this == AuthorizeFailed) {
            return m127080a() + "授权失败----";
        }
        if (this == ShareFailed) {
            return m127080a() + "分享失败----";
        }
        if (this == RequestForUserProfileFailed) {
            return m127080a() + "获取用户资料失败----";
        }
        if (this == ShareDataNil) {
            return m127080a() + "分享内容为空";
        }
        if (this == ShareDataTypeIllegal) {
            return m127080a() + "分享内容不合法----";
        }
        if (this != NotInstall) {
            return "unkonw";
        }
        return m127080a() + "没有安装应用";
    }

    UmengErrorCode(int i11) {
        this.f120655a = i11;
    }
}
