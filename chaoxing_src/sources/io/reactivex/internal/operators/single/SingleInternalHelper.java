package io.reactivex.internal.operators.single;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import io.reactivex.AbstractC34821j;
import io.reactivex.AbstractC34882z;
import io.reactivex.InterfaceC34832o0;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.Callable;
import org.reactivestreams.Publisher;
import r40.InterfaceC39440o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class SingleInternalHelper {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public enum NoSuchElementCallable implements Callable<NoSuchElementException> {
        INSTANCE;

        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        @Override // java.util.concurrent.Callable
        public /* bridge */ /* synthetic */ NoSuchElementException call() throws Exception {
            NBSRunnableInstrumentation.preRunMethod(this);
            NoSuchElementException noSuchElementExceptionCall2 = call2();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return noSuchElementExceptionCall2;
        }

        NoSuchElementCallable() {
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: call, reason: avoid collision after fix types in other method */
        public NoSuchElementException call2() throws Exception {
            NBSRunnableInstrumentation.preRunMethod(this);
            NoSuchElementException noSuchElementException = new NoSuchElementException();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return noSuchElementException;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum ToFlowable implements InterfaceC39440o<InterfaceC34832o0, Publisher> {
        INSTANCE;

        @Override // r40.InterfaceC39440o
        public Publisher apply(InterfaceC34832o0 interfaceC34832o0) {
            return new SingleToFlowable(interfaceC34832o0);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum ToObservable implements InterfaceC39440o<InterfaceC34832o0, AbstractC34882z> {
        INSTANCE;

        @Override // r40.InterfaceC39440o
        public AbstractC34882z apply(InterfaceC34832o0 interfaceC34832o0) {
            return new SingleToObservable(interfaceC34832o0);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.single.SingleInternalHelper$a */
    public static final class C34743a<T> implements Iterable<AbstractC34821j<T>> {

        /* renamed from: a */
        public final Iterable<? extends InterfaceC34832o0<? extends T>> f131774a;

        @Override // java.lang.Iterable
        public Iterator<AbstractC34821j<T>> iterator() {
            return new C34744b(this.f131774a.iterator());
        }

        public C34743a(Iterable<? extends InterfaceC34832o0<? extends T>> iterable) {
            this.f131774a = iterable;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.single.SingleInternalHelper$b */
    public static final class C34744b<T> implements Iterator<AbstractC34821j<T>> {

        /* renamed from: a */
        public final Iterator<? extends InterfaceC34832o0<? extends T>> f131775a;

        @Override // java.util.Iterator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AbstractC34821j<T> next() {
            return new SingleToFlowable(this.f131775a.next());
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f131775a.hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        public C34744b(Iterator<? extends InterfaceC34832o0<? extends T>> it) {
            this.f131775a = it;
        }
    }

    /* renamed from: a */
    public static <T> Callable<NoSuchElementException> m138379a() {
        return NoSuchElementCallable.INSTANCE;
    }

    /* renamed from: b */
    public static <T> Iterable<? extends AbstractC34821j<T>> m138380b(Iterable<? extends InterfaceC34832o0<? extends T>> iterable) {
        return new C34743a(iterable);
    }

    /* renamed from: c */
    public static <T> InterfaceC39440o<InterfaceC34832o0<? extends T>, Publisher<? extends T>> m138381c() {
        return ToFlowable.INSTANCE;
    }

    /* renamed from: d */
    public static <T> InterfaceC39440o<InterfaceC34832o0<? extends T>, AbstractC34882z<? extends T>> m138382d() {
        return ToObservable.INSTANCE;
    }

    public SingleInternalHelper() {
        throw new IllegalStateException("No instances!");
    }
}
