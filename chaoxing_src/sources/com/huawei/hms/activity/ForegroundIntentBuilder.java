package com.huawei.hms.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.huawei.hms.activity.internal.BusResponseCallback;
import com.huawei.hms.activity.internal.ForegroundBusResponseMgr;
import com.huawei.hms.activity.internal.ForegroundInnerHeader;
import com.huawei.hms.common.internal.RequestHeader;
import com.huawei.hms.common.internal.TransactionIdCreater;
import com.huawei.hms.support.api.entity.core.CoreNaming;
import com.huawei.hms.utils.Util;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class ForegroundIntentBuilder {

    /* renamed from: a */
    private Activity f102546a;

    /* renamed from: b */
    private RequestHeader f102547b;

    /* renamed from: c */
    private String f102548c;

    /* renamed from: d */
    private ForegroundInnerHeader f102549d;

    /* renamed from: e */
    private String f102550e;

    /* renamed from: f */
    private Context f102551f;

    public ForegroundIntentBuilder setResponseCallback(String str, BusResponseCallback busResponseCallback) {
        this.f102549d.setResponseCallbackKey(str);
        ForegroundBusResponseMgr.getInstance().registerObserver(str, busResponseCallback);
        return this;
    }

    public Intent build() {
        String packageName;
        String appId;
        Intent intentStartBridgeActivity = BridgeActivity.getIntentStartBridgeActivity(this.f102546a, ForegroundBusDelegate.class.getName());
        Context context = this.f102551f;
        if (context != null) {
            packageName = context.getPackageName();
            appId = Util.getAppId(this.f102551f);
        } else {
            packageName = this.f102546a.getPackageName();
            appId = Util.getAppId(this.f102546a);
        }
        if (this.f102547b.getAppID() == null) {
            this.f102547b.setAppID(appId + "|");
        } else {
            this.f102547b.setAppID(appId + "|" + this.f102547b.getAppID());
        }
        if (TextUtils.isEmpty(this.f102547b.getTransactionId())) {
            RequestHeader requestHeader = this.f102547b;
            requestHeader.setTransactionId(TransactionIdCreater.getId(requestHeader.getAppID(), CoreNaming.HUBREQUEST));
        }
        this.f102547b.setPkgName(packageName);
        intentStartBridgeActivity.putExtra(ForegroundBusDelegate.HMS_FOREGROUND_REQ_HEADER, this.f102547b.toJson());
        intentStartBridgeActivity.putExtra(ForegroundBusDelegate.HMS_FOREGROUND_REQ_BODY, this.f102548c);
        intentStartBridgeActivity.putExtra(ForegroundBusDelegate.HMS_FOREGROUND_REQ_INNER, this.f102549d.toJson());
        if (!TextUtils.isEmpty(this.f102550e)) {
            intentStartBridgeActivity.putExtra(ForegroundBusDelegate.INNER_PKG_NAME, this.f102550e);
        }
        return intentStartBridgeActivity;
    }

    public ForegroundIntentBuilder setAction(String str) {
        this.f102547b.setApiName(str);
        return this;
    }

    public ForegroundIntentBuilder setApiLevel(int i11) {
        this.f102547b.setApiLevel(i11);
        return this;
    }

    public ForegroundIntentBuilder setApplicationContext(Context context) {
        this.f102551f = context;
        return this;
    }

    public ForegroundIntentBuilder setInnerHms() {
        this.f102550e = this.f102546a.getPackageName();
        return this;
    }

    public ForegroundIntentBuilder setKitSdkVersion(int i11) {
        this.f102547b.setKitSdkVersion(i11);
        return this;
    }

    public ForegroundIntentBuilder setMinApkVersion(int i11) {
        this.f102549d.setApkVersion(i11);
        return this;
    }

    public ForegroundIntentBuilder setRequestBody(String str) {
        this.f102548c = str;
        return this;
    }

    public ForegroundIntentBuilder setServiceName(String str) {
        this.f102547b.setSrvName(str);
        return this;
    }

    public ForegroundIntentBuilder setSubAppId(String str) {
        this.f102547b.setAppID(str);
        return this;
    }

    public ForegroundIntentBuilder setTransactionId(String str) {
        this.f102547b.setTransactionId(str);
        return this;
    }

    public ForegroundIntentBuilder(Activity activity) throws IllegalArgumentException {
        if (activity != null) {
            this.f102546a = activity;
            RequestHeader requestHeader = new RequestHeader();
            this.f102547b = requestHeader;
            requestHeader.setSdkVersion(61100302);
            this.f102548c = "";
            ForegroundInnerHeader foregroundInnerHeader = new ForegroundInnerHeader();
            this.f102549d = foregroundInnerHeader;
            foregroundInnerHeader.setApkVersion(30000000);
            return;
        }
        throw new IllegalArgumentException("listener must not be null.");
    }

    public static void registerResponseCallback(String str, BusResponseCallback busResponseCallback) {
        ForegroundBusResponseMgr.getInstance().registerObserver(str, busResponseCallback);
    }

    public static void unregisterResponseCallback(String str) {
        ForegroundBusResponseMgr.getInstance().unRegisterObserver(str);
    }

    public ForegroundIntentBuilder setResponseCallback(String str) {
        this.f102549d.setResponseCallbackKey(str);
        return this;
    }
}
