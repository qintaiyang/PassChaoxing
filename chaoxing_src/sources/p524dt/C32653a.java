package p524dt;

import android.content.Context;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import com.chaoxing.download.C6856c;
import com.chaoxing.download.InterfaceC6842a;
import com.chaoxing.download.MyAsyncTask;
import com.chaoxing.upload.entity.UploadFileInfo;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.File;
import okhttp3.FormBody;
import okhttp3.MultipartBody;
import okhttp3.Response;
import org.json.JSONObject;
import p064cb.C3174e;
import p1043w9.C41169b;
import p1043w9.C41170c;
import p1043w9.C41171d;
import p502d2.C32378c;
import p678j9.C35092c;
import p678j9.C35095f;
import p678j9.C35096g;
import p878q9.C39260c;
import p878q9.C39262e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: dt.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C32653a extends MyAsyncTask<Void, Integer, Integer> {

    /* renamed from: g */
    public String f126103g;

    /* renamed from: h */
    public UploadFileInfo f126104h;

    /* renamed from: i */
    public C6856c f126105i;

    /* renamed from: j */
    public Context f126106j;

    /* renamed from: k */
    public C35092c f126107k;

    /* renamed from: l */
    public C41171d f126108l;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: dt.a$a */
    public class a implements Observer<C41171d> {
        public a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C41171d progress) {
            C32653a.this.f126108l = progress;
            C32653a.this.m25039r(Integer.valueOf((int) progress.f149491b), Integer.valueOf((int) progress.f149490a));
        }
    }

    public C32653a(Context context, UploadFileInfo uploadFileInfo, InterfaceC6842a listener) {
        this.f126106j = context;
        this.f126104h = uploadFileInfo;
        this.f126103g = uploadFileInfo.getUpid();
        C6856c c6856c = new C6856c();
        this.f126105i = c6856c;
        c6856c.m25081a(listener);
    }

    /* renamed from: A */
    public void m132750A() {
        this.f126105i.m25083k();
    }

    /* renamed from: B */
    public void m132751B(InterfaceC6842a listener) {
        this.f126105i.m25082c(listener);
    }

    @Override // com.chaoxing.download.MyAsyncTask
    /* renamed from: l */
    public void mo25033l() {
        C35092c c35092c = this.f126107k;
        if (c35092c != null) {
            c35092c.cancel();
        }
        super.mo25033l();
    }

    @Override // com.chaoxing.download.MyAsyncTask
    /* renamed from: o */
    public void mo25036o() {
        this.f126105i.mo23740e(this.f126103g);
    }

    /* renamed from: u */
    public void m132752u(InterfaceC6842a listener) {
        this.f126105i.m25081a(listener);
    }

    /* renamed from: w */
    public String m132754w() {
        return this.f126103g;
    }

    /* renamed from: x */
    public InterfaceC6842a m132755x() {
        return this.f126105i;
    }

    @Override // com.chaoxing.download.MyAsyncTask
    /* renamed from: z, reason: merged with bridge method [inline-methods] */
    public void mo25037p(Integer... values) {
        this.f126105i.mo23742g(this.f126103g, values[0].intValue(), values[1].intValue(), 0L);
    }

    @Override // com.chaoxing.download.MyAsyncTask
    /* renamed from: e */
    public /* bridge */ /* synthetic */ Integer mo25026e(Void[] params) {
        NBSRunnableInstrumentation.preRunMethod(this);
        Integer numM132753v = m132753v(params);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return numM132753v;
    }

    /* renamed from: v */
    public Integer m132753v(Void... params) {
        NBSRunnableInstrumentation.preRunMethod(this);
        int iCode = -1;
        try {
            C41169b c41169b = new C41169b();
            c41169b.m166563g().observeForever(new a());
            MultipartBody.Builder type = new MultipartBody.Builder().setType(MultipartBody.FORM);
            FormBody.Builder builder = new FormBody.Builder();
            builder.add("restype", this.f126104h.getFileType() + "");
            if (!C3174e.m5424l(this.f126104h.getTitle())) {
                builder.add("title", this.f126104h.getTitle());
            }
            if (!C3174e.m5424l(this.f126104h.getAutor())) {
                String autor = this.f126104h.getAutor();
                if (autor.length() > 100) {
                    autor = autor.substring(0, 100);
                }
                builder.add("author", autor);
            }
            if (!C3174e.m5424l(this.f126104h.getBooksource())) {
                String booksource = this.f126104h.getBooksource();
                if (booksource.length() > 300) {
                    booksource = booksource.substring(0, 100);
                }
                builder.add("source", booksource);
            }
            if (!C3174e.m5424l(this.f126104h.getAbstracts())) {
                String abstracts = this.f126104h.getAbstracts();
                if (abstracts.length() > 600) {
                    abstracts = abstracts.substring(0, 600);
                }
                builder.add("description", abstracts);
            }
            builder.add(C32378c.f125365h, "multipart/form-data");
            type.addPart(new C41170c(new FormBody.Builder().build(), c41169b));
            if (!C3174e.m5424l(this.f126104h.getLocalPath())) {
                File file = new File(this.f126104h.getLocalPath());
                type.addFormDataPart("files", file.getName(), new C41170c(new C35096g(file, C39262e.m159743e(C39260c.m159709b(file))), c41169b));
            }
            C35092c c35092cM139277n = C35095f.m139230l(this.f126104h.getUploadUrl()).m139280q(type.build()).m139277n();
            this.f126107k = c35092cM139277n;
            Response responseExecute = c35092cM139277n.execute();
            try {
                if (responseExecute.isSuccessful() && responseExecute.body() != null) {
                    String strString = responseExecute.body().string();
                    if (strString != null && (iCode = new JSONObject(strString).optInt("result")) == 1) {
                        iCode = responseExecute.code();
                    }
                } else {
                    iCode = responseExecute.code();
                }
                responseExecute.close();
            } finally {
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        Integer numValueOf = Integer.valueOf(iCode);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return numValueOf;
    }

    @Override // com.chaoxing.download.MyAsyncTask
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public void mo25035n(Integer result) {
        C41171d c41171d;
        if (result.intValue() == 200 && (c41171d = this.f126108l) != null && c41171d.f149492c == 100.0f) {
            this.f126105i.mo23739d(this.f126103g);
        } else {
            this.f126105i.mo23745j(this.f126103g, null);
        }
    }

    public C32653a(C32653a task) {
        this(task.f126106j, task.f126104h, null);
        this.f126105i = task.f126105i;
    }
}
