package com.networkbench.agent.impl.kshark;

import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.C35632j1;
import kotlin.Pair;
import kotlin.collections.C35381h0;
import kotlin.collections.C35384i0;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.sequences.InterfaceC36625m;
import kotlin.sequences.SequencesKt___SequencesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class HeapAnalysisSuccess extends HeapAnalysis {

    @NotNull
    public static final Companion Companion = new Companion(null);
    private static final long serialVersionUID = 130453013437459642L;
    private final long analysisDurationMillis;

    @NotNull
    private final List<ApplicationLeak> applicationLeaks;
    private final long createdAtTimeMillis;
    private final long dumpDurationMillis;

    @NotNull
    private final File heapDumpFile;

    @NotNull
    private final List<LibraryLeak> libraryLeaks;

    @NotNull
    private final Map<String, String> metadata;

    @NotNull
    private final List<LeakTraceObject> unreachableObjects;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final HeapAnalysisSuccess upgradeFrom20Deserialized(@NotNull HeapAnalysisSuccess fromV20) {
            C35645f0.m144277q(fromV20, "fromV20");
            List<ApplicationLeak> applicationLeaks = fromV20.getApplicationLeaks();
            ArrayList arrayList = new ArrayList(C35384i0.m142570d0(applicationLeaks, 10));
            Iterator<T> it = applicationLeaks.iterator();
            while (it.hasNext()) {
                arrayList.add(((ApplicationLeak) it.next()).leakTraceFromV20$shark());
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj : arrayList) {
                String signature = ((LeakTrace) obj).getSignature();
                Object arrayList2 = linkedHashMap.get(signature);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                    linkedHashMap.put(signature, arrayList2);
                }
                ((List) arrayList2).add(obj);
            }
            Collection collectionValues = linkedHashMap.values();
            ArrayList arrayList3 = new ArrayList(C35384i0.m142570d0(collectionValues, 10));
            Iterator it2 = collectionValues.iterator();
            while (it2.hasNext()) {
                arrayList3.add(new ApplicationLeak((List) it2.next()));
            }
            List<LibraryLeak> libraryLeaks = fromV20.getLibraryLeaks();
            ArrayList arrayList4 = new ArrayList(C35384i0.m142570d0(libraryLeaks, 10));
            for (LibraryLeak libraryLeak : libraryLeaks) {
                arrayList4.add(C35632j1.m144207a(libraryLeak, libraryLeak.leakTraceFromV20$shark()));
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Object obj2 : arrayList4) {
                String signature2 = ((LeakTrace) ((Pair) obj2).getSecond()).getSignature();
                Object arrayList5 = linkedHashMap2.get(signature2);
                if (arrayList5 == null) {
                    arrayList5 = new ArrayList();
                    linkedHashMap2.put(signature2, arrayList5);
                }
                ((List) arrayList5).add(obj2);
            }
            Collection<List> collectionValues2 = linkedHashMap2.values();
            ArrayList arrayList6 = new ArrayList(C35384i0.m142570d0(collectionValues2, 10));
            for (List list : collectionValues2) {
                LibraryLeak libraryLeak2 = (LibraryLeak) ((Pair) C35411r0.m143185G2(list)).getFirst();
                ReferencePattern pattern = libraryLeak2.getPattern();
                String description = libraryLeak2.getDescription();
                List list2 = list;
                ArrayList arrayList7 = new ArrayList(C35384i0.m142570d0(list2, 10));
                Iterator it3 = list2.iterator();
                while (it3.hasNext()) {
                    arrayList7.add((LeakTrace) ((Pair) it3.next()).getSecond());
                }
                arrayList6.add(new LibraryLeak(arrayList7, pattern, description));
            }
            return new HeapAnalysisSuccess(fromV20.getHeapDumpFile(), fromV20.getCreatedAtTimeMillis(), 0L, fromV20.getAnalysisDurationMillis(), fromV20.getMetadata(), arrayList3, arrayList6, C35381h0.m142535J(), 4, null);
        }
    }

    public /* synthetic */ HeapAnalysisSuccess(File file, long j11, long j12, long j13, Map map, List list, List list2, List list3, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(file, j11, (i11 & 4) != 0 ? -1L : j12, j13, map, list, list2, list3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HeapAnalysisSuccess(@NotNull File heapDumpFile, long j11, long j12, long j13, @NotNull Map<String, String> metadata, @NotNull List<ApplicationLeak> applicationLeaks, @NotNull List<LibraryLeak> libraryLeaks, @NotNull List<LeakTraceObject> unreachableObjects) {
        super(null);
        C35645f0.m144277q(heapDumpFile, "heapDumpFile");
        C35645f0.m144277q(metadata, "metadata");
        C35645f0.m144277q(applicationLeaks, "applicationLeaks");
        C35645f0.m144277q(libraryLeaks, "libraryLeaks");
        C35645f0.m144277q(unreachableObjects, "unreachableObjects");
        this.heapDumpFile = heapDumpFile;
        this.createdAtTimeMillis = j11;
        this.dumpDurationMillis = j12;
        this.analysisDurationMillis = j13;
        this.metadata = metadata;
        this.applicationLeaks = applicationLeaks;
        this.libraryLeaks = libraryLeaks;
        this.unreachableObjects = unreachableObjects;
    }

    public static /* synthetic */ HeapAnalysisSuccess copy$default(HeapAnalysisSuccess heapAnalysisSuccess, File file, long j11, long j12, long j13, Map map, List list, List list2, List list3, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            file = heapAnalysisSuccess.getHeapDumpFile();
        }
        if ((i11 & 2) != 0) {
            j11 = heapAnalysisSuccess.getCreatedAtTimeMillis();
        }
        if ((i11 & 4) != 0) {
            j12 = heapAnalysisSuccess.getDumpDurationMillis();
        }
        if ((i11 & 8) != 0) {
            j13 = heapAnalysisSuccess.getAnalysisDurationMillis();
        }
        if ((i11 & 16) != 0) {
            map = heapAnalysisSuccess.metadata;
        }
        if ((i11 & 32) != 0) {
            list = heapAnalysisSuccess.applicationLeaks;
        }
        if ((i11 & 64) != 0) {
            list2 = heapAnalysisSuccess.libraryLeaks;
        }
        if ((i11 & 128) != 0) {
            list3 = heapAnalysisSuccess.unreachableObjects;
        }
        long j14 = j13;
        long j15 = j12;
        return heapAnalysisSuccess.copy(file, j11, j15, j14, map, list, list2, list3);
    }

    @NotNull
    public final Map<String, String> component5() {
        return this.metadata;
    }

    @NotNull
    public final List<ApplicationLeak> component6() {
        return this.applicationLeaks;
    }

    @NotNull
    public final List<LibraryLeak> component7() {
        return this.libraryLeaks;
    }

    @NotNull
    public final List<LeakTraceObject> component8() {
        return this.unreachableObjects;
    }

    @NotNull
    public final HeapAnalysisSuccess copy(@NotNull File heapDumpFile, long j11, long j12, long j13, @NotNull Map<String, String> metadata, @NotNull List<ApplicationLeak> applicationLeaks, @NotNull List<LibraryLeak> libraryLeaks, @NotNull List<LeakTraceObject> unreachableObjects) {
        C35645f0.m144277q(heapDumpFile, "heapDumpFile");
        C35645f0.m144277q(metadata, "metadata");
        C35645f0.m144277q(applicationLeaks, "applicationLeaks");
        C35645f0.m144277q(libraryLeaks, "libraryLeaks");
        C35645f0.m144277q(unreachableObjects, "unreachableObjects");
        return new HeapAnalysisSuccess(heapDumpFile, j11, j12, j13, metadata, applicationLeaks, libraryLeaks, unreachableObjects);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HeapAnalysisSuccess)) {
            return false;
        }
        HeapAnalysisSuccess heapAnalysisSuccess = (HeapAnalysisSuccess) obj;
        return C35645f0.m144267g(getHeapDumpFile(), heapAnalysisSuccess.getHeapDumpFile()) && getCreatedAtTimeMillis() == heapAnalysisSuccess.getCreatedAtTimeMillis() && getDumpDurationMillis() == heapAnalysisSuccess.getDumpDurationMillis() && getAnalysisDurationMillis() == heapAnalysisSuccess.getAnalysisDurationMillis() && C35645f0.m144267g(this.metadata, heapAnalysisSuccess.metadata) && C35645f0.m144267g(this.applicationLeaks, heapAnalysisSuccess.applicationLeaks) && C35645f0.m144267g(this.libraryLeaks, heapAnalysisSuccess.libraryLeaks) && C35645f0.m144267g(this.unreachableObjects, heapAnalysisSuccess.unreachableObjects);
    }

    @NotNull
    public final InterfaceC36625m<Leak> getAllLeaks() {
        return SequencesKt___SequencesKt.m149378T2(C35411r0.m143174E1(this.applicationLeaks), C35411r0.m143174E1(this.libraryLeaks));
    }

    @Override // com.networkbench.agent.impl.kshark.HeapAnalysis
    public long getAnalysisDurationMillis() {
        return this.analysisDurationMillis;
    }

    @NotNull
    public final List<ApplicationLeak> getApplicationLeaks() {
        return this.applicationLeaks;
    }

    @Override // com.networkbench.agent.impl.kshark.HeapAnalysis
    public long getCreatedAtTimeMillis() {
        return this.createdAtTimeMillis;
    }

    @Override // com.networkbench.agent.impl.kshark.HeapAnalysis
    public long getDumpDurationMillis() {
        return this.dumpDurationMillis;
    }

    @Override // com.networkbench.agent.impl.kshark.HeapAnalysis
    @NotNull
    public File getHeapDumpFile() {
        return this.heapDumpFile;
    }

    @NotNull
    public final List<LibraryLeak> getLibraryLeaks() {
        return this.libraryLeaks;
    }

    @NotNull
    public final Map<String, String> getMetadata() {
        return this.metadata;
    }

    @NotNull
    public final List<LeakTraceObject> getUnreachableObjects() {
        return this.unreachableObjects;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("====================================\nHEAP ANALYSIS RESULT\n====================================\n");
        sb2.append(this.applicationLeaks.size());
        sb2.append(" APPLICATION LEAKS\n\nReferences underlined with \"~~~\" are likely causes.\nLearn more at https://squ.re/leaks.\n");
        String string = "";
        sb2.append(this.applicationLeaks.isEmpty() ? "" : "\n" + C35411r0.m143370r3(this.applicationLeaks, "\n\n", null, null, 0, null, null, 62, null) + "\n");
        sb2.append("====================================\n");
        sb2.append(this.libraryLeaks.size());
        sb2.append(" LIBRARY LEAKS\n\nA Library Leak is a leak caused by a known bug in 3rd party code that you do not have control over.\nSee https://square.github.io/leakcanary/fundamentals-how-leakcanary-works/#4-categorizing-leaks\n");
        sb2.append(this.libraryLeaks.isEmpty() ? "" : "\n" + C35411r0.m143370r3(this.libraryLeaks, "\n\n", null, null, 0, null, null, 62, null) + "\n");
        sb2.append("====================================\n");
        sb2.append(this.unreachableObjects.size());
        sb2.append(" UNREACHABLE OBJECTS\n\nAn unreachable object is still in memory but LeakCanary could not find a strong reference path\nfrom GC roots.\n");
        sb2.append(this.unreachableObjects.isEmpty() ? "" : "\n" + C35411r0.m143370r3(this.unreachableObjects, "\n\n", null, null, 0, null, null, 62, null) + "\n");
        sb2.append("====================================\nMETADATA\n\nPlease include this in bug reports and Stack Overflow questions.\n");
        if (!this.metadata.isEmpty()) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append("\n");
            Map<String, String> map = this.metadata;
            ArrayList arrayList = new ArrayList(map.size());
            for (Map.Entry<String, String> entry : map.entrySet()) {
                arrayList.add(entry.getKey() + ": " + entry.getValue());
            }
            sb3.append(C35411r0.m143370r3(arrayList, "\n", null, null, 0, null, null, 62, null));
            string = sb3.toString();
        }
        sb2.append(string);
        sb2.append("\nAnalysis duration: ");
        sb2.append(getAnalysisDurationMillis());
        sb2.append(" ms\nHeap dump file path: ");
        sb2.append(getHeapDumpFile().getAbsolutePath());
        sb2.append("\nHeap dump timestamp: ");
        sb2.append(getCreatedAtTimeMillis());
        sb2.append("\nHeap dump duration: ");
        sb2.append(getDumpDurationMillis() != -1 ? getDumpDurationMillis() + " ms" : "Unknown");
        sb2.append("\n====================================");
        return sb2.toString();
    }

    @NotNull
    public final File component1() {
        return getHeapDumpFile();
    }

    public final long component2() {
        return getCreatedAtTimeMillis();
    }

    public final long component3() {
        return getDumpDurationMillis();
    }

    public final long component4() {
        return getAnalysisDurationMillis();
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        File heapDumpFile = getHeapDumpFile();
        int iHashCode5 = 0;
        if (heapDumpFile != null) {
            iHashCode = heapDumpFile.hashCode();
        } else {
            iHashCode = 0;
        }
        long createdAtTimeMillis = getCreatedAtTimeMillis();
        int i11 = ((iHashCode * 31) + ((int) (createdAtTimeMillis ^ (createdAtTimeMillis >>> 32)))) * 31;
        long dumpDurationMillis = getDumpDurationMillis();
        int i12 = (i11 + ((int) (dumpDurationMillis ^ (dumpDurationMillis >>> 32)))) * 31;
        long analysisDurationMillis = getAnalysisDurationMillis();
        int i13 = (i12 + ((int) (analysisDurationMillis ^ (analysisDurationMillis >>> 32)))) * 31;
        Map<String, String> map = this.metadata;
        if (map != null) {
            iHashCode2 = map.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i14 = (i13 + iHashCode2) * 31;
        List<ApplicationLeak> list = this.applicationLeaks;
        if (list != null) {
            iHashCode3 = list.hashCode();
        } else {
            iHashCode3 = 0;
        }
        int i15 = (i14 + iHashCode3) * 31;
        List<LibraryLeak> list2 = this.libraryLeaks;
        if (list2 != null) {
            iHashCode4 = list2.hashCode();
        } else {
            iHashCode4 = 0;
        }
        int i16 = (i15 + iHashCode4) * 31;
        List<LeakTraceObject> list3 = this.unreachableObjects;
        if (list3 != null) {
            iHashCode5 = list3.hashCode();
        }
        return i16 + iHashCode5;
    }
}
