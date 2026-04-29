package com.efs.sdk.memleaksdk.monitor.internal;

import java.util.Arrays;
import java.util.Set;
import kotlin.jvm.internal.C35645f0;
import kotlin.p721io.C35493b;
import org.jetbrains.annotations.NotNull;

/* renamed from: com.efs.sdk.memleaksdk.monitor.internal.bz */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class C25624bz {

    /* renamed from: a */
    @NotNull
    public static final a f97907a = new a(0);

    /* renamed from: b */
    private final InterfaceC25626ca f97908b;

    /* renamed from: c */
    private final C25595ax f97909c;

    /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.bz$a */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(byte b11) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C25624bz m104755a(@NotNull InterfaceC25626ca hprofSourceProvider, @NotNull C25595ax hprofHeader) {
            C35645f0.m144276p(hprofSourceProvider, "hprofSourceProvider");
            C35645f0.m144276p(hprofHeader, "hprofHeader");
            return new C25624bz(hprofSourceProvider, hprofHeader, (byte) 0);
        }
    }

    private C25624bz(InterfaceC25626ca interfaceC25626ca, C25595ax c25595ax) {
        this.f97908b = interfaceC25626ca;
        this.f97909c = c25595ax;
    }

    public /* synthetic */ C25624bz(InterfaceC25626ca interfaceC25626ca, C25595ax c25595ax, byte b11) {
        this(interfaceC25626ca, c25595ax);
    }

    /* renamed from: a */
    public final long m104754a(@NotNull Set<? extends EnumC25601bc> recordTags, @NotNull InterfaceC25615bq listener) {
        int i11;
        C35645f0.m144276p(recordTags, "recordTags");
        C35645f0.m144276p(listener, "listener");
        InterfaceC25668n interfaceC25668nMo104552a = this.f97908b.mo104552a();
        try {
            C25600bb c25600bb = new C25600bb(this.f97909c, interfaceC25668nMo104552a);
            c25600bb.m104687a(this.f97909c.f97657a);
            int i12 = EnumC25616br.INT.f97888j;
            int i13 = c25600bb.f97747b[2];
            while (!interfaceC25668nMo104552a.mo105000b()) {
                int iM104674E = c25600bb.m104674E();
                c25600bb.m104687a(i12);
                long jM104673D = c25600bb.m104673D();
                EnumC25601bc enumC25601bc = EnumC25601bc.STRING_IN_UTF8;
                if (iM104674E != enumC25601bc.f97789K) {
                    EnumC25601bc enumC25601bc2 = EnumC25601bc.LOAD_CLASS;
                    if (iM104674E != enumC25601bc2.f97789K) {
                        EnumC25601bc enumC25601bc3 = EnumC25601bc.STACK_FRAME;
                        if (iM104674E != enumC25601bc3.f97789K) {
                            EnumC25601bc enumC25601bc4 = EnumC25601bc.STACK_TRACE;
                            if (iM104674E != enumC25601bc4.f97789K) {
                                if (iM104674E != EnumC25601bc.HEAP_DUMP.f97789K && iM104674E != EnumC25601bc.HEAP_DUMP_SEGMENT.f97789K) {
                                    i11 = i12;
                                    EnumC25601bc enumC25601bc5 = EnumC25601bc.HEAP_DUMP_END;
                                    if (iM104674E != enumC25601bc5.f97789K) {
                                        c25600bb.m104688a(jM104673D);
                                    } else if (recordTags.contains(enumC25601bc5)) {
                                        listener.mo104747a(enumC25601bc5, jM104673D, c25600bb);
                                    }
                                    i12 = i11;
                                }
                                long j11 = c25600bb.f97746a;
                                long j12 = 0;
                                int i14 = 0;
                                while (true) {
                                    long j13 = c25600bb.f97746a;
                                    if (j13 - j11 >= jM104673D) {
                                        break;
                                    }
                                    int iM104674E2 = c25600bb.m104674E();
                                    EnumC25601bc enumC25601bc6 = EnumC25601bc.ROOT_UNKNOWN;
                                    int i15 = i12;
                                    long j14 = j12;
                                    if (iM104674E2 != enumC25601bc6.f97789K) {
                                        EnumC25601bc enumC25601bc7 = EnumC25601bc.ROOT_JNI_GLOBAL;
                                        if (iM104674E2 != enumC25601bc7.f97789K) {
                                            EnumC25601bc enumC25601bc8 = EnumC25601bc.ROOT_JNI_LOCAL;
                                            if (iM104674E2 != enumC25601bc8.f97789K) {
                                                EnumC25601bc enumC25601bc9 = EnumC25601bc.ROOT_JAVA_FRAME;
                                                if (iM104674E2 != enumC25601bc9.f97789K) {
                                                    EnumC25601bc enumC25601bc10 = EnumC25601bc.ROOT_NATIVE_STACK;
                                                    if (iM104674E2 != enumC25601bc10.f97789K) {
                                                        EnumC25601bc enumC25601bc11 = EnumC25601bc.ROOT_STICKY_CLASS;
                                                        if (iM104674E2 != enumC25601bc11.f97789K) {
                                                            EnumC25601bc enumC25601bc12 = EnumC25601bc.ROOT_THREAD_BLOCK;
                                                            if (iM104674E2 != enumC25601bc12.f97789K) {
                                                                EnumC25601bc enumC25601bc13 = EnumC25601bc.ROOT_MONITOR_USED;
                                                                if (iM104674E2 != enumC25601bc13.f97789K) {
                                                                    EnumC25601bc enumC25601bc14 = EnumC25601bc.ROOT_THREAD_OBJECT;
                                                                    if (iM104674E2 != enumC25601bc14.f97789K) {
                                                                        EnumC25601bc enumC25601bc15 = EnumC25601bc.ROOT_INTERNED_STRING;
                                                                        if (iM104674E2 != enumC25601bc15.f97789K) {
                                                                            EnumC25601bc enumC25601bc16 = EnumC25601bc.ROOT_FINALIZING;
                                                                            if (iM104674E2 != enumC25601bc16.f97789K) {
                                                                                EnumC25601bc enumC25601bc17 = EnumC25601bc.ROOT_DEBUGGER;
                                                                                if (iM104674E2 != enumC25601bc17.f97789K) {
                                                                                    EnumC25601bc enumC25601bc18 = EnumC25601bc.ROOT_REFERENCE_CLEANUP;
                                                                                    if (iM104674E2 != enumC25601bc18.f97789K) {
                                                                                        EnumC25601bc enumC25601bc19 = EnumC25601bc.ROOT_VM_INTERNAL;
                                                                                        if (iM104674E2 != enumC25601bc19.f97789K) {
                                                                                            EnumC25601bc enumC25601bc20 = EnumC25601bc.ROOT_JNI_MONITOR;
                                                                                            if (iM104674E2 != enumC25601bc20.f97789K) {
                                                                                                EnumC25601bc enumC25601bc21 = EnumC25601bc.ROOT_UNREACHABLE;
                                                                                                if (iM104674E2 != enumC25601bc21.f97789K) {
                                                                                                    EnumC25601bc enumC25601bc22 = EnumC25601bc.CLASS_DUMP;
                                                                                                    if (iM104674E2 != enumC25601bc22.f97789K) {
                                                                                                        EnumC25601bc enumC25601bc23 = EnumC25601bc.INSTANCE_DUMP;
                                                                                                        if (iM104674E2 != enumC25601bc23.f97789K) {
                                                                                                            EnumC25601bc enumC25601bc24 = EnumC25601bc.OBJECT_ARRAY_DUMP;
                                                                                                            if (iM104674E2 != enumC25601bc24.f97789K) {
                                                                                                                EnumC25601bc enumC25601bc25 = EnumC25601bc.PRIMITIVE_ARRAY_DUMP;
                                                                                                                if (iM104674E2 != enumC25601bc25.f97789K) {
                                                                                                                    EnumC25601bc enumC25601bc26 = EnumC25601bc.PRIMITIVE_ARRAY_NODATA;
                                                                                                                    if (iM104674E2 == enumC25601bc26.f97789K) {
                                                                                                                        throw new UnsupportedOperationException(enumC25601bc26 + " cannot be parsed");
                                                                                                                    }
                                                                                                                    EnumC25601bc enumC25601bc27 = EnumC25601bc.HEAP_DUMP_INFO;
                                                                                                                    if (iM104674E2 != enumC25601bc27.f97789K) {
                                                                                                                        StringBuilder sb2 = new StringBuilder();
                                                                                                                        sb2.append("Unknown tag ");
                                                                                                                        String str = String.format("0x%02x", Arrays.copyOf(new Object[]{Integer.valueOf(iM104674E2)}, 1));
                                                                                                                        C35645f0.m144275o(str, "java.lang.String.format(this, *args)");
                                                                                                                        sb2.append(str);
                                                                                                                        sb2.append(" at ");
                                                                                                                        sb2.append(j13);
                                                                                                                        sb2.append(" after ");
                                                                                                                        String str2 = String.format("0x%02x", Arrays.copyOf(new Object[]{Integer.valueOf(i14)}, 1));
                                                                                                                        C35645f0.m144275o(str2, "java.lang.String.format(this, *args)");
                                                                                                                        sb2.append(str2);
                                                                                                                        sb2.append(" at ");
                                                                                                                        sb2.append(j14);
                                                                                                                        throw new IllegalStateException(sb2.toString());
                                                                                                                    }
                                                                                                                    if (recordTags.contains(enumC25601bc27)) {
                                                                                                                        listener.mo104747a(enumC25601bc27, -1L, c25600bb);
                                                                                                                    } else {
                                                                                                                        c25600bb.m104672C();
                                                                                                                    }
                                                                                                                } else if (recordTags.contains(enumC25601bc25)) {
                                                                                                                    listener.mo104747a(enumC25601bc25, -1L, c25600bb);
                                                                                                                } else {
                                                                                                                    c25600bb.m104671B();
                                                                                                                }
                                                                                                            } else if (recordTags.contains(enumC25601bc24)) {
                                                                                                                listener.mo104747a(enumC25601bc24, -1L, c25600bb);
                                                                                                            } else {
                                                                                                                c25600bb.m104670A();
                                                                                                            }
                                                                                                        } else if (recordTags.contains(enumC25601bc23)) {
                                                                                                            listener.mo104747a(enumC25601bc23, -1L, c25600bb);
                                                                                                        } else {
                                                                                                            c25600bb.m104723y();
                                                                                                        }
                                                                                                    } else if (recordTags.contains(enumC25601bc22)) {
                                                                                                        listener.mo104747a(enumC25601bc22, -1L, c25600bb);
                                                                                                    } else {
                                                                                                        c25600bb.m104724z();
                                                                                                    }
                                                                                                } else if (recordTags.contains(enumC25601bc21)) {
                                                                                                    listener.mo104747a(enumC25601bc21, -1L, c25600bb);
                                                                                                } else {
                                                                                                    c25600bb.m104687a(i13);
                                                                                                }
                                                                                            } else if (recordTags.contains(enumC25601bc20)) {
                                                                                                listener.mo104747a(enumC25601bc20, -1L, c25600bb);
                                                                                            } else {
                                                                                                c25600bb.m104687a(i13 + i15 + i15);
                                                                                            }
                                                                                        } else if (recordTags.contains(enumC25601bc19)) {
                                                                                            listener.mo104747a(enumC25601bc19, -1L, c25600bb);
                                                                                        } else {
                                                                                            c25600bb.m104687a(i13);
                                                                                        }
                                                                                    } else if (recordTags.contains(enumC25601bc18)) {
                                                                                        listener.mo104747a(enumC25601bc18, -1L, c25600bb);
                                                                                    } else {
                                                                                        c25600bb.m104687a(i13);
                                                                                    }
                                                                                } else if (recordTags.contains(enumC25601bc17)) {
                                                                                    listener.mo104747a(enumC25601bc17, -1L, c25600bb);
                                                                                } else {
                                                                                    c25600bb.m104687a(i13);
                                                                                }
                                                                            } else if (recordTags.contains(enumC25601bc16)) {
                                                                                listener.mo104747a(enumC25601bc16, -1L, c25600bb);
                                                                            } else {
                                                                                c25600bb.m104687a(i13);
                                                                            }
                                                                        } else if (recordTags.contains(enumC25601bc15)) {
                                                                            listener.mo104747a(enumC25601bc15, -1L, c25600bb);
                                                                        } else {
                                                                            c25600bb.m104687a(i13);
                                                                        }
                                                                    } else if (recordTags.contains(enumC25601bc14)) {
                                                                        listener.mo104747a(enumC25601bc14, -1L, c25600bb);
                                                                    } else {
                                                                        c25600bb.m104687a(i13 + i15 + i15);
                                                                    }
                                                                } else if (recordTags.contains(enumC25601bc13)) {
                                                                    listener.mo104747a(enumC25601bc13, -1L, c25600bb);
                                                                } else {
                                                                    c25600bb.m104687a(i13);
                                                                }
                                                            } else if (recordTags.contains(enumC25601bc12)) {
                                                                listener.mo104747a(enumC25601bc12, -1L, c25600bb);
                                                            } else {
                                                                c25600bb.m104687a(i13 + i15);
                                                            }
                                                        } else if (recordTags.contains(enumC25601bc11)) {
                                                            listener.mo104747a(enumC25601bc11, -1L, c25600bb);
                                                        } else {
                                                            c25600bb.m104687a(i13);
                                                        }
                                                    } else if (recordTags.contains(enumC25601bc10)) {
                                                        listener.mo104747a(enumC25601bc10, -1L, c25600bb);
                                                    } else {
                                                        c25600bb.m104687a(i13 + i15);
                                                    }
                                                } else if (recordTags.contains(enumC25601bc9)) {
                                                    listener.mo104747a(enumC25601bc9, -1L, c25600bb);
                                                } else {
                                                    c25600bb.m104687a(i13 + i15 + i15);
                                                }
                                            } else if (recordTags.contains(enumC25601bc8)) {
                                                listener.mo104747a(enumC25601bc8, -1L, c25600bb);
                                            } else {
                                                c25600bb.m104687a(i13 + i15 + i15);
                                            }
                                        } else if (recordTags.contains(enumC25601bc7)) {
                                            listener.mo104747a(enumC25601bc7, -1L, c25600bb);
                                        } else {
                                            c25600bb.m104687a(i13 + i13);
                                        }
                                    } else if (recordTags.contains(enumC25601bc6)) {
                                        listener.mo104747a(enumC25601bc6, -1L, c25600bb);
                                    } else {
                                        c25600bb.m104687a(i13);
                                    }
                                    j12 = j13;
                                    i14 = iM104674E2;
                                    i12 = i15;
                                }
                            } else if (recordTags.contains(enumC25601bc4)) {
                                listener.mo104747a(enumC25601bc4, jM104673D, c25600bb);
                            } else {
                                c25600bb.m104688a(jM104673D);
                            }
                        } else if (recordTags.contains(enumC25601bc3)) {
                            listener.mo104747a(enumC25601bc3, jM104673D, c25600bb);
                        } else {
                            c25600bb.m104688a(jM104673D);
                        }
                    } else if (recordTags.contains(enumC25601bc2)) {
                        listener.mo104747a(enumC25601bc2, jM104673D, c25600bb);
                    } else {
                        c25600bb.m104688a(jM104673D);
                    }
                } else if (recordTags.contains(enumC25601bc)) {
                    listener.mo104747a(enumC25601bc, jM104673D, c25600bb);
                } else {
                    c25600bb.m104688a(jM104673D);
                }
                i11 = i12;
                i12 = i11;
            }
            long j15 = c25600bb.f97746a;
            C35493b.m143717a(interfaceC25668nMo104552a, null);
            return j15;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C35493b.m143717a(interfaceC25668nMo104552a, th2);
                throw th3;
            }
        }
    }
}
