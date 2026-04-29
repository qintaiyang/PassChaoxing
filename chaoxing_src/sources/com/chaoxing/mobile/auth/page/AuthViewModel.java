package com.chaoxing.mobile.auth.page;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AuthViewModel extends AndroidViewModel {

    /* renamed from: a */
    public String f27841a;

    /* renamed from: a */
    public String m32239a() {
        return this.f27841a;
    }

    /* renamed from: b */
    public void m32240b(String params) {
        this.f27841a = params;
    }

    public AuthViewModel(@NonNull Application application) {
        super(application);
    }
}
