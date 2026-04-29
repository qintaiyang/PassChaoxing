package androidx.slidingpanelayout.widget;

import android.app.Activity;
import androidx.slidingpanelayout.widget.FoldingFeatureObserver;
import androidx.window.layout.DisplayFeature;
import androidx.window.layout.FoldingFeature;
import androidx.window.layout.WindowInfoTracker;
import androidx.window.layout.WindowLayoutInfo;
import h50.InterfaceC33546d;
import java.util.Iterator;
import java.util.concurrent.Executor;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.C35645f0;
import kotlinx.coroutines.C37084j;
import kotlinx.coroutines.C37115p0;
import kotlinx.coroutines.C37126r1;
import kotlinx.coroutines.InterfaceC36798c2;
import kotlinx.coroutines.InterfaceC37110o0;
import kotlinx.coroutines.flow.C36953g;
import kotlinx.coroutines.flow.InterfaceC36951e;
import kotlinx.coroutines.flow.InterfaceC36952f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class FoldingFeatureObserver {

    @NotNull
    private final Executor executor;

    @Nullable
    private InterfaceC36798c2 job;

    @Nullable
    private OnFoldingFeatureChangeListener onFoldingFeatureChangeListener;

    @NotNull
    private final WindowInfoTracker windowInfoTracker;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface OnFoldingFeatureChangeListener {
        void onFoldingFeatureChange(@NotNull FoldingFeature foldingFeature);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC33546d(m135785c = "androidx.slidingpanelayout.widget.FoldingFeatureObserver$registerLayoutStateChangeCallback$1", m135786f = "FoldingFeatureObserver.kt", m135787i = {}, m135788l = {97}, m135789m = "invokeSuspend", m135790n = {}, m135791s = {})
    /* renamed from: androidx.slidingpanelayout.widget.FoldingFeatureObserver$registerLayoutStateChangeCallback$1 */
    public static final class C20871 extends SuspendLambda implements InterfaceC39214p<InterfaceC37110o0, InterfaceC35446e<? super C35487h2>, Object> {
        final /* synthetic */ Activity $activity;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C20871(Activity activity, InterfaceC35446e<? super C20871> interfaceC35446e) {
            super(2, interfaceC35446e);
            this.$activity = activity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final InterfaceC35446e<C35487h2> create(@Nullable Object obj, @NotNull InterfaceC35446e<?> interfaceC35446e) {
            return FoldingFeatureObserver.this.new C20871(this.$activity, interfaceC35446e);
        }

        @Override // q50.InterfaceC39214p
        @Nullable
        public final Object invoke(@NotNull InterfaceC37110o0 interfaceC37110o0, @Nullable InterfaceC35446e<? super C35487h2> interfaceC35446e) {
            return ((C20871) create(interfaceC37110o0, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object objM143544l = C35460b.m143544l();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 == 1) {
                    C35328a1.m140697n(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                C35328a1.m140697n(obj);
                final InterfaceC36951e<WindowLayoutInfo> interfaceC36951eWindowLayoutInfo = FoldingFeatureObserver.this.windowInfoTracker.windowLayoutInfo(this.$activity);
                final FoldingFeatureObserver foldingFeatureObserver = FoldingFeatureObserver.this;
                InterfaceC36951e interfaceC36951eM152174g0 = C36953g.m152174g0(new InterfaceC36951e<FoldingFeature>() { // from class: androidx.slidingpanelayout.widget.FoldingFeatureObserver$registerLayoutStateChangeCallback$1$invokeSuspend$$inlined$mapNotNull$1

                    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
                    /* renamed from: androidx.slidingpanelayout.widget.FoldingFeatureObserver$registerLayoutStateChangeCallback$1$invokeSuspend$$inlined$mapNotNull$1$2, reason: invalid class name */
                    public static final class AnonymousClass2 implements InterfaceC36952f<WindowLayoutInfo> {
                        final /* synthetic */ InterfaceC36952f $this_unsafeFlow$inlined;
                        final /* synthetic */ FoldingFeatureObserver this$0;

                        @InterfaceC33546d(m135785c = "androidx.slidingpanelayout.widget.FoldingFeatureObserver$registerLayoutStateChangeCallback$1$invokeSuspend$$inlined$mapNotNull$1$2", m135786f = "FoldingFeatureObserver.kt", m135787i = {}, m135788l = {138}, m135789m = "emit", m135790n = {}, m135791s = {})
                        /* renamed from: androidx.slidingpanelayout.widget.FoldingFeatureObserver$registerLayoutStateChangeCallback$1$invokeSuspend$$inlined$mapNotNull$1$2$1, reason: invalid class name */
                        public static final class AnonymousClass1 extends ContinuationImpl {
                            Object L$0;
                            int label;
                            /* synthetic */ Object result;

                            public AnonymousClass1(InterfaceC35446e interfaceC35446e) {
                                super(interfaceC35446e);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            @Nullable
                            public final Object invokeSuspend(@NotNull Object obj) {
                                this.result = obj;
                                this.label |= Integer.MIN_VALUE;
                                return AnonymousClass2.this.emit(null, this);
                            }
                        }

                        public AnonymousClass2(InterfaceC36952f interfaceC36952f, FoldingFeatureObserver foldingFeatureObserver) {
                            this.$this_unsafeFlow$inlined = interfaceC36952f;
                            this.this$0 = foldingFeatureObserver;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                        @Override // kotlinx.coroutines.flow.InterfaceC36952f
                        @Nullable
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public Object emit(WindowLayoutInfo windowLayoutInfo, @NotNull InterfaceC35446e interfaceC35446e) throws Throwable {
                            AnonymousClass1 anonymousClass1;
                            if (interfaceC35446e instanceof AnonymousClass1) {
                                anonymousClass1 = (AnonymousClass1) interfaceC35446e;
                                int i11 = anonymousClass1.label;
                                if ((i11 & Integer.MIN_VALUE) != 0) {
                                    anonymousClass1.label = i11 - Integer.MIN_VALUE;
                                } else {
                                    anonymousClass1 = new AnonymousClass1(interfaceC35446e);
                                }
                            }
                            Object obj = anonymousClass1.result;
                            Object objM143544l = C35460b.m143544l();
                            int i12 = anonymousClass1.label;
                            if (i12 == 0) {
                                C35328a1.m140697n(obj);
                                InterfaceC36952f interfaceC36952f = this.$this_unsafeFlow$inlined;
                                FoldingFeature foldingFeature = this.this$0.getFoldingFeature(windowLayoutInfo);
                                if (foldingFeature != null) {
                                    anonymousClass1.label = 1;
                                    if (interfaceC36952f.emit(foldingFeature, anonymousClass1) == objM143544l) {
                                        return objM143544l;
                                    }
                                }
                            } else {
                                if (i12 != 1) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                C35328a1.m140697n(obj);
                            }
                            return C35487h2.f133515a;
                        }
                    }

                    @Override // kotlinx.coroutines.flow.InterfaceC36951e
                    @Nullable
                    public Object collect(@NotNull InterfaceC36952f<? super FoldingFeature> interfaceC36952f, @NotNull InterfaceC35446e interfaceC35446e) {
                        Object objCollect = interfaceC36951eWindowLayoutInfo.collect(new AnonymousClass2(interfaceC36952f, foldingFeatureObserver), interfaceC35446e);
                        return objCollect == C35460b.m143544l() ? objCollect : C35487h2.f133515a;
                    }
                });
                final FoldingFeatureObserver foldingFeatureObserver2 = FoldingFeatureObserver.this;
                InterfaceC36952f<FoldingFeature> interfaceC36952f = new InterfaceC36952f<FoldingFeature>() { // from class: androidx.slidingpanelayout.widget.FoldingFeatureObserver$registerLayoutStateChangeCallback$1$invokeSuspend$$inlined$collect$1
                    @Override // kotlinx.coroutines.flow.InterfaceC36952f
                    @Nullable
                    public Object emit(FoldingFeature foldingFeature, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) {
                        C35487h2 c35487h2;
                        FoldingFeature foldingFeature2 = foldingFeature;
                        FoldingFeatureObserver.OnFoldingFeatureChangeListener onFoldingFeatureChangeListener = foldingFeatureObserver2.onFoldingFeatureChangeListener;
                        if (onFoldingFeatureChangeListener == null) {
                            c35487h2 = null;
                        } else {
                            onFoldingFeatureChangeListener.onFoldingFeatureChange(foldingFeature2);
                            c35487h2 = C35487h2.f133515a;
                        }
                        return c35487h2 == C35460b.m143544l() ? c35487h2 : C35487h2.f133515a;
                    }
                };
                this.label = 1;
                if (interfaceC36951eM152174g0.collect(interfaceC36952f, this) == objM143544l) {
                    return objM143544l;
                }
            }
            return C35487h2.f133515a;
        }
    }

    public FoldingFeatureObserver(@NotNull WindowInfoTracker windowInfoTracker, @NotNull Executor executor) {
        C35645f0.m144276p(windowInfoTracker, "windowInfoTracker");
        C35645f0.m144276p(executor, "executor");
        this.windowInfoTracker = windowInfoTracker;
        this.executor = executor;
    }

    public final void registerLayoutStateChangeCallback(@NotNull Activity activity) {
        C35645f0.m144276p(activity, "activity");
        InterfaceC36798c2 interfaceC36798c2 = this.job;
        if (interfaceC36798c2 != null) {
            InterfaceC36798c2.a.m151162b(interfaceC36798c2, null, 1, null);
        }
        this.job = C37084j.m152652f(C37115p0.m152713a(C37126r1.m152753c(this.executor)), null, null, new C20871(activity, null), 3, null);
    }

    public final void setOnFoldingFeatureChangeListener(@NotNull OnFoldingFeatureChangeListener onFoldingFeatureChangeListener) {
        C35645f0.m144276p(onFoldingFeatureChangeListener, "onFoldingFeatureChangeListener");
        this.onFoldingFeatureChangeListener = onFoldingFeatureChangeListener;
    }

    public final void unregisterLayoutStateChangeCallback() {
        InterfaceC36798c2 interfaceC36798c2 = this.job;
        if (interfaceC36798c2 == null) {
            return;
        }
        InterfaceC36798c2.a.m151162b(interfaceC36798c2, null, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FoldingFeature getFoldingFeature(WindowLayoutInfo windowLayoutInfo) {
        Object next;
        Iterator<T> it = windowLayoutInfo.getDisplayFeatures().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((DisplayFeature) next) instanceof FoldingFeature) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof FoldingFeature)) {
            return null;
        }
        return (FoldingFeature) next;
    }
}
