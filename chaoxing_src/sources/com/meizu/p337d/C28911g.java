package com.meizu.p337d;

import android.content.Context;
import com.meizu.cloud.pushsdk.util.MzSystemUtils;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.meizu.d.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28911g extends C28912h<InterfaceC28910f> implements InterfaceC28910f {

    /* renamed from: d */
    private static C28911g f108785d;

    /* renamed from: c */
    private boolean f108786c;

    /* renamed from: c */
    public static C28911g m115562c() {
        if (f108785d == null) {
            synchronized (C28911g.class) {
                try {
                    if (f108785d == null) {
                        f108785d = new C28911g(new C28906b());
                    }
                } finally {
                }
            }
        }
        return f108785d;
    }

    /* renamed from: a */
    public void m115563a(Context context) {
        m115564a(context, (String) null);
    }

    @Override // com.meizu.p337d.InterfaceC28910f
    /* renamed from: b */
    public void mo115549b(String str, String str2) {
        m115565b().mo115549b(str, str2);
    }

    /* renamed from: a */
    public void m115564a(Context context, String str) {
        if (this.f108786c) {
            return;
        }
        this.f108786c = true;
        mo115547a((context.getApplicationInfo().flags & 2) != 0);
        if (str == null) {
            str = MzSystemUtils.getDocumentsPath(context) + "/pushSdk/" + context.getPackageName();
        }
        mo115544a(str);
    }

    @Override // com.meizu.p337d.InterfaceC28910f
    /* renamed from: b */
    public void mo115550b(boolean z11) {
        m115565b().mo115550b(z11);
    }

    @Override // com.meizu.p337d.InterfaceC28910f
    /* renamed from: c */
    public void mo115551c(String str, String str2) {
        m115565b().mo115551c(str, str2);
    }

    private C28911g(InterfaceC28910f interfaceC28910f) {
        super(interfaceC28910f);
        this.f108786c = false;
    }

    @Override // com.meizu.p337d.InterfaceC28910f
    /* renamed from: a */
    public void mo115544a(String str) {
        m115565b().mo115544a(str);
    }

    @Override // com.meizu.p337d.InterfaceC28910f
    /* renamed from: d */
    public void mo115552d(String str, String str2) {
        m115565b().mo115552d(str, str2);
    }

    @Override // com.meizu.p337d.InterfaceC28910f
    /* renamed from: a */
    public void mo115545a(String str, String str2) {
        m115565b().mo115545a(str, str2);
    }

    @Override // com.meizu.p337d.InterfaceC28910f
    /* renamed from: a */
    public void mo115546a(String str, String str2, Throwable th2) {
        m115565b().mo115546a(str, str2, th2);
    }

    @Override // com.meizu.p337d.InterfaceC28910f
    /* renamed from: a */
    public void mo115547a(boolean z11) {
        m115565b().mo115547a(z11);
    }

    @Override // com.meizu.p337d.InterfaceC28910f
    /* renamed from: a */
    public boolean mo115548a() {
        return m115565b().mo115548a();
    }
}
