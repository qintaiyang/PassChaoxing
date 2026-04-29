package p336rx.internal.schedulers;

import f90.C5874c;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import p336rx.functions.InterfaceCallableC6875n;
import p336rx.internal.util.RxThreadFactory;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
enum GenericScheduledExecutorServiceFactory {
    ;

    static final String THREAD_NAME_PREFIX = "RxScheduledExecutorPool-";
    static final RxThreadFactory THREAD_FACTORY = new RxThreadFactory(THREAD_NAME_PREFIX);

    public static ScheduledExecutorService createDefault() {
        return Executors.newScheduledThreadPool(1, threadFactory());
    }

    public static ThreadFactory threadFactory() {
        return THREAD_FACTORY;
    }

    public static ScheduledExecutorService create() {
        InterfaceCallableC6875n<? extends ScheduledExecutorService> interfaceCallableC6875nM19791j = C5874c.m19791j();
        if (interfaceCallableC6875nM19791j == null) {
            return createDefault();
        }
        return interfaceCallableC6875nM19791j.call();
    }
}
