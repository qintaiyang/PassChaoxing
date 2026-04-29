package okhttp3;

import com.meizu.cloud.pushsdk.constants.PushConstants;
import java.util.concurrent.TimeUnit;
import kotlin.DeprecationLevel;
import kotlin.InterfaceC35700o;
import kotlin.InterfaceC36765z0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.text.C36670g0;
import kotlin.text.C36680l0;
import kotlin.text.C36700v0;
import okhttp3.internal.Util;
import org.apache.commons.httpclient.cookie.Cookie2;
import org.apache.http.HttpHeaders;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38922g;
import p50.InterfaceC38925j;
import p50.InterfaceC38930o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class CacheControl {

    @Nullable
    private String headerValue;
    private final boolean immutable;
    private final boolean isPrivate;
    private final boolean isPublic;
    private final int maxAgeSeconds;
    private final int maxStaleSeconds;
    private final int minFreshSeconds;
    private final boolean mustRevalidate;
    private final boolean noCache;
    private final boolean noStore;
    private final boolean noTransform;
    private final boolean onlyIfCached;
    private final int sMaxAgeSeconds;

    @NotNull
    public static final Companion Companion = new Companion(null);

    @InterfaceC38922g
    @NotNull
    public static final CacheControl FORCE_NETWORK = new Builder().noCache().build();

    @InterfaceC38922g
    @NotNull
    public static final CacheControl FORCE_CACHE = new Builder().onlyIfCached().maxStale(Integer.MAX_VALUE, TimeUnit.SECONDS).build();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nCacheControl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CacheControl.kt\nokhttp3/CacheControl$Builder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,416:1\n1#2:417\n*E\n"})
    public static final class Builder {
        private boolean immutable;
        private int maxAgeSeconds = -1;
        private int maxStaleSeconds = -1;
        private int minFreshSeconds = -1;
        private boolean noCache;
        private boolean noStore;
        private boolean noTransform;
        private boolean onlyIfCached;

        @NotNull
        public final Builder immutable() {
            this.immutable = true;
            return this;
        }

        @NotNull
        public final Builder noCache() {
            this.noCache = true;
            return this;
        }

        @NotNull
        public final Builder noStore() {
            this.noStore = true;
            return this;
        }

        @NotNull
        public final Builder noTransform() {
            this.noTransform = true;
            return this;
        }

        @NotNull
        public final Builder onlyIfCached() {
            this.onlyIfCached = true;
            return this;
        }

        @NotNull
        public final CacheControl build() {
            return new CacheControl(this.noCache, this.noStore, this.maxAgeSeconds, -1, false, false, false, this.maxStaleSeconds, this.minFreshSeconds, this.onlyIfCached, this.noTransform, this.immutable, null, null);
        }

        @NotNull
        public final Builder maxAge(int i11, @NotNull TimeUnit timeUnit) {
            C35645f0.m144276p(timeUnit, "timeUnit");
            if (i11 >= 0) {
                this.maxAgeSeconds = clampToInt(timeUnit.toSeconds(i11));
                return this;
            }
            throw new IllegalArgumentException(("maxAge < 0: " + i11).toString());
        }

        @NotNull
        public final Builder maxStale(int i11, @NotNull TimeUnit timeUnit) {
            C35645f0.m144276p(timeUnit, "timeUnit");
            if (i11 >= 0) {
                this.maxStaleSeconds = clampToInt(timeUnit.toSeconds(i11));
                return this;
            }
            throw new IllegalArgumentException(("maxStale < 0: " + i11).toString());
        }

        @NotNull
        public final Builder minFresh(int i11, @NotNull TimeUnit timeUnit) {
            C35645f0.m144276p(timeUnit, "timeUnit");
            if (i11 >= 0) {
                this.minFreshSeconds = clampToInt(timeUnit.toSeconds(i11));
                return this;
            }
            throw new IllegalArgumentException(("minFresh < 0: " + i11).toString());
        }

        private final int clampToInt(long j11) {
            if (j11 > 2147483647L) {
                return Integer.MAX_VALUE;
            }
            return (int) j11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public static /* synthetic */ int indexOfElement$default(Companion companion, String str, String str2, int i11, int i12, Object obj) {
            if ((i12 & 2) != 0) {
                i11 = 0;
            }
            return companion.indexOfElement(str, str2, i11);
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x004e  */
        /* JADX WARN: Removed duplicated region for block: B:76:0x00ec A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:78:0x00e2 A[SYNTHETIC] */
        @InterfaceC38930o
        @NotNull
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final CacheControl parse(@NotNull Headers headers) {
            int i11;
            int i12;
            String str;
            int iIndexOfElement;
            String string;
            Headers headers2 = headers;
            C35645f0.m144276p(headers2, "headers");
            int size = headers2.size();
            boolean z11 = true;
            int i13 = 0;
            boolean z12 = true;
            String str2 = null;
            boolean z13 = false;
            boolean z14 = false;
            int nonNegativeInt = -1;
            int nonNegativeInt2 = -1;
            boolean z15 = false;
            boolean z16 = false;
            boolean z17 = false;
            int nonNegativeInt3 = -1;
            int nonNegativeInt4 = -1;
            boolean z18 = false;
            boolean z19 = false;
            boolean z21 = false;
            while (i13 < size) {
                String strName = headers2.name(i13);
                String strValue = headers2.value(i13);
                if (C36670g0.m149920c2(strName, "Cache-Control", z11)) {
                    if (str2 == null) {
                        str2 = strValue;
                    }
                    i11 = 0;
                    while (i11 < strValue.length()) {
                        int iIndexOfElement2 = indexOfElement(strValue, "=,;", i11);
                        String strSubstring = strValue.substring(i11, iIndexOfElement2);
                        C35645f0.m144275o(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                        String string2 = C36680l0.m150164b6(strSubstring).toString();
                        if (iIndexOfElement2 != strValue.length()) {
                            i12 = size;
                            if (strValue.charAt(iIndexOfElement2) != ',' && strValue.charAt(iIndexOfElement2) != ';') {
                                int iIndexOfNonWhitespace = Util.indexOfNonWhitespace(strValue, iIndexOfElement2 + 1);
                                if (iIndexOfNonWhitespace >= strValue.length() || strValue.charAt(iIndexOfNonWhitespace) != '\"') {
                                    str = strValue;
                                    iIndexOfElement = indexOfElement(str, ",;", iIndexOfNonWhitespace);
                                    String strSubstring2 = str.substring(iIndexOfNonWhitespace, iIndexOfElement);
                                    C35645f0.m144275o(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
                                    string = C36680l0.m150164b6(strSubstring2).toString();
                                } else {
                                    int i14 = iIndexOfNonWhitespace + 1;
                                    String str3 = strValue;
                                    int iM150104I3 = C36680l0.m150104I3(str3, C36700v0.f136558b, i14, false, 4, null);
                                    str = str3;
                                    String strSubstring3 = str.substring(i14, iM150104I3);
                                    C35645f0.m144275o(strSubstring3, "this as java.lang.String…ing(startIndex, endIndex)");
                                    iIndexOfElement = iM150104I3 + 1;
                                    string = strSubstring3;
                                }
                            }
                            if (!C36670g0.m149920c2("no-cache", string2, true)) {
                                strValue = str;
                                i11 = iIndexOfElement;
                                size = i12;
                                z13 = true;
                            } else if (C36670g0.m149920c2("no-store", string2, true)) {
                                strValue = str;
                                i11 = iIndexOfElement;
                                size = i12;
                                z14 = true;
                            } else {
                                if (C36670g0.m149920c2(Cookie2.MAXAGE, string2, true)) {
                                    nonNegativeInt = Util.toNonNegativeInt(string, -1);
                                } else if (C36670g0.m149920c2("s-maxage", string2, true)) {
                                    nonNegativeInt2 = Util.toNonNegativeInt(string, -1);
                                } else if (C36670g0.m149920c2(PushConstants.MZ_PUSH_MESSAGE_METHOD_ACTION_PRIVATE, string2, true)) {
                                    strValue = str;
                                    i11 = iIndexOfElement;
                                    size = i12;
                                    z15 = true;
                                } else if (C36670g0.m149920c2("public", string2, true)) {
                                    strValue = str;
                                    i11 = iIndexOfElement;
                                    size = i12;
                                    z16 = true;
                                } else if (C36670g0.m149920c2("must-revalidate", string2, true)) {
                                    strValue = str;
                                    i11 = iIndexOfElement;
                                    size = i12;
                                    z17 = true;
                                } else if (C36670g0.m149920c2("max-stale", string2, true)) {
                                    nonNegativeInt3 = Util.toNonNegativeInt(string, Integer.MAX_VALUE);
                                } else if (C36670g0.m149920c2("min-fresh", string2, true)) {
                                    nonNegativeInt4 = Util.toNonNegativeInt(string, -1);
                                } else if (C36670g0.m149920c2("only-if-cached", string2, true)) {
                                    strValue = str;
                                    i11 = iIndexOfElement;
                                    size = i12;
                                    z18 = true;
                                } else if (C36670g0.m149920c2("no-transform", string2, true)) {
                                    strValue = str;
                                    i11 = iIndexOfElement;
                                    size = i12;
                                    z19 = true;
                                } else if (C36670g0.m149920c2("immutable", string2, true)) {
                                    strValue = str;
                                    i11 = iIndexOfElement;
                                    size = i12;
                                    z21 = true;
                                }
                                strValue = str;
                                i11 = iIndexOfElement;
                                size = i12;
                            }
                        } else {
                            i12 = size;
                        }
                        str = strValue;
                        iIndexOfElement = iIndexOfElement2 + 1;
                        string = null;
                        if (!C36670g0.m149920c2("no-cache", string2, true)) {
                        }
                    }
                    i13++;
                    headers2 = headers;
                    size = size;
                    z11 = true;
                } else if (!C36670g0.m149920c2(strName, HttpHeaders.PRAGMA, z11)) {
                    i13++;
                    headers2 = headers;
                    size = size;
                    z11 = true;
                }
                z12 = false;
                i11 = 0;
                while (i11 < strValue.length()) {
                }
                i13++;
                headers2 = headers;
                size = size;
                z11 = true;
            }
            return new CacheControl(z13, z14, nonNegativeInt, nonNegativeInt2, z15, z16, z17, nonNegativeInt3, nonNegativeInt4, z18, z19, z21, !z12 ? null : str2, null);
        }

        private final int indexOfElement(String str, String str2, int i11) {
            int length = str.length();
            while (i11 < length) {
                if (C36680l0.m150205m3(str2, str.charAt(i11), false, 2, null)) {
                    return i11;
                }
                i11++;
            }
            return str.length();
        }
    }

    public /* synthetic */ CacheControl(boolean z11, boolean z12, int i11, int i12, boolean z13, boolean z14, boolean z15, int i13, int i14, boolean z16, boolean z17, boolean z18, String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(z11, z12, i11, i12, z13, z14, z15, i13, i14, z16, z17, z18, str);
    }

    private CacheControl(boolean z11, boolean z12, int i11, int i12, boolean z13, boolean z14, boolean z15, int i13, int i14, boolean z16, boolean z17, boolean z18, String str) {
        this.noCache = z11;
        this.noStore = z12;
        this.maxAgeSeconds = i11;
        this.sMaxAgeSeconds = i12;
        this.isPrivate = z13;
        this.isPublic = z14;
        this.mustRevalidate = z15;
        this.maxStaleSeconds = i13;
        this.minFreshSeconds = i14;
        this.onlyIfCached = z16;
        this.noTransform = z17;
        this.immutable = z18;
        this.headerValue = str;
    }

    @InterfaceC38930o
    @NotNull
    public static final CacheControl parse(@NotNull Headers headers) {
        return Companion.parse(headers);
    }

    @InterfaceC38925j(name = "-deprecated_immutable")
    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @InterfaceC36765z0(expression = "immutable", imports = {}))
    /* renamed from: -deprecated_immutable, reason: not valid java name */
    public final boolean m170536deprecated_immutable() {
        return this.immutable;
    }

    @InterfaceC38925j(name = "-deprecated_maxAgeSeconds")
    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @InterfaceC36765z0(expression = "maxAgeSeconds", imports = {}))
    /* renamed from: -deprecated_maxAgeSeconds, reason: not valid java name */
    public final int m170537deprecated_maxAgeSeconds() {
        return this.maxAgeSeconds;
    }

    @InterfaceC38925j(name = "-deprecated_maxStaleSeconds")
    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @InterfaceC36765z0(expression = "maxStaleSeconds", imports = {}))
    /* renamed from: -deprecated_maxStaleSeconds, reason: not valid java name */
    public final int m170538deprecated_maxStaleSeconds() {
        return this.maxStaleSeconds;
    }

    @InterfaceC38925j(name = "-deprecated_minFreshSeconds")
    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @InterfaceC36765z0(expression = "minFreshSeconds", imports = {}))
    /* renamed from: -deprecated_minFreshSeconds, reason: not valid java name */
    public final int m170539deprecated_minFreshSeconds() {
        return this.minFreshSeconds;
    }

    @InterfaceC38925j(name = "-deprecated_mustRevalidate")
    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @InterfaceC36765z0(expression = "mustRevalidate", imports = {}))
    /* renamed from: -deprecated_mustRevalidate, reason: not valid java name */
    public final boolean m170540deprecated_mustRevalidate() {
        return this.mustRevalidate;
    }

    @InterfaceC38925j(name = "-deprecated_noCache")
    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @InterfaceC36765z0(expression = "noCache", imports = {}))
    /* renamed from: -deprecated_noCache, reason: not valid java name */
    public final boolean m170541deprecated_noCache() {
        return this.noCache;
    }

    @InterfaceC38925j(name = "-deprecated_noStore")
    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @InterfaceC36765z0(expression = "noStore", imports = {}))
    /* renamed from: -deprecated_noStore, reason: not valid java name */
    public final boolean m170542deprecated_noStore() {
        return this.noStore;
    }

    @InterfaceC38925j(name = "-deprecated_noTransform")
    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @InterfaceC36765z0(expression = "noTransform", imports = {}))
    /* renamed from: -deprecated_noTransform, reason: not valid java name */
    public final boolean m170543deprecated_noTransform() {
        return this.noTransform;
    }

    @InterfaceC38925j(name = "-deprecated_onlyIfCached")
    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @InterfaceC36765z0(expression = "onlyIfCached", imports = {}))
    /* renamed from: -deprecated_onlyIfCached, reason: not valid java name */
    public final boolean m170544deprecated_onlyIfCached() {
        return this.onlyIfCached;
    }

    @InterfaceC38925j(name = "-deprecated_sMaxAgeSeconds")
    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @InterfaceC36765z0(expression = "sMaxAgeSeconds", imports = {}))
    /* renamed from: -deprecated_sMaxAgeSeconds, reason: not valid java name */
    public final int m170545deprecated_sMaxAgeSeconds() {
        return this.sMaxAgeSeconds;
    }

    @InterfaceC38925j(name = "immutable")
    public final boolean immutable() {
        return this.immutable;
    }

    public final boolean isPrivate() {
        return this.isPrivate;
    }

    public final boolean isPublic() {
        return this.isPublic;
    }

    @InterfaceC38925j(name = "maxAgeSeconds")
    public final int maxAgeSeconds() {
        return this.maxAgeSeconds;
    }

    @InterfaceC38925j(name = "maxStaleSeconds")
    public final int maxStaleSeconds() {
        return this.maxStaleSeconds;
    }

    @InterfaceC38925j(name = "minFreshSeconds")
    public final int minFreshSeconds() {
        return this.minFreshSeconds;
    }

    @InterfaceC38925j(name = "mustRevalidate")
    public final boolean mustRevalidate() {
        return this.mustRevalidate;
    }

    @InterfaceC38925j(name = "noCache")
    public final boolean noCache() {
        return this.noCache;
    }

    @InterfaceC38925j(name = "noStore")
    public final boolean noStore() {
        return this.noStore;
    }

    @InterfaceC38925j(name = "noTransform")
    public final boolean noTransform() {
        return this.noTransform;
    }

    @InterfaceC38925j(name = "onlyIfCached")
    public final boolean onlyIfCached() {
        return this.onlyIfCached;
    }

    @InterfaceC38925j(name = "sMaxAgeSeconds")
    public final int sMaxAgeSeconds() {
        return this.sMaxAgeSeconds;
    }

    @NotNull
    public String toString() {
        String str = this.headerValue;
        if (str != null) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.noCache) {
            sb2.append("no-cache, ");
        }
        if (this.noStore) {
            sb2.append("no-store, ");
        }
        if (this.maxAgeSeconds != -1) {
            sb2.append("max-age=");
            sb2.append(this.maxAgeSeconds);
            sb2.append(", ");
        }
        if (this.sMaxAgeSeconds != -1) {
            sb2.append("s-maxage=");
            sb2.append(this.sMaxAgeSeconds);
            sb2.append(", ");
        }
        if (this.isPrivate) {
            sb2.append("private, ");
        }
        if (this.isPublic) {
            sb2.append("public, ");
        }
        if (this.mustRevalidate) {
            sb2.append("must-revalidate, ");
        }
        if (this.maxStaleSeconds != -1) {
            sb2.append("max-stale=");
            sb2.append(this.maxStaleSeconds);
            sb2.append(", ");
        }
        if (this.minFreshSeconds != -1) {
            sb2.append("min-fresh=");
            sb2.append(this.minFreshSeconds);
            sb2.append(", ");
        }
        if (this.onlyIfCached) {
            sb2.append("only-if-cached, ");
        }
        if (this.noTransform) {
            sb2.append("no-transform, ");
        }
        if (this.immutable) {
            sb2.append("immutable, ");
        }
        if (sb2.length() == 0) {
            return "";
        }
        sb2.delete(sb2.length() - 2, sb2.length());
        String string = sb2.toString();
        C35645f0.m144275o(string, "StringBuilder().apply(builderAction).toString()");
        this.headerValue = string;
        return string;
    }
}
