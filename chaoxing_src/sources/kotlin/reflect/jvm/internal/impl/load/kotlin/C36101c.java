package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35855d0;
import kotlin.reflect.jvm.internal.impl.descriptors.NotFoundClasses;
import kotlin.reflect.jvm.internal.impl.storage.InterfaceC36414m;
import m60.C37674e;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.load.kotlin.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36101c {
    @NotNull
    /* renamed from: a */
    public static final C36100b m146561a(@NotNull InterfaceC35855d0 module, @NotNull NotFoundClasses notFoundClasses, @NotNull InterfaceC36414m storageManager, @NotNull InterfaceC36114n kotlinClassFinder, @NotNull C37674e jvmMetadataVersion) {
        C35645f0.m144276p(module, "module");
        C35645f0.m144276p(notFoundClasses, "notFoundClasses");
        C35645f0.m144276p(storageManager, "storageManager");
        C35645f0.m144276p(kotlinClassFinder, "kotlinClassFinder");
        C35645f0.m144276p(jvmMetadataVersion, "jvmMetadataVersion");
        C36100b c36100b = new C36100b(module, notFoundClasses, storageManager, kotlinClassFinder);
        c36100b.m146545N(jvmMetadataVersion);
        return c36100b;
    }
}
