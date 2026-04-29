package com.huawei.hms.push.utils;

import com.alibaba.android.arouter.utils.C3734b;
import com.huawei.hms.support.log.HMSLog;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.TimeZone;
import p1136yw.C41784a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class DateUtil {
    public static String parseMilliSecondToString(Long l11) {
        if (l11 == null) {
            return null;
        }
        try {
            return new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'").format(l11);
        } catch (Exception e11) {
            HMSLog.m112535e("DateUtil", "parseMilliSecondToString Exception.", e11);
            return null;
        }
    }

    public static long parseUtcToMillisecond(String str) throws StringIndexOutOfBoundsException, ParseException {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone(C41784a.f151568a));
        return simpleDateFormat.parse(str.substring(0, str.indexOf(C3734b.f7400h)) + (str.substring(str.indexOf(C3734b.f7400h)).substring(0, 4) + "Z")).getTime();
    }

    private DateUtil() {
    }
}
