package com.huawei.hms.utils;

import android.text.TextUtils;
import com.huawei.hms.support.log.HMSLog;
import java.sql.Timestamp;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class ResolutionFlagUtil {

    /* renamed from: a */
    private static volatile ResolutionFlagUtil f105159a;

    /* renamed from: b */
    private static final Map<String, Long> f105160b = new ConcurrentHashMap();

    /* renamed from: c */
    private static final Object f105161c = new Object();

    /* renamed from: a */
    private void m112628a() {
        long time = new Timestamp(System.currentTimeMillis()).getTime() - 10800000;
        for (String str : f105160b.keySet()) {
            Map<String, Long> map = f105160b;
            Long l11 = map.get(str);
            if (l11 == null || l11.longValue() == 0) {
                map.remove(str);
                HMSLog.m112536i("ResolutionFlagUtil", "remove resolution flag because the data in this pair was abnormal: " + str);
            } else if (time >= l11.longValue()) {
                map.remove(str);
                HMSLog.m112536i("ResolutionFlagUtil", "remove resolution flag because aging time: " + str);
            }
        }
    }

    public static ResolutionFlagUtil getInstance() {
        if (f105159a != null) {
            return f105159a;
        }
        synchronized (f105161c) {
            try {
                if (f105159a == null) {
                    f105159a = new ResolutionFlagUtil();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return f105159a;
    }

    public long getResolutionFlag(String str) {
        if (str == null) {
            HMSLog.m112534e("ResolutionFlagUtil", "transactionId is null");
            return 0L;
        }
        Map<String, Long> map = f105160b;
        if (map.get(str) != null) {
            return map.get(str).longValue();
        }
        return 0L;
    }

    public void removeResolutionFlag(String str) {
        if (str == null) {
            HMSLog.m112534e("ResolutionFlagUtil", "transactionId is null");
        } else {
            f105160b.remove(str);
            HMSLog.m112536i("ResolutionFlagUtil", "remove resolution flag");
        }
    }

    private ResolutionFlagUtil() {
    }

    public void saveResolutionFlag(String str, long j11) {
        if (!TextUtils.isEmpty(str) && j11 != 0) {
            m112629a(str, j11);
            return;
        }
        HMSLog.m112534e("ResolutionFlagUtil", "saveResolutionFlag error, transactionId: " + str + ", timestamp: " + j11);
    }

    /* renamed from: a */
    private void m112629a(String str, long j11) {
        Map<String, Long> map = f105160b;
        synchronized (map) {
            m112628a();
            map.put(str, Long.valueOf(j11));
            HMSLog.m112536i("ResolutionFlagUtil", "save resolution flag");
        }
    }
}
