package cn.fly.verify;

import android.app.Application;
import android.os.Handler;
import android.os.Message;
import cn.fly.FlySDK;
import cn.fly.tools.utils.C2963DH;
import cn.fly.tools.utils.UIHandler;
import cn.fly.verify.OAuthPageEventCallback;
import cn.fly.verify.ResultCallback;
import cn.fly.verify.VerifyResultCallback;
import cn.fly.verify.common.exception.VerifyException;
import cn.fly.verify.datatype.LandUiSettings;
import cn.fly.verify.datatype.UiSettings;
import cn.fly.verify.datatype.VerifyResult;
import cn.fly.verify.p055ui.component.LoginAdapter;
import cn.fly.verify.util.C3098c;
import cn.fly.verify.util.C3100e;
import cn.fly.verify.util.C3105j;
import cn.fly.verify.util.C3106k;
import cn.fly.verify.util.C3107l;
import com.arthenica.ffmpegkit.C4023g;

/* renamed from: cn.fly.verify.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3070l {

    /* renamed from: a */
    private static volatile C3070l f4897a;

    /* renamed from: b */
    private C3080u f4898b;

    /* renamed from: cn.fly.verify.l$5, reason: invalid class name */
    public class AnonymousClass5 extends C3106k.a {

        /* renamed from: a */
        final /* synthetic */ VerifyCallback f4916a;

        /* renamed from: b */
        final /* synthetic */ PageCallback f4917b;

        /* renamed from: c */
        final /* synthetic */ C3080u f4918c;

        @Override // cn.fly.verify.util.C3106k.a
        /* renamed from: a */
        public void mo5627a() throws InterruptedException {
            if (this.f4916a != null) {
                C3069k.m5587a().m5591a(this.f4916a);
            }
            if (this.f4917b != null) {
                if (!C3107l.m5802d()) {
                    UIHandler.sendEmptyMessage(0, new Handler.Callback() { // from class: cn.fly.verify.l.5.1
                        @Override // android.os.Handler.Callback
                        public boolean handleMessage(Message message) {
                            AnonymousClass5.this.f4917b.pageCallback(EnumC3072m.C_AUTHPAGE_NO_NET.m5629a(), C3107l.m5790a("network_unexist", "network unopend"));
                            return false;
                        }
                    });
                }
                C3069k.m5587a().m5590a(this.f4917b);
            }
            C3118v.m5856a("verify" + C3067i.m5558a().m5578g());
            if (C3067i.m5558a().m5578g()) {
                AbstractC3054d<VerifyResult> abstractC3054d = new AbstractC3054d<VerifyResult>() { // from class: cn.fly.verify.l.5.3
                    @Override // cn.fly.verify.AbstractC3054d
                    /* renamed from: a */
                    public void mo5111a(final VerifyException verifyException) {
                        C3118v.m5856a("verify error " + verifyException);
                        final VerifyException inner = verifyException.getInner();
                        UIHandler.sendEmptyMessage(0, new Handler.Callback() { // from class: cn.fly.verify.l.5.3.2
                            @Override // android.os.Handler.Callback
                            public boolean handleMessage(Message message) {
                                if (AnonymousClass5.this.f4916a == null) {
                                    return false;
                                }
                                verifyException.setInner(null);
                                AnonymousClass5 anonymousClass5 = AnonymousClass5.this;
                                C3098c.m5734a(anonymousClass5.f4917b, anonymousClass5.f4916a, verifyException, inner);
                                return false;
                            }
                        });
                        C3120x.m5890b().m5906e(false).m5815a(AnonymousClass5.this.f4918c);
                        C3120x.m5890b().m5906e(false).m5816a(inner);
                    }

                    @Override // cn.fly.verify.AbstractC3054d
                    /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                    public void mo5112a(final VerifyResult verifyResult) {
                        C3118v.m5856a("verify success!");
                        C3105j.m5782b(true);
                        UIHandler.sendEmptyMessage(0, new Handler.Callback() { // from class: cn.fly.verify.l.5.3.1
                            @Override // android.os.Handler.Callback
                            public boolean handleMessage(Message message) {
                                if (AnonymousClass5.this.f4916a.isCanceled()) {
                                    return false;
                                }
                                AnonymousClass5.this.f4916a.onComplete(verifyResult);
                                return false;
                            }
                        });
                        C3120x.m5890b().m5906e(false).m5815a(AnonymousClass5.this.f4918c);
                        C3120x.m5890b().m5906e(false).m5816a(verifyResult);
                    }
                };
                C3120x.m5890b().m5899a(this.f4918c);
                C3120x.m5890b().m5898a(abstractC3054d, this.f4918c);
                return;
            }
            VerifyException verifyException = new VerifyException(EnumC3072m.C_AUTPAGE_OPENED);
            C3080u c3080u = this.f4918c;
            if (c3080u != null) {
                c3080u.m5712a(verifyException, verifyException);
            }
            UIHandler.sendEmptyMessage(0, new Handler.Callback() { // from class: cn.fly.verify.l.5.2
                @Override // android.os.Handler.Callback
                public boolean handleMessage(Message message) {
                    AnonymousClass5.this.f4916a.onFailure(new VerifyException(EnumC3072m.C_AUTPAGE_OPENED.m5629a(), C3107l.m5790a("oauthpage_opened", "oauthpage_opened")));
                    return false;
                }
            });
            C3120x.m5890b().m5906e(false).m5816a(verifyException);
            C3118v.m5856a("auth page not finish ,ignore");
        }

        public AnonymousClass5(VerifyCallback verifyCallback, PageCallback pageCallback, C3080u c3080u) {
            this.f4916a = verifyCallback;
            this.f4917b = pageCallback;
            this.f4918c = c3080u;
        }

        @Override // cn.fly.verify.util.C3106k.a
        /* renamed from: a */
        public void mo5628a(Throwable th) {
            if (th != null) {
                final VerifyException verifyException = new VerifyException(EnumC3072m.C_VERIFY_CATCH);
                VerifyException verifyException2 = new VerifyException(EnumC3072m.INNER_OTHER_EXCEPTION_ERR.m5629a(), C3107l.m5791a(th));
                C3080u c3080u = this.f4918c;
                if (c3080u != null) {
                    c3080u.m5712a(verifyException, verifyException2);
                }
                UIHandler.sendEmptyMessage(0, new Handler.Callback() { // from class: cn.fly.verify.l.5.4
                    @Override // android.os.Handler.Callback
                    public boolean handleMessage(Message message) {
                        C3118v.m5856a("verify error " + verifyException);
                        AnonymousClass5.this.f4916a.onFailure(verifyException);
                        return false;
                    }
                });
                C3120x.m5890b().m5906e(false).m5816a(verifyException2);
            }
        }
    }

    /* renamed from: a */
    public static C3070l m5604a() {
        if (f4897a == null) {
            synchronized (C3070l.class) {
                try {
                    if (f4897a == null) {
                        f4897a = new C3070l();
                    }
                } finally {
                }
            }
        }
        return f4897a;
    }

    /* renamed from: b */
    public void m5621b() {
        C3120x.m5890b().m5902c();
        PageCallback pageCallbackM5603j = C3069k.m5587a().m5603j();
        if (pageCallbackM5603j != null) {
            pageCallbackM5603j.pageCallback(6119151, C3107l.m5790a("call_finish_method", " call finish method"));
        }
    }

    /* renamed from: c */
    public void m5623c() {
        C3120x.m5890b().m5904d();
    }

    @Deprecated
    /* renamed from: d */
    public boolean m5625d() {
        return true;
    }

    /* renamed from: a */
    public void m5608a(int i9) {
        if (i9 <= 0) {
            i9 = 4000;
        }
        C3067i.m5558a().m5559a(i9);
    }

    /* renamed from: b */
    public void m5622b(boolean z9) {
        C3120x.m5890b().m5903c(z9);
    }

    /* renamed from: c */
    public void m5624c(boolean z9) {
        C3120x.m5890b().m5905d(z9);
    }

    private C3070l() {
        m5607e();
    }

    /* renamed from: e */
    private void m5607e() {
        try {
            ((Application) FlySDK.getContext().getApplicationContext()).registerActivityLifecycleCallbacks(ViewOnClickListenerC3046af.m5160a(FlySDK.getContext()));
        } catch (Throwable th) {
            C3118v.m5858a(th, "registerActivityLifecycleCallbacks");
        }
    }

    /* renamed from: a */
    public void m5609a(OAuthPageEventCallback oAuthPageEventCallback) {
        OAuthPageEventCallback.OAuthPageEventResultCallback oAuthPageEventResultCallback = new OAuthPageEventCallback.OAuthPageEventResultCallback();
        if (oAuthPageEventCallback != null) {
            oAuthPageEventCallback.initCallback(oAuthPageEventResultCallback);
        }
        C3069k.m5587a().m5589a(new OAuthPageEventCallback.OAuthPageEventWrapper(oAuthPageEventResultCallback));
    }

    /* renamed from: a */
    public void m5610a(final OperationCallback operationCallback) {
        if (operationCallback == null) {
            return;
        }
        C3120x.m5890b().m5897a(new AbstractC3054d<C3040a>() { // from class: cn.fly.verify.l.2
            @Override // cn.fly.verify.AbstractC3054d
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public void mo5112a(C3040a c3040a) {
                C3105j.m5782b(true);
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

            @Override // cn.fly.verify.AbstractC3054d
            /* renamed from: a */
            public void mo5111a(final VerifyException verifyException) {
                C3118v.m5856a("preVerify error " + verifyException);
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
    public void m5611a(final PageCallback pageCallback, final VerifyCallback verifyCallback) {
        if (verifyCallback == null) {
            return;
        }
        final C3080u c3080u = this.f4898b;
        if (c3080u == null) {
            c3080u = new C3080u(EnumC3065g.VERIFY);
        }
        C3106k.f5066a.execute(new C3106k.a() { // from class: cn.fly.verify.l.4
            @Override // cn.fly.verify.util.C3106k.a
            /* renamed from: a */
            public void mo5627a() {
                C3080u c3080u2 = c3080u;
                if (c3080u2 != null) {
                    c3080u2.m5718a((String) null, (String) null, C4023g.f8162d);
                }
                if (!C2963DH.SyncMtd.isInMainProcess()) {
                    C3118v.m5856a("not main process");
                    VerifyException verifyException = new VerifyException(EnumC3072m.INNER_OTHER_EXCEPTION_ERR.m5629a(), "not main process");
                    final VerifyException verifyException2 = new VerifyException(EnumC3072m.C_VERIFY_CATCH);
                    c3080u.m5712a(verifyException2, verifyException);
                    UIHandler.sendEmptyMessage(0, new Handler.Callback() { // from class: cn.fly.verify.l.4.1
                        @Override // android.os.Handler.Callback
                        public boolean handleMessage(Message message) {
                            C3118v.m5856a("verify error " + verifyException2);
                            verifyCallback.onFailure(verifyException2);
                            return false;
                        }
                    });
                    return;
                }
                int iM5543h = C3063e.m5543h();
                C3118v.m5856a("verifyWay " + iM5543h);
                if (iM5543h == 0) {
                    c3080u.m5723b(0);
                    C3070l.this.m5606a(c3080u, pageCallback, verifyCallback);
                    return;
                }
                Object objM5817b = C3120x.m5890b().m5906e(true).m5817b();
                Object objM5814a = C3120x.m5890b().m5906e(false).m5814a();
                if (objM5817b == null && objM5814a == null) {
                    c3080u.m5723b(0);
                } else {
                    c3080u.m5723b(1);
                    c3080u.m5718a((String) null, (String) null, "end_wait");
                }
                C3070l.this.m5606a(c3080u, pageCallback, verifyCallback);
            }

            @Override // cn.fly.verify.util.C3106k.a
            /* renamed from: a */
            public void mo5628a(Throwable th) {
                EnumC3072m enumC3072m = EnumC3072m.C_VERIFY_CATCH;
                final VerifyException verifyException = new VerifyException(enumC3072m);
                VerifyException verifyException2 = new VerifyException(enumC3072m.m5629a(), C3107l.m5791a(th));
                C3080u c3080u2 = c3080u;
                if (c3080u2 != null) {
                    c3080u2.m5712a(verifyException, verifyException2);
                }
                UIHandler.sendEmptyMessage(0, new Handler.Callback() { // from class: cn.fly.verify.l.4.2
                    @Override // android.os.Handler.Callback
                    public boolean handleMessage(Message message) {
                        verifyCallback.onFailure(verifyException);
                        return false;
                    }
                });
                C3120x.m5890b().m5906e(false).m5815a(c3080u);
                C3120x.m5890b().m5906e(false).m5816a(verifyException2);
            }
        });
    }

    /* renamed from: a */
    public void m5612a(ResultCallback<Void> resultCallback) {
        ResultCallback.C3033b<Void> c3033b = new ResultCallback.C3033b<>();
        if (resultCallback != null) {
            resultCallback.initCallback(c3033b);
        }
        final ResultCallback.C3032a c3032a = new ResultCallback.C3032a(c3033b);
        m5610a(new OperationCallback() { // from class: cn.fly.verify.l.1
            @Override // cn.fly.verify.OperationCallback
            public void onComplete(Object obj) {
                ResultCallback.InterfaceC3034c<R> interfaceC3034c = c3032a.f4455a;
                if (interfaceC3034c != 0) {
                    interfaceC3034c.m5064a(null);
                }
            }

            @Override // cn.fly.verify.OperationCallback
            public void onFailure(VerifyException verifyException) {
                ResultCallback.InterfaceC3035d interfaceC3035d = c3032a.f4456b;
                if (interfaceC3035d != null) {
                    interfaceC3035d.m5065a(verifyException);
                }
            }
        });
    }

    /* renamed from: a */
    public void m5613a(VerifyCallback verifyCallback) {
        m5611a(null, verifyCallback);
    }

    /* renamed from: a */
    public void m5614a(VerifyResultCallback verifyResultCallback) {
        VerifyResultCallback.C3038c c3038c = new VerifyResultCallback.C3038c();
        if (verifyResultCallback != null) {
            verifyResultCallback.initCallback(c3038c);
        }
        final VerifyResultCallback.C3039d c3039d = new VerifyResultCallback.C3039d(c3038c);
        m5613a(new VerifyCallback() { // from class: cn.fly.verify.l.3
            @Override // cn.fly.verify.OperationCallback
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onComplete(VerifyResult verifyResult) {
                ResultCallback.InterfaceC3034c<R> interfaceC3034c = c3039d.f4455a;
                if (interfaceC3034c != 0) {
                    interfaceC3034c.m5064a(verifyResult);
                }
            }

            @Override // cn.fly.verify.OperationCallback
            public void onFailure(VerifyException verifyException) {
                ResultCallback.InterfaceC3035d interfaceC3035d = c3039d.f4456b;
                if (interfaceC3035d != null) {
                    interfaceC3035d.m5065a(verifyException);
                }
            }

            @Override // cn.fly.verify.VerifyCallback
            public void onOtherLogin() {
                VerifyResultCallback.InterfaceC3037b interfaceC3037b = c3039d.f4461c;
                if (interfaceC3037b != null) {
                    interfaceC3037b.m5067a();
                }
            }

            @Override // cn.fly.verify.VerifyCallback
            public void onUserCanceled() {
                VerifyResultCallback.InterfaceC3036a interfaceC3036a = c3039d.f4462d;
                if (interfaceC3036a != null) {
                    interfaceC3036a.m5066a();
                }
            }
        });
    }

    /* renamed from: a */
    public void m5615a(LandUiSettings landUiSettings) {
        C3118v.m5856a("Set customized LandUiSettings");
        C3067i.m5558a().m5562a(landUiSettings);
    }

    /* renamed from: a */
    public void m5616a(UiSettings uiSettings) {
        C3118v.m5856a("Set customized uiSettings");
        C3067i.m5558a().m5563a(uiSettings);
    }

    /* renamed from: a */
    public void m5617a(C3080u c3080u) {
        this.f4898b = c3080u;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m5606a(C3080u c3080u, PageCallback pageCallback, VerifyCallback verifyCallback) {
        C3100e.m5740a(new AnonymousClass5(verifyCallback, pageCallback, c3080u), c3080u);
    }

    /* renamed from: a */
    public void m5618a(Class<? extends LoginAdapter> cls) {
        C3067i.m5558a().m5564a(cls);
    }

    /* renamed from: a */
    public void m5619a(String str) {
        C3067i.m5558a().m5565a(str);
    }

    /* renamed from: a */
    public void m5620a(boolean z9) {
        C3120x.m5890b().m5901b(z9);
    }
}
