package com.chaoxing.mobile.note.p238ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.model.AttRedPacket;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.group.ReplyResult;
import com.chaoxing.mobile.live.C16689r1;
import com.chaoxing.mobile.login.C16753a;
import com.chaoxing.mobile.note.util.C18593k;
import com.chaoxing.mobile.redpaper.RedPaperParam;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.util.C26117w;
import com.fort.andjni.JniLib;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoteReplyEditorActivity extends BaseReplyEditorActivity {

    /* renamed from: Z */
    public String f65188Z;

    /* renamed from: a0 */
    public String f65189a0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteReplyEditorActivity$a */
    public class C18120a implements C16753a.c {
        public C18120a() {
        }

        @Override // com.chaoxing.mobile.login.C16753a.c
        /* renamed from: a */
        public void mo35347a() {
            NoteReplyEditorActivity.this.m70960e7();
        }
    }

    @Override // com.chaoxing.mobile.note.p238ui.BaseReplyEditorActivity, com.chaoxing.mobile.group.p230ui.ReplyEditorActivity, com.chaoxing.mobile.app.BaseActivity2, com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        JniLib.m107279cV(NoteReplyEditorActivity.class, this, bundle, 72);
    }

    /* renamed from: c7 */
    private void m70959c7() {
        C16753a.m64942c(this, new C18120a());
    }

    @Override // com.chaoxing.mobile.note.p238ui.BaseReplyEditorActivity
    /* renamed from: W6 */
    public void mo68062W6(AttRedPacket attRedPacket, ReplyResult replyResult) {
        RedPaperParam redPaperParam = new RedPaperParam();
        redPaperParam.setSid(this.f65188Z);
        redPaperParam.setName(this.f65189a0);
        redPaperParam.setStype("7");
        redPaperParam.setSid3(replyResult.getReplyId() + "");
        redPaperParam.setName3(replyResult.getUpdateText());
        try {
            JSONArray jSONArray = new JSONArray();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("id", attRedPacket.getId());
            jSONObject.put("attachs", C41243d.m166798a().m107913D(redPaperParam));
            jSONArray.put(jSONObject);
            if (jSONArray.length() > 0) {
                String strM87284ud = C21883s.m87284ud();
                HashMap map = new HashMap();
                map.put("redpacketAttach", jSONArray.toString());
                C18593k.m73108e(this, strM87284ud, map, null);
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    @Override // com.chaoxing.mobile.note.p238ui.BaseReplyEditorActivity
    /* renamed from: q6 */
    public String mo68067q6() {
        new ArrayList();
        if (this.f62661q == null) {
            this.f62661q = UUID.randomUUID();
        }
        if (!mo59084e5()) {
            return this.f62653i != null ? C21883s.m87192ob(AccountManager.m97946E().m97969F().getPuid(), this.f65188Z, String.valueOf(this.f62653i.getUuid()), this.f62655k, this.f62661q.toString()) : C21883s.m87192ob(AccountManager.m97946E().m97969F().getPuid(), this.f65188Z, "", this.f62655k, this.f62661q.toString());
        }
        if (this.f62653i == null) {
            return C21883s.m86913Vc(AccountManager.m97946E().m97969F().getPuid(), this.f62654j.getUuid() + "", "", this.f62655k, this.f65188Z);
        }
        return C21883s.m86913Vc(AccountManager.m97946E().m97969F().getPuid(), this.f62654j.getUuid() + "", this.f62653i.getId() + "", this.f62655k, this.f65188Z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e7 */
    public void m70960e7() {
        if (C16689r1.m64771c()) {
            C16689r1.m64774f(this);
            return;
        }
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(C21883s.m87331y0(this, 2));
        webViewerParams.setUseClientTool(1);
        Intent intent = new Intent(this, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivityForResult(intent, 65512);
    }

    @Override // com.chaoxing.mobile.note.p238ui.BaseReplyEditorActivity
    /* renamed from: L6 */
    public boolean mo68059L6(Bundle params) {
        super.mo68059L6(params);
        this.f65188Z = params.getString("noteCid");
        this.f65189a0 = params.getString("noteTitle");
        this.f62663s = C10883e.f36851e;
        if (!C26117w.m106867s(this.f65188Z)) {
            this.f62662r = "note_" + this.f65188Z;
            return true;
        }
        return false;
    }

    @Override // com.chaoxing.mobile.note.p238ui.BaseReplyEditorActivity
    /* renamed from: P6 */
    public void mo68060P6() {
        m70959c7();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.mobile.group.p230ui.ReplyEditorActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // android.app.Activity
    public void onRestart() {
        NBSAppInstrumentation.activityRestartBeginIns(this);
        super.onRestart();
        NBSAppInstrumentation.activityRestartEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // com.chaoxing.mobile.app.BaseActivity2, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }

    @Override // com.chaoxing.mobile.note.p238ui.BaseReplyEditorActivity
    /* renamed from: X6 */
    public void mo68063X6(List<Attachment> attachments) {
    }
}
