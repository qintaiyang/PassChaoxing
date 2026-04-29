package com.huawei.hms.p317ml.common.utils;

import java.io.Closeable;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class StreamUtils {
    public static void closeStreams(Closeable... closeableArr) throws IOException {
        if (closeableArr == null) {
            return;
        }
        for (Closeable closeable : closeableArr) {
            if (closeable != null) {
                try {
                    closeable.close();
                } catch (IOException unused) {
                    SmartLog.m110618w("StreamUtils", "IOException closeStreams");
                } catch (RuntimeException unused2) {
                    SmartLog.m110618w("StreamUtils", "RuntimeException closeStreams");
                }
            }
        }
    }

    private StreamUtils() {
    }
}
