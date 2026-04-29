package com.chaoxing.mobile.librarys.common;

import android.app.Activity;
import android.app.Application;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.C6759c;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.model.AttVoice;
import com.chaoxing.mobile.clouddisk.C10365p;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.fanya.C12267f;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.note.dao.C17335g;
import com.chaoxing.mobile.note.p238ui.CreateNoteActivity;
import com.chaoxing.record.manager.C23913a;
import com.chaoxing.record.manager.C23916d;
import com.chaoxing.webkit.WebLink;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import cu.C32300a;
import ng.C37952a;
import org.json.JSONObject;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p990uj.InterfaceC40519b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.librarys.common.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C16363c implements InterfaceC40519b {

    /* renamed from: b */
    public boolean f58428b = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.librarys.common.c$a */
    public class a implements InterfaceC40498c<Object> {

        /* renamed from: a */
        public final /* synthetic */ String f58429a;

        public a(final String val$noteCid) {
            this.f58429a = val$noteCid;
        }

        @Override // p985ud.InterfaceC40498c
        public Object doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Note noteM67270u = C17335g.m67238p(C6759c.m24570a()).m67270u(this.f58429a);
            if (noteM67270u != null) {
                noteM67270u.setIsNormalSave(0);
                C17335g.m67238p(C6759c.m24570a()).m67243F(noteM67270u);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.librarys.common.c$b */
    public class b implements DialogInterface.OnDismissListener {
        public b() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialog) {
            C16363c.this.f58428b = false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.librarys.common.c$c */
    public class c implements DialogInterface.OnClickListener {
        public c() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            if (dialog != null) {
                dialog.dismiss();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.librarys.common.c$d */
    public class d implements DialogInterface.OnClickListener {
        public d() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            if (dialog != null) {
                dialog.dismiss();
                if (C23913a.m97492h0() != null) {
                    C23913a.m97492h0().m97521E0();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.librarys.common.c$e */
    public class e implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Activity f58434a;

        public e(final Activity val$context) {
            this.f58434a = val$context;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
            C23913a.m97464F0();
            C12267f.m47335l().m47338A(this.f58434a, C23916d.m97581f().m97585h());
            C12267f.m47335l().m47341D("");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.librarys.common.c$f */
    public class f implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Activity f58436a;

        /* renamed from: b */
        public final /* synthetic */ AttVoice f58437b;

        public f(final Activity val$context, final AttVoice val$att_voice) {
            this.f58436a = val$context;
            this.f58437b = val$att_voice;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            C23913a.m97464F0();
            C16363c.this.m63197f(this.f58436a, this.f58437b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.librarys.common.c$g */
    public class g implements C10365p.a {

        /* renamed from: a */
        public final /* synthetic */ Activity f58439a;

        /* renamed from: b */
        public final /* synthetic */ AttVoice f58440b;

        public g(final Activity val$context, final AttVoice val$att_voice) {
            this.f58439a = val$context;
            this.f58440b = val$att_voice;
        }

        @Override // com.chaoxing.mobile.clouddisk.C10365p.a
        /* renamed from: a */
        public void mo34946a(CloudDiskFile1 chooseFolder, CloudDiskFile1 rootFolder) {
            C23916d.m97581f().m97589l(chooseFolder);
            C16363c.this.m63198g(this.f58439a, this.f58440b);
        }

        @Override // com.chaoxing.mobile.clouddisk.C10365p.a
        public void onCancel() {
            C12267f.m47335l().m47338A(this.f58439a, C23916d.m97581f().m97585h());
            C12267f.m47335l().m47341D("");
        }
    }

    /* renamed from: f */
    public final void m63197f(Activity context, AttVoice att_voice) {
        C10365p.m39542b(context, 119, new g(context, att_voice));
    }

    /* renamed from: h */
    public final String m63200h() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", 3);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("logType", 2);
            jSONObject.put("data", jSONObject2);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        return jSONObject.toString();
    }

    /* renamed from: i */
    public final String m63201i() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", 3);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("logType", 1);
            jSONObject2.put("audioName", C23913a.m97492h0().m97555g0());
            jSONObject.put("data", jSONObject2.toString());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        return jSONObject.toString();
    }

    /* renamed from: j */
    public final String m63203j(Attachment attachment) {
        JSONObject jSONObject = new JSONObject();
        try {
            AttVoice att_voice = attachment.getAtt_voice();
            jSONObject.put("type", 3);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("logType", 0);
            jSONObject2.put("fileType", 1);
            jSONObject2.put("objectId", att_voice.getObjectId2());
            jSONObject.put("data", jSONObject2.toString());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        return jSONObject.toString();
    }

    /* renamed from: k */
    public final void m63204k(Activity context) {
        if (this.f58428b) {
            return;
        }
        try {
            CustomerDialog customerDialog = new CustomerDialog(context);
            customerDialog.m24883z(C8207R.string.vl_finish_voice_stream);
            customerDialog.setCancelable(false);
            customerDialog.setOnDismissListener(new b());
            customerDialog.m24862G(C8207R.string.comment_cancle, new c());
            customerDialog.m24867L(C8207R.string.suke_exit, new d());
            customerDialog.show();
            this.f58428b = true;
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: l */
    public final void m63205l(Activity context, AttVoice att_voice) {
        CustomerDialog customerDialog = new CustomerDialog(context);
        customerDialog.m24883z(C8207R.string.vl_save_suke_to_cloud);
        customerDialog.setCancelable(false);
        customerDialog.m24862G(C8207R.string.cancel, new e(context));
        customerDialog.m24867L(C8207R.string.commen_Save, new f(context, att_voice));
        customerDialog.show();
    }

    @Override // p990uj.InterfaceC40519b
    /* renamed from: B */
    public void mo63188B() {
        if (C23913a.m97492h0() != null) {
            C23913a.m97492h0().m97539X();
        }
    }

    @Override // p990uj.InterfaceC40519b
    /* renamed from: I0 */
    public void mo63190I0() {
        C23913a.m97464F0();
    }

    @Override // p990uj.InterfaceC40519b
    /* renamed from: Z */
    public void mo63192Z() throws InterruptedException {
        Activity activityM30980n = C8104e.m30969l().m30980n();
        if (activityM30980n != null) {
            C12267f.m47335l().m47340C(activityM30980n, m63200h());
        }
    }

    @Override // p990uj.InterfaceC40519b
    /* renamed from: a */
    public void mo63194a(Bundle bundle) {
        Activity activityM30980n = C8104e.m30969l().m30980n();
        if (activityM30980n != null) {
            Intent intent = new Intent(activityM30980n, (Class<?>) CreateNoteActivity.class);
            if (bundle != null) {
                intent.putExtras(bundle);
            }
            intent.addFlags(131072);
            activityM30980n.startActivity(intent);
            return;
        }
        Application applicationM30979m = C8104e.m30969l().m30979m();
        if (applicationM30979m != null) {
            Intent intent2 = new Intent(applicationM30979m, (Class<?>) CreateNoteActivity.class);
            if (bundle != null) {
                intent2.putExtras(bundle);
            }
            intent2.addFlags(131072);
            intent2.addFlags(268435456);
            applicationM30979m.startActivity(intent2);
        }
    }

    @Override // p990uj.InterfaceC40519b
    /* renamed from: b */
    public void mo63195b(String uniqueId, String funConfig) throws InterruptedException {
        Activity activityM30980n = C8104e.m30969l().m30980n();
        if (activityM30980n != null) {
            C12267f.m47335l().m47341D(uniqueId);
            C12267f.m47335l().m47340C(activityM30980n, C12267f.m47336o(funConfig));
            C12267f.m47335l().m47340C(activityM30980n, m63201i());
        }
    }

    @Override // p990uj.InterfaceC40519b
    /* renamed from: c */
    public void mo63196c(String noteCid) {
        C40496a.m164886b().mo31222a(new a(noteCid)).execute();
    }

    /* renamed from: g */
    public final void m63198g(Activity activity, AttVoice att_voice) {
        if (C23916d.m97581f().m97586i() != null && activity != null) {
            C12267f.m47335l().m47344G(activity, C23916d.m97581f().m97585h(), C23916d.m97581f().m97586i(), att_voice);
        }
    }

    @Override // p990uj.InterfaceC40519b
    /* renamed from: n0 */
    public void mo63206n0() {
        Activity activityM30980n = C8104e.m30969l().m30980n();
        if (activityM30980n != null) {
            if (C37952a.m156319a().m156324f(activityM30980n)) {
                m63204k(activityM30980n);
            } else {
                C32300a.m131644a().m131646b().mo4595a(activityM30980n, new WebLink().setUrl(C37952a.m156319a().m156321c(activityM30980n)));
            }
        }
    }

    @Override // p990uj.InterfaceC40519b
    /* renamed from: x */
    public void mo63209x(Attachment attachment) {
        Activity activityM30980n = C8104e.m30969l().m30980n();
        if (activityM30980n != null) {
            if (attachment.getAtt_voice() != null) {
                m63205l(activityM30980n, attachment.getAtt_voice());
            } else {
                C6518a.m23606k(activityM30980n, "录音附件为空").m23623s();
            }
        }
    }

    @Override // p990uj.InterfaceC40519b
    /* renamed from: s0 */
    public void mo63207s0(long time) {
    }

    @Override // p990uj.InterfaceC40519b
    /* renamed from: C */
    public void mo63189C() {
    }

    @Override // p990uj.InterfaceC40519b
    /* renamed from: J1 */
    public void mo63191J1() {
    }

    @Override // p990uj.InterfaceC40519b
    /* renamed from: Z0 */
    public void mo63193Z0() {
    }

    @Override // p990uj.InterfaceC40519b
    /* renamed from: g1 */
    public void mo63199g1() {
    }

    @Override // p990uj.InterfaceC40519b
    /* renamed from: i1 */
    public void mo63202i1() {
    }

    @Override // p990uj.InterfaceC40519b
    /* renamed from: v */
    public void mo63208v() {
    }
}
