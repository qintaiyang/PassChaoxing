package cn.fly.verify;

import cn.fly.tools.proguard.PublicMemberKeeper;
import cn.fly.verify.common.exception.VerifyException;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public interface ResultCallback<R> extends PublicMemberKeeper {

    /* renamed from: cn.fly.verify.ResultCallback$b */
    public static class C3549b<R> implements PublicMemberKeeper {

        /* renamed from: a */
        private InterfaceC3550c<R> f6164a;

        /* renamed from: b */
        private InterfaceC3551d f6165b;
    }

    /* renamed from: cn.fly.verify.ResultCallback$c */
    public interface InterfaceC3550c<R> {
        /* renamed from: a */
        void m8355a(R r11);
    }

    /* renamed from: cn.fly.verify.ResultCallback$d */
    public interface InterfaceC3551d {
        /* renamed from: a */
        void m8356a(VerifyException verifyException);
    }

    void initCallback(C3549b<R> c3549b);

    /* renamed from: cn.fly.verify.ResultCallback$a */
    public static class C3548a<R> {

        /* renamed from: a */
        public final InterfaceC3550c<R> f6162a;

        /* renamed from: b */
        public final InterfaceC3551d f6163b;

        public C3548a(C3549b<R> c3549b) {
            this.f6162a = ((C3549b) c3549b).f6164a;
            this.f6163b = ((C3549b) c3549b).f6165b;
        }
    }
}
