package com.chaoxing.mobile.player.web;

import android.content.Context;
import com.alibaba.android.arouter.utils.C3734b;
import com.chaoxing.library.exception.MessageException;
import com.fanzhou.loader.Result;
import de.C32535s;
import ge.AbstractC33340c;
import ge.InterfaceC33345h;
import ie.C33964j;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.NoSuchAlgorithmException;
import okhttp3.ResponseBody;
import p518dl.C32629a;
import p963tb.C40267b;
import retrofit2.C39533e0;
import retrofit2.InterfaceC39530d;
import retrofit2.InterfaceC39534f;
import yt.C41771i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.player.web.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C20702c {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.web.c$a */
    public class a implements InterfaceC39534f<Result> {

        /* renamed from: a */
        public final /* synthetic */ String f76031a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC33345h f76032b;

        public a(final String val$basePath, final InterfaceC33345h val$callback) {
            this.f76031a = val$basePath;
            this.f76032b = val$callback;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<Result> call, Throwable t11) {
            this.f76032b.onFailure(t11);
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<Result> call, C39533e0<Result> response) {
            if (response.m160417g()) {
                Result resultM160413a = response.m160413a();
                if (resultM160413a == null) {
                    resultM160413a = new Result();
                }
                if (resultM160413a.getStatus() == 1) {
                    C20702c.this.m81852d((String) resultM160413a.getData(), this.f76031a, this.f76032b);
                    return;
                } else {
                    this.f76032b.onResponse(response.m160413a());
                    return;
                }
            }
            this.f76032b.onFailure(new MessageException("网络异常"));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.web.c$b */
    public class b extends AbstractC33340c<Result> {
        public b() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Result mo879a(ResponseBody responseBody) throws IOException {
            return C32629a.m132619a(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.web.c$c */
    public class c implements InterfaceC39534f<ResponseBody> {

        /* renamed from: a */
        public final /* synthetic */ String f76035a;

        /* renamed from: b */
        public final /* synthetic */ String f76036b;

        /* renamed from: c */
        public final /* synthetic */ InterfaceC33345h f76037c;

        public c(final String val$url, final String val$basePath, final InterfaceC33345h val$callback) {
            this.f76035a = val$url;
            this.f76036b = val$basePath;
            this.f76037c = val$callback;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<ResponseBody> call, Throwable t11) {
            this.f76037c.onFailure(t11);
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<ResponseBody> call, C39533e0<ResponseBody> response) throws NoSuchAlgorithmException, IOException {
            if (response.m160417g()) {
                String strM137169c = C33964j.m137169c(this.f76035a);
                String str = this.f76035a;
                String str2 = this.f76036b + strM137169c + str.substring(str.lastIndexOf(C3734b.f7400h), this.f76035a.length());
                C20702c.this.m81851c(response.m160413a(), str2);
                Result result = new Result();
                result.setStatus(1);
                result.setData(str2);
                this.f76037c.onResponse(result);
                return;
            }
            this.f76037c.onFailure(new MessageException("网络异常"));
        }
    }

    /* renamed from: d */
    public void m81852d(String url, String basePath, InterfaceC33345h<Result> callback) {
        try {
            ((InterfaceC20701b) C32535s.m132431c(C40267b.f146614d).m160426g(InterfaceC20701b.class)).m81847a(url).mo160392i(new c(url, basePath, callback));
        } catch (Exception e11) {
            e11.printStackTrace();
            callback.onFailure(e11);
        }
    }

    /* renamed from: b */
    public void m81850b(Context context, String url, InterfaceC33345h<Result> callback) {
        m81852d(url, C41771i.m168979b(context), callback);
    }

    /* renamed from: c */
    public final void m81851c(ResponseBody body, String filePath) throws IOException {
        try {
            InputStream inputStreamByteStream = body.byteStream();
            File file = new File(filePath);
            if (!file.getParentFile().exists()) {
                file.getParentFile().mkdirs();
            }
            if (!file.exists()) {
                file.createNewFile();
            } else {
                file.delete();
            }
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            byte[] bArr = new byte[1024];
            while (true) {
                int i11 = inputStreamByteStream.read(bArr);
                if (i11 != -1) {
                    fileOutputStream.write(bArr, 0, i11);
                } else {
                    inputStreamByteStream.close();
                    fileOutputStream.close();
                    return;
                }
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: e */
    public void m81853e(String url, String basePath, InterfaceC33345h<Result> callback) {
        try {
            ((InterfaceC20701b) C32535s.m132429a().m135176k(new b()).m135168c(C40267b.f146614d).m160426g(InterfaceC20701b.class)).m81848b(url).mo160392i(new a(basePath, callback));
        } catch (Exception e11) {
            e11.printStackTrace();
            callback.onFailure(e11);
        }
    }
}
