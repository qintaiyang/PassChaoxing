package com.liulishuo.filedownloader;

import android.util.SparseArray;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import bz.C3037c;
import com.liulishuo.filedownloader.InterfaceC28803a;
import com.liulishuo.filedownloader.InterfaceC28823s;
import com.liulishuo.okdownload.C28854g;
import com.liulishuo.okdownload.C28856i;
import com.liulishuo.okdownload.core.C28829c;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p1066wy.C41251a;
import p1103xy.C41496a;
import p1172zy.C41998a;
import p559ez.C32918c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.liulishuo.filedownloader.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28807e implements InterfaceC28803a, InterfaceC28803a.b {

    /* renamed from: q */
    public static final int f108373q = 100;

    /* renamed from: r */
    public static final int f108374r = 10;

    /* renamed from: s */
    public static final String f108375s = "DownloadTaskAdapter";

    /* renamed from: t */
    public static final int f108376t = Integer.MIN_VALUE;

    /* renamed from: b */
    public C28854g f108377b;

    /* renamed from: c */
    public a f108378c;

    /* renamed from: e */
    public AbstractC28813k f108380e;

    /* renamed from: f */
    public C28805c f108381f;

    /* renamed from: g */
    public int f108382g;

    /* renamed from: j */
    public C41251a f108385j;

    /* renamed from: k */
    public C41496a f108386k;

    /* renamed from: l */
    public volatile int f108387l;

    /* renamed from: m */
    public volatile boolean f108388m;

    /* renamed from: o */
    public Object f108390o;

    /* renamed from: p */
    public SparseArray<Object> f108391p;

    /* renamed from: d */
    public List<InterfaceC28803a.a> f108379d = new ArrayList();

    /* renamed from: h */
    public int f108383h = 100;

    /* renamed from: i */
    public C41998a f108384i = new C41998a();

    /* renamed from: n */
    public final Object f108389n = new Object();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.liulishuo.filedownloader.e$a */
    public static final class a {

        /* renamed from: a */
        public String f108392a;

        /* renamed from: b */
        public String f108393b;

        /* renamed from: c */
        public boolean f108394c;

        /* renamed from: e */
        public boolean f108396e;

        /* renamed from: g */
        public boolean f108398g;

        /* renamed from: d */
        public int f108395d = 10;

        /* renamed from: f */
        public Map<String, String> f108397f = new HashMap();

        /* renamed from: h */
        public boolean f108399h = true;

        /* renamed from: k */
        public C28854g m114822k() {
            if (this.f108393b == null) {
                this.f108393b = C3037c.m4810m(this.f108392a);
            }
            C28854g.a aVar = this.f108394c ? new C28854g.a(this.f108392a, this.f108393b, null) : new C28854g.a(this.f108392a, new File(this.f108393b));
            aVar.m115313i(this.f108395d);
            aVar.m115314j(!this.f108396e);
            aVar.m115320p(this.f108398g);
            for (Map.Entry<String, String> entry : this.f108397f.entrySet()) {
                aVar.m115305a(entry.getKey(), entry.getValue());
            }
            aVar.m115307c(this.f108399h);
            return aVar.m115306b();
        }
    }

    @Override // com.liulishuo.filedownloader.InterfaceC28803a.b
    /* renamed from: T */
    public void mo114763T() {
        this.f108388m = true;
    }

    @Override // com.liulishuo.filedownloader.InterfaceC28803a
    /* renamed from: c0 */
    public InterfaceC28803a mo114735c0() {
        mo114755y(-1);
        return this;
    }

    @Override // com.liulishuo.filedownloader.InterfaceC28803a.b
    public InterfaceC28823s.a getMessageHandler() {
        return null;
    }

    @Override // com.liulishuo.filedownloader.InterfaceC28803a.b
    @Nullable
    /* renamed from: t */
    public Object mo114770t() {
        return null;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.liulishuo.filedownloader.e$b */
    public static final class b implements InterfaceC28803a.c {

        /* renamed from: a */
        public final C28807e f108400a;

        public b(C28807e c28807e) {
            this.f108400a = c28807e;
        }

        @Override // com.liulishuo.filedownloader.InterfaceC28803a.c
        /* renamed from: a */
        public int mo114771a() {
            C28812j.m114841f().m114844b(this.f108400a);
            return this.f108400a.getId();
        }
    }

    @Override // com.liulishuo.filedownloader.InterfaceC28803a
    /* renamed from: C */
    public Throwable mo114712C() {
        return this.f108381f.m114785b().m114790e();
    }

    @Override // com.liulishuo.filedownloader.InterfaceC28803a
    /* renamed from: D */
    public long mo114713D() {
        C41251a c41251a = this.f108385j;
        if (c41251a == null) {
            return 0L;
        }
        return c41251a.m166815d();
    }

    @Override // com.liulishuo.filedownloader.InterfaceC28803a.b
    /* renamed from: F */
    public boolean mo114759F(AbstractC28813k abstractC28813k) {
        return this.f108380e == abstractC28813k;
    }

    @Override // com.liulishuo.filedownloader.InterfaceC28803a
    /* renamed from: G */
    public InterfaceC28803a mo114715G(Object obj) {
        this.f108390o = obj;
        return this;
    }

    @Override // com.liulishuo.filedownloader.InterfaceC28803a
    /* renamed from: H */
    public long mo114716H() {
        C32918c c32918cM115302x;
        C28854g c28854g = this.f108377b;
        if (c28854g == null || (c32918cM115302x = c28854g.m115302x()) == null) {
            return 0L;
        }
        return c32918cM115302x.m133882l();
    }

    @Override // com.liulishuo.filedownloader.InterfaceC28803a.b
    /* renamed from: J */
    public boolean mo114761J() {
        return this.f108384i.m170200d();
    }

    @Override // com.liulishuo.filedownloader.InterfaceC28803a
    /* renamed from: K */
    public boolean mo114717K() {
        return !this.f108378c.f108399h;
    }

    @Override // com.liulishuo.filedownloader.InterfaceC28803a
    /* renamed from: L */
    public InterfaceC28803a mo114718L(int i11) {
        this.f108378c.f108395d = i11;
        return this;
    }

    @Override // com.liulishuo.filedownloader.InterfaceC28803a
    /* renamed from: N */
    public boolean mo114720N() {
        return this.f108387l != 0;
    }

    @Override // com.liulishuo.filedownloader.InterfaceC28803a
    /* renamed from: O */
    public boolean mo114721O() {
        return this.f108378c.f108398g;
    }

    @Override // com.liulishuo.filedownloader.InterfaceC28803a.b
    /* renamed from: R */
    public void mo114762R(int i11) {
        this.f108387l = i11;
    }

    @Override // com.liulishuo.filedownloader.InterfaceC28803a
    /* renamed from: S */
    public boolean mo114724S() {
        return this.f108378c.f108394c;
    }

    @Override // com.liulishuo.filedownloader.InterfaceC28803a
    /* renamed from: U */
    public InterfaceC28803a mo114725U(AbstractC28813k abstractC28813k) {
        this.f108380e = abstractC28813k;
        return this;
    }

    @Override // com.liulishuo.filedownloader.InterfaceC28803a
    /* renamed from: V */
    public Object mo114726V(int i11) {
        SparseArray<Object> sparseArray = this.f108391p;
        if (sparseArray == null) {
            return null;
        }
        return sparseArray.get(i11);
    }

    @Override // com.liulishuo.filedownloader.InterfaceC28803a
    /* renamed from: X */
    public String mo114728X() {
        a aVar = this.f108378c;
        return C3037c.m4819v(aVar.f108393b, aVar.f108394c, getFilename());
    }

    @Override // com.liulishuo.filedownloader.InterfaceC28803a
    /* renamed from: Y */
    public InterfaceC28803a mo114729Y(String str) {
        String[] strArrSplit = str.split(Constants.COLON_SEPARATOR);
        addHeader(strArrSplit[0].trim(), strArrSplit[1].trim());
        return this;
    }

    @Override // com.liulishuo.filedownloader.InterfaceC28803a
    /* renamed from: Z */
    public InterfaceC28803a mo114730Z(InterfaceC28803a.a aVar) {
        if (aVar == null || this.f108379d.contains(aVar)) {
            return this;
        }
        this.f108379d.add(aVar);
        return this;
    }

    @Override // com.liulishuo.filedownloader.InterfaceC28803a
    /* renamed from: a */
    public boolean mo114731a() {
        return this.f108381f.m114785b().m114796k();
    }

    @Override // com.liulishuo.filedownloader.InterfaceC28803a
    /* renamed from: a0 */
    public InterfaceC28803a mo114732a0(String str, boolean z11) {
        a aVar = this.f108378c;
        aVar.f108393b = str;
        aVar.f108394c = z11;
        return this;
    }

    @Override // com.liulishuo.filedownloader.InterfaceC28803a
    public InterfaceC28803a addHeader(String str, String str2) {
        this.f108378c.f108397f.put(str, str2);
        return this;
    }

    @Override // com.liulishuo.filedownloader.InterfaceC28803a
    /* renamed from: b */
    public boolean mo114733b() {
        return this.f108380e instanceof AbstractC28809g;
    }

    @Override // com.liulishuo.filedownloader.InterfaceC28803a
    /* renamed from: c */
    public int mo114734c() {
        C41496a c41496a = this.f108386k;
        if (c41496a != null) {
            return c41496a.m167910c() + 1;
        }
        return 0;
    }

    @Override // com.liulishuo.filedownloader.InterfaceC28803a
    public boolean cancel() {
        if (this.f108377b == null) {
            return true;
        }
        return C28856i.m115325l().m115330e().m115132c(this.f108377b);
    }

    @Override // com.liulishuo.filedownloader.InterfaceC28803a
    /* renamed from: d */
    public String mo114736d() {
        return this.f108381f.m114785b().m114789d();
    }

    @Override // com.liulishuo.filedownloader.InterfaceC28803a.b
    /* renamed from: d0 */
    public boolean mo114765d0() {
        return this.f108388m;
    }

    @Override // com.liulishuo.filedownloader.InterfaceC28803a
    /* renamed from: e0 */
    public InterfaceC28803a mo114738e0(boolean z11) {
        this.f108378c.f108399h = !z11;
        return this;
    }

    @Override // com.liulishuo.filedownloader.InterfaceC28803a
    /* renamed from: f */
    public boolean mo114739f() {
        return this.f108381f.m114785b().m114797l();
    }

    @Override // com.liulishuo.filedownloader.InterfaceC28803a
    /* renamed from: f0 */
    public boolean mo114740f0() {
        return this.f108378c.f108396e;
    }

    @Override // com.liulishuo.filedownloader.InterfaceC28803a.b
    /* renamed from: g0 */
    public boolean mo114766g0() {
        return !this.f108379d.isEmpty();
    }

    @Override // com.liulishuo.filedownloader.InterfaceC28803a
    public String getFilename() {
        if (this.f108378c.f108394c) {
            return null;
        }
        return new File(this.f108378c.f108393b).getName();
    }

    @Override // com.liulishuo.filedownloader.InterfaceC28803a
    public AbstractC28813k getListener() {
        return this.f108380e;
    }

    @Override // com.liulishuo.filedownloader.InterfaceC28803a
    public String getPath() {
        return this.f108378c.f108393b;
    }

    @Override // com.liulishuo.filedownloader.InterfaceC28803a
    public byte getStatus() {
        return this.f108384i.m170199c();
    }

    @Override // com.liulishuo.filedownloader.InterfaceC28803a
    public Object getTag() {
        return this.f108390o;
    }

    @Override // com.liulishuo.filedownloader.InterfaceC28803a
    public String getUrl() {
        return this.f108378c.f108392a;
    }

    /* renamed from: h0 */
    public C28805c m114803h0() {
        return this.f108381f;
    }

    @Override // com.liulishuo.filedownloader.InterfaceC28803a
    /* renamed from: i */
    public int mo114743i() {
        return (int) this.f108385j.m166816e();
    }

    @Override // com.liulishuo.filedownloader.InterfaceC28803a
    public boolean isRunning() {
        if (this.f108377b == null) {
            return false;
        }
        return C28856i.m115325l().m115330e().m115155z(this.f108377b);
    }

    @Override // com.liulishuo.filedownloader.InterfaceC28803a
    /* renamed from: j */
    public InterfaceC28803a mo114744j(boolean z11) {
        this.f108378c.f108396e = z11;
        return this;
    }

    /* renamed from: j0 */
    public List<InterfaceC28803a.a> m114805j0() {
        return this.f108379d;
    }

    @Override // com.liulishuo.filedownloader.InterfaceC28803a
    /* renamed from: k */
    public boolean mo114745k() {
        return this.f108384i.m170201e();
    }

    /* renamed from: k0 */
    public C41251a m114806k0() {
        return this.f108385j;
    }

    @Override // com.liulishuo.filedownloader.InterfaceC28803a
    /* renamed from: l */
    public InterfaceC28803a mo114746l(boolean z11) {
        this.f108378c.f108398g = z11;
        return this;
    }

    /* renamed from: l0 */
    public C41496a m114807l0() {
        return this.f108386k;
    }

    @Override // com.liulishuo.filedownloader.InterfaceC28803a
    /* renamed from: m */
    public InterfaceC28803a mo114747m(String str) {
        this.f108378c.f108397f.remove(str);
        return this;
    }

    /* renamed from: m0 */
    public long m114808m0() {
        C32918c c32918cM115302x;
        C28854g c28854g = this.f108377b;
        if (c28854g == null || (c32918cM115302x = c28854g.m115302x()) == null) {
            return 0L;
        }
        return c32918cM115302x.m133883m();
    }

    @Override // com.liulishuo.filedownloader.InterfaceC28803a
    /* renamed from: n */
    public InterfaceC28803a.c mo114748n() {
        return new b(this);
    }

    /* renamed from: n0 */
    public long m114809n0() {
        C32918c c32918cM115302x;
        C28854g c28854g = this.f108377b;
        if (c28854g == null || (c32918cM115302x = c28854g.m115302x()) == null) {
            return 0L;
        }
        return c32918cM115302x.m133882l();
    }

    @Override // com.liulishuo.filedownloader.InterfaceC28803a
    /* renamed from: o */
    public int mo114749o() {
        return this.f108378c.f108395d;
    }

    /* renamed from: o0 */
    public void m114810o0() {
        synchronized (this.f108389n) {
            try {
                if (this.f108377b != null) {
                    return;
                }
                this.f108377b = this.f108378c.m114822k();
                this.f108381f = C28805c.m114784a(this.f108380e);
                if (this.f108385j == null) {
                    this.f108385j = new C41251a(this.f108383h);
                }
                this.f108384i.m170202f(this.f108377b);
                this.f108377b.m115292k(Integer.MIN_VALUE, this);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.liulishuo.filedownloader.InterfaceC28803a.b
    /* renamed from: q */
    public int mo114768q() {
        return this.f108387l;
    }

    @Override // com.liulishuo.filedownloader.InterfaceC28803a
    /* renamed from: s */
    public int mo114750s() {
        return this.f108382g;
    }

    @Override // com.liulishuo.filedownloader.InterfaceC28803a
    public InterfaceC28803a setPath(String str) {
        this.f108378c.f108393b = str;
        return this;
    }

    @Override // com.liulishuo.filedownloader.InterfaceC28803a
    /* renamed from: u */
    public boolean mo114751u(InterfaceC28803a.a aVar) {
        return this.f108379d.remove(aVar);
    }

    @Override // com.liulishuo.filedownloader.InterfaceC28803a
    /* renamed from: v */
    public int mo114752v() {
        return this.f108383h;
    }

    @Override // com.liulishuo.filedownloader.InterfaceC28803a
    /* renamed from: x */
    public InterfaceC28803a mo114754x(int i11) {
        this.f108382g = i11;
        if (i11 > 0) {
            this.f108386k = new C41496a(i11);
        }
        return this;
    }

    @Override // com.liulishuo.filedownloader.InterfaceC28803a
    /* renamed from: y */
    public InterfaceC28803a mo114755y(int i11) {
        this.f108383h = i11;
        this.f108385j = new C41251a(i11);
        return this;
    }

    @Override // com.liulishuo.filedownloader.InterfaceC28803a
    /* renamed from: z */
    public InterfaceC28803a mo114756z(int i11, Object obj) {
        if (this.f108391p == null) {
            this.f108391p = new SparseArray<>();
        }
        this.f108391p.put(i11, obj);
        return this;
    }

    public C28807e(String str) {
        a aVar = new a();
        this.f108378c = aVar;
        aVar.f108392a = str;
    }

    @Override // com.liulishuo.filedownloader.InterfaceC28803a
    /* renamed from: A */
    public boolean mo114711A() {
        if (isRunning()) {
            C28829c.m115066F(f108375s, "This task[" + getId() + "] is running, if you want start the same task, please create a new one by FileDownloader#create");
            return false;
        }
        this.f108387l = 0;
        this.f108388m = false;
        return true;
    }

    @Override // com.liulishuo.filedownloader.InterfaceC28803a
    /* renamed from: E */
    public boolean mo114714E() {
        return mo114731a();
    }

    @Override // com.liulishuo.filedownloader.InterfaceC28803a
    /* renamed from: M */
    public int mo114719M() {
        return (int) mo114716H();
    }

    @Override // com.liulishuo.filedownloader.InterfaceC28803a
    /* renamed from: P */
    public int mo114722P() {
        return (int) m114808m0();
    }

    @Override // com.liulishuo.filedownloader.InterfaceC28803a
    /* renamed from: Q */
    public int mo114723Q() {
        return (int) mo114713D();
    }

    @Override // com.liulishuo.filedownloader.InterfaceC28803a
    /* renamed from: W */
    public int mo114727W() {
        return getId();
    }

    @Override // com.liulishuo.filedownloader.InterfaceC28803a.b
    /* renamed from: b0 */
    public void mo114764b0() {
        int iHashCode;
        if (getListener() != null) {
            iHashCode = getListener().hashCode();
        } else {
            iHashCode = hashCode();
        }
        this.f108387l = iHashCode;
    }

    @Override // com.liulishuo.filedownloader.InterfaceC28803a
    @Deprecated
    /* renamed from: e */
    public int mo114737e() {
        return mo114748n().mo114771a();
    }

    @Override // com.liulishuo.filedownloader.InterfaceC28803a
    /* renamed from: g */
    public Throwable mo114741g() {
        return mo114712C();
    }

    @Override // com.liulishuo.filedownloader.InterfaceC28803a
    public int getId() {
        m114810o0();
        return this.f108377b.mo115043c();
    }

    @Override // com.liulishuo.filedownloader.InterfaceC28803a
    public int getTotalBytes() {
        return (int) m114809n0();
    }

    @NonNull
    /* renamed from: i0 */
    public C28854g m114804i0() {
        m114810o0();
        return this.f108377b;
    }

    /* renamed from: p0 */
    public void m114811p0(AbstractC28813k abstractC28813k) {
        mo114725U(abstractC28813k);
        if (this.f108377b == null) {
            return;
        }
        C28805c c28805cM114784a = C28805c.m114784a(this.f108380e);
        this.f108381f = c28805cM114784a;
        this.f108377b.m115284Z(c28805cM114784a);
    }

    @Override // com.liulishuo.filedownloader.InterfaceC28803a
    public boolean pause() {
        return cancel();
    }

    @Override // com.liulishuo.filedownloader.InterfaceC28803a.b
    /* renamed from: r */
    public boolean mo114769r(int i11) {
        if (getId() == i11) {
            return true;
        }
        return false;
    }

    @Override // com.liulishuo.filedownloader.InterfaceC28803a
    public int start() {
        m114810o0();
        C28812j.m114841f().m114843a(this);
        this.f108377b.m115295p(this.f108381f);
        return this.f108377b.mo115043c();
    }

    @Override // com.liulishuo.filedownloader.InterfaceC28803a
    /* renamed from: w */
    public InterfaceC28803a mo114753w(InterfaceC28803a.a aVar) {
        mo114730Z(aVar);
        return this;
    }

    @Override // com.liulishuo.filedownloader.InterfaceC28803a.b
    /* renamed from: B */
    public void mo114758B() {
    }

    @Override // com.liulishuo.filedownloader.InterfaceC28803a.b
    /* renamed from: I */
    public void mo114760I() {
    }

    @Override // com.liulishuo.filedownloader.InterfaceC28803a.b
    public void free() {
    }

    @Override // com.liulishuo.filedownloader.InterfaceC28803a.b
    /* renamed from: p */
    public InterfaceC28803a mo114767p() {
        return this;
    }

    @Override // com.liulishuo.filedownloader.InterfaceC28803a
    /* renamed from: h */
    public InterfaceC28803a mo114742h(int i11) {
        return this;
    }
}
