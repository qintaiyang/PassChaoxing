package com.chaoxing.android.log;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.android.log.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C6332a implements InterfaceC6347p {

    /* renamed from: a */
    public int f19480a = -1;

    /* renamed from: b */
    public int f19481b = 1;

    @Override // com.chaoxing.android.log.InterfaceC6347p
    /* renamed from: d */
    public void mo22905d(@NonNull String str, @Nullable String str2) {
        android.util.Log.d(str, C6350s.m23016c(this.f19480a, this.f19481b, false, null) + str2);
    }

    @Override // com.chaoxing.android.log.InterfaceC6347p
    /* renamed from: e */
    public void mo22907e(@NonNull String str, @Nullable String str2) {
        android.util.Log.e(str, C6350s.m23016c(this.f19480a, this.f19481b, false, null) + str2);
    }

    @Override // com.chaoxing.android.log.InterfaceC6347p
    /* renamed from: w */
    public void mo22911w(@NonNull String str, @Nullable String str2) {
        android.util.Log.w(str, C6350s.m23016c(this.f19480a, this.f19481b, false, null) + str2);
    }

    @Override // com.chaoxing.android.log.InterfaceC6347p
    /* renamed from: a */
    public void mo22902a(@NonNull String str, @Nullable String str2, @Nullable Throwable th2) {
        android.util.Log.v(str, C6350s.m23016c(this.f19480a, this.f19481b, false, null) + str2, th2);
    }

    @Override // com.chaoxing.android.log.InterfaceC6347p
    /* renamed from: b */
    public void mo22903b(@NonNull String str, @Nullable String str2, @Nullable Throwable th2) {
        android.util.Log.i(str, C6350s.m23016c(this.f19480a, this.f19481b, false, null) + str2, th2);
    }

    /* renamed from: c */
    public void m22904c(int i11) {
        this.f19480a = i11;
    }

    @Override // com.chaoxing.android.log.InterfaceC6347p
    /* renamed from: d */
    public void mo22906d(@NonNull String str, @Nullable String str2, @Nullable Throwable th2) {
        android.util.Log.d(str, C6350s.m23016c(this.f19480a, this.f19481b, false, null) + str2, th2);
    }

    @Override // com.chaoxing.android.log.InterfaceC6347p
    /* renamed from: e */
    public void mo22908e(@NonNull String str, @Nullable String str2, @Nullable Throwable th2) {
        android.util.Log.e(str, C6350s.m23016c(this.f19480a, this.f19481b, false, null) + str2, th2);
    }

    @Override // com.chaoxing.android.log.InterfaceC6347p
    /* renamed from: i */
    public void mo22909i(@NonNull String str, @Nullable String str2) {
        android.util.Log.i(str, C6350s.m23016c(this.f19480a, this.f19481b, false, null) + str2);
    }

    @Override // com.chaoxing.android.log.InterfaceC6347p
    /* renamed from: v */
    public void mo22910v(@NonNull String str, @Nullable String str2) {
        android.util.Log.v(str, C6350s.m23016c(this.f19480a, this.f19481b, false, null) + str2);
    }

    @Override // com.chaoxing.android.log.InterfaceC6347p
    /* renamed from: w */
    public void mo22912w(@NonNull String str, @Nullable String str2, @Nullable Throwable th2) {
        android.util.Log.w(str, C6350s.m23016c(this.f19480a, this.f19481b, false, null) + str2, th2);
    }

    @Override // com.chaoxing.android.log.InterfaceC6347p
    /* renamed from: w */
    public void mo22913w(@NonNull String str, @Nullable Throwable th2) {
        android.util.Log.w(str, C6350s.m23016c(this.f19480a, this.f19481b, false, null), th2);
    }
}
