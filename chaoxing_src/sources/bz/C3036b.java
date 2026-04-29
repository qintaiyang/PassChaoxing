package bz;

import androidx.annotation.NonNull;
import com.liulishuo.filedownloader.C28807e;
import com.liulishuo.filedownloader.C28812j;
import com.liulishuo.filedownloader.InterfaceC28803a;
import com.liulishuo.okdownload.C28854g;
import com.liulishuo.okdownload.C28861n;
import com.liulishuo.okdownload.RunnableC28853f;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: bz.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C3036b {

    /* renamed from: a */
    public final RunnableC28853f f3387a;

    /* renamed from: b */
    public final C28861n f3388b;

    public C3036b() {
        this(new RunnableC28853f(), new C28861n());
    }

    public C3036b(@NonNull RunnableC28853f runnableC28853f, @NonNull C28861n c28861n) {
        this.f3387a = runnableC28853f;
        this.f3388b = c28861n;
        runnableC28853f.setListener(c28861n.m115375j());
    }

    /* renamed from: a */
    public void m4785a(InterfaceC28803a interfaceC28803a) {
        C28807e c28807e = (C28807e) interfaceC28803a;
        c28807e.m114810o0();
        C28812j.m114841f().m114843a(c28807e);
        this.f3387a.enqueue(c28807e.m114804i0());
        this.f3388b.m115367b(c28807e.getId());
        this.f3388b.m115369d(c28807e.m114804i0(), c28807e.m114803h0());
    }

    /* renamed from: b */
    public int m4786b() {
        return this.f3387a.getWaitingTaskCount();
    }

    /* renamed from: c */
    public int m4787c() {
        return this.f3387a.getWorkingTaskId();
    }

    /* renamed from: d */
    public void m4788d() {
        this.f3387a.pause();
    }

    /* renamed from: e */
    public void m4789e() {
        this.f3387a.resume();
    }

    /* renamed from: f */
    public List<InterfaceC28803a> m4790f() {
        C28854g[] c28854gArrShutdown = this.f3387a.shutdown();
        ArrayList arrayList = new ArrayList();
        for (C28854g c28854g : c28854gArrShutdown) {
            C28807e c28807eM4804g = C3037c.m4804g(c28854g);
            if (c28807eM4804g != null) {
                arrayList.add(c28807eM4804g);
                C28812j.m114841f().m114849h(c28807eM4804g);
            }
        }
        return arrayList;
    }
}
