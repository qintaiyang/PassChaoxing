package com.networkbench.agent.impl.instrumentation;

import android.os.Build;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.socket.C29638g;
import com.networkbench.agent.impl.socket.C29642k;
import com.networkbench.agent.impl.socket.CustomSSLSocketFactory;
import com.networkbench.agent.impl.socket.p426b.C29633b;
import com.networkbench.agent.impl.util.C29682ag;
import com.networkbench.agent.impl.util.C29693d;
import com.networkbench.agent.impl.util.C29694e;
import com.networkbench.agent.impl.util.C29710u;
import com.networkbench.agent.impl.util.C29715z;
import java.io.IOException;
import java.lang.reflect.Field;
import java.net.Socket;
import java.net.SocketImpl;
import java.net.SocketImplFactory;
import okhttp3.OkHttpClient;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class NetworkLibInit {
    public static Class<? extends SocketImpl> getDefaultSocketImplType() {
        try {
            SocketImpl socketImpl = (SocketImpl) C29715z.m120091a(C29715z.m120093a((Class<?>) Socket.class, (Class<?>) SocketImpl.class), new Socket());
            if (socketImpl == null) {
                return null;
            }
            return socketImpl.getClass();
        } catch (C29693d unused) {
            return null;
        }
    }

    public static boolean installNetworkMonitor() {
        boolean zM119180a;
        try {
            if (checkOkhttpVersion()) {
                C29245h.m117495v("installNetworkMonitor : true");
                return false;
            }
            int i11 = Build.VERSION.SDK_INT;
            if (i11 > 23) {
                installSocketImplFactoryV24();
            } else {
                C29638g.m119167a();
            }
            if (i11 < 27) {
                C29694e.m119764c("install custom ssl socket factory");
                zM119180a = CustomSSLSocketFactory.m119142b();
            } else {
                zM119180a = false;
            }
            if (zM119180a) {
                zM119180a = C29642k.m119180a();
            }
            C29694e.m119764c("install ssl network monitor:" + zM119180a);
            return zM119180a;
        } catch (Throwable th2) {
            C29245h.m117476d("installNetworkMonitor error:" + th2.getMessage());
            return false;
        }
    }

    public static boolean installSocketImplFactoryV24() throws IOException {
        Class<? extends SocketImpl> defaultSocketImplType;
        SocketImplFactory socketImplFactory;
        try {
            defaultSocketImplType = null;
            socketImplFactory = (SocketImplFactory) C29715z.m120091a(C29715z.m120093a((Class<?>) Socket.class, (Class<?>) SocketImplFactory.class), (Object) null);
            if (socketImplFactory == null) {
                defaultSocketImplType = getDefaultSocketImplType();
                if (defaultSocketImplType == null) {
                    return false;
                }
            } else if (socketImplFactory instanceof C29633b) {
                return true;
            }
        } catch (C29693d | IOException | IllegalAccessException unused) {
        }
        if (socketImplFactory == null) {
            if (defaultSocketImplType != null) {
                Socket.setSocketImplFactory(new C29633b(defaultSocketImplType));
            }
            return false;
        }
        reflectivelyInstallSocketImplFactory(new C29633b(socketImplFactory));
        return true;
    }

    public static boolean checkOkhttpVersionForTcp() {
        try {
            C29710u c29710u = new C29710u(C29682ag.m119670k());
            int iM120060a = c29710u.m120060a();
            int iM120061b = c29710u.m120061b();
            if (iM120060a == 3) {
                if (iM120061b < 11) {
                    return false;
                }
                C29245h.m117481h("Okhttp3 版本高于3.9");
                return true;
            }
            if (iM120060a <= 3) {
                return false;
            }
            C29245h.m117481h("Okhttp3 版本高于4。。。。");
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean isQuoteOkhttp3() {
        try {
            Class.forName(OkHttpClient.class.getName());
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean reflectivelyInstallSocketImplFactory(SocketImplFactory socketImplFactory) throws IllegalAccessException, SecurityException, IllegalArgumentException, C29693d {
        Field fieldM120093a = C29715z.m120093a((Class<?>) Socket.class, (Class<?>) SocketImplFactory.class);
        fieldM120093a.setAccessible(true);
        fieldM120093a.set(null, socketImplFactory);
        return true;
    }

    public static boolean checkOkhttpVersion() {
        int iM120060a;
        int iM120061b;
        int iM120062c;
        if (isQuoteOkhttp3()) {
            try {
                C29710u c29710u = new C29710u(C29682ag.m119670k());
                iM120060a = c29710u.m120060a();
                iM120061b = c29710u.m120061b();
                iM120062c = c29710u.m120062c();
            } catch (Throwable unused) {
            }
            if (iM120060a > 4) {
                C29245h.m117481h("Okhttp3 版本高于5,将不采集socket数据..");
                return true;
            }
            if (iM120060a == 4) {
                if (iM120061b == 0 && iM120062c > 1) {
                    C29245h.m117481h("Okhttp3 版本高于4.0.1,将不采集socket数据..");
                    return true;
                }
                if (iM120061b == 1 && iM120062c > 1) {
                    C29245h.m117481h("Okhttp3 版本高于4.1.2,将不采集socket数据..");
                    return true;
                }
                if (iM120061b >= 2) {
                    C29245h.m117481h("Okhttp3 版本高于4.2.0,将不采集socket数据..");
                    return true;
                }
            }
            if (iM120060a == 3) {
                if (iM120061b == 13 && iM120062c > 1) {
                    C29245h.m117481h("Okhttp3 版本高于3.13.1,将不采集socket数据..");
                    return true;
                }
                if (iM120061b == 14 && iM120062c > 4) {
                    C29245h.m117481h("Okhttp3 版本高于3.14.4,将不采集socket数据..");
                    return true;
                }
                if (iM120061b == 12 && iM120062c > 6) {
                    C29245h.m117481h("Okhttp3 版本高于3.12.6,将不采集socket数据..");
                    return true;
                }
                if (iM120061b >= 15) {
                    C29245h.m117481h("Okhttp3 版本高于3.15.X,将不采集socket数据..");
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }
}
