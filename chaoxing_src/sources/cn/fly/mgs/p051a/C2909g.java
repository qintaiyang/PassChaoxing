package cn.fly.mgs.p051a;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import cn.fly.commons.C2872o;
import cn.fly.mcl.p049b.C2889a;
import cn.fly.mgs.OnAppActiveListener;
import cn.fly.tools.utils.C2963DH;
import cn.fly.tools.utils.ReflectHelper;
import cn.fly.tools.utils.UIHandler;

/* renamed from: cn.fly.mgs.a.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2909g {

    /* renamed from: a */
    private static OnAppActiveListener f3751a = null;

    /* renamed from: b */
    private static int f3752b = 1;

    /* renamed from: c */
    private static volatile boolean f3753c;

    /* renamed from: cn.fly.mgs.a.g$1, reason: invalid class name */
    public class AnonymousClass1 extends AbstractC2910h {

        /* renamed from: a */
        final /* synthetic */ Intent f3754a;

        /* renamed from: b */
        final /* synthetic */ boolean f3755b;

        /* renamed from: c */
        final /* synthetic */ Context f3756c;

        public AnonymousClass1(Intent intent, boolean z9, Context context) {
            this.f3754a = intent;
            this.f3755b = z9;
            this.f3756c = context;
        }

        @Override // cn.fly.tools.utils.AbstractC3009j
        /* renamed from: a */
        public void mo3099a() throws Throwable {
            try {
                C2907e.m3950a().m3951a("[GD][R]intent: " + this.f3754a);
                final String stringExtra = this.f3754a.getStringExtra(C2872o.m3608a("004Udc*did"));
                final String stringExtra2 = this.f3754a.getStringExtra("workId");
                final String stringExtra3 = this.f3754a.getStringExtra(C2872o.m3608a("006djjVeh(fRec"));
                final String stringExtra4 = this.f3754a.getStringExtra(C2872o.m3608a("003jKehej"));
                final String stringExtra5 = this.f3754a.getStringExtra(C2872o.m3608a("004.dcdgdidc"));
                final String stringExtra6 = this.f3754a.getStringExtra("guardId");
                int intExtra = this.f3754a.getIntExtra("acServiceType", 0);
                int intExtra2 = this.f3754a.getIntExtra("busType", 0);
                C2907e.m3950a().m3951a("[GD][R]acSvcType: " + intExtra + ", busType: " + intExtra2 + ", fmAct: " + this.f3755b + ", uld: " + C2909g.f3753c);
                if (intExtra == 1 || intExtra2 == 2001) {
                    int unused = C2909g.f3752b = 3;
                } else if (intExtra == 2 || intExtra2 == 2002) {
                    int unused2 = C2909g.f3752b = 4;
                } else if ("selfpush000".equals(stringExtra2) && "selfpush000".equals(stringExtra6)) {
                    int unused3 = C2909g.f3752b = 100;
                }
                if (!this.f3755b && C2909g.f3752b == 1) {
                    int unused4 = C2909g.f3752b = 2;
                }
                if (!TextUtils.isEmpty(stringExtra)) {
                    UIHandler.sendEmptyMessage(0, new Handler.Callback() { // from class: cn.fly.mgs.a.g.1.1
                        @Override // android.os.Handler.Callback
                        public boolean handleMessage(Message message) {
                            ReflectHelper.invokeStaticMethodNoThrow(ReflectHelper.importClassNoThrow(C2872o.m3608a("023cWdkdfdldfdkffdl[j+dgfi!hFfidcehdlhcdkffgldgfiRh"), null), "addGuardMessage", null, stringExtra);
                            return false;
                        }
                    });
                }
                if (C2909g.f3753c) {
                    return;
                }
                boolean unused5 = C2909g.f3753c = true;
                try {
                    new AbstractC2910h() { // from class: cn.fly.mgs.a.g.1.2
                        @Override // cn.fly.tools.utils.AbstractC3009j
                        /* renamed from: a */
                        public void mo3099a() throws Throwable {
                            Thread.sleep(1000L);
                            C2906d.m3943a(stringExtra5, stringExtra3, stringExtra4, stringExtra6, C2889a.m3742a(), stringExtra2, C2909g.f3752b);
                        }
                    }.start();
                    UIHandler.sendEmptyMessage(0, new Handler.Callback() { // from class: cn.fly.mgs.a.g.1.3
                        @Override // android.os.Handler.Callback
                        public boolean handleMessage(Message message) {
                            try {
                                C2907e.m3950a().m3951a("Pd succ. Callback now");
                                C2963DH.requester(AnonymousClass1.this.f3756c).getAInfoForPkg(AnonymousClass1.this.f3756c.getPackageName(), 128).request(new C2963DH.DHResponder() { // from class: cn.fly.mgs.a.g.1.3.1
                                    @Override // cn.fly.tools.utils.C2963DH.DHResponder
                                    public void onResponse(C2963DH.DHResponse dHResponse) {
                                        ApplicationInfo aInfoForPkg = dHResponse.getAInfoForPkg(new int[0]);
                                        if (aInfoForPkg != null) {
                                            String string = aInfoForPkg.metaData.getString("guard_listener");
                                            if (!TextUtils.isEmpty(string)) {
                                                try {
                                                    C2907e.m3950a().m3951a("Pd succ. Callback[mnf] " + string);
                                                    ((OnAppActiveListener) Class.forName(string).newInstance()).onAppActive(AnonymousClass1.this.f3756c, C2909g.f3752b);
                                                } catch (Throwable th) {
                                                    C2907e.m3950a().m3955b(th);
                                                }
                                            }
                                        }
                                        if (C2909g.f3751a != null) {
                                            C2907e.m3950a().m3951a("Pd succ. Callback[setter]");
                                            C2909g.f3751a.onAppActive(AnonymousClass1.this.f3756c, C2909g.f3752b);
                                        }
                                    }
                                });
                                return false;
                            } catch (Throwable th) {
                                C2907e.m3950a().m3953a(th);
                                if (C2909g.f3751a != null) {
                                    C2909g.f3751a.onAppActive(AnonymousClass1.this.f3756c, C2909g.f3752b);
                                    return false;
                                }
                                return false;
                            }
                        }
                    });
                } catch (Throwable th) {
                    th = th;
                    C2907e.m3950a().m3953a(th);
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    /* renamed from: a */
    public static void m3964a(Context context, Intent intent, boolean z9) {
        new AnonymousClass1(intent, z9, context).start();
    }

    /* renamed from: a */
    public static void m3965a(OnAppActiveListener onAppActiveListener) {
        f3751a = onAppActiveListener;
    }
}
