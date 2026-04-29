package com.huawei.secure.android.common.encrypt.utils;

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
/* renamed from: com.huawei.secure.android.common.encrypt.utils.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27867a {

    /* renamed from: a */
    private static final String f105286a = "IOUtil";

    /* renamed from: b */
    private static final int f105287b = 4096;

    /* renamed from: a */
    public static void m112705a(Cursor cursor) {
        if (cursor != null) {
            cursor.close();
        }
    }

    /* renamed from: a */
    public static void m112710a(Reader reader) throws IOException {
        m112706a((Closeable) reader);
    }

    /* renamed from: b */
    public static byte[] m112713b(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        m112702a(inputStream, byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }

    /* renamed from: a */
    public static void m112711a(Writer writer) throws IOException {
        m112706a((Closeable) writer);
    }

    /* renamed from: a */
    public static void m112708a(InputStream inputStream) throws IOException {
        m112706a((Closeable) inputStream);
    }

    /* renamed from: a */
    public static void m112709a(OutputStream outputStream) throws IOException {
        m112706a((Closeable) outputStream);
    }

    /* renamed from: a */
    public static void m112706a(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
                C27868b.m112717b(f105286a, "closeSecure IOException");
            }
        }
    }

    /* renamed from: a */
    public static long m112702a(InputStream inputStream, OutputStream outputStream) throws IOException {
        return m112703a(inputStream, outputStream, new byte[4096]);
    }

    /* renamed from: a */
    public static long m112703a(InputStream inputStream, OutputStream outputStream, byte[] bArr) throws IOException {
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
    public static InputStream m112704a(byte[] bArr) throws IOException {
        return new ByteArrayInputStream(bArr);
    }

    /* renamed from: a */
    public static void m112707a(File file) {
        if (file == null || !file.exists() || file.delete()) {
            return;
        }
        C27868b.m112717b(f105286a, "deleteSecure exception");
    }

    /* renamed from: a */
    public static void m112712a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        m112707a(new File(str));
    }
}
