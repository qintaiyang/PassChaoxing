package com.efs.sdk.base.core.util.p286a;

import androidx.annotation.NonNull;
import com.efs.sdk.base.core.util.concurrent.RunnableC25545d;
import com.efs.sdk.base.http.HttpResponse;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.efs.sdk.base.core.util.a.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class C25538c extends RunnableC25545d<HttpResponse> {

    /* renamed from: a */
    public C25537b f97275a;

    @NonNull
    /* renamed from: b */
    public final HttpResponse m104389b() {
        this.f97275a.f97272e = "post";
        return m104398a();
    }

    public C25538c(@NonNull C25537b c25537b) {
        super(c25537b);
        this.f97275a = c25537b;
    }
}
