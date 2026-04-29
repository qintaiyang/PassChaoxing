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
class RunnableC4650m implements Runnable {

    /* renamed from: a */
    final /* synthetic */ int f10344a;

    /* renamed from: b */
    final /* synthetic */ boolean f10345b;

    /* renamed from: c */
    final /* synthetic */ String f10346c;

    /* renamed from: d */
    final /* synthetic */ String f10347d;

    /* renamed from: e */
    final /* synthetic */ Hashtable f10348e;

    /* renamed from: f */
    final /* synthetic */ LBSAuthManager f10349f;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC4650m(LBSAuthManager lBSAuthManager, int i11, boolean z11, String str, String str2, Hashtable hashtable) {
        this.f10349f = lBSAuthManager;
        this.f10344a = i11;
        this.f10345b = z11;
        this.f10346c = str;
        this.f10347d = str2;
        this.f10348e = hashtable;
    }

    @Override // java.lang.Runnable
    public void run() throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException {
        NBSRunnableInstrumentation.preRunMethod(this);
        C4639b.m12708a("status = " + this.f10344a + "; forced = " + this.f10345b + "checkAK = " + this.f10349f.m12696b(this.f10346c));
        int i11 = this.f10344a;
        if (i11 == 601 || this.f10345b || i11 == -1 || this.f10349f.m12696b(this.f10346c)) {
            C4639b.m12708a("authenticate sendAuthRequest");
            String[] strArrM12719b = C4641d.m12719b(LBSAuthManager.f10295a);
            if (strArrM12719b == null || strArrM12719b.length <= 1) {
                this.f10349f.m12691a(this.f10345b, this.f10347d, this.f10348e, this.f10346c, LBSAuthManager.f10296b, LBSAuthManager.f10297c, LBSAuthManager.f10298d, LBSAuthManager.f10299e);
            } else {
                C4639b.m12708a("authStrings.length:" + strArrM12719b.length);
                C4639b.m12708a("more sha1 auth");
                this.f10349f.m12692a(this.f10345b, this.f10347d, this.f10348e, strArrM12719b, this.f10346c, LBSAuthManager.f10296b, LBSAuthManager.f10297c, LBSAuthManager.f10298d, LBSAuthManager.f10299e);
            }
        } else {
            if (602 == this.f10344a) {
                C4639b.m12708a("authenticate wait ");
                if (LBSAuthManager.f10300h != null) {
                    LBSAuthManager.f10300h.m12748b();
                }
            } else {
                C4639b.m12708a("authenticate else");
            }
            this.f10349f.m12687a((String) null, this.f10346c);
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
