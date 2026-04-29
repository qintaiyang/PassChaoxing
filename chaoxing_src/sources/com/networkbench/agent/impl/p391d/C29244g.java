package com.networkbench.agent.impl.p391d;

import android.util.Log;
import com.networkbench.agent.impl.NBSAppAgent;
import com.xiaomi.mipush.sdk.Constants;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.d.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29244g implements InterfaceC29242e {

    /* renamed from: a */
    public static int f110312a = 1;

    /* renamed from: b */
    public static int f110313b = 2;

    /* renamed from: c */
    public static int f110314c = 3;

    /* renamed from: d */
    public static int f110315d = 4;

    /* renamed from: e */
    private String f110316e;

    public C29244g() {
        this.f110316e = "NBSAgent";
    }

    @Override // com.networkbench.agent.impl.p391d.InterfaceC29242e
    /* renamed from: a */
    public void mo117454a(String str) {
        if ((NBSAppAgent.LOG_LEVEL_FLAG & 4) != 0) {
            m117464a(str, f110313b);
        }
    }

    @Override // com.networkbench.agent.impl.p391d.InterfaceC29242e
    /* renamed from: b */
    public void mo117457b(String str) {
        if ((NBSAppAgent.LOG_LEVEL_FLAG & 1) != 0) {
            m117464a(str, f110314c);
        }
    }

    @Override // com.networkbench.agent.impl.p391d.InterfaceC29242e
    /* renamed from: c */
    public void mo117459c(String str) {
        if ((NBSAppAgent.LOG_LEVEL_FLAG & 2) != 0) {
            m117464a(str, f110312a);
        }
    }

    @Override // com.networkbench.agent.impl.p391d.InterfaceC29242e
    /* renamed from: d */
    public void mo117460d(String str) {
        if ((NBSAppAgent.LOG_LEVEL_FLAG & 8) != 0) {
            m117464a(str, f110315d);
        }
    }

    @Override // com.networkbench.agent.impl.p391d.InterfaceC29242e
    /* renamed from: e */
    public void mo117461e(String str) {
        if ((NBSAppAgent.LOG_LEVEL_FLAG & 16) != 0) {
            Log.w(this.f110316e, str);
        }
    }

    /* renamed from: f */
    public void m117465f(String str) {
        this.f110316e = str;
    }

    public C29244g(String str) {
        this.f110316e = str;
    }

    @Override // com.networkbench.agent.impl.p391d.InterfaceC29242e
    /* renamed from: a */
    public void mo117456a(String str, Object... objArr) {
        if ((NBSAppAgent.LOG_LEVEL_FLAG & 4) != 0) {
            C29238a c29238aM117439a = C29241d.m117439a(str, objArr);
            Log.d(this.f110316e, c29238aM117439a.m117427a(), c29238aM117439a.m117429c());
        }
    }

    @Override // com.networkbench.agent.impl.p391d.InterfaceC29242e
    /* renamed from: b */
    public void mo117458b(String str, Object... objArr) {
        if ((NBSAppAgent.LOG_LEVEL_FLAG & 1) != 0) {
            C29238a c29238aM117439a = C29241d.m117439a(str, objArr);
            Log.i(this.f110316e, c29238aM117439a.m117427a(), c29238aM117439a.m117429c());
        }
    }

    @Override // com.networkbench.agent.impl.p391d.InterfaceC29242e
    /* renamed from: a */
    public void mo117455a(String str, Throwable th2) {
        if ((NBSAppAgent.LOG_LEVEL_FLAG & 8) != 0) {
            Log.e(this.f110316e, str, th2);
        }
    }

    /* renamed from: a */
    public void m117464a(String str, int i11) {
        if (str.length() <= 4000) {
            if (i11 == 1) {
                Log.v(this.f110316e, str.toString());
                return;
            }
            if (i11 == 2) {
                Log.d(this.f110316e, str.toString());
                return;
            }
            if (i11 == 3) {
                Log.i(this.f110316e, str.toString());
                return;
            } else if (i11 != 4) {
                Log.v(this.f110316e, str.toString());
                return;
            } else {
                Log.e(this.f110316e, str.toString());
                return;
            }
        }
        Log.v(this.f110316e, "sb.length = " + str.length());
        int length = str.length() / 4000;
        int i12 = 0;
        while (i12 <= length) {
            int i13 = i12 + 1;
            int i14 = i13 * 4000;
            if (i11 != 1) {
                if (i11 != 2) {
                    if (i11 != 3) {
                        if (i11 != 4) {
                            if (i14 >= str.length()) {
                                Log.v(this.f110316e, "chunk " + i12 + " of " + length + Constants.COLON_SEPARATOR + str.substring(i12 * 4000));
                            } else {
                                Log.v(this.f110316e, "chunk " + i12 + " of " + length + Constants.COLON_SEPARATOR + str.substring(i12 * 4000, i14));
                            }
                        } else if (i14 >= str.length()) {
                            Log.e(this.f110316e, "chunk " + i12 + " of " + length + Constants.COLON_SEPARATOR + str.substring(i12 * 4000));
                        } else {
                            Log.e(this.f110316e, "chunk " + i12 + " of " + length + Constants.COLON_SEPARATOR + str.substring(i12 * 4000, i14));
                        }
                    } else if (i14 >= str.length()) {
                        Log.i(this.f110316e, "chunk " + i12 + " of " + length + Constants.COLON_SEPARATOR + str.substring(i12 * 4000));
                    } else {
                        Log.i(this.f110316e, "chunk " + i12 + " of " + length + Constants.COLON_SEPARATOR + str.substring(i12 * 4000, i14));
                    }
                } else if (i14 >= str.length()) {
                    Log.d(this.f110316e, "chunk " + i12 + " of " + length + Constants.COLON_SEPARATOR + str.substring(i12 * 4000));
                } else {
                    Log.d(this.f110316e, "chunk " + i12 + " of " + length + Constants.COLON_SEPARATOR + str.substring(i12 * 4000, i14));
                }
            } else if (i14 >= str.length()) {
                Log.v(this.f110316e, "chunk " + i12 + " of " + length + Constants.COLON_SEPARATOR + str.substring(i12 * 4000));
            } else {
                Log.v(this.f110316e, "chunk " + i12 + " of " + length + Constants.COLON_SEPARATOR + str.substring(i12 * 4000, i14));
            }
            i12 = i13;
        }
    }
}
