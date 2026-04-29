package com.baidu.mshield.p121ac;

import android.content.Context;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.util.Pair;
import com.baidu.mshield.p122b.p128f.C4518a;
import com.baidu.mshield.sharedpreferences.C4535a;
import com.baidu.mshield.utility.C4538a;
import com.baidu.mshield.utility.C4540c;
import com.baidu.mshield.utility.C4541d;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.ac.F */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4500F implements InterfaceC4501FI {
    private static C4500F instance;

    @Override // com.baidu.mshield.p121ac.InterfaceC4501FI
    /* renamed from: ad */
    public byte[] mo11969ad(byte[] bArr, byte[] bArr2) {
        if (bArr2 != null) {
            try {
                if (bArr2.length > 0 && bArr != null && bArr.length > 0) {
                    byte[] bArrM12045a = C4518a.m12045a(bArr, bArr2);
                    return (bArrM12045a == null || bArrM12045a.length <= 0) ? new byte[0] : bArrM12045a;
                }
            } catch (Throwable th) {
                C4538a.m12229a(th);
            }
        }
        return null;
    }

    @Override // com.baidu.mshield.p121ac.InterfaceC4501FI
    /* renamed from: ae */
    public byte[] mo11970ae(byte[] bArr, byte[] bArr2) {
        if (bArr2 != null) {
            try {
                if (bArr2.length > 0 && bArr != null && bArr.length > 0) {
                    byte[] bArrM12046b = C4518a.m12046b(bArr, bArr2);
                    return (bArrM12046b == null || bArrM12046b.length <= 0) ? new byte[0] : bArrM12046b;
                }
            } catch (Throwable th) {
                C4538a.m12229a(th);
            }
        }
        return null;
    }

    @Override // com.baidu.mshield.p121ac.InterfaceC4501FI
    public boolean chh(Context context, String str) {
        return false;
    }

    @Override // com.baidu.mshield.p121ac.InterfaceC4501FI
    public Pair<Integer, Object> cmsi(int i9, String str, Class<?>[] clsArr, Object... objArr) {
        return null;
    }

    @Override // com.baidu.mshield.p121ac.InterfaceC4501FI
    public Map<Integer, String> gpd() {
        return null;
    }

    @Override // com.baidu.mshield.p121ac.InterfaceC4501FI
    /* renamed from: gs */
    public String mo11972gs(String str) {
        return null;
    }

    @Override // com.baidu.mshield.p121ac.InterfaceC4501FI
    public String gta(Context context) {
        return null;
    }

    @Override // com.baidu.mshield.p121ac.InterfaceC4501FI
    /* renamed from: p */
    public String mo11973p(String str) {
        return null;
    }

    @Override // com.baidu.mshield.p121ac.InterfaceC4501FI
    /* renamed from: rd */
    public byte[] mo11975rd(byte[] bArr, byte[] bArr2) {
        if (bArr2 != null) {
            try {
                if (bArr2.length > 0 && bArr != null && bArr.length > 0) {
                    byte[] bArrM12270a = C4541d.m12270a(bArr, bArr2);
                    return (bArrM12270a == null || bArrM12270a.length <= 0) ? new byte[0] : bArrM12270a;
                }
            } catch (Throwable th) {
                C4538a.m12229a(th);
            }
        }
        return null;
    }

    @Override // com.baidu.mshield.p121ac.InterfaceC4501FI
    /* renamed from: re */
    public byte[] mo11976re(byte[] bArr, byte[] bArr2) {
        if (bArr2 != null) {
            try {
                if (bArr2.length > 0 && bArr != null && bArr.length > 0) {
                    byte[] bArrM12271b = C4541d.m12271b(bArr, bArr2);
                    return (bArrM12271b == null || bArrM12271b.length <= 0) ? new byte[0] : bArrM12271b;
                }
            } catch (Throwable th) {
                C4538a.m12229a(th);
            }
        }
        return null;
    }

    public static synchronized C4500F getInstance() {
        try {
            if (instance == null) {
                instance = new C4500F();
            }
        } catch (Throwable th) {
            throw th;
        }
        return instance;
    }

    @Override // com.baidu.mshield.p121ac.InterfaceC4501FI
    public SharedPreferences getCustomMutiProcessSharedPreferences(Context context, String str) {
        if (context == null) {
            return null;
        }
        return C4535a.m12132a(context).m12159c(str);
    }

    @Override // com.baidu.mshield.p121ac.InterfaceC4501FI
    public SharedPreferences getPlatformPrivateSharedPreferences(Context context) {
        if (context == null) {
            return null;
        }
        return C4535a.m12132a(context).m12208w();
    }

    @Override // com.baidu.mshield.p121ac.InterfaceC4501FI
    public SharedPreferences getPlatformSharedSharedPreferences(Context context) {
        if (context == null) {
            return null;
        }
        return C4535a.m12132a(context).m12209x();
    }

    private C4500F() {
    }

    @Override // com.baidu.mshield.p121ac.InterfaceC4501FI
    public String gzd(Context context) {
        return C4540c.m12255b(context);
    }

    @Override // com.baidu.mshield.p121ac.InterfaceC4501FI
    /* renamed from: rf */
    public void mo11977rf(Context context) {
    }

    @Override // com.baidu.mshield.p121ac.InterfaceC4501FI
    /* renamed from: u */
    public void mo11980u(String str) {
    }

    @Override // com.baidu.mshield.p121ac.InterfaceC4501FI
    /* renamed from: s */
    public void mo11978s(int i9, boolean z9) {
    }

    @Override // com.baidu.mshield.p121ac.InterfaceC4501FI
    /* renamed from: sp */
    public void mo11979sp(String str, boolean z9) {
    }

    @Override // com.baidu.mshield.p121ac.InterfaceC4501FI
    /* renamed from: r */
    public void mo11974r(String str, IntentFilter intentFilter, String str2, String str3) {
    }

    @Override // com.baidu.mshield.p121ac.InterfaceC4501FI
    /* renamed from: ur */
    public void mo11981ur(String str, IntentFilter intentFilter, String str2, String str3) {
    }

    @Override // com.baidu.mshield.p121ac.InterfaceC4501FI
    /* renamed from: cm */
    public void mo11971cm(String str, String str2, String str3, Callback callback, Class<?>[] clsArr, Object... objArr) {
    }
}
