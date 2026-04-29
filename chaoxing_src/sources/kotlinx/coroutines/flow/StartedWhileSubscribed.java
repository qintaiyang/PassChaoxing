package kotlinx.coroutines.flow;

import androidx.collection.C0990a;
import com.networkbench.agent.impl.NBSSpanMetricUnit;
import java.util.List;
import kotlin.collections.C35378g0;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nSharingStarted.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharingStarted.kt\nkotlinx/coroutines/flow/StartedWhileSubscribed\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,209:1\n1#2:210\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class StartedWhileSubscribed implements InterfaceC36988r {

    /* renamed from: b */
    public final long f137070b;

    /* renamed from: c */
    public final long f137071c;

    @NotNull
    public String toString() {
        List listM142516k = C35378g0.m142516k(2);
        if (this.f137070b > 0) {
            listM142516k.add("stopTimeout=" + this.f137070b + NBSSpanMetricUnit.Millisecond);
        }
        if (this.f137071c < Long.MAX_VALUE) {
            listM142516k.add("replayExpiration=" + this.f137071c + NBSSpanMetricUnit.Millisecond);
        }
        return "SharingStarted.WhileSubscribed(" + C35411r0.m143370r3(C35378g0.m142507b(listM142516k), null, null, null, 0, null, null, 63, null) + ')';
    }

    @Override // kotlinx.coroutines.flow.InterfaceC36988r
    @NotNull
    /* renamed from: a */
    public InterfaceC36951e<SharingCommand> mo152057a(@NotNull InterfaceC36991u<Integer> interfaceC36991u) {
        return C36953g.m152174g0(C36953g.m152188k0(C36953g.m152164d2(interfaceC36991u, new StartedWhileSubscribed$command$1(this, null)), new StartedWhileSubscribed$command$2(null)));
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof StartedWhileSubscribed)) {
            return false;
        }
        StartedWhileSubscribed startedWhileSubscribed = (StartedWhileSubscribed) obj;
        return this.f137070b == startedWhileSubscribed.f137070b && this.f137071c == startedWhileSubscribed.f137071c;
    }

    @IgnoreJRERequirement
    public int hashCode() {
        return (C0990a.m1535a(this.f137070b) * 31) + C0990a.m1535a(this.f137071c);
    }

    public StartedWhileSubscribed(long j11, long j12) {
        this.f137070b = j11;
        this.f137071c = j12;
        if (j11 >= 0) {
            if (j12 >= 0) {
                return;
            }
            throw new IllegalArgumentException(("replayExpiration(" + j12 + " ms) cannot be negative").toString());
        }
        throw new IllegalArgumentException(("stopTimeout(" + j11 + " ms) cannot be negative").toString());
    }
}
