package androidx.camera.core.impl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.camera.core.impl.Config;
import java.util.Set;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: androidx.camera.core.impl.c0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final /* synthetic */ class C0686c0 {
    /* renamed from: a */
    public static boolean m1292a(ReadableConfig readableConfig, @NonNull Config.Option option) {
        return readableConfig.getConfig().containsOption(option);
    }

    /* renamed from: b */
    public static void m1293b(ReadableConfig readableConfig, @NonNull String str, @NonNull Config.OptionMatcher optionMatcher) {
        readableConfig.getConfig().findOptions(str, optionMatcher);
    }

    @NonNull
    /* renamed from: c */
    public static Config.OptionPriority m1294c(ReadableConfig readableConfig, @NonNull Config.Option option) {
        return readableConfig.getConfig().getOptionPriority(option);
    }

    @NonNull
    /* renamed from: d */
    public static Set m1295d(ReadableConfig readableConfig, @NonNull Config.Option option) {
        return readableConfig.getConfig().getPriorities(option);
    }

    @NonNull
    /* renamed from: e */
    public static Set m1296e(ReadableConfig readableConfig) {
        return readableConfig.getConfig().listOptions();
    }

    @Nullable
    /* renamed from: f */
    public static Object m1297f(ReadableConfig readableConfig, @NonNull Config.Option option) {
        return readableConfig.getConfig().retrieveOption(option);
    }

    @Nullable
    /* renamed from: g */
    public static Object m1298g(ReadableConfig readableConfig, @NonNull Config.Option option, @Nullable Object obj) {
        return readableConfig.getConfig().retrieveOption(option, obj);
    }

    @Nullable
    /* renamed from: h */
    public static Object m1299h(ReadableConfig readableConfig, @NonNull Config.Option option, @NonNull Config.OptionPriority optionPriority) {
        return readableConfig.getConfig().retrieveOptionWithPriority(option, optionPriority);
    }
}
