package org.repackage.com.vivo.identifier;

import android.database.ContentObserver;
import android.util.Log;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class IdentifierIdObserver extends ContentObserver {

    /* renamed from: a */
    private static final String f141480a = "VMS_SDK_Observer";

    /* renamed from: b */
    private String f141481b;

    /* renamed from: c */
    private int f141482c;

    /* renamed from: d */
    private IdentifierIdClient f141483d;

    public IdentifierIdObserver(IdentifierIdClient identifierIdClient, int i11, String str) {
        super(null);
        this.f141483d = identifierIdClient;
        this.f141482c = i11;
        this.f141481b = str;
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z11) {
        IdentifierIdClient identifierIdClient = this.f141483d;
        if (identifierIdClient != null) {
            identifierIdClient.m158272a(this.f141482c, this.f141481b);
        } else {
            Log.e(f141480a, "mIdentifierIdClient is null");
        }
    }
}
