package com.efs.sdk.memleaksdk.monitor.internal;

import com.efs.sdk.memleaksdk.monitor.internal.AbstractC25587ap;
import com.efs.sdk.memleaksdk.monitor.internal.C25607bi;
import com.efs.sdk.memleaksdk.monitor.internal.C25609bk;
import com.xiaomi.mipush.sdk.Constants;
import io.noties.markwon.ext.latex.C34207e;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.C35378g0;
import kotlin.collections.C35381h0;
import kotlin.collections.C35384i0;
import kotlin.collections.C35402o0;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.Lambda;
import kotlin.sequences.InterfaceC36625m;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.C36670g0;
import kotlin.text.C36680l0;
import kotlin.text.C36707z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;
import q50.InterfaceC39214p;

/* renamed from: com.efs.sdk.memleaksdk.monitor.internal.bg */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class C25605bg implements Serializable {

    /* renamed from: d */
    @NotNull
    public static final a f97798d = new a(0);
    private static final long serialVersionUID = -6315725584154386429L;

    /* renamed from: a */
    @NotNull
    public final b f97799a;

    /* renamed from: b */
    @NotNull
    public final List<C25609bk> f97800b;

    /* renamed from: c */
    @NotNull
    public final C25607bi f97801c;

    /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.bg$a */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(byte b11) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public final String m104734a(C25605bg c25605bg, C25609bk c25609bk, int i11, boolean z11) {
            String str = "    ↓" + (c25609bk.f97837b == C25609bk.b.STATIC_FIELD ? " static" : "") + C34207e.f129636e + c25609bk.m104744a() + '.' + c25609bk.m104745b();
            if (!z11 || !c25605bg.m104730a(i11)) {
                return "\n│" + str;
            }
            int iM150149X3 = C36680l0.m150149X3(str, '.', 0, false, 6, null) + 1;
            int length = str.length() - iM150149X3;
            return "\n│" + str + "\n│" + C36670g0.m149940v2(" ", iM150149X3) + C36670g0.m149940v2(Constants.WAVE_SEPARATOR, length);
        }
    }

    /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.bg$c */
    public static final class c extends Lambda implements InterfaceC39210l<C25609bk, CharSequence> {

        /* renamed from: a */
        public static final c f97814a = new c();

        public c() {
            super(1);
        }

        @Override // q50.InterfaceC39210l
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CharSequence invoke(@NotNull C25609bk element) {
            C35645f0.m144276p(element, "element");
            return element.f97836a.f97819b + element.m104746c();
        }
    }

    /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.bg$d */
    public static final class d extends Lambda implements InterfaceC39214p<Integer, C25609bk, Boolean> {
        public d() {
            super(2);
        }

        /* renamed from: a */
        public final boolean m104737a(int i11, @NotNull C25609bk c25609bk) {
            C35645f0.m144276p(c25609bk, "<anonymous parameter 1>");
            return C25605bg.this.m104730a(i11);
        }

        @Override // q50.InterfaceC39214p
        public /* synthetic */ Boolean invoke(Integer num, C25609bk c25609bk) {
            return Boolean.valueOf(m104737a(num.intValue(), c25609bk));
        }
    }

    @Nullable
    /* renamed from: a */
    public final Integer m104729a() {
        List listM142517l = C35378g0.m142517l(this.f97801c);
        List<C25609bk> list = this.f97800b;
        ArrayList arrayList = new ArrayList(C35384i0.m142570d0(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((C25609bk) it.next()).f97836a);
        }
        List listM143197I4 = C35411r0.m143197I4(listM142517l, arrayList);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : listM143197I4) {
            if (((C25607bi) obj).f97821d == C25607bi.b.LEAKING) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            Integer num = ((C25607bi) it2.next()).f97823f;
            if (num != null) {
                arrayList3.add(num);
            }
        }
        return (Integer) C35402o0.m142801j1(arrayList3);
    }

    @NotNull
    public String toString() {
        return m104728a(true);
    }

    /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.bg$b */
    public enum b {
        JNI_GLOBAL("Global variable in native code"),
        JNI_LOCAL("Local variable in native code"),
        JAVA_FRAME("Java local variable"),
        NATIVE_STACK("Input or output parameters in native code"),
        STICKY_CLASS("System class"),
        THREAD_BLOCK("Thread block"),
        MONITOR_USED("Monitor (anything that called the wait() or notify() methods, or that is synchronized.)"),
        THREAD_OBJECT("Thread object"),
        JNI_MONITOR("Root JNI monitor");


        /* renamed from: k */
        @NotNull
        public static final a f97811k = new a(0);

        /* renamed from: j */
        @NotNull
        public final String f97813j;

        /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.bg$b$a */
        public static final class a {
            private a() {
            }

            public /* synthetic */ a(byte b11) {
                this();
            }

            @NotNull
            /* renamed from: a */
            public final b m104735a(@NotNull AbstractC25587ap gcRoot) {
                C35645f0.m144276p(gcRoot, "gcRoot");
                if (gcRoot instanceof AbstractC25587ap.e) {
                    return b.JNI_GLOBAL;
                }
                if (gcRoot instanceof AbstractC25587ap.f) {
                    return b.JNI_LOCAL;
                }
                if (gcRoot instanceof AbstractC25587ap.d) {
                    return b.JAVA_FRAME;
                }
                if (gcRoot instanceof AbstractC25587ap.i) {
                    return b.NATIVE_STACK;
                }
                if (gcRoot instanceof AbstractC25587ap.k) {
                    return b.STICKY_CLASS;
                }
                if (gcRoot instanceof AbstractC25587ap.l) {
                    return b.THREAD_BLOCK;
                }
                if (gcRoot instanceof AbstractC25587ap.h) {
                    return b.MONITOR_USED;
                }
                if (gcRoot instanceof AbstractC25587ap.m) {
                    return b.THREAD_OBJECT;
                }
                if (gcRoot instanceof AbstractC25587ap.g) {
                    return b.JNI_MONITOR;
                }
                throw new IllegalStateException("Unexpected gc root " + gcRoot);
            }
        }

        b(String str) {
            this.f97813j = str;
        }
    }

    public C25605bg(@NotNull b gcRootType, @NotNull List<C25609bk> referencePath, @NotNull C25607bi leakingObject) {
        C35645f0.m144276p(gcRootType, "gcRootType");
        C35645f0.m144276p(referencePath, "referencePath");
        C35645f0.m144276p(leakingObject, "leakingObject");
        this.f97799a = gcRootType;
        this.f97800b = referencePath;
        this.f97801c = leakingObject;
    }

    @NotNull
    /* renamed from: b */
    public final InterfaceC36625m<C25609bk> m104731b() {
        return SequencesKt___SequencesKt.m149364Q0(C35411r0.m143174E1(this.f97800b), new d());
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C25605bg)) {
            return false;
        }
        C25605bg c25605bg = (C25605bg) obj;
        return C35645f0.m144267g(this.f97799a, c25605bg.f97799a) && C35645f0.m144267g(this.f97800b, c25605bg.f97800b) && C35645f0.m144267g(this.f97801c, c25605bg.f97801c);
    }

    public int hashCode() {
        b bVar = this.f97799a;
        int iHashCode = (bVar != null ? bVar.hashCode() : 0) * 31;
        List<C25609bk> list = this.f97800b;
        int iHashCode2 = (iHashCode + (list != null ? list.hashCode() : 0)) * 31;
        C25607bi c25607bi = this.f97801c;
        return iHashCode2 + (c25607bi != null ? c25607bi.hashCode() : 0);
    }

    @NotNull
    /* renamed from: c */
    public final String m104732c() {
        return C25645ct.m104862a(SequencesKt___SequencesKt.m149329H1(m104731b(), "", null, null, 0, null, c.f97814a, 30, null));
    }

    /* renamed from: a */
    public final boolean m104730a(int i11) {
        int i12 = C25606bh.f97816a[this.f97800b.get(i11).f97836a.f97821d.ordinal()];
        if (i12 != 1) {
            if (i12 != 2) {
                return false;
            }
            if (i11 != C35381h0.m142537L(this.f97800b) && this.f97800b.get(i11 + 1).f97836a.f97821d == C25607bi.b.NOT_LEAKING) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: a */
    private final String m104728a(boolean z11) {
        String strM104742b;
        String strM150560v = C36707z.m150560v("\n        ┬───\n        │ GC Root: " + this.f97799a.f97813j + "\n        │\n      ");
        int i11 = 0;
        for (Object obj : this.f97800b) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                C35381h0.m142553b0();
            }
            C25609bk c25609bk = (C25609bk) obj;
            C25607bi c25607bi = c25609bk.f97836a;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(strM150560v + "\n");
            if (i11 == 0 && this.f97799a == b.JAVA_FRAME) {
                strM104742b = "thread";
            } else {
                strM104742b = c25607bi.m104742b();
            }
            sb2.append(c25607bi.m104740a("├─ ", "│    ", z11, strM104742b));
            strM150560v = sb2.toString() + f97798d.m104734a(this, c25609bk, i11, z11);
            i11 = i12;
        }
        return (strM150560v + "\n") + C25607bi.m104738a(this.f97801c, "╰→ ", "\u200b     ", z11, null, 8);
    }
}
