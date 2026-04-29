package com.huawei.secure.android.common.ssl.util;

import android.database.Cursor;
import android.text.TextUtils;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Reader;
import java.io.Writer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.secure.android.common.ssl.util.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class AbstractC27879d {

    /* renamed from: a */
    private static final String f105421a = "IOUtil";

    /* renamed from: b */
    private static final int f105422b = 4096;

    /* renamed from: a */
    public static void m112793a(Cursor cursor) {
        if (cursor != null) {
            cursor.close();
        }
    }

    /* renamed from: a */
    public static void m112798a(Reader reader) throws IOException {
        m112794a((Closeable) reader);
    }

    /* renamed from: b */
    public static byte[] m112801b(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        m112790a(inputStream, byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }

    /* renamed from: a */
    public static void m112799a(Writer writer) throws IOException {
        m112794a((Closeable) writer);
    }

    /* renamed from: a */
    public static void m112796a(InputStream inputStream) throws IOException {
        m112794a((Closeable) inputStream);
    }

    /* renamed from: a */
    public static void m112797a(OutputStream outputStream) throws IOException {
        m112794a((Closeable) outputStream);
    }

    /* renamed from: a */
    public static void m112794a(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
                C27880e.m112805b(f105421a, "closeSecure IOException");
            }
        }
    }

    /* renamed from: a */
    public static long m112790a(InputStream inputStream, OutputStream outputStream) throws IOException {
        return m112791a(inputStream, outputStream, new byte[4096]);
    }

    /* renamed from: a */
    public static long m112791a(InputStream inputStream, OutputStream outputStream, byte[] bArr) throws IOException {
        long j11 = 0;
        while (true) {
            int i11 = inputStream.read(bArr);
            if (-1 == i11) {
                return j11;
            }
            outputStream.write(bArr, 0, i11);
            j11 += i11;
        }
    }

    /* renamed from: a */
    public static InputStream m112792a(byte[] bArr) throws IOException {
        return new ByteArrayInputStream(bArr);
    }

    /* renamed from: a */
    public static void m112795a(File file) {
        if (file == null || !file.exists() || file.delete()) {
            return;
        }
        C27880e.m112805b(f105421a, "deleteSecure exception");
    }

    /* renamed from: a */
    public static void m112800a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        m112795a(new File(str));
    }
}
