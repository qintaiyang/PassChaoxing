package p864pu;

import java.io.IOException;
import java.net.ConnectException;
import java.net.ProtocolException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLPeerUnverifiedException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: pu.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C39135a {

    /* renamed from: a */
    public static final int f142289a = -1;

    /* renamed from: b */
    public static final int f142290b = 901;

    /* renamed from: c */
    public static final int f142291c = 902;

    /* renamed from: d */
    public static final int f142292d = 903;

    /* renamed from: e */
    public static final int f142293e = 904;

    /* renamed from: f */
    public static final int f142294f = 905;

    /* renamed from: g */
    public static final int f142295g = 906;

    /* renamed from: h */
    public static final int f142296h = 907;

    /* renamed from: i */
    public static final int f142297i = 908;

    /* renamed from: a */
    public static int m159356a(IOException e11) {
        if (e11 instanceof UnknownHostException) {
            return 901;
        }
        if (e11 instanceof ConnectException) {
            return 902;
        }
        if (e11 instanceof SocketTimeoutException) {
            return 903;
        }
        if (e11 instanceof ProtocolException) {
            return 906;
        }
        if (e11 instanceof SSLPeerUnverifiedException) {
            return f142297i;
        }
        if (e11 instanceof SSLException) {
            return f142296h;
        }
        return -1;
    }
}
