package com.efs.sdk.memleaksdk.monitor.internal;

import java.io.Serializable;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: com.efs.sdk.memleaksdk.monitor.internal.bx */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public abstract class AbstractC25622bx implements Serializable {

    /* renamed from: a */
    @NotNull
    public static final a f97894a = new a(0);
    private static final long serialVersionUID = -5113635523713591133L;

    /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.bx$a */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(byte b11) {
            this();
        }
    }

    /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.bx$b */
    public static final class b extends AbstractC25622bx {

        /* renamed from: d */
        @NotNull
        public static final a f97895d = new a(0);
        private static final long serialVersionUID = 6649791455204159802L;

        /* renamed from: b */
        @NotNull
        public final String f97896b;

        /* renamed from: c */
        @NotNull
        public final String f97897c;

        /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.bx$b$a */
        public static final class a {
            private a() {
            }

            public /* synthetic */ a(byte b11) {
                this();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull String className, @NotNull String fieldName) {
            super((byte) 0);
            C35645f0.m144276p(className, "className");
            C35645f0.m144276p(fieldName, "fieldName");
            this.f97896b = className;
            this.f97897c = fieldName;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return C35645f0.m144267g(this.f97896b, bVar.f97896b) && C35645f0.m144267g(this.f97897c, bVar.f97897c);
        }

        public int hashCode() {
            String str = this.f97896b;
            int iHashCode = (str != null ? str.hashCode() : 0) * 31;
            String str2 = this.f97897c;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "instance field " + this.f97896b + '#' + this.f97897c;
        }
    }

    /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.bx$c */
    public static final class c extends AbstractC25622bx {

        /* renamed from: c */
        @NotNull
        public static final a f97898c = new a(0);
        private static final long serialVersionUID = -8985446122829543654L;

        /* renamed from: b */
        @NotNull
        public final String f97899b;

        /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.bx$c$a */
        public static final class a {
            private a() {
            }

            public /* synthetic */ a(byte b11) {
                this();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(@NotNull String threadName) {
            super((byte) 0);
            C35645f0.m144276p(threadName, "threadName");
            this.f97899b = threadName;
        }

        public boolean equals(@Nullable Object obj) {
            if (this != obj) {
                return (obj instanceof c) && C35645f0.m144267g(this.f97899b, ((c) obj).f97899b);
            }
            return true;
        }

        public int hashCode() {
            String str = this.f97899b;
            if (str != null) {
                return str.hashCode();
            }
            return 0;
        }

        @NotNull
        public String toString() {
            return "local variable on thread " + this.f97899b;
        }
    }

    /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.bx$d */
    public static final class d extends AbstractC25622bx {

        /* renamed from: c */
        @NotNull
        public static final a f97900c = new a(0);
        private static final long serialVersionUID = -2651328076202244933L;

        /* renamed from: b */
        @NotNull
        public final String f97901b;

        /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.bx$d$a */
        public static final class a {
            private a() {
            }

            public /* synthetic */ a(byte b11) {
                this();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(@NotNull String className) {
            super((byte) 0);
            C35645f0.m144276p(className, "className");
            this.f97901b = className;
        }

        public boolean equals(@Nullable Object obj) {
            if (this != obj) {
                return (obj instanceof d) && C35645f0.m144267g(this.f97901b, ((d) obj).f97901b);
            }
            return true;
        }

        public int hashCode() {
            String str = this.f97901b;
            if (str != null) {
                return str.hashCode();
            }
            return 0;
        }

        @NotNull
        public String toString() {
            return "native global variable referencing " + this.f97901b;
        }
    }

    /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.bx$e */
    public static final class e extends AbstractC25622bx {

        /* renamed from: d */
        @NotNull
        public static final a f97902d = new a(0);
        private static final long serialVersionUID = 7656908128775899611L;

        /* renamed from: b */
        @NotNull
        public final String f97903b;

        /* renamed from: c */
        @NotNull
        public final String f97904c;

        /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.bx$e$a */
        public static final class a {
            private a() {
            }

            public /* synthetic */ a(byte b11) {
                this();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(@NotNull String className, @NotNull String fieldName) {
            super((byte) 0);
            C35645f0.m144276p(className, "className");
            C35645f0.m144276p(fieldName, "fieldName");
            this.f97903b = className;
            this.f97904c = fieldName;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof e)) {
                return false;
            }
            e eVar = (e) obj;
            return C35645f0.m144267g(this.f97903b, eVar.f97903b) && C35645f0.m144267g(this.f97904c, eVar.f97904c);
        }

        public int hashCode() {
            String str = this.f97903b;
            int iHashCode = (str != null ? str.hashCode() : 0) * 31;
            String str2 = this.f97904c;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "static field " + this.f97903b + '#' + this.f97904c;
        }
    }

    private AbstractC25622bx() {
    }

    public /* synthetic */ AbstractC25622bx(byte b11) {
        this();
    }
}
