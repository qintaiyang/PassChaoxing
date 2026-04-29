package com.huawei.hms.scankit.p319p;

import com.huawei.hms.p317ml.scan.HmsScan;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.d3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
final class C27607d3 {

    /* renamed from: a */
    private static final Pattern f104013a = Pattern.compile("(\\d{4})(\\d{2})(\\d{2})T(\\d{2})(\\d{2})(\\d{2})Z");

    /* renamed from: b */
    private static final Pattern f104014b = Pattern.compile("(\\d{4})(\\d{2})(\\d{2})T(\\d{2})(\\d{2})(\\d{2})");

    /* renamed from: c */
    private static final Pattern f104015c = Pattern.compile("(\\d{4})(\\d{2})(\\d{2})");

    /* renamed from: d */
    private static final Pattern f104016d = Pattern.compile("(\\d{4})(\\d{2})(\\d{2})\\d{6}Z");

    /* renamed from: a */
    public static void m111216a(String str, HmsScan.EventTime eventTime) {
        Matcher matcher = f104013a.matcher(str);
        Matcher matcher2 = f104014b.matcher(str);
        Matcher matcher3 = f104015c.matcher(str);
        Matcher matcher4 = f104016d.matcher(str);
        try {
            if (matcher.matches()) {
                m111215a(eventTime, Integer.parseInt(matcher.group(1)), Integer.parseInt(matcher.group(2)), Integer.parseInt(matcher.group(3)));
                m111217b(eventTime, Integer.parseInt(matcher.group(4)), Integer.parseInt(matcher.group(5)), Integer.parseInt(matcher.group(6)));
                eventTime.isUTCTime = true;
                eventTime.originalValue = str;
                return;
            }
            if (matcher2.matches()) {
                m111215a(eventTime, Integer.parseInt(matcher2.group(1)), Integer.parseInt(matcher2.group(2)), Integer.parseInt(matcher2.group(3)));
                m111217b(eventTime, Integer.parseInt(matcher2.group(4)), Integer.parseInt(matcher2.group(5)), Integer.parseInt(matcher2.group(6)));
                eventTime.originalValue = str;
            } else if (matcher3.matches()) {
                m111215a(eventTime, Integer.parseInt(matcher3.group(1)), Integer.parseInt(matcher3.group(2)), Integer.parseInt(matcher3.group(3)));
                eventTime.originalValue = str;
            } else if (matcher4.matches()) {
                m111215a(eventTime, Integer.parseInt(matcher4.group(1)), Integer.parseInt(matcher4.group(2)), Integer.parseInt(matcher4.group(3)));
            }
        } catch (NullPointerException unused) {
            C27718o4.m111792b("exception", "NullPointerException");
        }
    }

    /* renamed from: b */
    private static void m111217b(HmsScan.EventTime eventTime, int i11, int i12, int i13) {
        eventTime.hours = i11;
        eventTime.minutes = i12;
        eventTime.seconds = i13;
    }

    /* renamed from: a */
    private static void m111215a(HmsScan.EventTime eventTime, int i11, int i12, int i13) {
        eventTime.year = i11;
        eventTime.month = i12;
        eventTime.day = i13;
    }
}
