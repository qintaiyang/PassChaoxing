package com.baidu.platform.comapi.bmsdk.style;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.comapi.bmsdk.style.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4627b {

    /* renamed from: a */
    public int[] f12977a = new int[4];

    /* renamed from: b */
    public int[] f12978b;

    /* renamed from: c */
    public int[] f12979c;

    /* renamed from: d */
    public int[] f12980d;

    /* renamed from: a */
    private static void m12938a(int[] iArr, ByteBuffer byteBuffer) {
        int length = iArr.length;
        for (int i9 = 0; i9 < length; i9++) {
            iArr[i9] = byteBuffer.getInt();
        }
    }

    /* renamed from: a */
    private static void m12937a(int i9) {
        if (i9 == 0 || (i9 & 1) != 0) {
            throw new RuntimeException("invalid nine-patch: " + i9);
        }
    }

    /* renamed from: a */
    public static C4627b m12936a(byte[] bArr) {
        ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.nativeOrder());
        if (byteBufferOrder.get() == 0) {
            return null;
        }
        C4627b c4627b = new C4627b();
        c4627b.f12978b = new int[byteBufferOrder.get()];
        c4627b.f12979c = new int[byteBufferOrder.get()];
        c4627b.f12980d = new int[byteBufferOrder.get()];
        m12937a(c4627b.f12978b.length);
        m12937a(c4627b.f12979c.length);
        byteBufferOrder.getInt();
        byteBufferOrder.getInt();
        c4627b.f12977a[0] = byteBufferOrder.getInt();
        c4627b.f12977a[1] = byteBufferOrder.getInt();
        c4627b.f12977a[2] = byteBufferOrder.getInt();
        c4627b.f12977a[3] = byteBufferOrder.getInt();
        byteBufferOrder.getInt();
        m12938a(c4627b.f12978b, byteBufferOrder);
        m12938a(c4627b.f12979c, byteBufferOrder);
        m12938a(c4627b.f12980d, byteBufferOrder);
        return c4627b;
    }
}
