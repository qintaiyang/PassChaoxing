package p793nw;

import android.util.Property;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: nw.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class AbstractC38024c<T> extends Property<T, Integer> {
    /* renamed from: b */
    public abstract void mo156618b(T object, int value);

    public AbstractC38024c(String name) {
        super(Integer.class, name);
    }

    @Override // android.util.Property
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void set(T object, Integer value) {
        mo156618b(object, value.intValue());
    }
}
