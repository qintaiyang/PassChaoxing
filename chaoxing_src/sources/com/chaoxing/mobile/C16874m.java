package com.chaoxing.mobile;

import android.app.Application;
import android.os.Handler;
import android.os.Looper;
import androidx.core.content.ContextCompat;
import as.C2796a;
import as.C2799d;
import bj.C2985b;
import com.alibaba.android.arouter.utils.C3734b;
import com.chaoxing.bookshelf.C6660m;
import com.chaoxing.fanya.aphone.C6934g;
import com.chaoxing.gallery.C7443a;
import com.chaoxing.imageeditlibrary.watermark.CWatermark;
import com.chaoxing.libencrypt.Encrypt;
import com.chaoxing.mobile.activity.PrivacyPolicyHelper;
import com.chaoxing.mobile.chat.C8619e;
import com.chaoxing.mobile.chat.manager.C8750m3;
import com.chaoxing.mobile.clouddisk.C10364o;
import com.chaoxing.mobile.components.gallery.C10899a;
import com.chaoxing.mobile.conferencesw.C11285e;
import com.chaoxing.mobile.courseschedule.C12014c;
import com.chaoxing.mobile.downloadspecial.utils.C12099a;
import com.chaoxing.mobile.group.C14197o;
import com.chaoxing.mobile.librarys.bookshelf.C16354b;
import com.chaoxing.mobile.librarys.common.C16361a;
import com.chaoxing.mobile.librarys.common.C16362b;
import com.chaoxing.mobile.librarys.common.C16363c;
import com.chaoxing.mobile.librarys.common.C16364d;
import com.chaoxing.mobile.librarys.common.C16365e;
import com.chaoxing.mobile.librarys.common.C16366f;
import com.chaoxing.mobile.librarys.common.C16367g;
import com.chaoxing.mobile.librarys.common.C16368h;
import com.chaoxing.mobile.librarys.common.C16369i;
import com.chaoxing.mobile.librarys.common.C16370j;
import com.chaoxing.mobile.librarys.common.C16371k;
import com.chaoxing.mobile.librarys.common.C16372l;
import com.chaoxing.mobile.librarys.common.C16373m;
import com.chaoxing.mobile.librarys.common.C16374n;
import com.chaoxing.mobile.librarys.common.C16375o;
import com.chaoxing.mobile.librarys.common.C16376p;
import com.chaoxing.mobile.librarys.common.C16377q;
import com.chaoxing.mobile.librarys.common.C16378r;
import com.chaoxing.mobile.librarys.common.C16379s;
import com.chaoxing.mobile.librarys.common.C16380t;
import com.chaoxing.mobile.librarys.common.C16381u;
import com.chaoxing.mobile.librarys.common.C16382v;
import com.chaoxing.mobile.librarys.common.VoiceVedioCallBackImpl;
import com.chaoxing.mobile.main.C16969g;
import com.chaoxing.mobile.note.C17354i;
import com.chaoxing.mobile.note.util.C18592j;
import com.chaoxing.mobile.study.account.C22104j;
import com.chaoxing.mobile.study.permissions.CPermissions;
import com.chaoxing.mobile.util.C22775j0;
import com.chaoxing.mobile.util.C22784o;
import com.chaoxing.reader.CReader;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.C24067f;
import com.chaoxing.study.account.InterfaceC24073j;
import com.fanzhou.util.C26108n;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.tencent.tauth.Tencent;
import com.umeng.socialize.PlatformConfig;
import cw.C32307c;
import dj.C32601a;
import gt.C33410b;
import ht.C33691f;
import ie.C33955a;
import is.C34957c;
import java.io.File;
import java.lang.reflect.InvocationTargetException;
import mr.C37805b;
import mt.C37816f;
import ne.C37916l;
import p010a9.C0112b;
import p014aj.C0155a;
import p047bk.C2987b;
import p066cj.C3195a;
import p1087xi.C41408a;
import p1158zi.C41942a;
import p510da.C32512d;
import p517di.C32600h;
import p547ej.C32819a;
import p581fp.C33126c;
import p636hw.C33700b;
import p652ib.C33942b;
import p652ib.InterfaceC33951k;
import p684jg.C35146e;
import p689jl.C35160a;
import p743lh.C37463d;
import p862pp.C39124d;
import p878q9.C39258a;
import p892qo.C39306a;
import p899qv.C39327a;
import pr.C39130b;
import pt.C39132a;
import sc.C40043b;
import se.C40050d;
import tj.C40307a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C16874m {

    /* renamed from: a */
    public static final Handler f60030a = new Handler(Looper.getMainLooper());

    /* renamed from: b */
    public static final long f60031b = 3000;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.m$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Application val$application;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.m$a$a, reason: collision with other inner class name */
        public class RunnableC42108a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public RunnableC42108a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C12099a c12099aM46717e = C12099a.m46717e();
                if (c12099aM46717e.m46721d(a.this.val$application)) {
                    c12099aM46717e.m46720c(a.this.val$application);
                }
                C12099a.m46718f(a.this.val$application);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public a(final Application val$application) {
            this.val$application = val$application;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            new Thread(new RunnableC42108a()).start();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.m$b */
    public class b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Application val$application;

        public b(final Application val$application) {
            this.val$application = val$application;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                File file = new File(C39258a.m159705g(this.val$application, C39258a.f142641e, new String[0]).getDirectory(), C37816f.f139619l);
                if (file.exists()) {
                    file.delete();
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            if (ContextCompat.checkSelfPermission(this.val$application, "android.permission.WRITE_EXTERNAL_STORAGE") == 0) {
                C33691f c33691fM136356e = C33691f.m136356e(this.val$application);
                File directory = C39258a.m159705g(this.val$application, C39258a.f142641e, new String[0]).getDirectory();
                if (directory.exists() && directory.isDirectory()) {
                    File[] fileArrListFiles = directory.listFiles();
                    if (fileArrListFiles.length > 0) {
                        for (File file2 : fileArrListFiles) {
                            try {
                                if (file2.isFile() && file2.exists()) {
                                    c33691fM136356e.m136357a(file2.getName().substring(0, file2.getName().lastIndexOf(C3734b.f7400h)));
                                    file2.delete();
                                }
                            } catch (Exception e12) {
                                e12.printStackTrace();
                            }
                        }
                    }
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.m$c */
    public class c implements InterfaceC24073j {

        /* renamed from: a */
        public final /* synthetic */ Application f60032a;

        public c(final Application val$application) {
            this.f60032a = val$application;
        }

        @Override // com.chaoxing.study.account.InterfaceC24073j
        /* renamed from: a */
        public String mo65370a() {
            return ((AppApplication) this.f60032a).m31469d();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.m$d */
    public class d implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Application val$application;

        public d(final Application val$application) {
            this.val$application = val$application;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C24067f.m98095b(this.val$application);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: d */
    public static void m65347d(Application application) {
        AccountManager.m97959p(application, new C22104j(application), new c(application));
        AccountManager.m97946E().m98021l((AppApplication) application, new C22704u(application));
        if (PrivacyPolicyHelper.m31548e(application)) {
            m65344a(application);
        }
    }

    /* renamed from: f */
    public static void m65349f() {
        C37916l.m156017e(new C40050d());
    }

    /* renamed from: i */
    public static void m65352i() {
        C7443a.m27616b(new C10899a());
    }

    /* renamed from: q */
    public static void m65360q() {
        PlatformConfig.setQQZone(C13476g.f46379u, C13476g.f46380v);
        PlatformConfig.setWeixin("wx8b5220847f7bb64f", C13476g.f46357D);
        PlatformConfig.setQQFileProvider("com.fanzhou.provider.AppFileProvider");
        Tencent.setIsPermissionGranted(true);
    }

    /* renamed from: u */
    public static void m65364u() {
        C33942b.m137075b(new C33942b.a() { // from class: com.chaoxing.mobile.l
            @Override // p652ib.C33942b.a
            /* renamed from: a */
            public final InterfaceC33951k mo63144a() {
                return new C37463d();
            }
        });
    }

    /* renamed from: v */
    public static void m65365v() {
        C2799d c2799d = new C2799d();
        c2799d.m2933d(true);
        c2799d.m2934e(C26108n.f100227a + "");
        C2796a.m2923a(c2799d);
    }

    /* renamed from: a */
    public static void m65344a(Application application) {
        if (C33955a.m137112b(application)) {
            f60030a.postDelayed(new d(application), 3000L);
        }
    }

    /* renamed from: b */
    public static void m65345b(Application application) {
        if (C33955a.m137112b(application)) {
            f60030a.postDelayed(new a(application), 3000L);
        }
    }

    /* renamed from: c */
    public static void m65346c(Application application) {
        m65347d(application);
        if (!AccountManager.m97946E().m98012c0()) {
            C2987b.m4500u(AccountManager.m97946E().m97969F().getFid());
            C8750m3.m33574y(application).m33581G();
        }
        m65360q();
        m65350g(application);
        m65362s();
        m65367x(application);
        m65357n();
        m65354k();
        m65351h();
        m65355l(application);
        m65363t();
        m65361r(application);
        m65348e(application);
        m65356m(application);
        m65353j(application);
        m65368y();
        m65349f();
        m65365v();
        m65369z();
        m65359p();
        m65352i();
        m65366w(application);
        m65364u();
        C32512d.m132359c(application).m132360a(C8619e.class, "chat", null);
        C32512d.m132359c(application).m132360a(C10364o.class, "cloud_disk", null);
        C32512d.m132359c(application).m132360a(C14197o.class, "group", null);
        C32512d.m132359c(application).m132360a(C17354i.class, "note", null);
        C32512d.m132359c(application).m132360a(C11285e.class, "classroom", null);
        C32512d.m132359c(application).m132360a(C35146e.class, "course", null);
    }

    /* renamed from: e */
    public static void m65348e(Application application) {
        C39327a.f143026d = C16969g.m65746l().m65758d(application);
        C39327a.f143045w = C16969g.m65746l().m65762h(application);
        C39327a.f143046x = C16969g.m65746l().m65763i(application);
        C39327a.f143027e = C16969g.m65746l().m65756b(application);
        C39327a.f143028f = C16969g.m65746l().m65765k(application);
    }

    /* renamed from: g */
    public static void m65350g(Application application) {
        C6660m.m24253m().m24261H(new C16354b(application));
        if (PrivacyPolicyHelper.m31548e(application)) {
            m65345b(application);
        }
    }

    /* renamed from: h */
    public static void m65351h() {
        C34957c.m138837f().m138845i(new C41942a());
    }

    /* renamed from: j */
    public static void m65353j(Application application) {
        if (PrivacyPolicyHelper.m31548e(application) && C33955a.m137112b(application)) {
            C18592j.m73088c().m73090b(application);
            C12014c.m46298l(application).m46303d(1000L);
        }
    }

    /* renamed from: k */
    public static void m65354k() {
        C40043b.m162773a().m162775c(new C0155a());
        CWatermark.m28403b().m28406e(new C33126c());
    }

    /* renamed from: l */
    public static void m65355l(Application application) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Encrypt.native_init(application);
        C40307a.m163687A(new C16365e());
        C40307a.m163694H(new C16372l());
        C40307a.m163704R(new C16381u());
        C40307a.m163693G(new C16371k());
        C40307a.m163692F(new C16370j());
        C40307a.m163703Q(new C16380t());
        C40307a.m163699M(new C16377q());
        C40307a.m163730x(new C16361a());
        C22775j0.m91370i(application, C22784o.f84163e, Boolean.FALSE);
        C40307a.m163688B(new C16366f(application));
        C40307a.m163706T(new C16382v());
        C40307a.m163697K(new C16375o());
        C40307a.m163705S(new VoiceVedioCallBackImpl(application));
        C40307a.m163689C(new C16367g());
        C40307a.m163732z(new C16364d());
        C40307a.m163695I(new C16373m());
        C40307a.m163691E(new C16369i());
        C40307a.m163731y(new C16363c());
        C40307a.m163702P(new C16379s());
        C40307a.m163690D(new C16368h());
        C40307a.m163700N(new C16362b());
        C40307a.m163696J(new C16374n());
        C40307a.m163698L(new C16376p());
        C40307a.m163701O(new C16378r());
        C32307c.m131657h().m131672p(new C32601a(application));
    }

    /* renamed from: n */
    public static void m65357n() {
        C6934g.m25647g().m25656I(new C2985b());
    }

    /* renamed from: o */
    public static void m65358o(Application application) {
        m65345b(application);
        m65353j(application);
        m65344a(application);
    }

    /* renamed from: p */
    public static void m65359p() {
        CPermissions.m90716b();
    }

    /* renamed from: r */
    public static void m65361r(Application application) {
        boolean z11;
        CReader.get().init(new C19747o(application));
        CReader.get().initHTTP(C32600h.m132535b(), new C35160a());
        if (!C0112b.m563d() && !C0112b.m561b()) {
            z11 = false;
        } else {
            z11 = true;
        }
        CReader.DEVELOP = z11;
    }

    /* renamed from: s */
    public static void m65362s() {
        C37805b.m155475a().m155478d(new C3195a());
    }

    /* renamed from: t */
    public static void m65363t() {
        C39130b.m159343a().m159345c(new C41408a());
    }

    /* renamed from: w */
    public static void m65366w(Application application) {
        C39132a.m159350e(application, C39132a.m159348c());
    }

    /* renamed from: x */
    public static void m65367x(Application application) {
        C33410b.m135348a().m135351d(new C32819a());
        new Thread(new b(application)).start();
    }

    /* renamed from: y */
    public static void m65368y() {
        C33700b.m136435a().m136437c(new C39306a());
    }

    /* renamed from: z */
    public static void m65369z() {
        C39124d.m159282d().m159285e();
    }

    /* renamed from: m */
    public static void m65356m(Application application) {
    }
}
