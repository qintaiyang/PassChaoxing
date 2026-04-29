package com.efs.sdk.memleaksdk.monitor.internal;

import java.util.Set;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: com.efs.sdk.memleaksdk.monitor.internal.az */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class C25597az {

    /* renamed from: a */
    @NotNull
    public static final a f97679a = new a(0);

    /* renamed from: b */
    private final InterfaceC25620bv f97680b;

    /* renamed from: c */
    private final C25595ax f97681c;

    /* renamed from: d */
    private final C25635cj f97682d;

    /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.az$a */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(byte b11) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C25597az m104667a(@NotNull InterfaceC25585an hprofSourceProvider, @NotNull C25595ax hprofHeader, @Nullable C25617bs c25617bs, @NotNull Set<? extends EnumC25601bc> indexedGcRootTags) {
            C35645f0.m144276p(hprofSourceProvider, "hprofSourceProvider");
            C35645f0.m144276p(hprofHeader, "hprofHeader");
            C35645f0.m144276p(indexedGcRootTags, "indexedGcRootTags");
            return new C25597az(hprofSourceProvider, hprofHeader, C25635cj.f97963e.m104816a(C25624bz.f97907a.m104755a(hprofSourceProvider, hprofHeader), hprofHeader, c25617bs, indexedGcRootTags), (byte) 0);
        }
    }

    private C25597az(InterfaceC25620bv interfaceC25620bv, C25595ax c25595ax, C25635cj c25635cj) {
        this.f97680b = interfaceC25620bv;
        this.f97681c = c25595ax;
        this.f97682d = c25635cj;
    }

    public /* synthetic */ C25597az(InterfaceC25620bv interfaceC25620bv, C25595ax c25595ax, C25635cj c25635cj, byte b11) {
        this(interfaceC25620bv, c25595ax, c25635cj);
    }

    @NotNull
    /* renamed from: a */
    public final InterfaceC25584am m104666a() {
        return new C25596ay(this.f97681c, C25618bt.f97890a.m104753a(this.f97680b, this.f97681c), this.f97682d);
    }
}
