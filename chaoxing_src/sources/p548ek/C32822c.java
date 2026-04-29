package p548ek;

import android.content.Context;
import android.text.TextUtils;
import androidx.lifecycle.MediatorLiveData;
import bw.C3030c;
import com.chaoxing.libhtmleditor.manager.C7684a;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.editor.bean.EditorData;
import com.chaoxing.mobile.group.dao.C14138b0;
import com.chaoxing.mobile.note.ContentItems;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.note.NoteImage;
import com.chaoxing.mobile.note.dao.C17337i;
import com.chaoxing.mobile.note.dao.C17346r;
import com.chaoxing.mobile.note.util.C18593k;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.p294to.TData;
import com.fanzhou.util.C26115u;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;
import p1063wv.C41243d;
import p624he.C33627c;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;
import tg.C40302u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ek.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C32822c {

    /* renamed from: a */
    public static C32822c f126506a = new C32822c();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ek.c$a */
    public class a implements InterfaceC40499d<TData<String>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f126507a;

        public a(final MediatorLiveData val$liveData) {
            this.f126507a = val$liveData;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(TData<String> data) {
            MediatorLiveData mediatorLiveData = this.f126507a;
            if (mediatorLiveData != null) {
                mediatorLiveData.postValue(data);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            MediatorLiveData mediatorLiveData = this.f126507a;
            if (mediatorLiveData != null) {
                mediatorLiveData.postValue(new TData());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: ek.c$b */
    public class b implements InterfaceC40498c<TData<String>> {

        /* renamed from: a */
        public final /* synthetic */ Note f126509a;

        /* renamed from: b */
        public final /* synthetic */ Context f126510b;

        /* JADX WARN: Removed duplicated region for block: B:113:0x03fe  */
        /* JADX WARN: Removed duplicated region for block: B:114:0x0402  */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public TData<String> m133539a() {
            boolean z11;
            boolean z12;
            String strM135960h;
            NBSRunnableInstrumentation.preRunMethod(this);
            String cid = this.f126509a.getCid();
            if (this.f126509a.getEditorData() != null && this.f126509a.getEditStatus() != 4 && !TextUtils.isEmpty(this.f126509a.getEditorData().getContent())) {
                String strM29099m = C7684a.m29093o(this.f126510b).m29099m(this.f126509a.getEditorData().getContent());
                if (!TextUtils.isEmpty(strM29099m)) {
                    this.f126509a.getEditorData().setContent(strM29099m);
                }
            }
            if (this.f126509a.getEditorData() != null) {
                this.f126509a.setPicture_uploaded(1);
            }
            String puid = AccountManager.m97946E().m97969F().getPuid();
            String notebookCid = this.f126509a.getNotebookCid();
            String title = this.f126509a.getTitle();
            String content = this.f126509a.getContent();
            int top2 = this.f126509a.getTop();
            ContentItems contentItems = new ContentItems(this.f126510b);
            contentItems.setContentText(this.f126509a.getContent());
            ArrayList<NoteImage> noteImages = contentItems.getNoteImages();
            String strM86995b9 = C21883s.m86995b9(cid);
            HashMap map = new HashMap();
            Note noteM67335w = C17337i.m67293t(this.f126510b).m67335w(this.f126509a.getCid());
            if (noteM67335w != null && noteM67335w.getEditStatus() == 4) {
                this.f126509a.setNotebookCid(noteM67335w.getNotebookCid());
                this.f126509a.setTop(noteM67335w.getTop());
                this.f126509a.setSort(noteM67335w.getSort());
            }
            if (!C26115u.m106829l(puid)) {
                map.put("puid", puid);
            }
            map.put("version", this.f126509a.getVersion() + "");
            if (C26115u.m106829l(notebookCid)) {
                map.put("notebookCid", "0");
            } else {
                map.put("notebookCid", notebookCid);
            }
            if (C26115u.m106829l(title)) {
                map.put("title", "");
            } else {
                map.put("title", title);
            }
            if (C26115u.m106829l(content)) {
                map.put("content", "");
            } else {
                map.put("content", content);
            }
            EditorData editorData = this.f126509a.getEditorData();
            if (editorData != null) {
                if (TextUtils.isEmpty(editorData.getDescribe())) {
                    map.put(C14138b0.f48538t, "");
                } else {
                    map.put(C14138b0.f48538t, editorData.getDescribe());
                }
                if (TextUtils.isEmpty(editorData.getContent())) {
                    map.put("rtf_content", "");
                } else {
                    map.put("rtf_content", editorData.getContent());
                }
            }
            if (this.f126509a.getAttachments() != null) {
                map.put("attachment", this.f126509a.getAttachments());
            } else {
                map.put("attachment", "");
            }
            map.put("top", top2 + "");
            map.put("category", this.f126509a.getCategory() + "");
            map.put("sort", this.f126509a.getSort() + "");
            map.put("isRtf", this.f126509a.getIsRtf() + "");
            if (this.f126509a.getEditStatus() == 4) {
                map.put("action", "2");
            } else {
                map.put("action", this.f126509a.getAction() + "");
            }
            map.put("resourcesType", this.f126509a.getResourcesType() + "");
            map.put("resourcesId", this.f126509a.getResourcesId());
            if (this.f126509a.getCategory() != 2) {
                map.put("extension", this.f126509a.getExtension());
            }
            map.put("transInfo", this.f126509a.getTransInfo());
            if (C26115u.m106829l(this.f126509a.getTag())) {
                map.put("tag", "");
            } else {
                map.put("tag", this.f126509a.getTag());
            }
            if (C26115u.m106829l(this.f126509a.getCoopResource())) {
                map.put(C17346r.f61987I, "");
            } else {
                String strM73110g = C18593k.m73110g(this.f126509a.getCoopResource(), noteImages, this.f126509a.getCid());
                this.f126509a.setCoopResource(strM73110g);
                map.put(C17346r.f61987I, strM73110g);
            }
            map.put(C17346r.f61989K, this.f126509a.getIsNewNote() + "");
            map.put(C17346r.f61990L, this.f126509a.getIsCover() + "");
            map.put("delete", this.f126509a.getEditStatus() == 2 ? "1" : "0");
            String strOptString = null;
            try {
                ArrayList arrayList = new ArrayList();
                if (noteImages == null || noteImages.size() <= 0) {
                    map.put("files_url", "");
                } else {
                    JSONObject jSONObject = new JSONObject();
                    for (NoteImage noteImage : noteImages) {
                        if (TextUtils.isEmpty(noteImage.getImgUrl())) {
                            arrayList.add(noteImage);
                        } else {
                            jSONObject.put(noteImage.getCode(), noteImage.getImgUrl());
                        }
                    }
                    map.put("files_url", jSONObject.toString());
                }
                strM135960h = C33627c.m135960h(strM86995b9, map);
            } catch (Exception e11) {
                e = e11;
                z11 = true;
            }
            if (TextUtils.isEmpty(strM135960h)) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
            JSONObject jSONObject2 = new JSONObject(strM135960h);
            if (jSONObject2.optInt("result", 0) == 1) {
                JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("data");
                String strOptString2 = jSONObjectOptJSONObject.optString("action");
                try {
                    if (TextUtils.isEmpty(strOptString2)) {
                        int iOptInt = jSONObjectOptJSONObject.optInt("version");
                        long jOptLong = jSONObjectOptJSONObject.optLong("updateTime");
                        this.f126509a.setVersion(iOptInt);
                        this.f126509a.setUpdateTime(jOptLong);
                        this.f126509a.setAction(0);
                        this.f126509a.setIsNormalSave(0);
                        this.f126509a.setHejiCid("");
                        C32822c.this.m133536e(this.f126510b, jSONObjectOptJSONObject.optJSONArray("imgs"));
                    } else if ("update".equals(strOptString2)) {
                        Note note = (Note) C41243d.m166798a().m107935r(jSONObjectOptJSONObject.optString("note"), Note.class);
                        if (note != null && !TextUtils.isEmpty(note.getCid())) {
                            note.setPicture_uploaded(this.f126509a.getPicture_uploaded());
                            note.setAttachTitles(this.f126509a.getAttachTitles());
                            note.setHejiCid("");
                            C32822c.this.m133535d(this.f126510b, note);
                        }
                    } else if (!"delete".equals(strOptString2)) {
                        "check".equals(strOptString2);
                    }
                    z12 = false;
                } catch (Exception e12) {
                    e = e12;
                    z11 = false;
                    e.printStackTrace();
                    z12 = z11;
                    TData<String> tData = new TData<>();
                    if (z12) {
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return tData;
                }
            } else {
                strOptString = jSONObject2.optString("errorMsg");
                z12 = true;
            }
            TData<String> tData2 = new TData<>();
            if (z12) {
                tData2.setResult(1);
            } else {
                tData2.setResult(0);
                tData2.setErrorMsg(strOptString);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return tData2;
        }

        public b(final Note val$note, final Context val$mContext) {
            this.f126509a = val$note;
            this.f126510b = val$mContext;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ TData<String> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            TData<String> tDataM133539a = m133539a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return tDataM133539a;
        }
    }

    /* renamed from: b */
    public static C32822c m133533b() {
        return f126506a;
    }

    /* renamed from: c */
    public final void m133534c(Context context, NoteImage serverNoteImage) {
        if (serverNoteImage == null || TextUtils.isEmpty(serverNoteImage.getCode())) {
            return;
        }
        NoteImage noteImageM163666m = C40302u.m163653k(context).m163666m(serverNoteImage.getCode());
        if (noteImageM163666m != null) {
            if (TextUtils.equals(serverNoteImage.getImgUrl(), noteImageM163666m.getImgUrl())) {
                serverNoteImage = noteImageM163666m;
            } else {
                serverNoteImage.setLocalPath(noteImageM163666m.getLocalPath());
                C40302u.m163653k(context).m163676y(serverNoteImage);
            }
            String localPath = serverNoteImage.getLocalPath();
            if (!TextUtils.isEmpty(localPath) && new File(localPath).isFile()) {
                return;
            }
        }
        serverNoteImage.setLocalPath(C3030c.m4697f(serverNoteImage.getImgUrl()));
        C40302u.m163653k(context).m163676y(serverNoteImage);
    }

    /* renamed from: d */
    public void m133535d(Context context, Note note) {
        ArrayList<NoteImage> imgs;
        if (note == null || (imgs = note.getImgs()) == null) {
            return;
        }
        Iterator<NoteImage> it = imgs.iterator();
        while (it.hasNext()) {
            m133534c(context, it.next());
        }
    }

    /* renamed from: e */
    public final void m133536e(Context context, JSONArray ja2) {
        if (ja2 == null || ja2.length() == 0) {
            return;
        }
        for (int i11 = 0; i11 < ja2.length(); i11++) {
            m133534c(context, (NoteImage) C41243d.m166798a().m107935r(ja2.optJSONObject(i11).toString(), NoteImage.class));
        }
    }

    /* renamed from: f */
    public MediatorLiveData<TData<String>> m133537f(Context mContext, Note note) {
        MediatorLiveData<TData<String>> mediatorLiveData = new MediatorLiveData<>();
        C40496a.m164886b().mo31222a(new b(note, mContext)).mo31205b(new a(mediatorLiveData));
        return mediatorLiveData;
    }
}
