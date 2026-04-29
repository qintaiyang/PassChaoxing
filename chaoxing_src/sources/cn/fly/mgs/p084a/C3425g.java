package cn.fly.mgs.p084a;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import cn.fly.commons.C3388o;
import cn.fly.mcl.p082b.C3405a;
import cn.fly.mgs.OnAppActiveListener;
import cn.fly.tools.utils.C3479DH;
import cn.fly.tools.utils.ReflectHelper;
import cn.fly.tools.utils.UIHandler;

/* renamed from: cn.fly.mgs.a.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3425g {

    /* renamed from: a */
    private static OnAppActiveListener f5458a = null;

    /* renamed from: b */
    private static int f5459b = 1;

    /* renamed from: c */
    private static volatile boolean f5460c;

    /* renamed from: cn.fly.mgs.a.g$1, reason: invalid class name */
    public class AnonymousClass1 extends AbstractC3426h {

        /* renamed from: a */
        final /* synthetic */ Intent f5461a;

        /* renamed from: b */
        final /* synthetic */ boolean f5462b;

        /* renamed from: c */
        final /* synthetic */ Context f5463c;

        public AnonymousClass1(Intent intent, boolean z11, Context context) {
            this.f5461a = intent;
            this.f5462b = z11;
            this.f5463c = context;
        }

        @Override // cn.fly.tools.utils.AbstractC3525j
        /* renamed from: a */
        public void mo6390a() throws Throwable {
            try {
                C3423e.m7241a().m7242a("[GD][R]intent: " + this.f5461a);
                final String stringExtra = this.f5461a.getStringExtra(C3388o.m6899a("004Udc*did"));
                final String stringExtra2 = this.f5461a.getStringExtra("workId");
                final String stringExtra3 = this.f5461a.getStringExtra(C3388o.m6899a("006djjVeh(fRec"));
                final String stringExtra4 = this.f5461a.getStringExtra(C3388o.m6899a("003jKehej"));
                final String stringExtra5 = this.f5461a.getStringExtra(C3388o.m6899a("004.dcdgdidc"));
                final String stringExtra6 = this.f5461a.getStringExtra("guardId");
                int intExtra = this.f5461a.getIntExtra("acServiceType", 0);
                int intExtra2 = this.f5461a.getIntExtra("busType", 0);
                C3423e.m7241a().m7242a("[GD][R]acSvcType: " + intExtra + ", busType: " + intExtra2 + ", fmAct: " + this.f5462b + ", uld: " + C3425g.f5460c);
                if (intExtra == 1 || intExtra2 == 2001) {
                    int unused = C3425g.f5459b = 3;
                } else if (intExtra == 2 || intExtra2 == 2002) {
                    int unused2 = C3425g.f5459b = 4;
                } else if ("selfpush000".equals(stringExtra2) && "selfpush000".equals(stringExtra6)) {
                    int unused3 = C3425g.f5459b = 100;
                }
                if (!this.f5462b && C3425g.f5459b == 1) {
                    int unused4 = C3425g.f5459b = 2;
                }
                if (!TextUtils.isEmpty(stringExtra)) {
                    UIHandler.sendEmptyMessage(0, new Handler.Callback() { // from class: cn.fly.mgs.a.g.1.1
                        @Override // android.os.Handler.Callback
                        public boolean handleMessage(Message message) {
                            ReflectHelper.invokeStaticMethodNoThrow(ReflectHelper.importClassNoThrow(C3388o.m6899a("023cWdkdfdldfdkffdl[j+dgfi!hFfidcehdlhcdkffgldgfiRh"), null), "addGuardMessage", null, stringExtra);
                            return false;
                        }
                    });
                }
                if (C3425g.f5460c) {
                    return;
                }
                boolean unused5 = C3425g.f5460c = true;
                try {
                    new AbstractC3426h() { // from class: cn.fly.mgs.a.g.1.2
                        @Override // cn.fly.tools.utils.AbstractC3525j
                        /* renamed from: a */
                        public void mo6390a() throws Throwable {
                            Thread.sleep(1000L);
                            C3422d.m7234a(stringExtra5, stringExtra3, stringExtra4, stringExtra6, C3405a.m7033a(), stringExtra2, C3425g.f5459b);
                        }
                    }.start();
                    UIHandler.sendEmptyMessage(0, new Handler.Callback() { // from class: cn.fly.mgs.a.g.1.3
                        @Override // android.os.Handler.Callback
                        public boolean handleMessage(Message message) {
                            try {
                                C3423e.m7241a().m7242a("Pd succ. Callback now");
                                C3479DH.requester(AnonymousClass1.this.f5463c).getAInfoForPkg(AnonymousClass1.this.f5463c.getPackageName(), 128).request(new C3479DH.DHResponder() { // from class: cn.fly.mgs.a.g.1.3.1
                                    @Override // cn.fly.tools.utils.C3479DH.DHResponder
                                    public void onResponse(C3479DH.DHResponse dHResponse) {
                                        ApplicationInfo aInfoForPkg = dHResponse.getAInfoForPkg(new int[0]);
                                        if (aInfoForPkg != null) {
                                            String string = aInfoForPkg.metaData.getString("guard_listener");
                                            if (!TextUtils.isEmpty(string)) {
                                                try {
                                                    C3423e.m7241a().m7242a("Pd succ. Callback[mnf] " + string);
                                                    ((OnAppActiveListener) Class.forName(string).newInstance()).onAppActive(AnonymousClass1.this.f5463c, C3425g.f5459b);
                                                } catch (Throwable th2) {
                                                    C3423e.m7241a().m7246b(th2);
                                                }
                                            }
                                        }
                                        if (C3425g.f5458a != null) {
                                            C3423e.m7241a().m7242a("Pd succ. Callback[setter]");
                                            C3425g.f5458a.onAppActive(AnonymousClass1.this.f5463c, C3425g.f5459b);
                                        }
                                    }
                                });
                                return false;
                            } catch (Throwable th2) {
                                C3423e.m7241a().m7244a(th2);
                                if (C3425g.f5458a != null) {
                                    C3425g.f5458a.onAppActive(AnonymousClass1.this.f5463c, C3425g.f5459b);
                                    return false;
                                }
                                return false;
                            }
                        }
                    });
                } catch (Throwable th2) {
                    th = th2;
                    C3423e.m7241a().m7244a(th);
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
    }

    /* renamed from: a */
    public static void m7255a(Context context, Intent intent, boolean z11) {
        new AnonymousClass1(intent, z11, context).start();
    }

    /* renamed from: a */
    public static void m7256a(OnAppActiveListener onAppActiveListener) {
        f5458a = onAppActiveListener;
    }
}
