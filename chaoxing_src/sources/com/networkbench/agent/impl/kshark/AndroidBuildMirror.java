package com.networkbench.agent.impl.kshark;

import com.networkbench.agent.impl.kshark.HeapObject;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class AndroidBuildMirror {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    private final String manufacturer;
    private final int sdkInt;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final AndroidBuildMirror fromHeapGraph(@NotNull final HeapGraph graph) {
            C35645f0.m144277q(graph, "graph");
            GraphContext context = graph.getContext();
            String name = AndroidBuildMirror.class.getName();
            C35645f0.m144268h(name, "com.networkbench.agent.i…ldMirror::class.java.name");
            return (AndroidBuildMirror) context.getOrPut(name, new InterfaceC39199a<AndroidBuildMirror>() { // from class: com.networkbench.agent.impl.kshark.AndroidBuildMirror$Companion$fromHeapGraph$1
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // q50.InterfaceC39199a
                @NotNull
                public final AndroidBuildMirror invoke() {
                    HeapObject.HeapClass heapClassFindClassByName = graph.findClassByName("android.os.Build");
                    if (heapClassFindClassByName == null) {
                        C35645f0.m144253L();
                    }
                    HeapObject.HeapClass heapClassFindClassByName2 = graph.findClassByName("android.os.Build$VERSION");
                    if (heapClassFindClassByName2 == null) {
                        C35645f0.m144253L();
                    }
                    HeapField heapField = heapClassFindClassByName.get("MANUFACTURER");
                    if (heapField == null) {
                        C35645f0.m144253L();
                    }
                    String asJavaString = heapField.getValue().readAsJavaString();
                    if (asJavaString == null) {
                        C35645f0.m144253L();
                    }
                    HeapField heapField2 = heapClassFindClassByName2.get("SDK_INT");
                    if (heapField2 == null) {
                        C35645f0.m144253L();
                    }
                    Integer asInt = heapField2.getValue().getAsInt();
                    if (asInt == null) {
                        C35645f0.m144253L();
                    }
                    return new AndroidBuildMirror(asJavaString, asInt.intValue());
                }
            });
        }
    }

    public AndroidBuildMirror(@NotNull String manufacturer, int i11) {
        C35645f0.m144277q(manufacturer, "manufacturer");
        this.manufacturer = manufacturer;
        this.sdkInt = i11;
    }

    @NotNull
    public final String getManufacturer() {
        return this.manufacturer;
    }

    public final int getSdkInt() {
        return this.sdkInt;
    }
}
