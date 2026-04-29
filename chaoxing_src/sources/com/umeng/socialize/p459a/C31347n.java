package com.umeng.socialize.p459a;

import com.umeng.commonsdk.debug.UMRTLog;
import java.io.ByteArrayInputStream;
import java.io.OutputStream;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.socialize.a.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31347n {
    /* renamed from: a */
    public static void m127027a(byte[] bArr, OutputStream outputStream) {
        GZIPOutputStream gZIPOutputStream;
        GZIPOutputStream gZIPOutputStream2 = null;
        try {
            gZIPOutputStream = new GZIPOutputStream(outputStream);
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            gZIPOutputStream.write(bArr);
            C31336c.m126972a(gZIPOutputStream);
        } catch (Throwable th3) {
            th = th3;
            gZIPOutputStream2 = gZIPOutputStream;
            try {
                UMRTLog.m125952e("zip", th.getMessage());
            } finally {
                C31336c.m126972a(gZIPOutputStream2);
            }
        }
    }

    /* renamed from: b */
    public static void m127028b(byte[] bArr, OutputStream outputStream) {
        GZIPInputStream gZIPInputStream;
        GZIPInputStream gZIPInputStream2 = null;
        try {
            gZIPInputStream = new GZIPInputStream(new ByteArrayInputStream(bArr));
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            byte[] bArr2 = new byte[1024];
            while (true) {
                int i11 = gZIPInputStream.read(bArr2);
                if (i11 == -1) {
                    C31336c.m126972a(gZIPInputStream);
                    return;
                }
                outputStream.write(bArr2, 0, i11);
            }
        } catch (Throwable th3) {
            th = th3;
            gZIPInputStream2 = gZIPInputStream;
            try {
                UMRTLog.m125952e("unzip", th.getMessage());
            } finally {
                C31336c.m126972a(gZIPInputStream2);
            }
        }
    }
}
