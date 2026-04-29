package com.liulishuo.okdownload.core;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.File;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.liulishuo.okdownload.core.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class AbstractC28827a {

    /* renamed from: a */
    public static final String f108460a = "";

    /* renamed from: b */
    public static final File f108461b = new File("");

    @Nullable
    /* renamed from: b */
    public abstract String mo115042b();

    /* renamed from: c */
    public abstract int mo115043c();

    @NonNull
    /* renamed from: d */
    public abstract File mo115044d();

    @NonNull
    /* renamed from: e */
    public abstract File mo115045e();

    @NonNull
    /* renamed from: h */
    public abstract String mo115046h();

    /* renamed from: a */
    public boolean m115041a(AbstractC28827a abstractC28827a) {
        if (mo115046h().equals(abstractC28827a.mo115046h()) && !mo115046h().equals("") && !mo115044d().equals(f108461b)) {
            if (mo115045e().equals(abstractC28827a.mo115045e())) {
                return true;
            }
            if (!mo115044d().equals(abstractC28827a.mo115044d())) {
                return false;
            }
            String strMo115042b = mo115042b();
            String strMo115042b2 = abstractC28827a.mo115042b();
            if (strMo115042b2 != null && strMo115042b != null && strMo115042b2.equals(strMo115042b)) {
                return true;
            }
        }
        return false;
    }
}
