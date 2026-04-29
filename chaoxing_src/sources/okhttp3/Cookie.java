package okhttp3;

import androidx.collection.C0990a;
import androidx.window.embedding.C2556a;
import anet.channel.util.HttpConstant;
import com.alibaba.android.arouter.utils.C3734b;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.DeprecationLevel;
import kotlin.InterfaceC35700o;
import kotlin.InterfaceC36765z0;
import kotlin.collections.C35381h0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.text.C36670g0;
import kotlin.text.C36680l0;
import kotlin.text.Regex;
import okhttp3.internal.HostnamesKt;
import okhttp3.internal.Util;
import okhttp3.internal.http.DatesKt;
import okhttp3.internal.publicsuffix.PublicSuffixDatabase;
import org.apache.commons.httpclient.cookie.Cookie2;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38925j;
import p50.InterfaceC38930o;
import p563f2.C32947a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class Cookie {

    @NotNull
    private final String domain;
    private final long expiresAt;
    private final boolean hostOnly;
    private final boolean httpOnly;

    @NotNull
    private final String name;

    @NotNull
    private final String path;
    private final boolean persistent;
    private final boolean secure;

    @NotNull
    private final String value;

    @NotNull
    public static final Companion Companion = new Companion(null);
    private static final Pattern YEAR_PATTERN = Pattern.compile("(\\d{2,4})[^\\d]*");
    private static final Pattern MONTH_PATTERN = Pattern.compile("(?i)(jan|feb|mar|apr|may|jun|jul|aug|sep|oct|nov|dec).*");
    private static final Pattern DAY_OF_MONTH_PATTERN = Pattern.compile("(\\d{1,2})[^\\d]*");
    private static final Pattern TIME_PATTERN = Pattern.compile("(\\d{1,2}):(\\d{1,2}):(\\d{1,2})[^\\d]*");

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nCookie.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Cookie.kt\nokhttp3/Cookie$Builder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,614:1\n1#2:615\n*E\n"})
    public static final class Builder {

        @Nullable
        private String domain;
        private boolean hostOnly;
        private boolean httpOnly;

        @Nullable
        private String name;
        private boolean persistent;
        private boolean secure;

        @Nullable
        private String value;
        private long expiresAt = DatesKt.MAX_DATE;

        @NotNull
        private String path = "/";

        @NotNull
        public final Builder domain(@NotNull String domain) {
            C35645f0.m144276p(domain, "domain");
            return domain(domain, false);
        }

        @NotNull
        public final Builder httpOnly() {
            this.httpOnly = true;
            return this;
        }

        @NotNull
        public final Builder secure() {
            this.secure = true;
            return this;
        }

        private final Builder domain(String str, boolean z11) {
            String canonicalHost = HostnamesKt.toCanonicalHost(str);
            if (canonicalHost != null) {
                this.domain = canonicalHost;
                this.hostOnly = z11;
                return this;
            }
            throw new IllegalArgumentException("unexpected domain: " + str);
        }

        @NotNull
        public final Cookie build() {
            String str = this.name;
            if (str == null) {
                throw new NullPointerException("builder.name == null");
            }
            String str2 = this.value;
            if (str2 == null) {
                throw new NullPointerException("builder.value == null");
            }
            long j11 = this.expiresAt;
            String str3 = this.domain;
            if (str3 != null) {
                return new Cookie(str, str2, j11, str3, this.path, this.secure, this.httpOnly, this.persistent, this.hostOnly, null);
            }
            throw new NullPointerException("builder.domain == null");
        }

        @NotNull
        public final Builder expiresAt(long j11) {
            if (j11 <= 0) {
                j11 = Long.MIN_VALUE;
            }
            if (j11 > DatesKt.MAX_DATE) {
                j11 = 253402300799999L;
            }
            this.expiresAt = j11;
            this.persistent = true;
            return this;
        }

        @NotNull
        public final Builder hostOnlyDomain(@NotNull String domain) {
            C35645f0.m144276p(domain, "domain");
            return domain(domain, true);
        }

        @NotNull
        public final Builder name(@NotNull String name) {
            C35645f0.m144276p(name, "name");
            if (!C35645f0.m144267g(C36680l0.m150164b6(name).toString(), name)) {
                throw new IllegalArgumentException("name is not trimmed");
            }
            this.name = name;
            return this;
        }

        @NotNull
        public final Builder path(@NotNull String path) {
            C35645f0.m144276p(path, "path");
            if (!C36670g0.m149884J2(path, "/", false, 2, null)) {
                throw new IllegalArgumentException("path must start with '/'");
            }
            this.path = path;
            return this;
        }

        @NotNull
        public final Builder value(@NotNull String value) {
            C35645f0.m144276p(value, "value");
            if (!C35645f0.m144267g(C36680l0.m150164b6(value).toString(), value)) {
                throw new IllegalArgumentException("value is not trimmed");
            }
            this.value = value;
            return this;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final String parseDomain(String str) {
            if (C36670g0.m149919b2(str, C3734b.f7400h, false, 2, null)) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            String canonicalHost = HostnamesKt.toCanonicalHost(C36680l0.m150246x4(str, C3734b.f7400h));
            if (canonicalHost != null) {
                return canonicalHost;
            }
            throw new IllegalArgumentException();
        }

        private Companion() {
        }

        private final int dateCharacterOffset(String str, int i11, int i12, boolean z11) {
            while (i11 < i12) {
                char cCharAt = str.charAt(i11);
                if (((cCharAt < ' ' && cCharAt != '\t') || cCharAt >= 127 || ('0' <= cCharAt && cCharAt < ':') || (('a' <= cCharAt && cCharAt < '{') || (('A' <= cCharAt && cCharAt < '[') || cCharAt == ':'))) == (!z11)) {
                    return i11;
                }
                i11++;
            }
            return i12;
        }

        private final long parseExpires(String str, int i11, int i12) throws NumberFormatException {
            int iDateCharacterOffset = dateCharacterOffset(str, i11, i12, false);
            Matcher matcher = Cookie.TIME_PATTERN.matcher(str);
            int i13 = -1;
            int i14 = -1;
            int i15 = -1;
            int iM150107J3 = -1;
            int i16 = -1;
            int i17 = -1;
            while (iDateCharacterOffset < i12) {
                int iDateCharacterOffset2 = dateCharacterOffset(str, iDateCharacterOffset + 1, i12, true);
                matcher.region(iDateCharacterOffset, iDateCharacterOffset2);
                if (i14 == -1 && matcher.usePattern(Cookie.TIME_PATTERN).matches()) {
                    String strGroup = matcher.group(1);
                    C35645f0.m144275o(strGroup, "matcher.group(1)");
                    i14 = Integer.parseInt(strGroup);
                    String strGroup2 = matcher.group(2);
                    C35645f0.m144275o(strGroup2, "matcher.group(2)");
                    i16 = Integer.parseInt(strGroup2);
                    String strGroup3 = matcher.group(3);
                    C35645f0.m144275o(strGroup3, "matcher.group(3)");
                    i17 = Integer.parseInt(strGroup3);
                } else if (i15 == -1 && matcher.usePattern(Cookie.DAY_OF_MONTH_PATTERN).matches()) {
                    String strGroup4 = matcher.group(1);
                    C35645f0.m144275o(strGroup4, "matcher.group(1)");
                    i15 = Integer.parseInt(strGroup4);
                } else if (iM150107J3 == -1 && matcher.usePattern(Cookie.MONTH_PATTERN).matches()) {
                    String strGroup5 = matcher.group(1);
                    C35645f0.m144275o(strGroup5, "matcher.group(1)");
                    Locale US = Locale.US;
                    C35645f0.m144275o(US, "US");
                    String lowerCase = strGroup5.toLowerCase(US);
                    C35645f0.m144275o(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                    String strPattern = Cookie.MONTH_PATTERN.pattern();
                    C35645f0.m144275o(strPattern, "MONTH_PATTERN.pattern()");
                    iM150107J3 = C36680l0.m150107J3(strPattern, lowerCase, 0, false, 6, null) / 4;
                } else if (i13 == -1 && matcher.usePattern(Cookie.YEAR_PATTERN).matches()) {
                    String strGroup6 = matcher.group(1);
                    C35645f0.m144275o(strGroup6, "matcher.group(1)");
                    i13 = Integer.parseInt(strGroup6);
                }
                iDateCharacterOffset = dateCharacterOffset(str, iDateCharacterOffset2 + 1, i12, false);
            }
            if (70 <= i13 && i13 < 100) {
                i13 += 1900;
            }
            if (i13 >= 0 && i13 < 70) {
                i13 += 2000;
            }
            if (i13 < 1601) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (iM150107J3 == -1) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (1 > i15 || i15 >= 32) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (i14 < 0 || i14 >= 24) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (i16 < 0 || i16 >= 60) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (i17 < 0 || i17 >= 60) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            GregorianCalendar gregorianCalendar = new GregorianCalendar(Util.UTC);
            gregorianCalendar.setLenient(false);
            gregorianCalendar.set(1, i13);
            gregorianCalendar.set(2, iM150107J3 - 1);
            gregorianCalendar.set(5, i15);
            gregorianCalendar.set(11, i14);
            gregorianCalendar.set(12, i16);
            gregorianCalendar.set(13, i17);
            gregorianCalendar.set(14, 0);
            return gregorianCalendar.getTimeInMillis();
        }

        private final long parseMaxAge(String str) throws NumberFormatException {
            try {
                long j11 = Long.parseLong(str);
                if (j11 <= 0) {
                    return Long.MIN_VALUE;
                }
                return j11;
            } catch (NumberFormatException e11) {
                if (new Regex("-?\\d+").matches(str)) {
                    return C36670g0.m149884J2(str, Constants.ACCEPT_TIME_SEPARATOR_SERVER, false, 2, null) ? Long.MIN_VALUE : Long.MAX_VALUE;
                }
                throw e11;
            }
        }

        @InterfaceC38930o
        @Nullable
        public final Cookie parse(@NotNull HttpUrl url, @NotNull String setCookie) {
            C35645f0.m144276p(url, "url");
            C35645f0.m144276p(setCookie, "setCookie");
            return parse$okhttp(System.currentTimeMillis(), url, setCookie);
        }

        @Nullable
        public final Cookie parse$okhttp(long j11, @NotNull HttpUrl url, @NotNull String setCookie) throws NumberFormatException {
            long j12;
            C35645f0.m144276p(url, "url");
            C35645f0.m144276p(setCookie, "setCookie");
            int iDelimiterOffset$default = Util.delimiterOffset$default(setCookie, ';', 0, 0, 6, (Object) null);
            int iDelimiterOffset$default2 = Util.delimiterOffset$default(setCookie, C32947a.f126952h, 0, iDelimiterOffset$default, 2, (Object) null);
            Cookie cookie = null;
            if (iDelimiterOffset$default2 == iDelimiterOffset$default) {
                return null;
            }
            String strTrimSubstring$default = Util.trimSubstring$default(setCookie, 0, iDelimiterOffset$default2, 1, null);
            if (strTrimSubstring$default.length() == 0 || Util.indexOfControlOrNonAscii(strTrimSubstring$default) != -1) {
                return null;
            }
            String strTrimSubstring = Util.trimSubstring(setCookie, iDelimiterOffset$default2 + 1, iDelimiterOffset$default);
            if (Util.indexOfControlOrNonAscii(strTrimSubstring) != -1) {
                return null;
            }
            int i11 = iDelimiterOffset$default + 1;
            int length = setCookie.length();
            String domain = null;
            String str = null;
            long maxAge = -1;
            boolean z11 = false;
            boolean z12 = true;
            boolean z13 = false;
            long expires = DatesKt.MAX_DATE;
            boolean z14 = false;
            while (i11 < length) {
                int iDelimiterOffset = Util.delimiterOffset(setCookie, ';', i11, length);
                int iDelimiterOffset2 = Util.delimiterOffset(setCookie, C32947a.f126952h, i11, iDelimiterOffset);
                String strTrimSubstring2 = Util.trimSubstring(setCookie, i11, iDelimiterOffset2);
                String strTrimSubstring3 = iDelimiterOffset2 < iDelimiterOffset ? Util.trimSubstring(setCookie, iDelimiterOffset2 + 1, iDelimiterOffset) : "";
                Cookie cookie2 = cookie;
                if (C36670g0.m149920c2(strTrimSubstring2, "expires", true)) {
                    try {
                        expires = parseExpires(strTrimSubstring3, 0, strTrimSubstring3.length());
                        z13 = true;
                    } catch (NumberFormatException | IllegalArgumentException unused) {
                    }
                } else if (C36670g0.m149920c2(strTrimSubstring2, Cookie2.MAXAGE, true)) {
                    maxAge = parseMaxAge(strTrimSubstring3);
                    z13 = true;
                } else if (C36670g0.m149920c2(strTrimSubstring2, "domain", true)) {
                    domain = parseDomain(strTrimSubstring3);
                    z12 = false;
                } else if (C36670g0.m149920c2(strTrimSubstring2, "path", true)) {
                    str = strTrimSubstring3;
                } else if (C36670g0.m149920c2(strTrimSubstring2, Cookie2.SECURE, true)) {
                    z14 = true;
                } else if (C36670g0.m149920c2(strTrimSubstring2, "httponly", true)) {
                    z11 = true;
                }
                i11 = iDelimiterOffset + 1;
                cookie = cookie2;
            }
            Cookie cookie3 = cookie;
            if (maxAge == Long.MIN_VALUE) {
                j12 = Long.MIN_VALUE;
            } else if (maxAge != -1) {
                long j13 = j11 + (maxAge <= 9223372036854775L ? maxAge * 1000 : Long.MAX_VALUE);
                j12 = (j13 < j11 || j13 > DatesKt.MAX_DATE) ? 253402300799999L : j13;
            } else {
                j12 = expires;
            }
            String strHost = url.host();
            if (domain == null) {
                domain = strHost;
            } else if (!domainMatch(strHost, domain)) {
                return cookie3;
            }
            if (strHost.length() != domain.length() && PublicSuffixDatabase.Companion.get().getEffectiveTldPlusOne(domain) == null) {
                return cookie3;
            }
            String strSubstring = "/";
            if (str == null || !C36670g0.m149884J2(str, "/", false, 2, cookie3)) {
                String strEncodedPath = url.encodedPath();
                int iM150149X3 = C36680l0.m150149X3(strEncodedPath, '/', 0, false, 6, null);
                if (iM150149X3 != 0) {
                    strSubstring = strEncodedPath.substring(0, iM150149X3);
                    C35645f0.m144275o(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                }
                str = strSubstring;
            }
            return new Cookie(strTrimSubstring$default, strTrimSubstring, j12, domain, str, z14, z11, z13, z12, null);
        }

        @InterfaceC38930o
        @NotNull
        public final List<Cookie> parseAll(@NotNull HttpUrl url, @NotNull Headers headers) {
            C35645f0.m144276p(url, "url");
            C35645f0.m144276p(headers, "headers");
            List<String> listValues = headers.values(HttpConstant.SET_COOKIE);
            int size = listValues.size();
            ArrayList arrayList = null;
            for (int i11 = 0; i11 < size; i11++) {
                Cookie cookie = parse(url, listValues.get(i11));
                if (cookie != null) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(cookie);
                }
            }
            if (arrayList == null) {
                return C35381h0.m142535J();
            }
            List<Cookie> listUnmodifiableList = Collections.unmodifiableList(arrayList);
            C35645f0.m144275o(listUnmodifiableList, "{\n        Collections.un…ableList(cookies)\n      }");
            return listUnmodifiableList;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean domainMatch(String str, String str2) {
            if (C35645f0.m144267g(str, str2)) {
                return true;
            }
            if (C36670g0.m149919b2(str, str2, false, 2, null) && str.charAt((str.length() - str2.length()) - 1) == '.' && !Util.canParseAsIpAddress(str)) {
                return true;
            }
            return false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean pathMatch(HttpUrl httpUrl, String str) {
            String strEncodedPath = httpUrl.encodedPath();
            if (C35645f0.m144267g(strEncodedPath, str)) {
                return true;
            }
            if (C36670g0.m149884J2(strEncodedPath, str, false, 2, null) && (C36670g0.m149919b2(str, "/", false, 2, null) || strEncodedPath.charAt(str.length()) == '/')) {
                return true;
            }
            return false;
        }
    }

    public /* synthetic */ Cookie(String str, String str2, long j11, String str3, String str4, boolean z11, boolean z12, boolean z13, boolean z14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, j11, str3, str4, z11, z12, z13, z14);
    }

    @NotNull
    public String toString() {
        return toString$okhttp(false);
    }

    private Cookie(String str, String str2, long j11, String str3, String str4, boolean z11, boolean z12, boolean z13, boolean z14) {
        this.name = str;
        this.value = str2;
        this.expiresAt = j11;
        this.domain = str3;
        this.path = str4;
        this.secure = z11;
        this.httpOnly = z12;
        this.persistent = z13;
        this.hostOnly = z14;
    }

    @InterfaceC38930o
    @Nullable
    public static final Cookie parse(@NotNull HttpUrl httpUrl, @NotNull String str) {
        return Companion.parse(httpUrl, str);
    }

    @InterfaceC38930o
    @NotNull
    public static final List<Cookie> parseAll(@NotNull HttpUrl httpUrl, @NotNull Headers headers) {
        return Companion.parseAll(httpUrl, headers);
    }

    @InterfaceC38925j(name = "-deprecated_domain")
    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @InterfaceC36765z0(expression = "domain", imports = {}))
    @NotNull
    /* renamed from: -deprecated_domain, reason: not valid java name */
    public final String m170554deprecated_domain() {
        return this.domain;
    }

    @InterfaceC38925j(name = "-deprecated_expiresAt")
    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @InterfaceC36765z0(expression = "expiresAt", imports = {}))
    /* renamed from: -deprecated_expiresAt, reason: not valid java name */
    public final long m170555deprecated_expiresAt() {
        return this.expiresAt;
    }

    @InterfaceC38925j(name = "-deprecated_hostOnly")
    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @InterfaceC36765z0(expression = "hostOnly", imports = {}))
    /* renamed from: -deprecated_hostOnly, reason: not valid java name */
    public final boolean m170556deprecated_hostOnly() {
        return this.hostOnly;
    }

    @InterfaceC38925j(name = "-deprecated_httpOnly")
    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @InterfaceC36765z0(expression = "httpOnly", imports = {}))
    /* renamed from: -deprecated_httpOnly, reason: not valid java name */
    public final boolean m170557deprecated_httpOnly() {
        return this.httpOnly;
    }

    @InterfaceC38925j(name = "-deprecated_name")
    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @InterfaceC36765z0(expression = "name", imports = {}))
    @NotNull
    /* renamed from: -deprecated_name, reason: not valid java name */
    public final String m170558deprecated_name() {
        return this.name;
    }

    @InterfaceC38925j(name = "-deprecated_path")
    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @InterfaceC36765z0(expression = "path", imports = {}))
    @NotNull
    /* renamed from: -deprecated_path, reason: not valid java name */
    public final String m170559deprecated_path() {
        return this.path;
    }

    @InterfaceC38925j(name = "-deprecated_persistent")
    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @InterfaceC36765z0(expression = "persistent", imports = {}))
    /* renamed from: -deprecated_persistent, reason: not valid java name */
    public final boolean m170560deprecated_persistent() {
        return this.persistent;
    }

    @InterfaceC38925j(name = "-deprecated_secure")
    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @InterfaceC36765z0(expression = Cookie2.SECURE, imports = {}))
    /* renamed from: -deprecated_secure, reason: not valid java name */
    public final boolean m170561deprecated_secure() {
        return this.secure;
    }

    @InterfaceC38925j(name = "-deprecated_value")
    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @InterfaceC36765z0(expression = "value", imports = {}))
    @NotNull
    /* renamed from: -deprecated_value, reason: not valid java name */
    public final String m170562deprecated_value() {
        return this.value;
    }

    @InterfaceC38925j(name = "domain")
    @NotNull
    public final String domain() {
        return this.domain;
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof Cookie)) {
            return false;
        }
        Cookie cookie = (Cookie) obj;
        return C35645f0.m144267g(cookie.name, this.name) && C35645f0.m144267g(cookie.value, this.value) && cookie.expiresAt == this.expiresAt && C35645f0.m144267g(cookie.domain, this.domain) && C35645f0.m144267g(cookie.path, this.path) && cookie.secure == this.secure && cookie.httpOnly == this.httpOnly && cookie.persistent == this.persistent && cookie.hostOnly == this.hostOnly;
    }

    @InterfaceC38925j(name = "expiresAt")
    public final long expiresAt() {
        return this.expiresAt;
    }

    @IgnoreJRERequirement
    public int hashCode() {
        return ((((((((((((((((527 + this.name.hashCode()) * 31) + this.value.hashCode()) * 31) + C0990a.m1535a(this.expiresAt)) * 31) + this.domain.hashCode()) * 31) + this.path.hashCode()) * 31) + C2556a.m2314a(this.secure)) * 31) + C2556a.m2314a(this.httpOnly)) * 31) + C2556a.m2314a(this.persistent)) * 31) + C2556a.m2314a(this.hostOnly);
    }

    @InterfaceC38925j(name = "hostOnly")
    public final boolean hostOnly() {
        return this.hostOnly;
    }

    @InterfaceC38925j(name = "httpOnly")
    public final boolean httpOnly() {
        return this.httpOnly;
    }

    public final boolean matches(@NotNull HttpUrl url) {
        C35645f0.m144276p(url, "url");
        if ((this.hostOnly ? C35645f0.m144267g(url.host(), this.domain) : Companion.domainMatch(url.host(), this.domain)) && Companion.pathMatch(url, this.path)) {
            return !this.secure || url.isHttps();
        }
        return false;
    }

    @InterfaceC38925j(name = "name")
    @NotNull
    public final String name() {
        return this.name;
    }

    @InterfaceC38925j(name = "path")
    @NotNull
    public final String path() {
        return this.path;
    }

    @InterfaceC38925j(name = "persistent")
    public final boolean persistent() {
        return this.persistent;
    }

    @InterfaceC38925j(name = Cookie2.SECURE)
    public final boolean secure() {
        return this.secure;
    }

    @NotNull
    public final String toString$okhttp(boolean z11) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.name);
        sb2.append(C32947a.f126952h);
        sb2.append(this.value);
        if (this.persistent) {
            if (this.expiresAt == Long.MIN_VALUE) {
                sb2.append("; max-age=0");
            } else {
                sb2.append("; expires=");
                sb2.append(DatesKt.toHttpDateString(new Date(this.expiresAt)));
            }
        }
        if (!this.hostOnly) {
            sb2.append("; domain=");
            if (z11) {
                sb2.append(C3734b.f7400h);
            }
            sb2.append(this.domain);
        }
        sb2.append("; path=");
        sb2.append(this.path);
        if (this.secure) {
            sb2.append("; secure");
        }
        if (this.httpOnly) {
            sb2.append("; httponly");
        }
        String string = sb2.toString();
        C35645f0.m144275o(string, "toString()");
        return string;
    }

    @InterfaceC38925j(name = "value")
    @NotNull
    public final String value() {
        return this.value;
    }
}
