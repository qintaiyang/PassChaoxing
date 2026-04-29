package com.efs.sdk.memleaksdk.monitor.internal;

import com.efs.sdk.memleaksdk.monitor.internal.C25609bk;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;

/* renamed from: com.efs.sdk.memleaksdk.monitor.internal.cq */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public abstract class AbstractC25642cq {

    /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.cq$a */
    public static abstract class a extends AbstractC25642cq {

        /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.cq$a$a, reason: collision with other inner class name */
        public static final class C42196a extends a implements b {

            /* renamed from: a */
            private final long f98063a;

            /* renamed from: b */
            @NotNull
            private final AbstractC25642cq f98064b;

            /* renamed from: c */
            @NotNull
            private final C25609bk.b f98065c;

            /* renamed from: d */
            @NotNull
            private final String f98066d;

            /* renamed from: e */
            @NotNull
            private final C25612bn f98067e;

            /* renamed from: f */
            private final long f98068f;

            public /* synthetic */ C42196a(long j11, AbstractC25642cq abstractC25642cq, C25609bk.b bVar, String str, C25612bn c25612bn, long j12, int i11) {
                this(j11, abstractC25642cq, bVar, str, c25612bn, (i11 & 32) != 0 ? 0L : j12);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C42196a(long j11, @NotNull AbstractC25642cq parent, @NotNull C25609bk.b refFromParentType, @NotNull String refFromParentName, @NotNull C25612bn matcher, long j12) {
                super((byte) 0);
                C35645f0.m144276p(parent, "parent");
                C35645f0.m144276p(refFromParentType, "refFromParentType");
                C35645f0.m144276p(refFromParentName, "refFromParentName");
                C35645f0.m144276p(matcher, "matcher");
                this.f98063a = j11;
                this.f98064b = parent;
                this.f98065c = refFromParentType;
                this.f98066d = refFromParentName;
                this.f98067e = matcher;
                this.f98068f = j12;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.AbstractC25642cq
            /* renamed from: a */
            public long mo104848a() {
                return this.f98063a;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.AbstractC25642cq.a
            @NotNull
            /* renamed from: b */
            public AbstractC25642cq mo104849b() {
                return this.f98064b;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.AbstractC25642cq.a
            @NotNull
            /* renamed from: c */
            public C25609bk.b mo104850c() {
                return this.f98065c;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.AbstractC25642cq.a
            @NotNull
            /* renamed from: d */
            public String mo104851d() {
                return this.f98066d;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.AbstractC25642cq.a
            /* renamed from: e */
            public long mo104852e() {
                return this.f98068f;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.AbstractC25642cq.b
            @NotNull
            /* renamed from: f */
            public C25612bn mo104853f() {
                return this.f98067e;
            }
        }

        /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.cq$a$b */
        public static final class b extends a {

            /* renamed from: a */
            private final long f98069a;

            /* renamed from: b */
            @NotNull
            private final AbstractC25642cq f98070b;

            /* renamed from: c */
            @NotNull
            private final C25609bk.b f98071c;

            /* renamed from: d */
            @NotNull
            private final String f98072d;

            /* renamed from: e */
            private final long f98073e;

            public /* synthetic */ b(long j11, AbstractC25642cq abstractC25642cq, C25609bk.b bVar, String str, long j12, int i11) {
                this(j11, abstractC25642cq, bVar, str, (i11 & 16) != 0 ? 0L : j12);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(long j11, @NotNull AbstractC25642cq parent, @NotNull C25609bk.b refFromParentType, @NotNull String refFromParentName, long j12) {
                super((byte) 0);
                C35645f0.m144276p(parent, "parent");
                C35645f0.m144276p(refFromParentType, "refFromParentType");
                C35645f0.m144276p(refFromParentName, "refFromParentName");
                this.f98069a = j11;
                this.f98070b = parent;
                this.f98071c = refFromParentType;
                this.f98072d = refFromParentName;
                this.f98073e = j12;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.AbstractC25642cq
            /* renamed from: a */
            public long mo104848a() {
                return this.f98069a;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.AbstractC25642cq.a
            @NotNull
            /* renamed from: b */
            public AbstractC25642cq mo104849b() {
                return this.f98070b;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.AbstractC25642cq.a
            @NotNull
            /* renamed from: c */
            public C25609bk.b mo104850c() {
                return this.f98071c;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.AbstractC25642cq.a
            @NotNull
            /* renamed from: d */
            public String mo104851d() {
                return this.f98072d;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.AbstractC25642cq.a
            /* renamed from: e */
            public long mo104852e() {
                return this.f98073e;
            }
        }

        private a() {
            super((byte) 0);
        }

        @NotNull
        /* renamed from: b */
        public abstract AbstractC25642cq mo104849b();

        @NotNull
        /* renamed from: c */
        public abstract C25609bk.b mo104850c();

        @NotNull
        /* renamed from: d */
        public abstract String mo104851d();

        /* renamed from: e */
        public abstract long mo104852e();

        public /* synthetic */ a(byte b11) {
            this();
        }
    }

    /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.cq$b */
    public interface b {
        @NotNull
        /* renamed from: f */
        C25612bn mo104853f();
    }

    /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.cq$c */
    public static abstract class c extends AbstractC25642cq {

        /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.cq$c$a */
        public static final class a extends c implements b {

            /* renamed from: a */
            private final long f98074a;

            /* renamed from: b */
            @NotNull
            private final AbstractC25587ap f98075b;

            /* renamed from: c */
            @NotNull
            private final C25612bn f98076c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(long j11, @NotNull AbstractC25587ap gcRoot, @NotNull C25612bn matcher) {
                super((byte) 0);
                C35645f0.m144276p(gcRoot, "gcRoot");
                C35645f0.m144276p(matcher, "matcher");
                this.f98074a = j11;
                this.f98075b = gcRoot;
                this.f98076c = matcher;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.AbstractC25642cq
            /* renamed from: a */
            public long mo104848a() {
                return this.f98074a;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.AbstractC25642cq.c
            @NotNull
            /* renamed from: b */
            public AbstractC25587ap mo104854b() {
                return this.f98075b;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.AbstractC25642cq.b
            @NotNull
            /* renamed from: f */
            public C25612bn mo104853f() {
                return this.f98076c;
            }
        }

        /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.cq$c$b */
        public static final class b extends c {

            /* renamed from: a */
            private final long f98077a;

            /* renamed from: b */
            @NotNull
            private final AbstractC25587ap f98078b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(long j11, @NotNull AbstractC25587ap gcRoot) {
                super((byte) 0);
                C35645f0.m144276p(gcRoot, "gcRoot");
                this.f98077a = j11;
                this.f98078b = gcRoot;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.AbstractC25642cq
            /* renamed from: a */
            public long mo104848a() {
                return this.f98077a;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.AbstractC25642cq.c
            @NotNull
            /* renamed from: b */
            public AbstractC25587ap mo104854b() {
                return this.f98078b;
            }
        }

        private c() {
            super((byte) 0);
        }

        @NotNull
        /* renamed from: b */
        public abstract AbstractC25587ap mo104854b();

        public /* synthetic */ c(byte b11) {
            this();
        }
    }

    private AbstractC25642cq() {
    }

    /* renamed from: a */
    public abstract long mo104848a();

    public /* synthetic */ AbstractC25642cq(byte b11) {
        this();
    }
}
