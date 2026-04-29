package com.chaoxing.mobile.webapp.jsprotocal.exam;

import android.app.Activity;
import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import com.chaoxing.mobile.exam.collect.FaceCollectManager;
import com.chaoxing.mobile.webapp.C23365x;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import ie.C33960f;
import java.util.Objects;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_FACE_COLLECTION")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.exam.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23034i extends AbstractC22898a {
    public C23034i(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    /* renamed from: a */
    public void mo88545a(int requestCode, int resultCode, Intent data) {
        super.mo88545a(requestCode, resultCode, data);
        FaceCollectManager.m46881Z().m46941m0(requestCode, resultCode, data);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void destory() {
        if (Objects.equals(FaceCollectManager.m46881Z().m46932d0(), C23365x.m93659c().m93663e(m91910k()))) {
            FaceCollectManager.m46881Z().m46918O();
            FaceCollectManager.m46881Z().m46942n0();
        }
        super.destory();
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(final String value) {
        if (C33960f.m137127c(value)) {
            return;
        }
        FaceCollectManager.m46881Z().m46925V(1, C23365x.m93659c().m93663e(m91910k()), 0, (AppCompatActivity) this.f84530a, value);
    }
}
