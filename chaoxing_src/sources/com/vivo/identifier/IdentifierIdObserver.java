package com.vivo.identifier;

import android.database.ContentObserver;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class IdentifierIdObserver extends ContentObserver {
    private static final String TAG = "VMS_SDK_Observer";
    private String mAppId;
    private IdentifierIdClient mIdentifierIdClient;
    private int mType;

    public IdentifierIdObserver(IdentifierIdClient identifierIdClient, int i11, String str) {
        super(null);
        this.mIdentifierIdClient = identifierIdClient;
        this.mType = i11;
        this.mAppId = str;
    }

    @Override // android.database.ContentObserver
    public native void onChange(boolean z11);
}
