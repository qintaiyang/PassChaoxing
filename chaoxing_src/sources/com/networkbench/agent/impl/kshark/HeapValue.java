package com.networkbench.agent.impl.kshark;

import com.networkbench.agent.impl.kshark.HeapObject;
import com.networkbench.agent.impl.kshark.ValueHolder;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class HeapValue {

    @NotNull
    private final HeapGraph graph;

    @NotNull
    private final ValueHolder holder;

    public HeapValue(@NotNull HeapGraph graph, @NotNull ValueHolder holder) {
        C35645f0.m144277q(graph, "graph");
        C35645f0.m144277q(holder, "holder");
        this.graph = graph;
        this.holder = holder;
    }

    @Nullable
    public final Boolean getAsBoolean() {
        ValueHolder valueHolder = this.holder;
        if (valueHolder instanceof ValueHolder.BooleanHolder) {
            return Boolean.valueOf(((ValueHolder.BooleanHolder) valueHolder).getValue());
        }
        return null;
    }

    @Nullable
    public final Byte getAsByte() {
        ValueHolder valueHolder = this.holder;
        if (valueHolder instanceof ValueHolder.ByteHolder) {
            return Byte.valueOf(((ValueHolder.ByteHolder) valueHolder).getValue());
        }
        return null;
    }

    @Nullable
    public final Character getAsChar() {
        ValueHolder valueHolder = this.holder;
        if (valueHolder instanceof ValueHolder.CharHolder) {
            return Character.valueOf(((ValueHolder.CharHolder) valueHolder).getValue());
        }
        return null;
    }

    @Nullable
    public final Double getAsDouble() {
        ValueHolder valueHolder = this.holder;
        if (valueHolder instanceof ValueHolder.DoubleHolder) {
            return Double.valueOf(((ValueHolder.DoubleHolder) valueHolder).getValue());
        }
        return null;
    }

    @Nullable
    public final Float getAsFloat() {
        ValueHolder valueHolder = this.holder;
        if (valueHolder instanceof ValueHolder.FloatHolder) {
            return Float.valueOf(((ValueHolder.FloatHolder) valueHolder).getValue());
        }
        return null;
    }

    @Nullable
    public final Integer getAsInt() {
        ValueHolder valueHolder = this.holder;
        if (valueHolder instanceof ValueHolder.IntHolder) {
            return Integer.valueOf(((ValueHolder.IntHolder) valueHolder).getValue());
        }
        return null;
    }

    @Nullable
    public final Long getAsLong() {
        ValueHolder valueHolder = this.holder;
        if (valueHolder instanceof ValueHolder.LongHolder) {
            return Long.valueOf(((ValueHolder.LongHolder) valueHolder).getValue());
        }
        return null;
    }

    @Nullable
    public final Long getAsNonNullObjectId() {
        ValueHolder valueHolder = this.holder;
        if (!(valueHolder instanceof ValueHolder.ReferenceHolder) || ((ValueHolder.ReferenceHolder) valueHolder).isNull()) {
            return null;
        }
        return Long.valueOf(((ValueHolder.ReferenceHolder) this.holder).getValue());
    }

    @Nullable
    public final HeapObject getAsObject() {
        ValueHolder valueHolder = this.holder;
        if (!(valueHolder instanceof ValueHolder.ReferenceHolder) || ((ValueHolder.ReferenceHolder) valueHolder).isNull()) {
            return null;
        }
        return this.graph.findObjectById(((ValueHolder.ReferenceHolder) this.holder).getValue());
    }

    @Nullable
    public final Long getAsObjectId() {
        ValueHolder valueHolder = this.holder;
        if (valueHolder instanceof ValueHolder.ReferenceHolder) {
            return Long.valueOf(((ValueHolder.ReferenceHolder) valueHolder).getValue());
        }
        return null;
    }

    @Nullable
    public final Short getAsShort() {
        ValueHolder valueHolder = this.holder;
        if (valueHolder instanceof ValueHolder.ShortHolder) {
            return Short.valueOf(((ValueHolder.ShortHolder) valueHolder).getValue());
        }
        return null;
    }

    @NotNull
    public final HeapGraph getGraph() {
        return this.graph;
    }

    @NotNull
    public final ValueHolder getHolder() {
        return this.holder;
    }

    public final boolean isNonNullReference() {
        ValueHolder valueHolder = this.holder;
        return (valueHolder instanceof ValueHolder.ReferenceHolder) && !((ValueHolder.ReferenceHolder) valueHolder).isNull();
    }

    public final boolean isNullReference() {
        ValueHolder valueHolder = this.holder;
        return (valueHolder instanceof ValueHolder.ReferenceHolder) && ((ValueHolder.ReferenceHolder) valueHolder).isNull();
    }

    @Nullable
    public final String readAsJavaString() {
        HeapObject heapObjectFindObjectByIdOrNull;
        HeapObject.HeapInstance asInstance;
        ValueHolder valueHolder = this.holder;
        if (!(valueHolder instanceof ValueHolder.ReferenceHolder) || ((ValueHolder.ReferenceHolder) valueHolder).isNull() || (heapObjectFindObjectByIdOrNull = this.graph.findObjectByIdOrNull(((ValueHolder.ReferenceHolder) this.holder).getValue())) == null || (asInstance = heapObjectFindObjectByIdOrNull.getAsInstance()) == null) {
            return null;
        }
        return asInstance.readAsJavaString();
    }
}
