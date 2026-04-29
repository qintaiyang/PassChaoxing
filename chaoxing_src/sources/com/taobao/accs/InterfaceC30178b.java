package com.taobao.accs;

import android.content.Context;
import com.taobao.accs.ACCSManager;
import com.taobao.accs.base.AccsAbstractDataListener;
import com.taobao.accs.base.AccsConnectStateListener;
import com.taobao.accs.base.TaoBaseService;
import java.net.URL;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.taobao.accs.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public interface InterfaceC30178b {
    /* renamed from: a */
    String mo122199a(Context context, ACCSManager.AccsRequest accsRequest);

    /* renamed from: a */
    String mo122200a(Context context, ACCSManager.AccsRequest accsRequest, TaoBaseService.ExtraInfo extraInfo);

    /* renamed from: a */
    String mo122201a(Context context, ACCSManager.AccsRequest accsRequest, String str, boolean z11);

    /* renamed from: a */
    String mo122202a(Context context, String str, String str2, byte[] bArr, String str3);

    /* renamed from: a */
    String mo122203a(Context context, String str, String str2, byte[] bArr, String str3, String str4);

    /* renamed from: a */
    String mo122204a(Context context, String str, String str2, byte[] bArr, String str3, String str4, URL url);

    /* renamed from: a */
    void mo122205a(Context context);

    @Deprecated
    /* renamed from: a */
    void mo122206a(Context context, int i11);

    /* renamed from: a */
    void mo122207a(Context context, ILoginInfo iLoginInfo);

    /* renamed from: a */
    void mo122208a(Context context, String str);

    /* renamed from: a */
    void mo122209a(Context context, String str, int i11);

    /* renamed from: a */
    void mo122210a(Context context, String str, AccsAbstractDataListener accsAbstractDataListener);

    /* renamed from: a */
    void mo122211a(Context context, String str, String str2);

    /* renamed from: a */
    void mo122212a(Context context, String str, String str2, IAppReceiver iAppReceiver);

    /* renamed from: a */
    void mo122213a(Context context, String str, String str2, String str3, IAppReceiver iAppReceiver);

    /* renamed from: a */
    void mo122214a(Context context, String str, boolean z11);

    /* renamed from: a */
    void mo122215a(AccsClientConfig accsClientConfig);

    /* renamed from: a */
    void mo122216a(AccsConnectStateListener accsConnectStateListener);

    /* renamed from: a */
    void mo122217a(String str, String str2, String str3, short s11, String str4, Map<Integer, String> map);

    /* renamed from: a */
    boolean mo122218a();

    /* renamed from: a */
    boolean mo122219a(int i11);

    /* renamed from: a */
    boolean mo122220a(String str);

    /* renamed from: b */
    String mo122221b(Context context, ACCSManager.AccsRequest accsRequest);

    /* renamed from: b */
    String mo122222b(Context context, String str, String str2, byte[] bArr, String str3, String str4);

    /* renamed from: b */
    String mo122223b(Context context, String str, String str2, byte[] bArr, String str3, String str4, URL url);

    /* renamed from: b */
    Map<String, Boolean> mo122224b() throws Exception;

    /* renamed from: b */
    void mo122225b(Context context, String str);

    /* renamed from: b */
    void mo122226b(AccsConnectStateListener accsConnectStateListener);

    /* renamed from: b */
    boolean mo122227b(Context context);

    /* renamed from: c */
    Map<String, Boolean> mo122228c() throws Exception;

    /* renamed from: c */
    void mo122229c(Context context);

    /* renamed from: c */
    void mo122230c(Context context, String str);

    /* renamed from: d */
    void mo122231d(Context context);

    /* renamed from: d */
    void mo122232d(Context context, String str);

    /* renamed from: e */
    void mo122233e(Context context);

    /* renamed from: e */
    void mo122234e(Context context, String str);
}
