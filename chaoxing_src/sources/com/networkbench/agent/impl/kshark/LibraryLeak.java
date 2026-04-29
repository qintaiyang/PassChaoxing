package com.networkbench.agent.impl.kshark;

import com.networkbench.agent.impl.kshark.internal.StringsKt;
import java.util.List;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class LibraryLeak extends Leak {

    @NotNull
    public static final Companion Companion = new Companion(null);
    private static final long serialVersionUID = 3943636164568681903L;

    @NotNull
    private final String description;
    private final LeakTrace leakTrace;

    @NotNull
    private final List<LeakTrace> leakTraces;

    @NotNull
    private final ReferencePattern pattern;
    private final Integer retainedHeapByteSize;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LibraryLeak(@NotNull List<LeakTrace> leakTraces, @NotNull ReferencePattern pattern, @NotNull String description) {
        super(null);
        C35645f0.m144277q(leakTraces, "leakTraces");
        C35645f0.m144277q(pattern, "pattern");
        C35645f0.m144277q(description, "description");
        this.leakTraces = leakTraces;
        this.pattern = pattern;
        this.description = description;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LibraryLeak copy$default(LibraryLeak libraryLeak, List list, ReferencePattern referencePattern, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = libraryLeak.getLeakTraces();
        }
        if ((i11 & 2) != 0) {
            referencePattern = libraryLeak.pattern;
        }
        if ((i11 & 4) != 0) {
            str = libraryLeak.description;
        }
        return libraryLeak.copy(list, referencePattern, str);
    }

    @NotNull
    public final ReferencePattern component2() {
        return this.pattern;
    }

    @NotNull
    public final String component3() {
        return this.description;
    }

    @NotNull
    public final LibraryLeak copy(@NotNull List<LeakTrace> leakTraces, @NotNull ReferencePattern pattern, @NotNull String description) {
        C35645f0.m144277q(leakTraces, "leakTraces");
        C35645f0.m144277q(pattern, "pattern");
        C35645f0.m144277q(description, "description");
        return new LibraryLeak(leakTraces, pattern, description);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LibraryLeak)) {
            return false;
        }
        LibraryLeak libraryLeak = (LibraryLeak) obj;
        return C35645f0.m144267g(getLeakTraces(), libraryLeak.getLeakTraces()) && C35645f0.m144267g(this.pattern, libraryLeak.pattern) && C35645f0.m144267g(this.description, libraryLeak.description);
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    @Override // com.networkbench.agent.impl.kshark.Leak
    @NotNull
    public List<LeakTrace> getLeakTraces() {
        return this.leakTraces;
    }

    @NotNull
    public final ReferencePattern getPattern() {
        return this.pattern;
    }

    @Override // com.networkbench.agent.impl.kshark.Leak
    @NotNull
    public String getShortDescription() {
        return this.pattern.toString();
    }

    @Override // com.networkbench.agent.impl.kshark.Leak
    @NotNull
    public String getSignature() {
        return StringsKt.createSHA1Hash(this.pattern.toString());
    }

    @NotNull
    public final LeakTrace leakTraceFromV20$shark() {
        LeakTrace leakTrace = this.leakTrace;
        if (leakTrace == null) {
            C35645f0.m144253L();
        }
        return leakTrace.fromV20$shark(this.retainedHeapByteSize);
    }

    @Override // com.networkbench.agent.impl.kshark.Leak
    @NotNull
    public String toString() {
        return "Leak pattern: " + this.pattern + "\nDescription: " + this.description + '\n' + super.toString() + '\n';
    }

    @NotNull
    public final List<LeakTrace> component1() {
        return getLeakTraces();
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        List<LeakTrace> leakTraces = getLeakTraces();
        int iHashCode3 = 0;
        if (leakTraces != null) {
            iHashCode = leakTraces.hashCode();
        } else {
            iHashCode = 0;
        }
        int i11 = iHashCode * 31;
        ReferencePattern referencePattern = this.pattern;
        if (referencePattern != null) {
            iHashCode2 = referencePattern.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i12 = (i11 + iHashCode2) * 31;
        String str = this.description;
        if (str != null) {
            iHashCode3 = str.hashCode();
        }
        return i12 + iHashCode3;
    }
}
