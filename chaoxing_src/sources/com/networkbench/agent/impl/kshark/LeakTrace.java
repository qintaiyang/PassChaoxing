package com.networkbench.agent.impl.kshark;

import com.networkbench.agent.impl.kshark.GcRoot;
import com.networkbench.agent.impl.kshark.LeakTraceObject;
import com.networkbench.agent.impl.kshark.LeakTraceReference;
import com.networkbench.agent.impl.kshark.internal.StringsKt;
import com.xiaomi.mipush.sdk.Constants;
import io.noties.markwon.ext.latex.C34207e;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.C35378g0;
import kotlin.collections.C35381h0;
import kotlin.collections.C35384i0;
import kotlin.collections.C35402o0;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.sequences.InterfaceC36625m;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.C36670g0;
import kotlin.text.C36680l0;
import kotlin.text.C36707z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class LeakTrace implements Serializable {

    @NotNull
    public static final Companion Companion = new Companion(null);
    public static final char ZERO_WIDTH_SPACE = 8203;
    private static final long serialVersionUID = -6315725584154386429L;
    private final List<LeakTraceElement> elements;

    @NotNull
    private final GcRootType gcRootType;

    @NotNull
    private final LeakTraceObject leakingObject;

    @NotNull
    private final List<LeakTraceReference> referencePath;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String getNextElementString(LeakTrace leakTrace, LeakTraceReference leakTraceReference, int i11, boolean z11) {
            String str;
            if (leakTraceReference.getReferenceType() == LeakTraceReference.ReferenceType.STATIC_FIELD) {
                str = " static";
            } else {
                str = "";
            }
            String str2 = "    ↓" + str + C34207e.f129636e + leakTraceReference.getOwningClassSimpleName() + '.' + leakTraceReference.getReferenceDisplayName();
            if (z11 && leakTrace.referencePathElementIsSuspect(i11)) {
                int iM150149X3 = C36680l0.m150149X3(str2, '.', 0, false, 6, null) + 1;
                int length = str2.length() - iM150149X3;
                return "\n│" + str2 + "\n│" + C36670g0.m149940v2(" ", iM150149X3) + C36670g0.m149940v2(Constants.WAVE_SEPARATOR, length);
            }
            return "\n│" + str2;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum GcRootType {
        JNI_GLOBAL("Global variable in native code"),
        JNI_LOCAL("Local variable in native code"),
        JAVA_FRAME("Java local variable"),
        NATIVE_STACK("Input or output parameters in native code"),
        STICKY_CLASS("System class"),
        THREAD_BLOCK("Thread block"),
        MONITOR_USED("Monitor (anything that called the wait() or notify() methods, or that is synchronized.)"),
        THREAD_OBJECT("Thread object"),
        JNI_MONITOR("Root JNI monitor");


        @NotNull
        public static final Companion Companion = new Companion(null);

        @NotNull
        private final String description;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @NotNull
            public final GcRootType fromGcRoot(@NotNull GcRoot gcRoot) {
                C35645f0.m144277q(gcRoot, "gcRoot");
                if (gcRoot instanceof GcRoot.JniGlobal) {
                    return GcRootType.JNI_GLOBAL;
                }
                if (gcRoot instanceof GcRoot.JniLocal) {
                    return GcRootType.JNI_LOCAL;
                }
                if (gcRoot instanceof GcRoot.JavaFrame) {
                    return GcRootType.JAVA_FRAME;
                }
                if (gcRoot instanceof GcRoot.NativeStack) {
                    return GcRootType.NATIVE_STACK;
                }
                if (gcRoot instanceof GcRoot.StickyClass) {
                    return GcRootType.STICKY_CLASS;
                }
                if (gcRoot instanceof GcRoot.ThreadBlock) {
                    return GcRootType.THREAD_BLOCK;
                }
                if (gcRoot instanceof GcRoot.MonitorUsed) {
                    return GcRootType.MONITOR_USED;
                }
                if (gcRoot instanceof GcRoot.ThreadObject) {
                    return GcRootType.THREAD_OBJECT;
                }
                if (gcRoot instanceof GcRoot.JniMonitor) {
                    return GcRootType.JNI_MONITOR;
                }
                throw new IllegalStateException("Unexpected gc root " + gcRoot);
            }
        }

        @NotNull
        public final String getDescription() {
            return this.description;
        }

        GcRootType(String str) {
            this.description = str;
        }
    }

    @NotNull
    public final String toSimplePathString() {
        return leakTraceAsString(false);
    }

    @NotNull
    public String toString() {
        return leakTraceAsString(true);
    }

    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LeakTraceObject.LeakingStatus.values().length];
            $EnumSwitchMapping$0 = iArr;
            iArr[LeakTraceObject.LeakingStatus.UNKNOWN.ordinal()] = 1;
            iArr[LeakTraceObject.LeakingStatus.NOT_LEAKING.ordinal()] = 2;
        }
    }

    public LeakTrace(@NotNull GcRootType gcRootType, @NotNull List<LeakTraceReference> referencePath, @NotNull LeakTraceObject leakingObject) {
        C35645f0.m144277q(gcRootType, "gcRootType");
        C35645f0.m144277q(referencePath, "referencePath");
        C35645f0.m144277q(leakingObject, "leakingObject");
        this.gcRootType = gcRootType;
        this.referencePath = referencePath;
        this.leakingObject = leakingObject;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LeakTrace copy$default(LeakTrace leakTrace, GcRootType gcRootType, List list, LeakTraceObject leakTraceObject, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            gcRootType = leakTrace.gcRootType;
        }
        if ((i11 & 2) != 0) {
            list = leakTrace.referencePath;
        }
        if ((i11 & 4) != 0) {
            leakTraceObject = leakTrace.leakingObject;
        }
        return leakTrace.copy(gcRootType, list, leakTraceObject);
    }

    private final String leakTraceAsString(boolean z11) {
        String strM150560v = C36707z.m150560v("\n        ┬───\n        │ GC Root: " + this.gcRootType.getDescription() + "\n        │\n      ");
        int i11 = 0;
        for (Object obj : this.referencePath) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                C35381h0.m142553b0();
            }
            LeakTraceReference leakTraceReference = (LeakTraceReference) obj;
            LeakTraceObject originObject = leakTraceReference.getOriginObject();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(strM150560v + "\n");
            sb2.append(originObject.toString$shark("├─ ", "│    ", z11, (i11 == 0 && this.gcRootType == GcRootType.JAVA_FRAME) ? "thread" : originObject.getTypeName()));
            strM150560v = sb2.toString() + Companion.getNextElementString(this, leakTraceReference, i11, z11);
            i11 = i12;
        }
        return (strM150560v + "\n") + LeakTraceObject.toString$shark$default(this.leakingObject, "╰→ ", "\u200b     ", z11, null, 8, null);
    }

    @NotNull
    public final GcRootType component1() {
        return this.gcRootType;
    }

    @NotNull
    public final List<LeakTraceReference> component2() {
        return this.referencePath;
    }

    @NotNull
    public final LeakTraceObject component3() {
        return this.leakingObject;
    }

    @NotNull
    public final LeakTrace copy(@NotNull GcRootType gcRootType, @NotNull List<LeakTraceReference> referencePath, @NotNull LeakTraceObject leakingObject) {
        C35645f0.m144277q(gcRootType, "gcRootType");
        C35645f0.m144277q(referencePath, "referencePath");
        C35645f0.m144277q(leakingObject, "leakingObject");
        return new LeakTrace(gcRootType, referencePath, leakingObject);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LeakTrace)) {
            return false;
        }
        LeakTrace leakTrace = (LeakTrace) obj;
        return C35645f0.m144267g(this.gcRootType, leakTrace.gcRootType) && C35645f0.m144267g(this.referencePath, leakTrace.referencePath) && C35645f0.m144267g(this.leakingObject, leakTrace.leakingObject);
    }

    @NotNull
    public final LeakTrace fromV20$shark(@Nullable Integer num) {
        List listM142535J;
        List<LeakTraceElement> list = this.elements;
        if (list == null) {
            C35645f0.m144253L();
        }
        GcRootType gcRootTypeGcRootTypeFromV20 = ((LeakTraceElement) C35411r0.m143185G2(list)).gcRootTypeFromV20();
        if (this.elements.isEmpty()) {
            listM142535J = C35381h0.m142535J();
        } else {
            List<LeakTraceElement> listSubList = this.elements.subList(0, C35381h0.m142537L(r0) - 1);
            ArrayList arrayList = new ArrayList(C35384i0.m142570d0(listSubList, 10));
            Iterator<T> it = listSubList.iterator();
            while (it.hasNext()) {
                arrayList.add(((LeakTraceElement) it.next()).referencePathElementFromV20());
            }
            listM142535J = arrayList;
        }
        return new LeakTrace(gcRootTypeGcRootTypeFromV20, listM142535J, ((LeakTraceElement) C35411r0.m143385u3(this.elements)).originObjectFromV20());
    }

    @NotNull
    public final GcRootType getGcRootType() {
        return this.gcRootType;
    }

    @NotNull
    public final LeakTraceObject getLeakingObject() {
        return this.leakingObject;
    }

    @NotNull
    public final List<LeakTraceReference> getReferencePath() {
        return this.referencePath;
    }

    @Nullable
    public final Integer getRetainedHeapByteSize() {
        List listM142517l = C35378g0.m142517l(this.leakingObject);
        List<LeakTraceReference> list = this.referencePath;
        ArrayList arrayList = new ArrayList(C35384i0.m142570d0(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((LeakTraceReference) it.next()).getOriginObject());
        }
        List listM143197I4 = C35411r0.m143197I4(listM142517l, arrayList);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : listM143197I4) {
            if (((LeakTraceObject) obj).getLeakingStatus() == LeakTraceObject.LeakingStatus.LEAKING) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            Integer retainedHeapByteSize = ((LeakTraceObject) it2.next()).getRetainedHeapByteSize();
            if (retainedHeapByteSize != null) {
                arrayList3.add(retainedHeapByteSize);
            }
        }
        return (Integer) C35402o0.m142801j1(arrayList3);
    }

    @Nullable
    public final Integer getRetainedObjectCount() {
        List listM142517l = C35378g0.m142517l(this.leakingObject);
        List<LeakTraceReference> list = this.referencePath;
        ArrayList arrayList = new ArrayList(C35384i0.m142570d0(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((LeakTraceReference) it.next()).getOriginObject());
        }
        List listM143197I4 = C35411r0.m143197I4(listM142517l, arrayList);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : listM143197I4) {
            if (((LeakTraceObject) obj).getLeakingStatus() == LeakTraceObject.LeakingStatus.LEAKING) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            Integer retainedObjectCount = ((LeakTraceObject) it2.next()).getRetainedObjectCount();
            if (retainedObjectCount != null) {
                arrayList3.add(retainedObjectCount);
            }
        }
        return (Integer) C35402o0.m142801j1(arrayList3);
    }

    @NotNull
    public final InterfaceC36625m<LeakTraceReference> getSuspectReferenceSubpath() {
        return SequencesKt___SequencesKt.m149364Q0(C35411r0.m143174E1(this.referencePath), new InterfaceC39214p<Integer, LeakTraceReference, Boolean>() { // from class: com.networkbench.agent.impl.kshark.LeakTrace$suspectReferenceSubpath$1
            @Override // q50.InterfaceC39214p
            public /* bridge */ /* synthetic */ Boolean invoke(Integer num, LeakTraceReference leakTraceReference) {
                return Boolean.valueOf(invoke(num.intValue(), leakTraceReference));
            }

            {
                super(2);
            }

            public final boolean invoke(int i11, @NotNull LeakTraceReference leakTraceReference) {
                C35645f0.m144277q(leakTraceReference, "<anonymous parameter 1>");
                return this.this$0.referencePathElementIsSuspect(i11);
            }
        });
    }

    public int hashCode() {
        GcRootType gcRootType = this.gcRootType;
        int iHashCode = (gcRootType != null ? gcRootType.hashCode() : 0) * 31;
        List<LeakTraceReference> list = this.referencePath;
        int iHashCode2 = (iHashCode + (list != null ? list.hashCode() : 0)) * 31;
        LeakTraceObject leakTraceObject = this.leakingObject;
        return iHashCode2 + (leakTraceObject != null ? leakTraceObject.hashCode() : 0);
    }

    public final boolean referencePathElementIsSuspect(int i11) {
        int i12 = WhenMappings.$EnumSwitchMapping$0[this.referencePath.get(i11).getOriginObject().getLeakingStatus().ordinal()];
        if (i12 != 1) {
            if (i12 != 2) {
                return false;
            }
            if (i11 != C35381h0.m142537L(this.referencePath) && this.referencePath.get(i11 + 1).getOriginObject().getLeakingStatus() == LeakTraceObject.LeakingStatus.NOT_LEAKING) {
                return false;
            }
        }
        return true;
    }

    @NotNull
    public final String getSignature() {
        return StringsKt.createSHA1Hash(SequencesKt___SequencesKt.m149329H1(getSuspectReferenceSubpath(), "", null, null, 0, null, new InterfaceC39210l<LeakTraceReference, CharSequence>() { // from class: com.networkbench.agent.impl.kshark.LeakTrace$signature$1
            @Override // q50.InterfaceC39210l
            @NotNull
            public final CharSequence invoke(@NotNull LeakTraceReference element) {
                C35645f0.m144277q(element, "element");
                return element.getOriginObject().getClassName() + element.getReferenceGenericName();
            }
        }, 30, null));
    }
}
