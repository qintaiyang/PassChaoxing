package com.bun.miitmdid;

import android.app.Activity;
import android.content.Context;
import com.heytap.openid.bean.OpenIDInfo;
import com.heytap.openid.sdk.OpenIDSDK;

/* renamed from: com.bun.miitmdid.v */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5092v extends AbstractC5080n {

    /* renamed from: g */
    public Context f14944g;

    /* renamed from: h */
    public OpenIDInfo f14945h;

    @Override // com.bun.miitmdid.AbstractC5080n
    /* renamed from: b */
    public native C5066g mo15119b();

    /* renamed from: c */
    public final native void m15197c();

    @Override // com.bun.miitmdid.AbstractC5080n, com.bun.miitmdid.interfaces.IIdProvider
    public native void doStart();

    @Override // com.bun.miitmdid.AbstractC5082o, com.bun.miitmdid.interfaces.IdSupplier
    public native void requestOAIDPermission(Activity activity, int i9);

    public C5092v(Context context) {
        this.f14944g = context;
        Context contextCheckContext = checkContext(context);
        this.f14944g = contextCheckContext;
        OpenIDSDK.init(contextCheckContext);
        if (C5079m0.f14909a) {
            OpenIDSDK.setLoggable(true);
        }
    }
}
