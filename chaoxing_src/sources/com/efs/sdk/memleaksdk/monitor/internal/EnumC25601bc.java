package com.efs.sdk.memleaksdk.monitor.internal;

import java.util.EnumSet;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import p501d1.InterfaceC32369r;

/* renamed from: com.efs.sdk.memleaksdk.monitor.internal.bc */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public enum EnumC25601bc {
    STRING_IN_UTF8(1),
    LOAD_CLASS(2),
    UNLOAD_CLASS(3),
    STACK_FRAME(4),
    STACK_TRACE(5),
    ALLOC_SITES(6),
    HEAP_SUMMARY(7),
    START_THREAD(10),
    END_THREAD(11),
    HEAP_DUMP(12),
    HEAP_DUMP_SEGMENT(28),
    HEAP_DUMP_END(44),
    CPU_SAMPLES(13),
    CONTROL_SETTINGS(14),
    ROOT_UNKNOWN(255),
    ROOT_JNI_GLOBAL(1),
    ROOT_JNI_LOCAL(2),
    ROOT_JAVA_FRAME(3),
    ROOT_NATIVE_STACK(4),
    ROOT_STICKY_CLASS(5),
    ROOT_THREAD_BLOCK(6),
    ROOT_MONITOR_USED(7),
    ROOT_THREAD_OBJECT(8),
    HEAP_DUMP_INFO(254),
    ROOT_INTERNED_STRING(137),
    ROOT_FINALIZING(138),
    ROOT_DEBUGGER(InterfaceC32369r.f125248v0),
    ROOT_REFERENCE_CLEANUP(140),
    ROOT_VM_INTERNAL(141),
    ROOT_JNI_MONITOR(InterfaceC32369r.f125250w0),
    ROOT_UNREACHABLE(144),
    PRIMITIVE_ARRAY_NODATA(InterfaceC32369r.f125240s1),
    CLASS_DUMP(32),
    INSTANCE_DUMP(33),
    OBJECT_ARRAY_DUMP(34),
    PRIMITIVE_ARRAY_DUMP(35);


    /* renamed from: L */
    @NotNull
    public static final a f97760L;

    /* renamed from: N */
    @NotNull
    private static final EnumSet<EnumC25601bc> f97762N;

    /* renamed from: K */
    final int f97789K;

    /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.bc$a */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(byte b11) {
            this();
        }
    }

    static {
        EnumC25601bc enumC25601bc = ROOT_UNKNOWN;
        EnumC25601bc enumC25601bc2 = ROOT_JNI_GLOBAL;
        EnumC25601bc enumC25601bc3 = ROOT_JNI_LOCAL;
        EnumC25601bc enumC25601bc4 = ROOT_JAVA_FRAME;
        EnumC25601bc enumC25601bc5 = ROOT_NATIVE_STACK;
        EnumC25601bc enumC25601bc6 = ROOT_STICKY_CLASS;
        EnumC25601bc enumC25601bc7 = ROOT_THREAD_BLOCK;
        EnumC25601bc enumC25601bc8 = ROOT_MONITOR_USED;
        EnumC25601bc enumC25601bc9 = ROOT_THREAD_OBJECT;
        EnumC25601bc enumC25601bc10 = ROOT_INTERNED_STRING;
        EnumC25601bc enumC25601bc11 = ROOT_FINALIZING;
        EnumC25601bc enumC25601bc12 = ROOT_DEBUGGER;
        EnumC25601bc enumC25601bc13 = ROOT_REFERENCE_CLEANUP;
        EnumC25601bc enumC25601bc14 = ROOT_VM_INTERNAL;
        EnumC25601bc enumC25601bc15 = ROOT_JNI_MONITOR;
        EnumC25601bc enumC25601bc16 = ROOT_UNREACHABLE;
        f97760L = new a((byte) 0);
        EnumSet<EnumC25601bc> enumSetOf = EnumSet.of(enumC25601bc, enumC25601bc2, enumC25601bc3, enumC25601bc4, enumC25601bc5, enumC25601bc6, enumC25601bc7, enumC25601bc8, enumC25601bc9, enumC25601bc10, enumC25601bc11, enumC25601bc12, enumC25601bc13, enumC25601bc14, enumC25601bc15, enumC25601bc16);
        C35645f0.m144275o(enumSetOf, "EnumSet.of(\n      ROOT_U…   ROOT_UNREACHABLE\n    )");
        f97762N = enumSetOf;
    }

    EnumC25601bc(int i11) {
        this.f97789K = i11;
    }
}
