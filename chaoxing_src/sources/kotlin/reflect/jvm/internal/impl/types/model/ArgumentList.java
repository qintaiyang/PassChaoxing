package kotlin.reflect.jvm.internal.impl.types.model;

import java.util.ArrayList;
import v60.InterfaceC40673k;
import v60.InterfaceC40674l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ArgumentList extends ArrayList<InterfaceC40674l> implements InterfaceC40673k {
    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof InterfaceC40674l) {
            return contains((InterfaceC40674l) obj);
        }
        return false;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof InterfaceC40674l) {
            return indexOf((InterfaceC40674l) obj);
        }
        return -1;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof InterfaceC40674l) {
            return lastIndexOf((InterfaceC40674l) obj);
        }
        return -1;
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean remove(Object obj) {
        if (obj instanceof InterfaceC40674l) {
            return remove((InterfaceC40674l) obj);
        }
        return false;
    }

    public /* bridge */ boolean contains(InterfaceC40674l interfaceC40674l) {
        return super.contains((Object) interfaceC40674l);
    }

    public /* bridge */ int indexOf(InterfaceC40674l interfaceC40674l) {
        return super.indexOf((Object) interfaceC40674l);
    }

    public /* bridge */ int lastIndexOf(InterfaceC40674l interfaceC40674l) {
        return super.lastIndexOf((Object) interfaceC40674l);
    }

    public /* bridge */ boolean remove(InterfaceC40674l interfaceC40674l) {
        return super.remove((Object) interfaceC40674l);
    }

    public ArgumentList(int i11) {
        super(i11);
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return getSize();
    }
}
