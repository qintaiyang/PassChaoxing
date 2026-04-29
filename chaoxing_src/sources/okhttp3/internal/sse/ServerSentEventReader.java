package okhttp3.internal.sse;

import java.io.IOException;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import okhttp3.internal.Util;
import okio.BufferedSource;
import okio.ByteString;
import okio.C38223l;
import okio.C38245v0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p054c0.C3046g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ServerSentEventReader {

    @NotNull
    private static final ByteString CRLF;

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    private static final C38245v0 options;

    @NotNull
    private final Callback callback;

    @Nullable
    private String lastId;

    @NotNull
    private final BufferedSource source;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface Callback {
        void onEvent(@Nullable String str, @Nullable String str2, @NotNull String str3);

        void onRetryChange(long j11);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void readData(BufferedSource bufferedSource, C38223l c38223l) throws IOException {
            c38223l.writeByte(10);
            bufferedSource.mo157144R(c38223l, bufferedSource.mo157156f(ServerSentEventReader.CRLF));
            bufferedSource.mo157159k0(getOptions());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final long readRetryMs(BufferedSource bufferedSource) throws IOException {
            return Util.toLongOrDefault(bufferedSource.mo157147Y(), -1L);
        }

        @NotNull
        public final C38245v0 getOptions() {
            return ServerSentEventReader.options;
        }
    }

    static {
        C38245v0.a aVar = C38245v0.f141122c;
        ByteString.C38177a c38177a = ByteString.Companion;
        options = aVar.m157851d(c38177a.m157183l("\r\n"), c38177a.m157183l(C3046g.f3414d), c38177a.m157183l("\n"), c38177a.m157183l("data: "), c38177a.m157183l("data:"), c38177a.m157183l("data\r\n"), c38177a.m157183l("data\r"), c38177a.m157183l("data\n"), c38177a.m157183l("id: "), c38177a.m157183l("id:"), c38177a.m157183l("id\r\n"), c38177a.m157183l("id\r"), c38177a.m157183l("id\n"), c38177a.m157183l("event: "), c38177a.m157183l("event:"), c38177a.m157183l("event\r\n"), c38177a.m157183l("event\r"), c38177a.m157183l("event\n"), c38177a.m157183l("retry: "), c38177a.m157183l("retry:"));
        CRLF = c38177a.m157183l("\r\n");
    }

    public ServerSentEventReader(@NotNull BufferedSource source, @NotNull Callback callback) {
        C35645f0.m144276p(source, "source");
        C35645f0.m144276p(callback, "callback");
        this.source = source;
        this.callback = callback;
    }

    public final boolean processNextEvent() throws IOException {
        String strMo157147Y = this.lastId;
        C38223l c38223l = new C38223l();
        while (true) {
            String strMo157147Y2 = null;
            while (true) {
                BufferedSource bufferedSource = this.source;
                C38245v0 c38245v0 = options;
                int iMo157159k0 = bufferedSource.mo157159k0(c38245v0);
                if (iMo157159k0 >= 0 && iMo157159k0 < 3) {
                    completeEvent(strMo157147Y, strMo157147Y2, c38223l);
                    return true;
                }
                if (3 <= iMo157159k0 && iMo157159k0 < 5) {
                    Companion.readData(this.source, c38223l);
                } else if (5 <= iMo157159k0 && iMo157159k0 < 8) {
                    c38223l.writeByte(10);
                } else if (8 <= iMo157159k0 && iMo157159k0 < 10) {
                    strMo157147Y = this.source.mo157147Y();
                    if (strMo157147Y.length() <= 0) {
                        strMo157147Y = null;
                    }
                } else if (10 <= iMo157159k0 && iMo157159k0 < 13) {
                    strMo157147Y = null;
                } else if (13 <= iMo157159k0 && iMo157159k0 < 15) {
                    strMo157147Y2 = this.source.mo157147Y();
                    if (strMo157147Y2.length() > 0) {
                    }
                } else if (15 > iMo157159k0 || iMo157159k0 >= 18) {
                    if (18 <= iMo157159k0 && iMo157159k0 < 20) {
                        long retryMs = Companion.readRetryMs(this.source);
                        if (retryMs != -1) {
                            this.callback.onRetryChange(retryMs);
                        }
                    } else {
                        if (iMo157159k0 != -1) {
                            throw new AssertionError();
                        }
                        long jMo157156f = this.source.mo157156f(CRLF);
                        if (jMo157156f == -1) {
                            return false;
                        }
                        this.source.skip(jMo157156f);
                        this.source.mo157159k0(c38245v0);
                    }
                }
            }
        }
    }

    private final void completeEvent(String str, String str2, C38223l c38223l) throws IOException {
        if (c38223l.size() != 0) {
            this.lastId = str;
            c38223l.skip(1L);
            this.callback.onEvent(str, str2, c38223l.mo157140K());
        }
    }
}
