package okhttp3;

import com.baidu.platform.comapi.map.MapBundleKey;
import j50.C35072o;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import kotlin.C35632j1;
import kotlin.DeprecationLevel;
import kotlin.InterfaceC35700o;
import kotlin.InterfaceC36765z0;
import kotlin.Pair;
import kotlin.collections.C35381h0;
import kotlin.collections.C35396m0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.C35648h;
import kotlin.jvm.internal.C35677v0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.text.C36670g0;
import kotlin.text.C36680l0;
import okhttp3.internal.Util;
import okhttp3.internal.http.DatesKt;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38925j;
import p50.InterfaceC38930o;
import r50.InterfaceC39452a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class Headers implements Iterable<Pair<? extends String, ? extends String>>, InterfaceC39452a {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    private final String[] namesAndValues;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nHeaders.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Headers.kt\nokhttp3/Headers$Builder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,458:1\n1#2:459\n37#3,2:460\n*S KotlinDebug\n*F\n+ 1 Headers.kt\nokhttp3/Headers$Builder\n*L\n359#1:460,2\n*E\n"})
    public static final class Builder {

        @NotNull
        private final List<String> namesAndValues = new ArrayList(20);

        @NotNull
        public final Builder add(@NotNull String line) {
            C35645f0.m144276p(line, "line");
            int iM150104I3 = C36680l0.m150104I3(line, ':', 0, false, 6, null);
            if (iM150104I3 == -1) {
                throw new IllegalArgumentException(("Unexpected header: " + line).toString());
            }
            String strSubstring = line.substring(0, iM150104I3);
            C35645f0.m144275o(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            String string = C36680l0.m150164b6(strSubstring).toString();
            String strSubstring2 = line.substring(iM150104I3 + 1);
            C35645f0.m144275o(strSubstring2, "this as java.lang.String).substring(startIndex)");
            add(string, strSubstring2);
            return this;
        }

        @NotNull
        public final Builder addLenient$okhttp(@NotNull String line) {
            C35645f0.m144276p(line, "line");
            int iM150104I3 = C36680l0.m150104I3(line, ':', 1, false, 4, null);
            if (iM150104I3 != -1) {
                String strSubstring = line.substring(0, iM150104I3);
                C35645f0.m144275o(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                String strSubstring2 = line.substring(iM150104I3 + 1);
                C35645f0.m144275o(strSubstring2, "this as java.lang.String).substring(startIndex)");
                addLenient$okhttp(strSubstring, strSubstring2);
                return this;
            }
            if (line.charAt(0) != ':') {
                addLenient$okhttp("", line);
                return this;
            }
            String strSubstring3 = line.substring(1);
            C35645f0.m144275o(strSubstring3, "this as java.lang.String).substring(startIndex)");
            addLenient$okhttp("", strSubstring3);
            return this;
        }

        @NotNull
        public final Builder set(@NotNull String name, @NotNull Date value) {
            C35645f0.m144276p(name, "name");
            C35645f0.m144276p(value, "value");
            set(name, DatesKt.toHttpDateString(value));
            return this;
        }

        @NotNull
        public final Builder addAll(@NotNull Headers headers) {
            C35645f0.m144276p(headers, "headers");
            int size = headers.size();
            for (int i11 = 0; i11 < size; i11++) {
                addLenient$okhttp(headers.name(i11), headers.value(i11));
            }
            return this;
        }

        @NotNull
        public final Builder addUnsafeNonAscii(@NotNull String name, @NotNull String value) {
            C35645f0.m144276p(name, "name");
            C35645f0.m144276p(value, "value");
            Headers.Companion.checkName(name);
            addLenient$okhttp(name, value);
            return this;
        }

        @NotNull
        public final Headers build() {
            return new Headers((String[]) this.namesAndValues.toArray(new String[0]), null);
        }

        @Nullable
        public final String get(@NotNull String name) {
            C35645f0.m144276p(name, "name");
            int size = this.namesAndValues.size() - 2;
            int iM139118c = C35072o.m139118c(size, 0, -2);
            if (iM139118c > size) {
                return null;
            }
            while (!C36670g0.m149920c2(name, this.namesAndValues.get(size), true)) {
                if (size == iM139118c) {
                    return null;
                }
                size -= 2;
            }
            return this.namesAndValues.get(size + 1);
        }

        @NotNull
        public final List<String> getNamesAndValues$okhttp() {
            return this.namesAndValues;
        }

        @NotNull
        public final Builder removeAll(@NotNull String name) {
            C35645f0.m144276p(name, "name");
            int i11 = 0;
            while (i11 < this.namesAndValues.size()) {
                if (C36670g0.m149920c2(name, this.namesAndValues.get(i11), true)) {
                    this.namesAndValues.remove(i11);
                    this.namesAndValues.remove(i11);
                    i11 -= 2;
                }
                i11 += 2;
            }
            return this;
        }

        @IgnoreJRERequirement
        @NotNull
        public final Builder set(@NotNull String name, @NotNull Instant value) {
            C35645f0.m144276p(name, "name");
            C35645f0.m144276p(value, "value");
            return set(name, new Date(value.toEpochMilli()));
        }

        @NotNull
        public final Builder set(@NotNull String name, @NotNull String value) {
            C35645f0.m144276p(name, "name");
            C35645f0.m144276p(value, "value");
            Companion companion = Headers.Companion;
            companion.checkName(name);
            companion.checkValue(value, name);
            removeAll(name);
            addLenient$okhttp(name, value);
            return this;
        }

        @NotNull
        public final Builder add(@NotNull String name, @NotNull String value) {
            C35645f0.m144276p(name, "name");
            C35645f0.m144276p(value, "value");
            Companion companion = Headers.Companion;
            companion.checkName(name);
            companion.checkValue(value, name);
            addLenient$okhttp(name, value);
            return this;
        }

        @NotNull
        public final Builder add(@NotNull String name, @NotNull Date value) {
            C35645f0.m144276p(name, "name");
            C35645f0.m144276p(value, "value");
            add(name, DatesKt.toHttpDateString(value));
            return this;
        }

        @NotNull
        public final Builder addLenient$okhttp(@NotNull String name, @NotNull String value) {
            C35645f0.m144276p(name, "name");
            C35645f0.m144276p(value, "value");
            this.namesAndValues.add(name);
            this.namesAndValues.add(C36680l0.m150164b6(value).toString());
            return this;
        }

        @IgnoreJRERequirement
        @NotNull
        public final Builder add(@NotNull String name, @NotNull Instant value) {
            C35645f0.m144276p(name, "name");
            C35645f0.m144276p(value, "value");
            add(name, new Date(value.toEpochMilli()));
            return this;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nHeaders.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Headers.kt\nokhttp3/Headers$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,458:1\n1#2:459\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String get(String[] strArr, String str) {
            int length = strArr.length - 2;
            int iM139118c = C35072o.m139118c(length, 0, -2);
            if (iM139118c > length) {
                return null;
            }
            while (!C36670g0.m149920c2(str, strArr[length], true)) {
                if (length == iM139118c) {
                    return null;
                }
                length -= 2;
            }
            return strArr[length + 1];
        }

        @InterfaceC38925j(name = "-deprecated_of")
        @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "function name changed", replaceWith = @InterfaceC36765z0(expression = "headersOf(*namesAndValues)", imports = {}))
        @NotNull
        /* renamed from: -deprecated_of, reason: not valid java name */
        public final Headers m170574deprecated_of(@NotNull String... namesAndValues) {
            C35645f0.m144276p(namesAndValues, "namesAndValues");
            return m157127of((String[]) Arrays.copyOf(namesAndValues, namesAndValues.length));
        }

        @InterfaceC38925j(name = MapBundleKey.MapObjKey.OBJ_OFFSET)
        @InterfaceC38930o
        @NotNull
        /* renamed from: of */
        public final Headers m157127of(@NotNull String... namesAndValues) {
            C35645f0.m144276p(namesAndValues, "namesAndValues");
            if (namesAndValues.length % 2 != 0) {
                throw new IllegalArgumentException("Expected alternating header names and values");
            }
            String[] strArr = (String[]) namesAndValues.clone();
            int length = strArr.length;
            int i11 = 0;
            for (int i12 = 0; i12 < length; i12++) {
                String str = strArr[i12];
                if (str == null) {
                    throw new IllegalArgumentException("Headers cannot be null");
                }
                strArr[i12] = C36680l0.m150164b6(str).toString();
            }
            int iM139118c = C35072o.m139118c(0, strArr.length - 1, 2);
            if (iM139118c >= 0) {
                while (true) {
                    String str2 = strArr[i11];
                    String str3 = strArr[i11 + 1];
                    checkName(str2);
                    checkValue(str3, str2);
                    if (i11 == iM139118c) {
                        break;
                    }
                    i11 += 2;
                }
            }
            return new Headers(strArr, null);
        }

        private Companion() {
        }

        @InterfaceC38925j(name = "-deprecated_of")
        @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "function moved to extension", replaceWith = @InterfaceC36765z0(expression = "headers.toHeaders()", imports = {}))
        @NotNull
        /* renamed from: -deprecated_of, reason: not valid java name */
        public final Headers m170573deprecated_of(@NotNull Map<String, String> headers) {
            C35645f0.m144276p(headers, "headers");
            return m157126of(headers);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void checkName(String str) {
            if (str.length() > 0) {
                int length = str.length();
                for (int i11 = 0; i11 < length; i11++) {
                    char cCharAt = str.charAt(i11);
                    if ('!' > cCharAt || cCharAt >= 127) {
                        throw new IllegalArgumentException(Util.format("Unexpected char %#04x at %d in header name: %s", Integer.valueOf(cCharAt), Integer.valueOf(i11), str).toString());
                    }
                }
                return;
            }
            throw new IllegalArgumentException("name is empty");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void checkValue(String str, String str2) {
            String str3;
            int length = str.length();
            for (int i11 = 0; i11 < length; i11++) {
                char cCharAt = str.charAt(i11);
                if (cCharAt != '\t' && (' ' > cCharAt || cCharAt >= 127)) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(Util.format("Unexpected char %#04x at %d in %s value", Integer.valueOf(cCharAt), Integer.valueOf(i11), str2));
                    if (Util.isSensitiveHeader(str2)) {
                        str3 = "";
                    } else {
                        str3 = ": " + str;
                    }
                    sb2.append(str3);
                    throw new IllegalArgumentException(sb2.toString().toString());
                }
            }
        }

        @InterfaceC38925j(name = MapBundleKey.MapObjKey.OBJ_OFFSET)
        @InterfaceC38930o
        @NotNull
        /* renamed from: of */
        public final Headers m157126of(@NotNull Map<String, String> map) {
            C35645f0.m144276p(map, "<this>");
            String[] strArr = new String[map.size() * 2];
            int i11 = 0;
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                String string = C36680l0.m150164b6(key).toString();
                String string2 = C36680l0.m150164b6(value).toString();
                checkName(string);
                checkValue(string2, string);
                strArr[i11] = string;
                strArr[i11 + 1] = string2;
                i11 += 2;
            }
            return new Headers(strArr, null);
        }
    }

    public /* synthetic */ Headers(String[] strArr, DefaultConstructorMarker defaultConstructorMarker) {
        this(strArr);
    }

    @InterfaceC38925j(name = MapBundleKey.MapObjKey.OBJ_OFFSET)
    @InterfaceC38930o
    @NotNull
    /* renamed from: of */
    public static final Headers m157124of(@NotNull Map<String, String> map) {
        return Companion.m157126of(map);
    }

    private Headers(String[] strArr) {
        this.namesAndValues = strArr;
    }

    @InterfaceC38925j(name = MapBundleKey.MapObjKey.OBJ_OFFSET)
    @InterfaceC38930o
    @NotNull
    /* renamed from: of */
    public static final Headers m157125of(@NotNull String... strArr) {
        return Companion.m157127of(strArr);
    }

    public final long byteCount() {
        String[] strArr = this.namesAndValues;
        long length = strArr.length * 2;
        for (int i11 = 0; i11 < strArr.length; i11++) {
            length += this.namesAndValues[i11].length();
        }
        return length;
    }

    public boolean equals(@Nullable Object obj) {
        return (obj instanceof Headers) && Arrays.equals(this.namesAndValues, ((Headers) obj).namesAndValues);
    }

    @Nullable
    public final String get(@NotNull String name) {
        C35645f0.m144276p(name, "name");
        return Companion.get(this.namesAndValues, name);
    }

    @Nullable
    public final Date getDate(@NotNull String name) {
        C35645f0.m144276p(name, "name");
        String str = get(name);
        if (str != null) {
            return DatesKt.toHttpDateOrNull(str);
        }
        return null;
    }

    @IgnoreJRERequirement
    @Nullable
    public final Instant getInstant(@NotNull String name) {
        C35645f0.m144276p(name, "name");
        Date date = getDate(name);
        if (date != null) {
            return date.toInstant();
        }
        return null;
    }

    public int hashCode() {
        return Arrays.hashCode(this.namesAndValues);
    }

    @NotNull
    public final String name(int i11) {
        return this.namesAndValues[i11 * 2];
    }

    @NotNull
    public final Set<String> names() {
        TreeSet treeSet = new TreeSet(C36670g0.m149926i2(C35677v0.f133720a));
        int size = size();
        for (int i11 = 0; i11 < size; i11++) {
            treeSet.add(name(i11));
        }
        Set<String> setUnmodifiableSet = Collections.unmodifiableSet(treeSet);
        C35645f0.m144275o(setUnmodifiableSet, "unmodifiableSet(result)");
        return setUnmodifiableSet;
    }

    @NotNull
    public final Builder newBuilder() {
        Builder builder = new Builder();
        C35396m0.m142731u0(builder.getNamesAndValues$okhttp(), this.namesAndValues);
        return builder;
    }

    @InterfaceC38925j(name = "size")
    public final int size() {
        return this.namesAndValues.length / 2;
    }

    @NotNull
    public final Map<String, List<String>> toMultimap() {
        TreeMap treeMap = new TreeMap(C36670g0.m149926i2(C35677v0.f133720a));
        int size = size();
        for (int i11 = 0; i11 < size; i11++) {
            String strName = name(i11);
            Locale US = Locale.US;
            C35645f0.m144275o(US, "US");
            String lowerCase = strName.toLowerCase(US);
            C35645f0.m144275o(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            List arrayList = (List) treeMap.get(lowerCase);
            if (arrayList == null) {
                arrayList = new ArrayList(2);
                treeMap.put(lowerCase, arrayList);
            }
            arrayList.add(value(i11));
        }
        return treeMap;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        int size = size();
        for (int i11 = 0; i11 < size; i11++) {
            String strName = name(i11);
            String strValue = value(i11);
            sb2.append(strName);
            sb2.append(": ");
            if (Util.isSensitiveHeader(strName)) {
                strValue = "██";
            }
            sb2.append(strValue);
            sb2.append("\n");
        }
        String string = sb2.toString();
        C35645f0.m144275o(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    @NotNull
    public final String value(int i11) {
        return this.namesAndValues[(i11 * 2) + 1];
    }

    @NotNull
    public final List<String> values(@NotNull String name) {
        C35645f0.m144276p(name, "name");
        int size = size();
        ArrayList arrayList = null;
        for (int i11 = 0; i11 < size; i11++) {
            if (C36670g0.m149920c2(name, name(i11), true)) {
                if (arrayList == null) {
                    arrayList = new ArrayList(2);
                }
                arrayList.add(value(i11));
            }
        }
        if (arrayList == null) {
            return C35381h0.m142535J();
        }
        List<String> listUnmodifiableList = Collections.unmodifiableList(arrayList);
        C35645f0.m144275o(listUnmodifiableList, "{\n      Collections.unmodifiableList(result)\n    }");
        return listUnmodifiableList;
    }

    @InterfaceC38925j(name = "-deprecated_size")
    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @InterfaceC36765z0(expression = "size", imports = {}))
    /* renamed from: -deprecated_size, reason: not valid java name */
    public final int m170572deprecated_size() {
        return size();
    }

    @Override // java.lang.Iterable
    @NotNull
    public Iterator<Pair<? extends String, ? extends String>> iterator() {
        int size = size();
        Pair[] pairArr = new Pair[size];
        for (int i11 = 0; i11 < size; i11++) {
            pairArr[i11] = C35632j1.m144207a(name(i11), value(i11));
        }
        return C35648h.m144289a(pairArr);
    }
}
