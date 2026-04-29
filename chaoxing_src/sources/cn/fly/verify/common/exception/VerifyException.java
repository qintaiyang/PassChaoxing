package cn.fly.verify.common.exception;

import cn.fly.tools.utils.ReflectHelper;
import cn.fly.verify.EnumC3588m;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class VerifyException extends Exception {
    protected int code;
    private String extraDesc;
    private VerifyException inner;
    private String message;

    public VerifyException(int i11, String str) {
        super(str);
        this.message = str;
        this.code = i11;
    }

    @Deprecated
    public VerifyException(int i11, String str, Throwable th2) {
        super(str, th2);
        this.message = str;
        this.code = i11;
    }

    public static boolean isPrivacy(VerifyException verifyException) {
        return verifyException != null && verifyException.getCode() == EnumC3588m.C_PRIVACY_NOT_ACCEPTED_ERROR.m8920a();
    }

    public int getCode() {
        return this.code;
    }

    public String getExtraDesc() {
        return this.extraDesc;
    }

    public VerifyException getInner() {
        return this.inner;
    }

    public void setExtraDesc(String str) {
        this.extraDesc = str;
        setMessage(this.message + ": " + str);
    }

    public void setInner(VerifyException verifyException) {
        this.inner = verifyException;
    }

    public void setMessage(String str) {
        this.message = str;
        try {
            ReflectHelper.setInstanceField(this, "detailMessage", str);
        } catch (Throwable unused) {
        }
    }

    @Override // java.lang.Throwable
    public String toString() {
        return "{\"code\": " + this.code + ", \"message\": \"" + getMessage() + "\"}";
    }

    public VerifyException(EnumC3588m enumC3588m) {
        super(enumC3588m.m8921b());
        this.message = enumC3588m.m8921b();
        this.code = enumC3588m.m8920a();
    }

    @Deprecated
    public VerifyException(EnumC3588m enumC3588m, Throwable th2) {
        super(enumC3588m.m8921b(), th2);
        this.message = enumC3588m.m8921b();
        this.code = enumC3588m.m8920a();
    }

    @Deprecated
    public VerifyException(Throwable th2) {
        super(th2);
    }
}
