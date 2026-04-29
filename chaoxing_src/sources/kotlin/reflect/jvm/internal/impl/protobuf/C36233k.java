package kotlin.reflect.jvm.internal.impl.protobuf;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.protobuf.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C36233k extends AbstractList<String> implements RandomAccess, InterfaceC36234l {

    /* renamed from: b */
    public static final InterfaceC36234l f135484b = new C36233k().mo147618p();

    /* renamed from: a */
    public final List<Object> f135485a;

    public C36233k() {
        this.f135485a = new ArrayList();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends String> collection) {
        return addAll(size(), collection);
    }

    /* renamed from: c */
    public static AbstractC36226d m147610c(Object obj) {
        return obj instanceof AbstractC36226d ? (AbstractC36226d) obj : obj instanceof String ? AbstractC36226d.m147504h((String) obj) : AbstractC36226d.m147502e((byte[]) obj);
    }

    /* renamed from: d */
    public static String m147611d(Object obj) {
        return obj instanceof String ? (String) obj : obj instanceof AbstractC36226d ? ((AbstractC36226d) obj).m147519z() : C36230h.m147603b((byte[]) obj);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36234l
    /* renamed from: D */
    public AbstractC36226d mo147612D(int i11) {
        Object obj = this.f135485a.get(i11);
        AbstractC36226d abstractC36226dM147610c = m147610c(obj);
        if (abstractC36226dM147610c != obj) {
            this.f135485a.set(i11, abstractC36226dM147610c);
        }
        return abstractC36226dM147610c;
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void add(int i11, String str) {
        this.f135485a.add(i11, str);
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int i11, Collection<? extends String> collection) {
        if (collection instanceof InterfaceC36234l) {
            collection = ((InterfaceC36234l) collection).mo147619v();
        }
        boolean zAddAll = this.f135485a.addAll(i11, collection);
        ((AbstractList) this).modCount++;
        return zAddAll;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36234l
    /* renamed from: c0 */
    public void mo147614c0(AbstractC36226d abstractC36226d) {
        this.f135485a.add(abstractC36226d);
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        this.f135485a.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public String get(int i11) {
        Object obj = this.f135485a.get(i11);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof AbstractC36226d) {
            AbstractC36226d abstractC36226d = (AbstractC36226d) obj;
            String strM147519z = abstractC36226d.m147519z();
            if (abstractC36226d.mo147512n()) {
                this.f135485a.set(i11, strM147519z);
            }
            return strM147519z;
        }
        byte[] bArr = (byte[]) obj;
        String strM147603b = C36230h.m147603b(bArr);
        if (C36230h.m147602a(bArr)) {
            this.f135485a.set(i11, strM147603b);
        }
        return strM147603b;
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public String remove(int i11) {
        Object objRemove = this.f135485a.remove(i11);
        ((AbstractList) this).modCount++;
        return m147611d(objRemove);
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public String set(int i11, String str) {
        return m147611d(this.f135485a.set(i11, str));
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36234l
    /* renamed from: p */
    public InterfaceC36234l mo147618p() {
        return new C36242t(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f135485a.size();
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36234l
    /* renamed from: v */
    public List<?> mo147619v() {
        return Collections.unmodifiableList(this.f135485a);
    }

    public C36233k(InterfaceC36234l interfaceC36234l) {
        this.f135485a = new ArrayList(interfaceC36234l.size());
        addAll(interfaceC36234l);
    }
}
