package kotlin.reflect.jvm.internal.impl.protobuf;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.protobuf.t */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C36242t extends AbstractList<String> implements RandomAccess, InterfaceC36234l {

    /* renamed from: a */
    public final InterfaceC36234l f135527a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.protobuf.t$a */
    public class a implements ListIterator<String> {

        /* renamed from: a */
        public ListIterator<String> f135528a;

        /* renamed from: b */
        public final /* synthetic */ int f135529b;

        public a(int i11) {
            this.f135529b = i11;
            this.f135528a = C36242t.this.f135527a.listIterator(i11);
        }

        @Override // java.util.ListIterator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void add(String str) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public String next() {
            return this.f135528a.next();
        }

        @Override // java.util.ListIterator
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public String previous() {
            return this.f135528a.previous();
        }

        @Override // java.util.ListIterator
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void set(String str) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.f135528a.hasNext();
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.f135528a.hasPrevious();
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.f135528a.nextIndex();
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.f135528a.previousIndex();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.protobuf.t$b */
    public class b implements Iterator<String> {

        /* renamed from: a */
        public Iterator<String> f135531a;

        public b() {
            this.f135531a = C36242t.this.f135527a.iterator();
        }

        @Override // java.util.Iterator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public String next() {
            return this.f135531a.next();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f135531a.hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36234l
    /* renamed from: D */
    public AbstractC36226d mo147612D(int i11) {
        return this.f135527a.mo147612D(i11);
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public String get(int i11) {
        return this.f135527a.get(i11);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36234l
    /* renamed from: c0 */
    public void mo147614c0(AbstractC36226d abstractC36226d) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator<String> iterator() {
        return new b();
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator<String> listIterator(int i11) {
        return new a(i11);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f135527a.size();
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36234l
    /* renamed from: v */
    public List<?> mo147619v() {
        return this.f135527a.mo147619v();
    }

    public C36242t(InterfaceC36234l interfaceC36234l) {
        this.f135527a = interfaceC36234l;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36234l
    /* renamed from: p */
    public InterfaceC36234l mo147618p() {
        return this;
    }
}
