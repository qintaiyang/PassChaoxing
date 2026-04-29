package com.umeng.crash;

import android.util.Log;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.crash.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
final class C30978h implements InterfaceC30977g {

    /* renamed from: a */
    static boolean f119553a;

    @Override // com.umeng.crash.InterfaceC30977g
    /* renamed from: a */
    public final void mo126526a(String str, String str2) {
        if (f119553a) {
            Log.d(str, str2);
        }
    }

    @Override // com.umeng.crash.InterfaceC30977g
    /* renamed from: b */
    public final void mo126528b(String str, String str2) {
        if (f119553a) {
            Log.i(str, str2);
        }
    }

    @Override // com.umeng.crash.InterfaceC30977g
    /* renamed from: c */
    public final void mo126529c(String str, String str2) {
        if (f119553a) {
            Log.w(str, str2);
        }
    }

    @Override // com.umeng.crash.InterfaceC30977g
    /* renamed from: d */
    public final void mo126530d(String str, String str2) {
        if (f119553a) {
            Log.e(str, str2);
        }
    }

    @Override // com.umeng.crash.InterfaceC30977g
    /* renamed from: a */
    public final void mo126527a(String str, String str2, Throwable th2) {
        if (f119553a) {
            Log.e(str, str2, th2);
        }
    }
}
