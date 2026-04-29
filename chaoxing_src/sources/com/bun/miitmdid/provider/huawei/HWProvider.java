package com.bun.miitmdid.provider.huawei;

import android.content.Context;
import com.bun.miitmdid.AbstractC5604m;
import com.bun.miitmdid.C5605m0;
import com.bun.miitmdid.provider.huawei.HWProvider;
import com.huawei.hmf.tasks.OnFailureListener;
import com.huawei.hmf.tasks.OnSuccessListener;
import com.huawei.hms.aaid.HmsInstanceId;
import com.huawei.hms.aaid.entity.AAIDResult;
import com.huawei.hms.ads.identifier.AdvertisingIdClient;
import com.huawei.hms.opendevice.OpenDevice;
import com.huawei.hms.support.api.opendevice.OdidResult;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class HWProvider extends AbstractC5604m {
    public static final String TAG = "HWProvider";
    private AdvertisingIdClient.Info mAdvertisingIdInfo;
    private int mCallbackCount;
    public Context mContext;

    private native void finishCallback();

    private native void initCallbackCount();

    private native boolean isClassExists(String str);

    @Override // com.bun.miitmdid.interfaces.IIdProvider
    public native void doStart();

    public native void getIdOAID();

    @Override // com.bun.miitmdid.AbstractC5604m, com.bun.miitmdid.interfaces.IdSupplier
    public native boolean isLimited();

    @Override // com.bun.miitmdid.AbstractC5604m, com.bun.miitmdid.interfaces.IIdProvider
    public native boolean isSync();

    @Override // com.bun.miitmdid.interfaces.IIdProvider
    public native void shutDown();

    public HWProvider(Context context) {
        this.mContext = checkContext(context);
        C5605m0.m18447c(TAG, "enter into HWProvider");
    }

    /* renamed from: a */
    public static /* synthetic */ void m18458a(HWProvider hWProvider, Exception exc) {
        hWProvider.finishCallback();
        C5605m0.m18444a(TAG, "getVAID failed, catch exception : " + exc);
    }

    /* renamed from: g */
    public static /* synthetic */ void m18459g(HWProvider hWProvider, Exception exc) {
        hWProvider.finishCallback();
        C5605m0.m18444a(TAG, "getAAID failed, catch exception: " + exc);
    }

    /* renamed from: k */
    public static /* synthetic */ void m18460k(HWProvider hWProvider, AAIDResult aAIDResult) {
        hWProvider.getClass();
        hWProvider.AAIDCache = aAIDResult.getId();
        hWProvider.finishCallback();
        C5605m0.m18444a(TAG, "getAAID successfully, aaid is " + hWProvider.AAIDCache);
    }

    /* renamed from: n */
    public static /* synthetic */ void m18461n(HWProvider hWProvider, OdidResult odidResult) {
        hWProvider.getClass();
        hWProvider.VAIDCache = odidResult.getId();
        hWProvider.finishCallback();
        C5605m0.m18444a(TAG, "getVAID successfully, the VAID is " + hWProvider.VAIDCache);
    }

    public void getIdAAID() {
        if (!isGetOAID()) {
            this.isSupportedCache = true;
        }
        if (!isClassExists("com.huawei.hms.opendevice.OpenDevice")) {
            C5605m0.m18444a(TAG, "no combined class to unsupport get AAID ");
            this.AAIDCache = "";
            finishCallback();
            return;
        }
        HmsInstanceId.getInstance(this.mContext).getAAID().addOnSuccessListener(new OnSuccessListener() { // from class: f4.a
            @Override // com.huawei.hmf.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                HWProvider.m18460k(this.f127053a, (AAIDResult) obj);
            }
        }).addOnFailureListener(new OnFailureListener() { // from class: f4.b
            @Override // com.huawei.hmf.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                HWProvider.m18459g(this.f127054a, exc);
            }
        });
    }

    public void getIdVAID() {
        if (!isGetOAID()) {
            this.isSupportedCache = true;
        }
        if (!isClassExists("com.huawei.hms.opendevice.OpenDevice")) {
            C5605m0.m18444a(TAG, "no combined class to unsupport get VAID ");
            this.VAIDCache = "";
            finishCallback();
            return;
        }
        OpenDevice.getOpenDeviceClient(this.mContext).getOdid().addOnSuccessListener(new OnSuccessListener() { // from class: f4.c
            @Override // com.huawei.hmf.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                HWProvider.m18461n(this.f127055a, (OdidResult) obj);
            }
        }).addOnFailureListener(new OnFailureListener() { // from class: f4.d
            @Override // com.huawei.hmf.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                HWProvider.m18458a(this.f127056a, exc);
            }
        });
    }
}
