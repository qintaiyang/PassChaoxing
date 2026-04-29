package androidx.collection;

import androidx.annotation.IntRange;
import java.util.NoSuchElementException;
import junit.framework.C35212b;
import kotlin.C35487h2;
import kotlin.InterfaceC36762y0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38922g;
import p50.InterfaceC38926k;
import q50.InterfaceC39210l;
import q50.InterfaceC39214p;
import q50.InterfaceC39215q;
import y50.C41568l;
import y50.C41577u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nIntList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IntList.kt\nandroidx/collection/IntList\n*L\n1#1,969:1\n253#1,6:970\n279#1,6:976\n253#1,6:982\n75#1:988\n253#1,6:989\n253#1,6:995\n253#1,6:1001\n266#1,6:1007\n279#1,6:1013\n293#1,6:1019\n70#1:1025\n70#1:1026\n266#1,6:1027\n266#1,6:1033\n293#1,6:1039\n70#1:1045\n279#1,6:1046\n293#1,6:1052\n266#1,6:1058\n266#1,6:1064\n253#1,6:1070\n75#1:1076\n467#1,10:1077\n266#1,4:1087\n477#1,9:1091\n271#1:1100\n486#1,2:1101\n467#1,10:1103\n266#1,4:1113\n477#1,9:1117\n271#1:1126\n486#1,2:1127\n467#1,10:1129\n266#1,4:1139\n477#1,9:1143\n271#1:1152\n486#1,2:1153\n467#1,10:1155\n266#1,4:1165\n477#1,9:1169\n271#1:1178\n486#1,2:1179\n467#1,10:1181\n266#1,4:1191\n477#1,9:1195\n271#1:1204\n486#1,2:1205\n*S KotlinDebug\n*F\n+ 1 IntList.kt\nandroidx/collection/IntList\n*L\n96#1:970,6\n110#1:976,6\n122#1:982,6\n135#1:988\n153#1:989,6\n175#1:995,6\n192#1:1001,6\n208#1:1007,6\n225#1:1013,6\n241#1:1019,6\n306#1:1025\n317#1:1026\n343#1:1027,6\n357#1:1033,6\n371#1:1039,6\n397#1:1045\n407#1:1046,6\n420#1:1052,6\n445#1:1058,6\n476#1:1064,6\n494#1:1070,6\n510#1:1076\n-1#1:1077,10\n-1#1:1087,4\n-1#1:1091,9\n-1#1:1100\n-1#1:1101,2\n-1#1:1103,10\n-1#1:1113,4\n-1#1:1117,9\n-1#1:1126\n-1#1:1127,2\n-1#1:1129,10\n-1#1:1139,4\n-1#1:1143,9\n-1#1:1152\n-1#1:1153,2\n-1#1:1155,10\n-1#1:1165,4\n-1#1:1169,9\n-1#1:1178\n-1#1:1179,2\n-1#1:1181,10\n-1#1:1191,4\n-1#1:1195,9\n-1#1:1204\n-1#1:1205,2\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public abstract class IntList {

    @InterfaceC38922g
    public int _size;

    @InterfaceC38922g
    @NotNull
    public int[] content;

    public /* synthetic */ IntList(int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(i11);
    }

    public static /* synthetic */ String joinToString$default(IntList intList, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i11, CharSequence charSequence4, int i12, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: joinToString");
        }
        if ((i12 & 1) != 0) {
            charSequence = ", ";
        }
        if ((i12 & 2) != 0) {
            charSequence2 = "";
        }
        if ((i12 & 4) != 0) {
            charSequence3 = "";
        }
        if ((i12 & 8) != 0) {
            i11 = -1;
        }
        if ((i12 & 16) != 0) {
            charSequence4 = C35212b.f133044f;
        }
        CharSequence charSequence5 = charSequence4;
        CharSequence charSequence6 = charSequence3;
        return intList.joinToString(charSequence, charSequence2, charSequence6, i11, charSequence5);
    }

    public final boolean any() {
        return isNotEmpty();
    }

    public final int count() {
        return this._size;
    }

    public final int first() {
        if (isEmpty()) {
            throw new NoSuchElementException("IntList is empty.");
        }
        return this.content[0];
    }

    @NotNull
    public final C41568l getIndices() {
        return C41577u.m168316W1(0, this._size);
    }

    @InterfaceC38926k
    @NotNull
    public final String joinToString() {
        return joinToString$default(this, null, null, null, 0, null, 31, null);
    }

    public final int last() {
        if (isEmpty()) {
            throw new NoSuchElementException("IntList is empty.");
        }
        return this.content[this._size - 1];
    }

    private IntList(int i11) {
        this.content = i11 == 0 ? IntSetKt.getEmptyIntArray() : new int[i11];
    }

    public final boolean any(@NotNull InterfaceC39210l<? super Integer, Boolean> predicate) {
        C35645f0.m144276p(predicate, "predicate");
        int[] iArr = this.content;
        int i11 = this._size;
        for (int i12 = 0; i12 < i11; i12++) {
            if (predicate.invoke(Integer.valueOf(iArr[i12])).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    public final boolean contains(int i11) {
        int[] iArr = this.content;
        int i12 = this._size;
        for (int i13 = 0; i13 < i12; i13++) {
            if (iArr[i13] == i11) {
                return true;
            }
        }
        return false;
    }

    public final boolean containsAll(@NotNull IntList elements) {
        C35645f0.m144276p(elements, "elements");
        C41568l c41568lM168316W1 = C41577u.m168316W1(0, elements._size);
        int iM168203d = c41568lM168316W1.m168203d();
        int iM168204h = c41568lM168316W1.m168204h();
        if (iM168203d > iM168204h) {
            return true;
        }
        while (contains(elements.get(iM168203d))) {
            if (iM168203d == iM168204h) {
                return true;
            }
            iM168203d++;
        }
        return false;
    }

    public final int count(@NotNull InterfaceC39210l<? super Integer, Boolean> predicate) {
        C35645f0.m144276p(predicate, "predicate");
        int[] iArr = this.content;
        int i11 = this._size;
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            if (predicate.invoke(Integer.valueOf(iArr[i13])).booleanValue()) {
                i12++;
            }
        }
        return i12;
    }

    public final int elementAt(@IntRange(from = 0) int i11) {
        if (i11 >= 0 && i11 < this._size) {
            return this.content[i11];
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Index ");
        sb2.append(i11);
        sb2.append(" must be in 0..");
        sb2.append(this._size - 1);
        throw new IndexOutOfBoundsException(sb2.toString());
    }

    public final int elementAtOrElse(@IntRange(from = 0) int i11, @NotNull InterfaceC39210l<? super Integer, Integer> defaultValue) {
        C35645f0.m144276p(defaultValue, "defaultValue");
        return (i11 < 0 || i11 >= this._size) ? defaultValue.invoke(Integer.valueOf(i11)).intValue() : this.content[i11];
    }

    public boolean equals(@Nullable Object obj) {
        if (obj instanceof IntList) {
            IntList intList = (IntList) obj;
            int i11 = intList._size;
            int i12 = this._size;
            if (i11 == i12) {
                int[] iArr = this.content;
                int[] iArr2 = intList.content;
                C41568l c41568lM168316W1 = C41577u.m168316W1(0, i12);
                int iM168203d = c41568lM168316W1.m168203d();
                int iM168204h = c41568lM168316W1.m168204h();
                if (iM168203d > iM168204h) {
                    return true;
                }
                while (iArr[iM168203d] == iArr2[iM168203d]) {
                    if (iM168203d == iM168204h) {
                        return true;
                    }
                    iM168203d++;
                }
                return false;
            }
        }
        return false;
    }

    public final <R> R fold(R r11, @NotNull InterfaceC39214p<? super R, ? super Integer, ? extends R> operation) {
        C35645f0.m144276p(operation, "operation");
        int[] iArr = this.content;
        int i11 = this._size;
        for (int i12 = 0; i12 < i11; i12++) {
            r11 = operation.invoke(r11, Integer.valueOf(iArr[i12]));
        }
        return r11;
    }

    public final <R> R foldIndexed(R r11, @NotNull InterfaceC39215q<? super Integer, ? super R, ? super Integer, ? extends R> operation) {
        C35645f0.m144276p(operation, "operation");
        int[] iArr = this.content;
        int i11 = this._size;
        for (int i12 = 0; i12 < i11; i12++) {
            R r12 = r11;
            r11 = operation.invoke(Integer.valueOf(i12), r12, Integer.valueOf(iArr[i12]));
        }
        return r11;
    }

    public final <R> R foldRight(R r11, @NotNull InterfaceC39214p<? super Integer, ? super R, ? extends R> operation) {
        C35645f0.m144276p(operation, "operation");
        int[] iArr = this.content;
        int i11 = this._size;
        while (true) {
            i11--;
            if (-1 >= i11) {
                return r11;
            }
            r11 = operation.invoke(Integer.valueOf(iArr[i11]), r11);
        }
    }

    public final <R> R foldRightIndexed(R r11, @NotNull InterfaceC39215q<? super Integer, ? super Integer, ? super R, ? extends R> operation) {
        C35645f0.m144276p(operation, "operation");
        int[] iArr = this.content;
        int i11 = this._size;
        while (true) {
            i11--;
            if (-1 >= i11) {
                return r11;
            }
            r11 = operation.invoke(Integer.valueOf(i11), Integer.valueOf(iArr[i11]), r11);
        }
    }

    public final void forEach(@NotNull InterfaceC39210l<? super Integer, C35487h2> block) {
        C35645f0.m144276p(block, "block");
        int[] iArr = this.content;
        int i11 = this._size;
        for (int i12 = 0; i12 < i11; i12++) {
            block.invoke(Integer.valueOf(iArr[i12]));
        }
    }

    public final void forEachIndexed(@NotNull InterfaceC39214p<? super Integer, ? super Integer, C35487h2> block) {
        C35645f0.m144276p(block, "block");
        int[] iArr = this.content;
        int i11 = this._size;
        for (int i12 = 0; i12 < i11; i12++) {
            block.invoke(Integer.valueOf(i12), Integer.valueOf(iArr[i12]));
        }
    }

    public final void forEachReversed(@NotNull InterfaceC39210l<? super Integer, C35487h2> block) {
        C35645f0.m144276p(block, "block");
        int[] iArr = this.content;
        int i11 = this._size;
        while (true) {
            i11--;
            if (-1 >= i11) {
                return;
            } else {
                block.invoke(Integer.valueOf(iArr[i11]));
            }
        }
    }

    public final void forEachReversedIndexed(@NotNull InterfaceC39214p<? super Integer, ? super Integer, C35487h2> block) {
        C35645f0.m144276p(block, "block");
        int[] iArr = this.content;
        int i11 = this._size;
        while (true) {
            i11--;
            if (-1 >= i11) {
                return;
            } else {
                block.invoke(Integer.valueOf(i11), Integer.valueOf(iArr[i11]));
            }
        }
    }

    public final int get(@IntRange(from = 0) int i11) {
        if (i11 >= 0 && i11 < this._size) {
            return this.content[i11];
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Index ");
        sb2.append(i11);
        sb2.append(" must be in 0..");
        sb2.append(this._size - 1);
        throw new IndexOutOfBoundsException(sb2.toString());
    }

    @IntRange(from = -1)
    public final int getLastIndex() {
        return this._size - 1;
    }

    @IntRange(from = 0)
    public final int getSize() {
        return this._size;
    }

    public int hashCode() {
        int[] iArr = this.content;
        int i11 = this._size;
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            i12 += iArr[i13] * 31;
        }
        return i12;
    }

    public final int indexOf(int i11) {
        int[] iArr = this.content;
        int i12 = this._size;
        for (int i13 = 0; i13 < i12; i13++) {
            if (i11 == iArr[i13]) {
                return i13;
            }
        }
        return -1;
    }

    public final int indexOfFirst(@NotNull InterfaceC39210l<? super Integer, Boolean> predicate) {
        C35645f0.m144276p(predicate, "predicate");
        int[] iArr = this.content;
        int i11 = this._size;
        for (int i12 = 0; i12 < i11; i12++) {
            if (predicate.invoke(Integer.valueOf(iArr[i12])).booleanValue()) {
                return i12;
            }
        }
        return -1;
    }

    public final int indexOfLast(@NotNull InterfaceC39210l<? super Integer, Boolean> predicate) {
        C35645f0.m144276p(predicate, "predicate");
        int[] iArr = this.content;
        int i11 = this._size;
        do {
            i11--;
            if (-1 >= i11) {
                return -1;
            }
        } while (!predicate.invoke(Integer.valueOf(iArr[i11])).booleanValue());
        return i11;
    }

    public final boolean isEmpty() {
        return this._size == 0;
    }

    public final boolean isNotEmpty() {
        return this._size != 0;
    }

    @InterfaceC38926k
    @NotNull
    public final String joinToString(@NotNull CharSequence separator) {
        C35645f0.m144276p(separator, "separator");
        return joinToString$default(this, separator, null, null, 0, null, 30, null);
    }

    public final int lastIndexOf(int i11) {
        int[] iArr = this.content;
        int i12 = this._size;
        do {
            i12--;
            if (-1 >= i12) {
                return -1;
            }
        } while (iArr[i12] != i11);
        return i12;
    }

    public final boolean reversedAny(@NotNull InterfaceC39210l<? super Integer, Boolean> predicate) {
        C35645f0.m144276p(predicate, "predicate");
        int[] iArr = this.content;
        for (int i11 = this._size - 1; -1 < i11; i11--) {
            if (predicate.invoke(Integer.valueOf(iArr[i11])).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    @NotNull
    public String toString() {
        return joinToString$default(this, null, "[", "]", 0, null, 25, null);
    }

    @InterfaceC38926k
    @NotNull
    public final String joinToString(@NotNull CharSequence separator, @NotNull CharSequence prefix) {
        C35645f0.m144276p(separator, "separator");
        C35645f0.m144276p(prefix, "prefix");
        return joinToString$default(this, separator, prefix, null, 0, null, 28, null);
    }

    public final boolean none() {
        return isEmpty();
    }

    public final int first(@NotNull InterfaceC39210l<? super Integer, Boolean> predicate) {
        C35645f0.m144276p(predicate, "predicate");
        int[] iArr = this.content;
        int i11 = this._size;
        for (int i12 = 0; i12 < i11; i12++) {
            int i13 = iArr[i12];
            if (predicate.invoke(Integer.valueOf(i13)).booleanValue()) {
                return i13;
            }
        }
        throw new NoSuchElementException("IntList contains no element matching the predicate.");
    }

    @InterfaceC38926k
    @NotNull
    public final String joinToString(@NotNull CharSequence separator, @NotNull CharSequence prefix, @NotNull CharSequence postfix) {
        C35645f0.m144276p(separator, "separator");
        C35645f0.m144276p(prefix, "prefix");
        C35645f0.m144276p(postfix, "postfix");
        return joinToString$default(this, separator, prefix, postfix, 0, null, 24, null);
    }

    public static /* synthetic */ String joinToString$default(IntList intList, CharSequence separator, CharSequence prefix, CharSequence postfix, int i11, CharSequence truncated, InterfaceC39210l transform, int i12, Object obj) {
        if (obj == null) {
            if ((i12 & 1) != 0) {
                separator = ", ";
            }
            if ((i12 & 2) != 0) {
                prefix = "";
            }
            if ((i12 & 4) != 0) {
                postfix = "";
            }
            if ((i12 & 8) != 0) {
                i11 = -1;
            }
            if ((i12 & 16) != 0) {
                truncated = C35212b.f133044f;
            }
            C35645f0.m144276p(separator, "separator");
            C35645f0.m144276p(prefix, "prefix");
            C35645f0.m144276p(postfix, "postfix");
            C35645f0.m144276p(truncated, "truncated");
            C35645f0.m144276p(transform, "transform");
            StringBuilder sb2 = new StringBuilder();
            sb2.append(prefix);
            int[] iArr = intList.content;
            int i13 = intList._size;
            int i14 = 0;
            while (true) {
                if (i14 < i13) {
                    int i15 = iArr[i14];
                    if (i14 == i11) {
                        sb2.append(truncated);
                        break;
                    }
                    if (i14 != 0) {
                        sb2.append(separator);
                    }
                    sb2.append((CharSequence) transform.invoke(Integer.valueOf(i15)));
                    i14++;
                } else {
                    sb2.append(postfix);
                    break;
                }
            }
            String string = sb2.toString();
            C35645f0.m144275o(string, "StringBuilder().apply(builderAction).toString()");
            return string;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: joinToString");
    }

    @InterfaceC38926k
    @NotNull
    public final String joinToString(@NotNull CharSequence separator, @NotNull CharSequence prefix, @NotNull CharSequence postfix, int i11) {
        C35645f0.m144276p(separator, "separator");
        C35645f0.m144276p(prefix, "prefix");
        C35645f0.m144276p(postfix, "postfix");
        return joinToString$default(this, separator, prefix, postfix, i11, null, 16, null);
    }

    public final int last(@NotNull InterfaceC39210l<? super Integer, Boolean> predicate) {
        int i11;
        C35645f0.m144276p(predicate, "predicate");
        int[] iArr = this.content;
        int i12 = this._size;
        do {
            i12--;
            if (-1 < i12) {
                i11 = iArr[i12];
            } else {
                throw new NoSuchElementException("IntList contains no element matching the predicate.");
            }
        } while (!predicate.invoke(Integer.valueOf(i11)).booleanValue());
        return i11;
    }

    @InterfaceC38926k
    @NotNull
    public final String joinToString(@NotNull CharSequence separator, @NotNull CharSequence prefix, @NotNull CharSequence postfix, int i11, @NotNull CharSequence truncated) {
        C35645f0.m144276p(separator, "separator");
        C35645f0.m144276p(prefix, "prefix");
        C35645f0.m144276p(postfix, "postfix");
        C35645f0.m144276p(truncated, "truncated");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(prefix);
        int[] iArr = this.content;
        int i12 = this._size;
        int i13 = 0;
        while (true) {
            if (i13 < i12) {
                int i14 = iArr[i13];
                if (i13 == i11) {
                    sb2.append(truncated);
                    break;
                }
                if (i13 != 0) {
                    sb2.append(separator);
                }
                sb2.append(i14);
                i13++;
            } else {
                sb2.append(postfix);
                break;
            }
        }
        String string = sb2.toString();
        C35645f0.m144275o(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    @InterfaceC38926k
    @NotNull
    public final String joinToString(@NotNull CharSequence separator, @NotNull CharSequence prefix, @NotNull CharSequence postfix, int i11, @NotNull CharSequence truncated, @NotNull InterfaceC39210l<? super Integer, ? extends CharSequence> transform) {
        C35645f0.m144276p(separator, "separator");
        C35645f0.m144276p(prefix, "prefix");
        C35645f0.m144276p(postfix, "postfix");
        C35645f0.m144276p(truncated, "truncated");
        C35645f0.m144276p(transform, "transform");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(prefix);
        int[] iArr = this.content;
        int i12 = this._size;
        int i13 = 0;
        while (true) {
            if (i13 < i12) {
                int i14 = iArr[i13];
                if (i13 == i11) {
                    sb2.append(truncated);
                    break;
                }
                if (i13 != 0) {
                    sb2.append(separator);
                }
                sb2.append(transform.invoke(Integer.valueOf(i14)));
                i13++;
            } else {
                sb2.append(postfix);
                break;
            }
        }
        String string = sb2.toString();
        C35645f0.m144275o(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    @InterfaceC36762y0
    public static /* synthetic */ void getContent$annotations() {
    }

    @InterfaceC36762y0
    public static /* synthetic */ void get_size$annotations() {
    }

    @InterfaceC38926k
    @NotNull
    public final String joinToString(@NotNull CharSequence separator, @NotNull CharSequence prefix, @NotNull CharSequence postfix, int i11, @NotNull InterfaceC39210l<? super Integer, ? extends CharSequence> transform) {
        C35645f0.m144276p(separator, "separator");
        C35645f0.m144276p(prefix, "prefix");
        C35645f0.m144276p(postfix, "postfix");
        C35645f0.m144276p(transform, "transform");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(prefix);
        int[] iArr = this.content;
        int i12 = this._size;
        int i13 = 0;
        while (true) {
            if (i13 < i12) {
                int i14 = iArr[i13];
                if (i13 == i11) {
                    sb2.append((CharSequence) C35212b.f133044f);
                    break;
                }
                if (i13 != 0) {
                    sb2.append(separator);
                }
                sb2.append(transform.invoke(Integer.valueOf(i14)));
                i13++;
            } else {
                sb2.append(postfix);
                break;
            }
        }
        String string = sb2.toString();
        C35645f0.m144275o(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    @InterfaceC38926k
    @NotNull
    public final String joinToString(@NotNull CharSequence separator, @NotNull CharSequence prefix, @NotNull CharSequence postfix, @NotNull InterfaceC39210l<? super Integer, ? extends CharSequence> transform) {
        C35645f0.m144276p(separator, "separator");
        C35645f0.m144276p(prefix, "prefix");
        C35645f0.m144276p(postfix, "postfix");
        C35645f0.m144276p(transform, "transform");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(prefix);
        int[] iArr = this.content;
        int i11 = this._size;
        int i12 = 0;
        while (true) {
            if (i12 < i11) {
                int i13 = iArr[i12];
                if (i12 == -1) {
                    sb2.append((CharSequence) C35212b.f133044f);
                    break;
                }
                if (i12 != 0) {
                    sb2.append(separator);
                }
                sb2.append(transform.invoke(Integer.valueOf(i13)));
                i12++;
            } else {
                sb2.append(postfix);
                break;
            }
        }
        String string = sb2.toString();
        C35645f0.m144275o(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    @InterfaceC38926k
    @NotNull
    public final String joinToString(@NotNull CharSequence separator, @NotNull CharSequence prefix, @NotNull InterfaceC39210l<? super Integer, ? extends CharSequence> transform) {
        C35645f0.m144276p(separator, "separator");
        C35645f0.m144276p(prefix, "prefix");
        C35645f0.m144276p(transform, "transform");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(prefix);
        int[] iArr = this.content;
        int i11 = this._size;
        int i12 = 0;
        while (true) {
            if (i12 < i11) {
                int i13 = iArr[i12];
                if (i12 == -1) {
                    sb2.append((CharSequence) C35212b.f133044f);
                    break;
                }
                if (i12 != 0) {
                    sb2.append(separator);
                }
                sb2.append(transform.invoke(Integer.valueOf(i13)));
                i12++;
            } else {
                sb2.append((CharSequence) "");
                break;
            }
        }
        String string = sb2.toString();
        C35645f0.m144275o(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    @InterfaceC38926k
    @NotNull
    public final String joinToString(@NotNull CharSequence separator, @NotNull InterfaceC39210l<? super Integer, ? extends CharSequence> transform) {
        C35645f0.m144276p(separator, "separator");
        C35645f0.m144276p(transform, "transform");
        StringBuilder sb2 = new StringBuilder();
        sb2.append((CharSequence) "");
        int[] iArr = this.content;
        int i11 = this._size;
        int i12 = 0;
        while (true) {
            if (i12 < i11) {
                int i13 = iArr[i12];
                if (i12 == -1) {
                    sb2.append((CharSequence) C35212b.f133044f);
                    break;
                }
                if (i12 != 0) {
                    sb2.append(separator);
                }
                sb2.append(transform.invoke(Integer.valueOf(i13)));
                i12++;
            } else {
                sb2.append((CharSequence) "");
                break;
            }
        }
        String string = sb2.toString();
        C35645f0.m144275o(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    @InterfaceC38926k
    @NotNull
    public final String joinToString(@NotNull InterfaceC39210l<? super Integer, ? extends CharSequence> transform) {
        C35645f0.m144276p(transform, "transform");
        StringBuilder sb2 = new StringBuilder();
        sb2.append((CharSequence) "");
        int[] iArr = this.content;
        int i11 = this._size;
        int i12 = 0;
        while (true) {
            if (i12 < i11) {
                int i13 = iArr[i12];
                if (i12 == -1) {
                    sb2.append((CharSequence) C35212b.f133044f);
                    break;
                }
                if (i12 != 0) {
                    sb2.append((CharSequence) ", ");
                }
                sb2.append(transform.invoke(Integer.valueOf(i13)));
                i12++;
            } else {
                sb2.append((CharSequence) "");
                break;
            }
        }
        String string = sb2.toString();
        C35645f0.m144275o(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }
}
