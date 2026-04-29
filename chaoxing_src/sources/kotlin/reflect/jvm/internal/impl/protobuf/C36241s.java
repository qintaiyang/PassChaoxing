package kotlin.reflect.jvm.internal.impl.protobuf;

import java.lang.Comparable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;
import kotlin.reflect.jvm.internal.impl.protobuf.C36229g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.protobuf.s */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C36241s<K extends Comparable<K>, V> extends AbstractMap<K, V> {

    /* renamed from: a */
    public final int f135512a;

    /* renamed from: b */
    public List<C36241s<K, V>.c> f135513b;

    /* renamed from: c */
    public Map<K, V> f135514c;

    /* renamed from: d */
    public boolean f135515d;

    /* renamed from: e */
    public volatile C36241s<K, V>.e f135516e;

    /* JADX INFO: Add missing generic type declarations: [FieldDescriptorType] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.protobuf.s$a */
    public static class a<FieldDescriptorType> extends C36241s<FieldDescriptorType, Object> {
        public a(int i11) {
            super(i11, null);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.C36241s, java.util.AbstractMap, java.util.Map
        public /* bridge */ /* synthetic */ Object put(Object obj, Object obj2) {
            return super.put((C36229g.b) obj, obj2);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.C36241s
        /* renamed from: o */
        public void mo147654o() {
            if (!m147653n()) {
                for (int i11 = 0; i11 < m147650k(); i11++) {
                    Map.Entry<FieldDescriptorType, Object> entryM147649j = m147649j(i11);
                    if (((C36229g.b) entryM147649j.getKey()).mo147469K()) {
                        entryM147649j.setValue(Collections.unmodifiableList((List) entryM147649j.getValue()));
                    }
                }
                for (Map.Entry<FieldDescriptorType, Object> entry : m147651l()) {
                    if (((C36229g.b) entry.getKey()).mo147469K()) {
                        entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                    }
                }
            }
            super.mo147654o();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.protobuf.s$b */
    public static class b {

        /* renamed from: a */
        public static final Iterator<Object> f135517a = new a();

        /* renamed from: b */
        public static final Iterable<Object> f135518b = new C42263b();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.reflect.jvm.internal.impl.protobuf.s$b$a */
        public static class a implements Iterator<Object> {
            @Override // java.util.Iterator
            public boolean hasNext() {
                return false;
            }

            @Override // java.util.Iterator
            public Object next() {
                throw new NoSuchElementException();
            }

            @Override // java.util.Iterator
            public void remove() {
                throw new UnsupportedOperationException();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.reflect.jvm.internal.impl.protobuf.s$b$b, reason: collision with other inner class name */
        public static class C42263b implements Iterable<Object> {
            @Override // java.lang.Iterable
            public Iterator<Object> iterator() {
                return b.f135517a;
            }
        }

        /* renamed from: b */
        public static <T> Iterable<T> m147658b() {
            return (Iterable<T>) f135518b;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.protobuf.s$c */
    public class c implements Comparable<C36241s<K, V>.c>, Map.Entry<K, V> {

        /* renamed from: a */
        public final K f135519a;

        /* renamed from: b */
        public V f135520b;

        public c(C36241s c36241s, Map.Entry<K, V> entry) {
            this(entry.getKey(), entry.getValue());
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return m147660b(this.f135519a, entry.getKey()) && m147660b(this.f135520b, entry.getValue());
        }

        public c(K k11, V v11) {
            this.f135519a = k11;
            this.f135520b = v11;
        }

        /* renamed from: b */
        public final boolean m147660b(Object obj, Object obj2) {
            return obj == null ? obj2 == null : obj.equals(obj2);
        }

        @Override // java.util.Map.Entry
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public K getKey() {
            return this.f135519a;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.f135520b;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            K k11 = this.f135519a;
            int iHashCode = k11 == null ? 0 : k11.hashCode();
            V v11 = this.f135520b;
            return iHashCode ^ (v11 != null ? v11.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public V setValue(V v11) {
            C36241s.this.m147647h();
            V v12 = this.f135520b;
            this.f135520b = v11;
            return v12;
        }

        public String toString() {
            String strValueOf = String.valueOf(this.f135519a);
            String strValueOf2 = String.valueOf(this.f135520b);
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 1 + strValueOf2.length());
            sb2.append(strValueOf);
            sb2.append("=");
            sb2.append(strValueOf2);
            return sb2.toString();
        }

        @Override // java.lang.Comparable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(C36241s<K, V>.c cVar) {
            return getKey().compareTo(cVar.getKey());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.protobuf.s$d */
    public class d implements Iterator<Map.Entry<K, V>> {

        /* renamed from: a */
        public int f135522a;

        /* renamed from: b */
        public boolean f135523b;

        /* renamed from: c */
        public Iterator<Map.Entry<K, V>> f135524c;

        public d() {
            this.f135522a = -1;
        }

        @Override // java.util.Iterator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            this.f135523b = true;
            int i11 = this.f135522a + 1;
            this.f135522a = i11;
            return i11 < C36241s.this.f135513b.size() ? (Map.Entry) C36241s.this.f135513b.get(this.f135522a) : m147662a().next();
        }

        /* renamed from: a */
        public final Iterator<Map.Entry<K, V>> m147662a() {
            if (this.f135524c == null) {
                this.f135524c = C36241s.this.f135514c.entrySet().iterator();
            }
            return this.f135524c;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f135522a + 1 < C36241s.this.f135513b.size() || m147662a().hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.f135523b) {
                throw new IllegalStateException("remove() was called before next()");
            }
            this.f135523b = false;
            C36241s.this.m147647h();
            if (this.f135522a >= C36241s.this.f135513b.size()) {
                m147662a().remove();
                return;
            }
            C36241s c36241s = C36241s.this;
            int i11 = this.f135522a;
            this.f135522a = i11 - 1;
            c36241s.m147656r(i11);
        }

        public /* synthetic */ d(C36241s c36241s, a aVar) {
            this();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.protobuf.s$e */
    public class e extends AbstractSet<Map.Entry<K, V>> {
        public e() {
        }

        public /* synthetic */ e(C36241s c36241s, a aVar) {
            this();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            C36241s.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            Object obj2 = C36241s.this.get(entry.getKey());
            Object value = entry.getValue();
            if (obj2 != value) {
                return obj2 != null && obj2.equals(value);
            }
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new d(C36241s.this, null);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            if (!contains(entry)) {
                return false;
            }
            C36241s.this.remove(entry.getKey());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return C36241s.this.size();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean add(Map.Entry<K, V> entry) {
            if (!contains(entry)) {
                C36241s.this.put(entry.getKey(), entry.getValue());
                return true;
            }
            return false;
        }
    }

    public /* synthetic */ C36241s(int i11, a aVar) {
        this(i11);
    }

    public C36241s(int i11) {
        this.f135512a = i11;
        this.f135513b = Collections.EMPTY_LIST;
        this.f135514c = Collections.EMPTY_MAP;
    }

    /* renamed from: p */
    public static <FieldDescriptorType extends C36229g.b<FieldDescriptorType>> C36241s<FieldDescriptorType, Object> m147645p(int i11) {
        return new a(i11);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return m147646g(comparable) >= 0 || this.f135514c.containsKey(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        if (this.f135516e == null) {
            this.f135516e = new e(this, null);
        }
        return this.f135516e;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0026  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int m147646g(K k11) {
        int i11;
        int i12;
        int size = this.f135513b.size();
        int i13 = size - 1;
        if (i13 < 0) {
            i11 = 0;
            while (i11 <= i13) {
                int i14 = (i11 + i13) / 2;
                int iCompareTo = k11.compareTo(this.f135513b.get(i14).getKey());
                if (iCompareTo < 0) {
                    i13 = i14 - 1;
                } else {
                    if (iCompareTo <= 0) {
                        return i14;
                    }
                    i11 = i14 + 1;
                }
            }
            i12 = i11 + 1;
        } else {
            int iCompareTo2 = k11.compareTo(this.f135513b.get(i13).getKey());
            if (iCompareTo2 > 0) {
                i12 = size + 1;
            } else {
                if (iCompareTo2 == 0) {
                    return i13;
                }
                i11 = 0;
                while (i11 <= i13) {
                }
                i12 = i11 + 1;
            }
        }
        return -i12;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iM147646g = m147646g(comparable);
        return iM147646g >= 0 ? this.f135513b.get(iM147646g).getValue() : this.f135514c.get(comparable);
    }

    /* renamed from: h */
    public final void m147647h() {
        if (this.f135515d) {
            throw new UnsupportedOperationException();
        }
    }

    /* renamed from: j */
    public Map.Entry<K, V> m147649j(int i11) {
        return this.f135513b.get(i11);
    }

    /* renamed from: k */
    public int m147650k() {
        return this.f135513b.size();
    }

    /* renamed from: l */
    public Iterable<Map.Entry<K, V>> m147651l() {
        return this.f135514c.isEmpty() ? b.m147658b() : this.f135514c.entrySet();
    }

    /* renamed from: n */
    public boolean m147653n() {
        return this.f135515d;
    }

    /* renamed from: o */
    public void mo147654o() {
        if (this.f135515d) {
            return;
        }
        this.f135514c = this.f135514c.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.f135514c);
        this.f135515d = true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.f135513b.size() + this.f135514c.size();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        m147647h();
        if (!this.f135513b.isEmpty()) {
            this.f135513b.clear();
        }
        if (!this.f135514c.isEmpty()) {
            this.f135514c.clear();
        }
    }

    /* renamed from: i */
    public final void m147648i() {
        m147647h();
        if (this.f135513b.isEmpty() && !(this.f135513b instanceof ArrayList)) {
            this.f135513b = new ArrayList(this.f135512a);
        }
    }

    /* renamed from: m */
    public final SortedMap<K, V> m147652m() {
        m147647h();
        if (this.f135514c.isEmpty() && !(this.f135514c instanceof TreeMap)) {
            this.f135514c = new TreeMap();
        }
        return (SortedMap) this.f135514c;
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public V put(K k11, V v11) {
        m147647h();
        int iM147646g = m147646g(k11);
        if (iM147646g >= 0) {
            return this.f135513b.get(iM147646g).setValue(v11);
        }
        m147648i();
        int i11 = -(iM147646g + 1);
        if (i11 >= this.f135512a) {
            return m147652m().put(k11, v11);
        }
        int size = this.f135513b.size();
        int i12 = this.f135512a;
        if (size == i12) {
            C36241s<K, V>.c cVarRemove = this.f135513b.remove(i12 - 1);
            m147652m().put(cVarRemove.getKey(), cVarRemove.getValue());
        }
        this.f135513b.add(i11, new c(k11, v11));
        return null;
    }

    /* renamed from: r */
    public final V m147656r(int i11) {
        m147647h();
        V value = this.f135513b.remove(i11).getValue();
        if (!this.f135514c.isEmpty()) {
            Iterator<Map.Entry<K, V>> it = m147652m().entrySet().iterator();
            this.f135513b.add(new c(this, it.next()));
            it.remove();
        }
        return value;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        m147647h();
        Comparable comparable = (Comparable) obj;
        int iM147646g = m147646g(comparable);
        if (iM147646g >= 0) {
            return m147656r(iM147646g);
        }
        if (this.f135514c.isEmpty()) {
            return null;
        }
        return this.f135514c.remove(comparable);
    }
}
