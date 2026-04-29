package com.xiaomi.push;

import com.alibaba.fastjson2.InterfaceC3877j;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.zip.GZIPInputStream;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.ev */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31998ev {

    /* renamed from: a */
    public static final byte[] f122656a = {80, 85, 83, InterfaceC3877j.a.f7838j0};

    /* renamed from: a */
    private byte f122657a;

    /* renamed from: a */
    private int f122658a;

    /* renamed from: a */
    private short f122659a;

    /* renamed from: b */
    private byte[] f122660b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.xiaomi.push.ev$a */
    public static class a {

        /* renamed from: a */
        public static final c f122661a = new c();

        /* renamed from: a */
        public static final d f122662a = new d();

        /* renamed from: a */
        public static byte[] m129611a(byte[] bArr) {
            return m129612a(bArr, f122662a);
        }

        /* renamed from: a */
        public static byte[] m129612a(byte[] bArr, b bVar) {
            if (!C31998ev.m129608a(bArr)) {
                return bArr;
            }
            C31998ev c31998evM129607a = C31998ev.m129607a(bArr);
            return (c31998evM129607a.f122657a == 0 || c31998evM129607a.f122657a != bVar.mo129613a()) ? c31998evM129607a.f122660b : bVar.mo129614a(c31998evM129607a.f122660b, c31998evM129607a.f122658a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.xiaomi.push.ev$b */
    public interface b {
        /* renamed from: a */
        byte mo129613a();

        /* renamed from: a */
        byte[] mo129614a(byte[] bArr, int i11);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.xiaomi.push.ev$c */
    public static final class c {
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.xiaomi.push.ev$d */
    public static final class d implements b {
        @Override // com.xiaomi.push.C31998ev.b
        /* renamed from: a */
        public byte mo129613a() {
            return (byte) 2;
        }

        @Override // com.xiaomi.push.C31998ev.b
        /* renamed from: a */
        public byte[] mo129614a(byte[] bArr, int i11) throws Throwable {
            GZIPInputStream gZIPInputStream = null;
            try {
                GZIPInputStream gZIPInputStream2 = new GZIPInputStream(new ByteArrayInputStream(bArr), i11);
                try {
                    byte[] bArr2 = new byte[i11];
                    gZIPInputStream2.read(bArr2);
                    try {
                        gZIPInputStream2.close();
                    } catch (IOException unused) {
                    }
                    return bArr2;
                } catch (IOException unused2) {
                    gZIPInputStream = gZIPInputStream2;
                    if (gZIPInputStream != null) {
                        try {
                            gZIPInputStream.close();
                        } catch (IOException unused3) {
                        }
                    }
                    return bArr;
                } catch (Throwable th2) {
                    th = th2;
                    gZIPInputStream = gZIPInputStream2;
                    if (gZIPInputStream != null) {
                        try {
                            gZIPInputStream.close();
                        } catch (IOException unused4) {
                        }
                    }
                    throw th;
                }
            } catch (IOException unused5) {
            } catch (Throwable th3) {
                th = th3;
            }
        }
    }

    public C31998ev(byte b11, int i11, byte[] bArr) {
        this((short) 1, b11, i11, bArr);
    }

    public C31998ev(short s11, byte b11, int i11, byte[] bArr) {
        this.f122659a = s11;
        this.f122657a = b11;
        this.f122658a = i11;
        this.f122660b = bArr;
    }

    /* renamed from: a */
    public static C31998ev m129605a(byte b11, int i11, byte[] bArr) {
        return new C31998ev(b11, i11, bArr);
    }

    /* renamed from: a */
    public static C31998ev m129606a(short s11, byte b11, int i11, byte[] bArr) {
        return new C31998ev(s11, b11, i11, bArr);
    }

    /* renamed from: a */
    public static C31998ev m129607a(byte[] bArr) {
        if (m129608a(bArr)) {
            ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN);
            byteBufferOrder.getInt();
            short s11 = byteBufferOrder.getShort();
            byte b11 = byteBufferOrder.get();
            int i11 = byteBufferOrder.getInt();
            byte[] bArr2 = new byte[byteBufferOrder.getInt()];
            byteBufferOrder.get(bArr2);
            return m129606a(s11, b11, i11, bArr2);
        }
        return m129605a((byte) 0, bArr.length, bArr);
    }

    /* renamed from: a */
    public static boolean m129608a(byte[] bArr) {
        byte[] bArr2 = f122656a;
        return m129609a(bArr2, bArr, bArr2.length);
    }

    /* renamed from: a */
    public static boolean m129609a(byte[] bArr, byte[] bArr2, int i11) {
        if (bArr.length < i11 || bArr2.length < i11) {
            return false;
        }
        for (int i12 = 0; i12 < i11; i12++) {
            if (bArr[i12] != bArr2[i12]) {
                return false;
            }
        }
        return true;
    }
}
