package com.baidu.mshield.p154ac;

import android.content.Context;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.util.Pair;
import com.baidu.mshield.p155b.p161f.C5044a;
import com.baidu.mshield.sharedpreferences.C5061a;
import com.baidu.mshield.utility.C5064a;
import com.baidu.mshield.utility.C5066c;
import com.baidu.mshield.utility.C5067d;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.ac.F */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5026F implements InterfaceC5027FI {
    private static C5026F instance;

    @Override // com.baidu.mshield.p154ac.InterfaceC5027FI
    /* renamed from: ad */
    public byte[] mo15250ad(byte[] bArr, byte[] bArr2) {
        if (bArr2 != null) {
            try {
                if (bArr2.length > 0 && bArr != null && bArr.length > 0) {
                    byte[] bArrM15326a = C5044a.m15326a(bArr, bArr2);
                    return (bArrM15326a == null || bArrM15326a.length <= 0) ? new byte[0] : bArrM15326a;
                }
            } catch (Throwable th2) {
                C5064a.m15510a(th2);
            }
        }
        return null;
    }

    @Override // com.baidu.mshield.p154ac.InterfaceC5027FI
    /* renamed from: ae */
    public byte[] mo15251ae(byte[] bArr, byte[] bArr2) {
        if (bArr2 != null) {
            try {
                if (bArr2.length > 0 && bArr != null && bArr.length > 0) {
                    byte[] bArrM15327b = C5044a.m15327b(bArr, bArr2);
                    return (bArrM15327b == null || bArrM15327b.length <= 0) ? new byte[0] : bArrM15327b;
                }
            } catch (Throwable th2) {
                C5064a.m15510a(th2);
            }
        }
        return null;
    }

    @Override // com.baidu.mshield.p154ac.InterfaceC5027FI
    public boolean chh(Context context, String str) {
        return false;
    }

    @Override // com.baidu.mshield.p154ac.InterfaceC5027FI
    public Pair<Integer, Object> cmsi(int i11, String str, Class<?>[] clsArr, Object... objArr) {
        return null;
    }

    @Override // com.baidu.mshield.p154ac.InterfaceC5027FI
    public Map<Integer, String> gpd() {
        return null;
    }

    @Override // com.baidu.mshield.p154ac.InterfaceC5027FI
    /* renamed from: gs */
    public String mo15253gs(String str) {
        return null;
    }

    @Override // com.baidu.mshield.p154ac.InterfaceC5027FI
    public String gta(Context context) {
        return null;
    }

    @Override // com.baidu.mshield.p154ac.InterfaceC5027FI
    /* renamed from: p */
    public String mo15254p(String str) {
        return null;
    }

    @Override // com.baidu.mshield.p154ac.InterfaceC5027FI
    /* renamed from: rd */
    public byte[] mo15256rd(byte[] bArr, byte[] bArr2) {
        if (bArr2 != null) {
            try {
                if (bArr2.length > 0 && bArr != null && bArr.length > 0) {
                    byte[] bArrM15551a = C5067d.m15551a(bArr, bArr2);
                    return (bArrM15551a == null || bArrM15551a.length <= 0) ? new byte[0] : bArrM15551a;
                }
            } catch (Throwable th2) {
                C5064a.m15510a(th2);
            }
        }
        return null;
    }

    @Override // com.baidu.mshield.p154ac.InterfaceC5027FI
    /* renamed from: re */
    public byte[] mo15257re(byte[] bArr, byte[] bArr2) {
        if (bArr2 != null) {
            try {
                if (bArr2.length > 0 && bArr != null && bArr.length > 0) {
                    byte[] bArrM15552b = C5067d.m15552b(bArr, bArr2);
                    return (bArrM15552b == null || bArrM15552b.length <= 0) ? new byte[0] : bArrM15552b;
                }
            } catch (Throwable th2) {
                C5064a.m15510a(th2);
            }
        }
        return null;
    }

    public static synchronized C5026F getInstance() {
        try {
            if (instance == null) {
                instance = new C5026F();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return instance;
    }

    @Override // com.baidu.mshield.p154ac.InterfaceC5027FI
    public SharedPreferences getCustomMutiProcessSharedPreferences(Context context, String str) {
        if (context == null) {
            return null;
        }
        return C5061a.m15413a(context).m15440c(str);
    }

    @Override // com.baidu.mshield.p154ac.InterfaceC5027FI
    public SharedPreferences getPlatformPrivateSharedPreferences(Context context) {
        if (context == null) {
            return null;
        }
        return C5061a.m15413a(context).m15489w();
    }

    @Override // com.baidu.mshield.p154ac.InterfaceC5027FI
    public SharedPreferences getPlatformSharedSharedPreferences(Context context) {
        if (context == null) {
            return null;
        }
        return C5061a.m15413a(context).m15490x();
    }

    private C5026F() {
    }

    @Override // com.baidu.mshield.p154ac.InterfaceC5027FI
    public String gzd(Context context) {
        return C5066c.m15536b(context);
    }

    @Override // com.baidu.mshield.p154ac.InterfaceC5027FI
    /* renamed from: rf */
    public void mo15258rf(Context context) {
    }

    @Override // com.baidu.mshield.p154ac.InterfaceC5027FI
    /* renamed from: u */
    public void mo15261u(String str) {
    }

    @Override // com.baidu.mshield.p154ac.InterfaceC5027FI
    /* renamed from: s */
    public void mo15259s(int i11, boolean z11) {
    }

    @Override // com.baidu.mshield.p154ac.InterfaceC5027FI
    /* renamed from: sp */
    public void mo15260sp(String str, boolean z11) {
    }

    @Override // com.baidu.mshield.p154ac.InterfaceC5027FI
    /* renamed from: r */
    public void mo15255r(String str, IntentFilter intentFilter, String str2, String str3) {
    }

    @Override // com.baidu.mshield.p154ac.InterfaceC5027FI
    /* renamed from: ur */
    public void mo15262ur(String str, IntentFilter intentFilter, String str2, String str3) {
    }

    @Override // com.baidu.mshield.p154ac.InterfaceC5027FI
    /* renamed from: cm */
    public void mo15252cm(String str, String str2, String str3, Callback callback, Class<?>[] clsArr, Object... objArr) {
    }
}
