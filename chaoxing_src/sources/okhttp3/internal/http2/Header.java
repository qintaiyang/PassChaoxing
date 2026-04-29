package okhttp3.internal.http2;

import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38922g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class Header {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @InterfaceC38922g
    @NotNull
    public static final ByteString PSEUDO_PREFIX;

    @InterfaceC38922g
    @NotNull
    public static final ByteString RESPONSE_STATUS;

    @NotNull
    public static final String RESPONSE_STATUS_UTF8 = ":status";

    @InterfaceC38922g
    @NotNull
    public static final ByteString TARGET_AUTHORITY;

    @NotNull
    public static final String TARGET_AUTHORITY_UTF8 = ":authority";

    @InterfaceC38922g
    @NotNull
    public static final ByteString TARGET_METHOD;

    @NotNull
    public static final String TARGET_METHOD_UTF8 = ":method";

    @InterfaceC38922g
    @NotNull
    public static final ByteString TARGET_PATH;

    @NotNull
    public static final String TARGET_PATH_UTF8 = ":path";

    @InterfaceC38922g
    @NotNull
    public static final ByteString TARGET_SCHEME;

    @NotNull
    public static final String TARGET_SCHEME_UTF8 = ":scheme";

    @InterfaceC38922g
    public final int hpackSize;

    @InterfaceC38922g
    @NotNull
    public final ByteString name;

    @InterfaceC38922g
    @NotNull
    public final ByteString value;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public Header(@NotNull ByteString name, @NotNull ByteString value) {
        C35645f0.m144276p(name, "name");
        C35645f0.m144276p(value, "value");
        this.name = name;
        this.value = value;
        this.hpackSize = name.size() + 32 + value.size();
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Header)) {
            return false;
        }
        Header header = (Header) obj;
        return C35645f0.m144267g(this.name, header.name) && C35645f0.m144267g(this.value, header.value);
    }

    static {
        ByteString.C38177a c38177a = ByteString.Companion;
        PSEUDO_PREFIX = c38177a.m157183l(Constants.COLON_SEPARATOR);
        RESPONSE_STATUS = c38177a.m157183l(":status");
        TARGET_METHOD = c38177a.m157183l(TARGET_METHOD_UTF8);
        TARGET_PATH = c38177a.m157183l(TARGET_PATH_UTF8);
        TARGET_SCHEME = c38177a.m157183l(TARGET_SCHEME_UTF8);
        TARGET_AUTHORITY = c38177a.m157183l(TARGET_AUTHORITY_UTF8);
    }

    public static /* synthetic */ Header copy$default(Header header, ByteString byteString, ByteString byteString2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            byteString = header.name;
        }
        if ((i11 & 2) != 0) {
            byteString2 = header.value;
        }
        return header.copy(byteString, byteString2);
    }

    @NotNull
    public final ByteString component1() {
        return this.name;
    }

    @NotNull
    public final ByteString component2() {
        return this.value;
    }

    @NotNull
    public final Header copy(@NotNull ByteString name, @NotNull ByteString value) {
        C35645f0.m144276p(name, "name");
        C35645f0.m144276p(value, "value");
        return new Header(name, value);
    }

    public int hashCode() {
        return (this.name.hashCode() * 31) + this.value.hashCode();
    }

    @NotNull
    public String toString() {
        return this.name.utf8() + ": " + this.value.utf8();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Header(@NotNull String name, @NotNull String value) {
        C35645f0.m144276p(name, "name");
        C35645f0.m144276p(value, "value");
        ByteString.C38177a c38177a = ByteString.Companion;
        this(c38177a.m157183l(name), c38177a.m157183l(value));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Header(@NotNull ByteString name, @NotNull String value) {
        this(name, ByteString.Companion.m157183l(value));
        C35645f0.m144276p(name, "name");
        C35645f0.m144276p(value, "value");
    }
}
