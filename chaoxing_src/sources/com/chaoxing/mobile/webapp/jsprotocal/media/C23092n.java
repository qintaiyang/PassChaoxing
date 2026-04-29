package com.chaoxing.mobile.webapp.jsprotocal.media;

import android.app.Activity;
import android.content.Intent;
import android.os.AsyncTask;
import com.alibaba.android.arouter.utils.C3734b;
import com.chaoxing.mobile.exam.collect.C12178b;
import com.chaoxing.mobile.graphicwork.RecorderActivity;
import com.chaoxing.mobile.graphicwork.UploadRecorderInfo;
import com.chaoxing.mobile.util.C22784o;
import com.chaoxing.mobile.webapp.C23365x;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.File;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_VOICE_RECORD")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.media.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23092n extends AbstractC22898a {

    /* renamed from: k */
    public int f85220k;

    /* renamed from: l */
    public UploadRecorderInfo f85221l;

    /* renamed from: m */
    public Activity f85222m;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.media.n$a */
    public class a extends AsyncTask<Void, String, String> {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ UploadRecorderInfo val$audioFile;

        @Override // android.os.AsyncTask
        public /* bridge */ /* synthetic */ String doInBackground(Void[] params) {
            NBSRunnableInstrumentation.preRunMethod(this);
            String strDoInBackground2 = doInBackground2(params);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return strDoInBackground2;
        }

        public a(final UploadRecorderInfo val$audioFile) {
            this.val$audioFile = val$audioFile;
        }

        /* renamed from: doInBackground, reason: avoid collision after fix types in other method */
        public String doInBackground2(Void... params) {
            NBSRunnableInstrumentation.preRunMethod(this);
            JSONObject jSONObject = new JSONObject();
            try {
                File file = new File(this.val$audioFile.getAudioPath());
                String name = file.getName();
                jSONObject.put("type", name.substring(name.lastIndexOf(C3734b.f7400h) + 1));
                jSONObject.put("name", name);
                jSONObject.put("data", C22784o.m91410j(this.val$audioFile.getAudioPath()));
                jSONObject.put("time", String.valueOf(this.val$audioFile.getAudioLegth()));
                jSONObject.put("size", String.valueOf(file.length()));
                publishProgress(jSONObject.toString());
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return "";
        }

        @Override // android.os.AsyncTask
        public void onProgressUpdate(String... values) {
            C23092n c23092n = C23092n.this;
            c23092n.m91917r(c23092n.f84532c, values[0]);
        }
    }

    /* renamed from: I */
    public final void m92615I(final UploadRecorderInfo audioFile) {
        new a(audioFile).execute(new Void[0]);
    }

    public C23092n(Activity activity, WebClient webClient) {
        super(activity, webClient);
        this.f85220k = 100;
        this.f85222m = activity;
    }

    /* renamed from: H */
    private void m92614H() {
        C12178b.m46969d().m46970a(C23365x.m93659c().m93663e(m91910k()), "audio_recorder");
        m91910k().startActivityForResult(new Intent(this.f85222m, (Class<?>) RecorderActivity.class), this.f85220k);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    /* renamed from: a */
    public void mo88545a(int requestCode, int resultCode, Intent data) {
        super.mo88545a(requestCode, resultCode, data);
        if (requestCode == this.f85220k && resultCode == -1) {
            this.f85221l = new UploadRecorderInfo();
            if (data != null) {
                UploadRecorderInfo uploadRecorderInfo = (UploadRecorderInfo) data.getBundleExtra("args").get("recorder");
                this.f85221l = uploadRecorderInfo;
                m92615I(uploadRecorderInfo);
            }
        }
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        m92614H();
    }
}
