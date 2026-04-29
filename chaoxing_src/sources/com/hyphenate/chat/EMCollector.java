package com.hyphenate.chat;

import android.annotation.SuppressLint;
import java.text.SimpleDateFormat;
import java.util.Date;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
class EMCollector {
    static boolean collectorEnabled;

    public static String getTagPrefix(String str) {
        return "[" + str + "]";
    }

    @SuppressLint({"SimpleDateFormat"})
    public static String timeToString(long j11) {
        return new SimpleDateFormat("mm:ss:SSS").format(new Date(j11));
    }

    public void enableCollector(boolean z11) {
        collectorEnabled = z11;
    }
}
