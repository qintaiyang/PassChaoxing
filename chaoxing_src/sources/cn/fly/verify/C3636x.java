package cn.fly.verify;

import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import cn.fly.FlySDK;
import cn.fly.tools.utils.C3479DH;
import cn.fly.tools.utils.UIHandler;
import cn.fly.verify.C3566aj;
import cn.fly.verify.common.exception.VerifyException;
import cn.fly.verify.datatype.VerifyResult;
import cn.fly.verify.util.C3615d;
import cn.fly.verify.util.C3616e;
import cn.fly.verify.util.C3621j;
import cn.fly.verify.util.C3622k;
import cn.fly.verify.util.C3623l;
import cn.fly.verify.util.C3624m;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: cn.fly.verify.x */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3636x {

    /* renamed from: a */
    private static volatile C3636x f6820a;

    /* renamed from: b */
    private AtomicBoolean f6821b;

    /* renamed from: c */
    private volatile boolean f6822c = true;

    /* renamed from: d */
    private AbstractC3635w f6823d;

    /* renamed from: e */
    private C3596u f6824e;

    /* renamed from: f */
    private C3624m f6825f;

    /* renamed from: g */
    private C3624m f6826g;

    /* renamed from: d */
    public void m9195d() {
        List<AbstractC3635w> listM9185e = m9185e();
        if (listM9185e.isEmpty()) {
            return;
        }
        Iterator<AbstractC3635w> it = listM9185e.iterator();
        while (it.hasNext()) {
            it.next().mo8397c();
        }
    }

    /* renamed from: e */
    public C3624m m9197e(boolean z11) {
        if (z11) {
            if (this.f6825f == null) {
                this.f6825f = new C3624m("preVerify");
            }
            return this.f6825f;
        }
        if (this.f6826g == null) {
            this.f6826g = new C3624m("verify");
        }
        return this.f6826g;
    }

    /* renamed from: b */
    public static C3636x m9181b() {
        if (f6820a == null) {
            synchronized (C3636x.class) {
                try {
                    if (f6820a == null) {
                        f6820a = new C3636x();
                    }
                } finally {
                }
            }
        }
        return f6820a;
    }

    /* renamed from: e */
    private List<AbstractC3635w> m9185e() {
        ArrayList arrayList = new ArrayList();
        String strM8872j = C3583i.m8849a().m8872j();
        if (TextUtils.isEmpty(strM8872j) || "UNKNOWN".equals(strM8872j)) {
            arrayList.add(C3558ab.m8390d());
            arrayList.add(C3559ac.m8410d());
            arrayList.add(C3560ad.m8436d());
            return arrayList;
        }
        AbstractC3635w abstractC3635w = this.f6823d;
        if (abstractC3635w != null) {
            arrayList.add(abstractC3635w);
        }
        return arrayList;
    }

    /* renamed from: a */
    public C3596u m9187a() {
        return this.f6824e;
    }

    /* renamed from: c */
    public void m9193c() {
        C3634v.m9147a("Start finishOAuthPage.");
        List<AbstractC3635w> listM9185e = m9185e();
        if (listM9185e.isEmpty()) {
            return;
        }
        Iterator<AbstractC3635w> it = listM9185e.iterator();
        while (it.hasNext()) {
            it.next().mo8396b();
        }
    }

    /* renamed from: d */
    public void m9196d(boolean z11) {
        C3634v.m9147a("DebugMode is " + z11);
        C3583i.m8849a().m8868f(z11);
    }

    private C3636x() {
    }

    /* renamed from: b */
    private void m9182b(final AbstractC3570d<VerifyResult> abstractC3570d, C3596u c3596u) throws InterruptedException {
        final VerifyException verifyExceptionM8770a = C3568b.m8770a();
        if (verifyExceptionM8770a != null) {
            UIHandler.sendEmptyMessage(0, new Handler.Callback() { // from class: cn.fly.verify.x.6
                @Override // android.os.Handler.Callback
                public boolean handleMessage(Message message) {
                    abstractC3570d.mo8402a(verifyExceptionM8770a);
                    return false;
                }
            });
            m9181b().m9197e(false).m9107a(verifyExceptionM8770a);
            return;
        }
        if (C3583i.m8849a().m8858b() != null) {
            String strM8377h = C3583i.m8849a().m8858b().m8377h();
            if (!TextUtils.isEmpty(strM8377h)) {
                String strM9090c = C3623l.m9090c();
                if (!strM8377h.equals(strM9090c) && !"UNKNOWN".equals(strM9090c)) {
                    C3583i.m8849a().m8852a((C3556a) null);
                }
            }
        }
        C3566aj c3566ajM8816a = C3579e.m8816a(c3596u);
        if (c3566ajM8816a == null) {
            C3589n.m8928a(2);
            c3566ajM8816a = C3579e.m8816a(c3596u);
            if (c3566ajM8816a == null) {
                final VerifyException verifyException = new VerifyException(EnumC3588m.C_CONFIG_ERROR);
                verifyException.setExtraDesc("has retry");
                VerifyException verifyException2 = new VerifyException(EnumC3588m.INNER_NO_INIT_RETRY);
                if (c3596u != null) {
                    c3596u.m9003a(verifyException, verifyException2);
                }
                UIHandler.sendEmptyMessage(0, new Handler.Callback() { // from class: cn.fly.verify.x.7
                    @Override // android.os.Handler.Callback
                    public boolean handleMessage(Message message) {
                        abstractC3570d.mo8402a(verifyException);
                        return false;
                    }
                });
                m9181b().m9197e(false).m9107a(verifyException2);
                return;
            }
        }
        int iM9026a = C3615d.m9026a();
        if (iM9026a == 10 && C3583i.m8849a().m8858b() != null) {
            iM9026a = C3615d.m9027a(C3583i.m8849a().m8858b().m8377h());
        }
        int i11 = iM9026a;
        if (i11 == 10) {
            final VerifyException verifyException3 = new VerifyException(EnumC3588m.C_UNSUPPORTED_OPERATOR);
            verifyException3.setExtraDesc("unknown operator");
            VerifyException verifyException4 = new VerifyException(EnumC3588m.INNER_UNKNOWN_OPERATOR);
            if (c3596u != null) {
                c3596u.m9003a(verifyException3, verifyException4);
            }
            UIHandler.sendEmptyMessage(0, new Handler.Callback() { // from class: cn.fly.verify.x.8
                @Override // android.os.Handler.Callback
                public boolean handleMessage(Message message) {
                    abstractC3570d.mo8402a(verifyException3);
                    return false;
                }
            });
            m9181b().m9197e(false).m9107a(verifyException4);
            return;
        }
        if (c3596u != null) {
            c3596u.m9009a(C3623l.m9079a(i11), (String) null, "get_cc");
        }
        C3566aj.a aVarM8763a = c3566ajM8816a.m8763a(i11);
        if (aVarM8763a == null) {
            final VerifyException verifyException5 = new VerifyException(EnumC3588m.C_UNSUPPORTED_OPERATOR);
            verifyException5.setExtraDesc("no operator config");
            VerifyException verifyException6 = new VerifyException(EnumC3588m.INNER_NO_OPERATOR_CONFIG);
            if (c3596u != null) {
                c3596u.m9004a(verifyException5, verifyException6, C3623l.m9079a(i11));
            }
            UIHandler.sendEmptyMessage(0, new Handler.Callback() { // from class: cn.fly.verify.x.9
                @Override // android.os.Handler.Callback
                public boolean handleMessage(Message message) {
                    abstractC3570d.mo8402a(verifyException5);
                    return false;
                }
            });
            m9181b().m9197e(false).m9107a(verifyException6);
            return;
        }
        if (TextUtils.isEmpty(aVarM8763a.f6502b) || TextUtils.isEmpty(aVarM8763a.f6503c)) {
            final VerifyException verifyException7 = new VerifyException(EnumC3588m.C_APPID_NULL);
            if (c3596u != null) {
                c3596u.m9004a(verifyException7, verifyException7, C3623l.m9079a(i11));
            }
            UIHandler.sendEmptyMessage(0, new Handler.Callback() { // from class: cn.fly.verify.x.10
                @Override // android.os.Handler.Callback
                public boolean handleMessage(Message message) {
                    abstractC3570d.mo8402a(verifyException7);
                    return false;
                }
            });
            m9181b().m9197e(false).m9107a(verifyException7);
            return;
        }
        if (c3596u != null) {
            c3596u.m9002a(aVarM8763a.f6504d);
            c3596u.m9009a(C3623l.m9079a(i11), aVarM8763a.f6502b, "get_ci");
        }
        AbstractC3635w abstractC3635wM8848a = C3582h.m8848a(i11, aVarM8763a.f6502b, aVarM8763a.f6503c, aVarM8763a.f6504d, aVarM8763a.f6505e, aVarM8763a.f6506f, c3596u);
        this.f6823d = abstractC3635wM8848a;
        m9170a(abstractC3570d, abstractC3635wM8848a, c3596u);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public int m9186f() {
        int i11;
        boolean zM9092c = C3623l.m9092c(FlySDK.getContext());
        int i12 = 0;
        if (C3623l.m9096g() > -1) {
            i11 = 1;
        } else {
            i11 = 0;
        }
        if (zM9092c) {
            i12 = 10;
        }
        return i12 + i11;
    }

    /* renamed from: c */
    public void m9194c(boolean z11) {
        C3634v.m9147a("otherLoginAutoFinishOAuthPage" + z11);
        C3583i.m8849a().m8866e(z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m9183b(final AbstractC3570d<C3556a> abstractC3570d, final AbstractC3635w abstractC3635w, final C3596u c3596u) {
        C3634v.m9147a("doPreVerifyFromCarrier");
        if (abstractC3635w != null) {
            abstractC3635w.m9158a(new AbstractC3570d<C3556a>() { // from class: cn.fly.verify.x.3
                @Override // cn.fly.verify.AbstractC3570d
                /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                public void mo8403a(C3556a c3556a) {
                    C3636x.this.m9168a(c3556a, abstractC3635w, (AbstractC3570d<C3556a>) abstractC3570d, c3596u);
                    C3596u c3596u2 = c3596u;
                    if (c3596u2 == null || c3596u2.m8998a() == null || c3596u.m8998a() != EnumC3581g.PREVERIFY) {
                        return;
                    }
                    C3596u c3596u3 = c3596u;
                    AbstractC3635w abstractC3635w2 = abstractC3635w;
                    c3596u3.m9008a(abstractC3635w2.f6800i, abstractC3635w2.f6793b);
                }

                @Override // cn.fly.verify.AbstractC3570d
                /* renamed from: a */
                public void mo8402a(VerifyException verifyException) {
                    EnumC3588m enumC3588mM8999a;
                    C3596u c3596u2 = c3596u;
                    if (c3596u2 == null || c3596u2.m8998a() == null || c3596u.m8998a() != EnumC3581g.PREVERIFY) {
                        enumC3588mM8999a = null;
                    } else {
                        C3596u c3596u3 = c3596u;
                        AbstractC3635w abstractC3635w2 = abstractC3635w;
                        enumC3588mM8999a = c3596u3.m8999a(abstractC3635w2.f6800i, abstractC3635w2.f6793b, verifyException);
                    }
                    C3636x.this.m9171a(enumC3588mM8999a, abstractC3635w, (AbstractC3570d<C3556a>) abstractC3570d);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m9168a(C3556a c3556a, AbstractC3635w abstractC3635w, AbstractC3570d<C3556a> abstractC3570d, C3596u c3596u) {
        C3621j.m9073b(true);
        C3583i.m8849a().m8852a(c3556a);
        if (abstractC3570d != null) {
            abstractC3570d.mo8403a((AbstractC3570d<C3556a>) c3556a);
        }
    }

    /* renamed from: b */
    public void m9192b(boolean z11) {
        C3634v.m9147a("autoFinishOAuthPage" + z11);
        C3583i.m8849a().m8864d(z11);
    }

    /* renamed from: a */
    public void m9188a(final AbstractC3570d<C3556a> abstractC3570d) {
        final C3596u c3596u = new C3596u(EnumC3581g.PREVERIFY);
        C3622k.f6773a.execute(new C3622k.a() { // from class: cn.fly.verify.x.1
            @Override // cn.fly.verify.util.C3622k.a
            /* renamed from: a */
            public void mo8918a() {
                C3596u c3596u2 = c3596u;
                if (c3596u2 != null) {
                    c3596u2.m9009a((String) null, (String) null, "start");
                }
                final VerifyException verifyExceptionM8770a = C3568b.m8770a();
                if (verifyExceptionM8770a != null) {
                    C3596u c3596u3 = c3596u;
                    if (c3596u3 != null) {
                        c3596u3.m9003a(verifyExceptionM8770a, verifyExceptionM8770a);
                    }
                    UIHandler.sendEmptyMessage(0, new Handler.Callback() { // from class: cn.fly.verify.x.1.1
                        @Override // android.os.Handler.Callback
                        public boolean handleMessage(Message message) {
                            AbstractC3570d abstractC3570d2 = abstractC3570d;
                            if (abstractC3570d2 == null) {
                                return false;
                            }
                            abstractC3570d2.mo8402a(verifyExceptionM8770a);
                            return false;
                        }
                    });
                    return;
                }
                if (!C3479DH.SyncMtd.isInMainProcess()) {
                    C3634v.m9147a("not main process");
                    VerifyException verifyException = new VerifyException(EnumC3588m.INNER_OTHER_EXCEPTION_ERR.m8920a(), "not main process");
                    final VerifyException verifyException2 = new VerifyException(EnumC3588m.C_PREVERIFY_CATCH);
                    c3596u.m9003a(verifyException2, verifyException);
                    UIHandler.sendEmptyMessage(0, new Handler.Callback() { // from class: cn.fly.verify.x.1.2
                        @Override // android.os.Handler.Callback
                        public boolean handleMessage(Message message) {
                            AbstractC3570d abstractC3570d2 = abstractC3570d;
                            if (abstractC3570d2 == null) {
                                return false;
                            }
                            abstractC3570d2.mo8402a(verifyException2);
                            return false;
                        }
                    });
                    return;
                }
                int iM8833g = C3579e.m8833g();
                C3634v.m9147a("preVerifyWay " + iM8833g);
                AbstractC3570d<C3556a> abstractC3570d2 = new AbstractC3570d<C3556a>() { // from class: cn.fly.verify.x.1.3
                    @Override // cn.fly.verify.AbstractC3570d
                    /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                    public void mo8403a(C3556a c3556a) {
                        AbstractC3570d abstractC3570d3 = abstractC3570d;
                        if (abstractC3570d3 != null) {
                            abstractC3570d3.mo8403a((AbstractC3570d) c3556a);
                        }
                        C3636x.this.m9197e(true).m9106a(c3596u);
                        C3636x.this.m9197e(true).m9107a(c3556a);
                    }

                    @Override // cn.fly.verify.AbstractC3570d
                    /* renamed from: a */
                    public void mo8402a(VerifyException verifyException3) {
                        AbstractC3570d abstractC3570d3 = abstractC3570d;
                        if (abstractC3570d3 != null) {
                            abstractC3570d3.mo8402a(verifyException3);
                        }
                        C3636x.this.m9197e(true).m9106a(c3596u);
                        C3636x.this.m9197e(true).m9107a(verifyException3);
                    }
                };
                if (iM8833g == 0) {
                    c3596u.m9006a((Integer) 0);
                    C3636x.this.m9172a(c3596u, abstractC3570d2);
                    return;
                }
                if (iM8833g == 1) {
                    if (C3636x.this.m9178a(c3596u, (AbstractC3570d) abstractC3570d2, true)) {
                        return;
                    }
                    C3636x.this.m9172a(c3596u, abstractC3570d2);
                } else if (iM8833g == 2) {
                    Object objM9105a = C3636x.this.m9197e(true).m9105a();
                    if (objM9105a != null) {
                        c3596u.m9009a((String) null, (String) null, "end_wait");
                    }
                    c3596u.m9006a(Integer.valueOf(objM9105a != null ? 2 : 0));
                    C3636x.this.m9172a(c3596u, abstractC3570d2);
                }
            }

            @Override // cn.fly.verify.util.C3622k.a
            /* renamed from: a */
            public void mo8919a(Throwable th2) {
                EnumC3588m enumC3588m = EnumC3588m.C_PREVERIFY_CATCH;
                final VerifyException verifyException = new VerifyException(enumC3588m);
                VerifyException verifyException2 = new VerifyException(enumC3588m.m8920a(), C3623l.m9082a(th2));
                C3596u c3596u2 = c3596u;
                if (c3596u2 != null) {
                    c3596u2.m9003a(verifyException, verifyException2);
                }
                UIHandler.sendEmptyMessage(0, new Handler.Callback() { // from class: cn.fly.verify.x.1.4
                    @Override // android.os.Handler.Callback
                    public boolean handleMessage(Message message) {
                        abstractC3570d.mo8402a(verifyException);
                        return false;
                    }
                });
                C3636x.this.m9197e(true).m9106a(c3596u);
                C3636x.this.m9197e(true).m9107a(verifyException2);
            }
        });
    }

    /* renamed from: a */
    public void m9189a(AbstractC3570d<VerifyResult> abstractC3570d, C3596u c3596u) throws InterruptedException {
        C3634v.m9147a("Start verify");
        m9182b(abstractC3570d, c3596u);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m9169a(final AbstractC3570d<C3556a> abstractC3570d, final C3596u c3596u, final AbstractC3635w abstractC3635w, final int[] iArr) {
        abstractC3635w.m9158a(new AbstractC3570d<C3556a>() { // from class: cn.fly.verify.x.2
            @Override // cn.fly.verify.AbstractC3570d
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public void mo8403a(C3556a c3556a) {
                if (C3636x.this.f6821b.get()) {
                    return;
                }
                C3636x.this.f6821b.set(true);
                C3583i.m8849a().m8852a(c3556a);
                C3636x.this.m9168a(c3556a, abstractC3635w, (AbstractC3570d<C3556a>) abstractC3570d, c3596u);
                C3596u c3596u2 = c3596u;
                AbstractC3635w abstractC3635w2 = abstractC3635w;
                C3595t c3595tM9012b = c3596u2.m9012b(abstractC3635w2.f6800i, abstractC3635w2.f6793b);
                c3595tM9012b.m8962b(201);
                c3596u.m9005a(c3595tM9012b);
                c3596u.m9013b();
            }

            @Override // cn.fly.verify.AbstractC3570d
            /* renamed from: a */
            public void mo8402a(VerifyException verifyException) {
                int[] iArr2 = iArr;
                int i11 = iArr2[0] - 1;
                iArr2[0] = i11;
                if (i11 == 0) {
                    EnumC3588m enumC3588m = EnumC3588m.C_UNSUPPORTED_OPERATOR;
                    VerifyException verifyException2 = new VerifyException(enumC3588m);
                    EnumC3588m enumC3588m2 = EnumC3588m.INNER_UNKNOWN_OPERATOR_TRIED;
                    verifyException2.setExtraDesc(enumC3588m2.m8921b());
                    VerifyException verifyException3 = new VerifyException(enumC3588m2);
                    verifyException3.setExtraDesc(C3616e.m9032b());
                    c3596u.m9003a(verifyException2, verifyException3);
                    C3636x.this.m9171a(enumC3588m, abstractC3635w, (AbstractC3570d<C3556a>) abstractC3570d);
                }
            }
        });
    }

    /* renamed from: a */
    private void m9170a(final AbstractC3570d<VerifyResult> abstractC3570d, final AbstractC3635w abstractC3635w, final C3596u c3596u) {
        C3634v.m9147a("doVerifyFromCarrier");
        if (abstractC3635w != null) {
            abstractC3635w.m9163d(new AbstractC3570d<VerifyResult>() { // from class: cn.fly.verify.x.11
                @Override // cn.fly.verify.AbstractC3570d
                /* renamed from: a */
                public void mo8402a(VerifyException verifyException) {
                    EnumC3588m enumC3588mM8999a;
                    C3634v.m9147a("doVerifyFromCarrier failed: " + verifyException.toString());
                    C3596u c3596u2 = c3596u;
                    if (c3596u2 != null) {
                        AbstractC3635w abstractC3635w2 = abstractC3635w;
                        enumC3588mM8999a = c3596u2.m8999a(abstractC3635w2.f6800i, abstractC3635w2.f6793b, verifyException);
                    } else {
                        enumC3588mM8999a = null;
                    }
                    VerifyException verifyException2 = enumC3588mM8999a != null ? new VerifyException(enumC3588mM8999a) : new VerifyException(EnumC3588m.C_VERIFY_CATCH);
                    verifyException2.setInner(verifyException);
                    C3583i.m8849a().m8852a((C3556a) null);
                    AbstractC3570d abstractC3570d2 = abstractC3570d;
                    if (abstractC3570d2 != null) {
                        abstractC3570d2.mo8402a(verifyException2);
                    }
                }

                @Override // cn.fly.verify.AbstractC3570d
                /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                public void mo8403a(VerifyResult verifyResult) {
                    C3596u c3596u2 = c3596u;
                    if (c3596u2 != null) {
                        AbstractC3635w abstractC3635w2 = abstractC3635w;
                        c3596u2.m9008a(abstractC3635w2.f6800i, abstractC3635w2.f6793b);
                    }
                    C3583i.m8849a().m8852a((C3556a) null);
                    AbstractC3570d abstractC3570d2 = abstractC3570d;
                    if (abstractC3570d2 != null) {
                        abstractC3570d2.mo8403a((AbstractC3570d) verifyResult);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m9171a(EnumC3588m enumC3588m, AbstractC3635w abstractC3635w, AbstractC3570d<C3556a> abstractC3570d) {
        if (abstractC3570d != null) {
            abstractC3570d.mo8402a(enumC3588m != null ? new VerifyException(enumC3588m) : new VerifyException(EnumC3588m.C_PREVERIFY_CATCH));
        }
    }

    /* renamed from: a */
    public void m9190a(C3596u c3596u) {
        this.f6824e = c3596u;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m9172a(final C3596u c3596u, final AbstractC3570d<C3556a> abstractC3570d) {
        C3616e.m9031a(new C3622k.a() { // from class: cn.fly.verify.x.4
            @Override // cn.fly.verify.util.C3622k.a
            /* renamed from: a */
            public void mo8918a() throws InterruptedException {
                C3566aj c3566ajM8816a = C3579e.m8816a(c3596u);
                if (c3566ajM8816a == null) {
                    C3589n.m8928a(2);
                    c3566ajM8816a = C3579e.m8816a(c3596u);
                    if (c3566ajM8816a == null) {
                        final VerifyException verifyException = new VerifyException(EnumC3588m.C_CONFIG_ERROR);
                        verifyException.setExtraDesc("has retry");
                        VerifyException verifyException2 = new VerifyException(EnumC3588m.INNER_NO_INIT_RETRY);
                        C3596u c3596u2 = c3596u;
                        if (c3596u2 != null) {
                            c3596u2.m9003a(verifyException, verifyException2);
                        }
                        UIHandler.sendEmptyMessage(0, new Handler.Callback() { // from class: cn.fly.verify.x.4.1
                            @Override // android.os.Handler.Callback
                            public boolean handleMessage(Message message) {
                                AbstractC3570d abstractC3570d2 = abstractC3570d;
                                if (abstractC3570d2 == null) {
                                    return false;
                                }
                                abstractC3570d2.mo8402a(verifyException);
                                return false;
                            }
                        });
                        C3636x.this.m9197e(true).m9107a(verifyException2);
                        return;
                    }
                }
                int iM9026a = C3615d.m9026a();
                C3596u c3596u3 = c3596u;
                if (c3596u3 != null) {
                    c3596u3.m9010a(C3623l.m9079a(iM9026a), (String) null, "get_cc", String.valueOf(C3636x.this.m9186f()));
                }
                if (iM9026a == 10 && !C3579e.m8827c()) {
                    final VerifyException verifyException3 = new VerifyException(EnumC3588m.C_UNSUPPORTED_OPERATOR);
                    verifyException3.setExtraDesc("unknown operator");
                    VerifyException verifyException4 = new VerifyException(EnumC3588m.INNER_UNKNOWN_OPERATOR);
                    C3596u c3596u4 = c3596u;
                    if (c3596u4 != null) {
                        c3596u4.m9003a(verifyException3, verifyException4);
                    }
                    UIHandler.sendEmptyMessage(0, new Handler.Callback() { // from class: cn.fly.verify.x.4.2
                        @Override // android.os.Handler.Callback
                        public boolean handleMessage(Message message) {
                            AbstractC3570d abstractC3570d2 = abstractC3570d;
                            if (abstractC3570d2 == null) {
                                return false;
                            }
                            abstractC3570d2.mo8402a(verifyException3);
                            return false;
                        }
                    });
                    C3636x.this.m9197e(true).m9107a(verifyException4);
                    return;
                }
                if (iM9026a == 10) {
                    int[] iArr = {1, 3, 2};
                    int[] iArr2 = {3};
                    C3636x.this.f6821b = new AtomicBoolean();
                    for (int i11 = 0; i11 < 3; i11++) {
                        int i12 = iArr[i11];
                        C3566aj.a aVarM8763a = c3566ajM8816a.m8763a(i12);
                        if (aVarM8763a != null) {
                            AbstractC3635w abstractC3635wM8848a = C3582h.m8848a(i12, aVarM8763a.f6502b, aVarM8763a.f6503c, aVarM8763a.f6504d, aVarM8763a.f6505e, aVarM8763a.f6506f, c3596u);
                            abstractC3635wM8848a.m9161a(true);
                            abstractC3635wM8848a.f6800i = "UNKNOWN";
                            C3636x.this.m9169a((AbstractC3570d<C3556a>) abstractC3570d, c3596u, abstractC3635wM8848a, iArr2);
                        }
                    }
                    c3596u.m9009a((String) null, (String) null, "unknown_try");
                    return;
                }
                C3566aj.a aVarM8763a2 = c3566ajM8816a.m8763a(iM9026a);
                if (aVarM8763a2 == null) {
                    final VerifyException verifyException5 = new VerifyException(EnumC3588m.C_UNSUPPORTED_OPERATOR);
                    verifyException5.setExtraDesc("no operator config");
                    VerifyException verifyException6 = new VerifyException(EnumC3588m.INNER_NO_OPERATOR_CONFIG);
                    C3596u c3596u5 = c3596u;
                    if (c3596u5 != null) {
                        c3596u5.m9004a(verifyException5, verifyException6, C3623l.m9079a(iM9026a));
                    }
                    UIHandler.sendEmptyMessage(0, new Handler.Callback() { // from class: cn.fly.verify.x.4.3
                        @Override // android.os.Handler.Callback
                        public boolean handleMessage(Message message) {
                            AbstractC3570d abstractC3570d2 = abstractC3570d;
                            if (abstractC3570d2 == null) {
                                return false;
                            }
                            abstractC3570d2.mo8402a(verifyException5);
                            return false;
                        }
                    });
                    C3636x.this.m9197e(true).m9107a(verifyException6);
                    return;
                }
                if (TextUtils.isEmpty(aVarM8763a2.f6502b) || TextUtils.isEmpty(aVarM8763a2.f6503c)) {
                    final VerifyException verifyException7 = new VerifyException(EnumC3588m.C_APPID_NULL);
                    C3596u c3596u6 = c3596u;
                    if (c3596u6 != null) {
                        c3596u6.m9004a(verifyException7, verifyException7, C3623l.m9079a(iM9026a));
                    }
                    UIHandler.sendEmptyMessage(0, new Handler.Callback() { // from class: cn.fly.verify.x.4.4
                        @Override // android.os.Handler.Callback
                        public boolean handleMessage(Message message) {
                            AbstractC3570d abstractC3570d2 = abstractC3570d;
                            if (abstractC3570d2 == null) {
                                return false;
                            }
                            abstractC3570d2.mo8402a(verifyException7);
                            return false;
                        }
                    });
                    C3636x.this.m9197e(true).m9107a(verifyException7);
                    return;
                }
                C3596u c3596u7 = c3596u;
                if (c3596u7 != null) {
                    c3596u7.m9002a(aVarM8763a2.f6504d);
                    c3596u.m9009a(C3623l.m9079a(iM9026a), aVarM8763a2.f6502b, "get_ci");
                }
                C3636x.this.f6823d = C3582h.m8848a(iM9026a, aVarM8763a2.f6502b, aVarM8763a2.f6503c, aVarM8763a2.f6504d, aVarM8763a2.f6505e, aVarM8763a2.f6506f, c3596u);
                C3636x c3636x = C3636x.this;
                c3636x.m9183b(abstractC3570d, c3636x.f6823d, c3596u);
            }

            @Override // cn.fly.verify.util.C3622k.a
            /* renamed from: a */
            public void mo8919a(Throwable th2) {
                EnumC3588m enumC3588m = EnumC3588m.C_PREVERIFY_CATCH;
                final VerifyException verifyException = new VerifyException(enumC3588m);
                VerifyException verifyException2 = new VerifyException(enumC3588m.m8920a(), C3623l.m9082a(th2));
                C3596u c3596u2 = c3596u;
                if (c3596u2 != null) {
                    c3596u2.m9003a(verifyException, verifyException2);
                }
                UIHandler.sendEmptyMessage(0, new Handler.Callback() { // from class: cn.fly.verify.x.4.5
                    @Override // android.os.Handler.Callback
                    public boolean handleMessage(Message message) {
                        abstractC3570d.mo8402a(verifyException);
                        return false;
                    }
                });
                C3636x.this.m9197e(true).m9107a(verifyException2);
            }
        }, c3596u);
    }

    /* renamed from: a */
    public void m9191a(boolean z11) {
        this.f6822c = z11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public boolean m9178a(C3596u c3596u, final AbstractC3570d abstractC3570d, boolean z11) {
        final C3556a c3556a;
        final VerifyResult verifyResult;
        final VerifyException verifyException;
        Object objM9105a = m9197e(z11).m9105a();
        if (objM9105a == null) {
            c3596u.m9006a((Integer) 0);
            return false;
        }
        c3596u.m9006a((Integer) 1);
        c3596u.m9009a((String) null, (String) null, "end_wait");
        C3596u c3596uM9109c = m9197e(z11).m9109c();
        if (c3596uM9109c != null) {
            c3596u.m9016c(c3596uM9109c.m9015c());
            c3596u.m9002a(c3596uM9109c.m9017d().intValue());
        }
        if (objM9105a instanceof VerifyException) {
            verifyException = new VerifyException(c3596u.m8999a(C3623l.m9098i(), (String) null, (VerifyException) objM9105a));
            c3556a = null;
            verifyResult = null;
        } else {
            if (objM9105a instanceof C3556a) {
                C3556a c3556a2 = (C3556a) objM9105a;
                c3596u.m9008a(c3556a2.m8377h(), c3556a2.m8366b());
                c3556a = c3556a2;
                verifyResult = null;
            } else if (objM9105a instanceof VerifyResult) {
                VerifyResult verifyResult2 = (VerifyResult) objM9105a;
                c3596u.m9008a(verifyResult2.getOperator(), (String) null);
                verifyResult = verifyResult2;
                c3556a = null;
                verifyException = 0;
            } else {
                c3556a = null;
                verifyResult = null;
            }
            verifyException = verifyResult;
        }
        UIHandler.sendEmptyMessage(0, new Handler.Callback() { // from class: cn.fly.verify.x.5
            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                AbstractC3570d abstractC3570d2 = abstractC3570d;
                if (abstractC3570d2 == null) {
                    return false;
                }
                Object obj = c3556a;
                if (obj != null || (obj = verifyResult) != null) {
                    abstractC3570d2.mo8403a((AbstractC3570d) obj);
                    return false;
                }
                VerifyException verifyException2 = verifyException;
                if (verifyException2 == null) {
                    return false;
                }
                abstractC3570d2.mo8402a(verifyException2);
                return false;
            }
        });
        return true;
    }
}
