package com.chaoxing.mobile.voice.cloud;

import android.net.Uri;
import android.text.TextUtils;
import com.chaoxing.aicore.analysis.AiAnalysisFile;
import com.chaoxing.aicore.data.AiAgentImage;
import com.chaoxing.mobile.clouddisk.InterfaceC10351d0;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.clouddisk.upload.C10806a;
import com.fanzhou.loader.Result;
import p911r6.AbstractC39461b;
import p911r6.AbstractC39464e;
import p911r6.AbstractC39466g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.voice.cloud.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22814c extends AbstractC39464e {

    /* renamed from: b */
    public final C10806a f84275b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.voice.cloud.c$a */
    public class a implements InterfaceC10351d0 {

        /* renamed from: a */
        public final /* synthetic */ AiAgentImage f84276a;

        public a(final AiAgentImage val$agentImage) {
            this.f84276a = val$agentImage;
        }

        @Override // com.chaoxing.mobile.clouddisk.InterfaceC10351d0
        /* renamed from: b */
        public void mo30155b(int upload, int total) {
            C22814c.this.f143206a.m160250h(C22814c.this, (int) ((upload * 100.0f) / total));
        }

        @Override // com.chaoxing.mobile.clouddisk.InterfaceC10351d0
        /* renamed from: a */
        public void mo30154a(Result result) {
            String message;
            if (result.getStatus() == 1 && (result.getData() instanceof CloudDiskFile1)) {
                CloudDiskFile1 cloudDiskFile1 = (CloudDiskFile1) result.getData();
                this.f84276a.setUrl(cloudDiskFile1.getThumbnail().replace("type=img", "type=jpg"));
                this.f84276a.setCx_cs_objectId(cloudDiskFile1.getObjectId());
                C22814c.this.f143206a.m160251i(C22814c.this);
                return;
            }
            if (TextUtils.isEmpty(result.getMessage())) {
                message = "ai image upload fail";
            } else {
                message = result.getMessage();
            }
            C22814c.this.m160258b("star_image upload failed, " + message);
        }

        @Override // com.chaoxing.mobile.clouddisk.InterfaceC10351d0
        public void onStart() {
        }
    }

    @Override // p911r6.AbstractC39464e
    /* renamed from: a */
    public void mo5280a() {
        this.f84275b.m41035j();
    }

    @Override // p911r6.AbstractC39464e
    /* renamed from: c */
    public void mo5281c(AiAnalysisFile analysisFile, AbstractC39466g uploadParam) {
        this.f84275b.m41035j();
        AiAgentImage aiAgentImageM18930d = analysisFile.m18930d();
        if (aiAgentImageM18930d == null) {
            m160258b("star_image upload failed,image is null");
        } else {
            this.f84275b.m41048w(Uri.parse(aiAgentImageM18930d.getLocalUri()), new a(aiAgentImageM18930d));
        }
    }

    public C22814c(AbstractC39461b uploadManager) {
        super(uploadManager);
        this.f84275b = new C10806a();
    }
}
