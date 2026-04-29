package androidx.room;

import androidx.annotation.RestrictTo;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.C35487h2;
import kotlin.collections.AbstractC35366c1;
import kotlin.collections.C35378g0;
import kotlin.collections.C35381h0;
import kotlin.collections.C35384i0;
import kotlin.collections.C35396m0;
import kotlin.collections.C35411r0;
import kotlin.collections.C35421u1;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38930o;
import q50.InterfaceC39210l;
import q50.InterfaceC39215q;
import y50.C41568l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nAmbiguousColumnResolver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AmbiguousColumnResolver.kt\nandroidx/room/AmbiguousColumnResolver\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,273:1\n37#2:274\n36#2,3:275\n37#2:300\n36#2,3:301\n1#3:278\n13402#4,2:279\n13467#4,3:281\n13467#4,2:284\n11158#4:286\n11493#4,2:287\n11495#4:291\n13469#4:292\n11158#4:306\n11493#4,2:307\n11495#4:311\n1863#5,2:289\n1734#5,3:293\n1557#5:296\n1628#5,3:297\n1863#5,2:304\n295#5,2:309\n*S KotlinDebug\n*F\n+ 1 AmbiguousColumnResolver.kt\nandroidx/room/AmbiguousColumnResolver\n*L\n65#1:274\n65#1:275,3\n171#1:300\n171#1:301,3\n102#1:279,2\n104#1:281,3\n113#1:284,2\n138#1:286\n138#1:287,2\n138#1:291\n113#1:292\n120#1:306\n120#1:307,2\n120#1:311\n140#1:289,2\n161#1:293,3\n171#1:296\n171#1:297,3\n208#1:304,2\n122#1:309,2\n*E\n"})
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class AmbiguousColumnResolver {

    @NotNull
    public static final AmbiguousColumnResolver INSTANCE = new AmbiguousColumnResolver();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Match {

        @NotNull
        private final List<Integer> resultIndices;

        @NotNull
        private final C41568l resultRange;

        public Match(@NotNull C41568l resultRange, @NotNull List<Integer> resultIndices) {
            C35645f0.m144276p(resultRange, "resultRange");
            C35645f0.m144276p(resultIndices, "resultIndices");
            this.resultRange = resultRange;
            this.resultIndices = resultIndices;
        }

        @NotNull
        public final List<Integer> getResultIndices() {
            return this.resultIndices;
        }

        @NotNull
        public final C41568l getResultRange() {
            return this.resultRange;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class ResultColumn {
        private final int index;

        @NotNull
        private final String name;

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ResultColumn)) {
                return false;
            }
            ResultColumn resultColumn = (ResultColumn) obj;
            return C35645f0.m144267g(this.name, resultColumn.name) && this.index == resultColumn.index;
        }

        public ResultColumn(@NotNull String name, int i11) {
            C35645f0.m144276p(name, "name");
            this.name = name;
            this.index = i11;
        }

        public static /* synthetic */ ResultColumn copy$default(ResultColumn resultColumn, String str, int i11, int i12, Object obj) {
            if ((i12 & 1) != 0) {
                str = resultColumn.name;
            }
            if ((i12 & 2) != 0) {
                i11 = resultColumn.index;
            }
            return resultColumn.copy(str, i11);
        }

        @NotNull
        public final String component1() {
            return this.name;
        }

        public final int component2() {
            return this.index;
        }

        @NotNull
        public final ResultColumn copy(@NotNull String name, int i11) {
            C35645f0.m144276p(name, "name");
            return new ResultColumn(name, i11);
        }

        public final int getIndex() {
            return this.index;
        }

        @NotNull
        public final String getName() {
            return this.name;
        }

        public int hashCode() {
            return (this.name.hashCode() * 31) + this.index;
        }

        @NotNull
        public String toString() {
            return "ResultColumn(name=" + this.name + ", index=" + this.index + ')';
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Solution implements Comparable<Solution> {

        @NotNull
        public static final Companion Companion = new Companion(null);

        @NotNull
        private static final Solution NO_SOLUTION = new Solution(C35381h0.m142535J(), Integer.MAX_VALUE, Integer.MAX_VALUE);
        private final int coverageOffset;

        @NotNull
        private final List<Match> matches;
        private final int overlaps;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @InterfaceC35673t0({"SMAP\nAmbiguousColumnResolver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AmbiguousColumnResolver.kt\nandroidx/room/AmbiguousColumnResolver$Solution$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,273:1\n1#2:274\n1782#3,3:275\n1863#3,2:278\n1785#3:280\n*S KotlinDebug\n*F\n+ 1 AmbiguousColumnResolver.kt\nandroidx/room/AmbiguousColumnResolver$Solution$Companion\n*L\n252#1:275,3\n254#1:278,2\n252#1:280\n*E\n"})
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            @NotNull
            public final Solution build(@NotNull List<Match> matches) {
                C35645f0.m144276p(matches, "matches");
                List<Match> list = matches;
                int i11 = 0;
                int iM168204h = 0;
                for (Match match : list) {
                    iM168204h += ((match.getResultRange().m168204h() - match.getResultRange().m168203d()) + 1) - match.getResultIndices().size();
                }
                Iterator<T> it = list.iterator();
                if (!it.hasNext()) {
                    throw new NoSuchElementException();
                }
                int iM168203d = ((Match) it.next()).getResultRange().m168203d();
                while (it.hasNext()) {
                    int iM168203d2 = ((Match) it.next()).getResultRange().m168203d();
                    if (iM168203d > iM168203d2) {
                        iM168203d = iM168203d2;
                    }
                }
                Iterator<T> it2 = list.iterator();
                if (!it2.hasNext()) {
                    throw new NoSuchElementException();
                }
                int iM168204h2 = ((Match) it2.next()).getResultRange().m168204h();
                while (it2.hasNext()) {
                    int iM168204h3 = ((Match) it2.next()).getResultRange().m168204h();
                    if (iM168204h2 < iM168204h3) {
                        iM168204h2 = iM168204h3;
                    }
                }
                Iterable c41568l = new C41568l(iM168203d, iM168204h2);
                if (!(c41568l instanceof Collection) || !((Collection) c41568l).isEmpty()) {
                    Iterator it3 = c41568l.iterator();
                    int i12 = 0;
                    while (it3.hasNext()) {
                        int iNextInt = ((AbstractC35366c1) it3).nextInt();
                        Iterator<T> it4 = list.iterator();
                        int i13 = 0;
                        while (true) {
                            if (!it4.hasNext()) {
                                break;
                            }
                            if (((Match) it4.next()).getResultRange().m168211m(iNextInt)) {
                                i13++;
                            }
                            if (i13 > 1) {
                                i12++;
                                if (i12 < 0) {
                                    C35381h0.m142552a0();
                                }
                            }
                        }
                    }
                    i11 = i12;
                }
                return new Solution(matches, iM168204h, i11);
            }

            @NotNull
            public final Solution getNO_SOLUTION() {
                return Solution.NO_SOLUTION;
            }
        }

        public Solution(@NotNull List<Match> matches, int i11, int i12) {
            C35645f0.m144276p(matches, "matches");
            this.matches = matches;
            this.coverageOffset = i11;
            this.overlaps = i12;
        }

        @Override // java.lang.Comparable
        public int compareTo(@NotNull Solution other) {
            C35645f0.m144276p(other, "other");
            int iM144280t = C35645f0.m144280t(this.overlaps, other.overlaps);
            return iM144280t != 0 ? iM144280t : C35645f0.m144280t(this.coverageOffset, other.coverageOffset);
        }

        public final int getCoverageOffset() {
            return this.coverageOffset;
        }

        @NotNull
        public final List<Match> getMatches() {
            return this.matches;
        }

        public final int getOverlaps() {
            return this.overlaps;
        }
    }

    private final void rabinKarpSearch(List<ResultColumn> list, String[] strArr, InterfaceC39215q<? super Integer, ? super Integer, ? super List<ResultColumn>, C35487h2> interfaceC39215q) {
        int i11 = 0;
        int iHashCode = 0;
        for (String str : strArr) {
            iHashCode += str.hashCode();
        }
        int length = strArr.length;
        Iterator<T> it = list.subList(0, length).iterator();
        int iHashCode2 = 0;
        while (it.hasNext()) {
            iHashCode2 += ((ResultColumn) it.next()).getName().hashCode();
        }
        while (true) {
            if (iHashCode == iHashCode2) {
                interfaceC39215q.invoke(Integer.valueOf(i11), Integer.valueOf(length), list.subList(i11, length));
            }
            int i12 = i11 + 1;
            int i13 = length + 1;
            if (i13 > list.size()) {
                return;
            }
            iHashCode2 = (iHashCode2 - list.get(i11).getName().hashCode()) + list.get(length).getName().hashCode();
            i11 = i12;
            length = i13;
        }
    }

    @InterfaceC38930o
    @NotNull
    public static final int[][] resolve(@NotNull List<String> resultColumns, @NotNull String[][] mappings) {
        C35645f0.m144276p(resultColumns, "resultColumns");
        C35645f0.m144276p(mappings, "mappings");
        return resolve((String[]) resultColumns.toArray(new String[0]), mappings);
    }

    public static /* synthetic */ void dfs$default(AmbiguousColumnResolver ambiguousColumnResolver, List list, List list2, int i11, InterfaceC39210l interfaceC39210l, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            list2 = new ArrayList();
        }
        if ((i12 & 4) != 0) {
            i11 = 0;
        }
        ambiguousColumnResolver.dfs(list, list2, i11, interfaceC39210l);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C35487h2 resolve$lambda$16$lambda$15(List list, int i11, List indices) {
        C35645f0.m144276p(indices, "indices");
        List list2 = indices;
        Iterator it = list2.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        int iIntValue = ((Number) it.next()).intValue();
        while (it.hasNext()) {
            int iIntValue2 = ((Number) it.next()).intValue();
            if (iIntValue > iIntValue2) {
                iIntValue = iIntValue2;
            }
        }
        Iterator it2 = list2.iterator();
        if (!it2.hasNext()) {
            throw new NoSuchElementException();
        }
        int iIntValue3 = ((Number) it2.next()).intValue();
        while (it2.hasNext()) {
            int iIntValue4 = ((Number) it2.next()).intValue();
            if (iIntValue3 < iIntValue4) {
                iIntValue3 = iIntValue4;
            }
        }
        ((List) list.get(i11)).add(new Match(new C41568l(iIntValue, iIntValue3), indices));
        return C35487h2.f133515a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C35487h2 resolve$lambda$16$lambda$7(String[] strArr, List list, int i11, int i12, int i13, List resultColumnsSublist) {
        Object next;
        C35645f0.m144276p(resultColumnsSublist, "resultColumnsSublist");
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            Iterator it = resultColumnsSublist.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (C35645f0.m144267g(str, ((ResultColumn) next).component1())) {
                    break;
                }
            }
            ResultColumn resultColumn = (ResultColumn) next;
            if (resultColumn == null) {
                return C35487h2.f133515a;
            }
            arrayList.add(Integer.valueOf(resultColumn.getIndex()));
        }
        ((List) list.get(i11)).add(new Match(new C41568l(i12, i13 - 1), arrayList));
        return C35487h2.f133515a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [T, androidx.room.AmbiguousColumnResolver$Solution] */
    public static final C35487h2 resolve$lambda$19(Ref.ObjectRef objectRef, List it) {
        C35645f0.m144276p(it, "it");
        ?? Build = Solution.Companion.build(it);
        if (Build.compareTo((Solution) objectRef.element) < 0) {
            objectRef.element = Build;
        }
        return C35487h2.f133515a;
    }

    private AmbiguousColumnResolver() {
    }

    private final <T> void dfs(List<? extends List<? extends T>> list, List<T> list2, int i11, InterfaceC39210l<? super List<? extends T>, C35487h2> interfaceC39210l) {
        if (i11 == list.size()) {
            interfaceC39210l.invoke(C35411r0.m143288a6(list2));
            return;
        }
        Iterator<T> it = list.get(i11).iterator();
        while (it.hasNext()) {
            list2.add(it.next());
            INSTANCE.dfs(list, list2, i11 + 1, interfaceC39210l);
            list2.remove(C35381h0.m142537L(list2));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [T, androidx.room.AmbiguousColumnResolver$Solution] */
    @InterfaceC38930o
    @NotNull
    public static final int[][] resolve(@NotNull String[] resultColumns, @NotNull String[][] mappings) {
        C35645f0.m144276p(resultColumns, "resultColumns");
        C35645f0.m144276p(mappings, "mappings");
        int length = resultColumns.length;
        for (int i11 = 0; i11 < length; i11++) {
            String strSubstring = resultColumns[i11];
            if (strSubstring.charAt(0) == '`' && strSubstring.charAt(strSubstring.length() - 1) == '`') {
                strSubstring = strSubstring.substring(1, strSubstring.length() - 1);
                C35645f0.m144275o(strSubstring, "substring(...)");
            }
            String lowerCase = strSubstring.toLowerCase(Locale.ROOT);
            C35645f0.m144275o(lowerCase, "toLowerCase(...)");
            resultColumns[i11] = lowerCase;
        }
        int length2 = mappings.length;
        for (int i12 = 0; i12 < length2; i12++) {
            int length3 = mappings[i12].length;
            for (int i13 = 0; i13 < length3; i13++) {
                String[] strArr = mappings[i12];
                String lowerCase2 = strArr[i13].toLowerCase(Locale.ROOT);
                C35645f0.m144275o(lowerCase2, "toLowerCase(...)");
                strArr[i13] = lowerCase2;
            }
        }
        Set setM143429d = C35421u1.m143429d();
        for (String[] strArr2 : mappings) {
            C35396m0.m142731u0(setM143429d, strArr2);
        }
        Set setM143426a = C35421u1.m143426a(setM143429d);
        List listM142515j = C35378g0.m142515j();
        int length4 = resultColumns.length;
        int i14 = 0;
        int i15 = 0;
        while (i14 < length4) {
            String str = resultColumns[i14];
            int i16 = i15 + 1;
            if (setM143426a.contains(str)) {
                listM142515j.add(new ResultColumn(str, i15));
            }
            i14++;
            i15 = i16;
        }
        List<ResultColumn> listM142507b = C35378g0.m142507b(listM142515j);
        int length5 = mappings.length;
        final ArrayList arrayList = new ArrayList(length5);
        for (int i17 = 0; i17 < length5; i17++) {
            arrayList.add(new ArrayList());
        }
        int length6 = mappings.length;
        int i18 = 0;
        final int i19 = 0;
        while (i18 < length6) {
            final String[] strArr3 = mappings[i18];
            int i21 = i19 + 1;
            INSTANCE.rabinKarpSearch(listM142507b, strArr3, new InterfaceC39215q() { // from class: androidx.room.a
                @Override // q50.InterfaceC39215q
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return AmbiguousColumnResolver.resolve$lambda$16$lambda$7(strArr3, arrayList, i19, ((Integer) obj).intValue(), ((Integer) obj2).intValue(), (List) obj3);
                }
            });
            if (((List) arrayList.get(i19)).isEmpty()) {
                ArrayList arrayList2 = new ArrayList(strArr3.length);
                for (String str2 : strArr3) {
                    List listM142515j2 = C35378g0.m142515j();
                    for (ResultColumn resultColumn : listM142507b) {
                        if (C35645f0.m144267g(str2, resultColumn.getName())) {
                            listM142515j2.add(Integer.valueOf(resultColumn.getIndex()));
                        }
                    }
                    List listM142507b2 = C35378g0.m142507b(listM142515j2);
                    if (!listM142507b2.isEmpty()) {
                        arrayList2.add(listM142507b2);
                    } else {
                        throw new IllegalStateException(("Column " + str2 + " not found in result").toString());
                    }
                }
                dfs$default(INSTANCE, arrayList2, null, 0, new InterfaceC39210l() { // from class: androidx.room.b
                    @Override // q50.InterfaceC39210l
                    public final Object invoke(Object obj) {
                        return AmbiguousColumnResolver.resolve$lambda$16$lambda$15(arrayList, i19, (List) obj);
                    }
                }, 6, null);
            }
            i18++;
            i19 = i21;
        }
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (((List) it.next()).isEmpty()) {
                    throw new IllegalStateException("Failed to find matches for all mappings");
                }
            }
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = Solution.Companion.getNO_SOLUTION();
        dfs$default(INSTANCE, arrayList, null, 0, new InterfaceC39210l() { // from class: androidx.room.c
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return AmbiguousColumnResolver.resolve$lambda$19(objectRef, (List) obj);
            }
        }, 6, null);
        List<Match> matches = ((Solution) objectRef.element).getMatches();
        ArrayList arrayList3 = new ArrayList(C35384i0.m142570d0(matches, 10));
        Iterator<T> it2 = matches.iterator();
        while (it2.hasNext()) {
            arrayList3.add(C35411r0.m143283Z5(((Match) it2.next()).getResultIndices()));
        }
        return (int[][]) arrayList3.toArray(new int[0][]);
    }
}
