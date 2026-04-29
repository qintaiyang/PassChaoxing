package kotlin.collections;

import java.util.Iterator;
import org.jetbrains.annotations.NotNull;
import r50.InterfaceC39452a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.collections.x1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC35430x1 implements Iterator<Short>, InterfaceC39452a {
    /* renamed from: c */
    public abstract short mo143462c();

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @NotNull
    /* renamed from: a */
    public final Short m143461a() {
        return Short.valueOf(mo143462c());
    }

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ Short next() {
        return Short.valueOf(mo143462c());
    }
}
