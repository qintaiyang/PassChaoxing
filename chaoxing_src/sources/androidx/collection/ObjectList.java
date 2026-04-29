package androidx.collection;

import androidx.annotation.IntRange;
import java.util.Iterator;
import java.util.List;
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
@InterfaceC35673t0({"SMAP\nObjectList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ObjectList.kt\nandroidx/collection/ObjectList\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1618:1\n305#1,6:1619\n331#1,6:1625\n305#1,6:1633\n305#1,6:1639\n305#1,6:1645\n305#1,6:1651\n305#1,6:1657\n318#1,6:1663\n331#1,6:1669\n345#1,6:1675\n75#1:1681\n75#1:1682\n318#1,6:1683\n318#1,6:1689\n318#1,6:1695\n345#1,6:1701\n75#1:1707\n331#1,6:1708\n75#1:1714\n331#1,6:1715\n345#1,6:1721\n345#1,6:1727\n318#1,6:1733\n305#1,6:1739\n80#1:1745\n1855#2,2:1631\n*S KotlinDebug\n*F\n+ 1 ObjectList.kt\nandroidx/collection/ObjectList\n*L\n101#1:1619,6\n115#1:1625,6\n168#1:1633,6\n186#1:1639,6\n209#1:1645,6\n227#1:1651,6\n244#1:1657,6\n260#1:1663,6\n277#1:1669,6\n293#1:1675,6\n358#1:1681\n369#1:1682\n399#1:1683,6\n405#1:1689,6\n421#1:1695,6\n435#1:1701,6\n461#1:1707\n472#1:1708,6\n483#1:1714\n492#1:1715,6\n509#1:1721,6\n515#1:1727,6\n545#1:1733,6\n576#1:1739,6\n592#1:1745\n157#1:1631,2\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public abstract class ObjectList<E> {

    @InterfaceC38922g
    public int _size;

    @InterfaceC38922g
    @NotNull
    public Object[] content;

    public /* synthetic */ ObjectList(int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(i11);
    }

    public final boolean any() {
        return isNotEmpty();
    }

    @NotNull
    public abstract List<E> asList();

    public final boolean containsAll(@NotNull E[] elements) {
        C35645f0.m144276p(elements, "elements");
        for (E e11 : elements) {
            if (!contains(e11)) {
                return false;
            }
        }
        return true;
    }

    public final int count() {
        return this._size;
    }

    public final E first() {
        if (isEmpty()) {
            throw new NoSuchElementException("ObjectList is empty.");
        }
        return (E) this.content[0];
    }

    @Nullable
    public final E firstOrNull() {
        if (isEmpty()) {
            return null;
        }
        return get(0);
    }

    @NotNull
    public final C41568l getIndices() {
        return C41577u.m168316W1(0, this._size);
    }

    public final int indexOf(E e11) {
        int i11 = 0;
        if (e11 == null) {
            Object[] objArr = this.content;
            int i12 = this._size;
            while (i11 < i12) {
                if (objArr[i11] == null) {
                    return i11;
                }
                i11++;
            }
            return -1;
        }
        Object[] objArr2 = this.content;
        int i13 = this._size;
        while (i11 < i13) {
            if (e11.equals(objArr2[i11])) {
                return i11;
            }
            i11++;
        }
        return -1;
    }

    @InterfaceC38926k
    @NotNull
    public final String joinToString() {
        return joinToString$default(this, null, null, null, 0, null, null, 63, null);
    }

    public final E last() {
        if (isEmpty()) {
            throw new NoSuchElementException("ObjectList is empty.");
        }
        return (E) this.content[this._size - 1];
    }

    public final int lastIndexOf(E e11) {
        if (e11 == null) {
            Object[] objArr = this.content;
            for (int i11 = this._size - 1; -1 < i11; i11--) {
                if (objArr[i11] == null) {
                    return i11;
                }
            }
        } else {
            Object[] objArr2 = this.content;
            for (int i12 = this._size - 1; -1 < i12; i12--) {
                if (e11.equals(objArr2[i12])) {
                    return i12;
                }
            }
        }
        return -1;
    }

    @Nullable
    public final E lastOrNull() {
        if (isEmpty()) {
            return null;
        }
        return (E) this.content[this._size - 1];
    }

    private ObjectList(int i11) {
        this.content = i11 == 0 ? ObjectListKt.EmptyArray : new Object[i11];
    }

    public static /* synthetic */ String joinToString$default(ObjectList objectList, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i11, CharSequence charSequence4, InterfaceC39210l interfaceC39210l, int i12, Object obj) {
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
        if ((i12 & 32) != 0) {
            interfaceC39210l = null;
        }
        CharSequence charSequence5 = charSequence4;
        InterfaceC39210l interfaceC39210l2 = interfaceC39210l;
        return objectList.joinToString(charSequence, charSequence2, charSequence3, i11, charSequence5, interfaceC39210l2);
    }

    public final boolean any(@NotNull InterfaceC39210l<? super E, Boolean> predicate) {
        C35645f0.m144276p(predicate, "predicate");
        Object[] objArr = this.content;
        int i11 = this._size;
        for (int i12 = 0; i12 < i11; i12++) {
            if (predicate.invoke(objArr[i12]).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    public final int count(@NotNull InterfaceC39210l<? super E, Boolean> predicate) {
        C35645f0.m144276p(predicate, "predicate");
        Object[] objArr = this.content;
        int i11 = this._size;
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            if (predicate.invoke(objArr[i13]).booleanValue()) {
                i12++;
            }
        }
        return i12;
    }

    public final E elementAt(@IntRange(from = 0) int i11) {
        if (i11 >= 0 && i11 < this._size) {
            return (E) this.content[i11];
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Index ");
        sb2.append(i11);
        sb2.append(" must be in 0..");
        sb2.append(this._size - 1);
        throw new IndexOutOfBoundsException(sb2.toString());
    }

    public final E elementAtOrElse(@IntRange(from = 0) int i11, @NotNull InterfaceC39210l<? super Integer, ? extends E> defaultValue) {
        C35645f0.m144276p(defaultValue, "defaultValue");
        return (i11 < 0 || i11 >= this._size) ? defaultValue.invoke(Integer.valueOf(i11)) : (E) this.content[i11];
    }

    public boolean equals(@Nullable Object obj) {
        if (obj instanceof ObjectList) {
            ObjectList objectList = (ObjectList) obj;
            int i11 = objectList._size;
            int i12 = this._size;
            if (i11 == i12) {
                Object[] objArr = this.content;
                Object[] objArr2 = objectList.content;
                C41568l c41568lM168316W1 = C41577u.m168316W1(0, i12);
                int iM168203d = c41568lM168316W1.m168203d();
                int iM168204h = c41568lM168316W1.m168204h();
                if (iM168203d > iM168204h) {
                    return true;
                }
                while (C35645f0.m144267g(objArr[iM168203d], objArr2[iM168203d])) {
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

    /* JADX WARN: Type inference failed for: r3v0, types: [E, java.lang.Object] */
    @Nullable
    public final E firstOrNull(@NotNull InterfaceC39210l<? super E, Boolean> predicate) {
        C35645f0.m144276p(predicate, "predicate");
        Object[] objArr = this.content;
        int i11 = this._size;
        for (int i12 = 0; i12 < i11; i12++) {
            ?? r32 = (Object) objArr[i12];
            if (predicate.invoke(r32).booleanValue()) {
                return r32;
            }
        }
        return null;
    }

    public final <R> R fold(R r11, @NotNull InterfaceC39214p<? super R, ? super E, ? extends R> operation) {
        C35645f0.m144276p(operation, "operation");
        Object[] objArr = this.content;
        int i11 = this._size;
        for (int i12 = 0; i12 < i11; i12++) {
            r11 = operation.invoke(r11, objArr[i12]);
        }
        return r11;
    }

    public final <R> R foldIndexed(R r11, @NotNull InterfaceC39215q<? super Integer, ? super R, ? super E, ? extends R> operation) {
        C35645f0.m144276p(operation, "operation");
        Object[] objArr = this.content;
        int i11 = this._size;
        for (int i12 = 0; i12 < i11; i12++) {
            r11 = operation.invoke(Integer.valueOf(i12), r11, objArr[i12]);
        }
        return r11;
    }

    public final <R> R foldRight(R r11, @NotNull InterfaceC39214p<? super E, ? super R, ? extends R> operation) {
        C35645f0.m144276p(operation, "operation");
        Object[] objArr = this.content;
        int i11 = this._size;
        while (true) {
            i11--;
            if (-1 >= i11) {
                return r11;
            }
            r11 = operation.invoke(objArr[i11], r11);
        }
    }

    public final <R> R foldRightIndexed(R r11, @NotNull InterfaceC39215q<? super Integer, ? super E, ? super R, ? extends R> operation) {
        C35645f0.m144276p(operation, "operation");
        Object[] objArr = this.content;
        int i11 = this._size;
        while (true) {
            i11--;
            if (-1 >= i11) {
                return r11;
            }
            r11 = operation.invoke(Integer.valueOf(i11), objArr[i11], r11);
        }
    }

    public final void forEach(@NotNull InterfaceC39210l<? super E, C35487h2> block) {
        C35645f0.m144276p(block, "block");
        Object[] objArr = this.content;
        int i11 = this._size;
        for (int i12 = 0; i12 < i11; i12++) {
            block.invoke(objArr[i12]);
        }
    }

    public final void forEachIndexed(@NotNull InterfaceC39214p<? super Integer, ? super E, C35487h2> block) {
        C35645f0.m144276p(block, "block");
        Object[] objArr = this.content;
        int i11 = this._size;
        for (int i12 = 0; i12 < i11; i12++) {
            block.invoke(Integer.valueOf(i12), objArr[i12]);
        }
    }

    public final void forEachReversed(@NotNull InterfaceC39210l<? super E, C35487h2> block) {
        C35645f0.m144276p(block, "block");
        Object[] objArr = this.content;
        int i11 = this._size;
        while (true) {
            i11--;
            if (-1 >= i11) {
                return;
            } else {
                block.invoke(objArr[i11]);
            }
        }
    }

    public final void forEachReversedIndexed(@NotNull InterfaceC39214p<? super Integer, ? super E, C35487h2> block) {
        C35645f0.m144276p(block, "block");
        Object[] objArr = this.content;
        int i11 = this._size;
        while (true) {
            i11--;
            if (-1 >= i11) {
                return;
            } else {
                block.invoke(Integer.valueOf(i11), objArr[i11]);
            }
        }
    }

    public final E get(@IntRange(from = 0) int i11) {
        if (i11 >= 0 && i11 < this._size) {
            return (E) this.content[i11];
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
        Object[] objArr = this.content;
        int i11 = this._size;
        int iHashCode = 0;
        for (int i12 = 0; i12 < i11; i12++) {
            Object obj = objArr[i12];
            iHashCode += (obj != null ? obj.hashCode() : 0) * 31;
        }
        return iHashCode;
    }

    public final int indexOfFirst(@NotNull InterfaceC39210l<? super E, Boolean> predicate) {
        C35645f0.m144276p(predicate, "predicate");
        Object[] objArr = this.content;
        int i11 = this._size;
        for (int i12 = 0; i12 < i11; i12++) {
            if (predicate.invoke(objArr[i12]).booleanValue()) {
                return i12;
            }
        }
        return -1;
    }

    public final int indexOfLast(@NotNull InterfaceC39210l<? super E, Boolean> predicate) {
        C35645f0.m144276p(predicate, "predicate");
        Object[] objArr = this.content;
        int i11 = this._size;
        do {
            i11--;
            if (-1 >= i11) {
                return -1;
            }
        } while (!predicate.invoke(objArr[i11]).booleanValue());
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
        return joinToString$default(this, separator, null, null, 0, null, null, 62, null);
    }

    public final boolean reversedAny(@NotNull InterfaceC39210l<? super E, Boolean> predicate) {
        C35645f0.m144276p(predicate, "predicate");
        Object[] objArr = this.content;
        for (int i11 = this._size - 1; -1 < i11; i11--) {
            if (predicate.invoke(objArr[i11]).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    @NotNull
    public String toString() {
        return joinToString$default(this, null, "[", "]", 0, null, new InterfaceC39210l<E, CharSequence>(this) { // from class: androidx.collection.ObjectList.toString.1
            final /* synthetic */ ObjectList<E> this$0;

            @Override // q50.InterfaceC39210l
            public /* bridge */ /* synthetic */ CharSequence invoke(Object obj) {
                return invoke((C09861) obj);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
                this.this$0 = this;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // q50.InterfaceC39210l
            @NotNull
            public final CharSequence invoke(E e11) {
                return e11 == this.this$0 ? "(this)" : String.valueOf(e11);
            }
        }, 25, null);
    }

    public final boolean contains(E e11) {
        if (indexOf(e11) >= 0) {
            return true;
        }
        return false;
    }

    public final boolean containsAll(@NotNull List<? extends E> elements) {
        C35645f0.m144276p(elements, "elements");
        int size = elements.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (!contains(elements.get(i11))) {
                return false;
            }
        }
        return true;
    }

    @InterfaceC38926k
    @NotNull
    public final String joinToString(@NotNull CharSequence separator, @NotNull CharSequence prefix) {
        C35645f0.m144276p(separator, "separator");
        C35645f0.m144276p(prefix, "prefix");
        return joinToString$default(this, separator, prefix, null, 0, null, null, 60, null);
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [E, java.lang.Object] */
    @Nullable
    public final E lastOrNull(@NotNull InterfaceC39210l<? super E, Boolean> predicate) {
        ?? r22;
        C35645f0.m144276p(predicate, "predicate");
        Object[] objArr = this.content;
        int i11 = this._size;
        do {
            i11--;
            if (-1 >= i11) {
                return null;
            }
            r22 = (Object) objArr[i11];
        } while (!predicate.invoke(r22).booleanValue());
        return r22;
    }

    public final boolean none() {
        return isEmpty();
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [E, java.lang.Object] */
    public final E first(@NotNull InterfaceC39210l<? super E, Boolean> predicate) {
        C35645f0.m144276p(predicate, "predicate");
        Object[] objArr = this.content;
        int i11 = this._size;
        for (int i12 = 0; i12 < i11; i12++) {
            ?? r32 = (Object) objArr[i12];
            if (predicate.invoke(r32).booleanValue()) {
                return r32;
            }
        }
        throw new NoSuchElementException("ObjectList contains no element matching the predicate.");
    }

    @InterfaceC38926k
    @NotNull
    public final String joinToString(@NotNull CharSequence separator, @NotNull CharSequence prefix, @NotNull CharSequence postfix) {
        C35645f0.m144276p(separator, "separator");
        C35645f0.m144276p(prefix, "prefix");
        C35645f0.m144276p(postfix, "postfix");
        return joinToString$default(this, separator, prefix, postfix, 0, null, null, 56, null);
    }

    public final boolean containsAll(@NotNull Iterable<? extends E> elements) {
        C35645f0.m144276p(elements, "elements");
        Iterator<? extends E> it = elements.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @InterfaceC38926k
    @NotNull
    public final String joinToString(@NotNull CharSequence separator, @NotNull CharSequence prefix, @NotNull CharSequence postfix, int i11) {
        C35645f0.m144276p(separator, "separator");
        C35645f0.m144276p(prefix, "prefix");
        C35645f0.m144276p(postfix, "postfix");
        return joinToString$default(this, separator, prefix, postfix, i11, null, null, 48, null);
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [E, java.lang.Object] */
    public final E last(@NotNull InterfaceC39210l<? super E, Boolean> predicate) {
        ?? r22;
        C35645f0.m144276p(predicate, "predicate");
        Object[] objArr = this.content;
        int i11 = this._size;
        do {
            i11--;
            if (-1 < i11) {
                r22 = (Object) objArr[i11];
            } else {
                throw new NoSuchElementException("ObjectList contains no element matching the predicate.");
            }
        } while (!predicate.invoke(r22).booleanValue());
        return r22;
    }

    @InterfaceC38926k
    @NotNull
    public final String joinToString(@NotNull CharSequence separator, @NotNull CharSequence prefix, @NotNull CharSequence postfix, int i11, @NotNull CharSequence truncated) {
        C35645f0.m144276p(separator, "separator");
        C35645f0.m144276p(prefix, "prefix");
        C35645f0.m144276p(postfix, "postfix");
        C35645f0.m144276p(truncated, "truncated");
        return joinToString$default(this, separator, prefix, postfix, i11, truncated, null, 32, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean containsAll(@NotNull ObjectList<E> elements) {
        C35645f0.m144276p(elements, "elements");
        Object[] objArr = elements.content;
        int i11 = elements._size;
        for (int i12 = 0; i12 < i11; i12++) {
            if (!contains(objArr[i12])) {
                return false;
            }
        }
        return true;
    }

    @InterfaceC38926k
    @NotNull
    public final String joinToString(@NotNull CharSequence separator, @NotNull CharSequence prefix, @NotNull CharSequence postfix, int i11, @NotNull CharSequence truncated, @Nullable InterfaceC39210l<? super E, ? extends CharSequence> interfaceC39210l) {
        C35645f0.m144276p(separator, "separator");
        C35645f0.m144276p(prefix, "prefix");
        C35645f0.m144276p(postfix, "postfix");
        C35645f0.m144276p(truncated, "truncated");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(prefix);
        Object[] objArr = this.content;
        int i12 = this._size;
        int i13 = 0;
        while (true) {
            if (i13 < i12) {
                Object obj = objArr[i13];
                if (i13 == i11) {
                    sb2.append(truncated);
                    break;
                }
                if (i13 != 0) {
                    sb2.append(separator);
                }
                if (interfaceC39210l == null) {
                    sb2.append(obj);
                } else {
                    sb2.append(interfaceC39210l.invoke(obj));
                }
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
}
