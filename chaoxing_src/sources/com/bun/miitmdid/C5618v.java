package com.bun.miitmdid;

import android.app.Activity;
import android.content.Context;
import com.heytap.openid.bean.OpenIDInfo;
import com.heytap.openid.sdk.OpenIDSDK;

/* renamed from: com.bun.miitmdid.v */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5618v extends AbstractC5606n {

    /* renamed from: g */
    public Context f16671g;

    /* renamed from: h */
    public OpenIDInfo f16672h;

    @Override // com.bun.miitmdid.AbstractC5606n
    /* renamed from: b */
    public native C5592g mo18389b();

    /* renamed from: c */
    public final native void m18467c();

    @Override // com.bun.miitmdid.AbstractC5606n, com.bun.miitmdid.interfaces.IIdProvider
    public native void doStart();

    @Override // com.bun.miitmdid.AbstractC5608o, com.bun.miitmdid.interfaces.IdSupplier
    public native void requestOAIDPermission(Activity activity, int i11);

    public C5618v(Context context) {
        this.f16671g = context;
        Context contextCheckContext = checkContext(context);
        this.f16671g = contextCheckContext;
        OpenIDSDK.init(contextCheckContext);
        if (C5605m0.f16636a) {
            OpenIDSDK.setLoggable(true);
        }
    }
}
