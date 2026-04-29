package cn.fly.verify;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import cn.fly.FlySDK;
import cn.fly.tools.utils.UIHandler;
import cn.fly.verify.common.exception.VerifyException;
import cn.fly.verify.datatype.VerifyResult;
import cn.fly.verify.util.C3100e;

/* renamed from: cn.fly.verify.w */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC3119w {

    /* renamed from: b */
    public String f5086b;

    /* renamed from: c */
    public String f5087c;

    /* renamed from: d */
    public int f5088d;

    /* renamed from: e */
    public Integer f5089e;

    /* renamed from: f */
    public String f5090f;

    /* renamed from: g */
    protected AbstractC3054d<VerifyResult> f5091g;

    /* renamed from: h */
    protected C3080u f5092h;

    /* renamed from: i */
    public String f5093i;

    /* renamed from: j */
    protected boolean f5094j;

    /* renamed from: k */
    protected boolean f5095k;

    /* renamed from: n */
    private int f5098n;

    /* renamed from: m */
    private int f5097m = 1;

    /* renamed from: l */
    protected int f5096l = 4000;

    /* renamed from: a */
    protected Context f5085a = FlySDK.getContext();

    /* renamed from: d */
    private int m5864d() {
        String strM5752g = C3100e.m5752g();
        if (this.f5094j && "wifi".equalsIgnoreCase(strM5752g)) {
            return 0;
        }
        if (this.f5094j) {
            return 1;
        }
        if ("wifi".equalsIgnoreCase(strM5752g)) {
            return 2;
        }
        return "none".equalsIgnoreCase(strM5752g) ? 4 : 3;
    }

    /* renamed from: a */
    public int m5866a() {
        int iM5580i = C3067i.m5558a().m5580i();
        int iM5539e = C3063e.m5539e();
        if (iM5580i > 0) {
            this.f5096l = iM5580i;
        } else if (iM5539e > 0) {
            this.f5096l = iM5539e;
        }
        return this.f5096l;
    }

    /* renamed from: b */
    public abstract void mo5105b();

    /* renamed from: b */
    public void m5871b(final AbstractC3054d<C3040a> abstractC3054d) {
        long jM5866a = m5866a() + 1000;
        C3118v.m5856a("pre starttime " + jM5866a);
        UIHandler.sendEmptyMessageDelayed(0, jM5866a, new Handler.Callback() { // from class: cn.fly.verify.w.3
            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                AbstractC3054d abstractC3054d2 = abstractC3054d;
                if (abstractC3054d2 == null || abstractC3054d2.f4811a.getAndSet(true)) {
                    return false;
                }
                C3118v.m5856a("pre timeout");
                abstractC3054d.mo5111a(new VerifyException(EnumC3072m.INNER_TIMEOUT_ERR));
                return false;
            }
        });
        mo5107c(new AbstractC3054d<C3040a>() { // from class: cn.fly.verify.w.4
            @Override // cn.fly.verify.AbstractC3054d
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public void mo5112a(C3040a c3040a) {
                AbstractC3054d abstractC3054d2 = abstractC3054d;
                if (abstractC3054d2 == null || !abstractC3054d2.f4811a.getAndSet(true)) {
                    if (abstractC3054d != null) {
                        C3118v.m5856a("pre success");
                        abstractC3054d.mo5112a((AbstractC3054d) c3040a);
                        return;
                    }
                    return;
                }
                C3118v.m5856a("pre success after timeout");
                AbstractC3119w abstractC3119w = AbstractC3119w.this;
                C3080u c3080u = abstractC3119w.f5092h;
                if (c3080u != null) {
                    c3080u.m5718a(abstractC3119w.f5093i, abstractC3119w.f5086b, "timeout_success");
                    AbstractC3119w.this.f5092h.m5722b();
                }
            }

            @Override // cn.fly.verify.AbstractC3054d
            /* renamed from: a */
            public void mo5111a(VerifyException verifyException) {
                AbstractC3054d abstractC3054d2 = abstractC3054d;
                if (abstractC3054d2 != null && !abstractC3054d2.f4811a.getAndSet(true)) {
                    C3118v.m5856a("pre fail");
                    abstractC3054d.mo5111a(verifyException);
                    return;
                }
                if (abstractC3054d != null) {
                    C3118v.m5856a("pre fail after timeout");
                    C3080u c3080u = AbstractC3119w.this.f5092h;
                    if (c3080u != null) {
                        C3079t c3079tM5720b = c3080u.m5720b("timeout_error");
                        c3079tM5720b.m5683d(AbstractC3119w.this.f5086b);
                        c3079tM5720b.m5685e(AbstractC3119w.this.f5093i);
                        c3079tM5720b.m5671b(verifyException.getCode());
                        c3079tM5720b.m5680c(verifyException.getMessage());
                        AbstractC3119w.this.f5092h.m5714a(c3079tM5720b);
                        AbstractC3119w.this.f5092h.m5722b();
                    }
                }
            }
        });
    }

    /* renamed from: c */
    public abstract void mo5106c();

    /* renamed from: c */
    public abstract void mo5107c(AbstractC3054d<C3040a> abstractC3054d);

    /* renamed from: e */
    public abstract void mo5109e(AbstractC3054d<VerifyResult> abstractC3054d);

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m5859a(C3040a c3040a, AbstractC3054d<C3040a> abstractC3054d, C3080u c3080u) {
        if (abstractC3054d != null) {
            if (c3080u != null) {
                c3080u.m5719a(this.f5093i, this.f5086b, "success_retry_count", String.valueOf(this.f5098n));
                c3080u.m5719a(this.f5093i, this.f5086b, "cell_wifi", String.valueOf(m5864d()));
            }
            abstractC3054d.mo5112a((AbstractC3054d<C3040a>) c3040a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public void m5865f(final AbstractC3054d<C3040a> abstractC3054d) {
        m5871b(new AbstractC3054d<C3040a>() { // from class: cn.fly.verify.w.2
            @Override // cn.fly.verify.AbstractC3054d
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public void mo5112a(final C3040a c3040a) {
                if (Looper.getMainLooper() == Looper.myLooper()) {
                    new AbstractC3122z() { // from class: cn.fly.verify.w.2.1
                        @Override // cn.fly.verify.AbstractC3122z
                        /* renamed from: a */
                        public void mo5873a() {
                            AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                            AbstractC3119w abstractC3119w = AbstractC3119w.this;
                            abstractC3119w.m5859a(c3040a, (AbstractC3054d<C3040a>) abstractC3054d, abstractC3119w.f5092h);
                        }
                    }.start();
                } else {
                    AbstractC3119w abstractC3119w = AbstractC3119w.this;
                    abstractC3119w.m5859a(c3040a, (AbstractC3054d<C3040a>) abstractC3054d, abstractC3119w.f5092h);
                }
            }

            @Override // cn.fly.verify.AbstractC3054d
            /* renamed from: a */
            public void mo5111a(final VerifyException verifyException) {
                if (Looper.getMainLooper() == Looper.myLooper()) {
                    new AbstractC3122z() { // from class: cn.fly.verify.w.2.2
                        @Override // cn.fly.verify.AbstractC3122z
                        /* renamed from: a */
                        public void mo5873a() {
                            AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                            AbstractC3119w abstractC3119w = AbstractC3119w.this;
                            abstractC3119w.m5860a(verifyException, (AbstractC3054d<C3040a>) abstractC3054d, abstractC3119w.f5092h);
                        }
                    }.start();
                } else {
                    AbstractC3119w abstractC3119w = AbstractC3119w.this;
                    abstractC3119w.m5860a(verifyException, (AbstractC3054d<C3040a>) abstractC3054d, abstractC3119w.f5092h);
                }
            }
        });
    }

    /* renamed from: d */
    public void m5872d(final AbstractC3054d<VerifyResult> abstractC3054d) {
        long jM5541f = C3063e.m5541f();
        C3118v.m5856a("verify starttimeout " + jM5541f);
        UIHandler.sendEmptyMessageDelayed(0, jM5541f, new Handler.Callback() { // from class: cn.fly.verify.w.5
            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                AbstractC3054d abstractC3054d2 = abstractC3054d;
                if (abstractC3054d2 == null || abstractC3054d2.f4811a.getAndSet(true)) {
                    return false;
                }
                C3118v.m5856a("auth timeout");
                abstractC3054d.mo5111a(new VerifyException(EnumC3072m.INNER_VERIFY_TIMEOUT_ERR));
                return false;
            }
        });
        mo5109e(abstractC3054d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m5860a(VerifyException verifyException, AbstractC3054d<C3040a> abstractC3054d, C3080u c3080u) {
        if (abstractC3054d != null) {
            int i9 = this.f5097m;
            if (i9 <= 0 || this.f5095k) {
                if (c3080u != null) {
                    c3080u.m5719a(this.f5093i, this.f5086b, "failure_retry_count", String.valueOf(this.f5098n));
                    c3080u.m5719a(this.f5093i, this.f5086b, "cell_wifi", String.valueOf(m5864d()));
                }
                abstractC3054d.mo5111a(verifyException);
                this.f5097m = 1;
                this.f5098n = 0;
                return;
            }
            this.f5097m = i9 - 1;
            this.f5098n++;
            C3118v.m5856a("retry count = " + this.f5098n);
            if (c3080u != null) {
                c3080u.m5719a(this.f5093i, this.f5086b, "retry", String.valueOf(this.f5098n));
                c3080u.m5719a(this.f5093i, this.f5086b, "cell_wifi", String.valueOf(m5864d()));
            }
            m5867a(abstractC3054d);
        }
    }

    /* renamed from: a */
    public void m5867a(final AbstractC3054d<C3040a> abstractC3054d) {
        if (Looper.getMainLooper() == Looper.myLooper() || this.f5095k) {
            new AbstractC3122z() { // from class: cn.fly.verify.w.1
                @Override // cn.fly.verify.AbstractC3122z
                /* renamed from: a */
                public void mo5873a() {
                    AbstractC3119w.this.m5865f(abstractC3054d);
                }
            }.start();
        } else {
            m5865f(abstractC3054d);
        }
    }

    /* renamed from: a */
    public void m5868a(C3080u c3080u) {
        this.f5092h = c3080u;
    }

    /* renamed from: a */
    public void m5869a(String str) {
        C3063e.f4850a.set(str);
        C3118v.m5856a(this.f5093i + " init , appid = " + str);
    }

    /* renamed from: a */
    public void m5870a(boolean z9) {
        this.f5095k = z9;
    }
}
