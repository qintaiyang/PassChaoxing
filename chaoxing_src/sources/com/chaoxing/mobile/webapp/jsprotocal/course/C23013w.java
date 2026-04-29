package com.chaoxing.mobile.webapp.jsprotocal.course;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.rklive.C21727k1;
import com.chaoxing.mobile.rklive.Rk46LiveParams;
import com.chaoxing.mobile.rklive.RkParams;
import com.chaoxing.mobile.study.home.mainpage.viewmodel.C22350b;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.ocr.p261ui.camera.C23470c;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26104j;
import de.C32518b;
import de.C32535s;
import java.text.SimpleDateFormat;
import java.util.Date;
import org.json.JSONObject;
import p1063wv.C41243d;
import p603gj.InterfaceC33361a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_OPEN_CLASSICAL_COURSE")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.course.w */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23013w extends AbstractC22898a {

    /* renamed from: k */
    public Activity f84919k;

    /* renamed from: l */
    public boolean f84920l;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.course.w$a */
    public class a implements Observer<C32518b<String>> {

        /* renamed from: a */
        public final /* synthetic */ RkParams f84921a;

        public a(final RkParams val$params) {
            this.f84921a = val$params;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<String> stringApiResponse) {
            if (stringApiResponse.m132376g()) {
                C23013w.this.f84920l = false;
                C23013w.this.m92349O(this.f84921a, stringApiResponse.f125855c);
            } else if (stringApiResponse.m132373d()) {
                C23013w.this.f84920l = false;
                C23013w.this.m92346L();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.course.w$b */
    public class b implements DialogInterface.OnClickListener {
        public b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.course.w$c */
    public class c implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ String f84924a;

        public c(final String val$data) {
            this.f84924a = val$data;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
            WebViewerParams webViewerParams = new WebViewerParams();
            webViewerParams.setUrl(this.f84924a);
            webViewerParams.setUseClientTool(0);
            webViewerParams.setToolbarType(0);
            Intent intent = new Intent(C23013w.this.f84919k, (Class<?>) WebAppViewerActivity.class);
            intent.putExtra("webViewerParams", webViewerParams);
            C23013w.this.f84919k.startActivity(intent);
        }
    }

    /* renamed from: K */
    public final void m92345K(String value) {
        if (CommonUtils.isFastClick(C23470c.f86893b) || this.f84920l) {
            return;
        }
        this.f84920l = true;
        RkParams rkParams = (RkParams) C41243d.m166798a().m107935r(value, RkParams.class);
        if (rkParams == null) {
            return;
        }
        String puid = AccountManager.m97946E().m97969F().getPuid();
        String fid = AccountManager.m97946E().m97969F().getFid();
        String chapterId = rkParams.getPlayType() == 0 ? "" : rkParams.getChapterId();
        String liveId = rkParams.getPlayType() != 0 ? rkParams.getLiveId() : "";
        String str = new SimpleDateFormat("yyyyMMddHH").format(new Date());
        ((InterfaceC33361a) C32535s.m132431c("https://ke.chaoxing.com/").m160426g(InterfaceC33361a.class)).m135224u(rkParams.getCourseId(), chapterId, rkParams.getRoomId(), puid, fid, liveId, str, "v2", rkParams.getPlayType(), C26104j.m106658d("chapterId=" + chapterId + "&courseId=" + rkParams.getCourseId() + "&fid=" + fid + "&liveId=" + liveId + "&playType=" + rkParams.getPlayType() + "&puid=" + puid + "&roomId=" + rkParams.getRoomId() + "&time=" + str + "&version=v2" + C22350b.f82408b)).observe((LifecycleOwner) this.f84919k, new a(rkParams));
    }

    /* renamed from: M */
    public final void m92347M(String msg, String data) {
        CustomerDialog customerDialog = new CustomerDialog(this.f84919k);
        customerDialog.m24878u(C8207R.string.comment_reminder);
        customerDialog.m24858C(msg);
        customerDialog.setCancelable(false);
        customerDialog.m24862G(C8207R.string.pcenter_contents_cancel, new b());
        customerDialog.m24867L(C8207R.string.pcenter_contents_sure, new c(data));
        customerDialog.show();
    }

    public C23013w(Activity activity, WebClient webClient) {
        super(activity, webClient);
        this.f84919k = activity;
    }

    /* renamed from: N */
    public final void m92348N(RkParams rkParams, Rk46LiveParams params) {
        int playType = rkParams.getPlayType();
        if (playType != 0) {
            if (playType != 1) {
                return;
            }
            C21727k1.m86038n(this.f84919k, rkParams, params);
            return;
        }
        C21727k1.m86037m(this.f84919k, rkParams, params);
    }

    /* renamed from: O */
    public final void m92349O(RkParams rkParams, String response) {
        Rk46LiveParams rk46LiveParams;
        if (!TextUtils.isEmpty(response)) {
            try {
                JSONObject jSONObject = new JSONObject(response);
                if (jSONObject.optBoolean("status")) {
                    String strOptString = jSONObject.optString("data");
                    if (!TextUtils.isEmpty(strOptString) && (rk46LiveParams = (Rk46LiveParams) C41243d.m166798a().m107935r(strOptString, Rk46LiveParams.class)) != null) {
                        m92348N(rkParams, rk46LiveParams);
                        return;
                    }
                    return;
                }
                String strOptString2 = jSONObject.optString("msg");
                String strOptString3 = jSONObject.optString("data");
                if (TextUtils.isEmpty(strOptString3)) {
                    C6518a.m23606k(this.f84919k, strOptString2).m23623s();
                } else {
                    m92347M(strOptString2, strOptString3);
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        m92345K(value);
    }

    /* renamed from: L */
    public final void m92346L() {
    }
}
