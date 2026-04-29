package com.chaoxing.mobile.webapp.jsprotocal.note;

import android.app.Activity;
import android.content.Intent;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.editor.bean.EditorData;
import com.chaoxing.mobile.fanya.ClassPPT;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.note.p238ui.CreateNoteActivity;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import ie.C33960f;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_WRITE_TEACH_PLAN")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.note.z */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23132z extends AbstractC22898a {

    /* renamed from: r */
    public static final int f85329r = 1005;

    /* renamed from: k */
    public String f85330k;

    /* renamed from: l */
    public String f85331l;

    /* renamed from: m */
    public String f85332m;

    /* renamed from: n */
    public String f85333n;

    /* renamed from: o */
    public String f85334o;

    /* renamed from: p */
    public String f85335p;

    /* renamed from: q */
    public ClassPPT f85336q;

    /* renamed from: G */
    public void m92674G(int[] tools, int funTag) {
        Intent intent = new Intent(this.f84530a, (Class<?>) CreateNoteActivity.class);
        intent.putExtra("showNoteDetail", false);
        intent.putExtra("canChangeFolder", false);
        intent.putExtra("isSaveDraft", false);
        intent.putExtra("isShowSaveDraftPmt", false);
        intent.putExtra("isReadNoteDraft", false);
        intent.putExtra("needReturnData", false);
        intent.putExtra("useNewEditor", true);
        intent.putExtra("courseId", this.f85330k);
        intent.putExtra("classId", this.f85331l);
        intent.putExtra("editorName", this.f85332m);
        if (funTag == 3) {
            intent.putExtra(C10883e.f36843a, C10883e.f36860i0);
            intent.putExtra("folder", this.f85336q);
        } else {
            intent.putExtra(C10883e.f36843a, C10883e.f36856g0);
        }
        if (tools != null) {
            intent.putExtra("list_tools", tools);
        }
        if (!C26117w.m106867s(this.f85335p)) {
            Note note = new Note();
            note.setTitle(this.f85333n);
            note.setCid(this.f85335p);
            EditorData editorData = new EditorData();
            editorData.setId(this.f85335p);
            editorData.setContent(this.f85334o);
            editorData.setTitle(this.f85333n);
            note.setEditorData(editorData);
            note.setIsRtf(1);
            intent.putExtra("note", note);
        }
        m91910k().startActivityForResult(intent, 1005);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    /* renamed from: a */
    public void mo88545a(int requestCode, int resultCode, Intent data) {
        if (requestCode == 1005 && resultCode == -1 && data != null) {
            String stringExtra = data.getStringExtra("data");
            if (C26117w.m106867s(stringExtra)) {
                return;
            }
            m91916q(stringExtra);
        }
    }

    public C23132z(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) throws NumberFormatException {
        if (C26117w.m106865q(value)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(value);
            this.f85330k = jSONObject.optString("courseId");
            this.f85331l = jSONObject.optString("classId");
            this.f85332m = jSONObject.optString("editorName");
            this.f85333n = jSONObject.optString("title");
            this.f85334o = jSONObject.optString("content");
            this.f85335p = jSONObject.optString("uuid");
            int iOptInt = jSONObject.optInt("fromType", 0);
            String strOptString = jSONObject.optString("parentFolderId");
            if (!C33960f.m137129e(strOptString)) {
                long j11 = Long.parseLong(strOptString);
                ClassPPT classPPT = new ClassPPT();
                this.f85336q = classPPT;
                classPPT.setAid(j11);
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("tools");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                int[] iArr = new int[jSONArrayOptJSONArray.length()];
                for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
                    iArr[i11] = jSONArrayOptJSONArray.optInt(i11);
                }
                m92674G(iArr, iOptInt);
                return;
            }
            m92674G(null, iOptInt);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }
}
