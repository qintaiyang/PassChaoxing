package com.huawei.hms.push;

import com.huawei.hms.aaid.constant.ErrorEnum;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class BaseException extends Exception {

    /* renamed from: a */
    private final int f103476a;

    /* renamed from: b */
    private final ErrorEnum f103477b;

    public int getErrorCode() {
        return this.f103476a;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.f103477b.getMessage();
    }

    public BaseException(int i11) {
        ErrorEnum errorEnumFromCode = ErrorEnum.fromCode(i11);
        this.f103477b = errorEnumFromCode;
        this.f103476a = errorEnumFromCode.getExternalCode();
    }
}
