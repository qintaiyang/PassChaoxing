package p584ft;

import com.chaoxing.core.InterfaceC6758b;
import com.chaoxing.util.Security;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import okhttp3.Request;
import okhttp3.Response;
import p678j9.C35095f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ft.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C33150j {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ft.j$a */
    public class a implements InterfaceC6758b.a {

        /* renamed from: a */
        public File f127466a;

        public a(File saveFile) {
            this.f127466a = saveFile;
        }

        @Override // com.chaoxing.core.InterfaceC6758b.a
        /* renamed from: a */
        public void mo24569a(Response response, Object attachment, IOException e11) throws IOException {
            if (e11 != null) {
                return;
            }
            if (!response.isSuccessful()) {
                if (this.f127466a.exists()) {
                    this.f127466a.delete();
                    return;
                }
                return;
            }
            int iContentLength = response.body() != null ? (int) response.body().contentLength() : -1;
            if (iContentLength < 0) {
                return;
            }
            InputStream inputStreamByteStream = response.body().byteStream();
            byte[] bArr = new byte[iContentLength];
            int i11 = 0;
            while (true) {
                int i12 = inputStreamByteStream.read(bArr, i11, iContentLength - i11);
                if (i12 == -1) {
                    new FileOutputStream(this.f127466a).write(bArr);
                    return;
                }
                i11 += i12;
            }
        }
    }

    /* renamed from: f */
    public static String m134623f(String ssId) {
        Security security = new Security();
        String strEncodeSSId = security.EncodeSSId(ssId.substring(0, 3) + "\\" + ssId.substring(3, 6) + "\\" + ssId.substring(6, 8));
        StringBuilder sb2 = new StringBuilder();
        sb2.append(ssId);
        sb2.append("f0^u94*#cD1k");
        return "http://path.sslibrary.com/cat/cat2xml.dll?kid=" + strEncodeSSId + "&a=" + security.MakeAuthCodeV1(sb2.toString());
    }

    /* renamed from: a */
    public int m134624a(InterfaceC6758b client, String url, File saveFile) {
        client.mo24566a(new Request.Builder().url(url).header("user-agent", AbstractC33148h.f127434e).build(), new a(saveFile));
        return 0;
    }

    /* renamed from: b */
    public InputStream m134625b(InterfaceC6758b client, String url) throws ExecutionException, InterruptedException {
        try {
            Response response = client.mo24567b(new Request.Builder().url(url).header("user-agent", AbstractC33148h.f127434e).build()).get();
            if ((response.body() != null ? response.body().contentLength() : -1L) < 0) {
                return null;
            }
            return response.body().byteStream();
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: c */
    public InputStream m134626c(String url) {
        try {
            Response responseExecute = C35095f.m139226h().newCall(new Request.Builder().url(url).header("user-agent", AbstractC33148h.f127434e).build()).execute();
            if (!responseExecute.isSuccessful() || responseExecute.body() == null) {
                return null;
            }
            return responseExecute.body().byteStream();
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: d */
    public int m134627d(InterfaceC6758b client, String url, File saveFile) {
        Future<Response> futureMo24567b = client.mo24567b(new Request.Builder().url(url).header("user-agent", AbstractC33148h.f127434e).build());
        FileOutputStream fileOutputStream = null;
        try {
            Response response = futureMo24567b.get();
            if (!response.isSuccessful()) {
                if (saveFile.exists()) {
                    saveFile.delete();
                }
                return -1;
            }
            int iContentLength = response.body() != null ? (int) response.body().contentLength() : -1;
            if (iContentLength < 0) {
                return -2;
            }
            InputStream inputStreamByteStream = response.body().byteStream();
            byte[] bArr = new byte[iContentLength];
            int i11 = 0;
            while (true) {
                int i12 = inputStreamByteStream.read(bArr, i11, iContentLength - i11);
                if (i12 == -1) {
                    break;
                }
                i11 += i12;
            }
            FileOutputStream fileOutputStream2 = new FileOutputStream(saveFile);
            try {
                fileOutputStream2.write(bArr);
                try {
                    fileOutputStream2.close();
                } catch (Exception unused) {
                }
                return 0;
            } catch (Exception unused2) {
                fileOutputStream = fileOutputStream2;
                if (fileOutputStream == null) {
                    return -3;
                }
                try {
                    fileOutputStream.close();
                    return -3;
                } catch (Exception unused3) {
                    return -3;
                }
            } catch (Throwable th2) {
                fileOutputStream = fileOutputStream2;
                th = th2;
                if (fileOutputStream != null) {
                    try {
                        fileOutputStream.close();
                    } catch (Exception unused4) {
                    }
                }
                throw th;
            }
        } catch (Exception unused5) {
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* renamed from: e */
    public void m134628e(String url, File saveFile) throws IOException {
        try {
            Response responseExecute = C35095f.m139226h().newCall(new Request.Builder().url(url).header("user-agent", AbstractC33148h.f127434e).build()).execute();
            if (!responseExecute.isSuccessful()) {
                if (saveFile.exists()) {
                    saveFile.delete();
                }
            } else {
                if (responseExecute.body() == null) {
                    return;
                }
                InputStream inputStreamByteStream = responseExecute.body().byteStream();
                int iContentLength = (int) responseExecute.body().contentLength();
                byte[] bArr = new byte[iContentLength];
                int i11 = 0;
                while (true) {
                    int i12 = inputStreamByteStream.read(bArr, i11, iContentLength - i11);
                    if (i12 == -1) {
                        new FileOutputStream(saveFile).write(bArr);
                        return;
                    }
                    i11 += i12;
                }
            }
        } catch (Exception e11) {
            e11.printStackTrace();
            if (saveFile.exists()) {
                saveFile.delete();
            }
        }
    }
}
