package com.liulishuo.okdownload;

import android.net.Uri;
import android.util.SparseArray;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.liulishuo.okdownload.core.AbstractC28827a;
import com.liulishuo.okdownload.core.C28829c;
import com.liulishuo.okdownload.core.download.C28841g;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import p559ez.C32918c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.liulishuo.okdownload.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28854g extends AbstractC28827a implements Comparable<C28854g> {

    /* renamed from: A */
    @Nullable
    public File f108597A;

    /* renamed from: B */
    @Nullable
    public String f108598B;

    /* renamed from: c */
    public final int f108599c;

    /* renamed from: d */
    @NonNull
    public final String f108600d;

    /* renamed from: e */
    public final Uri f108601e;

    /* renamed from: f */
    public final Map<String, List<String>> f108602f;

    /* renamed from: g */
    @Nullable
    public C32918c f108603g;

    /* renamed from: h */
    public final int f108604h;

    /* renamed from: i */
    public final int f108605i;

    /* renamed from: j */
    public final int f108606j;

    /* renamed from: k */
    public final int f108607k;

    /* renamed from: l */
    public final int f108608l;

    /* renamed from: m */
    @Nullable
    public final Integer f108609m;

    /* renamed from: n */
    @Nullable
    public final Boolean f108610n;

    /* renamed from: o */
    public final boolean f108611o;

    /* renamed from: p */
    public final boolean f108612p;

    /* renamed from: q */
    public final int f108613q;

    /* renamed from: r */
    public volatile InterfaceC28851d f108614r;

    /* renamed from: s */
    public volatile SparseArray<Object> f108615s;

    /* renamed from: t */
    public Object f108616t;

    /* renamed from: u */
    public final boolean f108617u;

    /* renamed from: v */
    public final AtomicLong f108618v = new AtomicLong();

    /* renamed from: w */
    public final boolean f108619w;

    /* renamed from: x */
    @NonNull
    public final C28841g.a f108620x;

    /* renamed from: y */
    @NonNull
    public final File f108621y;

    /* renamed from: z */
    @NonNull
    public final File f108622z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.liulishuo.okdownload.g$a */
    public static class a {

        /* renamed from: q */
        public static final int f108623q = 4096;

        /* renamed from: r */
        public static final int f108624r = 16384;

        /* renamed from: s */
        public static final int f108625s = 65536;

        /* renamed from: t */
        public static final int f108626t = 2000;

        /* renamed from: u */
        public static final boolean f108627u = true;

        /* renamed from: v */
        public static final int f108628v = 3000;

        /* renamed from: w */
        public static final boolean f108629w = true;

        /* renamed from: x */
        public static final boolean f108630x = false;

        /* renamed from: a */
        @NonNull
        public final String f108631a;

        /* renamed from: b */
        @NonNull
        public final Uri f108632b;

        /* renamed from: c */
        public volatile Map<String, List<String>> f108633c;

        /* renamed from: d */
        public int f108634d;

        /* renamed from: e */
        public int f108635e;

        /* renamed from: f */
        public int f108636f;

        /* renamed from: g */
        public int f108637g;

        /* renamed from: h */
        public int f108638h;

        /* renamed from: i */
        public boolean f108639i;

        /* renamed from: j */
        public int f108640j;

        /* renamed from: k */
        public String f108641k;

        /* renamed from: l */
        public boolean f108642l;

        /* renamed from: m */
        public boolean f108643m;

        /* renamed from: n */
        public Boolean f108644n;

        /* renamed from: o */
        public Integer f108645o;

        /* renamed from: p */
        public Boolean f108646p;

        public a(@NonNull String str, @NonNull String str2, @Nullable String str3) {
            this(str, Uri.fromFile(new File(str2)));
            if (C28829c.m115087u(str3)) {
                this.f108644n = Boolean.TRUE;
            } else {
                this.f108641k = str3;
            }
        }

        /* renamed from: a */
        public synchronized void m115305a(String str, String str2) {
            try {
                if (this.f108633c == null) {
                    this.f108633c = new HashMap();
                }
                List<String> arrayList = this.f108633c.get(str);
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                    this.f108633c.put(str, arrayList);
                }
                arrayList.add(str2);
            } catch (Throwable th2) {
                throw th2;
            }
        }

        /* renamed from: b */
        public C28854g m115306b() {
            return new C28854g(this.f108631a, this.f108632b, this.f108634d, this.f108635e, this.f108636f, this.f108637g, this.f108638h, this.f108639i, this.f108640j, this.f108633c, this.f108641k, this.f108642l, this.f108643m, this.f108644n, this.f108645o, this.f108646p);
        }

        /* renamed from: c */
        public a m115307c(boolean z11) {
            this.f108639i = z11;
            return this;
        }

        /* renamed from: e */
        public a m115309e(String str) {
            this.f108641k = str;
            return this;
        }

        /* renamed from: f */
        public a m115310f(@Nullable Boolean bool) {
            if (!C28829c.m115091y(this.f108632b)) {
                throw new IllegalArgumentException("Uri isn't file scheme we can't let filename from response");
            }
            this.f108644n = bool;
            return this;
        }

        /* renamed from: g */
        public a m115311g(int i11) {
            if (i11 < 0) {
                throw new IllegalArgumentException("Value must be positive!");
            }
            this.f108636f = i11;
            return this;
        }

        /* renamed from: h */
        public a m115312h(Map<String, List<String>> map) {
            this.f108633c = map;
            return this;
        }

        /* renamed from: i */
        public a m115313i(int i11) {
            this.f108640j = i11;
            return this;
        }

        /* renamed from: j */
        public a m115314j(boolean z11) {
            this.f108642l = z11;
            return this;
        }

        /* renamed from: l */
        public a m115316l(int i11) {
            this.f108634d = i11;
            return this;
        }

        /* renamed from: m */
        public a m115317m(int i11) {
            if (i11 < 0) {
                throw new IllegalArgumentException("Value must be positive!");
            }
            this.f108635e = i11;
            return this;
        }

        /* renamed from: n */
        public a m115318n(int i11) {
            if (i11 < 0) {
                throw new IllegalArgumentException("Value must be positive!");
            }
            this.f108638h = i11;
            return this;
        }

        /* renamed from: o */
        public a m115319o(int i11) {
            if (i11 < 0) {
                throw new IllegalArgumentException("Value must be positive!");
            }
            this.f108637g = i11;
            return this;
        }

        /* renamed from: p */
        public a m115320p(boolean z11) {
            this.f108643m = z11;
            return this;
        }

        /* renamed from: d */
        public a m115308d(@IntRange(from = 1) int i11) {
            this.f108645o = Integer.valueOf(i11);
            return this;
        }

        /* renamed from: k */
        public a m115315k(boolean z11) {
            this.f108646p = Boolean.valueOf(z11);
            return this;
        }

        public a(@NonNull String str, @NonNull File file) {
            this.f108635e = 4096;
            this.f108636f = 16384;
            this.f108637g = 65536;
            this.f108638h = 2000;
            this.f108639i = true;
            this.f108640j = 3000;
            this.f108642l = true;
            this.f108643m = false;
            this.f108631a = str;
            this.f108632b = Uri.fromFile(file);
        }

        public a(@NonNull String str, @NonNull Uri uri) {
            this.f108635e = 4096;
            this.f108636f = 16384;
            this.f108637g = 65536;
            this.f108638h = 2000;
            this.f108639i = true;
            this.f108640j = 3000;
            this.f108642l = true;
            this.f108643m = false;
            this.f108631a = str;
            this.f108632b = uri;
            if (C28829c.m115090x(uri)) {
                this.f108641k = C28829c.m115078l(uri);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.liulishuo.okdownload.g$b */
    public static class b extends AbstractC28827a {

        /* renamed from: c */
        public final int f108647c;

        /* renamed from: d */
        @NonNull
        public final String f108648d;

        /* renamed from: e */
        @NonNull
        public final File f108649e;

        /* renamed from: f */
        @Nullable
        public final String f108650f;

        /* renamed from: g */
        @NonNull
        public final File f108651g;

        public b(int i11) {
            this.f108647c = i11;
            this.f108648d = "";
            File file = AbstractC28827a.f108461b;
            this.f108649e = file;
            this.f108650f = null;
            this.f108651g = file;
        }

        @Override // com.liulishuo.okdownload.core.AbstractC28827a
        @Nullable
        /* renamed from: b */
        public String mo115042b() {
            return this.f108650f;
        }

        @Override // com.liulishuo.okdownload.core.AbstractC28827a
        /* renamed from: c */
        public int mo115043c() {
            return this.f108647c;
        }

        @Override // com.liulishuo.okdownload.core.AbstractC28827a
        @NonNull
        /* renamed from: d */
        public File mo115044d() {
            return this.f108651g;
        }

        @Override // com.liulishuo.okdownload.core.AbstractC28827a
        @NonNull
        /* renamed from: e */
        public File mo115045e() {
            return this.f108649e;
        }

        @Override // com.liulishuo.okdownload.core.AbstractC28827a
        @NonNull
        /* renamed from: h */
        public String mo115046h() {
            return this.f108648d;
        }

        public b(int i11, @NonNull C28854g c28854g) {
            this.f108647c = i11;
            this.f108648d = c28854g.f108600d;
            this.f108651g = c28854g.mo115044d();
            this.f108649e = c28854g.f108621y;
            this.f108650f = c28854g.mo115042b();
        }
    }

    public C28854g(String str, Uri uri, int i11, int i12, int i13, int i14, int i15, boolean z11, int i16, Map<String, List<String>> map, @Nullable String str2, boolean z12, boolean z13, Boolean bool, @Nullable Integer num, @Nullable Boolean bool2) {
        Boolean bool3;
        this.f108600d = str;
        this.f108601e = uri;
        this.f108604h = i11;
        this.f108605i = i12;
        this.f108606j = i13;
        this.f108607k = i14;
        this.f108608l = i15;
        this.f108612p = z11;
        this.f108613q = i16;
        this.f108602f = map;
        this.f108611o = z12;
        this.f108617u = z13;
        this.f108609m = num;
        this.f108610n = bool2;
        if (C28829c.m115091y(uri)) {
            File file = new File(uri.getPath());
            if (bool != null) {
                if (bool.booleanValue()) {
                    if (file.exists() && file.isFile()) {
                        throw new IllegalArgumentException("If you want filename from response please make sure you provide path is directory " + file.getPath());
                    }
                    if (!C28829c.m115087u(str2)) {
                        C28829c.m115066F("DownloadTask", "Discard filename[" + str2 + "] because you set filenameFromResponse=true");
                        str2 = null;
                    }
                    this.f108622z = file;
                } else {
                    if (file.exists() && file.isDirectory() && C28829c.m115087u(str2)) {
                        throw new IllegalArgumentException("If you don't want filename from response please make sure you have already provided valid filename or not directory path " + file.getPath());
                    }
                    if (C28829c.m115087u(str2)) {
                        str2 = file.getName();
                        this.f108622z = C28829c.m115081o(file);
                    } else {
                        this.f108622z = file;
                    }
                }
                bool3 = bool;
            } else if (file.exists() && file.isDirectory()) {
                bool3 = Boolean.TRUE;
                this.f108622z = file;
            } else {
                bool3 = Boolean.FALSE;
                if (file.exists()) {
                    if (!C28829c.m115087u(str2) && !file.getName().equals(str2)) {
                        throw new IllegalArgumentException("Uri already provided filename!");
                    }
                    str2 = file.getName();
                    this.f108622z = C28829c.m115081o(file);
                } else if (C28829c.m115087u(str2)) {
                    str2 = file.getName();
                    this.f108622z = C28829c.m115081o(file);
                } else {
                    this.f108622z = file;
                }
            }
            this.f108619w = bool3.booleanValue();
        } else {
            this.f108619w = false;
            this.f108622z = new File(uri.getPath());
        }
        if (C28829c.m115087u(str2)) {
            this.f108620x = new C28841g.a();
            this.f108621y = this.f108622z;
        } else {
            this.f108620x = new C28841g.a(str2);
            File file2 = new File(this.f108622z, str2);
            this.f108597A = file2;
            this.f108621y = file2;
        }
        this.f108599c = C28856i.m115325l().m115326a().mo115057k(this);
    }

    /* renamed from: q */
    public static void m115265q(C28854g[] c28854gArr, InterfaceC28851d interfaceC28851d) {
        for (C28854g c28854g : c28854gArr) {
            c28854g.f108614r = interfaceC28851d;
        }
        C28856i.m115325l().m115330e().m115137h(c28854gArr);
    }

    /* renamed from: X */
    public synchronized void m115282X() {
        this.f108616t = null;
    }

    /* renamed from: Y */
    public synchronized void m115283Y(int i11) {
        if (this.f108615s != null) {
            this.f108615s.remove(i11);
        }
    }

    /* renamed from: k */
    public synchronized C28854g m115292k(int i11, Object obj) {
        try {
            if (this.f108615s == null) {
                synchronized (this) {
                    try {
                        if (this.f108615s == null) {
                            this.f108615s = new SparseArray<>();
                        }
                    } finally {
                    }
                }
            }
            this.f108615s.put(i11, obj);
        } catch (Throwable th2) {
            throw th2;
        }
        return this;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.liulishuo.okdownload.g$c */
    public static class c {
        /* renamed from: a */
        public static long m115321a(C28854g c28854g) {
            return c28854g.m115303y();
        }

        /* renamed from: b */
        public static void m115322b(@NonNull C28854g c28854g, @NonNull C32918c c32918c) {
            c28854g.m115285a0(c32918c);
        }

        /* renamed from: c */
        public static void m115323c(C28854g c28854g, long j11) {
            c28854g.m115286b0(j11);
        }
    }

    /* renamed from: W */
    public static b m115261W(int i11) {
        return new b(i11);
    }

    /* renamed from: A */
    public int m115266A() {
        return this.f108613q;
    }

    /* renamed from: B */
    public int m115267B() {
        return this.f108604h;
    }

    /* renamed from: C */
    public int m115268C() {
        return this.f108605i;
    }

    @Nullable
    /* renamed from: F */
    public String m115269F() {
        return this.f108598B;
    }

    @Nullable
    /* renamed from: G */
    public Integer m115270G() {
        return this.f108609m;
    }

    @Nullable
    /* renamed from: H */
    public Boolean m115271H() {
        return this.f108610n;
    }

    /* renamed from: I */
    public int m115272I() {
        return this.f108608l;
    }

    /* renamed from: L */
    public int m115273L() {
        return this.f108607k;
    }

    /* renamed from: M */
    public Object m115274M() {
        return this.f108616t;
    }

    /* renamed from: N */
    public Object m115275N(int i11) {
        if (this.f108615s == null) {
            return null;
        }
        return this.f108615s.get(i11);
    }

    /* renamed from: O */
    public Uri m115276O() {
        return this.f108601e;
    }

    /* renamed from: P */
    public boolean m115277P() {
        return this.f108612p;
    }

    /* renamed from: R */
    public boolean m115278R() {
        return this.f108619w;
    }

    /* renamed from: T */
    public boolean m115279T() {
        return this.f108611o;
    }

    /* renamed from: U */
    public boolean m115280U() {
        return this.f108617u;
    }

    @NonNull
    /* renamed from: V */
    public b m115281V(int i11) {
        return new b(i11, this);
    }

    /* renamed from: Z */
    public void m115284Z(@NonNull InterfaceC28851d interfaceC28851d) {
        this.f108614r = interfaceC28851d;
    }

    /* renamed from: a0 */
    public void m115285a0(@NonNull C32918c c32918c) {
        this.f108603g = c32918c;
    }

    @Override // com.liulishuo.okdownload.core.AbstractC28827a
    @Nullable
    /* renamed from: b */
    public String mo115042b() {
        return this.f108620x.m115220a();
    }

    /* renamed from: b0 */
    public void m115286b0(long j11) {
        this.f108618v.set(j11);
    }

    @Override // com.liulishuo.okdownload.core.AbstractC28827a
    /* renamed from: c */
    public int mo115043c() {
        return this.f108599c;
    }

    /* renamed from: c0 */
    public void m115287c0(@Nullable String str) {
        this.f108598B = str;
    }

    @Override // com.liulishuo.okdownload.core.AbstractC28827a
    @NonNull
    /* renamed from: d */
    public File mo115044d() {
        return this.f108622z;
    }

    /* renamed from: d0 */
    public void m115288d0(Object obj) {
        this.f108616t = obj;
    }

    @Override // com.liulishuo.okdownload.core.AbstractC28827a
    @NonNull
    /* renamed from: e */
    public File mo115045e() {
        return this.f108621y;
    }

    /* renamed from: e0 */
    public void m115289e0(C28854g c28854g) {
        this.f108616t = c28854g.f108616t;
        this.f108615s = c28854g.f108615s;
    }

    /* renamed from: f0 */
    public a m115290f0() {
        return m115291g0(this.f108600d, this.f108601e);
    }

    /* renamed from: g0 */
    public a m115291g0(String str, Uri uri) {
        a aVarM115314j = new a(str, uri).m115316l(this.f108604h).m115317m(this.f108605i).m115311g(this.f108606j).m115319o(this.f108607k).m115318n(this.f108608l).m115307c(this.f108612p).m115313i(this.f108613q).m115312h(this.f108602f).m115314j(this.f108611o);
        if (C28829c.m115091y(uri) && !new File(uri.getPath()).isFile() && C28829c.m115091y(this.f108601e) && this.f108620x.m115220a() != null && !new File(this.f108601e.getPath()).getName().equals(this.f108620x.m115220a())) {
            aVarM115314j.m115309e(this.f108620x.m115220a());
        }
        return aVarM115314j;
    }

    @Override // com.liulishuo.okdownload.core.AbstractC28827a
    @NonNull
    /* renamed from: h */
    public String mo115046h() {
        return this.f108600d;
    }

    public int hashCode() {
        return (this.f108600d + this.f108621y.toString() + this.f108620x.m115220a()).hashCode();
    }

    /* renamed from: p */
    public void m115295p(InterfaceC28851d interfaceC28851d) {
        this.f108614r = interfaceC28851d;
        C28856i.m115325l().m115330e().m115136g(this);
    }

    /* renamed from: r */
    public void m115296r(InterfaceC28851d interfaceC28851d) {
        this.f108614r = interfaceC28851d;
        C28856i.m115325l().m115330e().m115141l(this);
    }

    /* renamed from: s */
    public int m115297s() {
        C32918c c32918c = this.f108603g;
        if (c32918c == null) {
            return 0;
        }
        return c32918c.m133876f();
    }

    @Nullable
    /* renamed from: t */
    public File m115298t() {
        String strM115220a = this.f108620x.m115220a();
        if (strM115220a == null) {
            return null;
        }
        if (this.f108597A == null) {
            this.f108597A = new File(this.f108622z, strM115220a);
        }
        return this.f108597A;
    }

    public String toString() {
        return super.toString() + "@" + this.f108599c + "@" + this.f108600d + "@" + this.f108622z.toString() + "/" + this.f108620x.m115220a();
    }

    /* renamed from: u */
    public C28841g.a m115299u() {
        return this.f108620x;
    }

    /* renamed from: v */
    public int m115300v() {
        return this.f108606j;
    }

    @Nullable
    /* renamed from: w */
    public Map<String, List<String>> m115301w() {
        return this.f108602f;
    }

    @Nullable
    /* renamed from: x */
    public C32918c m115302x() {
        if (this.f108603g == null) {
            this.f108603g = C28856i.m115325l().m115326a().get(this.f108599c);
        }
        return this.f108603g;
    }

    /* renamed from: y */
    public long m115303y() {
        return this.f108618v.get();
    }

    /* renamed from: z */
    public InterfaceC28851d m115304z() {
        return this.f108614r;
    }

    /* renamed from: n */
    public static void m115264n(C28854g[] c28854gArr) {
        C28856i.m115325l().m115330e().m115130a(c28854gArr);
    }

    public boolean equals(Object obj) {
        if (super.equals(obj)) {
            return true;
        }
        if (obj instanceof C28854g) {
            C28854g c28854g = (C28854g) obj;
            if (c28854g.f108599c == this.f108599c) {
                return true;
            }
            return m115041a(c28854g);
        }
        return false;
    }

    /* renamed from: m */
    public void m115293m() {
        C28856i.m115325l().m115330e().m115132c(this);
    }

    @Override // java.lang.Comparable
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public int compareTo(@NonNull C28854g c28854g) {
        return c28854g.m115267B() - m115267B();
    }
}
