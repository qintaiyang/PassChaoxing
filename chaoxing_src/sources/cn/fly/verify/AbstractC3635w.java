package cn.fly.verify;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import cn.fly.FlySDK;
import cn.fly.tools.utils.UIHandler;
import cn.fly.verify.common.exception.VerifyException;
import cn.fly.verify.datatype.VerifyResult;
import cn.fly.verify.util.C3616e;

/* renamed from: cn.fly.verify.w */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC3635w {

    /* renamed from: b */
    public String f6793b;

    /* renamed from: c */
    public String f6794c;

    /* renamed from: d */
    public int f6795d;

    /* renamed from: e */
    public Integer f6796e;

    /* renamed from: f */
    public String f6797f;

    /* renamed from: g */
    protected AbstractC3570d<VerifyResult> f6798g;

    /* renamed from: h */
    protected C3596u f6799h;

    /* renamed from: i */
    public String f6800i;

    /* renamed from: j */
    protected boolean f6801j;

    /* renamed from: k */
    protected boolean f6802k;

    /* renamed from: n */
    private int f6805n;

    /* renamed from: m */
    private int f6804m = 1;

    /* renamed from: l */
    protected int f6803l = 4000;

    /* renamed from: a */
    protected Context f6792a = FlySDK.getContext();

    /* renamed from: d */
    private int m9155d() {
        String strM9043g = C3616e.m9043g();
        if (this.f6801j && "wifi".equalsIgnoreCase(strM9043g)) {
            return 0;
        }
        if (this.f6801j) {
            return 1;
        }
        if ("wifi".equalsIgnoreCase(strM9043g)) {
            return 2;
        }
        return "none".equalsIgnoreCase(strM9043g) ? 4 : 3;
    }

    /* renamed from: a */
    public int m9157a() {
        int iM8871i = C3583i.m8849a().m8871i();
        int iM8830e = C3579e.m8830e();
        if (iM8871i > 0) {
            this.f6803l = iM8871i;
        } else if (iM8830e > 0) {
            this.f6803l = iM8830e;
        }
        return this.f6803l;
    }

    /* renamed from: b */
    public abstract void mo8396b();

    /* renamed from: b */
    public void m9162b(final AbstractC3570d<C3556a> abstractC3570d) {
        long jM9157a = m9157a() + 1000;
        C3634v.m9147a("pre starttime " + jM9157a);
        UIHandler.sendEmptyMessageDelayed(0, jM9157a, new Handler.Callback() { // from class: cn.fly.verify.w.3
            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                AbstractC3570d abstractC3570d2 = abstractC3570d;
                if (abstractC3570d2 == null || abstractC3570d2.f6518a.getAndSet(true)) {
                    return false;
                }
                C3634v.m9147a("pre timeout");
                abstractC3570d.mo8402a(new VerifyException(EnumC3588m.INNER_TIMEOUT_ERR));
                return false;
            }
        });
        mo8398c(new AbstractC3570d<C3556a>() { // from class: cn.fly.verify.w.4
            @Override // cn.fly.verify.AbstractC3570d
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public void mo8403a(C3556a c3556a) {
                AbstractC3570d abstractC3570d2 = abstractC3570d;
                if (abstractC3570d2 == null || !abstractC3570d2.f6518a.getAndSet(true)) {
                    if (abstractC3570d != null) {
                        C3634v.m9147a("pre success");
                        abstractC3570d.mo8403a((AbstractC3570d) c3556a);
                        return;
                    }
                    return;
                }
                C3634v.m9147a("pre success after timeout");
                AbstractC3635w abstractC3635w = AbstractC3635w.this;
                C3596u c3596u = abstractC3635w.f6799h;
                if (c3596u != null) {
                    c3596u.m9009a(abstractC3635w.f6800i, abstractC3635w.f6793b, "timeout_success");
                    AbstractC3635w.this.f6799h.m9013b();
                }
            }

            @Override // cn.fly.verify.AbstractC3570d
            /* renamed from: a */
            public void mo8402a(VerifyException verifyException) {
                AbstractC3570d abstractC3570d2 = abstractC3570d;
                if (abstractC3570d2 != null && !abstractC3570d2.f6518a.getAndSet(true)) {
                    C3634v.m9147a("pre fail");
                    abstractC3570d.mo8402a(verifyException);
                    return;
                }
                if (abstractC3570d != null) {
                    C3634v.m9147a("pre fail after timeout");
                    C3596u c3596u = AbstractC3635w.this.f6799h;
                    if (c3596u != null) {
                        C3595t c3595tM9011b = c3596u.m9011b("timeout_error");
                        c3595tM9011b.m8974d(AbstractC3635w.this.f6793b);
                        c3595tM9011b.m8976e(AbstractC3635w.this.f6800i);
                        c3595tM9011b.m8962b(verifyException.getCode());
                        c3595tM9011b.m8971c(verifyException.getMessage());
                        AbstractC3635w.this.f6799h.m9005a(c3595tM9011b);
                        AbstractC3635w.this.f6799h.m9013b();
                    }
                }
            }
        });
    }

    /* renamed from: c */
    public abstract void mo8397c();

    /* renamed from: c */
    public abstract void mo8398c(AbstractC3570d<C3556a> abstractC3570d);

    /* renamed from: e */
    public abstract void mo8400e(AbstractC3570d<VerifyResult> abstractC3570d);

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m9150a(C3556a c3556a, AbstractC3570d<C3556a> abstractC3570d, C3596u c3596u) {
        if (abstractC3570d != null) {
            if (c3596u != null) {
                c3596u.m9010a(this.f6800i, this.f6793b, "success_retry_count", String.valueOf(this.f6805n));
                c3596u.m9010a(this.f6800i, this.f6793b, "cell_wifi", String.valueOf(m9155d()));
            }
            abstractC3570d.mo8403a((AbstractC3570d<C3556a>) c3556a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public void m9156f(final AbstractC3570d<C3556a> abstractC3570d) {
        m9162b(new AbstractC3570d<C3556a>() { // from class: cn.fly.verify.w.2
            @Override // cn.fly.verify.AbstractC3570d
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public void mo8403a(final C3556a c3556a) {
                if (Looper.getMainLooper() == Looper.myLooper()) {
                    new AbstractC3638z() { // from class: cn.fly.verify.w.2.1
                        @Override // cn.fly.verify.AbstractC3638z
                        /* renamed from: a */
                        public void mo9164a() {
                            AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                            AbstractC3635w abstractC3635w = AbstractC3635w.this;
                            abstractC3635w.m9150a(c3556a, (AbstractC3570d<C3556a>) abstractC3570d, abstractC3635w.f6799h);
                        }
                    }.start();
                } else {
                    AbstractC3635w abstractC3635w = AbstractC3635w.this;
                    abstractC3635w.m9150a(c3556a, (AbstractC3570d<C3556a>) abstractC3570d, abstractC3635w.f6799h);
                }
            }

            @Override // cn.fly.verify.AbstractC3570d
            /* renamed from: a */
            public void mo8402a(final VerifyException verifyException) {
                if (Looper.getMainLooper() == Looper.myLooper()) {
                    new AbstractC3638z() { // from class: cn.fly.verify.w.2.2
                        @Override // cn.fly.verify.AbstractC3638z
                        /* renamed from: a */
                        public void mo9164a() {
                            AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                            AbstractC3635w abstractC3635w = AbstractC3635w.this;
                            abstractC3635w.m9151a(verifyException, (AbstractC3570d<C3556a>) abstractC3570d, abstractC3635w.f6799h);
                        }
                    }.start();
                } else {
                    AbstractC3635w abstractC3635w = AbstractC3635w.this;
                    abstractC3635w.m9151a(verifyException, (AbstractC3570d<C3556a>) abstractC3570d, abstractC3635w.f6799h);
                }
            }
        });
    }

    /* renamed from: d */
    public void m9163d(final AbstractC3570d<VerifyResult> abstractC3570d) {
        long jM8832f = C3579e.m8832f();
        C3634v.m9147a("verify starttimeout " + jM8832f);
        UIHandler.sendEmptyMessageDelayed(0, jM8832f, new Handler.Callback() { // from class: cn.fly.verify.w.5
            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                AbstractC3570d abstractC3570d2 = abstractC3570d;
                if (abstractC3570d2 == null || abstractC3570d2.f6518a.getAndSet(true)) {
                    return false;
                }
                C3634v.m9147a("auth timeout");
                abstractC3570d.mo8402a(new VerifyException(EnumC3588m.INNER_VERIFY_TIMEOUT_ERR));
                return false;
            }
        });
        mo8400e(abstractC3570d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m9151a(VerifyException verifyException, AbstractC3570d<C3556a> abstractC3570d, C3596u c3596u) {
        if (abstractC3570d != null) {
            int i11 = this.f6804m;
            if (i11 <= 0 || this.f6802k) {
                if (c3596u != null) {
                    c3596u.m9010a(this.f6800i, this.f6793b, "failure_retry_count", String.valueOf(this.f6805n));
                    c3596u.m9010a(this.f6800i, this.f6793b, "cell_wifi", String.valueOf(m9155d()));
                }
                abstractC3570d.mo8402a(verifyException);
                this.f6804m = 1;
                this.f6805n = 0;
                return;
            }
            this.f6804m = i11 - 1;
            this.f6805n++;
            C3634v.m9147a("retry count = " + this.f6805n);
            if (c3596u != null) {
                c3596u.m9010a(this.f6800i, this.f6793b, "retry", String.valueOf(this.f6805n));
                c3596u.m9010a(this.f6800i, this.f6793b, "cell_wifi", String.valueOf(m9155d()));
            }
            m9158a(abstractC3570d);
        }
    }

    /* renamed from: a */
    public void m9158a(final AbstractC3570d<C3556a> abstractC3570d) {
        if (Looper.getMainLooper() == Looper.myLooper() || this.f6802k) {
            new AbstractC3638z() { // from class: cn.fly.verify.w.1
                @Override // cn.fly.verify.AbstractC3638z
                /* renamed from: a */
                public void mo9164a() {
                    AbstractC3635w.this.m9156f(abstractC3570d);
                }
            }.start();
        } else {
            m9156f(abstractC3570d);
        }
    }

    /* renamed from: a */
    public void m9159a(C3596u c3596u) {
        this.f6799h = c3596u;
    }

    /* renamed from: a */
    public void m9160a(String str) {
        C3579e.f6557a.set(str);
        C3634v.m9147a(this.f6800i + " init , appid = " + str);
    }

    /* renamed from: a */
    public void m9161a(boolean z11) {
        this.f6802k = z11;
    }
}
