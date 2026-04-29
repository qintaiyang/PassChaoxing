package com.baidu.lbsapi.auth;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Hashtable;
import javax.crypto.NoSuchPaddingException;

@NBSInstrumented
/* renamed from: com.baidu.lbsapi.auth.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
class RunnableC4124m implements Runnable {

    /* renamed from: a */
    final /* synthetic */ int f8617a;

    /* renamed from: b */
    final /* synthetic */ boolean f8618b;

    /* renamed from: c */
    final /* synthetic */ String f8619c;

    /* renamed from: d */
    final /* synthetic */ String f8620d;

    /* renamed from: e */
    final /* synthetic */ Hashtable f8621e;

    /* renamed from: f */
    final /* synthetic */ LBSAuthManager f8622f;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC4124m(LBSAuthManager lBSAuthManager, int i9, boolean z9, String str, String str2, Hashtable hashtable) {
        this.f8622f = lBSAuthManager;
        this.f8617a = i9;
        this.f8618b = z9;
        this.f8619c = str;
        this.f8620d = str2;
        this.f8621e = hashtable;
    }

    @Override // java.lang.Runnable
    public void run() throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException {
        NBSRunnableInstrumentation.preRunMethod(this);
        C4113b.m9427a("status = " + this.f8617a + "; forced = " + this.f8618b + "checkAK = " + this.f8622f.m9415b(this.f8619c));
        int i9 = this.f8617a;
        if (i9 == 601 || this.f8618b || i9 == -1 || this.f8622f.m9415b(this.f8619c)) {
            C4113b.m9427a("authenticate sendAuthRequest");
            String[] strArrM9438b = C4115d.m9438b(LBSAuthManager.f8568a);
            if (strArrM9438b == null || strArrM9438b.length <= 1) {
                this.f8622f.m9410a(this.f8618b, this.f8620d, this.f8621e, this.f8619c, LBSAuthManager.f8569b, LBSAuthManager.f8570c, LBSAuthManager.f8571d, LBSAuthManager.f8572e);
            } else {
                C4113b.m9427a("authStrings.length:" + strArrM9438b.length);
                C4113b.m9427a("more sha1 auth");
                this.f8622f.m9411a(this.f8618b, this.f8620d, this.f8621e, strArrM9438b, this.f8619c, LBSAuthManager.f8569b, LBSAuthManager.f8570c, LBSAuthManager.f8571d, LBSAuthManager.f8572e);
            }
        } else {
            if (602 == this.f8617a) {
                C4113b.m9427a("authenticate wait ");
                if (LBSAuthManager.f8573h != null) {
                    LBSAuthManager.f8573h.m9467b();
                }
            } else {
                C4113b.m9427a("authenticate else");
            }
            this.f8622f.m9406a((String) null, this.f8619c);
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
