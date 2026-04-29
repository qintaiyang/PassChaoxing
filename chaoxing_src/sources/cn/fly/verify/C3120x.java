package cn.fly.verify;

import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import cn.fly.FlySDK;
import cn.fly.tools.utils.C2963DH;
import cn.fly.tools.utils.UIHandler;
import cn.fly.verify.C3050aj;
import cn.fly.verify.common.exception.VerifyException;
import cn.fly.verify.datatype.VerifyResult;
import cn.fly.verify.util.C3099d;
import cn.fly.verify.util.C3100e;
import cn.fly.verify.util.C3105j;
import cn.fly.verify.util.C3106k;
import cn.fly.verify.util.C3107l;
import cn.fly.verify.util.C3108m;
import com.arthenica.ffmpegkit.C4023g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: cn.fly.verify.x */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3120x {

    /* renamed from: a */
    private static volatile C3120x f5113a;

    /* renamed from: b */
    private AtomicBoolean f5114b;

    /* renamed from: c */
    private volatile boolean f5115c = true;

    /* renamed from: d */
    private AbstractC3119w f5116d;

    /* renamed from: e */
    private C3080u f5117e;

    /* renamed from: f */
    private C3108m f5118f;

    /* renamed from: g */
    private C3108m f5119g;

    /* renamed from: d */
    public void m5904d() {
        List<AbstractC3119w> listM5894e = m5894e();
        if (listM5894e.isEmpty()) {
            return;
        }
        Iterator<AbstractC3119w> it = listM5894e.iterator();
        while (it.hasNext()) {
            it.next().mo5106c();
        }
    }

    /* renamed from: e */
    public C3108m m5906e(boolean z9) {
        if (z9) {
            if (this.f5118f == null) {
                this.f5118f = new C3108m("preVerify");
            }
            return this.f5118f;
        }
        if (this.f5119g == null) {
            this.f5119g = new C3108m("verify");
        }
        return this.f5119g;
    }

    /* renamed from: b */
    public static C3120x m5890b() {
        if (f5113a == null) {
            synchronized (C3120x.class) {
                try {
                    if (f5113a == null) {
                        f5113a = new C3120x();
                    }
                } finally {
                }
            }
        }
        return f5113a;
    }

    /* renamed from: e */
    private List<AbstractC3119w> m5894e() {
        ArrayList arrayList = new ArrayList();
        String strM5581j = C3067i.m5558a().m5581j();
        if (TextUtils.isEmpty(strM5581j) || "UNKNOWN".equals(strM5581j)) {
            arrayList.add(C3042ab.m5099d());
            arrayList.add(C3043ac.m5119d());
            arrayList.add(C3044ad.m5145d());
            return arrayList;
        }
        AbstractC3119w abstractC3119w = this.f5116d;
        if (abstractC3119w != null) {
            arrayList.add(abstractC3119w);
        }
        return arrayList;
    }

    /* renamed from: a */
    public C3080u m5896a() {
        return this.f5117e;
    }

    /* renamed from: c */
    public void m5902c() {
        C3118v.m5856a("Start finishOAuthPage.");
        List<AbstractC3119w> listM5894e = m5894e();
        if (listM5894e.isEmpty()) {
            return;
        }
        Iterator<AbstractC3119w> it = listM5894e.iterator();
        while (it.hasNext()) {
            it.next().mo5105b();
        }
    }

    /* renamed from: d */
    public void m5905d(boolean z9) {
        C3118v.m5856a("DebugMode is " + z9);
        C3067i.m5558a().m5577f(z9);
    }

    private C3120x() {
    }

    /* renamed from: b */
    private void m5891b(final AbstractC3054d<VerifyResult> abstractC3054d, C3080u c3080u) throws InterruptedException {
        final VerifyException verifyExceptionM5479a = C3052b.m5479a();
        if (verifyExceptionM5479a != null) {
            UIHandler.sendEmptyMessage(0, new Handler.Callback() { // from class: cn.fly.verify.x.6
                @Override // android.os.Handler.Callback
                public boolean handleMessage(Message message) {
                    abstractC3054d.mo5111a(verifyExceptionM5479a);
                    return false;
                }
            });
            m5890b().m5906e(false).m5816a(verifyExceptionM5479a);
            return;
        }
        if (C3067i.m5558a().m5567b() != null) {
            String strM5086h = C3067i.m5558a().m5567b().m5086h();
            if (!TextUtils.isEmpty(strM5086h)) {
                String strM5799c = C3107l.m5799c();
                if (!strM5086h.equals(strM5799c) && !"UNKNOWN".equals(strM5799c)) {
                    C3067i.m5558a().m5561a((C3040a) null);
                }
            }
        }
        C3050aj c3050ajM5525a = C3063e.m5525a(c3080u);
        if (c3050ajM5525a == null) {
            C3073n.m5637a(2);
            c3050ajM5525a = C3063e.m5525a(c3080u);
            if (c3050ajM5525a == null) {
                final VerifyException verifyException = new VerifyException(EnumC3072m.C_CONFIG_ERROR);
                verifyException.setExtraDesc("has retry");
                VerifyException verifyException2 = new VerifyException(EnumC3072m.INNER_NO_INIT_RETRY);
                if (c3080u != null) {
                    c3080u.m5712a(verifyException, verifyException2);
                }
                UIHandler.sendEmptyMessage(0, new Handler.Callback() { // from class: cn.fly.verify.x.7
                    @Override // android.os.Handler.Callback
                    public boolean handleMessage(Message message) {
                        abstractC3054d.mo5111a(verifyException);
                        return false;
                    }
                });
                m5890b().m5906e(false).m5816a(verifyException2);
                return;
            }
        }
        int iM5735a = C3099d.m5735a();
        if (iM5735a == 10 && C3067i.m5558a().m5567b() != null) {
            iM5735a = C3099d.m5736a(C3067i.m5558a().m5567b().m5086h());
        }
        int i9 = iM5735a;
        if (i9 == 10) {
            final VerifyException verifyException3 = new VerifyException(EnumC3072m.C_UNSUPPORTED_OPERATOR);
            verifyException3.setExtraDesc("unknown operator");
            VerifyException verifyException4 = new VerifyException(EnumC3072m.INNER_UNKNOWN_OPERATOR);
            if (c3080u != null) {
                c3080u.m5712a(verifyException3, verifyException4);
            }
            UIHandler.sendEmptyMessage(0, new Handler.Callback() { // from class: cn.fly.verify.x.8
                @Override // android.os.Handler.Callback
                public boolean handleMessage(Message message) {
                    abstractC3054d.mo5111a(verifyException3);
                    return false;
                }
            });
            m5890b().m5906e(false).m5816a(verifyException4);
            return;
        }
        if (c3080u != null) {
            c3080u.m5718a(C3107l.m5788a(i9), (String) null, "get_cc");
        }
        C3050aj.a aVarM5472a = c3050ajM5525a.m5472a(i9);
        if (aVarM5472a == null) {
            final VerifyException verifyException5 = new VerifyException(EnumC3072m.C_UNSUPPORTED_OPERATOR);
            verifyException5.setExtraDesc("no operator config");
            VerifyException verifyException6 = new VerifyException(EnumC3072m.INNER_NO_OPERATOR_CONFIG);
            if (c3080u != null) {
                c3080u.m5713a(verifyException5, verifyException6, C3107l.m5788a(i9));
            }
            UIHandler.sendEmptyMessage(0, new Handler.Callback() { // from class: cn.fly.verify.x.9
                @Override // android.os.Handler.Callback
                public boolean handleMessage(Message message) {
                    abstractC3054d.mo5111a(verifyException5);
                    return false;
                }
            });
            m5890b().m5906e(false).m5816a(verifyException6);
            return;
        }
        if (TextUtils.isEmpty(aVarM5472a.f4795b) || TextUtils.isEmpty(aVarM5472a.f4796c)) {
            final VerifyException verifyException7 = new VerifyException(EnumC3072m.C_APPID_NULL);
            if (c3080u != null) {
                c3080u.m5713a(verifyException7, verifyException7, C3107l.m5788a(i9));
            }
            UIHandler.sendEmptyMessage(0, new Handler.Callback() { // from class: cn.fly.verify.x.10
                @Override // android.os.Handler.Callback
                public boolean handleMessage(Message message) {
                    abstractC3054d.mo5111a(verifyException7);
                    return false;
                }
            });
            m5890b().m5906e(false).m5816a(verifyException7);
            return;
        }
        if (c3080u != null) {
            c3080u.m5711a(aVarM5472a.f4797d);
            c3080u.m5718a(C3107l.m5788a(i9), aVarM5472a.f4795b, "get_ci");
        }
        AbstractC3119w abstractC3119wM5557a = C3066h.m5557a(i9, aVarM5472a.f4795b, aVarM5472a.f4796c, aVarM5472a.f4797d, aVarM5472a.f4798e, aVarM5472a.f4799f, c3080u);
        this.f5116d = abstractC3119wM5557a;
        m5879a(abstractC3054d, abstractC3119wM5557a, c3080u);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public int m5895f() {
        int i9;
        boolean zM5801c = C3107l.m5801c(FlySDK.getContext());
        int i10 = 0;
        if (C3107l.m5805g() > -1) {
            i9 = 1;
        } else {
            i9 = 0;
        }
        if (zM5801c) {
            i10 = 10;
        }
        return i10 + i9;
    }

    /* renamed from: c */
    public void m5903c(boolean z9) {
        C3118v.m5856a("otherLoginAutoFinishOAuthPage" + z9);
        C3067i.m5558a().m5575e(z9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m5892b(final AbstractC3054d<C3040a> abstractC3054d, final AbstractC3119w abstractC3119w, final C3080u c3080u) {
        C3118v.m5856a("doPreVerifyFromCarrier");
        if (abstractC3119w != null) {
            abstractC3119w.m5867a(new AbstractC3054d<C3040a>() { // from class: cn.fly.verify.x.3
                @Override // cn.fly.verify.AbstractC3054d
                /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                public void mo5112a(C3040a c3040a) {
                    C3120x.this.m5877a(c3040a, abstractC3119w, (AbstractC3054d<C3040a>) abstractC3054d, c3080u);
                    C3080u c3080u2 = c3080u;
                    if (c3080u2 == null || c3080u2.m5707a() == null || c3080u.m5707a() != EnumC3065g.PREVERIFY) {
                        return;
                    }
                    C3080u c3080u3 = c3080u;
                    AbstractC3119w abstractC3119w2 = abstractC3119w;
                    c3080u3.m5717a(abstractC3119w2.f5093i, abstractC3119w2.f5086b);
                }

                @Override // cn.fly.verify.AbstractC3054d
                /* renamed from: a */
                public void mo5111a(VerifyException verifyException) {
                    EnumC3072m enumC3072mM5708a;
                    C3080u c3080u2 = c3080u;
                    if (c3080u2 == null || c3080u2.m5707a() == null || c3080u.m5707a() != EnumC3065g.PREVERIFY) {
                        enumC3072mM5708a = null;
                    } else {
                        C3080u c3080u3 = c3080u;
                        AbstractC3119w abstractC3119w2 = abstractC3119w;
                        enumC3072mM5708a = c3080u3.m5708a(abstractC3119w2.f5093i, abstractC3119w2.f5086b, verifyException);
                    }
                    C3120x.this.m5880a(enumC3072mM5708a, abstractC3119w, (AbstractC3054d<C3040a>) abstractC3054d);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m5877a(C3040a c3040a, AbstractC3119w abstractC3119w, AbstractC3054d<C3040a> abstractC3054d, C3080u c3080u) {
        C3105j.m5782b(true);
        C3067i.m5558a().m5561a(c3040a);
        if (abstractC3054d != null) {
            abstractC3054d.mo5112a((AbstractC3054d<C3040a>) c3040a);
        }
    }

    /* renamed from: b */
    public void m5901b(boolean z9) {
        C3118v.m5856a("autoFinishOAuthPage" + z9);
        C3067i.m5558a().m5573d(z9);
    }

    /* renamed from: a */
    public void m5897a(final AbstractC3054d<C3040a> abstractC3054d) {
        final C3080u c3080u = new C3080u(EnumC3065g.PREVERIFY);
        C3106k.f5066a.execute(new C3106k.a() { // from class: cn.fly.verify.x.1
            @Override // cn.fly.verify.util.C3106k.a
            /* renamed from: a */
            public void mo5627a() {
                C3080u c3080u2 = c3080u;
                if (c3080u2 != null) {
                    c3080u2.m5718a((String) null, (String) null, C4023g.f8162d);
                }
                final VerifyException verifyExceptionM5479a = C3052b.m5479a();
                if (verifyExceptionM5479a != null) {
                    C3080u c3080u3 = c3080u;
                    if (c3080u3 != null) {
                        c3080u3.m5712a(verifyExceptionM5479a, verifyExceptionM5479a);
                    }
                    UIHandler.sendEmptyMessage(0, new Handler.Callback() { // from class: cn.fly.verify.x.1.1
                        @Override // android.os.Handler.Callback
                        public boolean handleMessage(Message message) {
                            AbstractC3054d abstractC3054d2 = abstractC3054d;
                            if (abstractC3054d2 == null) {
                                return false;
                            }
                            abstractC3054d2.mo5111a(verifyExceptionM5479a);
                            return false;
                        }
                    });
                    return;
                }
                if (!C2963DH.SyncMtd.isInMainProcess()) {
                    C3118v.m5856a("not main process");
                    VerifyException verifyException = new VerifyException(EnumC3072m.INNER_OTHER_EXCEPTION_ERR.m5629a(), "not main process");
                    final VerifyException verifyException2 = new VerifyException(EnumC3072m.C_PREVERIFY_CATCH);
                    c3080u.m5712a(verifyException2, verifyException);
                    UIHandler.sendEmptyMessage(0, new Handler.Callback() { // from class: cn.fly.verify.x.1.2
                        @Override // android.os.Handler.Callback
                        public boolean handleMessage(Message message) {
                            AbstractC3054d abstractC3054d2 = abstractC3054d;
                            if (abstractC3054d2 == null) {
                                return false;
                            }
                            abstractC3054d2.mo5111a(verifyException2);
                            return false;
                        }
                    });
                    return;
                }
                int iM5542g = C3063e.m5542g();
                C3118v.m5856a("preVerifyWay " + iM5542g);
                AbstractC3054d<C3040a> abstractC3054d2 = new AbstractC3054d<C3040a>() { // from class: cn.fly.verify.x.1.3
                    @Override // cn.fly.verify.AbstractC3054d
                    /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                    public void mo5112a(C3040a c3040a) {
                        AbstractC3054d abstractC3054d3 = abstractC3054d;
                        if (abstractC3054d3 != null) {
                            abstractC3054d3.mo5112a((AbstractC3054d) c3040a);
                        }
                        C3120x.this.m5906e(true).m5815a(c3080u);
                        C3120x.this.m5906e(true).m5816a(c3040a);
                    }

                    @Override // cn.fly.verify.AbstractC3054d
                    /* renamed from: a */
                    public void mo5111a(VerifyException verifyException3) {
                        AbstractC3054d abstractC3054d3 = abstractC3054d;
                        if (abstractC3054d3 != null) {
                            abstractC3054d3.mo5111a(verifyException3);
                        }
                        C3120x.this.m5906e(true).m5815a(c3080u);
                        C3120x.this.m5906e(true).m5816a(verifyException3);
                    }
                };
                if (iM5542g == 0) {
                    c3080u.m5715a((Integer) 0);
                    C3120x.this.m5881a(c3080u, abstractC3054d2);
                    return;
                }
                if (iM5542g == 1) {
                    if (C3120x.this.m5887a(c3080u, (AbstractC3054d) abstractC3054d2, true)) {
                        return;
                    }
                    C3120x.this.m5881a(c3080u, abstractC3054d2);
                } else if (iM5542g == 2) {
                    Object objM5814a = C3120x.this.m5906e(true).m5814a();
                    if (objM5814a != null) {
                        c3080u.m5718a((String) null, (String) null, "end_wait");
                    }
                    c3080u.m5715a(Integer.valueOf(objM5814a != null ? 2 : 0));
                    C3120x.this.m5881a(c3080u, abstractC3054d2);
                }
            }

            @Override // cn.fly.verify.util.C3106k.a
            /* renamed from: a */
            public void mo5628a(Throwable th) {
                EnumC3072m enumC3072m = EnumC3072m.C_PREVERIFY_CATCH;
                final VerifyException verifyException = new VerifyException(enumC3072m);
                VerifyException verifyException2 = new VerifyException(enumC3072m.m5629a(), C3107l.m5791a(th));
                C3080u c3080u2 = c3080u;
                if (c3080u2 != null) {
                    c3080u2.m5712a(verifyException, verifyException2);
                }
                UIHandler.sendEmptyMessage(0, new Handler.Callback() { // from class: cn.fly.verify.x.1.4
                    @Override // android.os.Handler.Callback
                    public boolean handleMessage(Message message) {
                        abstractC3054d.mo5111a(verifyException);
                        return false;
                    }
                });
                C3120x.this.m5906e(true).m5815a(c3080u);
                C3120x.this.m5906e(true).m5816a(verifyException2);
            }
        });
    }

    /* renamed from: a */
    public void m5898a(AbstractC3054d<VerifyResult> abstractC3054d, C3080u c3080u) throws InterruptedException {
        C3118v.m5856a("Start verify");
        m5891b(abstractC3054d, c3080u);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m5878a(final AbstractC3054d<C3040a> abstractC3054d, final C3080u c3080u, final AbstractC3119w abstractC3119w, final int[] iArr) {
        abstractC3119w.m5867a(new AbstractC3054d<C3040a>() { // from class: cn.fly.verify.x.2
            @Override // cn.fly.verify.AbstractC3054d
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public void mo5112a(C3040a c3040a) {
                if (C3120x.this.f5114b.get()) {
                    return;
                }
                C3120x.this.f5114b.set(true);
                C3067i.m5558a().m5561a(c3040a);
                C3120x.this.m5877a(c3040a, abstractC3119w, (AbstractC3054d<C3040a>) abstractC3054d, c3080u);
                C3080u c3080u2 = c3080u;
                AbstractC3119w abstractC3119w2 = abstractC3119w;
                C3079t c3079tM5721b = c3080u2.m5721b(abstractC3119w2.f5093i, abstractC3119w2.f5086b);
                c3079tM5721b.m5671b(201);
                c3080u.m5714a(c3079tM5721b);
                c3080u.m5722b();
            }

            @Override // cn.fly.verify.AbstractC3054d
            /* renamed from: a */
            public void mo5111a(VerifyException verifyException) {
                int[] iArr2 = iArr;
                int i9 = iArr2[0] - 1;
                iArr2[0] = i9;
                if (i9 == 0) {
                    EnumC3072m enumC3072m = EnumC3072m.C_UNSUPPORTED_OPERATOR;
                    VerifyException verifyException2 = new VerifyException(enumC3072m);
                    EnumC3072m enumC3072m2 = EnumC3072m.INNER_UNKNOWN_OPERATOR_TRIED;
                    verifyException2.setExtraDesc(enumC3072m2.m5630b());
                    VerifyException verifyException3 = new VerifyException(enumC3072m2);
                    verifyException3.setExtraDesc(C3100e.m5741b());
                    c3080u.m5712a(verifyException2, verifyException3);
                    C3120x.this.m5880a(enumC3072m, abstractC3119w, (AbstractC3054d<C3040a>) abstractC3054d);
                }
            }
        });
    }

    /* renamed from: a */
    private void m5879a(final AbstractC3054d<VerifyResult> abstractC3054d, final AbstractC3119w abstractC3119w, final C3080u c3080u) {
        C3118v.m5856a("doVerifyFromCarrier");
        if (abstractC3119w != null) {
            abstractC3119w.m5872d(new AbstractC3054d<VerifyResult>() { // from class: cn.fly.verify.x.11
                @Override // cn.fly.verify.AbstractC3054d
                /* renamed from: a */
                public void mo5111a(VerifyException verifyException) {
                    EnumC3072m enumC3072mM5708a;
                    C3118v.m5856a("doVerifyFromCarrier failed: " + verifyException.toString());
                    C3080u c3080u2 = c3080u;
                    if (c3080u2 != null) {
                        AbstractC3119w abstractC3119w2 = abstractC3119w;
                        enumC3072mM5708a = c3080u2.m5708a(abstractC3119w2.f5093i, abstractC3119w2.f5086b, verifyException);
                    } else {
                        enumC3072mM5708a = null;
                    }
                    VerifyException verifyException2 = enumC3072mM5708a != null ? new VerifyException(enumC3072mM5708a) : new VerifyException(EnumC3072m.C_VERIFY_CATCH);
                    verifyException2.setInner(verifyException);
                    C3067i.m5558a().m5561a((C3040a) null);
                    AbstractC3054d abstractC3054d2 = abstractC3054d;
                    if (abstractC3054d2 != null) {
                        abstractC3054d2.mo5111a(verifyException2);
                    }
                }

                @Override // cn.fly.verify.AbstractC3054d
                /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                public void mo5112a(VerifyResult verifyResult) {
                    C3080u c3080u2 = c3080u;
                    if (c3080u2 != null) {
                        AbstractC3119w abstractC3119w2 = abstractC3119w;
                        c3080u2.m5717a(abstractC3119w2.f5093i, abstractC3119w2.f5086b);
                    }
                    C3067i.m5558a().m5561a((C3040a) null);
                    AbstractC3054d abstractC3054d2 = abstractC3054d;
                    if (abstractC3054d2 != null) {
                        abstractC3054d2.mo5112a((AbstractC3054d) verifyResult);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m5880a(EnumC3072m enumC3072m, AbstractC3119w abstractC3119w, AbstractC3054d<C3040a> abstractC3054d) {
        if (abstractC3054d != null) {
            abstractC3054d.mo5111a(enumC3072m != null ? new VerifyException(enumC3072m) : new VerifyException(EnumC3072m.C_PREVERIFY_CATCH));
        }
    }

    /* renamed from: a */
    public void m5899a(C3080u c3080u) {
        this.f5117e = c3080u;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m5881a(final C3080u c3080u, final AbstractC3054d<C3040a> abstractC3054d) {
        C3100e.m5740a(new C3106k.a() { // from class: cn.fly.verify.x.4
            @Override // cn.fly.verify.util.C3106k.a
            /* renamed from: a */
            public void mo5627a() throws InterruptedException {
                C3050aj c3050ajM5525a = C3063e.m5525a(c3080u);
                if (c3050ajM5525a == null) {
                    C3073n.m5637a(2);
                    c3050ajM5525a = C3063e.m5525a(c3080u);
                    if (c3050ajM5525a == null) {
                        final VerifyException verifyException = new VerifyException(EnumC3072m.C_CONFIG_ERROR);
                        verifyException.setExtraDesc("has retry");
                        VerifyException verifyException2 = new VerifyException(EnumC3072m.INNER_NO_INIT_RETRY);
                        C3080u c3080u2 = c3080u;
                        if (c3080u2 != null) {
                            c3080u2.m5712a(verifyException, verifyException2);
                        }
                        UIHandler.sendEmptyMessage(0, new Handler.Callback() { // from class: cn.fly.verify.x.4.1
                            @Override // android.os.Handler.Callback
                            public boolean handleMessage(Message message) {
                                AbstractC3054d abstractC3054d2 = abstractC3054d;
                                if (abstractC3054d2 == null) {
                                    return false;
                                }
                                abstractC3054d2.mo5111a(verifyException);
                                return false;
                            }
                        });
                        C3120x.this.m5906e(true).m5816a(verifyException2);
                        return;
                    }
                }
                int iM5735a = C3099d.m5735a();
                C3080u c3080u3 = c3080u;
                if (c3080u3 != null) {
                    c3080u3.m5719a(C3107l.m5788a(iM5735a), (String) null, "get_cc", String.valueOf(C3120x.this.m5895f()));
                }
                if (iM5735a == 10 && !C3063e.m5536c()) {
                    final VerifyException verifyException3 = new VerifyException(EnumC3072m.C_UNSUPPORTED_OPERATOR);
                    verifyException3.setExtraDesc("unknown operator");
                    VerifyException verifyException4 = new VerifyException(EnumC3072m.INNER_UNKNOWN_OPERATOR);
                    C3080u c3080u4 = c3080u;
                    if (c3080u4 != null) {
                        c3080u4.m5712a(verifyException3, verifyException4);
                    }
                    UIHandler.sendEmptyMessage(0, new Handler.Callback() { // from class: cn.fly.verify.x.4.2
                        @Override // android.os.Handler.Callback
                        public boolean handleMessage(Message message) {
                            AbstractC3054d abstractC3054d2 = abstractC3054d;
                            if (abstractC3054d2 == null) {
                                return false;
                            }
                            abstractC3054d2.mo5111a(verifyException3);
                            return false;
                        }
                    });
                    C3120x.this.m5906e(true).m5816a(verifyException4);
                    return;
                }
                if (iM5735a == 10) {
                    int[] iArr = {1, 3, 2};
                    int[] iArr2 = {3};
                    C3120x.this.f5114b = new AtomicBoolean();
                    for (int i9 = 0; i9 < 3; i9++) {
                        int i10 = iArr[i9];
                        C3050aj.a aVarM5472a = c3050ajM5525a.m5472a(i10);
                        if (aVarM5472a != null) {
                            AbstractC3119w abstractC3119wM5557a = C3066h.m5557a(i10, aVarM5472a.f4795b, aVarM5472a.f4796c, aVarM5472a.f4797d, aVarM5472a.f4798e, aVarM5472a.f4799f, c3080u);
                            abstractC3119wM5557a.m5870a(true);
                            abstractC3119wM5557a.f5093i = "UNKNOWN";
                            C3120x.this.m5878a((AbstractC3054d<C3040a>) abstractC3054d, c3080u, abstractC3119wM5557a, iArr2);
                        }
                    }
                    c3080u.m5718a((String) null, (String) null, "unknown_try");
                    return;
                }
                C3050aj.a aVarM5472a2 = c3050ajM5525a.m5472a(iM5735a);
                if (aVarM5472a2 == null) {
                    final VerifyException verifyException5 = new VerifyException(EnumC3072m.C_UNSUPPORTED_OPERATOR);
                    verifyException5.setExtraDesc("no operator config");
                    VerifyException verifyException6 = new VerifyException(EnumC3072m.INNER_NO_OPERATOR_CONFIG);
                    C3080u c3080u5 = c3080u;
                    if (c3080u5 != null) {
                        c3080u5.m5713a(verifyException5, verifyException6, C3107l.m5788a(iM5735a));
                    }
                    UIHandler.sendEmptyMessage(0, new Handler.Callback() { // from class: cn.fly.verify.x.4.3
                        @Override // android.os.Handler.Callback
                        public boolean handleMessage(Message message) {
                            AbstractC3054d abstractC3054d2 = abstractC3054d;
                            if (abstractC3054d2 == null) {
                                return false;
                            }
                            abstractC3054d2.mo5111a(verifyException5);
                            return false;
                        }
                    });
                    C3120x.this.m5906e(true).m5816a(verifyException6);
                    return;
                }
                if (TextUtils.isEmpty(aVarM5472a2.f4795b) || TextUtils.isEmpty(aVarM5472a2.f4796c)) {
                    final VerifyException verifyException7 = new VerifyException(EnumC3072m.C_APPID_NULL);
                    C3080u c3080u6 = c3080u;
                    if (c3080u6 != null) {
                        c3080u6.m5713a(verifyException7, verifyException7, C3107l.m5788a(iM5735a));
                    }
                    UIHandler.sendEmptyMessage(0, new Handler.Callback() { // from class: cn.fly.verify.x.4.4
                        @Override // android.os.Handler.Callback
                        public boolean handleMessage(Message message) {
                            AbstractC3054d abstractC3054d2 = abstractC3054d;
                            if (abstractC3054d2 == null) {
                                return false;
                            }
                            abstractC3054d2.mo5111a(verifyException7);
                            return false;
                        }
                    });
                    C3120x.this.m5906e(true).m5816a(verifyException7);
                    return;
                }
                C3080u c3080u7 = c3080u;
                if (c3080u7 != null) {
                    c3080u7.m5711a(aVarM5472a2.f4797d);
                    c3080u.m5718a(C3107l.m5788a(iM5735a), aVarM5472a2.f4795b, "get_ci");
                }
                C3120x.this.f5116d = C3066h.m5557a(iM5735a, aVarM5472a2.f4795b, aVarM5472a2.f4796c, aVarM5472a2.f4797d, aVarM5472a2.f4798e, aVarM5472a2.f4799f, c3080u);
                C3120x c3120x = C3120x.this;
                c3120x.m5892b(abstractC3054d, c3120x.f5116d, c3080u);
            }

            @Override // cn.fly.verify.util.C3106k.a
            /* renamed from: a */
            public void mo5628a(Throwable th) {
                EnumC3072m enumC3072m = EnumC3072m.C_PREVERIFY_CATCH;
                final VerifyException verifyException = new VerifyException(enumC3072m);
                VerifyException verifyException2 = new VerifyException(enumC3072m.m5629a(), C3107l.m5791a(th));
                C3080u c3080u2 = c3080u;
                if (c3080u2 != null) {
                    c3080u2.m5712a(verifyException, verifyException2);
                }
                UIHandler.sendEmptyMessage(0, new Handler.Callback() { // from class: cn.fly.verify.x.4.5
                    @Override // android.os.Handler.Callback
                    public boolean handleMessage(Message message) {
                        abstractC3054d.mo5111a(verifyException);
                        return false;
                    }
                });
                C3120x.this.m5906e(true).m5816a(verifyException2);
            }
        }, c3080u);
    }

    /* renamed from: a */
    public void m5900a(boolean z9) {
        this.f5115c = z9;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public boolean m5887a(C3080u c3080u, final AbstractC3054d abstractC3054d, boolean z9) {
        final C3040a c3040a;
        final VerifyResult verifyResult;
        final VerifyException verifyException;
        Object objM5814a = m5906e(z9).m5814a();
        if (objM5814a == null) {
            c3080u.m5715a((Integer) 0);
            return false;
        }
        c3080u.m5715a((Integer) 1);
        c3080u.m5718a((String) null, (String) null, "end_wait");
        C3080u c3080uM5818c = m5906e(z9).m5818c();
        if (c3080uM5818c != null) {
            c3080u.m5725c(c3080uM5818c.m5724c());
            c3080u.m5711a(c3080uM5818c.m5726d().intValue());
        }
        if (objM5814a instanceof VerifyException) {
            verifyException = new VerifyException(c3080u.m5708a(C3107l.m5807i(), (String) null, (VerifyException) objM5814a));
            c3040a = null;
            verifyResult = null;
        } else {
            if (objM5814a instanceof C3040a) {
                C3040a c3040a2 = (C3040a) objM5814a;
                c3080u.m5717a(c3040a2.m5086h(), c3040a2.m5075b());
                c3040a = c3040a2;
                verifyResult = null;
            } else if (objM5814a instanceof VerifyResult) {
                VerifyResult verifyResult2 = (VerifyResult) objM5814a;
                c3080u.m5717a(verifyResult2.getOperator(), (String) null);
                verifyResult = verifyResult2;
                c3040a = null;
                verifyException = 0;
            } else {
                c3040a = null;
                verifyResult = null;
            }
            verifyException = verifyResult;
        }
        UIHandler.sendEmptyMessage(0, new Handler.Callback() { // from class: cn.fly.verify.x.5
            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                AbstractC3054d abstractC3054d2 = abstractC3054d;
                if (abstractC3054d2 == null) {
                    return false;
                }
                Object obj = c3040a;
                if (obj != null || (obj = verifyResult) != null) {
                    abstractC3054d2.mo5112a((AbstractC3054d) obj);
                    return false;
                }
                VerifyException verifyException2 = verifyException;
                if (verifyException2 == null) {
                    return false;
                }
                abstractC3054d2.mo5111a(verifyException2);
                return false;
            }
        });
        return true;
    }
}
