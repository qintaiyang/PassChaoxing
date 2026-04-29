package kotlin.time;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC36729n
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
final class InstantSerialized implements Externalizable {

    @NotNull
    public static final C36709a Companion = new C36709a(null);
    private static final long serialVersionUID = 0;
    private long epochSeconds;
    private int nanosecondsOfSecond;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.time.InstantSerialized$a */
    public static final class C36709a {
        public /* synthetic */ C36709a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C36709a() {
        }
    }

    public InstantSerialized(long j11, int i11) {
        this.epochSeconds = j11;
        this.nanosecondsOfSecond = i11;
    }

    private final Object readResolve() {
        return Instant.Companion.m150565b(this.epochSeconds, this.nanosecondsOfSecond);
    }

    public final long getEpochSeconds() {
        return this.epochSeconds;
    }

    public final int getNanosecondsOfSecond() {
        return this.nanosecondsOfSecond;
    }

    @Override // java.io.Externalizable
    public void readExternal(@NotNull ObjectInput input) {
        C35645f0.m144276p(input, "input");
        this.epochSeconds = input.readLong();
        this.nanosecondsOfSecond = input.readInt();
    }

    public final void setEpochSeconds(long j11) {
        this.epochSeconds = j11;
    }

    public final void setNanosecondsOfSecond(int i11) {
        this.nanosecondsOfSecond = i11;
    }

    @Override // java.io.Externalizable
    public void writeExternal(@NotNull ObjectOutput output) throws IOException {
        C35645f0.m144276p(output, "output");
        output.writeLong(this.epochSeconds);
        output.writeInt(this.nanosecondsOfSecond);
    }

    public InstantSerialized() {
        this(0L, 0);
    }
}
