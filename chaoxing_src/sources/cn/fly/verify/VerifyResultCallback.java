package cn.fly.verify;

import cn.fly.tools.proguard.PublicMemberKeeper;
import cn.fly.verify.ResultCallback;
import cn.fly.verify.datatype.VerifyResult;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public interface VerifyResultCallback extends PublicMemberKeeper {

    /* renamed from: cn.fly.verify.VerifyResultCallback$a */
    public interface InterfaceC3552a {
        /* renamed from: a */
        void m8357a();
    }

    /* renamed from: cn.fly.verify.VerifyResultCallback$b */
    public interface InterfaceC3553b {
        /* renamed from: a */
        void m8358a();
    }

    /* renamed from: cn.fly.verify.VerifyResultCallback$c */
    public static class C3554c extends ResultCallback.C3549b<VerifyResult> implements PublicMemberKeeper {

        /* renamed from: a */
        private InterfaceC3553b f6166a;

        /* renamed from: b */
        private InterfaceC3552a f6167b;
    }

    void initCallback(C3554c c3554c);

    /* renamed from: cn.fly.verify.VerifyResultCallback$d */
    public static class C3555d extends ResultCallback.C3548a<VerifyResult> {

        /* renamed from: c */
        public InterfaceC3553b f6168c;

        /* renamed from: d */
        public InterfaceC3552a f6169d;

        public C3555d(C3554c c3554c) {
            super(c3554c);
            this.f6168c = c3554c.f6166a;
            this.f6169d = c3554c.f6167b;
        }
    }
}
