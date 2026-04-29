package com.chaoxing.mobile.webapp.jsprotocal.media;

import ae.C0133a;
import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.provider.Settings;
import android.util.Base64;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.libhtmleditor.C7662R;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.chat.manager.C8700c4;
import com.chaoxing.mobile.clouddisk.ThirdCloudData;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.live.voicelive.VoiceParams;
import com.chaoxing.mobile.mirror.bean.MirrorConfig;
import com.chaoxing.mobile.note.p238ui.AudioRecordActivity;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.chaoxing.mobile.webapp.jsprotocal.C23017d;
import com.chaoxing.record.manager.C23913a;
import com.chaoxing.record.manager.C23916d;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.Arrays;
import java.util.UUID;
import ng.C37952a;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;
import p011aa.C0117a;
import p1063wv.C41243d;
import p810od.C38135b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = C23017d.f84934g)
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.media.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23081c extends AbstractC22898a implements C23913a.s, C23913a.p {

    /* renamed from: w */
    public static final int f85183w = 41010;

    /* renamed from: k */
    public int f85184k;

    /* renamed from: l */
    public int f85185l;

    /* renamed from: m */
    public int f85186m;

    /* renamed from: n */
    public boolean f85187n;

    /* renamed from: o */
    public boolean f85188o;

    /* renamed from: p */
    public VoiceParams.FunConfig f85189p;

    /* renamed from: q */
    public String f85190q;

    /* renamed from: r */
    public boolean f85191r;

    /* renamed from: s */
    public String f85192s;

    /* renamed from: t */
    public String f85193t;

    /* renamed from: u */
    public MirrorConfig f85194u;

    /* renamed from: v */
    public int f85195v;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.media.c$a */
    public class a implements DialogInterface.OnClickListener {
        public a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            if (C23081c.this.f85186m == 3) {
                C23913a.m97492h0().m97521E0();
            } else {
                C23081c.this.f85187n = true;
                C23081c.this.f84530a.finish();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.media.c$b */
    public class b implements DialogInterface.OnClickListener {
        public b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            if (C23081c.this.f85186m == 3) {
                C23081c.this.f85187n = true;
                C23081c.this.f84530a.finish();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.media.c$c */
    public class c implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Attachment val$attachment;

        public c(final Attachment val$attachment) {
            this.val$attachment = val$attachment;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C8700c4 c8700c4M33018k = C8700c4.m33018k(C23081c.this.f84530a);
            Attachment attachment = this.val$attachment;
            c8700c4M33018k.m33029q(attachment, attachment.getCid(), C10883e.f36826J);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.media.c$d */
    public class d implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$jo;

        public d(final String val$jo) {
            this.val$jo = val$jo;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C23081c.this.m91916q(this.val$jo);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    @Override // com.chaoxing.record.manager.C23913a.s
    /* renamed from: C */
    public void mo29749C() {
        this.f85188o = true;
        if (this.f85186m != 2) {
            C6518a.m23606k(this.f84530a, "录音上传中.....").m23623s();
        }
    }

    @Override // com.chaoxing.record.manager.C23913a.s
    /* renamed from: I0 */
    public void mo29759I0() {
        this.f85188o = false;
        C23913a.m97466G0(this.f85190q);
    }

    @Override // com.chaoxing.record.manager.C23913a.s
    /* renamed from: v */
    public void mo29800v() {
        this.f85188o = false;
        C23913a.m97466G0(this.f85190q);
    }

    @Override // com.chaoxing.record.manager.C23913a.s
    /* renamed from: B */
    public void mo29747B() {
        if (this.f85186m == 1) {
            C23913a.m97492h0().m97539X();
        }
        if (this.f85186m != 3 || C23913a.m97492h0() == null) {
            return;
        }
        m91916q(m92582L(1, C23913a.m97492h0().m97553f0() / 1000));
    }

    /* renamed from: L */
    public final String m92582L(int status, long time) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("recordstatus", status);
            jSONObject.put("recordTime", time);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        return jSONObject.toString();
    }

    /* renamed from: M */
    public String m92583M(String audioData, int audioStatus) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("audioStatus", audioStatus);
            if (!C0117a.m583e(audioData)) {
                jSONObject.put("audioData", audioData);
            }
            jSONObject.put("audioId", this.f85190q);
            jSONObject.put("sampleRate", 8000);
            jSONObject.put("channel", 1);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        C6335d.m22919d().mo22954v("audioData:" + jSONObject);
        return jSONObject.toString();
    }

    /* renamed from: N */
    public final String m92584N(Attachment attachment, int status) {
        if (attachment == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("cid", attachment.getCid());
            jSONObject.put("type", attachment.getAttachmentType() == 26 ? 2 : attachment.getAttachmentType() == 29 ? 3 : 0);
            jSONObject.put("status", status);
            jSONObject.put("data", new JSONObject(C41243d.m166798a().m107913D(attachment)));
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        return jSONObject.toString();
    }

    /* renamed from: O */
    public String m92585O() {
        return System.currentTimeMillis() + "";
    }

    /* renamed from: P */
    public final void m92586P(ThirdCloudData cloudData) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("html", cloudData.getHtml());
            jSONObject.put("size", cloudData.getSize());
            jSONObject.put("duration", cloudData.getDuration());
            m91916q(jSONObject.toString());
        } catch (Exception unused) {
        }
    }

    /* renamed from: Q */
    public void m92587Q() {
        String str = this.f85186m == 3 ? "是否上传录音" : "退出后录音将丢失，且无法恢复哦";
        CustomerDialog customerDialog = new CustomerDialog(this.f84530a);
        customerDialog.m24858C(str);
        customerDialog.m24862G(C8207R.string.cancel, new b()).m24867L(C8207R.string.f26861ok, new a());
        customerDialog.show();
    }

    /* renamed from: R */
    public final void m92588R(int from, boolean needSyncUpload) {
        Intent intent = new Intent(this.f84530a, (Class<?>) AudioRecordActivity.class);
        Bundle bundle = new Bundle();
        bundle.putInt("from", from);
        bundle.putInt("audioType", this.f85186m);
        bundle.putString("record_uuid", this.f85190q);
        bundle.putBoolean("needSyncUpload", needSyncUpload);
        bundle.putString("uploadConfig", this.f85192s);
        bundle.putString("uploadParams", this.f85193t);
        bundle.putParcelable("mirrorConfig", this.f85194u);
        bundle.putInt("recordFileType", this.f85195v);
        intent.putExtras(bundle);
        m91910k().startActivityForResult(intent, this.f85184k);
        this.f84530a.overridePendingTransition(0, 0);
    }

    @Override // com.chaoxing.record.manager.C23913a.s
    /* renamed from: Z */
    public void mo29779Z() {
        if (this.f85186m == 3 && C23913a.m97492h0() != null) {
            m91916q(m92582L(2, C23913a.m97492h0().m97553f0() / 1000));
        }
        if (this.f85186m != 5 || C23913a.m97492h0() == null) {
            return;
        }
        C23913a.m97492h0().m97521E0();
        C23913a.m97492h0().m97523I0(null);
        C23913a.m97466G0(this.f85190q);
        m91916q(m92583M("", 0));
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void destory() {
        if (this.f85186m != 2) {
            C23913a.m97466G0(this.f85190q);
        }
        EventBus.getDefault().unregister(this);
        super.destory();
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        try {
            if (C26117w.m106865q(value)) {
                return;
            }
            JSONObject jSONObject = new JSONObject(value);
            this.f85185l = jSONObject.optInt("from", 0);
            this.f85186m = jSONObject.optInt("audioType", 0);
            int iOptInt = jSONObject.optInt("closeAudio", 0);
            this.f85191r = jSONObject.optInt("needSyncUpload", 0) == 1;
            this.f85192s = jSONObject.optString("uploadConfig");
            this.f85193t = jSONObject.optString("uploadParams");
            this.f85195v = jSONObject.optInt("recordFileType", 0);
            this.f85194u = new MirrorConfig(jSONObject.optString("fid"), jSONObject.optInt("isMirror", 0), jSONObject.optString("mirrorConfig", ""));
            C37952a.m156319a().m156325g(this.f84530a, "");
            if (this.f85186m == 2 && iOptInt == 1) {
                C23916d.m97581f().m97590m();
                return;
            }
            if (C23913a.m97508t0(this.f84530a, this.f85190q)) {
                return;
            }
            int i11 = this.f85186m;
            if (i11 == 1 || i11 == 2) {
                if (this.f85188o) {
                    C6518a.m23606k(this.f84530a, "有录音正在上传，请稍后再试").m23623s();
                    return;
                }
                if (C23913a.m97492h0() == null) {
                    C23913a.m97480W(this.f84530a, C23913a.f89922Z, this.f85195v);
                }
                C23913a.m97492h0();
                C23913a.m97481W0(this.f85190q);
                C23913a.m97492h0().m97530Q0(this.f85191r);
                C23913a.m97492h0().m97537U0(this.f85192s);
                C23913a.m97492h0().m97538V0(this.f85193t);
                C23913a.m97492h0().m97529P0(this.f85194u);
                if (this.f85186m == 2) {
                    this.f85189p = (VoiceParams.FunConfig) C0133a.m637b(jSONObject.optString("funConfig"), VoiceParams.FunConfig.class);
                    C23913a.m97492h0().m97535T0(C23916d.m97581f().m97584g());
                    C23913a.m97492h0().m97527N0(true);
                    C23916d.m97581f().m97588k(m92585O());
                    C23916d.m97581f().m97587j(jSONObject.optString("funConfig"));
                } else {
                    C23913a.m97492h0().m97535T0(this);
                }
                C23913a.m97492h0().m97524J0(this.f85186m);
                if (C23913a.m97492h0().m97565n0() != 1 && C23913a.m97492h0().m97565n0() != 4) {
                    C23913a.m97492h0().m97544Z0(this.f84531b, 41010);
                    return;
                }
                return;
            }
            if (i11 != 3) {
                if (i11 == 4) {
                    m92588R(this.f85185l, this.f85191r);
                    return;
                }
                if (i11 != 5) {
                    m92588R(this.f85185l, this.f85191r);
                    return;
                }
                int iOptInt2 = jSONObject.optInt("audioStatus", 0);
                if (iOptInt2 == 0) {
                    if (C23913a.m97492h0() != null && C23913a.m97492h0().m97565n0() == 1) {
                        C23913a.m97492h0().m97521E0();
                    }
                    if (C23913a.m97492h0() != null) {
                        C23913a.m97492h0().m97523I0(null);
                    }
                    C23913a.m97466G0(this.f85190q);
                    m91916q(m92583M("", 0));
                    return;
                }
                if (iOptInt2 == 1) {
                    if (C23913a.m97492h0() == null || C23913a.m97492h0().m97565n0() != 1) {
                        if (C23913a.m97492h0() == null) {
                            C23913a.m97480W(this.f84530a, C23913a.f89922Z, this.f85195v);
                        }
                        C23913a.m97492h0();
                        C23913a.m97481W0(this.f85190q);
                        C23913a.m97492h0().m97530Q0(this.f85191r);
                        C23913a.m97492h0().m97537U0(this.f85192s);
                        C23913a.m97492h0().m97538V0(this.f85193t);
                        C23913a.m97492h0().m97529P0(this.f85194u);
                        C23913a.m97492h0().m97535T0(this);
                        C23913a.m97492h0().m97523I0(this);
                        C23913a.m97492h0().m97524J0(this.f85186m);
                        C23913a.m97492h0().m97546a1(this.f84531b, false, 0);
                        return;
                    }
                    return;
                }
                return;
            }
            if (this.f85188o) {
                C6518a.m23606k(this.f84530a, "有录音正在上传，请稍后再试").m23623s();
                return;
            }
            int iOptInt3 = jSONObject.optInt("recordstatus", 0);
            if (iOptInt3 < 1) {
                if (C23913a.m97492h0() == null) {
                    C23913a.m97480W(this.f84530a, C23913a.f89922Z, this.f85195v);
                }
                C23913a.m97492h0();
                C23913a.m97481W0(this.f85190q);
                C23913a.m97492h0().m97530Q0(this.f85191r);
                C23913a.m97492h0().m97537U0(this.f85192s);
                C23913a.m97492h0().m97538V0(this.f85193t);
                C23913a.m97492h0().m97529P0(this.f85194u);
                C23913a.m97492h0().m97535T0(this);
                C23913a.m97492h0().m97524J0(this.f85186m);
                C23913a.m97492h0().m97544Z0(this.f84531b, 41010);
                return;
            }
            if (iOptInt3 == 1) {
                if (C23913a.m97492h0() == null) {
                    C23913a.m97480W(this.f84530a, C23913a.f89922Z, this.f85195v);
                } else if (C23913a.m97492h0().m97565n0() == 1) {
                    return;
                }
                C23913a.m97492h0();
                C23913a.m97481W0(this.f85190q);
                C23913a.m97492h0().m97530Q0(this.f85191r);
                C23913a.m97492h0().m97537U0(this.f85192s);
                C23913a.m97492h0().m97538V0(this.f85193t);
                C23913a.m97492h0().m97529P0(this.f85194u);
                C23913a.m97492h0().m97535T0(this);
                C23913a.m97492h0().m97524J0(this.f85186m);
                C23913a.m97492h0().m97544Z0(this.f84531b, 41010);
                return;
            }
            if (iOptInt3 == 2) {
                if (C23913a.m97492h0() == null || C23913a.m97492h0().m97565n0() != 1) {
                    return;
                }
                C23913a.m97492h0().m97520D0();
                return;
            }
            if (iOptInt3 == 3) {
                if (C23913a.m97492h0() != null) {
                    C23913a.m97492h0().m97521E0();
                }
            } else if (iOptInt3 == 4) {
                if (C23913a.m97492h0() != null && C23913a.m97492h0().m97565n0() == 1) {
                    C23913a.m97492h0().m97520D0();
                }
                C23913a.m97464F0();
                m91916q(m92582L(4, 0L));
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a
    /* renamed from: h */
    public LiveData<Boolean> mo91907h() {
        int i11 = this.f85186m;
        if ((i11 != 1 && i11 != 3) || C23913a.m97492h0() == null || !C26117w.m106852d(this.f85190q, C23913a.m97504q0())) {
            return null;
        }
        if ((C23913a.m97492h0().m97565n0() != 1 && C23913a.m97492h0().m97565n0() != 4) || this.f85187n) {
            return null;
        }
        m92587Q();
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        mediatorLiveData.postValue(Boolean.FALSE);
        return mediatorLiveData;
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a
    /* renamed from: o */
    public void mo91914o() {
        this.f84530a.overridePendingTransition(0, 0);
        super.mo91914o();
    }

    @Subscribe
    public void openRecordPage(C38135b event) {
        int i11 = this.f85186m;
        if (i11 == 1 || i11 == 2 || i11 == 3) {
            return;
        }
        m92588R(this.f85185l, this.f85191r);
    }

    @Override // com.chaoxing.record.manager.C23913a.p
    /* renamed from: w */
    public void mo29802w(byte[] data, double volume) {
        if (this.f85186m == 5) {
            C6335d.m22919d().mo22954v("base64Str:" + Arrays.toString(data));
            String strEncodeToString = Base64.encodeToString(data, 0);
            String strM92583M = m92583M(strEncodeToString, C23913a.m97492h0().m97565n0());
            C6335d.m22919d().mo22954v("base64Str:" + strEncodeToString);
            this.f84530a.runOnUiThread(new d(strM92583M));
        }
    }

    @Override // com.chaoxing.record.manager.C23913a.s
    /* renamed from: x */
    public void mo29805x(Attachment attachment) {
        C23913a.m97466G0(this.f85190q);
        this.f85188o = false;
        if (attachment != null) {
            String strM107913D = C41243d.m166798a().m107913D(attachment);
            if (this.f85186m == 2) {
                return;
            }
            attachment.setCid(UUID.randomUUID().toString());
            m91916q(strM107913D);
            if (this.f85186m == 4) {
                C8700c4.m33018k(this.f84530a).m33029q(attachment, attachment.getCid(), C10883e.f36826J);
            }
        }
    }

    public C23081c(Activity activity, WebClient webClient) {
        super(activity, webClient);
        this.f85184k = 101;
        this.f85185l = 0;
        this.f85186m = 0;
        this.f85187n = false;
        this.f85188o = false;
        this.f85190q = UUID.randomUUID().toString();
        EventBus.getDefault().register(this);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    /* renamed from: a */
    public void mo88545a(int requestCode, int resultCode, Intent data) {
        ThirdCloudData thirdCloudData;
        super.mo88545a(requestCode, resultCode, data);
        if (requestCode == this.f85184k && resultCode == -1) {
            if (data != null) {
                if (this.f85185l == 1) {
                    Bundle extras = data.getExtras();
                    if (extras != null && (thirdCloudData = (ThirdCloudData) extras.getParcelable("resultData")) != null) {
                        m92586P(thirdCloudData);
                        return;
                    }
                    return;
                }
                Attachment attachment = (Attachment) data.getParcelableExtra("attachment");
                if (attachment != null) {
                    attachment.setCid(UUID.randomUUID().toString());
                    if (this.f85186m == 4) {
                        String strM92584N = m92584N(attachment, 0);
                        if (!C26117w.m106867s(strM92584N)) {
                            m91917r("CLIENT_UPLOAD_MEDIA_DATA", strM92584N);
                        }
                        new Handler().postDelayed(new c(attachment), 1000L);
                        return;
                    }
                    m91916q(C41243d.m166798a().m107913D(attachment));
                    return;
                }
                return;
            }
            return;
        }
        if (requestCode == 41010 && Build.VERSION.SDK_INT >= 23) {
            if (Settings.canDrawOverlays(m91909j())) {
                C23913a.m97492h0().m97542Y0();
                return;
            }
            if (!C23913a.m97511v0()) {
                C23913a.m97464F0();
            }
            C6518a.m23606k(m91909j(), this.f84530a.getString(C7662R.string.alert_window_permission_denied)).m23623s();
        }
    }

    @Override // com.chaoxing.record.manager.C23913a.s
    /* renamed from: s0 */
    public void mo29794s0(long time) {
        if (C23913a.m97492h0() != null) {
            int i11 = 1;
            if (C23913a.m97492h0().m97565n0() != 1) {
                if (C23913a.m97492h0().m97565n0() == 4) {
                    i11 = 2;
                } else {
                    i11 = 0;
                }
            }
            m91916q(m92582L(i11, time / 1000));
        }
    }

    @Override // com.chaoxing.record.manager.C23913a.p
    /* renamed from: t */
    public void mo29796t(Throwable t11) {
    }

    @Override // com.chaoxing.record.manager.C23913a.s
    /* renamed from: J1 */
    public void mo29761J1() {
    }

    @Override // com.chaoxing.record.manager.C23913a.s
    /* renamed from: Z0 */
    public void mo29780Z0() {
    }

    @Override // com.chaoxing.record.manager.C23913a.s
    /* renamed from: g1 */
    public void mo29782g1() {
    }

    @Override // com.chaoxing.record.manager.C23913a.s
    /* renamed from: i1 */
    public void mo29783i1() {
    }

    @Override // com.chaoxing.record.manager.C23913a.s
    /* renamed from: n0 */
    public void mo29788n0() {
    }
}
