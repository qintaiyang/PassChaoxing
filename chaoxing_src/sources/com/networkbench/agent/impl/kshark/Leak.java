package com.networkbench.agent.impl.kshark;

import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class Leak implements Serializable {

    @NotNull
    public static final Companion Companion = new Companion(null);
    private static final long serialVersionUID = -2287572510360910916L;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private Leak() {
    }

    @NotNull
    public abstract List<LeakTrace> getLeakTraces();

    @NotNull
    public abstract String getShortDescription();

    @NotNull
    public abstract String getSignature();

    public /* synthetic */ Leak(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @NotNull
    public String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        String str2 = "";
        if (getTotalRetainedHeapByteSize() != null) {
            str = getTotalRetainedHeapByteSize() + " bytes retained by leaking objects\n";
        } else {
            str = "";
        }
        sb2.append(str);
        if (getLeakTraces().size() > 1) {
            str2 = "Displaying only 1 leak trace out of " + getLeakTraces().size() + " with the same signature\n";
        }
        sb2.append(str2);
        sb2.append("Signature: ");
        sb2.append(getSignature());
        sb2.append('\n');
        sb2.append((LeakTrace) C35411r0.m143185G2(getLeakTraces()));
        return sb2.toString();
    }

    @Nullable
    public final Integer getTotalRetainedHeapByteSize() {
        if (((LeakTrace) C35411r0.m143185G2(getLeakTraces())).getRetainedHeapByteSize() == null) {
            return null;
        }
        Iterator<T> it = getLeakTraces().iterator();
        int iIntValue = 0;
        while (it.hasNext()) {
            Integer retainedHeapByteSize = ((LeakTrace) it.next()).getRetainedHeapByteSize();
            if (retainedHeapByteSize == null) {
                C35645f0.m144253L();
            }
            iIntValue += retainedHeapByteSize.intValue();
        }
        return Integer.valueOf(iIntValue);
    }

    @Nullable
    public final Integer getTotalRetainedObjectCount() {
        if (((LeakTrace) C35411r0.m143185G2(getLeakTraces())).getRetainedObjectCount() == null) {
            return null;
        }
        Iterator<T> it = getLeakTraces().iterator();
        int iIntValue = 0;
        while (it.hasNext()) {
            Integer retainedObjectCount = ((LeakTrace) it.next()).getRetainedObjectCount();
            if (retainedObjectCount == null) {
                C35645f0.m144253L();
            }
            iIntValue += retainedObjectCount.intValue();
        }
        return Integer.valueOf(iIntValue);
    }
}
