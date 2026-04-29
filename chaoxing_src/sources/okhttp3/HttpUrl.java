package okhttp3;

import anet.channel.util.HttpConstant;
import com.alibaba.android.arouter.utils.C3734b;
import com.chaoxing.library.app.FragmentContainerActivity;
import com.huawei.hms.actions.SearchIntents;
import com.landicorp.android.band.openmobileapi.service.security.gpac.dataobjects.AR_DO;
import j50.C35072o;
import java.io.EOFException;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import junit.framework.C35212b;
import kotlin.DeprecationLevel;
import kotlin.InterfaceC35700o;
import kotlin.InterfaceC36765z0;
import kotlin.collections.C35381h0;
import kotlin.collections.C35384i0;
import kotlin.collections.C35424v1;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.text.C36670g0;
import kotlin.text.C36680l0;
import kotlin.text.C36694s0;
import kotlin.text.C36700v0;
import kotlin.text.Regex;
import okhttp3.internal.HostnamesKt;
import okhttp3.internal.Util;
import okhttp3.internal.publicsuffix.PublicSuffixDatabase;
import okio.C38223l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38925j;
import p50.InterfaceC38930o;
import p501d1.C32365n;
import p501d1.InterfaceC32369r;
import p563f2.C32947a;
import uz.C40592d;
import y50.C41566j;
import y50.C41577u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class HttpUrl {

    @NotNull
    public static final String FORM_ENCODE_SET = " \"':;<=>@[]^`{}|/\\?#&!$(),~";

    @NotNull
    public static final String FRAGMENT_ENCODE_SET = "";

    @NotNull
    public static final String FRAGMENT_ENCODE_SET_URI = " \"#<>\\^`{|}";

    @NotNull
    public static final String PASSWORD_ENCODE_SET = " \"':;<=>@[]^`{}|/\\?#";

    @NotNull
    public static final String PATH_SEGMENT_ENCODE_SET = " \"<>^`{}|/\\?#";

    @NotNull
    public static final String PATH_SEGMENT_ENCODE_SET_URI = "[]";

    @NotNull
    public static final String QUERY_COMPONENT_ENCODE_SET = " !\"#$&'(),/:;<=>?@[]\\^`{|}~";

    @NotNull
    public static final String QUERY_COMPONENT_ENCODE_SET_URI = "\\^`{|}";

    @NotNull
    public static final String QUERY_COMPONENT_REENCODE_SET = " \"'<>#&=";

    @NotNull
    public static final String QUERY_ENCODE_SET = " \"'<>#";

    @NotNull
    public static final String USERNAME_ENCODE_SET = " \"':;<=>@[]^`{}|/\\?#";

    @Nullable
    private final String fragment;

    @NotNull
    private final String host;
    private final boolean isHttps;

    @NotNull
    private final String password;

    @NotNull
    private final List<String> pathSegments;
    private final int port;

    @Nullable
    private final List<String> queryNamesAndValues;

    @NotNull
    private final String scheme;

    @NotNull
    private final String url;

    @NotNull
    private final String username;

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    private static final char[] HEX_DIGITS = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nHttpUrl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HttpUrl.kt\nokhttp3/HttpUrl$Builder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1869:1\n1#2:1870\n1549#3:1871\n1620#3,3:1872\n1549#3:1875\n1620#3,3:1876\n*S KotlinDebug\n*F\n+ 1 HttpUrl.kt\nokhttp3/HttpUrl$Builder\n*L\n1180#1:1871\n1180#1:1872,3\n1181#1:1875\n1181#1:1876,3\n*E\n"})
    public static final class Builder {

        @NotNull
        public static final Companion Companion = new Companion(null);

        @NotNull
        public static final String INVALID_HOST = "Invalid URL host";

        @Nullable
        private String encodedFragment;

        @NotNull
        private final List<String> encodedPathSegments;

        @Nullable
        private List<String> encodedQueryNamesAndValues;

        @Nullable
        private String host;

        @Nullable
        private String scheme;

        @NotNull
        private String encodedUsername = "";

        @NotNull
        private String encodedPassword = "";
        private int port = -1;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public final int parsePort(String str, int i11, int i12) throws NumberFormatException {
                int i13;
                try {
                    i13 = Integer.parseInt(Companion.canonicalize$okhttp$default(HttpUrl.Companion, str, i11, i12, "", false, false, false, false, null, C32365n.f125066m, null));
                } catch (NumberFormatException unused) {
                }
                if (1 > i13 || i13 >= 65536) {
                    return -1;
                }
                return i13;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public final int slashCount(String str, int i11, int i12) {
                int i13 = 0;
                while (i11 < i12) {
                    char cCharAt = str.charAt(i11);
                    if (cCharAt != '\\' && cCharAt != '/') {
                        break;
                    }
                    i13++;
                    i11++;
                }
                return i13;
            }

            private Companion() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public final int portColonOffset(String str, int i11, int i12) {
                while (i11 < i12) {
                    char cCharAt = str.charAt(i11);
                    if (cCharAt == '[') {
                        do {
                            i11++;
                            if (i11 < i12) {
                            }
                        } while (str.charAt(i11) != ']');
                    } else if (cCharAt == ':') {
                        return i11;
                    }
                    i11++;
                }
                return i12;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public final int schemeDelimiterOffset(String str, int i11, int i12) {
                if (i12 - i11 < 2) {
                    return -1;
                }
                char cCharAt = str.charAt(i11);
                if ((C35645f0.m144280t(cCharAt, 97) >= 0 && C35645f0.m144280t(cCharAt, 122) <= 0) || (C35645f0.m144280t(cCharAt, 65) >= 0 && C35645f0.m144280t(cCharAt, 90) <= 0)) {
                    while (true) {
                        i11++;
                        if (i11 >= i12) {
                            break;
                        }
                        char cCharAt2 = str.charAt(i11);
                        if ('a' > cCharAt2 || cCharAt2 >= '{') {
                            if ('A' > cCharAt2 || cCharAt2 >= '[') {
                                if ('0' > cCharAt2 || cCharAt2 >= ':') {
                                    if (cCharAt2 != '+' && cCharAt2 != '-' && cCharAt2 != '.') {
                                        if (cCharAt2 == ':') {
                                            return i11;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                return -1;
            }
        }

        @NotNull
        public final Builder addPathSegments(@NotNull String pathSegments) {
            C35645f0.m144276p(pathSegments, "pathSegments");
            return addPathSegments(pathSegments, false);
        }

        @NotNull
        public final Builder parse$okhttp(@Nullable HttpUrl httpUrl, @NotNull String str) throws NumberFormatException {
            String str2;
            int iDelimiterOffset;
            int i11;
            String str3;
            int i12;
            String str4;
            int i13;
            int i14;
            char c11;
            int i15;
            String input = str;
            C35645f0.m144276p(input, "input");
            int iIndexOfFirstNonAsciiWhitespace$default = Util.indexOfFirstNonAsciiWhitespace$default(input, 0, 0, 3, null);
            int iIndexOfLastNonAsciiWhitespace$default = Util.indexOfLastNonAsciiWhitespace$default(input, iIndexOfFirstNonAsciiWhitespace$default, 0, 2, null);
            Companion companion = Companion;
            int iSchemeDelimiterOffset = companion.schemeDelimiterOffset(input, iIndexOfFirstNonAsciiWhitespace$default, iIndexOfLastNonAsciiWhitespace$default);
            String str5 = "this as java.lang.String…ing(startIndex, endIndex)";
            char c12 = 65535;
            if (iSchemeDelimiterOffset != -1) {
                if (C36670g0.m149878G2(input, "https:", iIndexOfFirstNonAsciiWhitespace$default, true)) {
                    this.scheme = "https";
                    iIndexOfFirstNonAsciiWhitespace$default += 6;
                } else {
                    if (!C36670g0.m149878G2(input, "http:", iIndexOfFirstNonAsciiWhitespace$default, true)) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("Expected URL scheme 'http' or 'https' but was '");
                        String strSubstring = input.substring(0, iSchemeDelimiterOffset);
                        C35645f0.m144275o(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                        sb2.append(strSubstring);
                        sb2.append('\'');
                        throw new IllegalArgumentException(sb2.toString());
                    }
                    this.scheme = "http";
                    iIndexOfFirstNonAsciiWhitespace$default += 5;
                }
            } else {
                if (httpUrl == null) {
                    if (input.length() > 6) {
                        str2 = C36694s0.m150296A9(input, 6) + C35212b.f133044f;
                    } else {
                        str2 = input;
                    }
                    throw new IllegalArgumentException("Expected URL scheme 'http' or 'https' but no scheme was found for " + str2);
                }
                this.scheme = httpUrl.scheme();
            }
            int iSlashCount = companion.slashCount(input, iIndexOfFirstNonAsciiWhitespace$default, iIndexOfLastNonAsciiWhitespace$default);
            char c13 = '?';
            char c14 = '#';
            if (iSlashCount >= 2 || httpUrl == null || !C35645f0.m144267g(httpUrl.scheme(), this.scheme)) {
                int i16 = iIndexOfFirstNonAsciiWhitespace$default + iSlashCount;
                boolean z11 = false;
                boolean z12 = false;
                while (true) {
                    iDelimiterOffset = Util.delimiterOffset(input, "@/\\?#", i16, iIndexOfLastNonAsciiWhitespace$default);
                    char cCharAt = iDelimiterOffset != iIndexOfLastNonAsciiWhitespace$default ? input.charAt(iDelimiterOffset) : (char) 65535;
                    if (cCharAt == c12 || cCharAt == c14 || cCharAt == '/' || cCharAt == '\\' || cCharAt == c13) {
                        break;
                    }
                    if (cCharAt == '@') {
                        if (z11) {
                            i12 = iIndexOfLastNonAsciiWhitespace$default;
                            str4 = str5;
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append(this.encodedPassword);
                            sb3.append("%40");
                            input = str;
                            i13 = iDelimiterOffset;
                            sb3.append(Companion.canonicalize$okhttp$default(HttpUrl.Companion, input, i16, iDelimiterOffset, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, null, 240, null));
                            this.encodedPassword = sb3.toString();
                        } else {
                            int iDelimiterOffset2 = Util.delimiterOffset(input, ':', i16, iDelimiterOffset);
                            Companion companion2 = HttpUrl.Companion;
                            i12 = iIndexOfLastNonAsciiWhitespace$default;
                            str4 = str5;
                            String strCanonicalize$okhttp$default = Companion.canonicalize$okhttp$default(companion2, input, i16, iDelimiterOffset2, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, null, 240, null);
                            if (z12) {
                                strCanonicalize$okhttp$default = this.encodedUsername + "%40" + strCanonicalize$okhttp$default;
                            }
                            this.encodedUsername = strCanonicalize$okhttp$default;
                            if (iDelimiterOffset2 != iDelimiterOffset) {
                                i14 = iDelimiterOffset;
                                this.encodedPassword = Companion.canonicalize$okhttp$default(companion2, str, iDelimiterOffset2 + 1, i14, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, null, 240, null);
                                z11 = true;
                            } else {
                                i14 = iDelimiterOffset;
                            }
                            input = str;
                            i13 = i14;
                            z12 = true;
                        }
                        i16 = i13 + 1;
                        iIndexOfLastNonAsciiWhitespace$default = i12;
                        str5 = str4;
                        c13 = '?';
                        c12 = 65535;
                        c14 = '#';
                    }
                }
                i11 = iIndexOfLastNonAsciiWhitespace$default;
                String str6 = str5;
                Companion companion3 = Companion;
                int iPortColonOffset = companion3.portColonOffset(input, i16, iDelimiterOffset);
                int i17 = iPortColonOffset + 1;
                if (i17 < iDelimiterOffset) {
                    this.host = HostnamesKt.toCanonicalHost(Companion.percentDecode$okhttp$default(HttpUrl.Companion, input, i16, iPortColonOffset, false, 4, null));
                    int port = companion3.parsePort(input, i17, iDelimiterOffset);
                    this.port = port;
                    if (port == -1) {
                        StringBuilder sb4 = new StringBuilder();
                        sb4.append("Invalid URL port: \"");
                        String strSubstring2 = input.substring(i17, iDelimiterOffset);
                        C35645f0.m144275o(strSubstring2, str6);
                        sb4.append(strSubstring2);
                        sb4.append(C36700v0.f136558b);
                        throw new IllegalArgumentException(sb4.toString().toString());
                    }
                    str3 = str6;
                } else {
                    str3 = str6;
                    Companion companion4 = HttpUrl.Companion;
                    this.host = HostnamesKt.toCanonicalHost(Companion.percentDecode$okhttp$default(companion4, input, i16, iPortColonOffset, false, 4, null));
                    String str7 = this.scheme;
                    C35645f0.m144273m(str7);
                    this.port = companion4.defaultPort(str7);
                }
                if (this.host == null) {
                    StringBuilder sb5 = new StringBuilder();
                    sb5.append("Invalid URL host: \"");
                    String strSubstring3 = input.substring(i16, iPortColonOffset);
                    C35645f0.m144275o(strSubstring3, str3);
                    sb5.append(strSubstring3);
                    sb5.append(C36700v0.f136558b);
                    throw new IllegalArgumentException(sb5.toString().toString());
                }
                iIndexOfFirstNonAsciiWhitespace$default = iDelimiterOffset;
            } else {
                this.encodedUsername = httpUrl.encodedUsername();
                this.encodedPassword = httpUrl.encodedPassword();
                this.host = httpUrl.host();
                this.port = httpUrl.port();
                this.encodedPathSegments.clear();
                this.encodedPathSegments.addAll(httpUrl.encodedPathSegments());
                if (iIndexOfFirstNonAsciiWhitespace$default == iIndexOfLastNonAsciiWhitespace$default || input.charAt(iIndexOfFirstNonAsciiWhitespace$default) == '#') {
                    encodedQuery(httpUrl.encodedQuery());
                }
                i11 = iIndexOfLastNonAsciiWhitespace$default;
            }
            int i18 = i11;
            int iDelimiterOffset3 = Util.delimiterOffset(input, "?#", iIndexOfFirstNonAsciiWhitespace$default, i18);
            resolvePath(input, iIndexOfFirstNonAsciiWhitespace$default, iDelimiterOffset3);
            if (iDelimiterOffset3 >= i18 || input.charAt(iDelimiterOffset3) != '?') {
                c11 = '#';
                i15 = iDelimiterOffset3;
            } else {
                c11 = '#';
                int iDelimiterOffset4 = Util.delimiterOffset(input, '#', iDelimiterOffset3, i18);
                Companion companion5 = HttpUrl.Companion;
                this.encodedQueryNamesAndValues = companion5.toQueryNamesAndValues$okhttp(Companion.canonicalize$okhttp$default(companion5, input, iDelimiterOffset3 + 1, iDelimiterOffset4, HttpUrl.QUERY_ENCODE_SET, true, false, true, false, null, 208, null));
                i15 = iDelimiterOffset4;
            }
            if (i15 < i18 && input.charAt(i15) == c11) {
                this.encodedFragment = Companion.canonicalize$okhttp$default(HttpUrl.Companion, input, i15 + 1, i18, "", true, false, false, true, null, InterfaceC32369r.f125192c1, null);
            }
            return this;
        }

        @NotNull
        public final Builder port(int i11) {
            if (1 <= i11 && i11 < 65536) {
                this.port = i11;
                return this;
            }
            throw new IllegalArgumentException(("unexpected port: " + i11).toString());
        }

        private final Builder addPathSegments(String str, boolean z11) {
            int i11 = 0;
            while (true) {
                int iDelimiterOffset = Util.delimiterOffset(str, "/\\", i11, str.length());
                String str2 = str;
                boolean z12 = z11;
                push(str2, i11, iDelimiterOffset, iDelimiterOffset < str.length(), z12);
                i11 = iDelimiterOffset + 1;
                if (i11 > str2.length()) {
                    return this;
                }
                str = str2;
                z11 = z12;
            }
        }

        private final int effectivePort() {
            int i11 = this.port;
            if (i11 != -1) {
                return i11;
            }
            Companion companion = HttpUrl.Companion;
            String str = this.scheme;
            C35645f0.m144273m(str);
            return companion.defaultPort(str);
        }

        private final boolean isDot(String str) {
            return C35645f0.m144267g(str, C3734b.f7400h) || C36670g0.m149920c2(str, "%2e", true);
        }

        private final boolean isDotDot(String str) {
            return C35645f0.m144267g(str, "..") || C36670g0.m149920c2(str, "%2e.", true) || C36670g0.m149920c2(str, ".%2e", true) || C36670g0.m149920c2(str, "%2e%2e", true);
        }

        private final void pop() {
            if (this.encodedPathSegments.remove(r0.size() - 1).length() != 0 || this.encodedPathSegments.isEmpty()) {
                this.encodedPathSegments.add("");
            } else {
                this.encodedPathSegments.set(r0.size() - 1, "");
            }
        }

        private final void push(String str, int i11, int i12, boolean z11, boolean z12) {
            String strCanonicalize$okhttp$default = Companion.canonicalize$okhttp$default(HttpUrl.Companion, str, i11, i12, HttpUrl.PATH_SEGMENT_ENCODE_SET, z12, false, false, false, null, 240, null);
            if (isDot(strCanonicalize$okhttp$default)) {
                return;
            }
            if (isDotDot(strCanonicalize$okhttp$default)) {
                pop();
                return;
            }
            if (this.encodedPathSegments.get(r14.size() - 1).length() == 0) {
                this.encodedPathSegments.set(r14.size() - 1, strCanonicalize$okhttp$default);
            } else {
                this.encodedPathSegments.add(strCanonicalize$okhttp$default);
            }
            if (z11) {
                this.encodedPathSegments.add("");
            }
        }

        private final void removeAllCanonicalQueryParameters(String str) {
            List<String> list = this.encodedQueryNamesAndValues;
            C35645f0.m144273m(list);
            int size = list.size() - 2;
            int iM139118c = C35072o.m139118c(size, 0, -2);
            if (iM139118c > size) {
                return;
            }
            while (true) {
                List<String> list2 = this.encodedQueryNamesAndValues;
                C35645f0.m144273m(list2);
                if (C35645f0.m144267g(str, list2.get(size))) {
                    List<String> list3 = this.encodedQueryNamesAndValues;
                    C35645f0.m144273m(list3);
                    list3.remove(size + 1);
                    List<String> list4 = this.encodedQueryNamesAndValues;
                    C35645f0.m144273m(list4);
                    list4.remove(size);
                    List<String> list5 = this.encodedQueryNamesAndValues;
                    C35645f0.m144273m(list5);
                    if (list5.isEmpty()) {
                        this.encodedQueryNamesAndValues = null;
                        return;
                    }
                }
                if (size == iM139118c) {
                    return;
                } else {
                    size -= 2;
                }
            }
        }

        private final void resolvePath(String str, int i11, int i12) {
            if (i11 == i12) {
                return;
            }
            char cCharAt = str.charAt(i11);
            if (cCharAt == '/' || cCharAt == '\\') {
                this.encodedPathSegments.clear();
                this.encodedPathSegments.add("");
                i11++;
            } else {
                List<String> list = this.encodedPathSegments;
                list.set(list.size() - 1, "");
            }
            int i13 = i11;
            while (i13 < i12) {
                int iDelimiterOffset = Util.delimiterOffset(str, "/\\", i13, i12);
                boolean z11 = iDelimiterOffset < i12;
                String str2 = str;
                push(str2, i13, iDelimiterOffset, z11, true);
                if (z11) {
                    i13 = iDelimiterOffset + 1;
                    str = str2;
                } else {
                    str = str2;
                    i13 = iDelimiterOffset;
                }
            }
        }

        @NotNull
        public final Builder addEncodedPathSegment(@NotNull String encodedPathSegment) {
            C35645f0.m144276p(encodedPathSegment, "encodedPathSegment");
            push(encodedPathSegment, 0, encodedPathSegment.length(), false, true);
            return this;
        }

        @NotNull
        public final Builder addEncodedPathSegments(@NotNull String encodedPathSegments) {
            C35645f0.m144276p(encodedPathSegments, "encodedPathSegments");
            return addPathSegments(encodedPathSegments, true);
        }

        @NotNull
        public final Builder addEncodedQueryParameter(@NotNull String encodedName, @Nullable String str) {
            C35645f0.m144276p(encodedName, "encodedName");
            if (this.encodedQueryNamesAndValues == null) {
                this.encodedQueryNamesAndValues = new ArrayList();
            }
            List<String> list = this.encodedQueryNamesAndValues;
            C35645f0.m144273m(list);
            Companion companion = HttpUrl.Companion;
            list.add(Companion.canonicalize$okhttp$default(companion, encodedName, 0, 0, HttpUrl.QUERY_COMPONENT_REENCODE_SET, true, false, true, false, null, 211, null));
            List<String> list2 = this.encodedQueryNamesAndValues;
            C35645f0.m144273m(list2);
            list2.add(str != null ? Companion.canonicalize$okhttp$default(companion, str, 0, 0, HttpUrl.QUERY_COMPONENT_REENCODE_SET, true, false, true, false, null, 211, null) : null);
            return this;
        }

        @NotNull
        public final Builder addPathSegment(@NotNull String pathSegment) {
            C35645f0.m144276p(pathSegment, "pathSegment");
            push(pathSegment, 0, pathSegment.length(), false, false);
            return this;
        }

        @NotNull
        public final Builder addQueryParameter(@NotNull String name, @Nullable String str) {
            C35645f0.m144276p(name, "name");
            if (this.encodedQueryNamesAndValues == null) {
                this.encodedQueryNamesAndValues = new ArrayList();
            }
            List<String> list = this.encodedQueryNamesAndValues;
            C35645f0.m144273m(list);
            Companion companion = HttpUrl.Companion;
            list.add(Companion.canonicalize$okhttp$default(companion, name, 0, 0, HttpUrl.QUERY_COMPONENT_ENCODE_SET, false, false, true, false, null, 219, null));
            List<String> list2 = this.encodedQueryNamesAndValues;
            C35645f0.m144273m(list2);
            list2.add(str != null ? Companion.canonicalize$okhttp$default(companion, str, 0, 0, HttpUrl.QUERY_COMPONENT_ENCODE_SET, false, false, true, false, null, 219, null) : null);
            return this;
        }

        @NotNull
        public final HttpUrl build() {
            ArrayList arrayList;
            String str = this.scheme;
            if (str == null) {
                throw new IllegalStateException("scheme == null");
            }
            Companion companion = HttpUrl.Companion;
            String strPercentDecode$okhttp$default = Companion.percentDecode$okhttp$default(companion, this.encodedUsername, 0, 0, false, 7, null);
            String strPercentDecode$okhttp$default2 = Companion.percentDecode$okhttp$default(companion, this.encodedPassword, 0, 0, false, 7, null);
            String str2 = this.host;
            if (str2 == null) {
                throw new IllegalStateException("host == null");
            }
            int iEffectivePort = effectivePort();
            List<String> list = this.encodedPathSegments;
            ArrayList arrayList2 = new ArrayList(C35384i0.m142570d0(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList2.add(Companion.percentDecode$okhttp$default(HttpUrl.Companion, (String) it.next(), 0, 0, false, 7, null));
            }
            List<String> list2 = this.encodedQueryNamesAndValues;
            if (list2 != null) {
                List<String> list3 = list2;
                ArrayList arrayList3 = new ArrayList(C35384i0.m142570d0(list3, 10));
                for (String str3 : list3) {
                    arrayList3.add(str3 != null ? Companion.percentDecode$okhttp$default(HttpUrl.Companion, str3, 0, 0, true, 3, null) : null);
                }
                arrayList = arrayList3;
            } else {
                arrayList = null;
            }
            String str4 = this.encodedFragment;
            return new HttpUrl(str, strPercentDecode$okhttp$default, strPercentDecode$okhttp$default2, str2, iEffectivePort, arrayList2, arrayList, str4 != null ? Companion.percentDecode$okhttp$default(HttpUrl.Companion, str4, 0, 0, false, 7, null) : null, toString());
        }

        @NotNull
        public final Builder encodedFragment(@Nullable String str) {
            this.encodedFragment = str != null ? Companion.canonicalize$okhttp$default(HttpUrl.Companion, str, 0, 0, "", true, false, false, true, null, InterfaceC32369r.f125201f1, null) : null;
            return this;
        }

        @NotNull
        public final Builder encodedPassword(@NotNull String encodedPassword) {
            C35645f0.m144276p(encodedPassword, "encodedPassword");
            this.encodedPassword = Companion.canonicalize$okhttp$default(HttpUrl.Companion, encodedPassword, 0, 0, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, null, 243, null);
            return this;
        }

        @NotNull
        public final Builder encodedPath(@NotNull String encodedPath) {
            C35645f0.m144276p(encodedPath, "encodedPath");
            if (C36670g0.m149884J2(encodedPath, "/", false, 2, null)) {
                resolvePath(encodedPath, 0, encodedPath.length());
                return this;
            }
            throw new IllegalArgumentException(("unexpected encodedPath: " + encodedPath).toString());
        }

        @NotNull
        public final Builder encodedQuery(@Nullable String str) {
            Companion companion;
            String strCanonicalize$okhttp$default;
            this.encodedQueryNamesAndValues = (str == null || (strCanonicalize$okhttp$default = Companion.canonicalize$okhttp$default((companion = HttpUrl.Companion), str, 0, 0, HttpUrl.QUERY_ENCODE_SET, true, false, true, false, null, 211, null)) == null) ? null : companion.toQueryNamesAndValues$okhttp(strCanonicalize$okhttp$default);
            return this;
        }

        @NotNull
        public final Builder encodedUsername(@NotNull String encodedUsername) {
            C35645f0.m144276p(encodedUsername, "encodedUsername");
            this.encodedUsername = Companion.canonicalize$okhttp$default(HttpUrl.Companion, encodedUsername, 0, 0, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, null, 243, null);
            return this;
        }

        @NotNull
        public final Builder fragment(@Nullable String str) {
            this.encodedFragment = str != null ? Companion.canonicalize$okhttp$default(HttpUrl.Companion, str, 0, 0, "", false, false, false, true, null, InterfaceC32369r.f125222m1, null) : null;
            return this;
        }

        @Nullable
        public final String getEncodedFragment$okhttp() {
            return this.encodedFragment;
        }

        @NotNull
        public final String getEncodedPassword$okhttp() {
            return this.encodedPassword;
        }

        @NotNull
        public final List<String> getEncodedPathSegments$okhttp() {
            return this.encodedPathSegments;
        }

        @Nullable
        public final List<String> getEncodedQueryNamesAndValues$okhttp() {
            return this.encodedQueryNamesAndValues;
        }

        @NotNull
        public final String getEncodedUsername$okhttp() {
            return this.encodedUsername;
        }

        @Nullable
        public final String getHost$okhttp() {
            return this.host;
        }

        public final int getPort$okhttp() {
            return this.port;
        }

        @Nullable
        public final String getScheme$okhttp() {
            return this.scheme;
        }

        @NotNull
        public final Builder host(@NotNull String host) {
            C35645f0.m144276p(host, "host");
            String canonicalHost = HostnamesKt.toCanonicalHost(Companion.percentDecode$okhttp$default(HttpUrl.Companion, host, 0, 0, false, 7, null));
            if (canonicalHost != null) {
                this.host = canonicalHost;
                return this;
            }
            throw new IllegalArgumentException("unexpected host: " + host);
        }

        @NotNull
        public final Builder password(@NotNull String password) {
            C35645f0.m144276p(password, "password");
            this.encodedPassword = Companion.canonicalize$okhttp$default(HttpUrl.Companion, password, 0, 0, " \"':;<=>@[]^`{}|/\\?#", false, false, false, false, null, C32365n.f125067n, null);
            return this;
        }

        @NotNull
        public final Builder query(@Nullable String str) {
            Companion companion;
            String strCanonicalize$okhttp$default;
            this.encodedQueryNamesAndValues = (str == null || (strCanonicalize$okhttp$default = Companion.canonicalize$okhttp$default((companion = HttpUrl.Companion), str, 0, 0, HttpUrl.QUERY_ENCODE_SET, false, false, true, false, null, 219, null)) == null) ? null : companion.toQueryNamesAndValues$okhttp(strCanonicalize$okhttp$default);
            return this;
        }

        @NotNull
        public final Builder reencodeForUri$okhttp() {
            String str = this.host;
            this.host = str != null ? new Regex("[\"<>^`{|}]").replace(str, "") : null;
            int size = this.encodedPathSegments.size();
            for (int i11 = 0; i11 < size; i11++) {
                List<String> list = this.encodedPathSegments;
                list.set(i11, Companion.canonicalize$okhttp$default(HttpUrl.Companion, list.get(i11), 0, 0, HttpUrl.PATH_SEGMENT_ENCODE_SET_URI, true, true, false, false, null, AR_DO._TAG, null));
            }
            List<String> list2 = this.encodedQueryNamesAndValues;
            if (list2 != null) {
                int size2 = list2.size();
                for (int i12 = 0; i12 < size2; i12++) {
                    String str2 = list2.get(i12);
                    list2.set(i12, str2 != null ? Companion.canonicalize$okhttp$default(HttpUrl.Companion, str2, 0, 0, HttpUrl.QUERY_COMPONENT_ENCODE_SET_URI, true, true, true, false, null, InterfaceC32369r.f125240s1, null) : null);
                }
            }
            String str3 = this.encodedFragment;
            this.encodedFragment = str3 != null ? Companion.canonicalize$okhttp$default(HttpUrl.Companion, str3, 0, 0, HttpUrl.FRAGMENT_ENCODE_SET_URI, true, true, false, true, null, InterfaceC32369r.f125165Q0, null) : null;
            return this;
        }

        @NotNull
        public final Builder removeAllEncodedQueryParameters(@NotNull String encodedName) {
            C35645f0.m144276p(encodedName, "encodedName");
            if (this.encodedQueryNamesAndValues == null) {
                return this;
            }
            removeAllCanonicalQueryParameters(Companion.canonicalize$okhttp$default(HttpUrl.Companion, encodedName, 0, 0, HttpUrl.QUERY_COMPONENT_REENCODE_SET, true, false, true, false, null, 211, null));
            return this;
        }

        @NotNull
        public final Builder removeAllQueryParameters(@NotNull String name) {
            C35645f0.m144276p(name, "name");
            if (this.encodedQueryNamesAndValues == null) {
                return this;
            }
            removeAllCanonicalQueryParameters(Companion.canonicalize$okhttp$default(HttpUrl.Companion, name, 0, 0, HttpUrl.QUERY_COMPONENT_ENCODE_SET, false, false, true, false, null, 219, null));
            return this;
        }

        @NotNull
        public final Builder removePathSegment(int i11) {
            this.encodedPathSegments.remove(i11);
            if (this.encodedPathSegments.isEmpty()) {
                this.encodedPathSegments.add("");
            }
            return this;
        }

        @NotNull
        public final Builder scheme(@NotNull String scheme) {
            C35645f0.m144276p(scheme, "scheme");
            if (C36670g0.m149920c2(scheme, "http", true)) {
                this.scheme = "http";
                return this;
            }
            if (C36670g0.m149920c2(scheme, "https", true)) {
                this.scheme = "https";
                return this;
            }
            throw new IllegalArgumentException("unexpected scheme: " + scheme);
        }

        public final void setEncodedFragment$okhttp(@Nullable String str) {
            this.encodedFragment = str;
        }

        public final void setEncodedPassword$okhttp(@NotNull String str) {
            C35645f0.m144276p(str, "<set-?>");
            this.encodedPassword = str;
        }

        @NotNull
        public final Builder setEncodedPathSegment(int i11, @NotNull String encodedPathSegment) {
            C35645f0.m144276p(encodedPathSegment, "encodedPathSegment");
            String strCanonicalize$okhttp$default = Companion.canonicalize$okhttp$default(HttpUrl.Companion, encodedPathSegment, 0, 0, HttpUrl.PATH_SEGMENT_ENCODE_SET, true, false, false, false, null, 243, null);
            this.encodedPathSegments.set(i11, strCanonicalize$okhttp$default);
            if (!isDot(strCanonicalize$okhttp$default) && !isDotDot(strCanonicalize$okhttp$default)) {
                return this;
            }
            throw new IllegalArgumentException(("unexpected path segment: " + encodedPathSegment).toString());
        }

        public final void setEncodedQueryNamesAndValues$okhttp(@Nullable List<String> list) {
            this.encodedQueryNamesAndValues = list;
        }

        @NotNull
        public final Builder setEncodedQueryParameter(@NotNull String encodedName, @Nullable String str) {
            C35645f0.m144276p(encodedName, "encodedName");
            removeAllEncodedQueryParameters(encodedName);
            addEncodedQueryParameter(encodedName, str);
            return this;
        }

        public final void setEncodedUsername$okhttp(@NotNull String str) {
            C35645f0.m144276p(str, "<set-?>");
            this.encodedUsername = str;
        }

        public final void setHost$okhttp(@Nullable String str) {
            this.host = str;
        }

        @NotNull
        public final Builder setPathSegment(int i11, @NotNull String pathSegment) {
            C35645f0.m144276p(pathSegment, "pathSegment");
            String strCanonicalize$okhttp$default = Companion.canonicalize$okhttp$default(HttpUrl.Companion, pathSegment, 0, 0, HttpUrl.PATH_SEGMENT_ENCODE_SET, false, false, false, false, null, C32365n.f125067n, null);
            if (!isDot(strCanonicalize$okhttp$default) && !isDotDot(strCanonicalize$okhttp$default)) {
                this.encodedPathSegments.set(i11, strCanonicalize$okhttp$default);
                return this;
            }
            throw new IllegalArgumentException(("unexpected path segment: " + pathSegment).toString());
        }

        public final void setPort$okhttp(int i11) {
            this.port = i11;
        }

        @NotNull
        public final Builder setQueryParameter(@NotNull String name, @Nullable String str) {
            C35645f0.m144276p(name, "name");
            removeAllQueryParameters(name);
            addQueryParameter(name, str);
            return this;
        }

        public final void setScheme$okhttp(@Nullable String str) {
            this.scheme = str;
        }

        /* JADX WARN: Removed duplicated region for block: B:29:0x0087  */
        @NotNull
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            String str = this.scheme;
            if (str != null) {
                sb2.append(str);
                sb2.append(HttpConstant.SCHEME_SPLIT);
            } else {
                sb2.append("//");
            }
            if (this.encodedUsername.length() > 0 || this.encodedPassword.length() > 0) {
                sb2.append(this.encodedUsername);
                if (this.encodedPassword.length() > 0) {
                    sb2.append(':');
                    sb2.append(this.encodedPassword);
                }
                sb2.append('@');
            }
            String str2 = this.host;
            if (str2 != null) {
                C35645f0.m144273m(str2);
                if (C36680l0.m150205m3(str2, ':', false, 2, null)) {
                    sb2.append('[');
                    sb2.append(this.host);
                    sb2.append(']');
                } else {
                    sb2.append(this.host);
                }
            }
            if (this.port != -1 || this.scheme != null) {
                int iEffectivePort = effectivePort();
                String str3 = this.scheme;
                if (str3 != null) {
                    Companion companion = HttpUrl.Companion;
                    C35645f0.m144273m(str3);
                    if (iEffectivePort != companion.defaultPort(str3)) {
                        sb2.append(':');
                        sb2.append(iEffectivePort);
                    }
                }
            }
            Companion companion2 = HttpUrl.Companion;
            companion2.toPathString$okhttp(this.encodedPathSegments, sb2);
            if (this.encodedQueryNamesAndValues != null) {
                sb2.append('?');
                List<String> list = this.encodedQueryNamesAndValues;
                C35645f0.m144273m(list);
                companion2.toQueryString$okhttp(list, sb2);
            }
            if (this.encodedFragment != null) {
                sb2.append('#');
                sb2.append(this.encodedFragment);
            }
            String string = sb2.toString();
            C35645f0.m144275o(string, "StringBuilder().apply(builderAction).toString()");
            return string;
        }

        @NotNull
        public final Builder username(@NotNull String username) {
            C35645f0.m144276p(username, "username");
            this.encodedUsername = Companion.canonicalize$okhttp$default(HttpUrl.Companion, username, 0, 0, " \"':;<=>@[]^`{}|/\\?#", false, false, false, false, null, C32365n.f125067n, null);
            return this;
        }

        public Builder() {
            ArrayList arrayList = new ArrayList();
            this.encodedPathSegments = arrayList;
            arrayList.add("");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @InterfaceC38925j(name = "-deprecated_get")
        @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "moved to extension function", replaceWith = @InterfaceC36765z0(expression = "url.toHttpUrl()", imports = {"okhttp3.HttpUrl.Companion.toHttpUrl"}))
        @NotNull
        /* renamed from: -deprecated_get, reason: not valid java name */
        public final HttpUrl m170594deprecated_get(@NotNull String url) {
            C35645f0.m144276p(url, "url");
            return get(url);
        }

        @InterfaceC38925j(name = C40592d.f148095f)
        @InterfaceC38930o
        @NotNull
        public final HttpUrl get(@NotNull String str) {
            C35645f0.m144276p(str, "<this>");
            return new Builder().parse$okhttp(null, str).build();
        }

        private Companion() {
        }

        public static /* synthetic */ String canonicalize$okhttp$default(Companion companion, String str, int i11, int i12, String str2, boolean z11, boolean z12, boolean z13, boolean z14, Charset charset, int i13, Object obj) {
            if ((i13 & 1) != 0) {
                i11 = 0;
            }
            if ((i13 & 2) != 0) {
                i12 = str.length();
            }
            if ((i13 & 8) != 0) {
                z11 = false;
            }
            if ((i13 & 16) != 0) {
                z12 = false;
            }
            if ((i13 & 32) != 0) {
                z13 = false;
            }
            if ((i13 & 64) != 0) {
                z14 = false;
            }
            if ((i13 & 128) != 0) {
                charset = null;
            }
            return companion.canonicalize$okhttp(str, i11, i12, str2, z11, z12, z13, z14, charset);
        }

        private final boolean isPercentEncoded(String str, int i11, int i12) {
            int i13 = i11 + 2;
            return i13 < i12 && str.charAt(i11) == '%' && Util.parseHexDigit(str.charAt(i11 + 1)) != -1 && Util.parseHexDigit(str.charAt(i13)) != -1;
        }

        public static /* synthetic */ String percentDecode$okhttp$default(Companion companion, String str, int i11, int i12, boolean z11, int i13, Object obj) {
            if ((i13 & 1) != 0) {
                i11 = 0;
            }
            if ((i13 & 2) != 0) {
                i12 = str.length();
            }
            if ((i13 & 4) != 0) {
                z11 = false;
            }
            return companion.percentDecode$okhttp(str, i11, i12, z11);
        }

        private final void writeCanonicalized(C38223l c38223l, String str, int i11, int i12, String str2, boolean z11, boolean z12, boolean z13, boolean z14, Charset charset) throws EOFException {
            int iCharCount = i11;
            C38223l c38223l2 = null;
            while (iCharCount < i12) {
                int iCodePointAt = str.codePointAt(iCharCount);
                if (!z11 || (iCodePointAt != 9 && iCodePointAt != 10 && iCodePointAt != 12 && iCodePointAt != 13)) {
                    if (iCodePointAt == 43 && z13) {
                        c38223l.mo157238V(z11 ? "+" : "%2B");
                    } else {
                        if (iCodePointAt >= 32 && iCodePointAt != 127 && (iCodePointAt < 128 || z14)) {
                            if (!C36680l0.m150205m3(str2, (char) iCodePointAt, false, 2, null) && (iCodePointAt != 37 || (z11 && (!z12 || isPercentEncoded(str, iCharCount, i12))))) {
                                c38223l.mo157236Q(iCodePointAt);
                            }
                        }
                        if (c38223l2 == null) {
                            c38223l2 = new C38223l();
                        }
                        if (charset == null || C35645f0.m144267g(charset, StandardCharsets.UTF_8)) {
                            c38223l2.mo157236Q(iCodePointAt);
                        } else {
                            c38223l2.mo157245t(str, iCharCount, Character.charCount(iCodePointAt) + iCharCount, charset);
                        }
                        while (!c38223l2.mo157153d0()) {
                            byte b11 = c38223l2.readByte();
                            c38223l.writeByte(37);
                            c38223l.writeByte(HttpUrl.HEX_DIGITS[((b11 & 255) >> 4) & 15]);
                            c38223l.writeByte(HttpUrl.HEX_DIGITS[b11 & 15]);
                        }
                    }
                }
                iCharCount += Character.charCount(iCodePointAt);
            }
        }

        private final void writePercentDecoded(C38223l c38223l, String str, int i11, int i12, boolean z11) {
            int i13;
            while (i11 < i12) {
                int iCodePointAt = str.codePointAt(i11);
                if (iCodePointAt == 37 && (i13 = i11 + 2) < i12) {
                    int hexDigit = Util.parseHexDigit(str.charAt(i11 + 1));
                    int hexDigit2 = Util.parseHexDigit(str.charAt(i13));
                    if (hexDigit == -1 || hexDigit2 == -1) {
                        c38223l.mo157236Q(iCodePointAt);
                        i11 += Character.charCount(iCodePointAt);
                    } else {
                        c38223l.writeByte((hexDigit << 4) + hexDigit2);
                        i11 = Character.charCount(iCodePointAt) + i13;
                    }
                } else if (iCodePointAt == 43 && z11) {
                    c38223l.writeByte(32);
                    i11++;
                } else {
                    c38223l.mo157236Q(iCodePointAt);
                    i11 += Character.charCount(iCodePointAt);
                }
            }
        }

        @InterfaceC38925j(name = "-deprecated_get")
        @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "moved to extension function", replaceWith = @InterfaceC36765z0(expression = "url.toHttpUrlOrNull()", imports = {"okhttp3.HttpUrl.Companion.toHttpUrlOrNull"}))
        @Nullable
        /* renamed from: -deprecated_get, reason: not valid java name */
        public final HttpUrl m170596deprecated_get(@NotNull URL url) {
            C35645f0.m144276p(url, "url");
            return get(url);
        }

        @InterfaceC38925j(name = "-deprecated_parse")
        @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "moved to extension function", replaceWith = @InterfaceC36765z0(expression = "url.toHttpUrlOrNull()", imports = {"okhttp3.HttpUrl.Companion.toHttpUrlOrNull"}))
        @Nullable
        /* renamed from: -deprecated_parse, reason: not valid java name */
        public final HttpUrl m170597deprecated_parse(@NotNull String url) {
            C35645f0.m144276p(url, "url");
            return parse(url);
        }

        @NotNull
        public final String canonicalize$okhttp(@NotNull String str, int i11, int i12, @NotNull String encodeSet, boolean z11, boolean z12, boolean z13, boolean z14, @Nullable Charset charset) throws EOFException {
            C35645f0.m144276p(str, "<this>");
            C35645f0.m144276p(encodeSet, "encodeSet");
            int iCharCount = i11;
            while (iCharCount < i12) {
                int iCodePointAt = str.codePointAt(iCharCount);
                if (iCodePointAt < 32 || iCodePointAt == 127 || ((iCodePointAt >= 128 && !z14) || C36680l0.m150205m3(encodeSet, (char) iCodePointAt, false, 2, null) || ((iCodePointAt == 37 && (!z11 || (z12 && !isPercentEncoded(str, iCharCount, i12)))) || (iCodePointAt == 43 && z13)))) {
                    C38223l c38223l = new C38223l();
                    c38223l.mo157244o(str, i11, iCharCount);
                    writeCanonicalized(c38223l, str, iCharCount, i12, encodeSet, z11, z12, z13, z14, charset);
                    return c38223l.mo157140K();
                }
                iCharCount += Character.charCount(iCodePointAt);
            }
            String strSubstring = str.substring(i11, i12);
            C35645f0.m144275o(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            return strSubstring;
        }

        @InterfaceC38930o
        public final int defaultPort(@NotNull String scheme) {
            C35645f0.m144276p(scheme, "scheme");
            if (C35645f0.m144267g(scheme, "http")) {
                return 80;
            }
            return C35645f0.m144267g(scheme, "https") ? 443 : -1;
        }

        @InterfaceC38925j(name = C40592d.f148095f)
        @InterfaceC38930o
        @Nullable
        public final HttpUrl get(@NotNull URL url) {
            C35645f0.m144276p(url, "<this>");
            String string = url.toString();
            C35645f0.m144275o(string, "toString()");
            return parse(string);
        }

        @InterfaceC38925j(name = "parse")
        @InterfaceC38930o
        @Nullable
        public final HttpUrl parse(@NotNull String str) {
            C35645f0.m144276p(str, "<this>");
            try {
                return get(str);
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }

        @NotNull
        public final String percentDecode$okhttp(@NotNull String str, int i11, int i12, boolean z11) {
            C35645f0.m144276p(str, "<this>");
            for (int i13 = i11; i13 < i12; i13++) {
                char cCharAt = str.charAt(i13);
                if (cCharAt == '%' || (cCharAt == '+' && z11)) {
                    C38223l c38223l = new C38223l();
                    c38223l.mo157244o(str, i11, i13);
                    writePercentDecoded(c38223l, str, i13, i12, z11);
                    return c38223l.mo157140K();
                }
            }
            String strSubstring = str.substring(i11, i12);
            C35645f0.m144275o(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            return strSubstring;
        }

        public final void toPathString$okhttp(@NotNull List<String> list, @NotNull StringBuilder out) {
            C35645f0.m144276p(list, "<this>");
            C35645f0.m144276p(out, "out");
            int size = list.size();
            for (int i11 = 0; i11 < size; i11++) {
                out.append('/');
                out.append(list.get(i11));
            }
        }

        @NotNull
        public final List<String> toQueryNamesAndValues$okhttp(@NotNull String str) {
            C35645f0.m144276p(str, "<this>");
            ArrayList arrayList = new ArrayList();
            int i11 = 0;
            while (i11 <= str.length()) {
                String str2 = str;
                int iM150104I3 = C36680l0.m150104I3(str2, C36700v0.f136560d, i11, false, 4, null);
                if (iM150104I3 == -1) {
                    iM150104I3 = str2.length();
                }
                int iM150104I32 = C36680l0.m150104I3(str2, C32947a.f126952h, i11, false, 4, null);
                if (iM150104I32 == -1 || iM150104I32 > iM150104I3) {
                    String strSubstring = str2.substring(i11, iM150104I3);
                    C35645f0.m144275o(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                    arrayList.add(strSubstring);
                    arrayList.add(null);
                } else {
                    String strSubstring2 = str2.substring(i11, iM150104I32);
                    C35645f0.m144275o(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
                    arrayList.add(strSubstring2);
                    String strSubstring3 = str2.substring(iM150104I32 + 1, iM150104I3);
                    C35645f0.m144275o(strSubstring3, "this as java.lang.String…ing(startIndex, endIndex)");
                    arrayList.add(strSubstring3);
                }
                i11 = iM150104I3 + 1;
                str = str2;
            }
            return arrayList;
        }

        public final void toQueryString$okhttp(@NotNull List<String> list, @NotNull StringBuilder out) {
            C35645f0.m144276p(list, "<this>");
            C35645f0.m144276p(out, "out");
            C41566j c41566jM168253B1 = C41577u.m168253B1(C41577u.m168316W1(0, list.size()), 2);
            int iM168203d = c41566jM168253B1.m168203d();
            int iM168204h = c41566jM168253B1.m168204h();
            int iM168205i = c41566jM168253B1.m168205i();
            if ((iM168205i <= 0 || iM168203d > iM168204h) && (iM168205i >= 0 || iM168204h > iM168203d)) {
                return;
            }
            while (true) {
                String str = list.get(iM168203d);
                String str2 = list.get(iM168203d + 1);
                if (iM168203d > 0) {
                    out.append(C36700v0.f136560d);
                }
                out.append(str);
                if (str2 != null) {
                    out.append(C32947a.f126952h);
                    out.append(str2);
                }
                if (iM168203d == iM168204h) {
                    return;
                } else {
                    iM168203d += iM168205i;
                }
            }
        }

        @InterfaceC38925j(name = "-deprecated_get")
        @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "moved to extension function", replaceWith = @InterfaceC36765z0(expression = "uri.toHttpUrlOrNull()", imports = {"okhttp3.HttpUrl.Companion.toHttpUrlOrNull"}))
        @Nullable
        /* renamed from: -deprecated_get, reason: not valid java name */
        public final HttpUrl m170595deprecated_get(@NotNull URI uri) {
            C35645f0.m144276p(uri, "uri");
            return get(uri);
        }

        @InterfaceC38925j(name = C40592d.f148095f)
        @InterfaceC38930o
        @Nullable
        public final HttpUrl get(@NotNull URI uri) {
            C35645f0.m144276p(uri, "<this>");
            String string = uri.toString();
            C35645f0.m144275o(string, "toString()");
            return parse(string);
        }
    }

    @InterfaceC38925j(name = C40592d.f148095f)
    @InterfaceC38930o
    @NotNull
    public static final HttpUrl get(@NotNull String str) {
        return Companion.get(str);
    }

    @NotNull
    public final Builder newBuilder() {
        Builder builder = new Builder();
        builder.setScheme$okhttp(this.scheme);
        builder.setEncodedUsername$okhttp(encodedUsername());
        builder.setEncodedPassword$okhttp(encodedPassword());
        builder.setHost$okhttp(this.host);
        builder.setPort$okhttp(this.port != Companion.defaultPort(this.scheme) ? this.port : -1);
        builder.getEncodedPathSegments$okhttp().clear();
        builder.getEncodedPathSegments$okhttp().addAll(encodedPathSegments());
        builder.encodedQuery(encodedQuery());
        builder.setEncodedFragment$okhttp(encodedFragment());
        return builder;
    }

    public HttpUrl(@NotNull String scheme, @NotNull String username, @NotNull String password, @NotNull String host, int i11, @NotNull List<String> pathSegments, @Nullable List<String> list, @Nullable String str, @NotNull String url) {
        C35645f0.m144276p(scheme, "scheme");
        C35645f0.m144276p(username, "username");
        C35645f0.m144276p(password, "password");
        C35645f0.m144276p(host, "host");
        C35645f0.m144276p(pathSegments, "pathSegments");
        C35645f0.m144276p(url, "url");
        this.scheme = scheme;
        this.username = username;
        this.password = password;
        this.host = host;
        this.port = i11;
        this.pathSegments = pathSegments;
        this.queryNamesAndValues = list;
        this.fragment = str;
        this.url = url;
        this.isHttps = C35645f0.m144267g(scheme, "https");
    }

    @InterfaceC38930o
    public static final int defaultPort(@NotNull String str) {
        return Companion.defaultPort(str);
    }

    @InterfaceC38925j(name = C40592d.f148095f)
    @InterfaceC38930o
    @Nullable
    public static final HttpUrl get(@NotNull URI uri) {
        return Companion.get(uri);
    }

    @InterfaceC38925j(name = "parse")
    @InterfaceC38930o
    @Nullable
    public static final HttpUrl parse(@NotNull String str) {
        return Companion.parse(str);
    }

    @InterfaceC38925j(name = "-deprecated_fragment")
    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @InterfaceC36765z0(expression = FragmentContainerActivity.f26332b, imports = {}))
    @Nullable
    /* renamed from: -deprecated_fragment, reason: not valid java name */
    public final String m170581deprecated_fragment() {
        return this.fragment;
    }

    @InterfaceC38925j(name = "-deprecated_host")
    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @InterfaceC36765z0(expression = "host", imports = {}))
    @NotNull
    /* renamed from: -deprecated_host, reason: not valid java name */
    public final String m170582deprecated_host() {
        return this.host;
    }

    @InterfaceC38925j(name = "-deprecated_password")
    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @InterfaceC36765z0(expression = "password", imports = {}))
    @NotNull
    /* renamed from: -deprecated_password, reason: not valid java name */
    public final String m170583deprecated_password() {
        return this.password;
    }

    @InterfaceC38925j(name = "-deprecated_pathSegments")
    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @InterfaceC36765z0(expression = "pathSegments", imports = {}))
    @NotNull
    /* renamed from: -deprecated_pathSegments, reason: not valid java name */
    public final List<String> m170584deprecated_pathSegments() {
        return this.pathSegments;
    }

    @InterfaceC38925j(name = "-deprecated_port")
    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @InterfaceC36765z0(expression = "port", imports = {}))
    /* renamed from: -deprecated_port, reason: not valid java name */
    public final int m170586deprecated_port() {
        return this.port;
    }

    @InterfaceC38925j(name = "-deprecated_scheme")
    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @InterfaceC36765z0(expression = "scheme", imports = {}))
    @NotNull
    /* renamed from: -deprecated_scheme, reason: not valid java name */
    public final String m170590deprecated_scheme() {
        return this.scheme;
    }

    @InterfaceC38925j(name = "-deprecated_username")
    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @InterfaceC36765z0(expression = "username", imports = {}))
    @NotNull
    /* renamed from: -deprecated_username, reason: not valid java name */
    public final String m170593deprecated_username() {
        return this.username;
    }

    @InterfaceC38925j(name = "encodedFragment")
    @Nullable
    public final String encodedFragment() {
        if (this.fragment == null) {
            return null;
        }
        String strSubstring = this.url.substring(C36680l0.m150104I3(this.url, '#', 0, false, 6, null) + 1);
        C35645f0.m144275o(strSubstring, "this as java.lang.String).substring(startIndex)");
        return strSubstring;
    }

    @InterfaceC38925j(name = "encodedPassword")
    @NotNull
    public final String encodedPassword() {
        if (this.password.length() == 0) {
            return "";
        }
        String strSubstring = this.url.substring(C36680l0.m150104I3(this.url, ':', this.scheme.length() + 3, false, 4, null) + 1, C36680l0.m150104I3(this.url, '@', 0, false, 6, null));
        C35645f0.m144275o(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    @InterfaceC38925j(name = "encodedPath")
    @NotNull
    public final String encodedPath() {
        int iM150104I3 = C36680l0.m150104I3(this.url, '/', this.scheme.length() + 3, false, 4, null);
        String str = this.url;
        String strSubstring = this.url.substring(iM150104I3, Util.delimiterOffset(str, "?#", iM150104I3, str.length()));
        C35645f0.m144275o(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    @InterfaceC38925j(name = "encodedPathSegments")
    @NotNull
    public final List<String> encodedPathSegments() {
        int iM150104I3 = C36680l0.m150104I3(this.url, '/', this.scheme.length() + 3, false, 4, null);
        String str = this.url;
        int iDelimiterOffset = Util.delimiterOffset(str, "?#", iM150104I3, str.length());
        ArrayList arrayList = new ArrayList();
        while (iM150104I3 < iDelimiterOffset) {
            int i11 = iM150104I3 + 1;
            int iDelimiterOffset2 = Util.delimiterOffset(this.url, '/', i11, iDelimiterOffset);
            String strSubstring = this.url.substring(i11, iDelimiterOffset2);
            C35645f0.m144275o(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            arrayList.add(strSubstring);
            iM150104I3 = iDelimiterOffset2;
        }
        return arrayList;
    }

    @InterfaceC38925j(name = "encodedQuery")
    @Nullable
    public final String encodedQuery() {
        if (this.queryNamesAndValues == null) {
            return null;
        }
        int iM150104I3 = C36680l0.m150104I3(this.url, '?', 0, false, 6, null) + 1;
        String str = this.url;
        String strSubstring = this.url.substring(iM150104I3, Util.delimiterOffset(str, '#', iM150104I3, str.length()));
        C35645f0.m144275o(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    @InterfaceC38925j(name = "encodedUsername")
    @NotNull
    public final String encodedUsername() {
        if (this.username.length() == 0) {
            return "";
        }
        int length = this.scheme.length() + 3;
        String str = this.url;
        String strSubstring = this.url.substring(length, Util.delimiterOffset(str, ":@", length, str.length()));
        C35645f0.m144275o(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public boolean equals(@Nullable Object obj) {
        return (obj instanceof HttpUrl) && C35645f0.m144267g(((HttpUrl) obj).url, this.url);
    }

    @InterfaceC38925j(name = FragmentContainerActivity.f26332b)
    @Nullable
    public final String fragment() {
        return this.fragment;
    }

    public int hashCode() {
        return this.url.hashCode();
    }

    @InterfaceC38925j(name = "host")
    @NotNull
    public final String host() {
        return this.host;
    }

    public final boolean isHttps() {
        return this.isHttps;
    }

    @InterfaceC38925j(name = "password")
    @NotNull
    public final String password() {
        return this.password;
    }

    @InterfaceC38925j(name = "pathSegments")
    @NotNull
    public final List<String> pathSegments() {
        return this.pathSegments;
    }

    @InterfaceC38925j(name = "pathSize")
    public final int pathSize() {
        return this.pathSegments.size();
    }

    @InterfaceC38925j(name = "port")
    public final int port() {
        return this.port;
    }

    @InterfaceC38925j(name = SearchIntents.EXTRA_QUERY)
    @Nullable
    public final String query() {
        if (this.queryNamesAndValues == null) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        Companion.toQueryString$okhttp(this.queryNamesAndValues, sb2);
        return sb2.toString();
    }

    @Nullable
    public final String queryParameter(@NotNull String name) {
        C35645f0.m144276p(name, "name");
        List<String> list = this.queryNamesAndValues;
        if (list == null) {
            return null;
        }
        C41566j c41566jM168253B1 = C41577u.m168253B1(C41577u.m168316W1(0, list.size()), 2);
        int iM168203d = c41566jM168253B1.m168203d();
        int iM168204h = c41566jM168253B1.m168204h();
        int iM168205i = c41566jM168253B1.m168205i();
        if ((iM168205i > 0 && iM168203d <= iM168204h) || (iM168205i < 0 && iM168204h <= iM168203d)) {
            while (!C35645f0.m144267g(name, this.queryNamesAndValues.get(iM168203d))) {
                if (iM168203d != iM168204h) {
                    iM168203d += iM168205i;
                }
            }
            return this.queryNamesAndValues.get(iM168203d + 1);
        }
        return null;
    }

    @NotNull
    public final String queryParameterName(int i11) {
        List<String> list = this.queryNamesAndValues;
        if (list == null) {
            throw new IndexOutOfBoundsException();
        }
        String str = list.get(i11 * 2);
        C35645f0.m144273m(str);
        return str;
    }

    @InterfaceC38925j(name = "queryParameterNames")
    @NotNull
    public final Set<String> queryParameterNames() {
        if (this.queryNamesAndValues == null) {
            return C35424v1.m143436k();
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        C41566j c41566jM168253B1 = C41577u.m168253B1(C41577u.m168316W1(0, this.queryNamesAndValues.size()), 2);
        int iM168203d = c41566jM168253B1.m168203d();
        int iM168204h = c41566jM168253B1.m168204h();
        int iM168205i = c41566jM168253B1.m168205i();
        if ((iM168205i > 0 && iM168203d <= iM168204h) || (iM168205i < 0 && iM168204h <= iM168203d)) {
            while (true) {
                String str = this.queryNamesAndValues.get(iM168203d);
                C35645f0.m144273m(str);
                linkedHashSet.add(str);
                if (iM168203d == iM168204h) {
                    break;
                }
                iM168203d += iM168205i;
            }
        }
        Set<String> setUnmodifiableSet = Collections.unmodifiableSet(linkedHashSet);
        C35645f0.m144275o(setUnmodifiableSet, "unmodifiableSet(result)");
        return setUnmodifiableSet;
    }

    @Nullable
    public final String queryParameterValue(int i11) {
        List<String> list = this.queryNamesAndValues;
        if (list != null) {
            return list.get((i11 * 2) + 1);
        }
        throw new IndexOutOfBoundsException();
    }

    @NotNull
    public final List<String> queryParameterValues(@NotNull String name) {
        C35645f0.m144276p(name, "name");
        if (this.queryNamesAndValues == null) {
            return C35381h0.m142535J();
        }
        ArrayList arrayList = new ArrayList();
        C41566j c41566jM168253B1 = C41577u.m168253B1(C41577u.m168316W1(0, this.queryNamesAndValues.size()), 2);
        int iM168203d = c41566jM168253B1.m168203d();
        int iM168204h = c41566jM168253B1.m168204h();
        int iM168205i = c41566jM168253B1.m168205i();
        if ((iM168205i > 0 && iM168203d <= iM168204h) || (iM168205i < 0 && iM168204h <= iM168203d)) {
            while (true) {
                if (C35645f0.m144267g(name, this.queryNamesAndValues.get(iM168203d))) {
                    arrayList.add(this.queryNamesAndValues.get(iM168203d + 1));
                }
                if (iM168203d == iM168204h) {
                    break;
                }
                iM168203d += iM168205i;
            }
        }
        List<String> listUnmodifiableList = Collections.unmodifiableList(arrayList);
        C35645f0.m144275o(listUnmodifiableList, "unmodifiableList(result)");
        return listUnmodifiableList;
    }

    @InterfaceC38925j(name = "querySize")
    public final int querySize() {
        List<String> list = this.queryNamesAndValues;
        if (list != null) {
            return list.size() / 2;
        }
        return 0;
    }

    @NotNull
    public final String redact() {
        Builder builderNewBuilder = newBuilder("/...");
        C35645f0.m144273m(builderNewBuilder);
        return builderNewBuilder.username("").password("").build().toString();
    }

    @Nullable
    public final HttpUrl resolve(@NotNull String link) {
        C35645f0.m144276p(link, "link");
        Builder builderNewBuilder = newBuilder(link);
        if (builderNewBuilder != null) {
            return builderNewBuilder.build();
        }
        return null;
    }

    @InterfaceC38925j(name = "scheme")
    @NotNull
    public final String scheme() {
        return this.scheme;
    }

    @NotNull
    public String toString() {
        return this.url;
    }

    @Nullable
    public final String topPrivateDomain() {
        if (Util.canParseAsIpAddress(this.host)) {
            return null;
        }
        return PublicSuffixDatabase.Companion.get().getEffectiveTldPlusOne(this.host);
    }

    @InterfaceC38925j(name = "url")
    @NotNull
    public final URL url() {
        try {
            return new URL(this.url);
        } catch (MalformedURLException e11) {
            throw new RuntimeException(e11);
        }
    }

    @InterfaceC38925j(name = "username")
    @NotNull
    public final String username() {
        return this.username;
    }

    @InterfaceC38925j(name = C40592d.f148095f)
    @InterfaceC38930o
    @Nullable
    public static final HttpUrl get(@NotNull URL url) {
        return Companion.get(url);
    }

    @InterfaceC38925j(name = "-deprecated_encodedFragment")
    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @InterfaceC36765z0(expression = "encodedFragment", imports = {}))
    @Nullable
    /* renamed from: -deprecated_encodedFragment, reason: not valid java name */
    public final String m170575deprecated_encodedFragment() {
        return encodedFragment();
    }

    @InterfaceC38925j(name = "-deprecated_encodedPassword")
    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @InterfaceC36765z0(expression = "encodedPassword", imports = {}))
    @NotNull
    /* renamed from: -deprecated_encodedPassword, reason: not valid java name */
    public final String m170576deprecated_encodedPassword() {
        return encodedPassword();
    }

    @InterfaceC38925j(name = "-deprecated_encodedPath")
    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @InterfaceC36765z0(expression = "encodedPath", imports = {}))
    @NotNull
    /* renamed from: -deprecated_encodedPath, reason: not valid java name */
    public final String m170577deprecated_encodedPath() {
        return encodedPath();
    }

    @InterfaceC38925j(name = "-deprecated_encodedPathSegments")
    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @InterfaceC36765z0(expression = "encodedPathSegments", imports = {}))
    @NotNull
    /* renamed from: -deprecated_encodedPathSegments, reason: not valid java name */
    public final List<String> m170578deprecated_encodedPathSegments() {
        return encodedPathSegments();
    }

    @InterfaceC38925j(name = "-deprecated_encodedQuery")
    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @InterfaceC36765z0(expression = "encodedQuery", imports = {}))
    @Nullable
    /* renamed from: -deprecated_encodedQuery, reason: not valid java name */
    public final String m170579deprecated_encodedQuery() {
        return encodedQuery();
    }

    @InterfaceC38925j(name = "-deprecated_encodedUsername")
    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @InterfaceC36765z0(expression = "encodedUsername", imports = {}))
    @NotNull
    /* renamed from: -deprecated_encodedUsername, reason: not valid java name */
    public final String m170580deprecated_encodedUsername() {
        return encodedUsername();
    }

    @InterfaceC38925j(name = "-deprecated_pathSize")
    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @InterfaceC36765z0(expression = "pathSize", imports = {}))
    /* renamed from: -deprecated_pathSize, reason: not valid java name */
    public final int m170585deprecated_pathSize() {
        return pathSize();
    }

    @InterfaceC38925j(name = "-deprecated_query")
    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @InterfaceC36765z0(expression = SearchIntents.EXTRA_QUERY, imports = {}))
    @Nullable
    /* renamed from: -deprecated_query, reason: not valid java name */
    public final String m170587deprecated_query() {
        return query();
    }

    @InterfaceC38925j(name = "-deprecated_queryParameterNames")
    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @InterfaceC36765z0(expression = "queryParameterNames", imports = {}))
    @NotNull
    /* renamed from: -deprecated_queryParameterNames, reason: not valid java name */
    public final Set<String> m170588deprecated_queryParameterNames() {
        return queryParameterNames();
    }

    @InterfaceC38925j(name = "-deprecated_querySize")
    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @InterfaceC36765z0(expression = "querySize", imports = {}))
    /* renamed from: -deprecated_querySize, reason: not valid java name */
    public final int m170589deprecated_querySize() {
        return querySize();
    }

    @InterfaceC38925j(name = "-deprecated_uri")
    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "moved to toUri()", replaceWith = @InterfaceC36765z0(expression = "toUri()", imports = {}))
    @NotNull
    /* renamed from: -deprecated_uri, reason: not valid java name */
    public final URI m170591deprecated_uri() {
        return uri();
    }

    @InterfaceC38925j(name = "-deprecated_url")
    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "moved to toUrl()", replaceWith = @InterfaceC36765z0(expression = "toUrl()", imports = {}))
    @NotNull
    /* renamed from: -deprecated_url, reason: not valid java name */
    public final URL m170592deprecated_url() {
        return url();
    }

    @InterfaceC38925j(name = "uri")
    @NotNull
    public final URI uri() {
        String string = newBuilder().reencodeForUri$okhttp().toString();
        try {
            return new URI(string);
        } catch (URISyntaxException e11) {
            try {
                URI uriCreate = URI.create(new Regex("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]").replace(string, ""));
                C35645f0.m144275o(uriCreate, "{\n      // Unlikely edge…Unexpected!\n      }\n    }");
                return uriCreate;
            } catch (Exception unused) {
                throw new RuntimeException(e11);
            }
        }
    }

    @Nullable
    public final Builder newBuilder(@NotNull String link) {
        C35645f0.m144276p(link, "link");
        try {
            return new Builder().parse$okhttp(this, link);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }
}
