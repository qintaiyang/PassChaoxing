package com.baidu.mshield.p154ac;

import android.content.Context;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.util.Pair;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.ac.FI */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public interface InterfaceC5027FI {
    /* renamed from: ad */
    byte[] mo15250ad(byte[] bArr, byte[] bArr2);

    /* renamed from: ae */
    byte[] mo15251ae(byte[] bArr, byte[] bArr2);

    boolean chh(Context context, String str);

    /* renamed from: cm */
    void mo15252cm(String str, String str2, String str3, Callback callback, Class<?>[] clsArr, Object... objArr);

    Pair<Integer, Object> cmsi(int i11, String str, Class<?>[] clsArr, Object... objArr);

    SharedPreferences getCustomMutiProcessSharedPreferences(Context context, String str);

    SharedPreferences getPlatformPrivateSharedPreferences(Context context);

    SharedPreferences getPlatformSharedSharedPreferences(Context context);

    Map<Integer, String> gpd();

    /* renamed from: gs */
    String mo15253gs(String str);

    String gta(Context context);

    String gzd(Context context);

    /* renamed from: p */
    String mo15254p(String str);

    /* renamed from: r */
    void mo15255r(String str, IntentFilter intentFilter, String str2, String str3);

    /* renamed from: rd */
    byte[] mo15256rd(byte[] bArr, byte[] bArr2);

    /* renamed from: re */
    byte[] mo15257re(byte[] bArr, byte[] bArr2);

    /* renamed from: rf */
    void mo15258rf(Context context);

    /* renamed from: s */
    void mo15259s(int i11, boolean z11);

    /* renamed from: sp */
    void mo15260sp(String str, boolean z11);

    /* renamed from: u */
    void mo15261u(String str);

    /* renamed from: ur */
    void mo15262ur(String str, IntentFilter intentFilter, String str2, String str3);
}
