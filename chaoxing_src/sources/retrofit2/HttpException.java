package retrofit2;

import java.util.Objects;
import javax.annotation.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class HttpException extends RuntimeException {
    private final int code;
    private final String message;
    private final transient C39533e0<?> response;

    private static String getMessage(C39533e0<?> c39533e0) {
        Objects.requireNonNull(c39533e0, "response == null");
        return "HTTP " + c39533e0.m160414b() + " " + c39533e0.m160418h();
    }

    public int code() {
        return this.code;
    }

    public String message() {
        return this.message;
    }

    @Nullable
    public C39533e0<?> response() {
        return this.response;
    }

    public HttpException(C39533e0<?> c39533e0) {
        super(getMessage(c39533e0));
        this.code = c39533e0.m160414b();
        this.message = c39533e0.m160418h();
        this.response = c39533e0;
    }
}
