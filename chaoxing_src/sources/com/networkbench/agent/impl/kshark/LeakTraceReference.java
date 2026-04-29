package com.networkbench.agent.impl.kshark;

import com.networkbench.agent.impl.kshark.internal.StringsKt;
import java.io.Serializable;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class LeakTraceReference implements Serializable {

    @NotNull
    public static final Companion Companion = new Companion(null);
    private static final long serialVersionUID = 1;

    @NotNull
    private final LeakTraceObject originObject;

    @NotNull
    private final String owningClassName;

    @NotNull
    private final String referenceName;

    @NotNull
    private final ReferenceType referenceType;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum ReferenceType {
        INSTANCE_FIELD,
        STATIC_FIELD,
        LOCAL,
        ARRAY_ENTRY
    }

    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[ReferenceType.values().length];
            $EnumSwitchMapping$0 = iArr;
            ReferenceType referenceType = ReferenceType.ARRAY_ENTRY;
            iArr[referenceType.ordinal()] = 1;
            ReferenceType referenceType2 = ReferenceType.STATIC_FIELD;
            iArr[referenceType2.ordinal()] = 2;
            ReferenceType referenceType3 = ReferenceType.INSTANCE_FIELD;
            iArr[referenceType3.ordinal()] = 3;
            ReferenceType referenceType4 = ReferenceType.LOCAL;
            iArr[referenceType4.ordinal()] = 4;
            int[] iArr2 = new int[ReferenceType.values().length];
            $EnumSwitchMapping$1 = iArr2;
            iArr2[referenceType.ordinal()] = 1;
            iArr2[referenceType2.ordinal()] = 2;
            iArr2[referenceType3.ordinal()] = 3;
            iArr2[referenceType4.ordinal()] = 4;
        }
    }

    public LeakTraceReference(@NotNull LeakTraceObject originObject, @NotNull ReferenceType referenceType, @NotNull String owningClassName, @NotNull String referenceName) {
        C35645f0.m144277q(originObject, "originObject");
        C35645f0.m144277q(referenceType, "referenceType");
        C35645f0.m144277q(owningClassName, "owningClassName");
        C35645f0.m144277q(referenceName, "referenceName");
        this.originObject = originObject;
        this.referenceType = referenceType;
        this.owningClassName = owningClassName;
        this.referenceName = referenceName;
    }

    public static /* synthetic */ LeakTraceReference copy$default(LeakTraceReference leakTraceReference, LeakTraceObject leakTraceObject, ReferenceType referenceType, String str, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            leakTraceObject = leakTraceReference.originObject;
        }
        if ((i11 & 2) != 0) {
            referenceType = leakTraceReference.referenceType;
        }
        if ((i11 & 4) != 0) {
            str = leakTraceReference.owningClassName;
        }
        if ((i11 & 8) != 0) {
            str2 = leakTraceReference.referenceName;
        }
        return leakTraceReference.copy(leakTraceObject, referenceType, str, str2);
    }

    @NotNull
    public final LeakTraceObject component1() {
        return this.originObject;
    }

    @NotNull
    public final ReferenceType component2() {
        return this.referenceType;
    }

    @NotNull
    public final String component3() {
        return this.owningClassName;
    }

    @NotNull
    public final String component4() {
        return this.referenceName;
    }

    @NotNull
    public final LeakTraceReference copy(@NotNull LeakTraceObject originObject, @NotNull ReferenceType referenceType, @NotNull String owningClassName, @NotNull String referenceName) {
        C35645f0.m144277q(originObject, "originObject");
        C35645f0.m144277q(referenceType, "referenceType");
        C35645f0.m144277q(owningClassName, "owningClassName");
        C35645f0.m144277q(referenceName, "referenceName");
        return new LeakTraceReference(originObject, referenceType, owningClassName, referenceName);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LeakTraceReference)) {
            return false;
        }
        LeakTraceReference leakTraceReference = (LeakTraceReference) obj;
        return C35645f0.m144267g(this.originObject, leakTraceReference.originObject) && C35645f0.m144267g(this.referenceType, leakTraceReference.referenceType) && C35645f0.m144267g(this.owningClassName, leakTraceReference.owningClassName) && C35645f0.m144267g(this.referenceName, leakTraceReference.referenceName);
    }

    @NotNull
    public final LeakTraceObject getOriginObject() {
        return this.originObject;
    }

    @NotNull
    public final String getOwningClassName() {
        return this.owningClassName;
    }

    @NotNull
    public final String getOwningClassSimpleName() {
        return StringsKt.lastSegment(this.owningClassName, '.');
    }

    @NotNull
    public final String getReferenceDisplayName() {
        int i11 = WhenMappings.$EnumSwitchMapping$0[this.referenceType.ordinal()];
        if (i11 == 1) {
            return '[' + this.referenceName + ']';
        }
        if (i11 == 2 || i11 == 3) {
            return this.referenceName;
        }
        if (i11 == 4) {
            return "<Java Local>";
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    public final String getReferenceGenericName() {
        int i11 = WhenMappings.$EnumSwitchMapping$1[this.referenceType.ordinal()];
        if (i11 == 1) {
            return "[x]";
        }
        if (i11 == 2 || i11 == 3) {
            return this.referenceName;
        }
        if (i11 == 4) {
            return "<Java Local>";
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    public final String getReferenceName() {
        return this.referenceName;
    }

    @NotNull
    public final ReferenceType getReferenceType() {
        return this.referenceType;
    }

    public int hashCode() {
        LeakTraceObject leakTraceObject = this.originObject;
        int iHashCode = (leakTraceObject != null ? leakTraceObject.hashCode() : 0) * 31;
        ReferenceType referenceType = this.referenceType;
        int iHashCode2 = (iHashCode + (referenceType != null ? referenceType.hashCode() : 0)) * 31;
        String str = this.owningClassName;
        int iHashCode3 = (iHashCode2 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.referenceName;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "LeakTraceReference(originObject=" + this.originObject + ", referenceType=" + this.referenceType + ", owningClassName=" + this.owningClassName + ", referenceName=" + this.referenceName + ")";
    }
}
