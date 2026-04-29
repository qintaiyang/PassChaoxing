package org.apache.commons.httpclient.protocol;

import com.taobao.accs.utl.BaseMonitor;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.InetAddress;
import java.net.Socket;
import org.apache.commons.httpclient.ConnectTimeoutException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ReflectionSocketFactory {
    private static Constructor INETSOCKETADDRESS_CONSTRUCTOR;
    private static boolean REFLECTION_FAILED;
    private static Method SOCKETBIND_METHOD;
    private static Method SOCKETCONNECT_METHOD;
    private static Class SOCKETTIMEOUTEXCEPTION_CLASS;
    static /* synthetic */ Class class$java$net$InetAddress;
    static /* synthetic */ Class class$java$net$Socket;

    public static Socket createSocket(String str, String str2, int i11, InetAddress inetAddress, int i12, int i13) throws IllegalAccessException, InstantiationException, ClassNotFoundException, IOException, IllegalArgumentException, InvocationTargetException {
        if (REFLECTION_FAILED) {
            return null;
        }
        try {
            Class<?> cls = Class.forName(str);
            Socket socket = (Socket) cls.getMethod("createSocket", null).invoke(cls.getMethod("getDefault", null).invoke(null, null), null);
            Constructor constructor = INETSOCKETADDRESS_CONSTRUCTOR;
            Class<?> cls2 = Integer.TYPE;
            if (constructor == null) {
                Class<?> cls3 = Class.forName("java.net.InetSocketAddress");
                Class<?> clsClass$ = class$java$net$InetAddress;
                if (clsClass$ == null) {
                    clsClass$ = class$("java.net.InetAddress");
                    class$java$net$InetAddress = clsClass$;
                }
                INETSOCKETADDRESS_CONSTRUCTOR = cls3.getConstructor(clsClass$, cls2);
            }
            Object objNewInstance = INETSOCKETADDRESS_CONSTRUCTOR.newInstance(InetAddress.getByName(str2), new Integer(i11));
            Object objNewInstance2 = INETSOCKETADDRESS_CONSTRUCTOR.newInstance(inetAddress, new Integer(i12));
            if (SOCKETCONNECT_METHOD == null) {
                Class clsClass$2 = class$java$net$Socket;
                if (clsClass$2 == null) {
                    clsClass$2 = class$("java.net.Socket");
                    class$java$net$Socket = clsClass$2;
                }
                SOCKETCONNECT_METHOD = clsClass$2.getMethod("connect", Class.forName("java.net.SocketAddress"), cls2);
            }
            if (SOCKETBIND_METHOD == null) {
                Class clsClass$3 = class$java$net$Socket;
                if (clsClass$3 == null) {
                    clsClass$3 = class$("java.net.Socket");
                    class$java$net$Socket = clsClass$3;
                }
                SOCKETBIND_METHOD = clsClass$3.getMethod(BaseMonitor.ALARM_POINT_BIND, Class.forName("java.net.SocketAddress"));
            }
            SOCKETBIND_METHOD.invoke(socket, objNewInstance2);
            SOCKETCONNECT_METHOD.invoke(socket, objNewInstance, new Integer(i13));
            return socket;
        } catch (InvocationTargetException e11) {
            Throwable targetException = e11.getTargetException();
            if (SOCKETTIMEOUTEXCEPTION_CLASS == null) {
                try {
                    SOCKETTIMEOUTEXCEPTION_CLASS = Class.forName("java.net.SocketTimeoutException");
                } catch (ClassNotFoundException unused) {
                    REFLECTION_FAILED = true;
                    return null;
                }
            }
            if (!SOCKETTIMEOUTEXCEPTION_CLASS.isInstance(targetException)) {
                if (targetException instanceof IOException) {
                    throw ((IOException) targetException);
                }
                return null;
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("The host did not accept the connection within timeout of ");
            stringBuffer.append(i13);
            stringBuffer.append(" ms");
            throw new ConnectTimeoutException(stringBuffer.toString(), targetException);
        } catch (Exception unused2) {
            REFLECTION_FAILED = true;
            return null;
        }
    }

    private ReflectionSocketFactory() {
    }

    public static /* synthetic */ Class class$(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e11) {
            throw new NoClassDefFoundError(e11.getMessage());
        }
    }
}
