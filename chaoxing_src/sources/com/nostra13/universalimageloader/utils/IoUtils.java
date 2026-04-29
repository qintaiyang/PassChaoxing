package com.nostra13.universalimageloader.utils;

import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class IoUtils {
    public static final int CONTINUE_LOADING_PERCENTAGE = 75;
    public static final int DEFAULT_BUFFER_SIZE = 32768;
    public static final int DEFAULT_IMAGE_TOTAL_SIZE = 512000;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface CopyListener {
        boolean onBytesCopied(int i11, int i12);
    }

    public static boolean copyStream(InputStream inputStream, OutputStream outputStream, CopyListener copyListener) throws IOException {
        return copyStream(inputStream, outputStream, copyListener, 32768);
    }

    public static void closeSilently(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception unused) {
            }
        }
    }

    public static boolean copyStream(InputStream inputStream, OutputStream outputStream, CopyListener copyListener, int i11) throws IOException {
        int iAvailable = inputStream.available();
        if (iAvailable <= 0) {
            iAvailable = DEFAULT_IMAGE_TOTAL_SIZE;
        }
        byte[] bArr = new byte[i11];
        if (shouldStopLoading(copyListener, 0, iAvailable)) {
            return false;
        }
        int i12 = 0;
        do {
            int i13 = inputStream.read(bArr, 0, i11);
            if (i13 == -1) {
                outputStream.flush();
                return true;
            }
            outputStream.write(bArr, 0, i13);
            i12 += i13;
        } while (!shouldStopLoading(copyListener, i12, iAvailable));
        return false;
    }

    private static boolean shouldStopLoading(CopyListener copyListener, int i11, int i12) {
        return (copyListener == null || copyListener.onBytesCopied(i11, i12) || (i11 * 100) / i12 >= 75) ? false : true;
    }

    private IoUtils() {
    }

    public static void readAndCloseStream(InputStream inputStream) throws IOException {
        do {
            try {
            } catch (IOException unused) {
                return;
            } finally {
                closeSilently(inputStream);
            }
        } while (inputStream.read(new byte[32768], 0, 32768) != -1);
    }
}
