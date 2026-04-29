package p1024vq;

import com.chaoxing.router.reader.bean.CBookOnline;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import okhttp3.Request;
import okhttp3.Response;
import org.apache.http.HttpHeaders;
import p894qq.C39312c;
import p894qq.C39314e;
import p894qq.C39315f;
import p929rq.C39599g;
import p949sq.AbstractC40083b;
import p949sq.C40086e;
import p996uq.InterfaceC40555c;
import sd.C40046c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: vq.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C40785a extends AbstractC40083b {

    /* renamed from: b */
    public AbstractC40083b f148506b;

    @Override // p949sq.AbstractC40083b
    /* renamed from: e */
    public InterfaceC40555c mo162939e() {
        AbstractC40083b abstractC40083b = this.f148506b;
        if (abstractC40083b != null) {
            return abstractC40083b.mo162939e();
        }
        return null;
    }

    @Override // p949sq.AbstractC40083b
    /* renamed from: h */
    public C40086e mo162942h() {
        CBookOnline cBookOnlineM160725g = this.f146081a.m160725g();
        if (cBookOnlineM160725g == null) {
            return C40086e.m162957c("打开失败,参数错误!");
        }
        if (!"book/pdfpdg".equalsIgnoreCase(cBookOnlineM160725g.getMediaType())) {
            this.f146081a.m160701A(50);
            C40788d c40788d = new C40788d(this.f146081a);
            this.f148506b = c40788d;
            return c40788d.mo162942h();
        }
        this.f146081a.m160701A(51);
        if (!m165659i()) {
            return C40086e.m162957c("下载infoRule.dat失败");
        }
        C40789e c40789e = new C40789e(this.f146081a);
        this.f148506b = c40789e;
        return c40789e.mo162942h();
    }

    /* renamed from: i */
    public final boolean m165659i() throws IOException {
        CBookOnline cBookOnlineM160725g = this.f146081a.m160725g();
        String str = this.f146081a.m160729k().getAbsolutePath() + "/online_cache/" + cBookOnlineM160725g.getSsId();
        File file = new File(str, "InfoRule.dat");
        if (file.exists() && !file.isDirectory() && file.length() > 0) {
            return true;
        }
        try {
            Response responseExecute = C39315f.m160028b().m160031d(new C39312c(), new C40046c().mo132436a()).m160029a().newCall(new Request.Builder().addHeader("User-Agent", C39314e.m160027b()).addHeader(HttpHeaders.ACCEPT_LANGUAGE, C39314e.m160026a()).url(String.format("%s%s", cBookOnlineM160725g.getBookUrl().substring(0, cBookOnlineM160725g.getBookUrl().lastIndexOf("/") + 1), "InfoRule.dat")).build()).execute();
            if (responseExecute.isSuccessful()) {
                InputStream inputStreamByteStream = responseExecute.body().byteStream();
                File file2 = new File(str, "InfoRule.dat.temp");
                if (file2.exists()) {
                    file2.delete();
                }
                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                byte[] bArr = new byte[2048];
                while (true) {
                    int i11 = inputStreamByteStream.read(bArr);
                    if (i11 == -1) {
                        break;
                    }
                    fileOutputStream.write(bArr, 0, i11);
                }
                fileOutputStream.close();
                inputStreamByteStream.close();
                if (file2.exists() && file2.length() > 0) {
                    file2.renameTo(file);
                    this.f146081a.m160708H(file);
                    return true;
                }
            }
        } catch (IOException e11) {
            e11.printStackTrace();
        }
        return false;
    }

    public C40785a(C39599g bookStorage) {
        super(bookStorage);
    }
}
