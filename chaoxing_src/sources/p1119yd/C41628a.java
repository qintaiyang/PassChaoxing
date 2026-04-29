package p1119yd;

import android.app.Application;
import com.chaoxing.library.C8096R;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.library.exception.IOMessageException;
import com.chaoxing.library.exception.MessageException;
import com.chaoxing.library.network.ApiDataEmptyException;
import com.chaoxing.library.network.ApiException;
import com.chaoxing.library.network.ServerException;
import com.google.gson.JsonSyntaxException;
import ie.C33960f;
import java.net.ConnectException;
import java.net.NoRouteToHostException;
import java.net.ProtocolException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.security.cert.CertPathValidatorException;
import java.util.Objects;
import javax.net.ssl.SSLException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: yd.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C41628a {
    /* renamed from: a */
    public static String m168537a(Throwable t11) {
        Application applicationM30979m = C8104e.m30969l().m30979m();
        if (applicationM30979m != null && t11 != null) {
            try {
                if (t11 instanceof ApiDataEmptyException) {
                    String message = t11.getMessage();
                    return Objects.equals(message, ApiDataEmptyException.DEFAULT_MESSAGE) ? applicationM30979m.getString(C8096R.string.cl_exception_api_data_empty_exception) : message;
                }
                if (t11 instanceof ApiException) {
                    String message2 = t11.getMessage();
                    return Objects.equals(message2, ApiException.DEFAULT_MESSAGE) ? applicationM30979m.getString(C8096R.string.cl_exception_api_exception) : message2;
                }
                if (t11 instanceof ServerException) {
                    String message3 = t11.getMessage();
                    if (Objects.equals(message3, ServerException.DEFAULT_MESSAGE)) {
                        return applicationM30979m.getString(C8096R.string.cl_exception_server_exception);
                    }
                    if (!Objects.equals(message3, "服务异常，请稍后再试(" + ((ServerException) t11).getCode() + ")")) {
                        return message3;
                    }
                    return applicationM30979m.getString(C8096R.string.cl_exception_server_exception) + "(" + ((ServerException) t11).getCode() + ")";
                }
                if (t11 instanceof MessageException) {
                    return t11.getMessage();
                }
                if (t11 instanceof IOMessageException) {
                    return t11.getMessage();
                }
                if (t11 instanceof UnknownHostException) {
                    return C33960f.m137136l(applicationM30979m) ? applicationM30979m.getString(C8096R.string.cl_exception_unknown_host_exception) : applicationM30979m.getString(C8096R.string.cl_exception_network_unavailable);
                }
                if (t11 instanceof SocketTimeoutException) {
                    return applicationM30979m.getString(C8096R.string.cl_exception_socket_timeout_exception);
                }
                if (t11 instanceof ConnectException) {
                    return applicationM30979m.getString(C8096R.string.cl_exception_connect_exception);
                }
                if (t11 instanceof SSLException) {
                    return applicationM30979m.getString(C8096R.string.cl_exception_ssl_exception);
                }
                if (t11 instanceof CertPathValidatorException) {
                    return applicationM30979m.getString(C8096R.string.cl_exception_cert_path_validator_exception);
                }
                if (t11 instanceof NoRouteToHostException) {
                    return applicationM30979m.getString(C8096R.string.cl_exception_no_route_to_host_exception);
                }
                if (t11 instanceof ProtocolException) {
                    return applicationM30979m.getString(C8096R.string.cl_exception_protocol_exception);
                }
                if (t11 instanceof NullPointerException) {
                    return applicationM30979m.getString(C8096R.string.cl_exception_null_pointer_exception);
                }
                if (t11 instanceof JsonSyntaxException) {
                    return applicationM30979m.getString(C8096R.string.cl_exception_json_syntax_exception);
                }
                return applicationM30979m.getString(C8096R.string.cl_exception_unknown) + ("\n{ " + t11.getClass().getSimpleName() + ": " + t11.getMessage() + " }");
            } catch (Exception unused) {
            }
        }
        return null;
    }
}
