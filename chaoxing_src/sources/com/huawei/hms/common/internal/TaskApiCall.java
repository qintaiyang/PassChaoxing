package com.huawei.hms.common.internal;

import android.os.Parcelable;
import com.huawei.hmf.tasks.CancellationToken;
import com.huawei.hmf.tasks.TaskCompletionSource;
import com.huawei.hms.common.internal.AnyClient;
import com.huawei.hms.support.log.HMSLog;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class TaskApiCall<ClientT extends AnyClient, ResultT> {

    /* renamed from: a */
    private final String f102845a;

    /* renamed from: b */
    private final String f102846b;

    /* renamed from: c */
    private Parcelable f102847c;

    /* renamed from: d */
    private String f102848d;

    /* renamed from: e */
    private CancellationToken f102849e;

    /* renamed from: f */
    private int f102850f;

    @Deprecated
    public TaskApiCall(String str, String str2) {
        this.f102850f = 1;
        this.f102845a = str;
        this.f102846b = str2;
        this.f102847c = null;
        this.f102848d = null;
    }

    public abstract void doExecute(ClientT clientt, ResponseErrorCode responseErrorCode, String str, TaskCompletionSource<ResultT> taskCompletionSource);

    public int getApiLevel() {
        return this.f102850f;
    }

    public Parcelable getParcelable() {
        return this.f102847c;
    }

    public String getRequestJson() {
        return this.f102846b;
    }

    public CancellationToken getToken() {
        return this.f102849e;
    }

    public String getTransactionId() {
        return this.f102848d;
    }

    public String getUri() {
        return this.f102845a;
    }

    public final void onResponse(ClientT clientt, ResponseErrorCode responseErrorCode, String str, TaskCompletionSource<ResultT> taskCompletionSource) {
        CancellationToken cancellationToken = this.f102849e;
        if (cancellationToken != null && cancellationToken.isCancellationRequested()) {
            HMSLog.m112536i("TaskApiCall", "This Task has been canceled, uri:" + this.f102845a + ", transactionId:" + this.f102848d);
            return;
        }
        HMSLog.m112536i("TaskApiCall", "doExecute, uri:" + this.f102845a + ", errorCode:" + responseErrorCode.getErrorCode() + ", transactionId:" + this.f102848d);
        doExecute(clientt, responseErrorCode, str, taskCompletionSource);
    }

    public void setApiLevel(int i11) {
        this.f102850f = i11;
    }

    public void setParcelable(Parcelable parcelable) {
        this.f102847c = parcelable;
    }

    public void setToken(CancellationToken cancellationToken) {
        this.f102849e = cancellationToken;
    }

    public void setTransactionId(String str) {
        this.f102848d = str;
    }

    @Deprecated
    public int getMinApkVersion() {
        return 30000000;
    }

    public TaskApiCall(String str, String str2, String str3) {
        this.f102850f = 1;
        this.f102845a = str;
        this.f102846b = str2;
        this.f102847c = null;
        this.f102848d = str3;
    }

    public TaskApiCall(String str, String str2, String str3, int i11) {
        this.f102845a = str;
        this.f102846b = str2;
        this.f102847c = null;
        this.f102848d = str3;
        this.f102850f = i11;
    }
}
