package com.bun.miitmdid;

import android.app.Activity;
import android.content.Context;

/* renamed from: com.bun.miitmdid.d0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5587d0 extends AbstractC5606n {

    /* renamed from: g */
    public String f16590g;

    /* renamed from: h */
    public Context f16591h;

    /* renamed from: a */
    public native boolean m18403a(Activity activity, int i11);

    @Override // com.bun.miitmdid.AbstractC5606n
    /* renamed from: b */
    public native C5592g mo18389b();

    @Override // com.bun.miitmdid.AbstractC5606n, com.bun.miitmdid.interfaces.IdSupplier
    public native String getAAID();

    @Override // com.bun.miitmdid.AbstractC5606n, com.bun.miitmdid.interfaces.IdSupplier
    public native String getOAID();

    @Override // com.bun.miitmdid.AbstractC5606n, com.bun.miitmdid.interfaces.IdSupplier
    public native String getVAID();

    @Override // com.bun.miitmdid.AbstractC5606n, com.bun.miitmdid.interfaces.IdSupplier
    public native boolean isLimited();

    @Override // com.bun.miitmdid.AbstractC5606n, com.bun.miitmdid.interfaces.IdSupplier
    public native boolean isSupported();

    @Override // com.bun.miitmdid.AbstractC5608o, com.bun.miitmdid.interfaces.IdSupplier
    public native void requestOAIDPermission(Activity activity, int i11);

    public C5587d0(Context context, String str) {
        this.f16591h = checkContext(context);
        this.f16590g = str;
    }
}
