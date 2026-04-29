package p336rx.subjects;

import p336rx.C6842e;
import p336rx.InterfaceC6848f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.subjects.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public abstract class AbstractC7160d<T, R> extends C6842e<R> implements InterfaceC6848f<T> {
    /* renamed from: u7 */
    public abstract boolean mo23122u7();

    public AbstractC7160d(C6842e.a<R> aVar) {
        super(aVar);
    }

    /* renamed from: v7 */
    public final C7159c<T, R> m23937v7() {
        if (getClass() == C7159c.class) {
            return (C7159c) this;
        }
        return new C7159c<>(this);
    }
}
