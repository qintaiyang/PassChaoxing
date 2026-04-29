package p632hp;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.recognition.RecognitionActivity;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.chaoxing.ocr.model.ImageOcrResult;
import com.chaoxing.ocr.p261ui.camera.CameraActivity;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.p295ui.WebClient;
import gq.C33380b;
import ie.C33960f;
import java.io.File;
import org.json.JSONObject;
import p521dq.C32638a;
import p719kl.C35319a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_PHOTO_OCR")
/* renamed from: hp.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C33679g extends AbstractC22898a {

    /* renamed from: m */
    public static final int f128775m = 1;

    /* renamed from: k */
    public Activity f128776k;

    /* renamed from: l */
    public boolean f128777l;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: hp.g$a */
    public class a implements Observer<ImageOcrResult> {
        public a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable ImageOcrResult result) {
            try {
                JSONObject jSONObject = new JSONObject();
                if (result == null || !result.isSuccess()) {
                    jSONObject.put("result", 0);
                    if (C33960f.m137127c(result.getMsg())) {
                        result.setMsg("文字识别失败");
                    }
                    jSONObject.put("msg", result.getMsg());
                    return;
                }
                String strM135243a = C33380b.m135243a(result.getData());
                if (!C33679g.this.f128777l) {
                    if (TextUtils.isEmpty(strM135243a)) {
                        return;
                    }
                    Intent intent = new Intent(C33679g.this.f128776k, (Class<?>) RecognitionActivity.class);
                    intent.putExtra(RecognitionActivity.f76214n, strM135243a);
                    C33679g.this.f128776k.startActivity(intent);
                    return;
                }
                jSONObject.put("result", 1);
                if (C33960f.m137127c(result.getMsg())) {
                    result.setMsg("文字识别成功");
                }
                jSONObject.put("msg", result.getMsg());
                jSONObject.put("ocrContent", strM135243a);
                C33679g.this.m91917r("CLIENT_PHOTO_OCR", jSONObject.toString());
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: I */
    private void m136217I() {
        Intent intent = new Intent(this.f128776k, (Class<?>) CameraActivity.class);
        intent.putExtra(CameraActivity.f86730y, C35319a.m140660a(this.f128776k).getAbsolutePath());
        intent.putExtra(CameraActivity.f86731z, CameraActivity.f86722A);
        m91904D(intent, 1);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        try {
            this.f128777l = new JSONObject(value).optBoolean("receiveOcrContent");
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        if (this.f128776k != null) {
            m136217I();
        }
    }

    public C33679g(Activity activity, WebClient webClient) {
        super(activity, webClient);
        this.f128776k = activity;
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    /* renamed from: a */
    public void mo88545a(int requestCode, int resultCode, Intent data) {
        super.mo88545a(requestCode, resultCode, data);
        if (requestCode == 1 && resultCode == -1) {
            C6518a.m23606k(this.f128776k, "识别中....").m23623s();
            C32638a.m132639a(this.f128776k, Uri.fromFile(new File(C35319a.m140660a(this.f128776k).getAbsolutePath()))).m132641b("1").m132642c(AccountManager.m97946E().m97969F().getPuid()).mo132640a().observe(m91910k(), new a());
        }
    }
}
