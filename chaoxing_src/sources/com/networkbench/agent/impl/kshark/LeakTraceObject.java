package com.networkbench.agent.impl.kshark;

import com.networkbench.agent.impl.kshark.internal.StringsKt;
import io.noties.markwon.ext.latex.C34207e;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TypeCastException;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.C35677v0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class LeakTraceObject implements Serializable {

    @NotNull
    public static final Companion Companion = new Companion(null);
    private static final long serialVersionUID = -3616216391305196341L;

    @NotNull
    private final String className;

    @NotNull
    private final Set<String> labels;

    @NotNull
    private final LeakingStatus leakingStatus;

    @NotNull
    private String leakingStatusReason;
    private final long objectId;

    @Nullable
    private final Integer retainedHeapByteSize;

    @Nullable
    private final Integer retainedObjectCount;

    @NotNull
    private final ObjectType type;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String humanReadableByteCount(long j11) {
            if (j11 < 1000) {
                return j11 + " B";
            }
            double d11 = j11;
            double d12 = 1000;
            int iLog = (int) (Math.log(d11) / Math.log(d12));
            char cCharAt = "kMGTPE".charAt(iLog - 1);
            C35677v0 c35677v0 = C35677v0.f133720a;
            String str = String.format("%.1f %sB", Arrays.copyOf(new Object[]{Double.valueOf(d11 / Math.pow(d12, iLog)), Character.valueOf(cCharAt)}, 2));
            C35645f0.m144268h(str, "java.lang.String.format(format, *args)");
            return str;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum LeakingStatus {
        NOT_LEAKING,
        LEAKING,
        UNKNOWN
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum ObjectType {
        CLASS,
        ARRAY,
        INSTANCE
    }

    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LeakingStatus.values().length];
            $EnumSwitchMapping$0 = iArr;
            iArr[LeakingStatus.UNKNOWN.ordinal()] = 1;
            iArr[LeakingStatus.NOT_LEAKING.ordinal()] = 2;
            iArr[LeakingStatus.LEAKING.ordinal()] = 3;
        }
    }

    public static /* synthetic */ LeakTraceObject copy$default(LeakTraceObject leakTraceObject, long j11, ObjectType objectType, String str, Set set, LeakingStatus leakingStatus, String str2, Integer num, Integer num2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            j11 = leakTraceObject.objectId;
        }
        long j12 = j11;
        if ((i11 & 2) != 0) {
            objectType = leakTraceObject.type;
        }
        ObjectType objectType2 = objectType;
        if ((i11 & 4) != 0) {
            str = leakTraceObject.className;
        }
        String str3 = str;
        if ((i11 & 8) != 0) {
            set = leakTraceObject.labels;
        }
        return leakTraceObject.copy(j12, objectType2, str3, set, (i11 & 16) != 0 ? leakTraceObject.leakingStatus : leakingStatus, (i11 & 32) != 0 ? leakTraceObject.leakingStatusReason : str2, (i11 & 64) != 0 ? leakTraceObject.retainedHeapByteSize : num, (i11 & 128) != 0 ? leakTraceObject.retainedObjectCount : num2);
    }

    public static /* synthetic */ String toString$shark$default(LeakTraceObject leakTraceObject, String str, String str2, boolean z11, String str3, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            str3 = leakTraceObject.getTypeName();
        }
        return leakTraceObject.toString$shark(str, str2, z11, str3);
    }

    public final long component1() {
        return this.objectId;
    }

    @NotNull
    public final ObjectType component2() {
        return this.type;
    }

    @NotNull
    public final String component3() {
        return this.className;
    }

    @NotNull
    public final Set<String> component4() {
        return this.labels;
    }

    @NotNull
    public final LeakingStatus component5() {
        return this.leakingStatus;
    }

    @NotNull
    public final String component6() {
        return this.leakingStatusReason;
    }

    @Nullable
    public final Integer component7() {
        return this.retainedHeapByteSize;
    }

    @Nullable
    public final Integer component8() {
        return this.retainedObjectCount;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LeakTraceObject)) {
            return false;
        }
        LeakTraceObject leakTraceObject = (LeakTraceObject) obj;
        return this.objectId == leakTraceObject.objectId && C35645f0.m144267g(this.type, leakTraceObject.type) && C35645f0.m144267g(this.className, leakTraceObject.className) && C35645f0.m144267g(this.labels, leakTraceObject.labels) && C35645f0.m144267g(this.leakingStatus, leakTraceObject.leakingStatus) && C35645f0.m144267g(this.leakingStatusReason, leakTraceObject.leakingStatusReason) && C35645f0.m144267g(this.retainedHeapByteSize, leakTraceObject.retainedHeapByteSize) && C35645f0.m144267g(this.retainedObjectCount, leakTraceObject.retainedObjectCount);
    }

    @NotNull
    public final String getClassName() {
        return this.className;
    }

    @NotNull
    public final String getClassSimpleName() {
        return StringsKt.lastSegment(this.className, '.');
    }

    @NotNull
    public final Set<String> getLabels() {
        return this.labels;
    }

    @NotNull
    public final LeakingStatus getLeakingStatus() {
        return this.leakingStatus;
    }

    @NotNull
    public final String getLeakingStatusReason() {
        return this.leakingStatusReason;
    }

    public final long getObjectId() {
        return this.objectId;
    }

    @Nullable
    public final Integer getRetainedHeapByteSize() {
        return this.retainedHeapByteSize;
    }

    @Nullable
    public final Integer getRetainedObjectCount() {
        return this.retainedObjectCount;
    }

    @NotNull
    public final ObjectType getType() {
        return this.type;
    }

    @NotNull
    public final String getTypeName() {
        String strName = this.type.name();
        Locale locale = Locale.US;
        C35645f0.m144268h(locale, "Locale.US");
        if (strName == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }
        String lowerCase = strName.toLowerCase(locale);
        C35645f0.m144268h(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
        return lowerCase;
    }

    public int hashCode() {
        long j11 = this.objectId;
        int i11 = ((int) (j11 ^ (j11 >>> 32))) * 31;
        ObjectType objectType = this.type;
        int iHashCode = (i11 + (objectType != null ? objectType.hashCode() : 0)) * 31;
        String str = this.className;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        Set<String> set = this.labels;
        int iHashCode3 = (iHashCode2 + (set != null ? set.hashCode() : 0)) * 31;
        LeakingStatus leakingStatus = this.leakingStatus;
        int iHashCode4 = (iHashCode3 + (leakingStatus != null ? leakingStatus.hashCode() : 0)) * 31;
        String str2 = this.leakingStatusReason;
        int iHashCode5 = (iHashCode4 + (str2 != null ? str2.hashCode() : 0)) * 31;
        Integer num = this.retainedHeapByteSize;
        int iHashCode6 = (iHashCode5 + (num != null ? num.hashCode() : 0)) * 31;
        Integer num2 = this.retainedObjectCount;
        return iHashCode6 + (num2 != null ? num2.hashCode() : 0);
    }

    public final void setLeakingStatusReason(@NotNull String str) {
        C35645f0.m144277q(str, "<set-?>");
        this.leakingStatusReason = str;
    }

    @NotNull
    public String toString() {
        return toString$shark$default(this, "", "\u200b  ", true, null, 8, null);
    }

    @NotNull
    public final String toString$shark(@NotNull String firstLinePrefix, @NotNull String additionalLinesPrefix, boolean z11, @NotNull String typeName) {
        String str;
        C35645f0.m144277q(firstLinePrefix, "firstLinePrefix");
        C35645f0.m144277q(additionalLinesPrefix, "additionalLinesPrefix");
        C35645f0.m144277q(typeName, "typeName");
        int i11 = WhenMappings.$EnumSwitchMapping$0[this.leakingStatus.ordinal()];
        if (i11 == 1) {
            str = "UNKNOWN";
        } else if (i11 == 2) {
            str = "NO (" + this.leakingStatusReason + ')';
        } else {
            if (i11 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            str = "YES (" + this.leakingStatusReason + ')';
        }
        String str2 = "" + firstLinePrefix + this.className + C34207e.f129636e + typeName;
        if (z11) {
            str2 = str2 + '\n' + additionalLinesPrefix + "Leaking: " + str;
        }
        if (this.retainedHeapByteSize != null) {
            str2 = str2 + '\n' + additionalLinesPrefix + "Retaining " + Companion.humanReadableByteCount(r6.intValue()) + " in " + this.retainedObjectCount + " objects";
        }
        Iterator<String> it = this.labels.iterator();
        while (it.hasNext()) {
            str2 = str2 + '\n' + additionalLinesPrefix + it.next();
        }
        return str2;
    }

    public LeakTraceObject(long j11, @NotNull ObjectType type, @NotNull String className, @NotNull Set<String> labels, @NotNull LeakingStatus leakingStatus, @NotNull String leakingStatusReason, @Nullable Integer num, @Nullable Integer num2) {
        C35645f0.m144277q(type, "type");
        C35645f0.m144277q(className, "className");
        C35645f0.m144277q(labels, "labels");
        C35645f0.m144277q(leakingStatus, "leakingStatus");
        C35645f0.m144277q(leakingStatusReason, "leakingStatusReason");
        this.objectId = j11;
        this.type = type;
        this.className = className;
        this.labels = labels;
        this.leakingStatus = leakingStatus;
        this.leakingStatusReason = leakingStatusReason;
        this.retainedHeapByteSize = num;
        this.retainedObjectCount = num2;
    }

    @NotNull
    public final LeakTraceObject copy(long j11, @NotNull ObjectType type, @NotNull String className, @NotNull Set<String> labels, @NotNull LeakingStatus leakingStatus, @NotNull String leakingStatusReason, @Nullable Integer num, @Nullable Integer num2) {
        C35645f0.m144277q(type, "type");
        C35645f0.m144277q(className, "className");
        C35645f0.m144277q(labels, "labels");
        C35645f0.m144277q(leakingStatus, "leakingStatus");
        C35645f0.m144277q(leakingStatusReason, "leakingStatusReason");
        return new LeakTraceObject(j11, type, className, labels, leakingStatus, leakingStatusReason, num, num2);
    }
}
