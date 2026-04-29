package com.baidu.mshield.p121ac;

import android.content.Context;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.util.Pair;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.ac.FI */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public interface InterfaceC4501FI {
    /* renamed from: ad */
    byte[] mo11969ad(byte[] bArr, byte[] bArr2);

    /* renamed from: ae */
    byte[] mo11970ae(byte[] bArr, byte[] bArr2);

    boolean chh(Context context, String str);

    /* renamed from: cm */
    void mo11971cm(String str, String str2, String str3, Callback callback, Class<?>[] clsArr, Object... objArr);

    Pair<Integer, Object> cmsi(int i9, String str, Class<?>[] clsArr, Object... objArr);

    SharedPreferences getCustomMutiProcessSharedPreferences(Context context, String str);

    SharedPreferences getPlatformPrivateSharedPreferences(Context context);

    SharedPreferences getPlatformSharedSharedPreferences(Context context);

    Map<Integer, String> gpd();

    /* renamed from: gs */
    String mo11972gs(String str);

    String gta(Context context);

    String gzd(Context context);

    /* renamed from: p */
    String mo11973p(String str);

    /* renamed from: r */
    void mo11974r(String str, IntentFilter intentFilter, String str2, String str3);

    /* renamed from: rd */
    byte[] mo11975rd(byte[] bArr, byte[] bArr2);

    /* renamed from: re */
    byte[] mo11976re(byte[] bArr, byte[] bArr2);

    /* renamed from: rf */
    void mo11977rf(Context context);

    /* renamed from: s */
    void mo11978s(int i9, boolean z9);

    /* renamed from: sp */
    void mo11979sp(String str, boolean z9);

    /* renamed from: u */
    void mo11980u(String str);

    /* renamed from: ur */
    void mo11981ur(String str, IntentFilter intentFilter, String str2, String str3);
}
