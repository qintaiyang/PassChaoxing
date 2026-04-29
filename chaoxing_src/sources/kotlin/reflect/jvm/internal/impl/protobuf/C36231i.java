package kotlin.reflect.jvm.internal.impl.protobuf;

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.protobuf.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C36231i extends C36232j {

    /* renamed from: e */
    public final InterfaceC36236n f135477e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.protobuf.i$b */
    public static class b<K> implements Map.Entry<K, Object> {

        /* renamed from: a */
        public Map.Entry<K, C36231i> f135478a;

        public b(Map.Entry<K, C36231i> entry) {
            this.f135478a = entry;
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.f135478a.getKey();
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            C36231i value = this.f135478a.getValue();
            if (value == null) {
                return null;
            }
            return value.m147604e();
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            if (obj instanceof InterfaceC36236n) {
                return this.f135478a.getValue().m147609d((InterfaceC36236n) obj);
            }
            throw new IllegalArgumentException("LazyField now only used for MessageSet, and the value of MessageSet must be an instance of MessageLite");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.protobuf.i$c */
    public static class c<K> implements Iterator<Map.Entry<K, Object>> {

        /* renamed from: a */
        public Iterator<Map.Entry<K, Object>> f135479a;

        @Override // java.util.Iterator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, Object> next() {
            Map.Entry<K, Object> next = this.f135479a.next();
            return next.getValue() instanceof C36231i ? new b(next) : next;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f135479a.hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            this.f135479a.remove();
        }

        public c(Iterator<Map.Entry<K, Object>> it) {
            this.f135479a = it;
        }
    }

    /* renamed from: e */
    public InterfaceC36236n m147604e() {
        return m147608c(this.f135477e);
    }

    public boolean equals(Object obj) {
        return m147604e().equals(obj);
    }

    public int hashCode() {
        return m147604e().hashCode();
    }

    public String toString() {
        return m147604e().toString();
    }
}
