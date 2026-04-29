package p933rx.subjects;

import p933rx.C39625e;
import p933rx.InterfaceC39631f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.subjects.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public abstract class AbstractC39943d<T, R> extends C39625e<R> implements InterfaceC39631f<T> {
    /* renamed from: u7 */
    public abstract boolean mo161568u7();

    public AbstractC39943d(C39625e.a<R> aVar) {
        super(aVar);
    }

    /* renamed from: v7 */
    public final C39942c<T, R> m162383v7() {
        if (getClass() == C39942c.class) {
            return (C39942c) this;
        }
        return new C39942c<>(this);
    }
}
