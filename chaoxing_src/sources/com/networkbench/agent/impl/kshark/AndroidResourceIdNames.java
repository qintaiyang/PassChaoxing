package com.networkbench.agent.impl.kshark;

import com.networkbench.agent.impl.kshark.HeapObject;
import com.networkbench.agent.impl.kshark.HprofRecord;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.C35632j1;
import kotlin.Pair;
import kotlin.TypeCastException;
import kotlin.collections.C35384i0;
import kotlin.collections.C35407q;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.sequences.SequencesKt___SequencesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38930o;
import p563f2.C32947a;
import q50.InterfaceC39199a;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class AndroidResourceIdNames {

    @NotNull
    public static final Companion Companion = new Companion(null);
    public static final int FIRST_APP_RESOURCE_ID = 2130771968;
    public static final int RESOURCE_ID_TYPE_ITERATOR = 65536;
    private static volatile AndroidResourceIdNames holderField;
    private final String[] names;
    private final int[] resourceIds;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Companion {
        private Companion() {
        }

        public final void resetForTests$shark() {
            AndroidResourceIdNames.holderField = null;
        }

        public final synchronized void saveToMemory(@NotNull InterfaceC39210l<? super Integer, String> getResourceTypeName, @NotNull InterfaceC39210l<? super Integer, String> getResourceEntryName) {
            try {
                C35645f0.m144277q(getResourceTypeName, "getResourceTypeName");
                C35645f0.m144277q(getResourceEntryName, "getResourceEntryName");
                if (AndroidResourceIdNames.holderField != null) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                Integer numFindIdTypeResourceIdStart = findIdTypeResourceIdStart(getResourceTypeName);
                if (numFindIdTypeResourceIdStart != null) {
                    int iIntValue = numFindIdTypeResourceIdStart.intValue();
                    while (true) {
                        String strInvoke = getResourceEntryName.invoke(Integer.valueOf(iIntValue));
                        if (strInvoke == null) {
                            break;
                        }
                        arrayList.add(C35632j1.m144207a(Integer.valueOf(iIntValue), strInvoke));
                        iIntValue++;
                    }
                }
                ArrayList arrayList2 = new ArrayList(C35384i0.m142570d0(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(Integer.valueOf(((Number) ((Pair) it.next()).getFirst()).intValue()));
                }
                int[] iArrM143283Z5 = C35411r0.m143283Z5(arrayList2);
                ArrayList arrayList3 = new ArrayList(C35384i0.m142570d0(arrayList, 10));
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    arrayList3.add((String) ((Pair) it2.next()).getSecond());
                }
                Object[] array = arrayList3.toArray(new String[0]);
                if (array == null) {
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
                }
                AndroidResourceIdNames.holderField = new AndroidResourceIdNames(iArrM143283Z5, (String[]) array, null);
            } catch (Throwable th2) {
                throw th2;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final Integer findIdTypeResourceIdStart(InterfaceC39210l<? super Integer, String> interfaceC39210l) {
            int i11 = AndroidResourceIdNames.FIRST_APP_RESOURCE_ID;
            while (true) {
                String strInvoke = interfaceC39210l.invoke(Integer.valueOf(i11));
                if (strInvoke == null) {
                    return null;
                }
                if (strInvoke.hashCode() == 3355 && strInvoke.equals("id")) {
                    return Integer.valueOf(i11);
                }
                i11 += 65536;
            }
        }

        @Nullable
        public final AndroidResourceIdNames readFromHeap(@NotNull final HeapGraph graph) {
            C35645f0.m144277q(graph, "graph");
            GraphContext context = graph.getContext();
            String name = AndroidResourceIdNames.class.getName();
            C35645f0.m144268h(name, "AndroidResourceIdNames::class.java.name");
            return (AndroidResourceIdNames) context.getOrPut(name, new InterfaceC39199a<AndroidResourceIdNames>() { // from class: com.networkbench.agent.impl.kshark.AndroidResourceIdNames$Companion$readFromHeap$1
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // q50.InterfaceC39199a
                @Nullable
                public final AndroidResourceIdNames invoke() {
                    String className = AndroidResourceIdNames.class.getName();
                    HeapGraph heapGraph = graph;
                    C35645f0.m144268h(className, "className");
                    HeapObject.HeapClass heapClassFindClassByName = heapGraph.findClassByName(className);
                    DefaultConstructorMarker defaultConstructorMarker = null;
                    if (heapClassFindClassByName != null) {
                        HeapField heapField = heapClassFindClassByName.get("holderField");
                        if (heapField == null) {
                            C35645f0.m144253L();
                        }
                        HeapObject.HeapInstance valueAsInstance = heapField.getValueAsInstance();
                        if (valueAsInstance != null) {
                            System.out.println((Object) valueAsInstance.getInstanceClassName());
                            for (HeapField heapField2 : valueAsInstance.readFields()) {
                                System.out.println((Object) (heapField2.getName() + C32947a.f126952h + heapField2.getValue().getHolder()));
                            }
                            HeapField heapField3 = valueAsInstance.get(className, "resourceIds");
                            if (heapField3 == null) {
                                C35645f0.m144253L();
                            }
                            HeapObject.HeapPrimitiveArray valueAsPrimitiveArray = heapField3.getValueAsPrimitiveArray();
                            if (valueAsPrimitiveArray == null) {
                                C35645f0.m144253L();
                            }
                            HprofRecord.HeapDumpRecord.ObjectRecord.PrimitiveArrayDumpRecord record = valueAsPrimitiveArray.readRecord();
                            if (record == null) {
                                throw new TypeCastException("null cannot be cast to non-null type com.networkbench.agent.impl.kshark.HprofRecord.HeapDumpRecord.ObjectRecord.PrimitiveArrayDumpRecord.IntArrayDump");
                            }
                            int[] array = ((HprofRecord.HeapDumpRecord.ObjectRecord.PrimitiveArrayDumpRecord.IntArrayDump) record).getArray();
                            HeapField heapField4 = valueAsInstance.get(className, "names");
                            if (heapField4 == null) {
                                C35645f0.m144253L();
                            }
                            HeapObject.HeapObjectArray valueAsObjectArray = heapField4.getValueAsObjectArray();
                            if (valueAsObjectArray == null) {
                                C35645f0.m144253L();
                            }
                            Object[] array2 = SequencesKt___SequencesKt.m149335I3(SequencesKt___SequencesKt.m149353N1(valueAsObjectArray.readElements(), new InterfaceC39210l<HeapValue, String>() { // from class: com.networkbench.agent.impl.kshark.AndroidResourceIdNames$Companion$readFromHeap$1$1$1$names$1
                                @Override // q50.InterfaceC39210l
                                @NotNull
                                public final String invoke(@NotNull HeapValue it) {
                                    C35645f0.m144277q(it, "it");
                                    String asJavaString = it.readAsJavaString();
                                    if (asJavaString == null) {
                                        C35645f0.m144253L();
                                    }
                                    return asJavaString;
                                }
                            })).toArray(new String[0]);
                            if (array2 != null) {
                                return new AndroidResourceIdNames(array, (String[]) array2, defaultConstructorMarker);
                            }
                            throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
                        }
                    }
                    return null;
                }
            });
        }

        @InterfaceC38930o
        private static /* synthetic */ void getHolderField$annotations() {
        }
    }

    private AndroidResourceIdNames(int[] iArr, String[] strArr) {
        this.resourceIds = iArr;
        this.names = strArr;
    }

    public /* synthetic */ AndroidResourceIdNames(int[] iArr, String[] strArr, DefaultConstructorMarker defaultConstructorMarker) {
        this(iArr, strArr);
    }

    @Nullable
    public final String get(int i11) {
        int iM142881J = C35407q.m142881J(this.resourceIds, i11, 0, 0, 6, null);
        if (iM142881J >= 0) {
            return this.names[iM142881J];
        }
        return null;
    }
}
