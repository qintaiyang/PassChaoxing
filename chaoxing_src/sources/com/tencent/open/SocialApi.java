package com.tencent.open;

import android.app.Activity;
import android.os.Bundle;
import com.tencent.connect.C30317a;
import com.tencent.connect.auth.QQToken;
import com.tencent.tauth.IUiListener;
import java.security.NoSuchAlgorithmException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class SocialApi {

    /* renamed from: a */
    private SocialApiIml f115602a;

    public void ask(Activity activity, Bundle bundle, IUiListener iUiListener) throws NoSuchAlgorithmException {
        if (C30317a.m122763a("SocialApi", iUiListener)) {
            return;
        }
        this.f115602a.ask(activity, bundle, iUiListener);
    }

    public void gift(Activity activity, Bundle bundle, IUiListener iUiListener) throws NoSuchAlgorithmException {
        if (C30317a.m122763a("SocialApi", iUiListener)) {
            return;
        }
        this.f115602a.gift(activity, bundle, iUiListener);
    }

    public void invite(Activity activity, Bundle bundle, IUiListener iUiListener) throws NoSuchAlgorithmException {
        if (C30317a.m122763a("SocialApi", iUiListener)) {
            return;
        }
        this.f115602a.invite(activity, bundle, iUiListener);
    }

    public void story(Activity activity, Bundle bundle, IUiListener iUiListener) throws NoSuchAlgorithmException {
        if (C30317a.m122763a("SocialApi", iUiListener)) {
            return;
        }
        this.f115602a.story(activity, bundle, iUiListener);
    }

    public SocialApi(QQToken qQToken) {
        this.f115602a = new SocialApiIml(qQToken);
    }
}
