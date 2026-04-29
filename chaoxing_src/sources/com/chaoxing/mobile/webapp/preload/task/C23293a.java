package com.chaoxing.mobile.webapp.preload.task;

import android.text.TextUtils;
import ax.C2815a;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.course.bean.TData;
import com.chaoxing.mobile.note.NoteInfo;
import com.chaoxing.mobile.note.bean.CooperateNote;
import com.chaoxing.mobile.note.bean.UserInfo;
import com.chaoxing.mobile.webapp.preload.PreloadTask;
import com.chaoxing.mobile.webapp.preload.persistence.C23290c;
import com.chaoxing.mobile.webapp.preload.persistence.p259db.model.PreloadNote;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.p294to.TMsg;
import org.json.JSONObject;
import p1063wv.C41243d;
import p624he.C33627c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.webapp.preload.task.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23293a implements PreloadTask {

    /* renamed from: a */
    public String f85902a;

    /* renamed from: b */
    public int f85903b;

    /* renamed from: c */
    public boolean f85904c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.preload.task.a$a */
    public class a extends C2815a<TData<NoteInfo>> {
        public a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.preload.task.a$b */
    public class b extends C2815a<TMsg<CooperateNote>> {
        public b() {
        }
    }

    public C23293a(String noteId, int version) {
        this.f85902a = noteId;
        this.f85903b = version;
        this.f85904c = false;
    }

    @Override // com.chaoxing.mobile.webapp.preload.PreloadTask
    /* renamed from: a */
    public int mo93277a(PreloadTask oldTask) {
        return (!(oldTask instanceof C23293a) || this.f85903b <= ((C23293a) oldTask).f85903b) ? 0 : 1;
    }

    @Override // com.chaoxing.mobile.webapp.preload.PreloadTask
    /* renamed from: b */
    public String mo93278b() {
        return this.f85902a;
    }

    @Override // com.chaoxing.mobile.webapp.preload.PreloadTask
    /* renamed from: c */
    public PreloadTask.PreloadType mo93279c() {
        return PreloadTask.PreloadType.NOTE;
    }

    @Override // com.chaoxing.mobile.webapp.preload.PreloadTask
    public Boolean getData() {
        JSONObject jSONObjectOptJSONObject;
        if (!this.f85904c) {
            int iM93298i = C23290c.m93291f().m93298i(mo93278b());
            if (iM93298i > 0 && iM93298i >= this.f85903b) {
                return Boolean.TRUE;
            }
            try {
                String strM135959g = C33627c.m135959g(C21883s.m86722I6(C8104e.m30969l().m30979m(), this.f85902a, 0, 1, 0, 1080));
                JSONObject jSONObject = new JSONObject(strM135959g);
                if (jSONObject.optInt("result") == 1 && (jSONObjectOptJSONObject = jSONObject.optJSONObject("data")) != null) {
                    return Boolean.valueOf(C23290c.m93291f().m93302m(this.f85902a, strM135959g, jSONObjectOptJSONObject.optInt("version")));
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            return Boolean.FALSE;
        }
        if (!m93314d()) {
            return Boolean.TRUE;
        }
        try {
            TData tData = (TData) C41243d.m166798a().m107936s(C33627c.m135959g(C21883s.m87049f3(C8104e.m30969l().m30979m(), this.f85902a, 0, 1, 0, 1080, 1, 0)), new a().m2969g());
            if (tData != null && tData.getResult() == 1 && tData.getData() != null) {
                TMsg tMsg = new TMsg();
                tMsg.setResult(tData.getResult());
                tMsg.setErrorMsg(tData.getErrorMsg());
                CooperateNote cooperateNote = new CooperateNote();
                cooperateNote.setCurrentUser(new UserInfo(AccountManager.m97946E().m97969F().getPuid(), AccountManager.m97946E().m97969F().getName(), AccountManager.m97946E().m97969F().getPic()));
                cooperateNote.setNote((NoteInfo) tData.getData());
                tMsg.setMsg(cooperateNote);
                return Boolean.valueOf(C23290c.m93291f().m93302m(this.f85902a, C41243d.m166798a().m107913D(tMsg), ((NoteInfo) tData.getData()).getVersion()));
            }
        } catch (Exception e12) {
            e12.printStackTrace();
        }
        return Boolean.TRUE;
    }

    /* renamed from: d */
    public boolean m93314d() {
        PreloadNote preloadNoteM93297h = C23290c.m93291f().m93297h(mo93278b());
        if (preloadNoteM93297h != null) {
            if (!TextUtils.isEmpty(preloadNoteM93297h.getData())) {
                try {
                    TMsg tMsg = (TMsg) C41243d.m166798a().m107936s(preloadNoteM93297h.getData(), new b().m2969g());
                    if (tMsg != null && tMsg.getMsg() != null && ((CooperateNote) tMsg.getMsg()).currentUser != null && !TextUtils.equals(((CooperateNote) tMsg.getMsg()).currentUser.getPuid(), AccountManager.m97946E().m97969F().getPuid())) {
                        C23290c.m93291f().m93294d(mo93278b());
                        return true;
                    }
                } catch (Exception e11) {
                    e11.printStackTrace();
                    C23290c.m93291f().m93294d(mo93278b());
                    return true;
                }
            }
            int version = preloadNoteM93297h.getVersion();
            if (version > 0 && version >= this.f85903b) {
                return false;
            }
        }
        return true;
    }

    public C23293a(String noteId, int version, boolean isCooperateNote) {
        this.f85902a = noteId;
        this.f85903b = version;
        this.f85904c = isCooperateNote;
    }
}
