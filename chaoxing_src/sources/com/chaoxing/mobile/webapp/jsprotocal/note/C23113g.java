package com.chaoxing.mobile.webapp.jsprotocal.note;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.lifecycle.LifecycleOwner;
import ax.C2815a;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.data.DataHolder;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.C8280a;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.common.SelectPersonFragment;
import com.chaoxing.mobile.editor.bean.EditorData;
import com.chaoxing.mobile.note.NoteImage;
import com.chaoxing.mobile.note.NoteInfo;
import com.chaoxing.mobile.note.p238ui.NoteBookSelectorActivity;
import com.chaoxing.mobile.util.C22765e0;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import com.google.gson.JsonSyntaxException;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.UUID;
import ne.C37914j;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p1063wv.C41243d;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_SAVE_OTHERRESOURCE_NOTE")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.note.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23113g extends AbstractC22898a {

    /* renamed from: k */
    public static final int f85277k = 65289;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.note.g$a */
    public class a implements InterfaceC40499d<NoteInfo> {
        public a() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(NoteInfo note) {
            if (note != null) {
                C23113g.this.m92638I(note, C37914j.m156009a(note.getTransInfo()));
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.note.g$b */
    public class b implements InterfaceC40498c<NoteInfo> {

        /* renamed from: a */
        public final /* synthetic */ String f85279a;

        public b(final String val$value) {
            this.f85279a = val$value;
        }

        /* renamed from: a */
        public NoteInfo m92641a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NoteInfo noteInfoM92639J = C23113g.this.m92639J(this.f85279a);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return noteInfoM92639J;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ NoteInfo doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NoteInfo noteInfoM92641a = m92641a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return noteInfoM92641a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.note.g$c */
    public class c extends C2815a<ArrayList<NoteImage>> {
        public c() {
        }
    }

    /* renamed from: J */
    public final NoteInfo m92639J(String value) {
        try {
            JSONObject jSONObject = new JSONObject(value);
            String strOptString = jSONObject.optString("title");
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("attachment");
            ArrayList<Attachment> arrayListM156011c = (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) ? null : C37914j.m156011c(jSONArrayOptJSONArray.toString());
            String strOptString2 = jSONObject.optString("content");
            String strOptString3 = jSONObject.optString("rtf_content");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("transInfo");
            Attachment attachmentM156010b = jSONObjectOptJSONObject != null ? C37914j.m156010b(jSONObjectOptJSONObject) : null;
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("imgs");
            ArrayList<NoteImage> arrayList = (jSONArrayOptJSONArray2 == null || jSONArrayOptJSONArray2.length() <= 0) ? null : (ArrayList) C41243d.m166798a().m107936s(jSONArrayOptJSONArray2.toString(), new c().m2969g());
            NoteInfo noteInfo = new NoteInfo();
            noteInfo.setCid(UUID.randomUUID().toString());
            noteInfo.setIsRtf(1);
            noteInfo.setTitle(strOptString);
            noteInfo.setContent(strOptString2);
            if (attachmentM156010b != null) {
                noteInfo.setTransInfo(C41243d.m166798a().m107913D(attachmentM156010b));
            }
            noteInfo.setAttachment(arrayListM156011c);
            noteInfo.setImgs(arrayList);
            noteInfo.setCreateTime(System.currentTimeMillis());
            noteInfo.setEditStatus(3);
            if (arrayListM156011c != null && !arrayListM156011c.isEmpty()) {
                JSONArray jSONArray = new JSONArray();
                Iterator<Attachment> it = arrayListM156011c.iterator();
                while (it.hasNext()) {
                    String strM31747b = C8280a.m31747b(it.next());
                    if (!TextUtils.isEmpty(strM31747b)) {
                        jSONArray.put(strM31747b);
                    }
                }
                if (jSONArray.length() > 0) {
                    noteInfo.setAttachTitles(jSONArray.toString());
                }
            }
            EditorData editorData = new EditorData();
            editorData.setId(noteInfo.getCid());
            editorData.setTitle(strOptString);
            editorData.setAttachmentList(arrayListM156011c);
            editorData.setContent(strOptString3);
            editorData.setNoteContent(strOptString2);
            noteInfo.setEditorData(editorData);
            noteInfo.setCreaterId(AccountManager.m97946E().m97969F().getUid());
            noteInfo.setCreaterName(AccountManager.m97946E().m97969F().getName());
            noteInfo.setCreaterPuid(AccountManager.m97946E().m97969F().getPuid());
            return noteInfo;
        } catch (JsonSyntaxException e11) {
            e11.printStackTrace();
            return null;
        } catch (JSONException e12) {
            e12.printStackTrace();
            return null;
        }
    }

    /* renamed from: I */
    public final void m92638I(NoteInfo note, Attachment transInfo) {
        if (note == null) {
            return;
        }
        Intent intent = new Intent(this.f84530a, (Class<?>) NoteBookSelectorActivity.class);
        Bundle bundle = new Bundle();
        bundle.putBoolean("isSave", true);
        bundle.putString(SelectPersonFragment.f36769E, DataHolder.m31235r((LifecycleOwner) this.f84530a, NoteInfo.class).m31239k((NoteInfo) C22765e0.m91329a(note)).m31238j(true).m31237g());
        bundle.putParcelable("attachment", transInfo);
        bundle.putInt(C10883e.f36843a, C10883e.f36851e);
        intent.putExtra("args", bundle);
        m91904D(intent, 65289);
    }

    public C23113g(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    /* renamed from: a */
    public void mo88545a(int requestCode, int resultCode, Intent data) {
        super.mo88545a(requestCode, resultCode, data);
        if (requestCode == 65289 && resultCode == -1) {
            C6518a.m23606k(this.f84530a, "保存成功").m23623s();
        }
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        if (C26117w.m106867s(value)) {
            return;
        }
        C40496a.m164886b().mo31222a(new b(value)).mo31205b(new a());
    }
}
