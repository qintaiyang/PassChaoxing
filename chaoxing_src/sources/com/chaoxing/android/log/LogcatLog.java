package com.chaoxing.android.log;

import androidx.annotation.Nullable;
import androidx.exifinterface.media.ExifInterface;
import java.text.SimpleDateFormat;
import java.util.Locale;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class LogcatLog extends Log {
    public final String logcat;

    public LogcatLog(long j11, int i11, @Nullable String str, @Nullable String str2) {
        this.logcat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.US).format(Long.valueOf(j11)) + " " + method(i11) + "/" + str + ": " + str2;
    }

    private static String method(int i11) {
        if (i11 == 2) {
            return ExifInterface.GPS_MEASUREMENT_INTERRUPTED;
        }
        if (i11 == 3) {
            return "D";
        }
        if (i11 == 4) {
            return "I";
        }
        if (i11 == 5) {
            return ExifInterface.LONGITUDE_WEST;
        }
        if (i11 == 6) {
            return ExifInterface.LONGITUDE_EAST;
        }
        return null;
    }

    @Override // com.chaoxing.android.log.Log
    @Nullable
    public String string() {
        return this.logcat;
    }

    public LogcatLog(long j11, int i11, @Nullable String str, @Nullable Throwable th2) {
        this.logcat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.US).format(Long.valueOf(j11)) + " " + method(i11) + "/" + str + ": \n" + C6355x.m23023e(th2);
    }

    public LogcatLog(long j11, int i11, @Nullable String str, @Nullable String str2, @Nullable Throwable th2) {
        this.logcat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.US).format(Long.valueOf(j11)) + " " + method(i11) + "/" + str + ": " + str2 + "\n" + C6355x.m23023e(th2);
    }
}
