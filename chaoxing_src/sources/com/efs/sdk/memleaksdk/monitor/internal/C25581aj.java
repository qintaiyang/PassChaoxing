package com.efs.sdk.memleaksdk.monitor.internal;

import com.efs.sdk.memleaksdk.monitor.internal.AbstractC25593av;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39199a;

/* renamed from: com.efs.sdk.memleaksdk.monitor.internal.aj */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class C25581aj {

    /* renamed from: c */
    @NotNull
    public static final a f97419c = new a(0);

    /* renamed from: a */
    @NotNull
    final String f97420a;

    /* renamed from: b */
    final int f97421b;

    /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.aj$a */
    public static final class a {

        /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.aj$a$a, reason: collision with other inner class name */
        public static final class C42187a extends Lambda implements InterfaceC39199a<C25581aj> {

            /* renamed from: a */
            final /* synthetic */ InterfaceC25592au f97422a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C42187a(InterfaceC25592au interfaceC25592au) {
                super(0);
                this.f97422a = interfaceC25592au;
            }

            @Override // q50.InterfaceC39199a
            @NotNull
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final C25581aj invoke() {
                AbstractC25593av.b bVarMo104577a = this.f97422a.mo104577a("android.os.Build");
                C35645f0.m144273m(bVarMo104577a);
                AbstractC25593av.b bVarMo104577a2 = this.f97422a.mo104577a("android.os.Build$VERSION");
                C35645f0.m144273m(bVarMo104577a2);
                C25591at c25591atM104593b = bVarMo104577a.m104593b("MANUFACTURER");
                C35645f0.m144273m(c25591atM104593b);
                String strM104637g = c25591atM104593b.f97623c.m104637g();
                C35645f0.m144273m(strM104637g);
                C25591at c25591atM104593b2 = bVarMo104577a2.m104593b("SDK_INT");
                C35645f0.m144273m(c25591atM104593b2);
                Integer numM104632b = c25591atM104593b2.f97623c.m104632b();
                C35645f0.m144273m(numM104632b);
                return new C25581aj(strM104637g, numM104632b.intValue());
            }
        }

        private a() {
        }

        public /* synthetic */ a(byte b11) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C25581aj m104465a(@NotNull InterfaceC25592au graph) {
            C35645f0.m144276p(graph, "graph");
            C25588aq c25588aqMo104579b = graph.mo104579b();
            String name = C25581aj.class.getName();
            C35645f0.m144275o(name, "AndroidBuildMirror::class.java.name");
            return (C25581aj) c25588aqMo104579b.m104556a(name, new C42187a(graph));
        }
    }

    public C25581aj(@NotNull String manufacturer, int i11) {
        C35645f0.m144276p(manufacturer, "manufacturer");
        this.f97420a = manufacturer;
        this.f97421b = i11;
    }
}
