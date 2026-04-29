package ba;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ba.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C2934b {

    /* renamed from: a */
    public static final String f2966a = "Logger";

    /* renamed from: b */
    public static b f2967b = m4125i().m4141g();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ba.b$b */
    public static class b {

        /* renamed from: a */
        public final String f2968a;

        /* renamed from: b */
        public final e f2969b;

        /* renamed from: c */
        public final e f2970c;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: ba.b$b$a */
        public static class a {

            /* renamed from: a */
            public String f2971a;

            /* renamed from: b */
            public e f2972b = new c();

            /* renamed from: c */
            public e f2973c;

            /* renamed from: d */
            public a m4138d(@Nullable e eVar) {
                this.f2972b = eVar;
                return this;
            }

            /* renamed from: e */
            public a m4139e(@Nullable e eVar) {
                this.f2973c = eVar;
                return this;
            }

            /* renamed from: f */
            public a m4140f(@Nullable String str) {
                this.f2971a = str;
                return this;
            }

            /* renamed from: g */
            public b m4141g() {
                b unused = C2934b.f2967b = new b(this);
                return C2934b.f2967b;
            }
        }

        public b(a aVar) {
            this.f2968a = aVar.f2971a != null ? aVar.f2971a : "Logger";
            this.f2969b = aVar.f2972b;
            this.f2970c = aVar.f2973c;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ba.b$c */
    public static final class c implements e {
        public c() {
        }

        @Override // ba.C2934b.e
        /* renamed from: d */
        public void mo4144d(@NonNull String str, @Nullable String str2) {
            Log.d(str, str2);
        }

        @Override // ba.C2934b.e
        /* renamed from: e */
        public void mo4146e(@NonNull String str, @Nullable String str2) {
            Log.e(str, str2);
        }

        @Override // ba.C2934b.e
        /* renamed from: w */
        public void mo4150w(@NonNull String str, @Nullable String str2) {
            Log.w(str, str2);
        }

        @Override // ba.C2934b.e
        /* renamed from: d */
        public void mo4145d(@NonNull String str, @Nullable String str2, @Nullable Throwable th2) {
            Log.d(str, str2, th2);
        }

        @Override // ba.C2934b.e
        /* renamed from: e */
        public void mo4147e(@NonNull String str, @Nullable String str2, @Nullable Throwable th2) {
            Log.e(str, str2, th2);
        }

        @Override // ba.C2934b.e
        /* renamed from: w */
        public void mo4151w(@NonNull String str, @Nullable String str2, @Nullable Throwable th2) {
            Log.w(str, str2, th2);
        }

        @Override // ba.C2934b.e
        /* renamed from: a */
        public void mo4142a(@NonNull String str, @Nullable String str2, @Nullable Throwable th2) {
            Log.v(str, str2, th2);
        }

        @Override // ba.C2934b.e
        /* renamed from: b */
        public void mo4143b(@NonNull String str, @Nullable String str2, @Nullable Throwable th2) {
            Log.i(str, str2, th2);
        }

        @Override // ba.C2934b.e
        /* renamed from: i */
        public void mo4148i(@NonNull String str, @Nullable String str2) {
            Log.i(str, str2);
        }

        @Override // ba.C2934b.e
        /* renamed from: v */
        public void mo4149v(@NonNull String str, @Nullable String str2) {
            Log.v(str, str2);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ba.b$d */
    public static class d implements e {

        /* renamed from: a */
        public final List<e> f2974a = new ArrayList();

        @Override // ba.C2934b.e
        /* renamed from: d */
        public void mo4144d(@NonNull String str, @Nullable String str2) {
            Iterator<e> it = this.f2974a.iterator();
            while (it.hasNext()) {
                it.next().mo4144d(str, str2);
            }
        }

        @Override // ba.C2934b.e
        /* renamed from: e */
        public void mo4146e(@NonNull String str, @Nullable String str2) {
            Iterator<e> it = this.f2974a.iterator();
            while (it.hasNext()) {
                it.next().mo4146e(str, str2);
            }
        }

        @Override // ba.C2934b.e
        /* renamed from: w */
        public void mo4150w(@NonNull String str, @Nullable String str2) {
            Iterator<e> it = this.f2974a.iterator();
            while (it.hasNext()) {
                it.next().mo4150w(str, str2);
            }
        }

        @Override // ba.C2934b.e
        /* renamed from: a */
        public void mo4142a(@NonNull String str, @Nullable String str2, @Nullable Throwable th2) {
            Iterator<e> it = this.f2974a.iterator();
            while (it.hasNext()) {
                it.next().mo4142a(str, str2, th2);
            }
        }

        @Override // ba.C2934b.e
        /* renamed from: b */
        public void mo4143b(@NonNull String str, @Nullable String str2, @Nullable Throwable th2) {
            Iterator<e> it = this.f2974a.iterator();
            while (it.hasNext()) {
                it.next().mo4143b(str, str2, th2);
            }
        }

        /* renamed from: c */
        public void m4152c(@NonNull e eVar) {
            this.f2974a.add(eVar);
        }

        /* renamed from: f */
        public boolean m4153f() {
            return this.f2974a.isEmpty();
        }

        @Override // ba.C2934b.e
        /* renamed from: i */
        public void mo4148i(@NonNull String str, @Nullable String str2) {
            Iterator<e> it = this.f2974a.iterator();
            while (it.hasNext()) {
                it.next().mo4148i(str, str2);
            }
        }

        @Override // ba.C2934b.e
        /* renamed from: v */
        public void mo4149v(@NonNull String str, @Nullable String str2) {
            Iterator<e> it = this.f2974a.iterator();
            while (it.hasNext()) {
                it.next().mo4149v(str, str2);
            }
        }

        @Override // ba.C2934b.e
        /* renamed from: d */
        public void mo4145d(@NonNull String str, @Nullable String str2, @Nullable Throwable th2) {
            Iterator<e> it = this.f2974a.iterator();
            while (it.hasNext()) {
                it.next().mo4145d(str, str2, th2);
            }
        }

        @Override // ba.C2934b.e
        /* renamed from: e */
        public void mo4147e(@NonNull String str, @Nullable String str2, @Nullable Throwable th2) {
            Iterator<e> it = this.f2974a.iterator();
            while (it.hasNext()) {
                it.next().mo4147e(str, str2, th2);
            }
        }

        @Override // ba.C2934b.e
        /* renamed from: w */
        public void mo4151w(@NonNull String str, @Nullable String str2, @Nullable Throwable th2) {
            Iterator<e> it = this.f2974a.iterator();
            while (it.hasNext()) {
                it.next().mo4151w(str, str2, th2);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ba.b$e */
    public interface e {
        /* renamed from: a */
        void mo4142a(@NonNull String str, @Nullable String str2, @Nullable Throwable th2);

        /* renamed from: b */
        void mo4143b(@NonNull String str, @Nullable String str2, @Nullable Throwable th2);

        /* renamed from: d */
        void mo4144d(@NonNull String str, @Nullable String str2);

        /* renamed from: d */
        void mo4145d(@NonNull String str, @Nullable String str2, @Nullable Throwable th2);

        /* renamed from: e */
        void mo4146e(@NonNull String str, @Nullable String str2);

        /* renamed from: e */
        void mo4147e(@NonNull String str, @Nullable String str2, @Nullable Throwable th2);

        /* renamed from: i */
        void mo4148i(@NonNull String str, @Nullable String str2);

        /* renamed from: v */
        void mo4149v(@NonNull String str, @Nullable String str2);

        /* renamed from: w */
        void mo4150w(@NonNull String str, @Nullable String str2);

        /* renamed from: w */
        void mo4151w(@NonNull String str, @Nullable String str2, @Nullable Throwable th2);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ba.b$f */
    public static class f {

        /* renamed from: a */
        public String f2975a = C2934b.f2967b.f2968a;

        /* renamed from: b */
        public boolean f2976b;

        /* renamed from: h */
        public f m4161h() {
            this.f2976b = true;
            return this;
        }

        @Nullable
        /* renamed from: e */
        public e m4158e() {
            d dVar = new d();
            if (C2934b.f2967b.f2969b != null) {
                dVar.m4152c(C2934b.f2967b.f2969b);
            }
            if (this.f2976b && C2934b.f2967b.f2970c != null) {
                dVar.m4152c(C2934b.f2967b.f2970c);
            }
            if (dVar.m4153f()) {
                return null;
            }
            return dVar;
        }

        /* renamed from: i */
        public f m4162i(String str) {
            this.f2975a = str;
            return this;
        }

        /* renamed from: a */
        public void m4154a(@Nullable String str) {
            e eVarM4158e = m4158e();
            if (eVarM4158e != null) {
                eVarM4158e.mo4144d(this.f2975a, str);
            }
        }

        /* renamed from: b */
        public void m4155b(@Nullable String str, @Nullable Throwable th2) {
            e eVarM4158e = m4158e();
            if (eVarM4158e != null) {
                eVarM4158e.mo4145d(this.f2975a, str, th2);
            }
        }

        /* renamed from: c */
        public void m4156c(@Nullable String str) {
            e eVarM4158e = m4158e();
            if (eVarM4158e != null) {
                eVarM4158e.mo4146e(this.f2975a, str);
            }
        }

        /* renamed from: d */
        public void m4157d(@Nullable String str, @Nullable Throwable th2) {
            e eVarM4158e = m4158e();
            if (eVarM4158e != null) {
                eVarM4158e.mo4147e(this.f2975a, str, th2);
            }
        }

        /* renamed from: f */
        public void m4159f(@Nullable String str) {
            e eVarM4158e = m4158e();
            if (eVarM4158e != null) {
                eVarM4158e.mo4148i(this.f2975a, str);
            }
        }

        /* renamed from: g */
        public void m4160g(@Nullable String str, @Nullable Throwable th2) {
            e eVarM4158e = m4158e();
            if (eVarM4158e != null) {
                eVarM4158e.mo4143b(this.f2975a, str, th2);
            }
        }

        /* renamed from: j */
        public void m4163j(@Nullable String str) {
            e eVarM4158e = m4158e();
            if (eVarM4158e != null) {
                eVarM4158e.mo4149v(this.f2975a, str);
            }
        }

        /* renamed from: k */
        public void m4164k(@Nullable String str, @Nullable Throwable th2) {
            e eVarM4158e = m4158e();
            if (eVarM4158e != null) {
                eVarM4158e.mo4142a(this.f2975a, str, th2);
            }
        }

        /* renamed from: l */
        public void m4165l(@Nullable String str) {
            e eVarM4158e = m4158e();
            if (eVarM4158e != null) {
                eVarM4158e.mo4150w(this.f2975a, str);
            }
        }

        /* renamed from: m */
        public void m4166m(@Nullable String str, @Nullable Throwable th2) {
            e eVarM4158e = m4158e();
            if (eVarM4158e != null) {
                eVarM4158e.mo4151w(this.f2975a, str, th2);
            }
        }
    }

    /* renamed from: c */
    public static void m4119c(@Nullable String str) {
        new f().m4154a(str);
    }

    /* renamed from: d */
    public static void m4120d(@Nullable String str, @Nullable Throwable th2) {
        new f().m4155b(str, th2);
    }

    /* renamed from: e */
    public static void m4121e(@Nullable String str) {
        new f().m4156c(str);
    }

    /* renamed from: f */
    public static void m4122f(@Nullable String str, @Nullable Throwable th2) {
        new f().m4157d(str, th2);
    }

    /* renamed from: g */
    public static void m4123g(@Nullable String str) {
        new f().m4159f(str);
    }

    /* renamed from: h */
    public static void m4124h(@Nullable String str, @Nullable Throwable th2) {
        new f().m4160g(str, th2);
    }

    /* renamed from: i */
    public static b.a m4125i() {
        return new b.a();
    }

    /* renamed from: j */
    public static f m4126j() {
        return new f().m4161h();
    }

    /* renamed from: k */
    public static f m4127k(@NonNull String str) {
        return new f().m4162i(str);
    }

    /* renamed from: l */
    public static void m4128l(@Nullable String str) {
        new f().m4163j(str);
    }

    /* renamed from: m */
    public static void m4129m(@Nullable String str, @Nullable Throwable th2) {
        new f().m4164k(str, th2);
    }

    /* renamed from: n */
    public static void m4130n(@Nullable String str) {
        new f().m4165l(str);
    }

    /* renamed from: o */
    public static void m4131o(@Nullable String str, @Nullable Throwable th2) {
        new f().m4166m(str, th2);
    }
}
