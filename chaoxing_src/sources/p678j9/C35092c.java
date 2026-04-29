package p678j9;

import androidx.annotation.NonNull;
import com.chaoxing.android.cxhttp.HttpException;
import com.chaoxing.android.cxhttp.ServerException;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.ByteString;
import okio.C38204i1;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: j9.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C35092c implements Call {

    /* renamed from: a */
    public final C35093d f132608a;

    /* renamed from: b */
    public final Call f132609b;

    /* renamed from: g */
    public C35109t<Void> m139177g() {
        try {
            return C35109t.m139285p(execute(), null);
        } catch (Exception e11) {
            return C35109t.m139284i(null, e11);
        }
    }

    @NonNull
    /* renamed from: a */
    public C35090a m139171a() {
        return new C35090a(this);
    }

    @Override // okhttp3.Call
    public void cancel() {
        this.f132609b.cancel();
    }

    @Override // okhttp3.Call
    public void enqueue(@NonNull Callback callback) {
        this.f132609b.enqueue(callback);
    }

    @Override // okhttp3.Call
    @NonNull
    public Response execute() throws IOException {
        return this.f132609b.execute();
    }

    @Override // okhttp3.Call
    @NonNull
    /* renamed from: f, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public C35092c mo170504clone() {
        return new C35092c(this.f132608a);
    }

    @Override // okhttp3.Call
    public boolean isCanceled() {
        return this.f132609b.isCanceled();
    }

    @Override // okhttp3.Call
    public boolean isExecuted() {
        return this.f132609b.isExecuted();
    }

    @Override // okhttp3.Call
    @NonNull
    public Request request() {
        return this.f132609b.request();
    }

    @Override // okhttp3.Call
    @NonNull
    public C38204i1 timeout() {
        return this.f132609b.timeout();
    }

    public C35092c(@NonNull C35093d c35093d) {
        this.f132608a = c35093d;
        this.f132609b = c35093d.f132611a.newCall(c35093d.f132612b.f132651a);
    }

    /* renamed from: b */
    public InputStream m139172b() throws IOException {
        Response responseExecute = execute();
        if (responseExecute.isSuccessful()) {
            ResponseBody responseBodyBody = responseExecute.body();
            if (responseBodyBody != null) {
                return responseBodyBody.byteStream();
            }
            throw new HttpException("body is null");
        }
        throw new ServerException(responseExecute.code());
    }

    /* renamed from: c */
    public ByteString m139173c() throws IOException {
        ByteString byteString;
        Response responseExecute = execute();
        try {
            if (responseExecute.isSuccessful()) {
                ResponseBody responseBodyBody = responseExecute.body();
                if (responseBodyBody != null) {
                    byteString = responseBodyBody.byteString();
                } else {
                    byteString = null;
                }
                responseExecute.close();
                return byteString;
            }
            throw new ServerException(responseExecute.code());
        } catch (Throwable th2) {
            if (responseExecute != null) {
                try {
                    responseExecute.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }

    /* renamed from: d */
    public byte[] m139174d() throws IOException {
        byte[] bArrBytes;
        Response responseExecute = execute();
        try {
            if (responseExecute.isSuccessful()) {
                ResponseBody responseBodyBody = responseExecute.body();
                if (responseBodyBody != null) {
                    bArrBytes = responseBodyBody.bytes();
                } else {
                    bArrBytes = null;
                }
                if (bArrBytes == null) {
                    bArrBytes = new byte[0];
                }
                responseExecute.close();
                return bArrBytes;
            }
            throw new ServerException(responseExecute.code());
        } catch (Throwable th2) {
            if (responseExecute != null) {
                try {
                    responseExecute.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }

    /* renamed from: e */
    public Reader m139175e() throws IOException {
        Reader readerCharStream;
        Response responseExecute = execute();
        try {
            if (responseExecute.isSuccessful()) {
                ResponseBody responseBodyBody = responseExecute.body();
                if (responseBodyBody != null) {
                    readerCharStream = responseBodyBody.charStream();
                } else {
                    readerCharStream = null;
                }
                responseExecute.close();
                return readerCharStream;
            }
            throw new ServerException(responseExecute.code());
        } catch (Throwable th2) {
            if (responseExecute != null) {
                try {
                    responseExecute.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }

    /* renamed from: j */
    public <T> C35109t<T> m139178j(@NonNull InterfaceC35110u<T> interfaceC35110u) {
        C35109t<T> c35109tM139284i;
        try {
            Response responseExecute = execute();
            if (responseExecute.isSuccessful()) {
                ResponseBody responseBodyBody = responseExecute.body();
                if (responseBodyBody != null) {
                    try {
                        c35109tM139284i = C35109t.m139285p(responseExecute, interfaceC35110u.mo48250a(responseBodyBody));
                    } catch (RuntimeException e11) {
                        c35109tM139284i = C35109t.m139284i(responseExecute, e11);
                    }
                } else {
                    c35109tM139284i = C35109t.m139284i(responseExecute, new HttpException("body is null"));
                }
            } else {
                c35109tM139284i = C35109t.m139284i(responseExecute, new ServerException(responseExecute.code()));
            }
            return c35109tM139284i;
        } catch (Exception e12) {
            return C35109t.m139284i(null, e12);
        }
    }

    /* renamed from: k */
    public String m139179k() throws IOException {
        String strString;
        Response responseExecute = execute();
        try {
            if (responseExecute.isSuccessful()) {
                ResponseBody responseBodyBody = responseExecute.body();
                if (responseBodyBody != null) {
                    strString = responseBodyBody.string();
                } else {
                    strString = null;
                }
                responseExecute.close();
                return strString;
            }
            throw new ServerException(responseExecute.code());
        } catch (Throwable th2) {
            if (responseExecute != null) {
                try {
                    responseExecute.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }
}
