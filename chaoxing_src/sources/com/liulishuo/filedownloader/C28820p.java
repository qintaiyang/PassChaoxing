package com.liulishuo.filedownloader;

import android.app.Application;
import android.app.Notification;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import bz.C3035a;
import bz.C3037c;
import com.liulishuo.filedownloader.InterfaceC28803a;
import com.liulishuo.okdownload.C28825b;
import com.liulishuo.okdownload.C28854g;
import com.liulishuo.okdownload.C28856i;
import com.liulishuo.okdownload.InterfaceC28826c;
import com.liulishuo.okdownload.InterfaceC28852e;
import com.liulishuo.okdownload.StatusUtil;
import com.liulishuo.okdownload.core.C28829c;
import com.liulishuo.okdownload.core.cause.EndCause;
import com.liulishuo.okdownload.core.connection.DownloadOkHttp3Connection;
import com.liulishuo.okdownload.core.connection.InterfaceC28831a;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import okhttp3.OkHttpClient;
import p1138yy.C41786a;
import p559ez.C32918c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.liulishuo.filedownloader.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28820p {

    /* renamed from: a */
    public static final String f108421a = "FileDownloader";

    /* renamed from: b */
    public static final String f108422b = "filedownloader.db";

    /* renamed from: c */
    public static final int f108423c = 10;

    /* renamed from: d */
    public static int f108424d = -1;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.liulishuo.filedownloader.p$a */
    public class a implements InterfaceC28826c {
        public a() {
        }

        @Override // com.liulishuo.okdownload.InterfaceC28826c
        /* renamed from: a */
        public void mo114937a(@NonNull C28825b c28825b, @NonNull C28854g c28854g, @NonNull EndCause endCause, @Nullable Exception exc, int i11) {
            C28829c.m115075i("FileDownloader", "task " + c28854g.mo115043c() + "end");
            C28807e c28807eM4804g = C3037c.m4804g(c28854g);
            if (c28807eM4804g != null) {
                C28812j.m114841f().m114849h(c28807eM4804g);
            }
        }

        @Override // com.liulishuo.okdownload.InterfaceC28826c
        /* renamed from: b */
        public void mo114938b(@NonNull C28825b c28825b) {
            C28829c.m115075i("FileDownloader", "queue end");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.liulishuo.filedownloader.p$b */
    public static final class b {

        /* renamed from: a */
        public static final C28820p f108426a = new C28820p();
    }

    /* renamed from: h */
    public static void m114901h() {
        m114897G(-1);
    }

    /* renamed from: q */
    public static void m114904q(@NonNull Context context) {
        m114905r(context, null);
    }

    /* renamed from: r */
    public static void m114905r(@NonNull Context context, @Nullable C3035a.e eVar) {
        m114906s(context, eVar, 0);
    }

    @Nullable
    /* renamed from: x */
    public static C28856i.a m114908x(@NonNull Context context, @Nullable C3035a.e eVar) {
        C28856i.a aVar = null;
        final OkHttpClient okHttpClientMo4782a = eVar == null ? null : eVar.mo4782a();
        if (okHttpClientMo4782a != null) {
            aVar = new C28856i.a(context);
            aVar.m115338c(new InterfaceC28831a.b() { // from class: com.liulishuo.filedownloader.o
                @Override // com.liulishuo.okdownload.core.connection.InterfaceC28831a.b
                public final InterfaceC28831a create(String str) {
                    return new DownloadOkHttp3Connection.C28830a().m115104b(okHttpClientMo4782a.newBuilder()).create(str);
                }
            });
        }
        InterfaceC28852e interfaceC28852eM114856a = C28814l.m114856a();
        if (interfaceC28852eM114856a != null) {
            if (aVar == null) {
                aVar = new C28856i.a(context);
            }
            aVar.m115342g(interfaceC28852eM114856a);
        }
        return aVar;
    }

    @Deprecated
    /* renamed from: H */
    public boolean m114914H(int i11) {
        return false;
    }

    /* renamed from: K */
    public boolean m114915K(AbstractC28813k abstractC28813k, boolean z11) {
        if (abstractC28813k == null) {
            C28829c.m115066F("FileDownloader", "Tasks with the listener can't start, because the listener provided is null: [null, " + z11 + "]");
            return false;
        }
        List<C28807e> listM114845c = C28812j.m114841f().m114845c(abstractC28813k);
        if (listM114845c.isEmpty()) {
            C28829c.m115066F("FileDownloader", "no task for listener: " + abstractC28813k + " to start");
            return false;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<C28807e> it = listM114845c.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().m114804i0());
        }
        new C28825b.d(new C28825b.f(), arrayList).m115002e(new a()).m115001d().m114992h(C28805c.m114784a(abstractC28813k), z11);
        return true;
    }

    @Deprecated
    /* renamed from: o */
    public byte m114930o(int i11) {
        byte bM114928m = m114928m(i11, null);
        if (bM114928m == -3) {
            return (byte) 0;
        }
        return bM114928m;
    }

    @Deprecated
    /* renamed from: w */
    public boolean m114934w() {
        return true;
    }

    /* renamed from: G */
    public static void m114897G(int i11) {
        f108424d = i11;
    }

    /* renamed from: j */
    public static void m114902j() {
        m114897G(10);
    }

    /* renamed from: v */
    public static boolean m114907v() {
        return f108424d > 0;
    }

    /* renamed from: E */
    public int m114913E(String str, String str2, AbstractC28813k abstractC28813k) {
        return m114911C(new C28854g.a(str, new File(str2)).m115306b().mo115043c(), abstractC28813k);
    }

    /* renamed from: g */
    public C28807e m114925g(String str) {
        C28807e c28807e = new C28807e(str);
        int i11 = f108424d;
        if (i11 > 0) {
            c28807e.mo114718L(i11);
        }
        return c28807e;
    }

    /* renamed from: i */
    public void m114926i(Context context) {
        context.deleteDatabase(f108422b);
    }

    /* renamed from: n */
    public byte m114929n(String str, String str2) {
        File file = new File(str2);
        return C3037c.m4799b(StatusUtil.m114980e(str, file.getParent(), file.getName()));
    }

    /* renamed from: t */
    public C28810h m114932t() {
        return new C28810h();
    }

    @Deprecated
    /* renamed from: u */
    public C28811i m114933u() {
        return new C28811i();
    }

    /* renamed from: I */
    public static void m114898I(@NonNull Context context) {
        C3035a.m4777b(context.getApplicationContext());
    }

    /* renamed from: J */
    public static C41786a.a m114899J(Application application) {
        return new C41786a.a(application.getApplicationContext());
    }

    /* renamed from: k */
    public static C28820p m114903k() {
        return b.f108426a;
    }

    /* renamed from: s */
    public static void m114906s(@NonNull Context context, @Nullable C3035a.e eVar, int i11) {
        m114898I(context);
        C28856i.a aVarM114908x = m114908x(context, eVar);
        if (aVarM114908x != null) {
            C28856i.m115324k(aVarM114908x.m115336a());
        }
    }

    /* renamed from: A */
    public void m114909A() {
        C28856i.m115325l().m115330e().m115133d();
    }

    /* renamed from: C */
    public int m114911C(int i11, AbstractC28813k abstractC28813k) {
        InterfaceC28803a.b bVarM114846d = C28812j.m114841f().m114846d(i11);
        if (bVarM114846d == null) {
            C28856i.m115325l().m115326a().remove(i11);
            return 0;
        }
        C28807e c28807e = (C28807e) bVarM114846d.mo114767p();
        c28807e.m114811p0(abstractC28813k);
        return c28807e.getId();
    }

    /* renamed from: D */
    public int m114912D(String str, AbstractC28813k abstractC28813k) {
        return m114913E(str, C3037c.m4810m(str), abstractC28813k);
    }

    @Deprecated
    /* renamed from: d */
    public void m114922d(Runnable runnable) {
        runnable.run();
    }

    /* renamed from: e */
    public boolean m114923e(int i11, String str) {
        m114935y(i11);
        C28856i.m115325l().m115326a().remove(i11);
        File file = new File(str);
        if (file.exists()) {
            return file.delete();
        }
        return true;
    }

    @Deprecated
    /* renamed from: f */
    public void m114924f() {
        m114909A();
    }

    /* renamed from: l */
    public long m114927l(int i11) {
        C32918c c32918c = C28856i.m115325l().m115326a().get(i11);
        if (c32918c == null) {
            return 0L;
        }
        return c32918c.m133883m();
    }

    @Deprecated
    /* renamed from: m */
    public byte m114928m(int i11, String str) {
        InterfaceC28803a.b bVarM114846d = C28812j.m114841f().m114846d(i11);
        if (bVarM114846d == null) {
            return (byte) 0;
        }
        return bVarM114846d.mo114767p().getStatus();
    }

    /* renamed from: p */
    public long m114931p(int i11) {
        C32918c c32918c = C28856i.m115325l().m115326a().get(i11);
        if (c32918c == null) {
            return 0L;
        }
        return c32918c.m133882l();
    }

    /* renamed from: y */
    public int m114935y(int i11) {
        C28856i.m115325l().m115330e().m115131b(i11);
        return 0;
    }

    /* renamed from: z */
    public void m114936z(AbstractC28813k abstractC28813k) {
        List<C28807e> listM114847e = C28812j.m114841f().m114847e(abstractC28813k);
        C28854g[] c28854gArr = new C28854g[listM114847e.size()];
        for (int i11 = 0; i11 < listM114847e.size(); i11++) {
            c28854gArr[i11] = listM114847e.get(i11).m114804i0();
        }
        C28856i.m115325l().m115330e().m115130a(c28854gArr);
    }

    @Deprecated
    /* renamed from: N */
    public void m114918N() {
    }

    @Deprecated
    /* renamed from: O */
    public void m114919O() {
    }

    @Deprecated
    /* renamed from: c */
    public void m114921c() {
    }

    @Deprecated
    /* renamed from: F */
    public static void m114896F(int i11) {
    }

    @Deprecated
    /* renamed from: B */
    public void m114910B(AbstractC28808f abstractC28808f) {
    }

    @Deprecated
    /* renamed from: M */
    public void m114917M(boolean z11) {
    }

    @Deprecated
    /* renamed from: b */
    public void m114920b(AbstractC28808f abstractC28808f) {
    }

    @Deprecated
    /* renamed from: L */
    public void m114916L(int i11, Notification notification) {
    }
}
