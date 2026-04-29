package okhttp3.internal.p819ws;

import java.io.IOException;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.C36668f0;
import kotlin.text.C36670g0;
import kotlin.text.C36680l0;
import okhttp3.Headers;
import okhttp3.internal.Util;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38922g;
import p563f2.C32947a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class WebSocketExtensions {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    private static final String HEADER_WEB_SOCKET_EXTENSION = "Sec-WebSocket-Extensions";

    @InterfaceC38922g
    @Nullable
    public final Integer clientMaxWindowBits;

    @InterfaceC38922g
    public final boolean clientNoContextTakeover;

    @InterfaceC38922g
    public final boolean perMessageDeflate;

    @InterfaceC38922g
    @Nullable
    public final Integer serverMaxWindowBits;

    @InterfaceC38922g
    public final boolean serverNoContextTakeover;

    @InterfaceC38922g
    public final boolean unknownValues;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @NotNull
        public final WebSocketExtensions parse(@NotNull Headers responseHeaders) throws IOException {
            C35645f0.m144276p(responseHeaders, "responseHeaders");
            int size = responseHeaders.size();
            boolean z11 = false;
            Integer numM149843p1 = null;
            boolean z12 = false;
            Integer numM149843p12 = null;
            boolean z13 = false;
            boolean z14 = false;
            for (int i11 = 0; i11 < size; i11++) {
                if (C36670g0.m149920c2(responseHeaders.name(i11), WebSocketExtensions.HEADER_WEB_SOCKET_EXTENSION, true)) {
                    String strValue = responseHeaders.value(i11);
                    int i12 = 0;
                    while (i12 < strValue.length()) {
                        int i13 = i12;
                        int iDelimiterOffset$default = Util.delimiterOffset$default(strValue, ',', i13, 0, 4, (Object) null);
                        int iDelimiterOffset = Util.delimiterOffset(strValue, ';', i13, iDelimiterOffset$default);
                        String strTrimSubstring = Util.trimSubstring(strValue, i13, iDelimiterOffset);
                        int i14 = iDelimiterOffset + 1;
                        if (C36670g0.m149920c2(strTrimSubstring, "permessage-deflate", true)) {
                            if (!z11) {
                                z14 = true;
                                while (i14 < iDelimiterOffset$default) {
                                    int iDelimiterOffset2 = Util.delimiterOffset(strValue, ';', i14, iDelimiterOffset$default);
                                    int iDelimiterOffset3 = Util.delimiterOffset(strValue, C32947a.f126952h, i14, iDelimiterOffset2);
                                    String strTrimSubstring2 = Util.trimSubstring(strValue, i14, iDelimiterOffset3);
                                    String strM150099G4 = iDelimiterOffset3 < iDelimiterOffset2 ? C36680l0.m150099G4(Util.trimSubstring(strValue, iDelimiterOffset3 + 1, iDelimiterOffset2), "\"") : null;
                                    int i15 = iDelimiterOffset2 + 1;
                                    if (C36670g0.m149920c2(strTrimSubstring2, "client_max_window_bits", true)) {
                                        if (numM149843p1 != null) {
                                            z14 = true;
                                        }
                                        numM149843p1 = strM150099G4 != null ? C36668f0.m149843p1(strM150099G4) : null;
                                        i14 = numM149843p1 == null ? i15 : i15;
                                    } else if (C36670g0.m149920c2(strTrimSubstring2, "client_no_context_takeover", true)) {
                                        if (z12) {
                                            z14 = true;
                                        }
                                        if (strM150099G4 != null) {
                                            z14 = true;
                                        }
                                        i14 = i15;
                                        z12 = true;
                                    } else if (C36670g0.m149920c2(strTrimSubstring2, "server_max_window_bits", true)) {
                                        if (numM149843p12 != null) {
                                            z14 = true;
                                        }
                                        numM149843p12 = strM150099G4 != null ? C36668f0.m149843p1(strM150099G4) : null;
                                        if (numM149843p12 == null) {
                                        }
                                    } else if (C36670g0.m149920c2(strTrimSubstring2, "server_no_context_takeover", true)) {
                                        if (z13) {
                                            z14 = true;
                                        }
                                        if (strM150099G4 != null) {
                                            z14 = true;
                                        }
                                        i14 = i15;
                                        z13 = true;
                                    }
                                }
                                i12 = i14;
                                z11 = true;
                            }
                            z14 = true;
                        } else {
                            i12 = i14;
                            z14 = true;
                        }
                    }
                }
            }
            return new WebSocketExtensions(z11, numM149843p1, z12, numM149843p12, z13, z14);
        }
    }

    public WebSocketExtensions() {
        this(false, null, false, null, false, false, 63, null);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WebSocketExtensions)) {
            return false;
        }
        WebSocketExtensions webSocketExtensions = (WebSocketExtensions) obj;
        return this.perMessageDeflate == webSocketExtensions.perMessageDeflate && C35645f0.m144267g(this.clientMaxWindowBits, webSocketExtensions.clientMaxWindowBits) && this.clientNoContextTakeover == webSocketExtensions.clientNoContextTakeover && C35645f0.m144267g(this.serverMaxWindowBits, webSocketExtensions.serverMaxWindowBits) && this.serverNoContextTakeover == webSocketExtensions.serverNoContextTakeover && this.unknownValues == webSocketExtensions.unknownValues;
    }

    public WebSocketExtensions(boolean z11, @Nullable Integer num, boolean z12, @Nullable Integer num2, boolean z13, boolean z14) {
        this.perMessageDeflate = z11;
        this.clientMaxWindowBits = num;
        this.clientNoContextTakeover = z12;
        this.serverMaxWindowBits = num2;
        this.serverNoContextTakeover = z13;
        this.unknownValues = z14;
    }

    public static /* synthetic */ WebSocketExtensions copy$default(WebSocketExtensions webSocketExtensions, boolean z11, Integer num, boolean z12, Integer num2, boolean z13, boolean z14, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = webSocketExtensions.perMessageDeflate;
        }
        if ((i11 & 2) != 0) {
            num = webSocketExtensions.clientMaxWindowBits;
        }
        if ((i11 & 4) != 0) {
            z12 = webSocketExtensions.clientNoContextTakeover;
        }
        if ((i11 & 8) != 0) {
            num2 = webSocketExtensions.serverMaxWindowBits;
        }
        if ((i11 & 16) != 0) {
            z13 = webSocketExtensions.serverNoContextTakeover;
        }
        if ((i11 & 32) != 0) {
            z14 = webSocketExtensions.unknownValues;
        }
        boolean z15 = z13;
        boolean z16 = z14;
        return webSocketExtensions.copy(z11, num, z12, num2, z15, z16);
    }

    public final boolean component1() {
        return this.perMessageDeflate;
    }

    @Nullable
    public final Integer component2() {
        return this.clientMaxWindowBits;
    }

    public final boolean component3() {
        return this.clientNoContextTakeover;
    }

    @Nullable
    public final Integer component4() {
        return this.serverMaxWindowBits;
    }

    public final boolean component5() {
        return this.serverNoContextTakeover;
    }

    public final boolean component6() {
        return this.unknownValues;
    }

    @NotNull
    public final WebSocketExtensions copy(boolean z11, @Nullable Integer num, boolean z12, @Nullable Integer num2, boolean z13, boolean z14) {
        return new WebSocketExtensions(z11, num, z12, num2, z13, z14);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r2v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v6, types: [boolean] */
    public int hashCode() {
        boolean z11 = this.perMessageDeflate;
        ?? r02 = z11;
        if (z11) {
            r02 = 1;
        }
        int i11 = r02 * 31;
        Integer num = this.clientMaxWindowBits;
        int iHashCode = (i11 + (num == null ? 0 : num.hashCode())) * 31;
        ?? r22 = this.clientNoContextTakeover;
        int i12 = r22;
        if (r22 != 0) {
            i12 = 1;
        }
        int i13 = (iHashCode + i12) * 31;
        Integer num2 = this.serverMaxWindowBits;
        int iHashCode2 = (i13 + (num2 != null ? num2.hashCode() : 0)) * 31;
        ?? r23 = this.serverNoContextTakeover;
        int i14 = r23;
        if (r23 != 0) {
            i14 = 1;
        }
        int i15 = (iHashCode2 + i14) * 31;
        boolean z12 = this.unknownValues;
        return i15 + (z12 ? 1 : z12 ? 1 : 0);
    }

    public final boolean noContextTakeover(boolean z11) {
        return z11 ? this.clientNoContextTakeover : this.serverNoContextTakeover;
    }

    @NotNull
    public String toString() {
        return "WebSocketExtensions(perMessageDeflate=" + this.perMessageDeflate + ", clientMaxWindowBits=" + this.clientMaxWindowBits + ", clientNoContextTakeover=" + this.clientNoContextTakeover + ", serverMaxWindowBits=" + this.serverMaxWindowBits + ", serverNoContextTakeover=" + this.serverNoContextTakeover + ", unknownValues=" + this.unknownValues + ')';
    }

    public /* synthetic */ WebSocketExtensions(boolean z11, Integer num, boolean z12, Integer num2, boolean z13, boolean z14, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? false : z11, (i11 & 2) != 0 ? null : num, (i11 & 4) != 0 ? false : z12, (i11 & 8) != 0 ? null : num2, (i11 & 16) != 0 ? false : z13, (i11 & 32) != 0 ? false : z14);
    }
}
