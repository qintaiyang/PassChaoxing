package com.meizu.p367t;

import java.nio.charset.Charset;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.meizu.t.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C29025g {

    /* renamed from: e */
    private static final Pattern f109290e = Pattern.compile("([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)/([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)");

    /* renamed from: f */
    private static final Pattern f109291f = Pattern.compile(";\\s*(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)=(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)|\"([^\"]*)\"))?");

    /* renamed from: a */
    private final String f109292a;

    /* renamed from: b */
    private final String f109293b;

    /* renamed from: c */
    private final String f109294c;

    /* renamed from: d */
    private final String f109295d;

    /* renamed from: a */
    public static C29025g m116346a(String str) {
        Matcher matcher = f109290e.matcher(str);
        if (!matcher.lookingAt()) {
            return null;
        }
        String strGroup = matcher.group(1);
        Locale locale = Locale.US;
        String lowerCase = strGroup.toLowerCase(locale);
        String lowerCase2 = matcher.group(2).toLowerCase(locale);
        Matcher matcher2 = f109291f.matcher(str);
        String str2 = null;
        for (int iEnd = matcher.end(); iEnd < str.length(); iEnd = matcher2.end()) {
            matcher2.region(iEnd, str.length());
            if (!matcher2.lookingAt()) {
                return null;
            }
            if ("charset".equalsIgnoreCase(matcher2.group(1))) {
                String strGroup2 = matcher2.group(2) != null ? matcher2.group(2) : matcher2.group(3);
                if (str2 != null && !strGroup2.equalsIgnoreCase(str2)) {
                    throw new IllegalArgumentException("Multiple different charsets: " + str);
                }
                str2 = strGroup2;
            }
        }
        return new C29025g(str, lowerCase, lowerCase2, str2);
    }

    /* renamed from: a */
    public Charset m116347a() {
        String str = this.f109295d;
        if (str != null) {
            return Charset.forName(str);
        }
        return null;
    }

    /* renamed from: b */
    public String m116348b() {
        return this.f109293b;
    }

    public boolean equals(Object obj) {
        return (obj instanceof C29025g) && ((C29025g) obj).f109292a.equals(this.f109292a);
    }

    public int hashCode() {
        return this.f109292a.hashCode();
    }

    public String toString() {
        return this.f109292a;
    }

    private C29025g(String str, String str2, String str3, String str4) {
        this.f109292a = str;
        this.f109293b = str2;
        this.f109294c = str3;
        this.f109295d = str4;
    }
}
