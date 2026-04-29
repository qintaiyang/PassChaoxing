package p1066wy;

import com.liulishuo.filedownloader.C28806d;
import com.liulishuo.filedownloader.C28807e;
import com.liulishuo.okdownload.C28860m;
import com.liulishuo.okdownload.core.C28829c;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: wy.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C41251a {

    /* renamed from: f */
    public static final int f149776f = 1;

    /* renamed from: g */
    public static final int f149777g = -1;

    /* renamed from: h */
    public static final long f149778h = -1;

    /* renamed from: i */
    public static final String f149779i = "ProgressAssist";

    /* renamed from: a */
    public final int f149780a;

    /* renamed from: b */
    public final AtomicLong f149781b;

    /* renamed from: c */
    public final AtomicLong f149782c;

    /* renamed from: d */
    public final C28860m f149783d;

    /* renamed from: e */
    public long f149784e;

    public C41251a(int i11) {
        this(i11, new C28860m());
    }

    public C41251a(int i11, C28860m c28860m) {
        this.f149784e = 1L;
        this.f149780a = i11;
        this.f149783d = c28860m;
        this.f149781b = new AtomicLong(0L);
        this.f149782c = new AtomicLong(0L);
    }

    /* renamed from: a */
    public void m166812a(long j11) {
        int i11 = this.f149780a;
        if (i11 <= 0) {
            this.f149784e = -1L;
        } else {
            if (j11 == -1) {
                this.f149784e = 1L;
            } else {
                long j12 = j11 / i11;
                this.f149784e = j12 > 0 ? j12 : 1L;
            }
        }
        C28829c.m115075i(f149779i, "contentLength: " + j11 + " callbackMinIntervalBytes: " + this.f149784e);
    }

    /* renamed from: b */
    public boolean m166813b(long j11) {
        if (this.f149784e == -1) {
            return false;
        }
        long jAddAndGet = this.f149782c.addAndGet(j11);
        long j12 = this.f149784e;
        if (jAddAndGet < j12) {
            return false;
        }
        this.f149782c.addAndGet(-j12);
        return true;
    }

    /* renamed from: c */
    public void m166814c() {
        C28829c.m115075i(f149779i, "clear progress, sofar: " + this.f149781b.get() + " increment: " + this.f149782c.get());
        this.f149781b.set(0L);
        this.f149782c.set(0L);
        this.f149783d.m115352d();
    }

    /* renamed from: d */
    public long m166815d() {
        return this.f149781b.get();
    }

    /* renamed from: e */
    public long m166816e() {
        return this.f149783d.m115353e() / 1024;
    }

    /* renamed from: f */
    public void m166817f(long j11) {
        C28829c.m115075i(f149779i, "init sofar: " + j11);
        this.f149781b.set(j11);
    }

    /* renamed from: g */
    public void m166818g(C28807e c28807e, long j11, C28806d.e eVar) {
        this.f149783d.m115350b(j11);
        long jAddAndGet = this.f149781b.addAndGet(j11);
        if (m166813b(j11)) {
            eVar.mo114778e(c28807e, jAddAndGet, c28807e.m114809n0());
        }
    }
}
