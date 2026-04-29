package com.networkbench.agent.impl.kshark;

import com.networkbench.agent.impl.kshark.LeakTrace;
import com.networkbench.agent.impl.kshark.LeakTraceObject;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TypeCastException;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.C36670g0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class LeakTraceElement implements Serializable {

    @NotNull
    public static final Companion Companion = new Companion(null);
    private static final long serialVersionUID = -6795139831875582552L;
    private final String className;
    private final Holder holder;
    private final Set<String> labels;
    private final LeakNodeStatus leakStatus;
    private final String leakStatusReason;
    private final LeakReference reference;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum Holder {
        OBJECT,
        CLASS,
        THREAD,
        ARRAY
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum Type {
        INSTANCE_FIELD,
        STATIC_FIELD,
        LOCAL,
        ARRAY_ENTRY
    }

    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[Holder.values().length];
            $EnumSwitchMapping$0 = iArr;
            iArr[Holder.OBJECT.ordinal()] = 1;
            iArr[Holder.CLASS.ordinal()] = 2;
            iArr[Holder.THREAD.ordinal()] = 3;
            iArr[Holder.ARRAY.ordinal()] = 4;
            int[] iArr2 = new int[LeakNodeStatus.values().length];
            $EnumSwitchMapping$1 = iArr2;
            iArr2[LeakNodeStatus.NOT_LEAKING.ordinal()] = 1;
            iArr2[LeakNodeStatus.LEAKING.ordinal()] = 2;
            iArr2[LeakNodeStatus.UNKNOWN.ordinal()] = 3;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @NotNull
    public final LeakTrace.GcRootType gcRootTypeFromV20() {
        Set<String> set = this.labels;
        if (set == null) {
            C35645f0.m144253L();
        }
        for (String str : set) {
            if (C36670g0.m149884J2(str, "GC Root: ", false, 2, null)) {
                if (str == null) {
                    throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                }
                String strSubstring = str.substring(9);
                C35645f0.m144268h(strSubstring, "(this as java.lang.String).substring(startIndex)");
                switch (strSubstring.hashCode()) {
                    case -2079721942:
                        if (strSubstring.equals("Local variable in native code")) {
                            return LeakTrace.GcRootType.JNI_LOCAL;
                        }
                        break;
                    case -1999641497:
                        if (strSubstring.equals("System class")) {
                            return LeakTrace.GcRootType.STICKY_CLASS;
                        }
                        break;
                    case -1923413225:
                        if (strSubstring.equals("Thread block")) {
                            return LeakTrace.GcRootType.THREAD_BLOCK;
                        }
                        break;
                    case -1533473118:
                        if (strSubstring.equals("Global variable in native code")) {
                            return LeakTrace.GcRootType.JNI_GLOBAL;
                        }
                        break;
                    case -119811687:
                        if (strSubstring.equals("Input or output parameters in native code")) {
                            return LeakTrace.GcRootType.NATIVE_STACK;
                        }
                        break;
                    case 866528757:
                        if (strSubstring.equals("Thread object")) {
                            return LeakTrace.GcRootType.THREAD_OBJECT;
                        }
                        break;
                    case 896553377:
                        if (strSubstring.equals("Root JNI monitor")) {
                            return LeakTrace.GcRootType.JNI_MONITOR;
                        }
                        break;
                    case 911186223:
                        if (strSubstring.equals("Java local variable")) {
                            return LeakTrace.GcRootType.JAVA_FRAME;
                        }
                        break;
                    case 1262795697:
                        if (strSubstring.equals("Monitor (anything that called the wait() or notify() methods, or that is synchronized.)")) {
                            return LeakTrace.GcRootType.MONITOR_USED;
                        }
                        break;
                }
                throw new IllegalStateException("Unexpected gc root label " + strSubstring);
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    @NotNull
    public final LeakTraceObject originObjectFromV20() {
        LeakTraceObject.ObjectType objectType;
        LeakTraceObject.LeakingStatus leakingStatus;
        Holder holder = this.holder;
        if (holder == null) {
            C35645f0.m144253L();
        }
        int i11 = WhenMappings.$EnumSwitchMapping$0[holder.ordinal()];
        if (i11 == 1) {
            objectType = LeakTraceObject.ObjectType.INSTANCE;
        } else if (i11 == 2) {
            objectType = LeakTraceObject.ObjectType.CLASS;
        } else if (i11 == 3) {
            objectType = LeakTraceObject.ObjectType.INSTANCE;
        } else {
            if (i11 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            objectType = LeakTraceObject.ObjectType.ARRAY;
        }
        LeakTraceObject.ObjectType objectType2 = objectType;
        String str = this.className;
        if (str == null) {
            C35645f0.m144253L();
        }
        Set<String> set = this.labels;
        if (set == null) {
            C35645f0.m144253L();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : set) {
            if (!C36670g0.m149884J2((String) obj, "GC Root: ", false, 2, null)) {
                arrayList.add(obj);
            }
        }
        Set setM143313f6 = C35411r0.m143313f6(arrayList);
        LeakNodeStatus leakNodeStatus = this.leakStatus;
        if (leakNodeStatus == null) {
            C35645f0.m144253L();
        }
        int i12 = WhenMappings.$EnumSwitchMapping$1[leakNodeStatus.ordinal()];
        if (i12 == 1) {
            leakingStatus = LeakTraceObject.LeakingStatus.NOT_LEAKING;
        } else if (i12 == 2) {
            leakingStatus = LeakTraceObject.LeakingStatus.LEAKING;
        } else {
            if (i12 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            leakingStatus = LeakTraceObject.LeakingStatus.UNKNOWN;
        }
        LeakTraceObject.LeakingStatus leakingStatus2 = leakingStatus;
        String str2 = this.leakStatusReason;
        if (str2 == null) {
            C35645f0.m144253L();
        }
        return new LeakTraceObject(0L, objectType2, str, setM143313f6, leakingStatus2, str2, null, null);
    }

    @NotNull
    public final LeakTraceReference referencePathElementFromV20() {
        LeakReference leakReference = this.reference;
        if (leakReference == null) {
            C35645f0.m144253L();
        }
        return leakReference.fromV20(originObjectFromV20());
    }
}
