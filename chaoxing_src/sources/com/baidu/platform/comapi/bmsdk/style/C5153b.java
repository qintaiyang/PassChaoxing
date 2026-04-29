package com.baidu.platform.comapi.bmsdk.style;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.comapi.bmsdk.style.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5153b {

    /* renamed from: a */
    public int[] f14704a = new int[4];

    /* renamed from: b */
    public int[] f14705b;

    /* renamed from: c */
    public int[] f14706c;

    /* renamed from: d */
    public int[] f14707d;

    /* renamed from: a */
    private static void m16219a(int[] iArr, ByteBuffer byteBuffer) {
        int length = iArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            iArr[i11] = byteBuffer.getInt();
        }
    }

    /* renamed from: a */
    private static void m16218a(int i11) {
        if (i11 == 0 || (i11 & 1) != 0) {
            throw new RuntimeException("invalid nine-patch: " + i11);
        }
    }

    /* renamed from: a */
    public static C5153b m16217a(byte[] bArr) {
        ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.nativeOrder());
        if (byteBufferOrder.get() == 0) {
            return null;
        }
        C5153b c5153b = new C5153b();
        c5153b.f14705b = new int[byteBufferOrder.get()];
        c5153b.f14706c = new int[byteBufferOrder.get()];
        c5153b.f14707d = new int[byteBufferOrder.get()];
        m16218a(c5153b.f14705b.length);
        m16218a(c5153b.f14706c.length);
        byteBufferOrder.getInt();
        byteBufferOrder.getInt();
        c5153b.f14704a[0] = byteBufferOrder.getInt();
        c5153b.f14704a[1] = byteBufferOrder.getInt();
        c5153b.f14704a[2] = byteBufferOrder.getInt();
        c5153b.f14704a[3] = byteBufferOrder.getInt();
        byteBufferOrder.getInt();
        m16219a(c5153b.f14705b, byteBufferOrder);
        m16219a(c5153b.f14706c, byteBufferOrder);
        m16219a(c5153b.f14707d, byteBufferOrder);
        return c5153b;
    }
}
