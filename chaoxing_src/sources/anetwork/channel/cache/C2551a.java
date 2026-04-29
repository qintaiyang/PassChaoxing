package anetwork.channel.cache;

import anet.channel.util.HttpConstant;
import anet.channel.util.HttpHelper;
import anetwork.channel.cache.Cache;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anetwork.channel.cache.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2551a {

    /* renamed from: a */
    public static final TimeZone f1831a = TimeZone.getTimeZone("GMT");

    /* renamed from: b */
    public static final ThreadLocal<SimpleDateFormat> f1832b = new ThreadLocal<>();

    /* renamed from: d */
    public static SimpleDateFormat m1791d() {
        ThreadLocal<SimpleDateFormat> threadLocal = f1832b;
        SimpleDateFormat simpleDateFormat = threadLocal.get();
        if (simpleDateFormat != null) {
            return simpleDateFormat;
        }
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss 'GMT'", Locale.US);
        simpleDateFormat2.setTimeZone(f1831a);
        threadLocal.set(simpleDateFormat2);
        return simpleDateFormat2;
    }

    /* renamed from: a */
    public static long m1788a(String str) {
        if (str.length() == 0) {
            return 0L;
        }
        try {
            ParsePosition parsePosition = new ParsePosition(0);
            Date date = m1791d().parse(str, parsePosition);
            if (parsePosition.getIndex() == str.length()) {
                return date.getTime();
            }
        } catch (Exception unused) {
        }
        return 0L;
    }

    /* renamed from: b */
    public static Cache.Entry m1789b(Map<String, List<String>> map) throws NumberFormatException {
        long j9;
        long jM1788a;
        long jM1788a2;
        long jM1788a3;
        long jCurrentTimeMillis = System.currentTimeMillis();
        String singleHeaderFieldByKey = HttpHelper.getSingleHeaderFieldByKey(map, HttpConstant.CACHE_CONTROL);
        int i9 = 0;
        if (singleHeaderFieldByKey != null) {
            String[] strArrSplit = singleHeaderFieldByKey.split(",");
            j9 = 0;
            while (true) {
                if (i9 >= strArrSplit.length) {
                    break;
                }
                String strTrim = strArrSplit[i9].trim();
                if (strTrim.equals("no-store")) {
                    return null;
                }
                if (strTrim.equals("no-cache")) {
                    j9 = 0;
                    break;
                }
                if (strTrim.startsWith("max-age=")) {
                    try {
                        j9 = Long.parseLong(strTrim.substring(8));
                    } catch (Exception unused) {
                    }
                }
                i9++;
            }
            i9 = 1;
        } else {
            j9 = 0;
        }
        String singleHeaderFieldByKey2 = HttpHelper.getSingleHeaderFieldByKey(map, "Date");
        if (singleHeaderFieldByKey2 != null) {
            jM1788a = m1788a(singleHeaderFieldByKey2);
        } else {
            jM1788a = 0;
        }
        String singleHeaderFieldByKey3 = HttpHelper.getSingleHeaderFieldByKey(map, "Expires");
        if (singleHeaderFieldByKey3 != null) {
            jM1788a2 = m1788a(singleHeaderFieldByKey3);
        } else {
            jM1788a2 = 0;
        }
        String singleHeaderFieldByKey4 = HttpHelper.getSingleHeaderFieldByKey(map, "Last-Modified");
        if (singleHeaderFieldByKey4 != null) {
            jM1788a3 = m1788a(singleHeaderFieldByKey4);
        } else {
            jM1788a3 = 0;
        }
        String singleHeaderFieldByKey5 = HttpHelper.getSingleHeaderFieldByKey(map, "ETag");
        if (i9 != 0) {
            jCurrentTimeMillis += j9 * 1000;
        } else if (jM1788a > 0 && jM1788a2 >= jM1788a) {
            jCurrentTimeMillis += jM1788a2 - jM1788a;
        } else if (jM1788a3 <= 0) {
            jCurrentTimeMillis = 0;
        }
        if (jCurrentTimeMillis == 0 && singleHeaderFieldByKey5 == null) {
            return null;
        }
        Cache.Entry entry = new Cache.Entry();
        entry.etag = singleHeaderFieldByKey5;
        entry.ttl = jCurrentTimeMillis;
        entry.serverDate = jM1788a;
        entry.lastModified = jM1788a3;
        entry.responseHeaders = map;
        return entry;
    }

    /* renamed from: c */
    public static String m1790c(long j9) {
        return m1791d().format(new Date(j9));
    }
}
