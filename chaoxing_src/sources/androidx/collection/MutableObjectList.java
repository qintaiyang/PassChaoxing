package androidx.collection;

import androidx.annotation.IntRange;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.collections.C35340a0;
import kotlin.collections.C35381h0;
import kotlin.collections.C35407q;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.C35674u;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.sequences.InterfaceC36625m;
import kotlin.sequences.SequencesKt___SequencesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;
import r50.InterfaceC39456e;
import r50.InterfaceC39457f;
import y50.C41568l;
import y50.C41577u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nObjectList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ObjectList.kt\nandroidx/collection/MutableObjectList\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ScatterSet.kt\nandroidx/collection/ScatterSet\n+ 4 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 5 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 6 ObjectList.kt\nandroidx/collection/ObjectList\n+ 7 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,1618:1\n948#1,2:1641\n948#1,2:1652\n948#1,2:1656\n652#1:1659\n955#1,2:1662\n955#1,2:1669\n955#1,2:1691\n955#1,2:1701\n955#1,2:1704\n955#1,2:1708\n1864#2,3:1619\n1855#2:1651\n1856#2:1654\n1855#2:1703\n1856#2:1706\n267#3,4:1622\n237#3,7:1626\n248#3,3:1634\n251#3,2:1638\n272#3:1640\n273#3:1643\n254#3,6:1644\n274#3:1650\n267#3,4:1672\n237#3,7:1676\n248#3,3:1684\n251#3,2:1688\n272#3:1690\n273#3:1693\n254#3,6:1694\n274#3:1700\n1826#4:1633\n1688#4:1637\n1826#4:1683\n1688#4:1687\n1295#5:1655\n1296#5:1658\n1295#5:1707\n1296#5:1710\n80#6:1660\n305#6,4:1665\n310#6:1671\n75#6:1711\n75#6:1712\n75#6:1713\n75#6:1714\n75#6:1715\n75#6:1716\n75#6:1717\n75#6:1718\n13579#7:1661\n13580#7:1664\n*S KotlinDebug\n*F\n+ 1 ObjectList.kt\nandroidx/collection/MutableObjectList\n*L\n864#1:1641,2\n898#1:1652,2\n907#1:1656,2\n927#1:1659\n1050#1:1662,2\n1059#1:1669,2\n1068#1:1691,2\n1077#1:1701,2\n1086#1:1704,2\n1095#1:1708,2\n740#1:1619,3\n897#1:1651\n897#1:1654\n1085#1:1703\n1085#1:1706\n863#1:1622,4\n863#1:1626,7\n863#1:1634,3\n863#1:1638,2\n863#1:1640\n863#1:1643\n863#1:1644,6\n863#1:1650\n1067#1:1672,4\n1067#1:1676,7\n1067#1:1684,3\n1067#1:1688,2\n1067#1:1690\n1067#1:1693\n1067#1:1694,6\n1067#1:1700\n863#1:1633\n863#1:1637\n1067#1:1683\n1067#1:1687\n906#1:1655\n906#1:1658\n1094#1:1707\n1094#1:1710\n979#1:1660\n1058#1:1665,4\n1058#1:1671\n1105#1:1711\n1109#1:1712\n1159#1:1713\n1175#1:1714\n1191#1:1715\n1207#1:1716\n1223#1:1717\n1242#1:1718\n1049#1:1661\n1049#1:1664\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class MutableObjectList<E> extends ObjectList<E> {

    @Nullable
    private ObjectListMutableList<E> list;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class MutableObjectListIterator<T> implements ListIterator<T>, InterfaceC39457f {

        @NotNull
        private final List<T> list;
        private int prevIndex;

        public MutableObjectListIterator(@NotNull List<T> list, int i11) {
            C35645f0.m144276p(list, "list");
            this.list = list;
            this.prevIndex = i11 - 1;
        }

        @Override // java.util.ListIterator
        public void add(T t11) {
            List<T> list = this.list;
            int i11 = this.prevIndex + 1;
            this.prevIndex = i11;
            list.add(i11, t11);
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.prevIndex < this.list.size() - 1;
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.prevIndex >= 0;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public T next() {
            List<T> list = this.list;
            int i11 = this.prevIndex + 1;
            this.prevIndex = i11;
            return list.get(i11);
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.prevIndex + 1;
        }

        @Override // java.util.ListIterator
        public T previous() {
            List<T> list = this.list;
            int i11 = this.prevIndex;
            this.prevIndex = i11 - 1;
            return list.get(i11);
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.prevIndex;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            this.list.remove(this.prevIndex);
            this.prevIndex--;
        }

        @Override // java.util.ListIterator
        public void set(T t11) {
            this.list.set(this.prevIndex, t11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class ObjectListMutableList<T> implements List<T>, InterfaceC39456e {

        @NotNull
        private final MutableObjectList<T> objectList;

        @Override // java.util.List, java.util.Collection
        public boolean add(T t11) {
            return this.objectList.add(t11);
        }

        @Override // java.util.List
        public boolean addAll(int i11, @NotNull Collection<? extends T> elements) {
            C35645f0.m144276p(elements, "elements");
            return this.objectList.addAll(i11, elements);
        }

        @Override // java.util.List
        @NotNull
        public ListIterator<T> listIterator() {
            return new MutableObjectListIterator(this, 0);
        }

        @Override // java.util.List
        public final /* bridge */ T remove(int i11) {
            return removeAt(i11);
        }

        @Override // java.util.List, java.util.Collection
        public Object[] toArray() {
            return C35674u.m144434a(this);
        }

        public ObjectListMutableList(@NotNull MutableObjectList<T> objectList) {
            C35645f0.m144276p(objectList, "objectList");
            this.objectList = objectList;
        }

        @Override // java.util.List
        public void add(int i11, T t11) {
            this.objectList.add(i11, t11);
        }

        @Override // java.util.List, java.util.Collection
        public boolean addAll(@NotNull Collection<? extends T> elements) {
            C35645f0.m144276p(elements, "elements");
            return this.objectList.addAll(elements);
        }

        @Override // java.util.List, java.util.Collection
        public void clear() {
            this.objectList.clear();
        }

        @Override // java.util.List, java.util.Collection
        public boolean contains(Object obj) {
            return this.objectList.contains(obj);
        }

        @Override // java.util.List, java.util.Collection
        public boolean containsAll(@NotNull Collection<? extends Object> elements) {
            C35645f0.m144276p(elements, "elements");
            return this.objectList.containsAll(elements);
        }

        public int getSize() {
            return this.objectList.getSize();
        }

        @Override // java.util.List
        public int indexOf(Object obj) {
            return this.objectList.indexOf(obj);
        }

        @Override // java.util.List, java.util.Collection
        public boolean isEmpty() {
            return this.objectList.isEmpty();
        }

        @Override // java.util.List, java.util.Collection, java.lang.Iterable
        @NotNull
        public Iterator<T> iterator() {
            return new MutableObjectListIterator(this, 0);
        }

        @Override // java.util.List
        public int lastIndexOf(Object obj) {
            return this.objectList.lastIndexOf(obj);
        }

        @Override // java.util.List
        @NotNull
        public ListIterator<T> listIterator(int i11) {
            return new MutableObjectListIterator(this, i11);
        }

        @Override // java.util.List, java.util.Collection
        public boolean remove(Object obj) {
            return this.objectList.remove(obj);
        }

        @Override // java.util.List, java.util.Collection
        public boolean removeAll(@NotNull Collection<? extends Object> elements) {
            C35645f0.m144276p(elements, "elements");
            return this.objectList.removeAll(elements);
        }

        @Override // java.util.List, java.util.Collection
        public boolean retainAll(@NotNull Collection<? extends Object> elements) {
            C35645f0.m144276p(elements, "elements");
            return this.objectList.retainAll((Collection<? extends T>) elements);
        }

        @Override // java.util.List, java.util.Collection
        public <T> T[] toArray(T[] array) {
            C35645f0.m144276p(array, "array");
            return (T[]) C35674u.m144435b(this, array);
        }

        @Override // java.util.List
        public T get(int i11) {
            ObjectListKt.checkIndex(this, i11);
            return this.objectList.get(i11);
        }

        public T removeAt(int i11) {
            ObjectListKt.checkIndex(this, i11);
            return this.objectList.removeAt(i11);
        }

        @Override // java.util.List
        public T set(int i11, T t11) {
            ObjectListKt.checkIndex(this, i11);
            return this.objectList.set(i11, t11);
        }

        @Override // java.util.List, java.util.Collection
        public final /* bridge */ int size() {
            return getSize();
        }

        @Override // java.util.List
        @NotNull
        public List<T> subList(int i11, int i12) {
            ObjectListKt.checkSubIndex(this, i11, i12);
            return new SubList(this, i11, i12);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nObjectList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ObjectList.kt\nandroidx/collection/MutableObjectList$SubList\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1618:1\n1855#2,2:1619\n1855#2,2:1621\n*S KotlinDebug\n*F\n+ 1 ObjectList.kt\nandroidx/collection/MutableObjectList$SubList\n*L\n1395#1:1619,2\n1477#1:1621,2\n*E\n"})
    public static final class SubList<T> implements List<T>, InterfaceC39456e {
        private int end;

        @NotNull
        private final List<T> list;
        private final int start;

        @Override // java.util.List, java.util.Collection
        public boolean add(T t11) {
            List<T> list = this.list;
            int i11 = this.end;
            this.end = i11 + 1;
            list.add(i11, t11);
            return true;
        }

        @Override // java.util.List
        public boolean addAll(int i11, @NotNull Collection<? extends T> elements) {
            C35645f0.m144276p(elements, "elements");
            this.list.addAll(i11 + this.start, elements);
            this.end += elements.size();
            return elements.size() > 0;
        }

        @Override // java.util.List
        @NotNull
        public ListIterator<T> listIterator() {
            return new MutableObjectListIterator(this, 0);
        }

        @Override // java.util.List
        public final /* bridge */ T remove(int i11) {
            return removeAt(i11);
        }

        @Override // java.util.List, java.util.Collection
        public Object[] toArray() {
            return C35674u.m144434a(this);
        }

        public SubList(@NotNull List<T> list, int i11, int i12) {
            C35645f0.m144276p(list, "list");
            this.list = list;
            this.start = i11;
            this.end = i12;
        }

        @Override // java.util.List
        public void add(int i11, T t11) {
            this.list.add(i11 + this.start, t11);
            this.end++;
        }

        @Override // java.util.List, java.util.Collection
        public void clear() {
            int i11 = this.end - 1;
            int i12 = this.start;
            if (i12 <= i11) {
                while (true) {
                    this.list.remove(i11);
                    if (i11 == i12) {
                        break;
                    } else {
                        i11--;
                    }
                }
            }
            this.end = this.start;
        }

        @Override // java.util.List, java.util.Collection
        public boolean contains(Object obj) {
            int i11 = this.end;
            for (int i12 = this.start; i12 < i11; i12++) {
                if (C35645f0.m144267g(this.list.get(i12), obj)) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.List, java.util.Collection
        public boolean containsAll(@NotNull Collection<? extends Object> elements) {
            C35645f0.m144276p(elements, "elements");
            Iterator<T> it = elements.iterator();
            while (it.hasNext()) {
                if (!contains(it.next())) {
                    return false;
                }
            }
            return true;
        }

        public int getSize() {
            return this.end - this.start;
        }

        @Override // java.util.List
        public int indexOf(Object obj) {
            int i11 = this.end;
            for (int i12 = this.start; i12 < i11; i12++) {
                if (C35645f0.m144267g(this.list.get(i12), obj)) {
                    return i12 - this.start;
                }
            }
            return -1;
        }

        @Override // java.util.List, java.util.Collection
        public boolean isEmpty() {
            return this.end == this.start;
        }

        @Override // java.util.List, java.util.Collection, java.lang.Iterable
        @NotNull
        public Iterator<T> iterator() {
            return new MutableObjectListIterator(this, 0);
        }

        @Override // java.util.List
        public int lastIndexOf(Object obj) {
            int i11 = this.end - 1;
            int i12 = this.start;
            if (i12 > i11) {
                return -1;
            }
            while (!C35645f0.m144267g(this.list.get(i11), obj)) {
                if (i11 == i12) {
                    return -1;
                }
                i11--;
            }
            return i11 - this.start;
        }

        @Override // java.util.List
        @NotNull
        public ListIterator<T> listIterator(int i11) {
            return new MutableObjectListIterator(this, i11);
        }

        @Override // java.util.List, java.util.Collection
        public boolean remove(Object obj) {
            int i11 = this.end;
            for (int i12 = this.start; i12 < i11; i12++) {
                if (C35645f0.m144267g(this.list.get(i12), obj)) {
                    this.list.remove(i12);
                    this.end--;
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.List, java.util.Collection
        public boolean removeAll(@NotNull Collection<? extends Object> elements) {
            C35645f0.m144276p(elements, "elements");
            int i11 = this.end;
            Iterator<T> it = elements.iterator();
            while (it.hasNext()) {
                remove(it.next());
            }
            return i11 != this.end;
        }

        @Override // java.util.List, java.util.Collection
        public boolean retainAll(@NotNull Collection<? extends Object> elements) {
            C35645f0.m144276p(elements, "elements");
            int i11 = this.end;
            int i12 = i11 - 1;
            int i13 = this.start;
            if (i13 <= i12) {
                while (true) {
                    if (!elements.contains(this.list.get(i12))) {
                        this.list.remove(i12);
                        this.end--;
                    }
                    if (i12 == i13) {
                        break;
                    }
                    i12--;
                }
            }
            return i11 != this.end;
        }

        @Override // java.util.List, java.util.Collection
        public <T> T[] toArray(T[] array) {
            C35645f0.m144276p(array, "array");
            return (T[]) C35674u.m144435b(this, array);
        }

        @Override // java.util.List
        public T get(int i11) {
            ObjectListKt.checkIndex(this, i11);
            return this.list.get(i11 + this.start);
        }

        public T removeAt(int i11) {
            ObjectListKt.checkIndex(this, i11);
            this.end--;
            return this.list.remove(i11 + this.start);
        }

        @Override // java.util.List
        public T set(int i11, T t11) {
            ObjectListKt.checkIndex(this, i11);
            return this.list.set(i11 + this.start, t11);
        }

        @Override // java.util.List, java.util.Collection
        public final /* bridge */ int size() {
            return getSize();
        }

        @Override // java.util.List
        @NotNull
        public List<T> subList(int i11, int i12) {
            ObjectListKt.checkSubIndex(this, i11, i12);
            return new SubList(this, i11, i12);
        }

        @Override // java.util.List, java.util.Collection
        public boolean addAll(@NotNull Collection<? extends T> elements) {
            C35645f0.m144276p(elements, "elements");
            this.list.addAll(this.end, elements);
            this.end += elements.size();
            return elements.size() > 0;
        }
    }

    public MutableObjectList() {
        this(0, 1, null);
    }

    public final boolean add(E e11) {
        ensureCapacity(this._size + 1);
        Object[] objArr = this.content;
        int i11 = this._size;
        objArr[i11] = e11;
        this._size = i11 + 1;
        return true;
    }

    public final boolean addAll(@IntRange(from = 0) int i11, @NotNull E[] elements) {
        int i12;
        C35645f0.m144276p(elements, "elements");
        if (i11 < 0 || i11 > (i12 = this._size)) {
            throw new IndexOutOfBoundsException("Index " + i11 + " must be in 0.." + this._size);
        }
        if (elements.length == 0) {
            return false;
        }
        ensureCapacity(i12 + elements.length);
        Object[] objArr = this.content;
        int i13 = this._size;
        if (i11 != i13) {
            C35407q.m142834B0(objArr, objArr, elements.length + i11, i11, i13);
        }
        C35407q.m142888K0(elements, objArr, i11, 0, 0, 12, null);
        this._size += elements.length;
        return true;
    }

    public final void minusAssign(E e11) {
        remove(e11);
    }

    public final void plusAssign(@NotNull ObjectList<E> elements) {
        C35645f0.m144276p(elements, "elements");
        if (elements.isEmpty()) {
            return;
        }
        ensureCapacity(this._size + elements._size);
        C35407q.m142834B0(elements.content, this.content, this._size, 0, elements._size);
        this._size += elements._size;
    }

    public final boolean removeAll(@NotNull E[] elements) {
        C35645f0.m144276p(elements, "elements");
        int i11 = this._size;
        for (E e11 : elements) {
            remove(e11);
        }
        return i11 != this._size;
    }

    public final boolean retainAll(@NotNull E[] elements) {
        C35645f0.m144276p(elements, "elements");
        int i11 = this._size;
        Object[] objArr = this.content;
        for (int i12 = i11 - 1; -1 < i12; i12--) {
            if (C35340a0.m141330Sf(elements, objArr[i12]) < 0) {
                removeAt(i12);
            }
        }
        return i11 != this._size;
    }

    public /* synthetic */ MutableObjectList(int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? 16 : i11);
    }

    public static /* synthetic */ void trim$default(MutableObjectList mutableObjectList, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = mutableObjectList._size;
        }
        mutableObjectList.trim(i11);
    }

    @NotNull
    public final List<E> asMutableList() {
        ObjectListMutableList<E> objectListMutableList = this.list;
        if (objectListMutableList != null) {
            return objectListMutableList;
        }
        ObjectListMutableList<E> objectListMutableList2 = new ObjectListMutableList<>(this);
        this.list = objectListMutableList2;
        return objectListMutableList2;
    }

    public final void clear() {
        C35407q.m142901M1(this.content, null, 0, this._size);
        this._size = 0;
    }

    public final void ensureCapacity(int i11) {
        Object[] objArr = this.content;
        if (objArr.length < i11) {
            Object[] objArrCopyOf = Arrays.copyOf(objArr, Math.max(i11, (objArr.length * 3) / 2));
            C35645f0.m144275o(objArrCopyOf, "copyOf(this, newSize)");
            this.content = objArrCopyOf;
        }
    }

    public final int getCapacity() {
        return this.content.length;
    }

    public final void minusAssign(@NotNull List<? extends E> elements) {
        C35645f0.m144276p(elements, "elements");
        int size = elements.size();
        for (int i11 = 0; i11 < size; i11++) {
            remove(elements.get(i11));
        }
    }

    public final E removeAt(@IntRange(from = 0) int i11) {
        int i12;
        if (i11 < 0 || i11 >= (i12 = this._size)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Index ");
            sb2.append(i11);
            sb2.append(" must be in 0..");
            sb2.append(this._size - 1);
            throw new IndexOutOfBoundsException(sb2.toString());
        }
        Object[] objArr = this.content;
        E e11 = (E) objArr[i11];
        if (i11 != i12 - 1) {
            C35407q.m142834B0(objArr, objArr, i11, i11 + 1, i12);
        }
        int i13 = this._size - 1;
        this._size = i13;
        objArr[i13] = null;
        return e11;
    }

    public final void removeIf(@NotNull InterfaceC39210l<? super E, Boolean> predicate) {
        C35645f0.m144276p(predicate, "predicate");
        int i11 = this._size;
        Object[] objArr = this.content;
        int i12 = 0;
        C41568l c41568lM168316W1 = C41577u.m168316W1(0, i11);
        int iM168203d = c41568lM168316W1.m168203d();
        int iM168204h = c41568lM168316W1.m168204h();
        if (iM168203d <= iM168204h) {
            while (true) {
                objArr[iM168203d - i12] = objArr[iM168203d];
                if (predicate.invoke(objArr[iM168203d]).booleanValue()) {
                    i12++;
                }
                if (iM168203d == iM168204h) {
                    break;
                } else {
                    iM168203d++;
                }
            }
        }
        C35407q.m142901M1(objArr, null, i11 - i12, i11);
        this._size -= i12;
    }

    public final void removeRange(@IntRange(from = 0) int i11, @IntRange(from = 0) int i12) {
        int i13;
        if (i11 < 0 || i11 > (i13 = this._size) || i12 < 0 || i12 > i13) {
            throw new IndexOutOfBoundsException("Start (" + i11 + ") and end (" + i12 + ") must be in 0.." + this._size);
        }
        if (i12 < i11) {
            throw new IllegalArgumentException("Start (" + i11 + ") is more than end (" + i12 + ')');
        }
        if (i12 != i11) {
            if (i12 < i13) {
                Object[] objArr = this.content;
                C35407q.m142834B0(objArr, objArr, i11, i12, i13);
            }
            int i14 = this._size;
            int i15 = i14 - (i12 - i11);
            C35407q.m142901M1(this.content, null, i15, i14);
            this._size = i15;
        }
    }

    public final E set(@IntRange(from = 0) int i11, E e11) {
        if (i11 >= 0 && i11 < this._size) {
            Object[] objArr = this.content;
            E e12 = (E) objArr[i11];
            objArr[i11] = e11;
            return e12;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("set index ");
        sb2.append(i11);
        sb2.append(" must be between 0 .. ");
        sb2.append(this._size - 1);
        throw new IndexOutOfBoundsException(sb2.toString());
    }

    public final void trim(int i11) {
        int iMax = Math.max(i11, this._size);
        Object[] objArr = this.content;
        if (objArr.length > iMax) {
            Object[] objArrCopyOf = Arrays.copyOf(objArr, iMax);
            C35645f0.m144275o(objArrCopyOf, "copyOf(this, newSize)");
            this.content = objArrCopyOf;
        }
    }

    public MutableObjectList(int i11) {
        super(i11, null);
    }

    @Override // androidx.collection.ObjectList
    @NotNull
    public List<E> asList() {
        return asMutableList();
    }

    public final boolean remove(E e11) {
        int iIndexOf = indexOf(e11);
        if (iIndexOf >= 0) {
            removeAt(iIndexOf);
            return true;
        }
        return false;
    }

    public final void add(@IntRange(from = 0) int i11, E e11) {
        int i12;
        if (i11 >= 0 && i11 <= (i12 = this._size)) {
            ensureCapacity(i12 + 1);
            Object[] objArr = this.content;
            int i13 = this._size;
            if (i11 != i13) {
                C35407q.m142834B0(objArr, objArr, i11 + 1, i11, i13);
            }
            objArr[i11] = e11;
            this._size++;
            return;
        }
        throw new IndexOutOfBoundsException("Index " + i11 + " must be in 0.." + this._size);
    }

    public final void minusAssign(@NotNull E[] elements) {
        C35645f0.m144276p(elements, "elements");
        for (E e11 : elements) {
            remove(e11);
        }
    }

    public final boolean removeAll(@NotNull ObjectList<E> elements) {
        C35645f0.m144276p(elements, "elements");
        int i11 = this._size;
        minusAssign((ObjectList) elements);
        return i11 != this._size;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void minusAssign(@NotNull ObjectList<E> elements) {
        C35645f0.m144276p(elements, "elements");
        Object[] objArr = elements.content;
        int i11 = elements._size;
        for (int i12 = 0; i12 < i11; i12++) {
            remove(objArr[i12]);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean retainAll(@NotNull ObjectList<E> elements) {
        C35645f0.m144276p(elements, "elements");
        int i11 = this._size;
        Object[] objArr = this.content;
        for (int i12 = i11 - 1; -1 < i12; i12--) {
            if (!elements.contains(objArr[i12])) {
                removeAt(i12);
            }
        }
        return i11 != this._size;
    }

    public final boolean removeAll(@NotNull ScatterSet<E> elements) {
        C35645f0.m144276p(elements, "elements");
        int i11 = this._size;
        minusAssign((ScatterSet) elements);
        return i11 != this._size;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void plusAssign(@NotNull ScatterSet<E> elements) {
        C35645f0.m144276p(elements, "elements");
        if (elements.isEmpty()) {
            return;
        }
        ensureCapacity(this._size + elements.getSize());
        Object[] objArr = elements.elements;
        long[] jArr = elements.metadata;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i11 = 0;
        while (true) {
            long j11 = jArr[i11];
            if ((((~j11) << 7) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i12 = 8 - ((~(i11 - length)) >>> 31);
                for (int i13 = 0; i13 < i12; i13++) {
                    if ((255 & j11) < 128) {
                        add(objArr[(i11 << 3) + i13]);
                    }
                    j11 >>= 8;
                }
                if (i12 != 8) {
                    return;
                }
            }
            if (i11 == length) {
                return;
            } else {
                i11++;
            }
        }
    }

    public final boolean addAll(@IntRange(from = 0) int i11, @NotNull Collection<? extends E> elements) {
        C35645f0.m144276p(elements, "elements");
        if (i11 >= 0 && i11 <= this._size) {
            int i12 = 0;
            if (elements.isEmpty()) {
                return false;
            }
            ensureCapacity(this._size + elements.size());
            Object[] objArr = this.content;
            if (i11 != this._size) {
                C35407q.m142834B0(objArr, objArr, elements.size() + i11, i11, this._size);
            }
            for (Object obj : elements) {
                int i13 = i12 + 1;
                if (i12 < 0) {
                    C35381h0.m142553b0();
                }
                objArr[i12 + i11] = obj;
                i12 = i13;
            }
            this._size += elements.size();
            return true;
        }
        throw new IndexOutOfBoundsException("Index " + i11 + " must be in 0.." + this._size);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void minusAssign(@NotNull ScatterSet<E> elements) {
        C35645f0.m144276p(elements, "elements");
        Object[] objArr = elements.elements;
        long[] jArr = elements.metadata;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i11 = 0;
        while (true) {
            long j11 = jArr[i11];
            if ((((~j11) << 7) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i12 = 8 - ((~(i11 - length)) >>> 31);
                for (int i13 = 0; i13 < i12; i13++) {
                    if ((255 & j11) < 128) {
                        remove(objArr[(i11 << 3) + i13]);
                    }
                    j11 >>= 8;
                }
                if (i12 != 8) {
                    return;
                }
            }
            if (i11 == length) {
                return;
            } else {
                i11++;
            }
        }
    }

    public final boolean removeAll(@NotNull List<? extends E> elements) {
        C35645f0.m144276p(elements, "elements");
        int i11 = this._size;
        minusAssign((List) elements);
        return i11 != this._size;
    }

    public final boolean retainAll(@NotNull Collection<? extends E> elements) {
        C35645f0.m144276p(elements, "elements");
        int i11 = this._size;
        Object[] objArr = this.content;
        for (int i12 = i11 - 1; -1 < i12; i12--) {
            if (!elements.contains(objArr[i12])) {
                removeAt(i12);
            }
        }
        return i11 != this._size;
    }

    public final boolean removeAll(@NotNull Iterable<? extends E> elements) {
        C35645f0.m144276p(elements, "elements");
        int i11 = this._size;
        minusAssign((Iterable) elements);
        return i11 != this._size;
    }

    public final void minusAssign(@NotNull Iterable<? extends E> elements) {
        C35645f0.m144276p(elements, "elements");
        Iterator<? extends E> it = elements.iterator();
        while (it.hasNext()) {
            remove(it.next());
        }
    }

    public final void plusAssign(@NotNull E[] elements) {
        C35645f0.m144276p(elements, "elements");
        if (elements.length == 0) {
            return;
        }
        ensureCapacity(this._size + elements.length);
        C35407q.m142888K0(elements, this.content, this._size, 0, 0, 12, null);
        this._size += elements.length;
    }

    public final boolean removeAll(@NotNull InterfaceC36625m<? extends E> elements) {
        C35645f0.m144276p(elements, "elements");
        int i11 = this._size;
        minusAssign((InterfaceC36625m) elements);
        return i11 != this._size;
    }

    public final void minusAssign(@NotNull InterfaceC36625m<? extends E> elements) {
        C35645f0.m144276p(elements, "elements");
        Iterator<? extends E> it = elements.iterator();
        while (it.hasNext()) {
            remove(it.next());
        }
    }

    public final boolean retainAll(@NotNull Iterable<? extends E> elements) {
        C35645f0.m144276p(elements, "elements");
        int i11 = this._size;
        Object[] objArr = this.content;
        for (int i12 = i11 - 1; -1 < i12; i12--) {
            if (!C35411r0.m143284a2(elements, objArr[i12])) {
                removeAt(i12);
            }
        }
        return i11 != this._size;
    }

    public final void plusAssign(@NotNull List<? extends E> elements) {
        C35645f0.m144276p(elements, "elements");
        if (elements.isEmpty()) {
            return;
        }
        int i11 = this._size;
        ensureCapacity(elements.size() + i11);
        Object[] objArr = this.content;
        int size = elements.size();
        for (int i12 = 0; i12 < size; i12++) {
            objArr[i12 + i11] = elements.get(i12);
        }
        this._size += elements.size();
    }

    public final boolean addAll(@IntRange(from = 0) int i11, @NotNull ObjectList<E> elements) {
        C35645f0.m144276p(elements, "elements");
        if (i11 >= 0 && i11 <= this._size) {
            if (elements.isEmpty()) {
                return false;
            }
            ensureCapacity(this._size + elements._size);
            Object[] objArr = this.content;
            int i12 = this._size;
            if (i11 != i12) {
                C35407q.m142834B0(objArr, objArr, elements._size + i11, i11, i12);
            }
            C35407q.m142834B0(elements.content, objArr, i11, 0, elements._size);
            this._size += elements._size;
            return true;
        }
        throw new IndexOutOfBoundsException("Index " + i11 + " must be in 0.." + this._size);
    }

    public final boolean retainAll(@NotNull InterfaceC36625m<? extends E> elements) {
        C35645f0.m144276p(elements, "elements");
        int i11 = this._size;
        Object[] objArr = this.content;
        for (int i12 = i11 - 1; -1 < i12; i12--) {
            if (!SequencesKt___SequencesKt.m149312D0(elements, objArr[i12])) {
                removeAt(i12);
            }
        }
        return i11 != this._size;
    }

    public final void plusAssign(E e11) {
        add(e11);
    }

    public final void plusAssign(@NotNull Iterable<? extends E> elements) {
        C35645f0.m144276p(elements, "elements");
        Iterator<? extends E> it = elements.iterator();
        while (it.hasNext()) {
            add(it.next());
        }
    }

    public final void plusAssign(@NotNull InterfaceC36625m<? extends E> elements) {
        C35645f0.m144276p(elements, "elements");
        Iterator<? extends E> it = elements.iterator();
        while (it.hasNext()) {
            add(it.next());
        }
    }

    public final boolean addAll(@NotNull ObjectList<E> elements) {
        C35645f0.m144276p(elements, "elements");
        int i11 = this._size;
        plusAssign((ObjectList) elements);
        return i11 != this._size;
    }

    public final boolean addAll(@NotNull ScatterSet<E> elements) {
        C35645f0.m144276p(elements, "elements");
        int i11 = this._size;
        plusAssign((ScatterSet) elements);
        return i11 != this._size;
    }

    public final boolean addAll(@NotNull E[] elements) {
        C35645f0.m144276p(elements, "elements");
        int i11 = this._size;
        plusAssign((Object[]) elements);
        return i11 != this._size;
    }

    public final boolean addAll(@NotNull List<? extends E> elements) {
        C35645f0.m144276p(elements, "elements");
        int i11 = this._size;
        plusAssign((List) elements);
        return i11 != this._size;
    }

    public final boolean addAll(@NotNull Iterable<? extends E> elements) {
        C35645f0.m144276p(elements, "elements");
        int i11 = this._size;
        plusAssign((Iterable) elements);
        return i11 != this._size;
    }

    public final boolean addAll(@NotNull InterfaceC36625m<? extends E> elements) {
        C35645f0.m144276p(elements, "elements");
        int i11 = this._size;
        plusAssign((InterfaceC36625m) elements);
        return i11 != this._size;
    }
}
