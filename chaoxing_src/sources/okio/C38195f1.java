package okio;

import java.io.IOException;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.logging.Level;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: okio.f1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C38195f1 extends C38217j {

    /* renamed from: a */
    @NotNull
    public final Socket f140994a;

    public C38195f1(@NotNull Socket socket) {
        C35645f0.m144276p(socket, "socket");
        this.f140994a = socket;
    }

    @Override // okio.C38217j
    @NotNull
    public IOException newTimeoutException(@Nullable IOException iOException) {
        SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
        if (iOException != null) {
            socketTimeoutException.initCause(iOException);
        }
        return socketTimeoutException;
    }

    @Override // okio.C38217j
    public void timedOut() throws IOException {
        try {
            this.f140994a.close();
        } catch (AssertionError e11) {
            if (!C38239s0.m157777l(e11)) {
                throw e11;
            }
            C38241t0.f141121a.log(Level.WARNING, "Failed to close timed out socket " + this.f140994a, (Throwable) e11);
        } catch (Exception e12) {
            C38241t0.f141121a.log(Level.WARNING, "Failed to close timed out socket " + this.f140994a, (Throwable) e12);
        }
    }
}
