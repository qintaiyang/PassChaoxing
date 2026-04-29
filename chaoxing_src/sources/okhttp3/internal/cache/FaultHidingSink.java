package okhttp3.internal.cache;

import java.io.EOFException;
import java.io.IOException;
import kotlin.C35487h2;
import kotlin.jvm.internal.C35645f0;
import okio.AbstractC38242u;
import okio.C38223l;
import okio.InterfaceC38192e1;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class FaultHidingSink extends AbstractC38242u {
    private boolean hasErrors;

    @NotNull
    private final InterfaceC39210l<IOException, C35487h2> onException;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FaultHidingSink(@NotNull InterfaceC38192e1 delegate, @NotNull InterfaceC39210l<? super IOException, C35487h2> onException) {
        super(delegate);
        C35645f0.m144276p(delegate, "delegate");
        C35645f0.m144276p(onException, "onException");
        this.onException = onException;
    }

    @Override // okio.AbstractC38242u, okio.InterfaceC38192e1, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.hasErrors) {
            return;
        }
        try {
            super.close();
        } catch (IOException e11) {
            this.hasErrors = true;
            this.onException.invoke(e11);
        }
    }

    @Override // okio.AbstractC38242u, okio.InterfaceC38192e1, java.io.Flushable
    public void flush() {
        if (this.hasErrors) {
            return;
        }
        try {
            super.flush();
        } catch (IOException e11) {
            this.hasErrors = true;
            this.onException.invoke(e11);
        }
    }

    @NotNull
    public final InterfaceC39210l<IOException, C35487h2> getOnException() {
        return this.onException;
    }

    @Override // okio.AbstractC38242u, okio.InterfaceC38192e1
    public void write(@NotNull C38223l source, long j11) throws EOFException {
        C35645f0.m144276p(source, "source");
        if (this.hasErrors) {
            source.skip(j11);
            return;
        }
        try {
            super.write(source, j11);
        } catch (IOException e11) {
            this.hasErrors = true;
            this.onException.invoke(e11);
        }
    }
}
