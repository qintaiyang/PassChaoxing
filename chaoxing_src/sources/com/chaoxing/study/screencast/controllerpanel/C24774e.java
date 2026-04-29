package com.chaoxing.study.screencast.controllerpanel;

import android.content.Context;
import android.os.Handler;
import android.util.Log;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.libraryscreencast.C8175R;
import com.chaoxing.study.screencast.ClassCastScreenManager;
import com.chaoxing.study.screencast.InterfaceC24745b;
import com.chaoxing.study.screencast.controllerpanel.been.ResponseResult;
import com.chaoxing.study.screencast.websocket.core.C24805e;
import de.C32535s;
import ie.C33960f;
import ie.C33965k;
import io.socket.client.Socket;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import p1026vs.C40803i;
import p1119yd.C41628a;
import p968ts.C40349c;
import retrofit2.C39533e0;
import retrofit2.InterfaceC39530d;
import retrofit2.InterfaceC39534f;
import rs.InterfaceC39609c;
import ws.InterfaceC41233c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.study.screencast.controllerpanel.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C24774e {

    /* renamed from: k */
    public static C24774e f94153k;

    /* renamed from: a */
    public Context f94154a;

    /* renamed from: d */
    public int f94157d;

    /* renamed from: b */
    public long f94155b = -1;

    /* renamed from: c */
    public List<MediaData> f94156c = new ArrayList();

    /* renamed from: e */
    public boolean f94158e = false;

    /* renamed from: f */
    public Handler f94159f = new Handler();

    /* renamed from: g */
    public InterfaceC41233c f94160g = new a();

    /* renamed from: h */
    public AbstractC24770b f94161h = new b();

    /* renamed from: i */
    public InterfaceC24780k f94162i = new d();

    /* renamed from: j */
    public InterfaceC24745b f94163j = new e();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.screencast.controllerpanel.e$a */
    public class a implements InterfaceC41233c {
        public a() {
        }

        @Override // ws.InterfaceC41233c
        /* renamed from: a */
        public void mo101305a(C24805e c24805e) {
            if (c24805e.m101453j()) {
                if (!C24774e.this.f94158e) {
                    C24774e.this.m101304z();
                    MediaPanelController.m101171m().m101196w();
                    C24774e.this.f94158e = true;
                    return;
                }
                return;
            }
            if (c24805e.m101455l()) {
                Log.i("connect:", Socket.EVENT_DISCONNECT);
                C24774e.this.f94158e = false;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.screencast.controllerpanel.e$b */
    public class b extends AbstractC24770b {
        public b() {
        }

        @Override // com.chaoxing.study.screencast.controllerpanel.AbstractC24770b
        /* renamed from: a */
        public void mo101258a(long j11, int i11, InterfaceC24769a interfaceC24769a) {
            C24774e.this.m101298t(((MediaData) C24774e.this.f94156c.get(i11)).getMediaInfoPath(), j11, i11, interfaceC24769a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.screencast.controllerpanel.e$c */
    public class c implements InterfaceC39534f<String> {

        /* renamed from: a */
        public final /* synthetic */ long f94166a;

        /* renamed from: b */
        public final /* synthetic */ int f94167b;

        /* renamed from: c */
        public final /* synthetic */ InterfaceC24769a f94168c;

        public c(long j11, int i11, InterfaceC24769a interfaceC24769a) {
            this.f94166a = j11;
            this.f94167b = i11;
            this.f94168c = interfaceC24769a;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<String> interfaceC39530d, Throwable th2) {
            C24774e.this.m101295p(this.f94166a, this.f94167b, C24774e.this.m101297r(th2), this.f94168c);
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<String> interfaceC39530d, C39533e0<String> c39533e0) {
            if (c39533e0 != null) {
                C24774e.this.m101295p(this.f94166a, this.f94167b, C24774e.this.m101299u(c39533e0.m160413a()), this.f94168c);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.screencast.controllerpanel.e$d */
    public class d implements InterfaceC24780k {
        @Override // com.chaoxing.study.screencast.controllerpanel.InterfaceC24780k
        /* renamed from: a */
        public void mo101306a(int i11) {
            if (i11 == 3) {
                try {
                    C40803i.m165725f().m165729g(C24774e.this.f94160g);
                    ClassCastScreenManager.m101093h().m101118W(C24774e.this.f94163j);
                    C24774e.this.m101293n();
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
        }

        public d() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.screencast.controllerpanel.e$e */
    public class e implements InterfaceC24745b {
        public e() {
        }

        @Override // com.chaoxing.study.screencast.InterfaceC24745b
        /* renamed from: a */
        public void mo25595a(int i11) {
            if (i11 == 0) {
                C24774e.this.m101292m();
                C24774e.this.m101293n();
            }
        }
    }

    /* renamed from: s */
    public static C24774e m101290s() {
        if (f94153k == null) {
            f94153k = new C24774e();
        }
        return f94153k;
    }

    /* renamed from: n */
    public final void m101293n() {
        List<MediaData> list = this.f94156c;
        if (list != null) {
            list.clear();
            this.f94156c = null;
        }
        f94153k = null;
    }

    /* renamed from: q */
    public final void m101296q(Context context, List<MediaData> list, int i11) {
        if (list == null) {
            return;
        }
        this.f94154a = context.getApplicationContext();
        this.f94156c.clear();
        this.f94156c.addAll(list);
        this.f94157d = i11;
        m101303y();
        C40803i.m165725f().m165726c(this.f94160g);
        this.f94158e = C40349c.m163836b().m163837c();
        Log.i("test", "hasinit:" + this.f94158e);
        if (!this.f94158e) {
            C40349c.m163836b().m163843i(context);
        } else {
            m101304z();
            m101300v();
        }
    }

    /* renamed from: t */
    public final void m101298t(String str, long j11, int i11, InterfaceC24769a interfaceC24769a) {
        if (interfaceC24769a != null) {
            interfaceC24769a.mo101210c(j11, i11);
        }
        ((InterfaceC39609c) C32535s.m132432d("https://mooc1-api.chaoxing.com/", true).m160426g(InterfaceC39609c.class)).m160799c(str).mo160392i(new c(j11, i11, interfaceC24769a));
    }

    /* renamed from: u */
    public final ResponseResult m101299u(String str) {
        ResponseResult responseResult = new ResponseResult();
        if (C33960f.m137127c(str)) {
            return responseResult;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.optInt("result") != 1) {
                responseResult.setErrorMsg(jSONObject.optString("errorMsg", "暂时无法播放，请稍后再试!"));
                return responseResult;
            }
            JSONObject jSONObject2 = jSONObject.getJSONObject("data");
            if (jSONObject2 == null) {
                responseResult.setErrorMsg("暂时无法播放，请稍后再试!");
                return responseResult;
            }
            String strOptString = jSONObject2.optString("mp3");
            if (C33960f.m137127c(strOptString)) {
                responseResult.setErrorMsg("暂时无法播放，请稍后再试!");
                return responseResult;
            }
            responseResult.setData(strOptString);
            responseResult.setResult(1);
            return responseResult;
        } catch (JSONException e11) {
            e11.printStackTrace();
            responseResult.setErrorMsg("暂时无法播放，请稍后再试!");
            return responseResult;
        }
    }

    /* renamed from: A */
    public void m101291A(int i11, int i12) {
        MediaPanelController.m101171m().m101183L(i11, i12);
    }

    /* renamed from: m */
    public final void m101292m() {
        if (MediaPanelController.m101171m().m101191r()) {
            MediaPanelController.m101171m().m101174C();
            C40803i.m165725f().m165729g(this.f94160g);
            ClassCastScreenManager.m101093h().m101118W(this.f94163j);
        }
    }

    /* renamed from: o */
    public void m101294o() {
        if (ClassCastScreenManager.m101093h().m101129m() == 1) {
            m101292m();
        }
        m101293n();
    }

    /* renamed from: p */
    public final void m101295p(long j11, int i11, ResponseResult responseResult, InterfaceC24769a interfaceC24769a) {
        if (responseResult.getResult() == 1) {
            String str = (String) responseResult.getData();
            if (interfaceC24769a != null) {
                MediaExtField mediaExtField = new MediaExtField();
                mediaExtField.setUrl(str);
                interfaceC24769a.mo101208a(j11, i11, mediaExtField);
                this.f94156c.get(i11).setMediaPath(str);
                return;
            }
            return;
        }
        if (interfaceC24769a != null) {
            interfaceC24769a.mo101209b(j11, i11, null, responseResult.getErrorMsg());
        }
    }

    /* renamed from: r */
    public final ResponseResult m101297r(Throwable th2) {
        String strM168537a = C41628a.m168537a(th2);
        ResponseResult responseResult = new ResponseResult();
        responseResult.setResult(0);
        responseResult.setErrorMsg(strM168537a);
        return responseResult;
    }

    /* renamed from: v */
    public final void m101300v() {
        MediaPanelController.m101171m().m101197x(this.f94157d);
    }

    /* renamed from: w */
    public void m101301w(Context context, List<MediaData> list, int i11) {
        if (C33965k.m137173a(context)) {
            m101296q(context, list, i11);
        } else {
            C6518a.m23605j(context, C8175R.string.study_screencast_permission_tip_allow_system_alert_window).m23623s();
            C33965k.m137178f(context);
        }
    }

    /* renamed from: x */
    public void m101302x() {
        MediaPanelController.m101171m().m101199z();
    }

    /* renamed from: y */
    public final void m101303y() {
        MediaPanelController.m101171m().m101178G(this.f94154a, 0);
        MediaPanelController.m101171m().m101176E(this.f94161h);
        MediaPanelController.m101171m().m101177F(this.f94162i);
        this.f94155b = System.currentTimeMillis();
        MediaPanelController.m101171m().m101189p(this.f94155b, null, this.f94156c, this.f94157d);
        ClassCastScreenManager.m101093h().m101124d(this.f94163j);
    }

    /* renamed from: z */
    public final void m101304z() {
        C24772c.m101263c().m101272l(this.f94159f);
    }
}
