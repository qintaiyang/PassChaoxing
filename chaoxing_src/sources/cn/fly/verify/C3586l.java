package cn.fly.verify;

import android.app.Application;
import android.os.Handler;
import android.os.Message;
import cn.fly.FlySDK;
import cn.fly.tools.utils.C3479DH;
import cn.fly.tools.utils.UIHandler;
import cn.fly.verify.OAuthPageEventCallback;
import cn.fly.verify.ResultCallback;
import cn.fly.verify.VerifyResultCallback;
import cn.fly.verify.common.exception.VerifyException;
import cn.fly.verify.datatype.LandUiSettings;
import cn.fly.verify.datatype.UiSettings;
import cn.fly.verify.datatype.VerifyResult;
import cn.fly.verify.p088ui.component.LoginAdapter;
import cn.fly.verify.util.C3614c;
import cn.fly.verify.util.C3616e;
import cn.fly.verify.util.C3621j;
import cn.fly.verify.util.C3622k;
import cn.fly.verify.util.C3623l;

/* renamed from: cn.fly.verify.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3586l {

    /* renamed from: a */
    private static volatile C3586l f6604a;

    /* renamed from: b */
    private C3596u f6605b;

    /* renamed from: cn.fly.verify.l$5, reason: invalid class name */
    public class AnonymousClass5 extends C3622k.a {

        /* renamed from: a */
        final /* synthetic */ VerifyCallback f6623a;

        /* renamed from: b */
        final /* synthetic */ PageCallback f6624b;

        /* renamed from: c */
        final /* synthetic */ C3596u f6625c;

        @Override // cn.fly.verify.util.C3622k.a
        /* renamed from: a */
        public void mo8918a() throws InterruptedException {
            if (this.f6623a != null) {
                C3585k.m8878a().m8882a(this.f6623a);
            }
            if (this.f6624b != null) {
                if (!C3623l.m9093d()) {
                    UIHandler.sendEmptyMessage(0, new Handler.Callback() { // from class: cn.fly.verify.l.5.1
                        @Override // android.os.Handler.Callback
                        public boolean handleMessage(Message message) {
                            AnonymousClass5.this.f6624b.pageCallback(EnumC3588m.C_AUTHPAGE_NO_NET.m8920a(), C3623l.m9081a("network_unexist", "network unopend"));
                            return false;
                        }
                    });
                }
                C3585k.m8878a().m8881a(this.f6624b);
            }
            C3634v.m9147a("verify" + C3583i.m8849a().m8869g());
            if (C3583i.m8849a().m8869g()) {
                AbstractC3570d<VerifyResult> abstractC3570d = new AbstractC3570d<VerifyResult>() { // from class: cn.fly.verify.l.5.3
                    @Override // cn.fly.verify.AbstractC3570d
                    /* renamed from: a */
                    public void mo8402a(final VerifyException verifyException) {
                        C3634v.m9147a("verify error " + verifyException);
                        final VerifyException inner = verifyException.getInner();
                        UIHandler.sendEmptyMessage(0, new Handler.Callback() { // from class: cn.fly.verify.l.5.3.2
                            @Override // android.os.Handler.Callback
                            public boolean handleMessage(Message message) {
                                if (AnonymousClass5.this.f6623a == null) {
                                    return false;
                                }
                                verifyException.setInner(null);
                                AnonymousClass5 anonymousClass5 = AnonymousClass5.this;
                                C3614c.m9025a(anonymousClass5.f6624b, anonymousClass5.f6623a, verifyException, inner);
                                return false;
                            }
                        });
                        C3636x.m9181b().m9197e(false).m9106a(AnonymousClass5.this.f6625c);
                        C3636x.m9181b().m9197e(false).m9107a(inner);
                    }

                    @Override // cn.fly.verify.AbstractC3570d
                    /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                    public void mo8403a(final VerifyResult verifyResult) {
                        C3634v.m9147a("verify success!");
                        C3621j.m9073b(true);
                        UIHandler.sendEmptyMessage(0, new Handler.Callback() { // from class: cn.fly.verify.l.5.3.1
                            @Override // android.os.Handler.Callback
                            public boolean handleMessage(Message message) {
                                if (AnonymousClass5.this.f6623a.isCanceled()) {
                                    return false;
                                }
                                AnonymousClass5.this.f6623a.onComplete(verifyResult);
                                return false;
                            }
                        });
                        C3636x.m9181b().m9197e(false).m9106a(AnonymousClass5.this.f6625c);
                        C3636x.m9181b().m9197e(false).m9107a(verifyResult);
                    }
                };
                C3636x.m9181b().m9190a(this.f6625c);
                C3636x.m9181b().m9189a(abstractC3570d, this.f6625c);
                return;
            }
            VerifyException verifyException = new VerifyException(EnumC3588m.C_AUTPAGE_OPENED);
            C3596u c3596u = this.f6625c;
            if (c3596u != null) {
                c3596u.m9003a(verifyException, verifyException);
            }
            UIHandler.sendEmptyMessage(0, new Handler.Callback() { // from class: cn.fly.verify.l.5.2
                @Override // android.os.Handler.Callback
                public boolean handleMessage(Message message) {
                    AnonymousClass5.this.f6623a.onFailure(new VerifyException(EnumC3588m.C_AUTPAGE_OPENED.m8920a(), C3623l.m9081a("oauthpage_opened", "oauthpage_opened")));
                    return false;
                }
            });
            C3636x.m9181b().m9197e(false).m9107a(verifyException);
            C3634v.m9147a("auth page not finish ,ignore");
        }

        public AnonymousClass5(VerifyCallback verifyCallback, PageCallback pageCallback, C3596u c3596u) {
            this.f6623a = verifyCallback;
            this.f6624b = pageCallback;
            this.f6625c = c3596u;
        }

        @Override // cn.fly.verify.util.C3622k.a
        /* renamed from: a */
        public void mo8919a(Throwable th2) {
            if (th2 != null) {
                final VerifyException verifyException = new VerifyException(EnumC3588m.C_VERIFY_CATCH);
                VerifyException verifyException2 = new VerifyException(EnumC3588m.INNER_OTHER_EXCEPTION_ERR.m8920a(), C3623l.m9082a(th2));
                C3596u c3596u = this.f6625c;
                if (c3596u != null) {
                    c3596u.m9003a(verifyException, verifyException2);
                }
                UIHandler.sendEmptyMessage(0, new Handler.Callback() { // from class: cn.fly.verify.l.5.4
                    @Override // android.os.Handler.Callback
                    public boolean handleMessage(Message message) {
                        C3634v.m9147a("verify error " + verifyException);
                        AnonymousClass5.this.f6623a.onFailure(verifyException);
                        return false;
                    }
                });
                C3636x.m9181b().m9197e(false).m9107a(verifyException2);
            }
        }
    }

    /* renamed from: a */
    public static C3586l m8895a() {
        if (f6604a == null) {
            synchronized (C3586l.class) {
                try {
                    if (f6604a == null) {
                        f6604a = new C3586l();
                    }
                } finally {
                }
            }
        }
        return f6604a;
    }

    /* renamed from: b */
    public void m8912b() {
        C3636x.m9181b().m9193c();
        PageCallback pageCallbackM8894j = C3585k.m8878a().m8894j();
        if (pageCallbackM8894j != null) {
            pageCallbackM8894j.pageCallback(6119151, C3623l.m9081a("call_finish_method", " call finish method"));
        }
    }

    /* renamed from: c */
    public void m8914c() {
        C3636x.m9181b().m9195d();
    }

    @Deprecated
    /* renamed from: d */
    public boolean m8916d() {
        return true;
    }

    /* renamed from: a */
    public void m8899a(int i11) {
        if (i11 <= 0) {
            i11 = 4000;
        }
        C3583i.m8849a().m8850a(i11);
    }

    /* renamed from: b */
    public void m8913b(boolean z11) {
        C3636x.m9181b().m9194c(z11);
    }

    /* renamed from: c */
    public void m8915c(boolean z11) {
        C3636x.m9181b().m9196d(z11);
    }

    private C3586l() {
        m8898e();
    }

    /* renamed from: e */
    private void m8898e() {
        try {
            ((Application) FlySDK.getContext().getApplicationContext()).registerActivityLifecycleCallbacks(ViewOnClickListenerC3562af.m8451a(FlySDK.getContext()));
        } catch (Throwable th2) {
            C3634v.m9149a(th2, "registerActivityLifecycleCallbacks");
        }
    }

    /* renamed from: a */
    public void m8900a(OAuthPageEventCallback oAuthPageEventCallback) {
        OAuthPageEventCallback.OAuthPageEventResultCallback oAuthPageEventResultCallback = new OAuthPageEventCallback.OAuthPageEventResultCallback();
        if (oAuthPageEventCallback != null) {
            oAuthPageEventCallback.initCallback(oAuthPageEventResultCallback);
        }
        C3585k.m8878a().m8880a(new OAuthPageEventCallback.OAuthPageEventWrapper(oAuthPageEventResultCallback));
    }

    /* renamed from: a */
    public void m8901a(final OperationCallback operationCallback) {
        if (operationCallback == null) {
            return;
        }
        C3636x.m9181b().m9188a(new AbstractC3570d<C3556a>() { // from class: cn.fly.verify.l.2
            @Override // cn.fly.verify.AbstractC3570d
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public void mo8403a(C3556a c3556a) {
                C3621j.m9073b(true);
                UIHandler.sendEmptyMessage(0, new Handler.Callback() { // from class: cn.fly.verify.l.2.1
                    @Override // android.os.Handler.Callback
                    public boolean handleMessage(Message message) {
                        if (operationCallback.isCanceled()) {
                            return false;
                        }
                        operationCallback.onComplete(null);
                        return false;
                    }
                });
            }

            @Override // cn.fly.verify.AbstractC3570d
            /* renamed from: a */
            public void mo8402a(final VerifyException verifyException) {
                C3634v.m9147a("preVerify error " + verifyException);
                UIHandler.sendEmptyMessage(0, new Handler.Callback() { // from class: cn.fly.verify.l.2.2
                    @Override // android.os.Handler.Callback
                    public boolean handleMessage(Message message) {
                        if (operationCallback.isCanceled()) {
                            return false;
                        }
                        operationCallback.onFailure(verifyException);
                        return false;
                    }
                });
            }
        });
    }

    /* renamed from: a */
    public void m8902a(final PageCallback pageCallback, final VerifyCallback verifyCallback) {
        if (verifyCallback == null) {
            return;
        }
        final C3596u c3596u = this.f6605b;
        if (c3596u == null) {
            c3596u = new C3596u(EnumC3581g.VERIFY);
        }
        C3622k.f6773a.execute(new C3622k.a() { // from class: cn.fly.verify.l.4
            @Override // cn.fly.verify.util.C3622k.a
            /* renamed from: a */
            public void mo8918a() {
                C3596u c3596u2 = c3596u;
                if (c3596u2 != null) {
                    c3596u2.m9009a((String) null, (String) null, "start");
                }
                if (!C3479DH.SyncMtd.isInMainProcess()) {
                    C3634v.m9147a("not main process");
                    VerifyException verifyException = new VerifyException(EnumC3588m.INNER_OTHER_EXCEPTION_ERR.m8920a(), "not main process");
                    final VerifyException verifyException2 = new VerifyException(EnumC3588m.C_VERIFY_CATCH);
                    c3596u.m9003a(verifyException2, verifyException);
                    UIHandler.sendEmptyMessage(0, new Handler.Callback() { // from class: cn.fly.verify.l.4.1
                        @Override // android.os.Handler.Callback
                        public boolean handleMessage(Message message) {
                            C3634v.m9147a("verify error " + verifyException2);
                            verifyCallback.onFailure(verifyException2);
                            return false;
                        }
                    });
                    return;
                }
                int iM8834h = C3579e.m8834h();
                C3634v.m9147a("verifyWay " + iM8834h);
                if (iM8834h == 0) {
                    c3596u.m9014b(0);
                    C3586l.this.m8897a(c3596u, pageCallback, verifyCallback);
                    return;
                }
                Object objM9108b = C3636x.m9181b().m9197e(true).m9108b();
                Object objM9105a = C3636x.m9181b().m9197e(false).m9105a();
                if (objM9108b == null && objM9105a == null) {
                    c3596u.m9014b(0);
                } else {
                    c3596u.m9014b(1);
                    c3596u.m9009a((String) null, (String) null, "end_wait");
                }
                C3586l.this.m8897a(c3596u, pageCallback, verifyCallback);
            }

            @Override // cn.fly.verify.util.C3622k.a
            /* renamed from: a */
            public void mo8919a(Throwable th2) {
                EnumC3588m enumC3588m = EnumC3588m.C_VERIFY_CATCH;
                final VerifyException verifyException = new VerifyException(enumC3588m);
                VerifyException verifyException2 = new VerifyException(enumC3588m.m8920a(), C3623l.m9082a(th2));
                C3596u c3596u2 = c3596u;
                if (c3596u2 != null) {
                    c3596u2.m9003a(verifyException, verifyException2);
                }
                UIHandler.sendEmptyMessage(0, new Handler.Callback() { // from class: cn.fly.verify.l.4.2
                    @Override // android.os.Handler.Callback
                    public boolean handleMessage(Message message) {
                        verifyCallback.onFailure(verifyException);
                        return false;
                    }
                });
                C3636x.m9181b().m9197e(false).m9106a(c3596u);
                C3636x.m9181b().m9197e(false).m9107a(verifyException2);
            }
        });
    }

    /* renamed from: a */
    public void m8903a(ResultCallback<Void> resultCallback) {
        ResultCallback.C3549b<Void> c3549b = new ResultCallback.C3549b<>();
        if (resultCallback != null) {
            resultCallback.initCallback(c3549b);
        }
        final ResultCallback.C3548a c3548a = new ResultCallback.C3548a(c3549b);
        m8901a(new OperationCallback() { // from class: cn.fly.verify.l.1
            @Override // cn.fly.verify.OperationCallback
            public void onComplete(Object obj) {
                ResultCallback.InterfaceC3550c<R> interfaceC3550c = c3548a.f6162a;
                if (interfaceC3550c != 0) {
                    interfaceC3550c.m8355a(null);
                }
            }

            @Override // cn.fly.verify.OperationCallback
            public void onFailure(VerifyException verifyException) {
                ResultCallback.InterfaceC3551d interfaceC3551d = c3548a.f6163b;
                if (interfaceC3551d != null) {
                    interfaceC3551d.m8356a(verifyException);
                }
            }
        });
    }

    /* renamed from: a */
    public void m8904a(VerifyCallback verifyCallback) {
        m8902a(null, verifyCallback);
    }

    /* renamed from: a */
    public void m8905a(VerifyResultCallback verifyResultCallback) {
        VerifyResultCallback.C3554c c3554c = new VerifyResultCallback.C3554c();
        if (verifyResultCallback != null) {
            verifyResultCallback.initCallback(c3554c);
        }
        final VerifyResultCallback.C3555d c3555d = new VerifyResultCallback.C3555d(c3554c);
        m8904a(new VerifyCallback() { // from class: cn.fly.verify.l.3
            @Override // cn.fly.verify.OperationCallback
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onComplete(VerifyResult verifyResult) {
                ResultCallback.InterfaceC3550c<R> interfaceC3550c = c3555d.f6162a;
                if (interfaceC3550c != 0) {
                    interfaceC3550c.m8355a(verifyResult);
                }
            }

            @Override // cn.fly.verify.OperationCallback
            public void onFailure(VerifyException verifyException) {
                ResultCallback.InterfaceC3551d interfaceC3551d = c3555d.f6163b;
                if (interfaceC3551d != null) {
                    interfaceC3551d.m8356a(verifyException);
                }
            }

            @Override // cn.fly.verify.VerifyCallback
            public void onOtherLogin() {
                VerifyResultCallback.InterfaceC3553b interfaceC3553b = c3555d.f6168c;
                if (interfaceC3553b != null) {
                    interfaceC3553b.m8358a();
                }
            }

            @Override // cn.fly.verify.VerifyCallback
            public void onUserCanceled() {
                VerifyResultCallback.InterfaceC3552a interfaceC3552a = c3555d.f6169d;
                if (interfaceC3552a != null) {
                    interfaceC3552a.m8357a();
                }
            }
        });
    }

    /* renamed from: a */
    public void m8906a(LandUiSettings landUiSettings) {
        C3634v.m9147a("Set customized LandUiSettings");
        C3583i.m8849a().m8853a(landUiSettings);
    }

    /* renamed from: a */
    public void m8907a(UiSettings uiSettings) {
        C3634v.m9147a("Set customized uiSettings");
        C3583i.m8849a().m8854a(uiSettings);
    }

    /* renamed from: a */
    public void m8908a(C3596u c3596u) {
        this.f6605b = c3596u;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m8897a(C3596u c3596u, PageCallback pageCallback, VerifyCallback verifyCallback) {
        C3616e.m9031a(new AnonymousClass5(verifyCallback, pageCallback, c3596u), c3596u);
    }

    /* renamed from: a */
    public void m8909a(Class<? extends LoginAdapter> cls) {
        C3583i.m8849a().m8855a(cls);
    }

    /* renamed from: a */
    public void m8910a(String str) {
        C3583i.m8849a().m8856a(str);
    }

    /* renamed from: a */
    public void m8911a(boolean z11) {
        C3636x.m9181b().m9192b(z11);
    }
}
