package kotlin.reflect.jvm.internal;

import java.util.Comparator;
import q50.InterfaceC39214p;

/* renamed from: kotlin.reflect.jvm.internal.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C36560m implements Comparator {

    /* renamed from: a */
    public final InterfaceC39214p f136285a;

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return KDeclarationContainerImpl.m144981I(this.f136285a, obj, obj2);
    }

    public C36560m(InterfaceC39214p interfaceC39214p) {
        this.f136285a = interfaceC39214p;
    }
}
