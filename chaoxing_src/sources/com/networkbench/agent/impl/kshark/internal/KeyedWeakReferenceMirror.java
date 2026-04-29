package com.networkbench.agent.impl.kshark.internal;

import com.networkbench.agent.impl.kshark.HeapField;
import com.networkbench.agent.impl.kshark.HeapObject;
import com.networkbench.agent.impl.kshark.HeapValue;
import com.networkbench.agent.impl.kshark.ValueHolder;
import kotlin.TypeCastException;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class KeyedWeakReferenceMirror {

    @NotNull
    public static final Companion Companion = new Companion(null);
    private static final String UNKNOWN_LEGACY = "Unknown (legacy)";

    @NotNull
    private final String description;
    private final boolean hasReferent;
    private final boolean isRetained;

    @NotNull
    private final String key;

    @NotNull
    private final ValueHolder.ReferenceHolder referent;

    @Nullable
    private final Long retainedDurationMillis;

    @Nullable
    private final Long watchDurationMillis;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KeyedWeakReferenceMirror fromInstance(@NotNull HeapObject.HeapInstance weakRef, @Nullable Long l11) {
            Long lValueOf;
            String asJavaString;
            HeapValue value;
            C35645f0.m144277q(weakRef, "weakRef");
            String instanceClassName = weakRef.getInstanceClassName();
            Long lValueOf2 = null;
            if (l11 != null) {
                long jLongValue = l11.longValue();
                HeapField heapField = weakRef.get(instanceClassName, "watchUptimeMillis");
                if (heapField == null) {
                    C35645f0.m144253L();
                }
                Long asLong = heapField.getValue().getAsLong();
                if (asLong == null) {
                    C35645f0.m144253L();
                }
                lValueOf = Long.valueOf(jLongValue - asLong.longValue());
            } else {
                lValueOf = null;
            }
            if (l11 != null) {
                HeapField heapField2 = weakRef.get(instanceClassName, "retainedUptimeMillis");
                if (heapField2 == null) {
                    C35645f0.m144253L();
                }
                Long asLong2 = heapField2.getValue().getAsLong();
                if (asLong2 == null) {
                    C35645f0.m144253L();
                }
                long jLongValue2 = asLong2.longValue();
                long jLongValue3 = -1;
                if (jLongValue2 != -1) {
                    jLongValue3 = l11.longValue() - jLongValue2;
                }
                lValueOf2 = Long.valueOf(jLongValue3);
            }
            Long l12 = lValueOf2;
            HeapField heapField3 = weakRef.get(instanceClassName, "key");
            if (heapField3 == null) {
                C35645f0.m144253L();
            }
            String asJavaString2 = heapField3.getValue().readAsJavaString();
            if (asJavaString2 == null) {
                C35645f0.m144253L();
            }
            HeapField heapField4 = weakRef.get(instanceClassName, "description");
            if (heapField4 == null) {
                heapField4 = weakRef.get(instanceClassName, "name");
            }
            if (heapField4 == null || (value = heapField4.getValue()) == null || (asJavaString = value.readAsJavaString()) == null) {
                asJavaString = KeyedWeakReferenceMirror.UNKNOWN_LEGACY;
            }
            String str = asJavaString;
            HeapField heapField5 = weakRef.get("java.lang.ref.Reference", "referent");
            if (heapField5 == null) {
                C35645f0.m144253L();
            }
            ValueHolder holder = heapField5.getValue().getHolder();
            if (holder != null) {
                return new KeyedWeakReferenceMirror((ValueHolder.ReferenceHolder) holder, asJavaString2, str, lValueOf, l12);
            }
            throw new TypeCastException("null cannot be cast to non-null type com.networkbench.agent.impl.kshark.ValueHolder.ReferenceHolder");
        }
    }

    public KeyedWeakReferenceMirror(@NotNull ValueHolder.ReferenceHolder referent, @NotNull String key, @NotNull String description, @Nullable Long l11, @Nullable Long l12) {
        C35645f0.m144277q(referent, "referent");
        C35645f0.m144277q(key, "key");
        C35645f0.m144277q(description, "description");
        this.referent = referent;
        this.key = key;
        this.description = description;
        this.watchDurationMillis = l11;
        this.retainedDurationMillis = l12;
        this.hasReferent = referent.getValue() != 0;
        this.isRetained = l12 == null || l12 == null || l12.longValue() != -1;
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    public final boolean getHasReferent() {
        return this.hasReferent;
    }

    @NotNull
    public final String getKey() {
        return this.key;
    }

    @NotNull
    public final ValueHolder.ReferenceHolder getReferent() {
        return this.referent;
    }

    @Nullable
    public final Long getRetainedDurationMillis() {
        return this.retainedDurationMillis;
    }

    @Nullable
    public final Long getWatchDurationMillis() {
        return this.watchDurationMillis;
    }

    public final boolean isRetained() {
        return this.isRetained;
    }
}
