package np;

import android.app.Activity;
import android.content.DialogInterface;
import android.text.TextUtils;
import androidx.lifecycle.Observer;
import be.C2947a;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.DialogC8106g;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import com.tencent.p447mm.opensdk.modelbiz.WXLaunchMiniProgram;
import com.tencent.p447mm.opensdk.openapi.IWXAPI;
import com.tencent.p447mm.opensdk.openapi.WXAPIFactory;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_OPEN_MINI_PROGRAM")
/* renamed from: np.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C37988a extends AbstractC22898a {

    /* renamed from: m */
    public static String f140368m = "openMiniProgram";

    /* renamed from: k */
    public DialogC8106g f140369k;

    /* renamed from: l */
    public final Observer<? super WXLaunchMiniProgram.Resp> f140370l;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: np.a$a */
    public class a implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ String f140371a;

        /* renamed from: b */
        public final /* synthetic */ String f140372b;

        /* renamed from: c */
        public final /* synthetic */ int f140373c;

        public a(final String val$miniProgramAppId, final String val$miniProgramPath, final int val$miniProgramType) {
            this.f140371a = val$miniProgramAppId;
            this.f140372b = val$miniProgramPath;
            this.f140373c = val$miniProgramType;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
            C37988a.this.m156445K(this.f140371a, this.f140372b, this.f140373c);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: np.a$b */
    public class b implements DialogInterface.OnClickListener {
        public b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: np.a$c */
    public class c implements Observer<WXLaunchMiniProgram.Resp> {
        public c() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(WXLaunchMiniProgram.Resp wxLaunchMiniProgram) {
            if (wxLaunchMiniProgram != null) {
                String str = wxLaunchMiniProgram.extMsg;
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("extraData", str);
                    C37988a.this.m91916q(jSONObject.toString());
                    C2947a.m4224h(C37988a.f140368m, WXLaunchMiniProgram.Resp.class).removeObserver(C37988a.this.f140370l);
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
        }
    }

    /* renamed from: I */
    public final void m156443I() {
        if (C2947a.m4224h(f140368m, WXLaunchMiniProgram.Resp.class) != null) {
            C2947a.m4224h(f140368m, WXLaunchMiniProgram.Resp.class).observe(m91910k(), this.f140370l);
        }
    }

    /* renamed from: J */
    public final void m156444J(String value) {
        try {
            DialogC8106g dialogC8106g = this.f140369k;
            if (dialogC8106g == null || !dialogC8106g.isShowing()) {
                JSONObject jSONObject = new JSONObject(value);
                String strOptString = jSONObject.optString("tipMsg");
                if (TextUtils.isEmpty(strOptString)) {
                    strOptString = "您即将离开学习通，打开微信小程序";
                }
                m156446L(strOptString, jSONObject.optString("miniProgramAppId"), jSONObject.optString("miniProgramPath"), jSONObject.optInt("miniProgramType"));
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: L */
    public final void m156446L(String tipMsg, String miniProgramAppId, String miniProgramPath, int miniProgramType) {
        if (this.f140369k == null) {
            this.f140369k = new DialogC8106g(m91909j());
        }
        this.f140369k.m31040u(tipMsg);
        this.f140369k.m31028M(m91909j().getString(C8207R.string.positive), new a(miniProgramAppId, miniProgramPath, miniProgramType));
        this.f140369k.m31023H(m91909j().getString(C8207R.string.cancel), new b());
        this.f140369k.show();
    }

    public C37988a(Activity activity, WebClient webClient) {
        super(activity, webClient);
        this.f140370l = new c();
    }

    /* renamed from: K */
    public final void m156445K(String miniProgramAppId, String miniProgramPath, int miniProgramType) {
        IWXAPI iwxapiCreateWXAPI = WXAPIFactory.createWXAPI(m91909j(), "wx8b5220847f7bb64f");
        if (iwxapiCreateWXAPI.isWXAppInstalled()) {
            WXLaunchMiniProgram.Req req = new WXLaunchMiniProgram.Req();
            req.userName = miniProgramAppId;
            req.path = miniProgramPath;
            req.miniprogramType = miniProgramType;
            iwxapiCreateWXAPI.sendReq(req);
            m156443I();
            return;
        }
        C6518a.m23606k(m91909j(), "您没有安装微信，请安装后再试").m23623s();
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void destory() {
        super.destory();
        C2947a.m4224h(f140368m, WXLaunchMiniProgram.Resp.class).removeObservers(m91910k());
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        if (TextUtils.isEmpty(value)) {
            return;
        }
        m156444J(value);
    }
}
