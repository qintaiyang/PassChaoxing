package ma;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.res.Resources;
import android.database.SQLException;
import android.media.MediaCryptoException;
import android.media.MediaDrmException;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.opengl.GLException;
import android.os.NetworkOnMainThreadException;
import android.os.ParcelFormatException;
import android.util.Base64DataException;
import android.view.InflateException;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.InputDeviceCompat;
import androidx.core.view.PointerIconCompat;
import com.baidu.mapapi.UIMsg;
import com.chaoxing.android.res.C6447R;
import io.agora.rtc2.Constants;
import java.io.EOFException;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.BindException;
import java.net.ConnectException;
import java.net.MalformedURLException;
import java.net.NoRouteToHostException;
import java.net.PortUnreachableException;
import java.net.ProtocolException;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.URISyntaxException;
import java.net.UnknownHostException;
import java.nio.BufferOverflowException;
import java.nio.channels.ClosedChannelException;
import java.security.GeneralSecurityException;
import java.security.cert.CertPathValidatorException;
import java.security.cert.CertificateException;
import java.util.ArrayList;
import java.util.EmptyStackException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.concurrent.ExecutionException;
import java.util.zip.ZipException;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLKeyException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLProtocolException;
import org.json.JSONException;
import org.xml.sax.SAXException;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ma.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C37703b {

    /* renamed from: a */
    public static final Map<Class<? extends Throwable>, Integer> f138848a;

    /* renamed from: b */
    public static final List<InterfaceC37702a> f138849b;

    /* renamed from: c */
    public static final InterfaceC37702a f138850c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ma.b$a */
    public class a implements InterfaceC37702a {
        @Override // ma.InterfaceC37702a
        /* renamed from: a */
        public boolean mo91726a(@NonNull Throwable th2) {
            if (C37703b.m154881e(th2.getClass()) > 0) {
                return true;
            }
            return false;
        }

        @Override // ma.InterfaceC37702a
        @NonNull
        /* renamed from: b */
        public String mo91727b(@NonNull Context context, @NonNull Throwable th2) {
            Class<?> cls = th2.getClass();
            int iM154881e = C37703b.m154881e(cls);
            if (cls == UnknownHostException.class) {
                return C37703b.m154882f(context) ? C37703b.m154880d(iM154881e, context.getString(C6447R.string.cx_exception_unknown_host_exception)) : C37703b.m154880d(iM154881e, context.getString(C6447R.string.cx_exception_unknown_host_exception_network_unavailable));
            }
            if (cls == SocketTimeoutException.class) {
                return C37703b.m154880d(iM154881e, context.getString(C6447R.string.cx_exception_socket_timeout_exception));
            }
            if (cls == SSLProtocolException.class || cls == SSLKeyException.class || cls == SSLHandshakeException.class || cls == SSLPeerUnverifiedException.class || (th2 instanceof SSLException)) {
                return C37703b.m154880d(iM154881e, context.getString(C6447R.string.cx_exception_ssl_exception));
            }
            if (cls == ConnectException.class || cls == PortUnreachableException.class || cls == NoRouteToHostException.class || (th2 instanceof SocketException)) {
                return C37703b.m154880d(iM154881e, context.getString(C6447R.string.cx_exception_socket_exception));
            }
            if (cls == CertPathValidatorException.class || (th2 instanceof GeneralSecurityException)) {
                return C37703b.m154880d(iM154881e, context.getString(C6447R.string.cx_exception_general_security_exception));
            }
            return th2 instanceof JSONException ? C37703b.m154880d(iM154881e, context.getString(C6447R.string.cx_exception_json_exception)) : C37703b.m154880d(iM154881e, context.getString(C6447R.string.cx_exception));
        }
    }

    static {
        HashMap map = new HashMap();
        f138848a = map;
        map.put(UnknownHostException.class, 1001);
        map.put(SocketTimeoutException.class, 1002);
        map.put(ConnectException.class, 1003);
        map.put(SSLException.class, 1004);
        map.put(NoRouteToHostException.class, 1005);
        map.put(CertPathValidatorException.class, 1007);
        map.put(SocketException.class, 1008);
        map.put(NullPointerException.class, 1010);
        map.put(IOException.class, 1011);
        map.put(IndexOutOfBoundsException.class, 1012);
        map.put(FileNotFoundException.class, 1013);
        map.put(ClassCastException.class, 1014);
        map.put(IllegalStateException.class, Integer.valueOf(PointerIconCompat.TYPE_VERTICAL_DOUBLE_ARROW));
        map.put(EOFException.class, 1016);
        map.put(SSLProtocolException.class, Integer.valueOf(PointerIconCompat.TYPE_TOP_LEFT_DIAGONAL_DOUBLE_ARROW));
        map.put(SSLKeyException.class, Integer.valueOf(PointerIconCompat.TYPE_ZOOM_IN));
        map.put(SSLHandshakeException.class, 1019);
        map.put(SSLPeerUnverifiedException.class, 1020);
        map.put(PortUnreachableException.class, Integer.valueOf(PointerIconCompat.TYPE_GRABBING));
        map.put(BindException.class, 1022);
        map.put(BufferOverflowException.class, 1023);
        map.put(MalformedURLException.class, 1024);
        map.put(URISyntaxException.class, Integer.valueOf(InputDeviceCompat.SOURCE_GAMEPAD));
        map.put(CloneNotSupportedException.class, 1026);
        map.put(GeneralSecurityException.class, 1027);
        map.put(ExecutionException.class, 1028);
        map.put(CertificateException.class, 1029);
        map.put(SecurityException.class, Integer.valueOf(Constants.ERR_AUDIO_BT_SCO_FAILED));
        map.put(NoSuchElementException.class, Integer.valueOf(Constants.WARN_ADM_RECORD_AUDIO_LOWLEVEL));
        map.put(EmptyStackException.class, Integer.valueOf(Constants.WARN_ADM_PLAYOUT_AUDIO_LOWLEVEL));
        map.put(ZipException.class, 1033);
        map.put(ClosedChannelException.class, 1034);
        map.put(ProtocolException.class, 1035);
        map.put(ActivityNotFoundException.class, 2001);
        map.put(Resources.NotFoundException.class, 2002);
        map.put(InflateException.class, 2003);
        map.put(NetworkOnMainThreadException.class, 2004);
        map.put(SQLException.class, 2005);
        map.put(Base64DataException.class, 2006);
        map.put(ParcelFormatException.class, 2007);
        map.put(MediaDrmException.class, 2008);
        map.put(MediaCryptoException.class, Integer.valueOf(UIMsg.m_AppUI.MSG_APP_VERSION_COMMEND_NAV_MODULE));
        map.put(GLException.class, Integer.valueOf(UIMsg.m_AppUI.V_WM_PERMCHECK));
        map.put(JSONException.class, 3001);
        map.put(XmlPullParserException.class, 3002);
        map.put(SAXException.class, 3003);
        f138849b = new ArrayList();
        f138850c = new a();
    }

    /* renamed from: c */
    public static void m154879c(@NonNull InterfaceC37702a interfaceC37702a) {
        List<InterfaceC37702a> list = f138849b;
        if (list.contains(interfaceC37702a)) {
            return;
        }
        list.add(0, interfaceC37702a);
    }

    /* renamed from: d */
    public static String m154880d(int i11, String str) {
        return "[" + i11 + "]" + str;
    }

    /* renamed from: e */
    public static int m154881e(Class<? extends Throwable> cls) {
        Integer num = f138848a.get(cls);
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    /* renamed from: g */
    public static String m154883g(@NonNull Context context, @Nullable Throwable th2) {
        if (th2 != null) {
            for (InterfaceC37702a interfaceC37702a : f138849b) {
                if (interfaceC37702a.mo91726a(th2)) {
                    return interfaceC37702a.mo91727b(context, th2);
                }
            }
            InterfaceC37702a interfaceC37702a2 = f138850c;
            if (interfaceC37702a2.mo91726a(th2)) {
                return interfaceC37702a2.mo91727b(context, th2);
            }
        }
        return context.getString(C6447R.string.cx_exception);
    }

    /* renamed from: f */
    public static boolean m154882f(Context context) {
        NetworkInfo activeNetworkInfo;
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getApplicationContext().getSystemService("connectivity");
        if (connectivityManager == null) {
            return false;
        }
        try {
            activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        } catch (Throwable th2) {
            th2.printStackTrace();
            activeNetworkInfo = null;
        }
        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
            return false;
        }
        return true;
    }
}
