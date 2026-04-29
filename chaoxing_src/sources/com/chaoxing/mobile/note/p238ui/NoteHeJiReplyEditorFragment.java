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
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.util.C26117w;
import java.util.List;
import java.util.UUID;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoteHeJiReplyEditorFragment extends BaseReplyEditorFragment {

    /* renamed from: c1 */
    public String f64791c1;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteHeJiReplyEditorFragment$a */
    public class C17999a implements C16753a.c {
        public C17999a() {
        }

        @Override // com.chaoxing.mobile.login.C16753a.c
        /* renamed from: a */
        public void mo35347a() {
            NoteHeJiReplyEditorFragment.this.m70543fb();
        }
    }

    /* renamed from: eb */
    private void m70542eb() {
        C16753a.m64942c(this.f50515F, new C17999a());
    }

    /* renamed from: gb */
    public static NoteHeJiReplyEditorFragment m70544gb(Bundle bundle) {
        NoteHeJiReplyEditorFragment noteHeJiReplyEditorFragment = new NoteHeJiReplyEditorFragment();
        if (bundle != null) {
            noteHeJiReplyEditorFragment.setArguments(bundle);
        }
        return noteHeJiReplyEditorFragment;
    }

    @Override // com.chaoxing.mobile.group.p230ui.BaseReplyEditorFragment
    /* renamed from: ia */
    public String mo56361ia() {
        if (this.f50540s == null) {
            this.f50540s = UUID.randomUUID();
        }
        if (this.f50531j == null) {
            return this.f50530i != null ? C21883s.m87207pb(AccountManager.m97946E().m97969F().getPuid(), this.f64791c1, "", String.valueOf(this.f50530i.getUuid()), this.f50540s.toString(), "notebook", "", "") : C21883s.m87207pb(AccountManager.m97946E().m97969F().getPuid(), this.f64791c1, "", "", this.f50540s.toString(), "notebook", "", "");
        }
        if (this.f50530i != null) {
            return C21883s.m86927Wc(AccountManager.m97946E().m97969F().getPuid(), this.f50531j.getUuid() + "", this.f64791c1, "notebook", "", "");
        }
        return C21883s.m86927Wc(AccountManager.m97946E().m97969F().getPuid(), this.f50531j.getUuid() + "", this.f64791c1, "notebook", "", "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: fb */
    public void m70543fb() {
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
        String string = params.getString("noteBookCid");
        this.f64791c1 = string;
        this.f50542u = C10883e.f36878r0;
        if (!C26117w.m106867s(string)) {
            this.f50541t = "notebook_" + this.f64791c1;
            return true;
        }
        return false;
    }

    @Override // com.chaoxing.mobile.group.p230ui.BaseReplyEditorFragment
    /* renamed from: Ha */
    public void mo56335Ha() {
        m70542eb();
    }

    @Override // com.chaoxing.mobile.group.p230ui.BaseReplyEditorFragment
    /* renamed from: bb */
    public void mo56354bb(List<Attachment> attachments) {
    }

    @Override // com.chaoxing.mobile.group.p230ui.BaseReplyEditorFragment
    /* renamed from: ab */
    public void mo56353ab(AttRedPacket attRedPacket, ReplyResult replyResult, List<Attachment> attachments) {
    }
}
