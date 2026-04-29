package com.xiaomi.push;

import android.net.NetworkInfo;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.av */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31890av {

    /* renamed from: a */
    private final NetworkInfo f122003a;

    /* renamed from: a */
    private final ConcurrentHashMap<String, Object> f122004a = new ConcurrentHashMap<>();

    /* JADX WARN: Removed duplicated region for block: B:33:0x009a  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private <T> T m128691a(String str) {
        Object objValueOf;
        if (!this.f122004a.containsKey(str)) {
            synchronized (str) {
                try {
                    if (!this.f122004a.contains(str)) {
                        switch (str.hashCode()) {
                            case -830707388:
                                if (!str.equals("getSubtype")) {
                                    objValueOf = null;
                                    break;
                                } else {
                                    objValueOf = Integer.valueOf(this.f122003a.getSubtype());
                                    break;
                                }
                            case -75106384:
                                if (str.equals("getType")) {
                                    objValueOf = Integer.valueOf(this.f122003a.getType());
                                    break;
                                }
                                break;
                            case -66906641:
                                if (str.equals("getSubtypeName")) {
                                    objValueOf = this.f122003a.getSubtypeName();
                                    break;
                                }
                                break;
                            case 599209215:
                                if (str.equals("isConnected")) {
                                    objValueOf = Boolean.valueOf(this.f122003a.isConnected());
                                    break;
                                }
                                break;
                            case 711698955:
                                if (str.equals("getDetailedState")) {
                                    objValueOf = this.f122003a.getDetailedState();
                                    break;
                                }
                                break;
                            case 1401392731:
                                if (str.equals("getTypeName")) {
                                    objValueOf = this.f122003a.getTypeName();
                                    break;
                                }
                                break;
                            case 1965583067:
                                if (str.equals("getState")) {
                                    objValueOf = this.f122003a.getState();
                                    break;
                                }
                                break;
                            default:
                                objValueOf = null;
                                break;
                        }
                        if (objValueOf != null) {
                            this.f122004a.put(str, objValueOf);
                        }
                    }
                } finally {
                }
            }
        }
        return (T) this.f122004a.get(str);
    }

    /* renamed from: b */
    public int m128697b() {
        return ((Integer) m128691a("getSubtype")).intValue();
    }

    /* renamed from: b */
    public String m128698b() {
        return (String) m128691a("getSubtypeName");
    }

    public C31890av(NetworkInfo networkInfo) {
        this.f122003a = networkInfo;
    }

    /* renamed from: a */
    public int m128692a() {
        return ((Integer) m128691a("getType")).intValue();
    }

    /* renamed from: a */
    public String m128695a() {
        return (String) m128691a("getTypeName");
    }

    /* renamed from: a */
    public boolean m128696a() {
        return ((Boolean) m128691a("isConnected")).booleanValue();
    }

    /* renamed from: a */
    public NetworkInfo.State m128694a() {
        return (NetworkInfo.State) m128691a("getState");
    }

    /* renamed from: a */
    public NetworkInfo.DetailedState m128693a() {
        return (NetworkInfo.DetailedState) m128691a("getDetailedState");
    }
}
