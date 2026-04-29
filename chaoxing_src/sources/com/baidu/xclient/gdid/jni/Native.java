package com.baidu.xclient.gdid.jni;

import com.baidu.xclient.gdid.p206j.C5388f;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class Native {

    /* renamed from: a */
    public static String f15508a = "";

    /* renamed from: ac */
    public native byte[] m17145ac(byte[] bArr, byte[] bArr2);

    public native byte[] acn(byte[] bArr, byte[] bArr2);

    /* renamed from: dc */
    public native byte[] m17146dc(byte[] bArr, byte[] bArr2);

    public native byte[] dcn(byte[] bArr, byte[] bArr2);

    public native Object jnictl(int i11, Object obj, Object obj2, Object obj3);

    static {
        try {
            System.loadLibrary("tiny_magic");
        } catch (Throwable th2) {
            f15508a = C5388f.m17143b(th2).replaceAll("\t", ";").replaceAll("\n", ";");
            throw th2;
        }
    }

    /* renamed from: a */
    public String m17144a() {
        return f15508a;
    }
}
