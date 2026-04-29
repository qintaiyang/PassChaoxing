package com.coralline.sea01;

import android.annotation.SuppressLint;
import android.content.ContentProviderClient;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.RemoteException;
import androidx.core.provider.C1286c;
import com.coralline.sea01.C25351s;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.coralline.sea01.h1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25320h1 implements InterfaceC25352s0 {

    /* renamed from: a */
    public final Context f96367a;

    @Override // com.coralline.sea01.InterfaceC25352s0
    /* renamed from: a */
    public void mo103489a(InterfaceC25349r0 interfaceC25349r0) throws RemoteException {
        if (this.f96367a == null || interfaceC25349r0 == null) {
            return;
        }
        if (mo103490a()) {
            try {
                ContentProviderClient contentProviderClientAcquireContentProviderClient = this.f96367a.getContentResolver().acquireContentProviderClient(Uri.parse("content://cn.nubia.identity/identity"));
                if (contentProviderClientAcquireContentProviderClient == null) {
                    return;
                }
                Bundle bundleCall = contentProviderClientAcquireContentProviderClient.call("getOAID", null, null);
                if (Build.VERSION.SDK_INT >= 24) {
                    C1286c.m1759a(contentProviderClientAcquireContentProviderClient);
                } else {
                    contentProviderClientAcquireContentProviderClient.release();
                }
                if (bundleCall == null) {
                    throw new C25355t0("OAID query failed: bundle is null");
                }
                String string = bundleCall.getInt("code", -1) == 0 ? bundleCall.getString("id") : null;
                if (string != null && string.length() != 0) {
                    ((C25351s.b.a) interfaceC25349r0).m103626a(string);
                    return;
                }
                throw new C25355t0("OAID query failed: " + bundleCall.getString("message"));
            } catch (Exception e11) {
                e = e11;
            }
        } else {
            e = new C25355t0("Only supports Android 10.0 and above for Nubia");
        }
        ((C25351s.b.a) interfaceC25349r0).m103625a(e);
    }

    @Override // com.coralline.sea01.InterfaceC25352s0
    @SuppressLint({"AnnotateVersionCheck"})
    /* renamed from: a */
    public boolean mo103490a() {
        return Build.VERSION.SDK_INT >= 29;
    }

    public C25320h1(Context context) {
        this.f96367a = context;
    }
}
