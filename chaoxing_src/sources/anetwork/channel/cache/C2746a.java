package anetwork.channel.cache;

import anet.channel.util.HttpHelper;
import anetwork.channel.cache.Cache;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import org.apache.http.HttpHeaders;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anetwork.channel.cache.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2746a {

    /* renamed from: a */
    public static final TimeZone f2561a = TimeZone.getTimeZone("GMT");

    /* renamed from: b */
    public static final ThreadLocal<SimpleDateFormat> f2562b = new ThreadLocal<>();

    /* renamed from: d */
    public static SimpleDateFormat m2727d() {
        ThreadLocal<SimpleDateFormat> threadLocal = f2562b;
        SimpleDateFormat simpleDateFormat = threadLocal.get();
        if (simpleDateFormat != null) {
            return simpleDateFormat;
        }
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss 'GMT'", Locale.US);
        simpleDateFormat2.setTimeZone(f2561a);
        threadLocal.set(simpleDateFormat2);
        return simpleDateFormat2;
    }

    /* renamed from: a */
    public static long m2724a(String str) {
        if (str.length() == 0) {
            return 0L;
        }
        try {
            ParsePosition parsePosition = new ParsePosition(0);
            Date date = m2727d().parse(str, parsePosition);
            if (parsePosition.getIndex() == str.length()) {
                return date.getTime();
            }
        } catch (Exception unused) {
        }
        return 0L;
    }

    /* renamed from: b */
    public static Cache.Entry m2725b(Map<String, List<String>> map) throws NumberFormatException {
        long j11;
        long jM2724a;
        long jM2724a2;
        long jM2724a3;
        long jCurrentTimeMillis = System.currentTimeMillis();
        String singleHeaderFieldByKey = HttpHelper.getSingleHeaderFieldByKey(map, "Cache-Control");
        int i11 = 0;
        if (singleHeaderFieldByKey != null) {
            String[] strArrSplit = singleHeaderFieldByKey.split(",");
            j11 = 0;
            while (true) {
                if (i11 >= strArrSplit.length) {
                    break;
                }
                String strTrim = strArrSplit[i11].trim();
                if (strTrim.equals("no-store")) {
                    return null;
                }
                if (strTrim.equals("no-cache")) {
                    j11 = 0;
                    break;
                }
                if (strTrim.startsWith("max-age=")) {
                    try {
                        j11 = Long.parseLong(strTrim.substring(8));
                    } catch (Exception unused) {
                    }
                }
                i11++;
            }
            i11 = 1;
        } else {
            j11 = 0;
        }
        String singleHeaderFieldByKey2 = HttpHelper.getSingleHeaderFieldByKey(map, "Date");
        if (singleHeaderFieldByKey2 != null) {
            jM2724a = m2724a(singleHeaderFieldByKey2);
        } else {
            jM2724a = 0;
        }
        String singleHeaderFieldByKey3 = HttpHelper.getSingleHeaderFieldByKey(map, HttpHeaders.EXPIRES);
        if (singleHeaderFieldByKey3 != null) {
            jM2724a2 = m2724a(singleHeaderFieldByKey3);
        } else {
            jM2724a2 = 0;
        }
        String singleHeaderFieldByKey4 = HttpHelper.getSingleHeaderFieldByKey(map, HttpHeaders.LAST_MODIFIED);
        if (singleHeaderFieldByKey4 != null) {
            jM2724a3 = m2724a(singleHeaderFieldByKey4);
        } else {
            jM2724a3 = 0;
        }
        String singleHeaderFieldByKey5 = HttpHelper.getSingleHeaderFieldByKey(map, HttpHeaders.ETAG);
        if (i11 != 0) {
            jCurrentTimeMillis += j11 * 1000;
        } else if (jM2724a > 0 && jM2724a2 >= jM2724a) {
            jCurrentTimeMillis += jM2724a2 - jM2724a;
        } else if (jM2724a3 <= 0) {
            jCurrentTimeMillis = 0;
        }
        if (jCurrentTimeMillis == 0 && singleHeaderFieldByKey5 == null) {
            return null;
        }
        Cache.Entry entry = new Cache.Entry();
        entry.etag = singleHeaderFieldByKey5;
        entry.ttl = jCurrentTimeMillis;
        entry.serverDate = jM2724a;
        entry.lastModified = jM2724a3;
        entry.responseHeaders = map;
        return entry;
    }

    /* renamed from: c */
    public static String m2726c(long j11) {
        return m2727d().format(new Date(j11));
    }
}
