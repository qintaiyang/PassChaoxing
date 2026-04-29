package p933rx.internal.schedulers;

import f90.C33015c;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import p933rx.functions.InterfaceCallableC39658n;
import p933rx.internal.util.RxThreadFactory;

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
        InterfaceCallableC39658n<? extends ScheduledExecutorService> interfaceCallableC39658nM134172j = C33015c.m134172j();
        if (interfaceCallableC39658nM134172j == null) {
            return createDefault();
        }
        return interfaceCallableC39658nM134172j.call();
    }
}
