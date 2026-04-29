package p662iu;

import android.content.Context;
import com.chaoxing.webview.ppt.PptPage;
import de.C32535s;
import hu.InterfaceC33696a;
import ie.C33960f;
import ie.C33968n;
import ie.InterfaceC33966l;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import okhttp3.ResponseBody;
import retrofit2.C39533e0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: iu.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C34958a {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: iu.a$a */
    public class a implements InterfaceC33966l<File> {

        /* renamed from: a */
        public final /* synthetic */ Context f132300a;

        /* renamed from: b */
        public final /* synthetic */ PptPage f132301b;

        /* renamed from: c */
        public final /* synthetic */ String f132302c;

        public a(final Context val$context, final PptPage val$page, final String val$url) {
            this.f132300a = val$context;
            this.f132301b = val$page;
            this.f132302c = val$url;
        }

        @Override // ie.InterfaceC33966l
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public File run() throws Throwable {
            File fileM138848b = C34958a.this.m138848b(this.f132300a, this.f132301b);
            if (fileM138848b != null) {
                return fileM138848b;
            }
            File fileM138861d = C34960c.m138861d(this.f132300a, this.f132301b);
            C39533e0<ResponseBody> c39533e0Execute = ((InterfaceC33696a) C32535s.m132431c("https://office.superlib.com/").m160426g(InterfaceC33696a.class)).m136432a(this.f132302c).execute();
            if (c39533e0Execute.m160417g() && c39533e0Execute.m160414b() == 200) {
                if (fileM138861d.exists() ? fileM138861d.delete() : true) {
                    InputStream inputStreamByteStream = c39533e0Execute.m160413a().byteStream();
                    FileOutputStream fileOutputStream = new FileOutputStream(fileM138861d);
                    try {
                        byte[] bArr = new byte[524288];
                        while (true) {
                            int i11 = inputStreamByteStream.read(bArr);
                            if (i11 != -1) {
                                fileOutputStream.write(bArr, 0, i11);
                                fileOutputStream.flush();
                            } else {
                                try {
                                    break;
                                } catch (Exception unused) {
                                }
                            }
                        }
                        fileOutputStream.close();
                        try {
                            inputStreamByteStream.close();
                        } catch (Exception unused2) {
                        }
                        fileM138848b = C34960c.m138860c(this.f132300a, this.f132301b);
                        if (!fileM138848b.exists() && !fileM138861d.renameTo(fileM138848b)) {
                            fileM138861d.delete();
                        }
                    } finally {
                    }
                }
            }
            if (fileM138848b == null || !fileM138848b.exists()) {
                return null;
            }
            return fileM138848b;
        }
    }

    /* renamed from: c */
    public synchronized File m138849c(final Context context, final PptPage page, final String url) {
        if (context != null && page != null) {
            if (!C33960f.m137127c(url)) {
                return (File) C33968n.m137220a(null, new a(context, page, url));
            }
        }
        return null;
    }

    /* renamed from: b */
    public final File m138848b(final Context context, final PptPage page) {
        File fileM138860c = C34960c.m138860c(context, page);
        if (fileM138860c.exists()) {
            return fileM138860c;
        }
        return null;
    }
}
