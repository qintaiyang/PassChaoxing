package com.chaoxing.aicore.coze.upload;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.Transformations;
import com.chaoxing.aicommon.utils.C5666k;
import com.chaoxing.aicore.analysis.AiAnalysisFile;
import com.chaoxing.aicore.coze.upload.CozeImageUploader;
import com.chaoxing.aicore.data.AiAgentImage;
import p006a5.C0092b;
import p674j5.C35052d;
import p674j5.C35055g;
import p674j5.C35057i;
import p850p4.C38902a;
import p850p4.InterfaceC38904c;
import p911r6.AbstractC39461b;
import p911r6.AbstractC39464e;
import p911r6.AbstractC39466g;
import retrofit2.C39533e0;
import retrofit2.InterfaceC39530d;
import retrofit2.InterfaceC39534f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class CozeImageUploader extends AbstractC39464e implements LifecycleOwner {

    /* renamed from: b */
    public final LifecycleRegistry f16985b;

    /* renamed from: c */
    public InterfaceC39530d<CozeFileData> f16986c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.coze.upload.CozeImageUploader$a */
    public class C5711a implements InterfaceC39534f<CozeFileData> {

        /* renamed from: a */
        public final /* synthetic */ AiAnalysisFile f16987a;

        public C5711a(final AiAnalysisFile val$analysisFile) {
            this.f16987a = val$analysisFile;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<CozeFileData> call, Throwable throwable) {
            CozeImageUploader.this.m160258b("coze_image upload failure");
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<CozeFileData> call, C39533e0<CozeFileData> response) {
            if (response.m160417g() && response.m160413a() != null) {
                CozeFileData cozeFileDataM160413a = response.m160413a();
                if (cozeFileDataM160413a.isStatus()) {
                    AiAgentImage aiAgentImageM18930d = this.f16987a.m18930d();
                    aiAgentImageM18930d.setUrl(cozeFileDataM160413a.getPicUrl());
                    aiAgentImageM18930d.setLength_str(cozeFileDataM160413a.getSize());
                    aiAgentImageM18930d.setObjectid(cozeFileDataM160413a.getObjectid());
                    aiAgentImageM18930d.setCx_cs_objectId(cozeFileDataM160413a.getCx_cs_objectId());
                    CozeImageUploader.this.f143206a.m160251i(CozeImageUploader.this);
                    return;
                }
                CozeImageUploader.this.f143206a.m160249g(CozeImageUploader.this, cozeFileDataM160413a.getMsg());
                return;
            }
            CozeImageUploader.this.m160258b("coze_image upload failed, " + response.m160418h());
        }
    }

    @Override // p911r6.AbstractC39464e
    /* renamed from: a */
    public void mo5280a() {
        this.f16985b.setCurrentState(Lifecycle.State.DESTROYED);
        InterfaceC39530d<CozeFileData> interfaceC39530d = this.f16986c;
        if (interfaceC39530d != null) {
            interfaceC39530d.cancel();
        }
        this.f16986c = null;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    @NonNull
    public Lifecycle getLifecycle() {
        return this.f16985b;
    }

    /* renamed from: j */
    public final LiveData<String> m19163j(final Context context, final AiAnalysisFile analysisFile) {
        return Transformations.map(C38902a.m158854c(new InterfaceC38904c() { // from class: j5.c
            @Override // p850p4.InterfaceC38904c
            public final Object doInBackground() {
                return C5666k.m18892a(context, Uri.parse(analysisFile.m18930d().getLocalUri()));
            }
        }).execute(), new C35052d());
    }

    /* renamed from: k */
    public final void m19164k(String imageBase64, AiAnalysisFile analysisFile, AbstractC39466g uploadParam) {
        if (!(uploadParam instanceof C35055g)) {
            m160258b("coze_image upload failed, appId is null");
            return;
        }
        InterfaceC39530d<CozeFileData> interfaceC39530dM139108c = C35057i.m139108c(((C35055g) uploadParam).m139105a(), imageBase64);
        this.f16986c = interfaceC39530dM139108c;
        if (interfaceC39530dM139108c == null) {
            m160258b("coze_image upload failed, create request fail");
        } else {
            interfaceC39530dM139108c.mo160392i(new C5711a(analysisFile));
        }
    }

    public CozeImageUploader(AbstractC39461b uploadManager) {
        super(uploadManager);
        LifecycleRegistry lifecycleRegistry = new LifecycleRegistry(this);
        this.f16985b = lifecycleRegistry;
        lifecycleRegistry.setCurrentState(Lifecycle.State.RESUMED);
    }

    /* renamed from: d */
    public static /* synthetic */ void m19157d(CozeImageUploader cozeImageUploader, AiAnalysisFile aiAnalysisFile, AbstractC39466g abstractC39466g, String str) {
        cozeImageUploader.getClass();
        if (TextUtils.isEmpty(str)) {
            cozeImageUploader.m160258b("coze_image upload failed, encode error");
            return;
        }
        cozeImageUploader.f143206a.m160250h(cozeImageUploader, 30);
        cozeImageUploader.m19164k("data:" + aiAnalysisFile.m18930d().getMimeType() + ";base64," + str, aiAnalysisFile, abstractC39466g);
    }

    @Override // p911r6.AbstractC39464e
    /* renamed from: c */
    public void mo5281c(final AiAnalysisFile analysisFile, final AbstractC39466g uploadParam) {
        m19163j(C0092b.m378f().m385g(), analysisFile).observe(this, new Observer() { // from class: j5.e
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CozeImageUploader.m19157d(this.f132548a, analysisFile, uploadParam, (String) obj);
            }
        });
    }
}
