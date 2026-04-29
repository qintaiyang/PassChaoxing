package com.efs.sdk.memleaksdk.monitor.internal;

import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;

/* renamed from: com.efs.sdk.memleaksdk.monitor.internal.bp */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public interface InterfaceC25614bp {

    /* renamed from: b */
    @NotNull
    public static final a f97858b = a.f97859a;

    /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.bp$b */
    public enum b {
        PARSING_HEAP_DUMP,
        EXTRACTING_METADATA,
        FINDING_RETAINED_OBJECTS,
        FINDING_PATHS_TO_RETAINED_OBJECTS,
        FINDING_DOMINATORS,
        INSPECTING_OBJECTS,
        COMPUTING_NATIVE_RETAINED_SIZE,
        COMPUTING_RETAINED_SIZE,
        BUILDING_LEAK_TRACES,
        REPORTING_HEAP_ANALYSIS
    }

    /* renamed from: a */
    void mo104443a(@NotNull b bVar);

    /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.bp$a */
    public static final class a {

        /* renamed from: a */
        static final /* synthetic */ a f97859a = new a();

        /* renamed from: b */
        @NotNull
        private static final InterfaceC25614bp f97860b = C42195a.f97861a;

        /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.bp$a$a, reason: collision with other inner class name */
        public static final class C42195a implements InterfaceC25614bp {

            /* renamed from: a */
            public static final C42195a f97861a = new C42195a();

            @Override // com.efs.sdk.memleaksdk.monitor.internal.InterfaceC25614bp
            /* renamed from: a */
            public final void mo104443a(@NotNull b it) {
                C35645f0.m144276p(it, "it");
            }
        }

        private a() {
        }
    }
}
