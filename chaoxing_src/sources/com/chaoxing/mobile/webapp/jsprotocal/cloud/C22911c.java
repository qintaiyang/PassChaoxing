package com.chaoxing.mobile.webapp.jsprotocal.cloud;

import ae.C0133a;
import android.app.Activity;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.clouddisk.C10355f0;
import com.chaoxing.mobile.clouddisk.C10365p;
import com.chaoxing.mobile.clouddisk.C10400s;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_SAVE_CLOUD")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.cloud.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22911c extends AbstractC22898a {

    /* renamed from: k */
    public Activity f84596k;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.cloud.c$a */
    public class a implements C10365p.a {

        /* renamed from: a */
        public final /* synthetic */ CloudDiskFile1 f84597a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.cloud.c$a$a, reason: collision with other inner class name */
        public class C42153a implements C10400s.h0 {
            public C42153a() {
            }

            @Override // com.chaoxing.mobile.clouddisk.C10400s.h0
            /* renamed from: a */
            public void mo34947a(int code, String message) {
                C6518a.m23606k(C22911c.this.f84596k, message).m23623s();
            }
        }

        public a(final CloudDiskFile1 val$file1) {
            this.f84597a = val$file1;
        }

        @Override // com.chaoxing.mobile.clouddisk.C10365p.a
        /* renamed from: a */
        public void mo34946a(CloudDiskFile1 chooseFolder, CloudDiskFile1 rootFolder) {
            C10400s.m39658n(C22911c.this.f84596k).m39680s(C22911c.this.f84596k, C10355f0.m39482h(this.f84597a), chooseFolder, rootFolder, new C42153a());
        }

        @Override // com.chaoxing.mobile.clouddisk.C10365p.a
        public void onCancel() {
        }
    }

    public C22911c(Activity activity, WebClient webClient) {
        super(activity, webClient);
        this.f84596k = activity;
    }

    /* renamed from: H */
    public final void m91982H(String value) {
        try {
            if (!C26117w.m106867s(value)) {
                CloudDiskFile1 cloudDiskFile1 = (CloudDiskFile1) C0133a.m637b(value, CloudDiskFile1.class);
                if (C26117w.m106867s(cloudDiskFile1.getObjectId())) {
                    cloudDiskFile1.setIsfile(false);
                } else {
                    cloudDiskFile1.setIsfile(true);
                }
                C10365p.m39541a(this.f84596k, new a(cloudDiskFile1));
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        m91982H(value);
    }
}
