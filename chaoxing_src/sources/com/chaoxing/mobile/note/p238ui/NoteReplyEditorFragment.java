package com.chaoxing.mobile.note.p238ui;

import android.content.Intent;
import android.os.Bundle;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.model.AttRedPacket;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.group.ReplyResult;
import com.chaoxing.mobile.group.p230ui.BaseReplyEditorFragment;
import com.chaoxing.mobile.live.C16689r1;
import com.chaoxing.mobile.login.C16753a;
import com.chaoxing.mobile.note.util.C18593k;
import com.chaoxing.mobile.redpaper.RedPaperParam;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.util.C26117w;
import java.util.HashMap;
import java.util.List;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoteReplyEditorFragment extends BaseReplyEditorFragment {

    /* renamed from: c1 */
    public String f65191c1;

    /* renamed from: d1 */
    public String f65192d1;

    /* renamed from: e1 */
    public boolean f65193e1;

    /* renamed from: f1 */
    public boolean f65194f1;

    /* renamed from: g1 */
    public String f65195g1;

    /* renamed from: h1 */
    public String f65196h1 = "";

    /* renamed from: i1 */
    public String f65197i1;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteReplyEditorFragment$a */
    public class C18121a implements C16753a.c {
        public C18121a() {
        }

        @Override // com.chaoxing.mobile.login.C16753a.c
        /* renamed from: a */
        public void mo35347a() {
            NoteReplyEditorFragment.this.m70963fb();
        }
    }

    /* renamed from: eb */
    private void m70962eb() {
        C16753a.m64942c(this.f50515F, new C18121a());
    }

    /* renamed from: gb */
    public static NoteReplyEditorFragment m70964gb(Bundle bundle) {
        NoteReplyEditorFragment noteReplyEditorFragment = new NoteReplyEditorFragment();
        if (bundle != null) {
            noteReplyEditorFragment.setArguments(bundle);
        }
        return noteReplyEditorFragment;
    }

    @Override // com.chaoxing.mobile.group.p230ui.BaseReplyEditorFragment
    /* renamed from: ab */
    public void mo56353ab(AttRedPacket attRedPacket, ReplyResult replyResult, List<Attachment> attachments) {
        RedPaperParam redPaperParam = new RedPaperParam();
        redPaperParam.setSid(this.f65191c1);
        redPaperParam.setName(this.f65192d1);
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
                C18593k.m73108e(this.f26984e, strM87284ud, map, null);
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    @Override // com.chaoxing.mobile.group.p230ui.BaseReplyEditorFragment
    /* renamed from: ia */
    public String mo56361ia() {
        if (this.f50540s == null) {
            this.f50540s = UUID.randomUUID();
        }
        if (!this.f65193e1) {
            if (this.f50531j == null) {
                return this.f50530i != null ? C21883s.m87192ob(AccountManager.m97946E().m97969F().getPuid(), this.f65191c1, String.valueOf(this.f50530i.getUuid()), this.f50534m, this.f50540s.toString()) : C21883s.m87192ob(AccountManager.m97946E().m97969F().getPuid(), this.f65191c1, "", this.f50534m, this.f50540s.toString());
            }
            if (this.f50530i == null) {
                return C21883s.m86913Vc(AccountManager.m97946E().m97969F().getPuid(), this.f50531j.getUuid() + "", "", this.f50534m, this.f65191c1);
            }
            return C21883s.m86913Vc(AccountManager.m97946E().m97969F().getPuid(), this.f50531j.getUuid() + "", this.f50530i.getId() + "", this.f50534m, this.f65191c1);
        }
        if (this.f65194f1) {
            if (this.f50532k == null) {
                if (this.f50533l != null) {
                    return C21883s.m87207pb(AccountManager.m97946E().m97969F().getPuid(), this.f65191c1, C26117w.m106867s(this.f65195g1) ? "" : this.f65195g1, String.valueOf(this.f50533l.getUuid()), this.f50540s.toString(), "notepart", this.f65196h1, this.f65197i1);
                }
                return C21883s.m87207pb(AccountManager.m97946E().m97969F().getPuid(), this.f65191c1, C26117w.m106867s(this.f65195g1) ? "" : this.f65195g1, "", this.f50540s.toString(), "notepart", this.f65196h1, this.f65197i1);
            }
            if (this.f50533l != null) {
                return C21883s.m86927Wc(AccountManager.m97946E().m97969F().getPuid(), this.f50532k.getUuid() + "", this.f65191c1, "notepart", this.f65196h1, this.f65197i1);
            }
            return C21883s.m86927Wc(AccountManager.m97946E().m97969F().getPuid(), this.f50532k.getUuid() + "", this.f65191c1, "notepart", this.f65196h1, this.f65197i1);
        }
        if (this.f50531j == null) {
            if (this.f50530i != null) {
                return C21883s.m87207pb(AccountManager.m97946E().m97969F().getPuid(), this.f65191c1, C26117w.m106867s(this.f65195g1) ? "" : this.f65195g1, String.valueOf(this.f50530i.getUuid()), this.f50540s.toString(), "coopnote", this.f65196h1, this.f65197i1);
            }
            return C21883s.m87207pb(AccountManager.m97946E().m97969F().getPuid(), this.f65191c1, C26117w.m106867s(this.f65195g1) ? "" : this.f65195g1, "", this.f50540s.toString(), "coopnote", this.f65196h1, this.f65197i1);
        }
        if (this.f50530i != null) {
            return C21883s.m86927Wc(AccountManager.m97946E().m97969F().getPuid(), this.f50531j.getUuid() + "", this.f65191c1, "coopnote", this.f65196h1, this.f65197i1);
        }
        return C21883s.m86927Wc(AccountManager.m97946E().m97969F().getPuid(), this.f50531j.getUuid() + "", this.f65191c1, "coopnote", this.f65196h1, this.f65197i1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: fb */
    public void m70963fb() {
        if (C16689r1.m64771c()) {
            C16689r1.m64774f(this.f50515F);
            return;
        }
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(C21883s.m87331y0(this.f50515F, 2));
        webViewerParams.setUseClientTool(1);
        Intent intent = new Intent(this.f50515F, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivityForResult(intent, 65512);
    }

    @Override // com.chaoxing.mobile.group.p230ui.BaseReplyEditorFragment
    /* renamed from: Ca */
    public boolean mo56331Ca(Bundle params) {
        super.mo56331Ca(params);
        this.f65191c1 = params.getString("noteCid");
        this.f65192d1 = params.getString("noteTitle");
        this.f65193e1 = params.getBoolean("isCooperate");
        this.f65194f1 = params.getBoolean("isPartComment");
        this.f65196h1 = params.getString("posInfo", "");
        this.f65195g1 = params.getString("sid2");
        this.f65197i1 = params.getString("notePartContent");
        this.f50542u = C10883e.f36851e;
        if (!C26117w.m106867s(this.f65191c1)) {
            if (this.f65194f1) {
                this.f50541t = "note_partcomment_" + this.f65191c1;
                return true;
            }
            this.f50541t = "note_" + this.f65191c1;
            return true;
        }
        return false;
    }

    @Override // com.chaoxing.mobile.group.p230ui.BaseReplyEditorFragment
    /* renamed from: Ha */
    public void mo56335Ha() {
        m70962eb();
    }

    @Override // com.chaoxing.mobile.group.p230ui.BaseReplyEditorFragment
    /* renamed from: bb */
    public void mo56354bb(List<Attachment> attachments) {
    }
}
