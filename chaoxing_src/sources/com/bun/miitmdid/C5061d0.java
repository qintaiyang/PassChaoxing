package com.bun.miitmdid;

import android.app.Activity;
import android.content.Context;

/* renamed from: com.bun.miitmdid.d0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5061d0 extends AbstractC5080n {

    /* renamed from: g */
    public String f14863g;

    /* renamed from: h */
    public Context f14864h;

    /* renamed from: a */
    public native boolean m15133a(Activity activity, int i9);

    @Override // com.bun.miitmdid.AbstractC5080n
    /* renamed from: b */
    public native C5066g mo15119b();

    @Override // com.bun.miitmdid.AbstractC5080n, com.bun.miitmdid.interfaces.IdSupplier
    public native String getAAID();

    @Override // com.bun.miitmdid.AbstractC5080n, com.bun.miitmdid.interfaces.IdSupplier
    public native String getOAID();

    @Override // com.bun.miitmdid.AbstractC5080n, com.bun.miitmdid.interfaces.IdSupplier
    public native String getVAID();

    @Override // com.bun.miitmdid.AbstractC5080n, com.bun.miitmdid.interfaces.IdSupplier
    public native boolean isLimited();

    @Override // com.bun.miitmdid.AbstractC5080n, com.bun.miitmdid.interfaces.IdSupplier
    public native boolean isSupported();

    @Override // com.bun.miitmdid.AbstractC5082o, com.bun.miitmdid.interfaces.IdSupplier
    public native void requestOAIDPermission(Activity activity, int i9);

    public C5061d0(Context context, String str) {
        this.f14864h = checkContext(context);
        this.f14863g = str;
    }
}
