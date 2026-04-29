package com.networkbench.agent.impl.base;

import android.app.Application;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.networkbench.agent.impl.base.Logger;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.InterfaceC35700o;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;
import p50.InterfaceC38930o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class MonitorManager {

    @NotNull
    public static final MonitorManager INSTANCE = new MonitorManager();

    @NotNull
    private static final ConcurrentHashMap<Class<?>, Monitor<?>> MONITOR_MAP = new ConcurrentHashMap<>();
    public static CommonConfig commonConfig;

    @InterfaceC38930o
    @NotNull
    public static final <M extends MonitorConfig<?>> MonitorManager addMonitorConfig(@NotNull M config) throws IllegalAccessException, InstantiationException {
        Monitor<?> monitor;
        Object obj;
        C35645f0.m144276p(config, "config");
        MonitorManager monitorManager = INSTANCE;
        Type genericSuperclass = config.getClass().getGenericSuperclass();
        while (genericSuperclass instanceof Class) {
            genericSuperclass = ((Class) genericSuperclass).getGenericSuperclass();
        }
        if (!(genericSuperclass instanceof ParameterizedType)) {
            throw new RuntimeException("config must be parameterized");
        }
        Type type = ((ParameterizedType) genericSuperclass).getActualTypeArguments()[0];
        if (type == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.Class<com.networkbench.agent.impl.base.Monitor<M>>");
        }
        Class<?> cls = (Class) type;
        if (MONITOR_MAP.containsKey(cls)) {
            return monitorManager;
        }
        try {
            obj = cls.getDeclaredField("INSTANCE").get(null);
        } catch (Throwable unused) {
            Object objNewInstance = cls.newInstance();
            if (objNewInstance == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.networkbench.agent.impl.base.Monitor<M>");
            }
            monitor = (Monitor) objNewInstance;
        }
        if (obj == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.networkbench.agent.impl.base.Monitor<M>");
        }
        monitor = (Monitor) obj;
        MONITOR_MAP.put(cls, monitor);
        CommonConfig commonConfig2 = commonConfig;
        if (commonConfig2 == null) {
            C35645f0.m144260S("commonConfig");
        }
        monitor.init(commonConfig2, config);
        monitorManager.logMonitorEvent(monitor);
        return monitorManager;
    }

    @InterfaceC38930o
    @NotNull
    public static final Application getApplication() {
        CommonConfig commonConfig2 = commonConfig;
        if (commonConfig2 == null) {
            C35645f0.m144260S("commonConfig");
        }
        return commonConfig2.getApplication();
    }

    @InterfaceC35700o(message = "Use Monitor Directly")
    @InterfaceC38930o
    @NotNull
    public static final <M extends Monitor<?>> M getMonitor(@NotNull Class<M> clazz) {
        C35645f0.m144276p(clazz, "clazz");
        Monitor<?> monitor = MONITOR_MAP.get(clazz);
        if (monitor != null) {
            return (M) monitor;
        }
        throw new NullPointerException("null cannot be cast to non-null type M");
    }

    @InterfaceC38930o
    @NotNull
    public static final MonitorManager initCommonConfig(@NotNull CommonConfig commonConfig2) {
        C35645f0.m144276p(commonConfig2, "commonConfig");
        MonitorManager monitorManager = INSTANCE;
        commonConfig = commonConfig2;
        return monitorManager;
    }

    @InterfaceC35700o(message = "Use Monitor#isInitialized Directly")
    @InterfaceC38930o
    public static final <M extends Monitor<?>> boolean isInitialized(@NotNull Class<M> clazz) {
        C35645f0.m144276p(clazz, "clazz");
        return MONITOR_MAP.get(clazz) != null;
    }

    @NotNull
    public final CommonConfig getCommonConfig$koom_monitor_base_release() {
        CommonConfig commonConfig2 = commonConfig;
        if (commonConfig2 == null) {
            C35645f0.m144260S("commonConfig");
        }
        return commonConfig2;
    }

    @NotNull
    public final ConcurrentHashMap<Class<?>, Monitor<?>> getMONITOR_MAP$koom_monitor_base_release() {
        return MONITOR_MAP;
    }

    public final void setCommonConfig$koom_monitor_base_release(@NotNull CommonConfig commonConfig2) {
        C35645f0.m144276p(commonConfig2, "<set-?>");
        commonConfig = commonConfig2;
    }

    private MonitorManager() {
    }

    private final <C> void logMonitorEvent(Monitor<C> monitor) {
        if (!Monitor_ApplicationKt.isForeground(getApplication())) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(monitor.getLogParams());
        Logger.DefaultImpls.addCustomStatEvent$default(MonitorLogger.INSTANCE, "switch-stat", new JSONObject((Map) linkedHashMap).toString(), false, 4, null);
    }

    @InterfaceC38930o
    public static final void onApplicationCreate() {
        Monitor_ApplicationKt.registerApplicationExtension();
        INSTANCE.registerMonitorEventObserver();
    }

    private final void registerMonitorEventObserver() {
        LifecycleOwner lifecycleOwner = ProcessLifecycleOwner.get();
        C35645f0.m144275o(lifecycleOwner, "ProcessLifecycleOwner.get()");
        lifecycleOwner.getLifecycle().addObserver(new LifecycleEventObserver() { // from class: com.networkbench.agent.impl.base.MonitorManager.registerMonitorEventObserver.1
            private boolean mHasLogMonitorEvent;

            private final void logAllMonitorEvent() {
                if (this.mHasLogMonitorEvent) {
                    return;
                }
                this.mHasLogMonitorEvent = true;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Iterator<Map.Entry<Class<?>, Monitor<?>>> it = MonitorManager.INSTANCE.getMONITOR_MAP$koom_monitor_base_release().entrySet().iterator();
                while (it.hasNext()) {
                    linkedHashMap.putAll(it.next().getValue().getLogParams());
                }
                Logger.DefaultImpls.addCustomStatEvent$default(MonitorLogger.INSTANCE, "switch-stat", new JSONObject((Map) linkedHashMap).toString(), false, 4, null);
            }

            @Override // androidx.lifecycle.LifecycleEventObserver
            public void onStateChanged(@NotNull LifecycleOwner source, @NotNull Lifecycle.Event event) {
                C35645f0.m144276p(source, "source");
                C35645f0.m144276p(event, "event");
                if (event == Lifecycle.Event.ON_START) {
                    logAllMonitorEvent();
                }
            }
        });
    }
}
