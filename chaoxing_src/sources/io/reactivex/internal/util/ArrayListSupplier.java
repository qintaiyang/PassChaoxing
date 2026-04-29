package io.reactivex.internal.util;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import r40.InterfaceC39440o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public enum ArrayListSupplier implements Callable<List<Object>>, InterfaceC39440o<Object, List<Object>> {
    INSTANCE;

    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ List<Object> call() throws Exception {
        NBSRunnableInstrumentation.preRunMethod(this);
        List<Object> listCall2 = call2();
        NBSRunnableInstrumentation.sufRunMethod(this);
        return listCall2;
    }

    ArrayListSupplier() {
    }

    public static <T> Callable<List<T>> asCallable() {
        return INSTANCE;
    }

    public static <T, O> InterfaceC39440o<O, List<T>> asFunction() {
        return INSTANCE;
    }

    @Override // r40.InterfaceC39440o
    public List<Object> apply(Object obj) throws Exception {
        return new ArrayList();
    }

    @Override // java.util.concurrent.Callable
    /* renamed from: call, reason: avoid collision after fix types in other method */
    public List<Object> call2() throws Exception {
        NBSRunnableInstrumentation.preRunMethod(this);
        ArrayList arrayList = new ArrayList();
        NBSRunnableInstrumentation.sufRunMethod(this);
        return arrayList;
    }
}
