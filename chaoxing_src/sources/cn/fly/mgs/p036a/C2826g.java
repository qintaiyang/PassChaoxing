package cn.fly.mgs.p036a;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import cn.fly.commons.C2789o;
import cn.fly.mcl.p034b.C2806a;
import cn.fly.mgs.OnAppActiveListener;
import cn.fly.tools.utils.DH;
import cn.fly.tools.utils.ReflectHelper;
import cn.fly.tools.utils.UIHandler;

/* renamed from: cn.fly.mgs.a.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2826g {

    /* renamed from: a */
    private static OnAppActiveListener f3509a = null;

    /* renamed from: b */
    private static int f3510b = 1;

    /* renamed from: c */
    private static volatile boolean f3511c;

    /* renamed from: cn.fly.mgs.a.g$1, reason: invalid class name */
    public class AnonymousClass1 extends AbstractC2827h {

        /* renamed from: a */
        final /* synthetic */ Intent f3512a;

        /* renamed from: b */
        final /* synthetic */ boolean f3513b;

        /* renamed from: c */
        final /* synthetic */ Context f3514c;

        public AnonymousClass1(Intent intent, boolean z, Context context) {
            this.f3512a = intent;
            this.f3513b = z;
            this.f3514c = context;
        }

        /* renamed from: a */
        public void m3782a() throws Throwable {
            try {
                C2824e.m3761a().m3762a("[GD][R]intent: " + this.f3512a);
                final String stringExtra = this.f3512a.getStringExtra(C2789o.m3336a("004Udc*did"));
                final String stringExtra2 = this.f3512a.getStringExtra("workId");
                final String stringExtra3 = this.f3512a.getStringExtra(C2789o.m3336a("006djjVeh(fRec"));
                final String stringExtra4 = this.f3512a.getStringExtra(C2789o.m3336a("003jKehej"));
                final String stringExtra5 = this.f3512a.getStringExtra(C2789o.m3336a("004.dcdgdidc"));
                final String stringExtra6 = this.f3512a.getStringExtra("guardId");
                int intExtra = this.f3512a.getIntExtra("acServiceType", 0);
                int intExtra2 = this.f3512a.getIntExtra("busType", 0);
                C2824e.m3761a().m3762a("[GD][R]acSvcType: " + intExtra + ", busType: " + intExtra2 + ", fmAct: " + this.f3513b + ", uld: " + C2826g.f3511c);
                if (intExtra == 1 || intExtra2 == 2001) {
                    int unused = C2826g.f3510b = 3;
                } else if (intExtra == 2 || intExtra2 == 2002) {
                    int unused2 = C2826g.f3510b = 4;
                } else if ("selfpush000".equals(stringExtra2) && "selfpush000".equals(stringExtra6)) {
                    int unused3 = C2826g.f3510b = 100;
                }
                if (!this.f3513b && C2826g.f3510b == 1) {
                    int unused4 = C2826g.f3510b = 2;
                }
                if (!TextUtils.isEmpty(stringExtra)) {
                    UIHandler.sendEmptyMessage(0, new Handler.Callback() { // from class: cn.fly.mgs.a.g.1.1
                        @Override // android.os.Handler.Callback
                        public boolean handleMessage(Message message) {
                            ReflectHelper.invokeStaticMethodNoThrow(ReflectHelper.importClassNoThrow(C2789o.m3336a("023cWdkdfdldfdkffdl[j+dgfi!hFfidcehdlhcdkffgldgfiRh"), (String) null), "addGuardMessage", (Object) null, new Object[]{stringExtra});
                            return false;
                        }
                    });
                }
                if (C2826g.f3511c) {
                    return;
                }
                boolean unused5 = C2826g.f3511c = true;
                try {
                    new AbstractC2827h() { // from class: cn.fly.mgs.a.g.1.2
                        /* renamed from: a */
                        public void m3783a() throws Throwable {
                            Thread.sleep(1000L);
                            C2823d.m3754a(stringExtra5, stringExtra3, stringExtra4, stringExtra6, C2806a.m3479a(), stringExtra2, C2826g.f3510b);
                        }
                    }.start();
                    UIHandler.sendEmptyMessage(0, new Handler.Callback() { // from class: cn.fly.mgs.a.g.1.3
                        @Override // android.os.Handler.Callback
                        public boolean handleMessage(Message message) {
                            try {
                                C2824e.m3761a().m3762a("Pd succ. Callback now");
                                DH.requester(AnonymousClass1.this.f3514c).getAInfoForPkg(AnonymousClass1.this.f3514c.getPackageName(), 128).request(new DH.DHResponder() { // from class: cn.fly.mgs.a.g.1.3.1
                                    public void onResponse(DH.DHResponse dHResponse) {
                                        ApplicationInfo aInfoForPkg = dHResponse.getAInfoForPkg(new int[0]);
                                        if (aInfoForPkg != null) {
                                            String string = aInfoForPkg.metaData.getString("guard_listener");
                                            if (!TextUtils.isEmpty(string)) {
                                                try {
                                                    C2824e.m3761a().m3762a("Pd succ. Callback[mnf] " + string);
                                                    ((OnAppActiveListener) Class.forName(string).newInstance()).onAppActive(AnonymousClass1.this.f3514c, C2826g.f3510b);
                                                } catch (Throwable th) {
                                                    C2824e.m3761a().m3766b(th);
                                                }
                                            }
                                        }
                                        if (C2826g.f3509a != null) {
                                            C2824e.m3761a().m3762a("Pd succ. Callback[setter]");
                                            C2826g.f3509a.onAppActive(AnonymousClass1.this.f3514c, C2826g.f3510b);
                                        }
                                    }
                                });
                                return false;
                            } catch (Throwable th) {
                                C2824e.m3761a().m3764a(th);
                                if (C2826g.f3509a != null) {
                                    C2826g.f3509a.onAppActive(AnonymousClass1.this.f3514c, C2826g.f3510b);
                                    return false;
                                }
                                return false;
                            }
                        }
                    });
                } catch (Throwable th) {
                    th = th;
                    C2824e.m3761a().m3764a(th);
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    /* renamed from: a */
    public static void m3776a(Context context, Intent intent, boolean z) {
        new AnonymousClass1(intent, z, context).start();
    }

    /* renamed from: a */
    public static void m3777a(OnAppActiveListener onAppActiveListener) {
        f3509a = onAppActiveListener;
    }
}
