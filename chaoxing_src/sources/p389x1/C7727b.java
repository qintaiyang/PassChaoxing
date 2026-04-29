package p389x1;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.TreeSet;
import org.json.alipay.a;
import p399y1.C7800a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: x1.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C7727b implements InterfaceC7734i, InterfaceC7735j {
    @Override // p389x1.InterfaceC7735j
    /* renamed from: a */
    public final Object mo25339a(Object obj) {
        ArrayList arrayList = new ArrayList();
        Iterator it = ((Iterable) obj).iterator();
        while (it.hasNext()) {
            arrayList.add(C7731f.m25346b(it.next()));
        }
        return arrayList;
    }

    /* renamed from: c */
    public static Collection<Object> m25342c(Class<?> cls, Type type) {
        if (cls == AbstractCollection.class) {
            return new ArrayList();
        }
        if (cls.isAssignableFrom(HashSet.class)) {
            return new HashSet();
        }
        if (cls.isAssignableFrom(LinkedHashSet.class)) {
            return new LinkedHashSet();
        }
        if (cls.isAssignableFrom(TreeSet.class)) {
            return new TreeSet();
        }
        if (cls.isAssignableFrom(ArrayList.class)) {
            return new ArrayList();
        }
        if (cls.isAssignableFrom(EnumSet.class)) {
            return EnumSet.noneOf((Class) (type instanceof ParameterizedType ? ((ParameterizedType) type).getActualTypeArguments()[0] : Object.class));
        }
        try {
            return (Collection) cls.newInstance();
        } catch (Exception unused) {
            throw new IllegalArgumentException("create instane error, class " + cls.getName());
        }
    }

    @Override // p389x1.InterfaceC7734i, p389x1.InterfaceC7735j
    /* renamed from: a */
    public final boolean mo25340a(Class<?> cls) {
        return Collection.class.isAssignableFrom(cls);
    }

    @Override // p389x1.InterfaceC7734i
    /* renamed from: b */
    public final Object mo25341b(Object obj, Type type) {
        if (!obj.getClass().equals(a.class)) {
            return null;
        }
        a aVar = (a) obj;
        Collection<Object> collectionM25342c = m25342c(C7800a.m25742a(type), type);
        if (type instanceof ParameterizedType) {
            Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
            for (int i9 = 0; i9 < aVar.a(); i9++) {
                collectionM25342c.add(C7730e.m25343a(aVar.a(i9), type2));
            }
            return collectionM25342c;
        }
        throw new IllegalArgumentException("Does not support the implement for generics.");
    }
}
