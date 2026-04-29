package okhttp3;

import j50.C35072o;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.DeprecationLevel;
import kotlin.InterfaceC35700o;
import kotlin.InterfaceC36765z0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.text.C36670g0;
import kotlin.text.C36700v0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38925j;
import p50.InterfaceC38926k;
import p50.InterfaceC38930o;
import uz.C40592d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class MediaType {

    @NotNull
    private static final String QUOTED = "\"([^\"]*)\"";

    @NotNull
    private static final String TOKEN = "([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)";

    @NotNull
    private final String mediaType;

    @NotNull
    private final String[] parameterNamesAndValues;

    @NotNull
    private final String subtype;

    @NotNull
    private final String type;

    @NotNull
    public static final Companion Companion = new Companion(null);
    private static final Pattern TYPE_SUBTYPE = Pattern.compile("([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)/([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)");
    private static final Pattern PARAMETER = Pattern.compile(";\\s*(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)=(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)|\"([^\"]*)\"))?");

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nMediaType.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MediaType.kt\nokhttp3/MediaType$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,181:1\n1#2:182\n37#3,2:183\n*S KotlinDebug\n*F\n+ 1 MediaType.kt\nokhttp3/MediaType$Companion\n*L\n148#1:183,2\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @InterfaceC38925j(name = "-deprecated_get")
        @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "moved to extension function", replaceWith = @InterfaceC36765z0(expression = "mediaType.toMediaType()", imports = {"okhttp3.MediaType.Companion.toMediaType"}))
        @NotNull
        /* renamed from: -deprecated_get, reason: not valid java name */
        public final MediaType m170600deprecated_get(@NotNull String mediaType) {
            C35645f0.m144276p(mediaType, "mediaType");
            return get(mediaType);
        }

        @InterfaceC38925j(name = "-deprecated_parse")
        @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "moved to extension function", replaceWith = @InterfaceC36765z0(expression = "mediaType.toMediaTypeOrNull()", imports = {"okhttp3.MediaType.Companion.toMediaTypeOrNull"}))
        @Nullable
        /* renamed from: -deprecated_parse, reason: not valid java name */
        public final MediaType m170601deprecated_parse(@NotNull String mediaType) {
            C35645f0.m144276p(mediaType, "mediaType");
            return parse(mediaType);
        }

        @InterfaceC38925j(name = C40592d.f148095f)
        @InterfaceC38930o
        @NotNull
        public final MediaType get(@NotNull String str) {
            C35645f0.m144276p(str, "<this>");
            Matcher matcher = MediaType.TYPE_SUBTYPE.matcher(str);
            if (!matcher.lookingAt()) {
                throw new IllegalArgumentException(("No subtype found for: \"" + str + C36700v0.f136558b).toString());
            }
            String strGroup = matcher.group(1);
            C35645f0.m144275o(strGroup, "typeSubtype.group(1)");
            Locale US = Locale.US;
            C35645f0.m144275o(US, "US");
            String lowerCase = strGroup.toLowerCase(US);
            C35645f0.m144275o(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            String strGroup2 = matcher.group(2);
            C35645f0.m144275o(strGroup2, "typeSubtype.group(2)");
            C35645f0.m144275o(US, "US");
            String lowerCase2 = strGroup2.toLowerCase(US);
            C35645f0.m144275o(lowerCase2, "this as java.lang.String).toLowerCase(locale)");
            ArrayList arrayList = new ArrayList();
            Matcher matcher2 = MediaType.PARAMETER.matcher(str);
            int iEnd = matcher.end();
            while (iEnd < str.length()) {
                matcher2.region(iEnd, str.length());
                if (!matcher2.lookingAt()) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("Parameter is not formatted correctly: \"");
                    String strSubstring = str.substring(iEnd);
                    C35645f0.m144275o(strSubstring, "this as java.lang.String).substring(startIndex)");
                    sb2.append(strSubstring);
                    sb2.append("\" for: \"");
                    sb2.append(str);
                    sb2.append(C36700v0.f136558b);
                    throw new IllegalArgumentException(sb2.toString().toString());
                }
                String strGroup3 = matcher2.group(1);
                if (strGroup3 == null) {
                    iEnd = matcher2.end();
                } else {
                    String strGroup4 = matcher2.group(2);
                    if (strGroup4 == null) {
                        strGroup4 = matcher2.group(3);
                    } else if (C36670g0.m149884J2(strGroup4, "'", false, 2, null) && C36670g0.m149919b2(strGroup4, "'", false, 2, null) && strGroup4.length() > 2) {
                        strGroup4 = strGroup4.substring(1, strGroup4.length() - 1);
                        C35645f0.m144275o(strGroup4, "this as java.lang.String…ing(startIndex, endIndex)");
                    }
                    arrayList.add(strGroup3);
                    arrayList.add(strGroup4);
                    iEnd = matcher2.end();
                }
            }
            return new MediaType(str, lowerCase, lowerCase2, (String[]) arrayList.toArray(new String[0]), null);
        }

        @InterfaceC38925j(name = "parse")
        @InterfaceC38930o
        @Nullable
        public final MediaType parse(@NotNull String str) {
            C35645f0.m144276p(str, "<this>");
            try {
                return get(str);
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }
    }

    public /* synthetic */ MediaType(String str, String str2, String str3, String[] strArr, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, strArr);
    }

    @InterfaceC38926k
    @Nullable
    public final Charset charset() {
        return charset$default(this, null, 1, null);
    }

    private MediaType(String str, String str2, String str3, String[] strArr) {
        this.mediaType = str;
        this.type = str2;
        this.subtype = str3;
        this.parameterNamesAndValues = strArr;
    }

    public static /* synthetic */ Charset charset$default(MediaType mediaType, Charset charset, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            charset = null;
        }
        return mediaType.charset(charset);
    }

    @InterfaceC38925j(name = C40592d.f148095f)
    @InterfaceC38930o
    @NotNull
    public static final MediaType get(@NotNull String str) {
        return Companion.get(str);
    }

    @InterfaceC38925j(name = "parse")
    @InterfaceC38930o
    @Nullable
    public static final MediaType parse(@NotNull String str) {
        return Companion.parse(str);
    }

    @InterfaceC38925j(name = "-deprecated_subtype")
    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @InterfaceC36765z0(expression = "subtype", imports = {}))
    @NotNull
    /* renamed from: -deprecated_subtype, reason: not valid java name */
    public final String m170598deprecated_subtype() {
        return this.subtype;
    }

    @InterfaceC38925j(name = "-deprecated_type")
    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @InterfaceC36765z0(expression = "type", imports = {}))
    @NotNull
    /* renamed from: -deprecated_type, reason: not valid java name */
    public final String m170599deprecated_type() {
        return this.type;
    }

    @InterfaceC38926k
    @Nullable
    public final Charset charset(@Nullable Charset charset) {
        String strParameter = parameter("charset");
        if (strParameter == null) {
            return charset;
        }
        try {
            return Charset.forName(strParameter);
        } catch (IllegalArgumentException unused) {
            return charset;
        }
    }

    public boolean equals(@Nullable Object obj) {
        return (obj instanceof MediaType) && C35645f0.m144267g(((MediaType) obj).mediaType, this.mediaType);
    }

    public int hashCode() {
        return this.mediaType.hashCode();
    }

    @Nullable
    public final String parameter(@NotNull String name) {
        C35645f0.m144276p(name, "name");
        int i11 = 0;
        int iM139118c = C35072o.m139118c(0, this.parameterNamesAndValues.length - 1, 2);
        if (iM139118c < 0) {
            return null;
        }
        while (!C36670g0.m149920c2(this.parameterNamesAndValues[i11], name, true)) {
            if (i11 == iM139118c) {
                return null;
            }
            i11 += 2;
        }
        return this.parameterNamesAndValues[i11 + 1];
    }

    @InterfaceC38925j(name = "subtype")
    @NotNull
    public final String subtype() {
        return this.subtype;
    }

    @NotNull
    public String toString() {
        return this.mediaType;
    }

    @InterfaceC38925j(name = "type")
    @NotNull
    public final String type() {
        return this.type;
    }
}
