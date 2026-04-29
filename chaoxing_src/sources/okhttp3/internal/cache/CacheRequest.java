package okhttp3.internal.cache;

import java.io.IOException;
import okio.InterfaceC38192e1;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public interface CacheRequest {
    void abort();

    @NotNull
    InterfaceC38192e1 body() throws IOException;
}
