package mp;

import android.app.Activity;
import android.content.DialogInterface;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.lib_calculator.C7649b;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.editor.EditorForHtmlFragment;
import com.chaoxing.mobile.fanya.C12267f;
import com.chaoxing.mobile.live.voicelive.C16729l;
import com.chaoxing.mobile.live.voicelive.VoiceParams;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import de.C32518b;
import de.C32535s;
import ie.C33960f;
import org.json.JSONObject;
import p1063wv.C41243d;
import p746lm.InterfaceC37478d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_VOICE_LIVE_CHECK")
/* renamed from: mp.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C37800b extends AbstractC22898a {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: mp.b$a */
    public class a implements DialogInterface.OnClickListener {
        public a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
            C37800b.this.m155457L();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: mp.b$b */
    public class b implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ String f139524a;

        public b(final String val$synClassroomId) {
            this.f139524a = val$synClassroomId;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
            if (!C33960f.m137129e(this.f139524a)) {
                C12267f.m47335l().m47338A(C37800b.this.f84530a, this.f139524a);
                C12267f.m47335l().m47341D("");
                C37800b.this.m155456O(this.f139524a);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: mp.b$c */
    public class c implements Observer<C32518b<String>> {
        public c() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<String> apiResponse) {
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    C37800b.this.m155459N(apiResponse.f125855c);
                } else if (apiResponse.m132373d()) {
                    C12267f.m47335l().m47360t(C37800b.this.f84530a);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: mp.b$d */
    public class d implements Observer<C32518b<String>> {
        public d() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<String> apiResponse) {
            if (apiResponse.m132375f() || apiResponse.m132376g()) {
                return;
            }
            apiResponse.m132373d();
        }
    }

    /* renamed from: L */
    public final void m155457L() {
        try {
            ((InterfaceC37478d) C32535s.m132431c("https://x.chaoxing.com/").m160426g(InterfaceC37478d.class)).m154126a0().observe(m91910k(), new c());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: N */
    public final void m155459N(String result) {
        VoiceParams voiceParams;
        try {
            JSONObject jSONObject = new JSONObject(result);
            if (jSONObject.optInt("result") == 1 && (voiceParams = (VoiceParams) C41243d.m166798a().m107935r(jSONObject.optJSONObject("data").toString(), VoiceParams.class)) != null && voiceParams.getHasUnfinishedClassroomLive() == 1) {
                m155458M(voiceParams);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: P */
    public final void m155460P(String liveId, String synClassroomId) {
        CustomerDialog customerDialog = new CustomerDialog(this.f84530a);
        customerDialog.m24858C("你有未结束的速课直播，是否继续？");
        customerDialog.m24869N(C7649b.f24733I, new a());
        customerDialog.m24864I(EditorForHtmlFragment.f41743O1, new b(synClassroomId));
        customerDialog.setCancelable(false);
        customerDialog.show();
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        if (this.f84530a.isFinishing() || TextUtils.isEmpty(value)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(value);
            String strOptString = jSONObject.optString("liveId");
            String strOptString2 = jSONObject.optString("synClassroomId");
            if (TextUtils.isEmpty(C16729l.m64894i(this.f84530a).m64895j())) {
                if (C33960f.m137129e(strOptString2)) {
                    return;
                }
                m155460P(strOptString, strOptString2);
            } else {
                if (TextUtils.equals(strOptString, C16729l.m64894i(this.f84530a).m64895j())) {
                    return;
                }
                C6518a.m23605j(this.f84530a, C8207R.string.live_other_living).m23623s();
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    public C37800b(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: O */
    public void m155456O(String synClassroomId) {
        if (C26117w.m106867s(synClassroomId)) {
            return;
        }
        try {
            ((InterfaceC37478d) C32535s.m132431c("https://x.chaoxing.com/").m160426g(InterfaceC37478d.class)).m154070F(synClassroomId).observe(m91910k(), new d());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: M */
    public final void m155458M(VoiceParams params) throws InterruptedException {
        if (params.getFunConfigs() != null && params.getFunConfigs().getFunTag() == 1) {
            C12267f.m47335l().m47341D(params.getFunConfigs().getIclassuid());
            C12267f.m47335l().m47340C(this.f84530a, C12267f.m47336o(params.getFunConfig()));
        }
        C16729l.m64894i(this.f84530a).m64903r(params);
    }
}
