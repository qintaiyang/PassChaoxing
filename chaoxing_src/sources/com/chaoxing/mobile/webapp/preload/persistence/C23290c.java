package com.chaoxing.mobile.webapp.preload.persistence;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import ax.C2815a;
import com.chaoxing.libhtmleditor.p215ui.NewCommonHtmlEditorFragment;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.NoteInfo;
import com.chaoxing.mobile.note.bean.CooperateNote;
import com.chaoxing.mobile.note.bean.UserInfo;
import com.chaoxing.mobile.note.dao.C17334f;
import com.chaoxing.mobile.note.dao.C17337i;
import com.chaoxing.mobile.webapp.preload.bean.PreloadData;
import com.chaoxing.mobile.webapp.preload.persistence.p259db.PreloadCacheDatabase;
import com.chaoxing.mobile.webapp.preload.persistence.p259db.model.PreloadNote;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.p294to.TData;
import com.fanzhou.p294to.TMsg;
import ie.C33960f;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import okhttp3.HttpUrl;
import org.json.JSONException;
import org.json.JSONObject;
import p1063wv.C41243d;
import p893qp.InterfaceC39308a;
import p961t9.C40262a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.webapp.preload.persistence.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23290c {

    /* renamed from: a */
    public static volatile C23290c f85893a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.preload.persistence.c$a */
    public class a extends C2815a<TMsg<CooperateNote>> {
        public a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.preload.persistence.c$b */
    public class b extends C2815a<TData<NoteInfo>> {
        public b() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.preload.persistence.c$c */
    public class c implements ParameterizedType {

        /* renamed from: a */
        public final /* synthetic */ Type[] f85896a;

        /* renamed from: b */
        public final /* synthetic */ Class f85897b;

        @Override // java.lang.reflect.ParameterizedType
        public Type getOwnerType() {
            return null;
        }

        public c(final Type[] val$args, final Class val$raw) {
            this.f85896a = val$args;
            this.f85897b = val$raw;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type[] getActualTypeArguments() {
            return this.f85896a;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getRawType() {
            return this.f85897b;
        }
    }

    /* renamed from: k */
    public final NoteBook m93300k(Context appContext, NoteBook noteBook) {
        if (noteBook == null || noteBook.getCategory() != 6) {
            if (noteBook == null || noteBook.getCategory() != 5) {
                return null;
            }
            return noteBook;
        }
        if (TextUtils.isEmpty(noteBook.getPcid())) {
            return null;
        }
        NoteBook noteBookM67176C = C17334f.m67173u(appContext).m67176C(noteBook.getPcid());
        if (noteBookM67176C != null && noteBookM67176C.getCategory() == 5) {
            return noteBookM67176C;
        }
        if (noteBookM67176C == null || noteBookM67176C.getCategory() != 6) {
            return null;
        }
        return m93300k(appContext, noteBookM67176C);
    }

    /* renamed from: f */
    public static C23290c m93291f() {
        if (f85893a == null) {
            synchronized (C23290c.class) {
                try {
                    if (f85893a == null) {
                        f85893a = new C23290c();
                    }
                } finally {
                }
            }
        }
        return f85893a;
    }

    /* renamed from: o */
    public static ParameterizedType m93292o(final Class raw, final Type... args) {
        return new c(args, raw);
    }

    /* renamed from: e */
    public LiveData<PreloadData> m93295e(final String noteId) {
        final MutableLiveData mutableLiveData = new MutableLiveData();
        if (C33960f.m137127c(noteId)) {
            mutableLiveData.postValue(null);
            return mutableLiveData;
        }
        new Thread(new Runnable() { // from class: com.chaoxing.mobile.webapp.preload.persistence.a
            @Override // java.lang.Runnable
            public final void run() {
                C23290c.m93289a(this.f85888a, noteId, mutableLiveData);
            }
        }).start();
        return mutableLiveData;
    }

    /* renamed from: g */
    public LiveData<TData<NoteInfo>> m93296g(final String noteId) {
        final MutableLiveData mutableLiveData = new MutableLiveData();
        if (C33960f.m137127c(noteId)) {
            mutableLiveData.postValue(null);
            return mutableLiveData;
        }
        new Thread(new Runnable() { // from class: com.chaoxing.mobile.webapp.preload.persistence.b
            @Override // java.lang.Runnable
            public final void run() {
                C23290c.m93290b(noteId, mutableLiveData);
            }
        }).start();
        return mutableLiveData;
    }

    /* renamed from: j */
    public final String m93299j(NoteInfo note) {
        if (note == null || TextUtils.isEmpty(note.getCoopResource())) {
            return "";
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("result", 1);
            JSONObject jSONObject2 = new JSONObject();
            note.setIsNewNote(1);
            note.setIsRtf(1);
            String strM107913D = C41243d.m166798a().m107913D(note);
            String strM107913D2 = C41243d.m166798a().m107913D(new UserInfo(AccountManager.m97946E().m97969F().getPuid(), AccountManager.m97946E().m97969F().getName(), AccountManager.m97946E().m97969F().getPic()));
            JSONObject jSONObject3 = new JSONObject(strM107913D);
            JSONObject jSONObject4 = new JSONObject(strM107913D2);
            jSONObject3.put(NewCommonHtmlEditorFragment.f25582e2, false);
            jSONObject2.put("note", jSONObject3);
            jSONObject2.put("currentUser", jSONObject4);
            jSONObject.put("msg", jSONObject2);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        return jSONObject.toString();
    }

    /* renamed from: n */
    public final String m93303n(String data, PreloadNote preloadNote) {
        try {
            JSONObject jSONObject = new JSONObject(data);
            int iOptInt = jSONObject.optInt("result");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            if (iOptInt != 1 || jSONObjectOptJSONObject == null || jSONObjectOptJSONObject.optInt("version") != preloadNote.getVersion()) {
                return null;
            }
            JSONObject jSONObject2 = new JSONObject(preloadNote.getData());
            int iOptInt2 = jSONObject2.optInt("result");
            JSONObject jSONObjectOptJSONObject2 = jSONObject2.optJSONObject("data");
            if (iOptInt2 != 1 || jSONObjectOptJSONObject2 == null) {
                return null;
            }
            jSONObjectOptJSONObject.putOpt("content", jSONObjectOptJSONObject2.optString("content"));
            jSONObjectOptJSONObject.putOpt("rtf_content", jSONObjectOptJSONObject2.optString("rtf_content"));
            jSONObject.put("data", jSONObjectOptJSONObject);
            return jSONObject.toString();
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public static /* synthetic */ void m93289a(C23290c c23290c, String str, MutableLiveData mutableLiveData) {
        Application applicationM30979m;
        PreloadNote preloadNoteMo160021d;
        NoteBook noteBookM67176C;
        NoteBook noteBookM93300k;
        boolean z11;
        NoteBook noteBookM93300k2;
        c23290c.getClass();
        try {
            applicationM30979m = C8104e.m30969l().m30979m();
            preloadNoteMo160021d = PreloadCacheDatabase.m93305h(applicationM30979m).mo93306i().mo160021d(str);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        if (preloadNoteMo160021d != null && C33960f.m137137m(preloadNoteMo160021d.getData())) {
            PreloadData preloadData = new PreloadData();
            try {
                TMsg tMsg = (TMsg) C41243d.m166798a().m107936s(preloadNoteMo160021d.getData(), c23290c.new a().m2969g());
                if (tMsg != null && tMsg.getMsg() != null) {
                    preloadData.setNoteInfo(((CooperateNote) tMsg.getMsg()).getNote());
                    if (((CooperateNote) tMsg.getMsg()).currentUser != null && !TextUtils.equals(((CooperateNote) tMsg.getMsg()).currentUser.getPuid(), AccountManager.m97946E().m97969F().getPuid())) {
                        preloadNoteMo160021d.setData(c23290c.m93299j(((CooperateNote) tMsg.getMsg()).getNote()));
                    }
                    if (((CooperateNote) tMsg.getMsg()).getNote() != null && TextUtils.equals(((CooperateNote) tMsg.getMsg()).getNote().getCreaterPuid(), AccountManager.m97946E().m97969F().getPuid())) {
                        NoteInfo note = ((CooperateNote) tMsg.getMsg()).getNote();
                        Note noteM67335w = C17337i.m67293t(applicationM30979m).m67335w(str);
                        boolean z12 = false;
                        if (!TextUtils.isEmpty(note.getCoopResource()) && !TextUtils.equals(note.getCoopResource(), HttpUrl.PATH_SEGMENT_ENCODE_SET_URI)) {
                            z11 = false;
                        } else {
                            z11 = true;
                        }
                        if ((noteM67335w != null && (noteM67335w.getEditStatus() != 0 || z11)) || note.getVersion() <= noteM67335w.getVersion()) {
                            if (note.getVersion() == noteM67335w.getVersion() && note.getParent() != null && !TextUtils.equals(note.getParent().getCreaterPuid(), AccountManager.m97946E().m97969F().getPuid())) {
                                z12 = true;
                            } else {
                                note = null;
                            }
                            NoteInfo noteInfoConvertFromNote = NoteInfo.convertFromNote(noteM67335w);
                            if (!TextUtils.isEmpty(noteM67335w.getCoopResource())) {
                                noteInfoConvertFromNote.setCoopResource(noteM67335w.getCoopResource());
                            }
                            if (!TextUtils.isEmpty(noteInfoConvertFromNote.getNotebookCid())) {
                                if (z12 && note != null) {
                                    noteInfoConvertFromNote.setOpenedState(note.getOpenedState());
                                    noteInfoConvertFromNote.setNotebookCid(note.getNotebookCid());
                                    noteInfoConvertFromNote.setNotebookName(note.getNotebookName());
                                    noteInfoConvertFromNote.setParent(note.getParent());
                                } else {
                                    NoteBook noteBookM67176C2 = C17334f.m67173u(applicationM30979m).m67176C(noteInfoConvertFromNote.getNotebookCid());
                                    if (noteBookM67176C2 != null) {
                                        if (noteBookM67176C2.getCategory() == 6 && (noteBookM93300k2 = c23290c.m93300k(applicationM30979m, noteBookM67176C2)) != null) {
                                            noteInfoConvertFromNote.setParent(noteBookM93300k2);
                                        }
                                        noteInfoConvertFromNote.setOpenedState(noteBookM67176C2.getOpenedState());
                                        noteInfoConvertFromNote.setNotebookCid(noteBookM67176C2.getCid());
                                        noteInfoConvertFromNote.setNotebookName(noteBookM67176C2.getName());
                                    }
                                }
                            }
                            noteInfoConvertFromNote.setExtension(noteM67335w.getExtension());
                            noteInfoConvertFromNote.setCreaterId(AccountManager.m97946E().m97969F().getUid());
                            noteInfoConvertFromNote.setCreaterPuid(AccountManager.m97946E().m97969F().getPuid());
                            noteInfoConvertFromNote.setCreaterName(AccountManager.m97946E().m97969F().getName());
                            noteInfoConvertFromNote.setCreaterPic(AccountManager.m97946E().m97969F().getPic());
                            noteInfoConvertFromNote.setReadCount(1);
                            noteInfoConvertFromNote.setReadPersonCount(1);
                            noteInfoConvertFromNote.setS_readcount("1");
                            PreloadData preloadData2 = new PreloadData();
                            try {
                                String strM93299j = c23290c.m93299j(noteInfoConvertFromNote);
                                if (TextUtils.isEmpty(strM93299j)) {
                                    mutableLiveData.postValue(preloadData2);
                                    return;
                                }
                                preloadData2.setResult(strM93299j);
                                preloadData2.setNoteInfo(noteInfoConvertFromNote);
                                mutableLiveData.postValue(preloadData2);
                                return;
                            } catch (Exception unused) {
                                preloadData = preloadData2;
                                try {
                                    TData tData = (TData) C41243d.m166798a().m107936s(preloadNoteMo160021d.getData(), c23290c.new b().m2969g());
                                    if (tData != null && tData.getData() != null) {
                                        preloadData.setNoteInfo((NoteInfo) tData.getData());
                                    }
                                    preloadData.setResult(preloadNoteMo160021d.getData());
                                    mutableLiveData.postValue(preloadData);
                                    return;
                                } catch (Exception unused2) {
                                    m93291f().m93294d(str);
                                    mutableLiveData.postValue(null);
                                    return;
                                }
                            }
                        }
                    }
                }
            } catch (Exception unused3) {
            }
            preloadData.setResult(preloadNoteMo160021d.getData());
            mutableLiveData.postValue(preloadData);
            return;
        }
        Note noteM67335w2 = C17337i.m67293t(applicationM30979m).m67335w(str);
        if (noteM67335w2 != null) {
            NoteInfo noteInfoConvertFromNote2 = NoteInfo.convertFromNote(noteM67335w2);
            if (!TextUtils.isEmpty(noteM67335w2.getCoopResource())) {
                noteInfoConvertFromNote2.setCoopResource(noteM67335w2.getCoopResource());
            }
            if (!TextUtils.isEmpty(noteInfoConvertFromNote2.getNotebookCid()) && (noteBookM67176C = C17334f.m67173u(applicationM30979m).m67176C(noteInfoConvertFromNote2.getNotebookCid())) != null) {
                if (noteBookM67176C.getCategory() == 6 && (noteBookM93300k = c23290c.m93300k(applicationM30979m, noteBookM67176C)) != null) {
                    noteInfoConvertFromNote2.setParent(noteBookM93300k);
                }
                noteInfoConvertFromNote2.setOpenedState(noteBookM67176C.getOpenedState());
                noteInfoConvertFromNote2.setNotebookCid(noteBookM67176C.getCid());
                noteInfoConvertFromNote2.setNotebookName(noteBookM67176C.getName());
            }
            noteInfoConvertFromNote2.setExtension(noteM67335w2.getExtension());
            noteInfoConvertFromNote2.setCreaterId(AccountManager.m97946E().m97969F().getUid());
            noteInfoConvertFromNote2.setCreaterPuid(AccountManager.m97946E().m97969F().getPuid());
            noteInfoConvertFromNote2.setCreaterName(AccountManager.m97946E().m97969F().getName());
            noteInfoConvertFromNote2.setCreaterPic(AccountManager.m97946E().m97969F().getPic());
            noteInfoConvertFromNote2.setReadCount(1);
            noteInfoConvertFromNote2.setReadPersonCount(1);
            noteInfoConvertFromNote2.setS_readcount("1");
            String strM93299j2 = c23290c.m93299j(noteInfoConvertFromNote2);
            if (TextUtils.isEmpty(strM93299j2)) {
                mutableLiveData.postValue(null);
                return;
            }
            PreloadData preloadData3 = new PreloadData();
            preloadData3.setResult(strM93299j2);
            preloadData3.setNoteInfo(noteInfoConvertFromNote2);
            mutableLiveData.postValue(preloadData3);
            return;
        }
        mutableLiveData.postValue(null);
    }

    /* renamed from: b */
    public static /* synthetic */ void m93290b(String str, MutableLiveData mutableLiveData) {
        try {
            PreloadNote preloadNoteMo160021d = PreloadCacheDatabase.m93305h(C8104e.m30969l().m30979m()).mo93306i().mo160021d(str);
            if (preloadNoteMo160021d != null && C33960f.m137137m(preloadNoteMo160021d.getData())) {
                TData tData = (TData) C40262a.m163449b(preloadNoteMo160021d.getData(), m93292o(TData.class, NoteInfo.class));
                tData.setJson(preloadNoteMo160021d.getData());
                mutableLiveData.postValue(tData);
                return;
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        mutableLiveData.postValue(null);
    }

    /* renamed from: c */
    public void m93293c(long time) {
        try {
            PreloadCacheDatabase.m93305h(C8104e.m30969l().m30979m()).mo93306i().mo160022e(time);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    /* renamed from: d */
    public void m93294d(String noteId) {
        if (C33960f.m137137m(noteId)) {
            try {
                PreloadCacheDatabase.m93305h(C8104e.m30969l().m30979m()).mo93306i().mo160018a(noteId);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: h */
    public PreloadNote m93297h(String noteId) {
        if (C33960f.m137137m(noteId)) {
            try {
                return PreloadCacheDatabase.m93305h(C8104e.m30969l().m30979m()).mo93306i().mo160021d(noteId);
            } catch (Exception e11) {
                e11.printStackTrace();
                return null;
            }
        }
        return null;
    }

    /* renamed from: i */
    public int m93298i(String noteId) {
        if (C33960f.m137137m(noteId)) {
            try {
                return PreloadCacheDatabase.m93305h(C8104e.m30969l().m30979m()).mo93306i().mo160020c(noteId);
            } catch (Exception e11) {
                e11.printStackTrace();
                return -1;
            }
        }
        return -1;
    }

    /* renamed from: l */
    public boolean m93301l(String noteId, int old_version, String data, int new_version) {
        PreloadNote preloadNoteMo160021d;
        if (!C33960f.m137127c(noteId) && !C33960f.m137127c(data)) {
            if (new_version > old_version) {
                return m93302m(noteId, data, new_version);
            }
            if (new_version == old_version && (preloadNoteMo160021d = PreloadCacheDatabase.m93305h(C8104e.m30969l().m30979m()).mo93306i().mo160021d(noteId)) != null && preloadNoteMo160021d.getData() != null) {
                String strM93303n = m93303n(data, preloadNoteMo160021d);
                if (C33960f.m137137m(strM93303n)) {
                    m93302m(noteId, strM93303n, new_version);
                }
            }
        }
        return false;
    }

    /* renamed from: m */
    public boolean m93302m(String noteId, String data, int version) {
        if (C33960f.m137137m(noteId) && C33960f.m137137m(data)) {
            try {
                InterfaceC39308a interfaceC39308aMo93306i = PreloadCacheDatabase.m93305h(C8104e.m30969l().m30979m()).mo93306i();
                PreloadNote preloadNote = new PreloadNote();
                preloadNote.setNoteId(noteId);
                preloadNote.setData(data);
                preloadNote.setVersion(version);
                preloadNote.setCreateTime(System.currentTimeMillis());
                interfaceC39308aMo93306i.mo160019b(preloadNote);
                return true;
            } catch (Exception e11) {
                e11.printStackTrace();
                return false;
            }
        }
        return false;
    }
}
