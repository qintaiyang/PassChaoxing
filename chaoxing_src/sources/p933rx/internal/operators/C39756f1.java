package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import p933rx.AbstractC39923l;
import p933rx.C39625e;
import p933rx.Notification;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.f1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39756f1<T> implements C39625e.b<T, Notification<T>> {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.f1$a */
    public class a extends AbstractC39923l<Notification<T>> {

        /* renamed from: f */
        public boolean f144601f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC39923l f144602g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC39923l abstractC39923l, AbstractC39923l abstractC39923l2) {
            super(abstractC39923l);
            this.f144602g = abstractC39923l2;
        }

        @Override // p933rx.InterfaceC39631f
        /* renamed from: J, reason: merged with bridge method [inline-methods] */
        public void onNext(Notification<T> notification) {
            int i11 = b.f144604a[notification.m160861f().ordinal()];
            if (i11 == 1) {
                if (this.f144601f) {
                    return;
                }
                this.f144602g.onNext(notification.m160863h());
            } else {
                if (i11 == 2) {
                    onError(notification.m160862g());
                    return;
                }
                if (i11 == 3) {
                    onCompleted();
                    return;
                }
                onError(new IllegalArgumentException("Unsupported notification type: " + notification));
            }
        }

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            if (this.f144601f) {
                return;
            }
            this.f144601f = true;
            this.f144602g.onCompleted();
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            if (this.f144601f) {
                return;
            }
            this.f144601f = true;
            this.f144602g.onError(th2);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.f1$c */
    public static final class c {

        /* renamed from: a */
        public static final C39756f1<Object> f144605a = new C39756f1<>();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.f1$b */
    public static /* synthetic */ class b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f144604a;

        static {
            int[] iArr = new int[Notification.Kind.values().length];
            f144604a = iArr;
            try {
                iArr[Notification.Kind.OnNext.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f144604a[Notification.Kind.OnError.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f144604a[Notification.Kind.OnCompleted.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* renamed from: g */
    public static C39756f1 m161816g() {
        return c.f144605a;
    }

    @Override // p933rx.functions.InterfaceC39659o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC39923l<? super Notification<T>> abstractC39923lM161817f = m161817f((AbstractC39923l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC39923lM161817f;
    }

    /* renamed from: f */
    public AbstractC39923l<? super Notification<T>> m161817f(AbstractC39923l<? super T> abstractC39923l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        a aVar = new a(abstractC39923l, abstractC39923l);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return aVar;
    }
}
