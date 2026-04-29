package com.bun.miitmdid.pojo;

import android.app.Activity;
import com.bun.miitmdid.interfaces.IdSupplier;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class IdSupplierImpl implements IdSupplier {
    private final String AAID;
    private final String OAID;
    private final String VAID;
    private final boolean isLimited;
    private final boolean isSupportRequestOAIDPermission;
    private final boolean isSupported;

    public IdSupplierImpl() {
        this.OAID = "";
        this.VAID = "";
        this.AAID = "";
        this.isSupported = false;
        this.isLimited = false;
        this.isSupportRequestOAIDPermission = false;
    }

    public IdSupplierImpl(String str, String str2, String str3, boolean z11, boolean z12, boolean z13) {
        this.OAID = str;
        this.VAID = str2;
        this.AAID = str3;
        this.isSupported = z11;
        this.isLimited = z12;
        this.isSupportRequestOAIDPermission = z13;
    }

    @Override // com.bun.miitmdid.interfaces.IdSupplier
    public String getAAID() {
        return this.AAID;
    }

    @Override // com.bun.miitmdid.interfaces.IdSupplier
    public String getOAID() {
        return this.OAID;
    }

    @Override // com.bun.miitmdid.interfaces.IdSupplier
    public String getVAID() {
        return this.VAID;
    }

    @Override // com.bun.miitmdid.interfaces.IdSupplier
    public boolean isLimited() {
        return this.isLimited;
    }

    @Override // com.bun.miitmdid.interfaces.IdSupplier
    public boolean isSupportRequestOAIDPermission() {
        return this.isSupportRequestOAIDPermission;
    }

    @Override // com.bun.miitmdid.interfaces.IdSupplier
    public boolean isSupported() {
        return this.isSupported;
    }

    @Override // com.bun.miitmdid.interfaces.IdSupplier
    public void requestOAIDPermission(Activity activity, int i11) {
    }
}
