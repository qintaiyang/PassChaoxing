package com.efs.sdk.base.core.util.p286a;

import androidx.annotation.Nullable;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.core.util.concurrent.InterfaceC25544c;
import com.efs.sdk.base.http.HttpEnv;
import com.efs.sdk.base.http.HttpResponse;
import java.io.File;
import java.util.Map;
import uz.C40592d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.efs.sdk.base.core.util.a.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class C25537b implements InterfaceC25544c<HttpResponse> {

    /* renamed from: a */
    String f97268a;

    /* renamed from: b */
    Map<String, String> f97269b;

    /* renamed from: c */
    public byte[] f97270c;

    /* renamed from: d */
    public File f97271d;

    /* renamed from: e */
    public String f97272e;

    /* renamed from: f */
    public Map<String, String> f97273f;

    /* renamed from: g */
    public boolean f97274g = false;

    @Override // com.efs.sdk.base.core.util.concurrent.InterfaceC25544c
    @Nullable
    /* renamed from: a */
    public final /* synthetic */ HttpResponse mo104388a() {
        String str = this.f97272e;
        str.getClass();
        if (str.equals(C40592d.f148095f)) {
            return HttpEnv.getInstance().getHttpUtil().get(this.f97268a, this.f97269b);
        }
        if (str.equals("post")) {
            byte[] bArr = this.f97270c;
            return (bArr == null || bArr.length <= 0) ? HttpEnv.getInstance().getHttpUtil().post(this.f97268a, this.f97269b, this.f97271d) : this.f97274g ? HttpEnv.getInstance().getHttpUtil().postAsFile(this.f97268a, this.f97269b, this.f97270c) : HttpEnv.getInstance().getHttpUtil().post(this.f97268a, this.f97269b, this.f97270c);
        }
        Log.m104355e("efs.util.http", "request not support method '" + this.f97272e + "'");
        return null;
    }
}
