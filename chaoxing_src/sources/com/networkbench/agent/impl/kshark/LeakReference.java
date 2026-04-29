package com.networkbench.agent.impl.kshark;

import com.networkbench.agent.impl.kshark.LeakTraceElement;
import com.networkbench.agent.impl.kshark.LeakTraceReference;
import java.io.Serializable;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class LeakReference implements Serializable {

    @NotNull
    public static final Companion Companion = new Companion(null);
    private static final long serialVersionUID = 2028550902155599651L;
    private final String name;
    private final LeakTraceElement.Type type;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LeakTraceElement.Type.values().length];
            $EnumSwitchMapping$0 = iArr;
            iArr[LeakTraceElement.Type.INSTANCE_FIELD.ordinal()] = 1;
            iArr[LeakTraceElement.Type.STATIC_FIELD.ordinal()] = 2;
            iArr[LeakTraceElement.Type.LOCAL.ordinal()] = 3;
            iArr[LeakTraceElement.Type.ARRAY_ENTRY.ordinal()] = 4;
        }
    }

    @NotNull
    public final LeakTraceReference fromV20(@NotNull LeakTraceObject originObject) {
        LeakTraceReference.ReferenceType referenceType;
        C35645f0.m144277q(originObject, "originObject");
        LeakTraceElement.Type type = this.type;
        if (type == null) {
            C35645f0.m144253L();
        }
        int i11 = WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
        if (i11 == 1) {
            referenceType = LeakTraceReference.ReferenceType.INSTANCE_FIELD;
        } else if (i11 == 2) {
            referenceType = LeakTraceReference.ReferenceType.STATIC_FIELD;
        } else if (i11 == 3) {
            referenceType = LeakTraceReference.ReferenceType.LOCAL;
        } else {
            if (i11 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            referenceType = LeakTraceReference.ReferenceType.ARRAY_ENTRY;
        }
        String className = originObject.getClassName();
        String str = this.name;
        if (str == null) {
            C35645f0.m144253L();
        }
        return new LeakTraceReference(originObject, referenceType, className, str);
    }
}
