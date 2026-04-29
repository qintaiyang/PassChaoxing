package kotlinx.coroutines.debug.internal;

import java.io.Serializable;
import java.lang.Thread;
import java.util.List;
import kotlin.InterfaceC36762y0;
import kotlin.coroutines.InterfaceC35447f;
import kotlin.coroutines.InterfaceC35450i;
import kotlinx.coroutines.C37100m0;
import kotlinx.coroutines.C37105n0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC36762y0
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class DebuggerInfo implements Serializable {

    @Nullable
    private final Long coroutineId;

    @Nullable
    private final String dispatcher;

    @NotNull
    private final List<StackTraceElement> lastObservedStackTrace;

    @Nullable
    private final String lastObservedThreadName;

    @Nullable
    private final String lastObservedThreadState;

    @Nullable
    private final String name;
    private final long sequenceNumber;

    @NotNull
    private final String state;

    @Nullable
    public final Long getCoroutineId() {
        return this.coroutineId;
    }

    @Nullable
    public final String getDispatcher() {
        return this.dispatcher;
    }

    @NotNull
    public final List<StackTraceElement> getLastObservedStackTrace() {
        return this.lastObservedStackTrace;
    }

    @Nullable
    public final String getLastObservedThreadName() {
        return this.lastObservedThreadName;
    }

    @Nullable
    public final String getLastObservedThreadState() {
        return this.lastObservedThreadState;
    }

    @Nullable
    public final String getName() {
        return this.name;
    }

    public final long getSequenceNumber() {
        return this.sequenceNumber;
    }

    @NotNull
    public final String getState() {
        return this.state;
    }

    public DebuggerInfo(@NotNull DebugCoroutineInfoImpl debugCoroutineInfoImpl, @NotNull InterfaceC35450i interfaceC35450i) {
        Long lValueOf;
        String string;
        String name;
        String string2;
        Thread.State state;
        C37100m0 c37100m0 = (C37100m0) interfaceC35450i.get(C37100m0.f137292b);
        if (c37100m0 != null) {
            lValueOf = Long.valueOf(c37100m0.m152686o0());
        } else {
            lValueOf = null;
        }
        this.coroutineId = lValueOf;
        InterfaceC35447f interfaceC35447f = (InterfaceC35447f) interfaceC35450i.get(InterfaceC35447f.f133496v0);
        if (interfaceC35447f != null) {
            string = interfaceC35447f.toString();
        } else {
            string = null;
        }
        this.dispatcher = string;
        C37105n0 c37105n0 = (C37105n0) interfaceC35450i.get(C37105n0.f137295b);
        if (c37105n0 != null) {
            name = c37105n0.getName();
        } else {
            name = null;
        }
        this.name = name;
        this.state = debugCoroutineInfoImpl.m151661g();
        Thread thread = debugCoroutineInfoImpl.lastObservedThread;
        if (thread != null && (state = thread.getState()) != null) {
            string2 = state.toString();
        } else {
            string2 = null;
        }
        this.lastObservedThreadState = string2;
        Thread thread2 = debugCoroutineInfoImpl.lastObservedThread;
        this.lastObservedThreadName = thread2 != null ? thread2.getName() : null;
        this.lastObservedStackTrace = debugCoroutineInfoImpl.m151662h();
        this.sequenceNumber = debugCoroutineInfoImpl.f136838b;
    }
}
