package kotlin.reflect.jvm.internal.impl.utils;

import java.lang.reflect.Array;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.utils.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C36555e<E> extends AbstractList<E> implements RandomAccess {

    /* renamed from: a */
    public int f136262a;

    /* renamed from: b */
    public Object f136263b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.utils.e$b */
    public static class b<T> implements Iterator<T> {

        /* renamed from: a */
        public static final b f136264a = new b();

        @Override // java.util.Iterator
        public boolean hasNext() {
            return false;
        }

        /* renamed from: a */
        public static <T> b<T> m149137a() {
            return f136264a;
        }

        @Override // java.util.Iterator
        public T next() {
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new IllegalStateException();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.utils.e$c */
    public class c extends d<E> {

        /* renamed from: b */
        public final int f136265b;

        public c() {
            super();
            this.f136265b = ((AbstractList) C36555e.this).modCount;
        }

        @Override // kotlin.reflect.jvm.internal.impl.utils.C36555e.d
        /* renamed from: a */
        public void mo149138a() {
            if (((AbstractList) C36555e.this).modCount == this.f136265b) {
                return;
            }
            throw new ConcurrentModificationException("ModCount: " + ((AbstractList) C36555e.this).modCount + "; expected: " + this.f136265b);
        }

        @Override // kotlin.reflect.jvm.internal.impl.utils.C36555e.d
        /* renamed from: b */
        public E mo149139b() {
            return (E) C36555e.this.f136263b;
        }

        @Override // java.util.Iterator
        public void remove() {
            mo149138a();
            C36555e.this.clear();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.utils.e$d */
    public static abstract class d<T> implements Iterator<T> {

        /* renamed from: a */
        public boolean f136267a;

        public d() {
        }

        /* renamed from: a */
        public abstract void mo149138a();

        /* renamed from: b */
        public abstract T mo149139b();

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return !this.f136267a;
        }

        @Override // java.util.Iterator
        public final T next() {
            if (this.f136267a) {
                throw new NoSuchElementException();
            }
            this.f136267a = true;
            mo149138a();
            return mo149139b();
        }
    }

    /* renamed from: a */
    public static /* synthetic */ void m149132a(int i11) {
        String str = (i11 == 2 || i11 == 3 || i11 == 5 || i11 == 6 || i11 == 7) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i11 == 2 || i11 == 3 || i11 == 5 || i11 == 6 || i11 == 7) ? 2 : 3];
        switch (i11) {
            case 2:
            case 3:
            case 5:
            case 6:
            case 7:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/utils/SmartList";
                break;
            case 4:
                objArr[0] = "a";
                break;
            default:
                objArr[0] = "elements";
                break;
        }
        if (i11 == 2 || i11 == 3) {
            objArr[1] = "iterator";
        } else if (i11 == 5 || i11 == 6 || i11 == 7) {
            objArr[1] = "toArray";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/utils/SmartList";
        }
        switch (i11) {
            case 2:
            case 3:
            case 5:
            case 6:
            case 7:
                break;
            case 4:
                objArr[2] = "toArray";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i11 != 2 && i11 != 3 && i11 != 5 && i11 != 6 && i11 != 7) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(E e11) {
        int i11 = this.f136262a;
        if (i11 == 0) {
            this.f136263b = e11;
        } else if (i11 == 1) {
            this.f136263b = new Object[]{this.f136263b, e11};
        } else {
            Object[] objArr = (Object[]) this.f136263b;
            int length = objArr.length;
            if (i11 >= length) {
                int i12 = ((length * 3) / 2) + 1;
                int i13 = i11 + 1;
                if (i12 < i13) {
                    i12 = i13;
                }
                Object[] objArr2 = new Object[i12];
                this.f136263b = objArr2;
                System.arraycopy(objArr, 0, objArr2, 0, length);
                objArr = objArr2;
            }
            objArr[this.f136262a] = e11;
        }
        this.f136262a++;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        this.f136263b = null;
        this.f136262a = 0;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public E get(int i11) {
        int i12;
        if (i11 >= 0 && i11 < (i12 = this.f136262a)) {
            return i12 == 1 ? (E) this.f136263b : (E) ((Object[]) this.f136263b)[i11];
        }
        throw new IndexOutOfBoundsException("Index: " + i11 + ", Size: " + this.f136262a);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    @NotNull
    public Iterator<E> iterator() {
        int i11 = this.f136262a;
        if (i11 == 0) {
            b bVarM149137a = b.m149137a();
            if (bVarM149137a == null) {
                m149132a(2);
            }
            return bVarM149137a;
        }
        if (i11 == 1) {
            return new c();
        }
        Iterator<E> it = super.iterator();
        if (it == null) {
            m149132a(3);
        }
        return it;
    }

    @Override // java.util.AbstractList, java.util.List
    public E remove(int i11) {
        int i12;
        E e11;
        if (i11 < 0 || i11 >= (i12 = this.f136262a)) {
            throw new IndexOutOfBoundsException("Index: " + i11 + ", Size: " + this.f136262a);
        }
        if (i12 == 1) {
            e11 = (E) this.f136263b;
            this.f136263b = null;
        } else {
            Object[] objArr = (Object[]) this.f136263b;
            Object obj = objArr[i11];
            if (i12 == 2) {
                this.f136263b = objArr[1 - i11];
            } else {
                int i13 = (i12 - i11) - 1;
                if (i13 > 0) {
                    System.arraycopy(objArr, i11 + 1, objArr, i11, i13);
                }
                objArr[this.f136262a - 1] = null;
            }
            e11 = (E) obj;
        }
        this.f136262a--;
        ((AbstractList) this).modCount++;
        return e11;
    }

    @Override // java.util.AbstractList, java.util.List
    public E set(int i11, E e11) {
        int i12;
        if (i11 < 0 || i11 >= (i12 = this.f136262a)) {
            throw new IndexOutOfBoundsException("Index: " + i11 + ", Size: " + this.f136262a);
        }
        if (i12 == 1) {
            E e12 = (E) this.f136263b;
            this.f136263b = e11;
            return e12;
        }
        Object[] objArr = (Object[]) this.f136263b;
        E e13 = (E) objArr[i11];
        objArr[i11] = e11;
        return e13;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f136262a;
    }

    @Override // java.util.List
    public void sort(Comparator<? super E> comparator) {
        int i11 = this.f136262a;
        if (i11 >= 2) {
            Arrays.sort((Object[]) this.f136263b, 0, i11, comparator);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    @NotNull
    public <T> T[] toArray(@NotNull T[] tArr) {
        if (tArr == 0) {
            m149132a(4);
        }
        int length = tArr.length;
        int i11 = this.f136262a;
        if (i11 == 1) {
            if (length == 0) {
                T[] tArr2 = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), 1));
                tArr2[0] = this.f136263b;
                return tArr2;
            }
            tArr[0] = this.f136263b;
        } else {
            if (length < i11) {
                T[] tArr3 = (T[]) Arrays.copyOf((Object[]) this.f136263b, i11, tArr.getClass());
                if (tArr3 == null) {
                    m149132a(6);
                }
                return tArr3;
            }
            if (i11 != 0) {
                System.arraycopy(this.f136263b, 0, tArr, 0, i11);
            }
        }
        int i12 = this.f136262a;
        if (length > i12) {
            tArr[i12] = 0;
        }
        return tArr;
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i11, E e11) {
        int i12;
        if (i11 >= 0 && i11 <= (i12 = this.f136262a)) {
            if (i12 == 0) {
                this.f136263b = e11;
            } else if (i12 == 1 && i11 == 0) {
                this.f136263b = new Object[]{e11, this.f136263b};
            } else {
                Object[] objArr = new Object[i12 + 1];
                if (i12 == 1) {
                    objArr[0] = this.f136263b;
                } else {
                    Object[] objArr2 = (Object[]) this.f136263b;
                    System.arraycopy(objArr2, 0, objArr, 0, i11);
                    System.arraycopy(objArr2, i11, objArr, i11 + 1, this.f136262a - i11);
                }
                objArr[i11] = e11;
                this.f136263b = objArr;
            }
            this.f136262a++;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException("Index: " + i11 + ", Size: " + this.f136262a);
    }
}
