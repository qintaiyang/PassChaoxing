package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38922g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nExceptions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Exceptions.kt\nkotlinx/coroutines/JobCancellationException\n+ 2 ArrayIntrinsics.kt\nkotlin/ArrayIntrinsicsKt\n*L\n1#1,76:1\n26#2:77\n*S KotlinDebug\n*F\n+ 1 Exceptions.kt\nkotlinx/coroutines/JobCancellationException\n*L\n44#1:77\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class JobCancellationException extends CancellationException implements InterfaceC37085j0<JobCancellationException> {

    @InterfaceC38922g
    @NotNull
    public final transient InterfaceC36798c2 job;

    @Override // kotlinx.coroutines.InterfaceC37085j0
    @Nullable
    public JobCancellationException createCopy() {
        return null;
    }

    @Override // java.lang.Throwable
    @NotNull
    public Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    public boolean equals(@Nullable Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof JobCancellationException)) {
            return false;
        }
        JobCancellationException jobCancellationException = (JobCancellationException) obj;
        return C35645f0.m144267g(jobCancellationException.getMessage(), getMessage()) && C35645f0.m144267g(jobCancellationException.job, this.job) && C35645f0.m144267g(jobCancellationException.getCause(), getCause());
    }

    @Override // java.lang.Throwable
    @NotNull
    public String toString() {
        return super.toString() + "; job=" + this.job;
    }

    public JobCancellationException(@NotNull String str, @Nullable Throwable th2, @NotNull InterfaceC36798c2 interfaceC36798c2) {
        super(str);
        this.job = interfaceC36798c2;
        if (th2 != null) {
            initCause(th2);
        }
    }

    public int hashCode() {
        int iHashCode;
        String message = getMessage();
        C35645f0.m144273m(message);
        int iHashCode2 = ((message.hashCode() * 31) + this.job.hashCode()) * 31;
        Throwable cause = getCause();
        if (cause != null) {
            iHashCode = cause.hashCode();
        } else {
            iHashCode = 0;
        }
        return iHashCode2 + iHashCode;
    }
}
