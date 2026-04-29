package com.umeng.message.proguard;

import com.umeng.message.common.UPLog;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.u5 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class AbstractC31258u5 {
    /* renamed from: b */
    public static void m126840b(byte[] bArr, ByteArrayOutputStream byteArrayOutputStream) {
        GZIPInputStream gZIPInputStream;
        try {
            gZIPInputStream = new GZIPInputStream(new ByteArrayInputStream(bArr));
        } catch (Throwable th2) {
            th = th2;
            gZIPInputStream = null;
        }
        try {
            byte[] bArr2 = new byte[1024];
            while (true) {
                int i11 = gZIPInputStream.read(bArr2);
                if (i11 == -1) {
                    return;
                } else {
                    byteArrayOutputStream.write(bArr2, 0, i11);
                }
            }
        } catch (Throwable th3) {
            th = th3;
            try {
                UPLog.m126626e("unzip", th.getMessage());
            } finally {
                AbstractC31273v9.m126865a(gZIPInputStream);
            }
        }
    }

    /* renamed from: a */
    public static void m126839a(byte[] bArr, ByteArrayOutputStream byteArrayOutputStream) {
        GZIPOutputStream gZIPOutputStream;
        try {
            gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            try {
                gZIPOutputStream.write(bArr);
            } catch (Throwable th2) {
                th = th2;
                try {
                    UPLog.m126626e("zip", th.getMessage());
                } finally {
                    AbstractC31273v9.m126865a(gZIPOutputStream);
                }
            }
        } catch (Throwable th3) {
            th = th3;
            gZIPOutputStream = null;
        }
    }
}
