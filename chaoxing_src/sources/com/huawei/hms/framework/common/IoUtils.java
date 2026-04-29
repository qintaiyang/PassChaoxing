package com.huawei.hms.framework.common;

import android.database.Cursor;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Reader;
import java.io.Writer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class IoUtils {
    private static final int BUFF_SIZE = 4096;
    private static final int MAX_SIZE = 16777216;

    public static void closeSecure(Reader reader) throws IOException {
        closeSecure((Closeable) reader);
    }

    public static void close(Cursor cursor) {
        if (cursor != null) {
            cursor.close();
        }
    }

    public static void closeSecure(Writer writer) throws IOException {
        closeSecure((Closeable) writer);
    }

    public static byte[] toByteArray(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        copy(inputStream, byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }

    private IoUtils() {
    }

    public static void closeSecure(InputStream inputStream) throws IOException {
        closeSecure((Closeable) inputStream);
    }

    public static long copy(InputStream inputStream, OutputStream outputStream) throws IOException {
        String packageName;
        if (ContextHolder.getAppContext() != null) {
            packageName = ContextHolder.getAppContext().getPackageName();
        } else {
            packageName = "";
        }
        byte[] bArr = new byte[4096];
        long j11 = 0;
        while (true) {
            int i11 = inputStream.read(bArr);
            if (-1 != i11) {
                if (j11 > 16777216 && !"com.huawei.health".equals(packageName)) {
                    throw new IOException("input data too large for byte.");
                }
                outputStream.write(bArr, 0, i11);
                j11 += i11;
            } else {
                return j11;
            }
        }
    }

    public static void closeSecure(OutputStream outputStream) throws IOException {
        closeSecure((Closeable) outputStream);
    }

    public static void closeSecure(Closeable closeable) throws IOException {
        if (closeable == null) {
            Logger.m109882w("IOUtil", "closeable is null");
            return;
        }
        try {
            closeable.close();
        } catch (IOException e11) {
            Logger.m109883w("IOUtil", "closeSecure IOException", e11);
        }
    }
}
