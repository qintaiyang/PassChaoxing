package okhttp3.internal.http2;

import java.io.IOException;
import java.util.List;
import kotlin.jvm.internal.C35645f0;
import okio.BufferedSource;
import org.jetbrains.annotations.NotNull;
import p50.InterfaceC38922g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public interface PushObserver {

    @NotNull
    public static final Companion Companion = Companion.$$INSTANCE;

    @InterfaceC38922g
    @NotNull
    public static final PushObserver CANCEL = new Companion.PushObserverCancel();

    boolean onData(int i11, @NotNull BufferedSource bufferedSource, int i12, boolean z11) throws IOException;

    boolean onHeaders(int i11, @NotNull List<Header> list, boolean z11);

    boolean onRequest(int i11, @NotNull List<Header> list);

    void onReset(int i11, @NotNull ErrorCode errorCode);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public static final class PushObserverCancel implements PushObserver {
            @Override // okhttp3.internal.http2.PushObserver
            public boolean onData(int i11, @NotNull BufferedSource source, int i12, boolean z11) throws IOException {
                C35645f0.m144276p(source, "source");
                source.skip(i12);
                return true;
            }

            @Override // okhttp3.internal.http2.PushObserver
            public boolean onHeaders(int i11, @NotNull List<Header> responseHeaders, boolean z11) {
                C35645f0.m144276p(responseHeaders, "responseHeaders");
                return true;
            }

            @Override // okhttp3.internal.http2.PushObserver
            public boolean onRequest(int i11, @NotNull List<Header> requestHeaders) {
                C35645f0.m144276p(requestHeaders, "requestHeaders");
                return true;
            }

            @Override // okhttp3.internal.http2.PushObserver
            public void onReset(int i11, @NotNull ErrorCode errorCode) {
                C35645f0.m144276p(errorCode, "errorCode");
            }
        }

        private Companion() {
        }
    }
}
