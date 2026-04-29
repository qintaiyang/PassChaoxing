package com.huawei.hms.api;

import android.content.Intent;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class UserRecoverableException extends Exception {
    private final Intent mIntent;

    public Intent getIntent() {
        return new Intent(this.mIntent);
    }

    public UserRecoverableException(String str, Intent intent) {
        super(str);
        this.mIntent = intent;
    }
}
