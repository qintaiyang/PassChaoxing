package androidx.test.core.internal.p022os;

import android.os.Handler;
import androidx.annotation.RestrictTo;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class HandlerExecutor implements Executor {

    @NotNull
    private final Handler handler;

    public HandlerExecutor(@NotNull Handler handler) {
        C35645f0.m144276p(handler, "handler");
        this.handler = handler;
    }

    @Override // java.util.concurrent.Executor
    public void execute(@NotNull Runnable command) {
        C35645f0.m144276p(command, "command");
        if (Thread.currentThread().equals(this.handler.getLooper().getThread())) {
            command.run();
        } else {
            this.handler.post(command);
        }
    }

    @NotNull
    public final Handler getHandler() {
        return this.handler;
    }
}
