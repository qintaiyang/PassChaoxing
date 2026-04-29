package com.chaoxing.mobile.voice.cloud;

import android.net.Uri;
import com.alibaba.android.arouter.launcher.C3731a;
import com.chaoxing.aicore.analysis.AiAnalysisFile;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.mobile.clouddisk.C10362m;
import com.chaoxing.mobile.clouddisk.bean.CloudDetailsResponse;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.router.clouddisk.services.ICloudDiskService;
import com.fanzhou.util.C26117w;
import de.C32535s;
import java.io.File;
import p047bk.C2987b;
import p716kf.C35308d;
import p716kf.InterfaceC35306b;
import p803o6.AbstractC38105b;
import p930rr.InterfaceC39606e;
import retrofit2.C39533e0;
import retrofit2.InterfaceC39530d;
import retrofit2.InterfaceC39534f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.voice.cloud.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22812a extends AbstractC38105b {

    /* renamed from: b */
    public InterfaceC39530d<CloudDetailsResponse> f84267b;

    /* renamed from: c */
    public InterfaceC39606e f84268c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.voice.cloud.a$a */
    public class a implements InterfaceC39606e.a {

        /* renamed from: a */
        public final /* synthetic */ AiAnalysisFile f84269a;

        public a(final AiAnalysisFile val$analysisFile) {
            this.f84269a = val$analysisFile;
        }

        @Override // p930rr.InterfaceC39606e.a
        /* renamed from: b */
        public void mo40182b(File downFile) {
            this.f84269a.m18929c().setLocalUri(Uri.fromFile(downFile).toString());
            C22812a.this.m156856h(this.f84269a);
        }

        @Override // p930rr.InterfaceC39606e.a
        public void onError(String msg) {
            C22812a.this.m156853d(this.f84269a, msg);
        }

        @Override // p930rr.InterfaceC39606e.a
        public void onProgress(long currentOffset, long totalLength) {
            if (currentOffset <= totalLength) {
                C22812a.this.m156854f(this.f84269a, (int) ((currentOffset * 100) / totalLength));
            }
        }

        @Override // p930rr.InterfaceC39606e.a
        public void onStart() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.voice.cloud.a$b */
    public class b implements InterfaceC39534f<CloudDetailsResponse> {

        /* renamed from: a */
        public final /* synthetic */ CloudDiskFile1 f84271a;

        /* renamed from: b */
        public final /* synthetic */ AiAnalysisFile f84272b;

        public b(final CloudDiskFile1 val$cloudFile, final AiAnalysisFile val$analysisFile) {
            this.f84271a = val$cloudFile;
            this.f84272b = val$analysisFile;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<CloudDetailsResponse> call, Throwable throwable) {
            C22812a.this.m156853d(this.f84272b, "cloud file get url failed");
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<CloudDetailsResponse> call, C39533e0<CloudDetailsResponse> response) {
            if (response.m160417g() && response.m160413a() != null) {
                CloudDetailsResponse cloudDetailsResponseM160413a = response.m160413a();
                if (cloudDetailsResponseM160413a.getResult() && cloudDetailsResponseM160413a.getData() != null) {
                    this.f84271a.setSize(cloudDetailsResponseM160413a.getData().getSize());
                    this.f84271a.setDownUrl(cloudDetailsResponseM160413a.getUrl());
                    C22812a.this.m91598q(this.f84272b, this.f84271a);
                    return;
                }
            }
            C22812a.this.m156853d(this.f84272b, "cloud file get url failed2");
        }
    }

    @Override // p803o6.AbstractC38105b
    /* renamed from: e */
    public boolean mo91596e(AiAnalysisFile analysisFile) {
        return false;
    }

    @Override // p803o6.AbstractC38105b
    /* renamed from: b */
    public void mo91594b() {
        InterfaceC39530d<CloudDetailsResponse> interfaceC39530d = this.f84267b;
        if (interfaceC39530d != null) {
            interfaceC39530d.cancel();
        }
        InterfaceC39606e interfaceC39606e = this.f84268c;
        if (interfaceC39606e != null) {
            interfaceC39606e.cancel();
        }
    }

    /* renamed from: o */
    public static File m91593o(CloudDiskFile1 cloudFile) {
        String objectId = cloudFile.getObjectId();
        if (C26117w.m106865q(objectId)) {
            objectId = cloudFile.getResid();
        }
        File directory = C10362m.m39539b(C8104e.m30969l().m30979m(), objectId).getDirectory();
        if (!directory.exists()) {
            directory.mkdirs();
        }
        return directory;
    }

    @Override // p803o6.AbstractC38105b
    /* renamed from: c */
    public void mo91595c(AiAnalysisFile analysisFile) {
        if (!(analysisFile.m18929c().getExtra() instanceof CloudDiskFile1)) {
            return;
        }
        CloudDiskFile1 cloudDiskFile1 = (CloudDiskFile1) analysisFile.m18929c().getExtra();
        File file = new File(m91593o(cloudDiskFile1), cloudDiskFile1.getName());
        if (file.exists()) {
            analysisFile.m18929c().setLocalUri(Uri.fromFile(file).toString());
            m156852a(analysisFile);
        } else if (C26117w.m106867s(cloudDiskFile1.getDownUrl())) {
            m91597p(analysisFile, cloudDiskFile1);
        } else {
            m91598q(analysisFile, cloudDiskFile1);
        }
    }

    /* renamed from: p */
    public final void m91597p(AiAnalysisFile analysisFile, CloudDiskFile1 cloudFile) {
        InterfaceC39530d<CloudDetailsResponse> interfaceC39530dM140580l = ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d(cloudFile.getFid(), cloudFile.getIsMirror(), cloudFile.getMirrorConfig())).m135168c(C2987b.m4497r(cloudFile.getFid(), cloudFile.getIsMirror(), cloudFile.getMirrorConfig())).m160426g(InterfaceC35306b.class)).m140580l(cloudFile.getPuid(), cloudFile.getResid());
        this.f84267b = interfaceC39530dM140580l;
        interfaceC39530dM140580l.mo160392i(new b(cloudFile, analysisFile));
    }

    /* renamed from: q */
    public final void m91598q(AiAnalysisFile analysisFile, CloudDiskFile1 cloudFile) {
        if (C26117w.m106867s(cloudFile.getDownUrl())) {
            m156853d(analysisFile, "cloud file is not exists");
            return;
        }
        InterfaceC39606e interfaceC39606eMo39761d = ((ICloudDiskService) C3731a.m9676j().m9692p(ICloudDiskService.class)).mo39761d();
        this.f84268c = interfaceC39606eMo39761d;
        interfaceC39606eMo39761d.mo153871a(cloudFile.getDownUrl());
        this.f84268c.mo153873c(m91593o(cloudFile).getAbsolutePath());
        this.f84268c.mo153872b(cloudFile.getName());
        this.f84268c.mo153874d(new a(analysisFile));
    }
}
