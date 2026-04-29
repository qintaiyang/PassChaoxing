package com.chaoxing.mobile.webapp.jsprotocal.note;

import android.app.Activity;
import android.content.Intent;
import android.os.Parcelable;
import com.chaoxing.library.data.DataHolder;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.NoteInfo;
import com.chaoxing.mobile.note.bean.SelectNoteData;
import com.chaoxing.mobile.note.p238ui.NoteListResultFragment;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.chaoxing.mobile.webapp.jsprotocal.C23017d;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import hk.C33665n;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = C23017d.f84932e)
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.note.w */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23129w extends AbstractC22898a {

    /* renamed from: m */
    public static final int f85292m = 25314;

    /* renamed from: n */
    public static final String f85293n = "name";

    /* renamed from: o */
    public static final String f85294o = "link";

    /* renamed from: k */
    public int f85295k;

    /* renamed from: l */
    public int f85296l;

    /* renamed from: G */
    public final String m92658G(List<Parcelable> list) {
        if (list == null || list.isEmpty()) {
            return "";
        }
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        try {
            for (Parcelable parcelable : list) {
                if ((parcelable instanceof Note) || (parcelable instanceof NoteInfo)) {
                    Note note = (Note) parcelable;
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("name", note.getNoteTitle(this.f84530a));
                    jSONObject2.put("link", String.format("https://sharewh.chaoxing.com/share/%s?t=3", note.getCid()));
                    jSONObject2.put("title", note.getTitle());
                    jSONObject2.put("noteCid", note.getCid());
                    jSONObject2.put(C33665n.f128659s, note.getShareUrl());
                    if (note instanceof NoteInfo) {
                        NoteInfo noteInfo = (NoteInfo) note;
                        jSONObject2.put("createrName", noteInfo.getCreaterName());
                        jSONObject2.put("createrId ", noteInfo.getCreaterId());
                    }
                    jSONArray.put(jSONObject2);
                } else if ((parcelable instanceof NoteBook) && this.f85295k != 0) {
                    NoteBook noteBook = (NoteBook) parcelable;
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("cid", noteBook.getCid());
                    jSONObject3.put("introduce", noteBook.getIntroduce());
                    jSONObject3.put("isNoteFile", 1);
                    jSONObject3.put("name", noteBook.getName());
                    jSONObject3.put("openedState", noteBook.getOpenedState());
                    jSONArray.put(jSONObject3);
                }
            }
            jSONObject.put("selectInfo", jSONArray.toString());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        return jSONObject.toString();
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    /* renamed from: a */
    public void mo88545a(int requestCode, int resultCode, Intent data) {
        DataHolder dataHolderM31229e;
        SelectNoteData selectNoteData;
        if (requestCode == f85292m && resultCode == -1 && data != null) {
            String stringExtra = data.getStringExtra("_note_data_holder_id");
            ArrayList arrayList = new ArrayList();
            if (!C26117w.m106867s(stringExtra) && (dataHolderM31229e = DataHolder.m31229e(stringExtra, SelectNoteData.class)) != null && (selectNoteData = (SelectNoteData) dataHolderM31229e.m31236f()) != null) {
                arrayList.addAll(selectNoteData);
            }
            this.f84533d.m106555y(this.f84532c, m92658G(arrayList));
        }
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        Intent intent = new Intent(this.f84530a, (Class<?>) NoteListResultFragment.class);
        if (!C26117w.m106867s(value)) {
            try {
                JSONObject jSONObject = new JSONObject(value);
                this.f85295k = jSONObject.optInt("canSelectFile", 1);
                int iOptInt = jSONObject.optInt("onlyCanSelectOne", 0);
                this.f85296l = iOptInt;
                intent.putExtra("onlyCanSelectOne", iOptInt == 1);
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
        intent.putExtra("choiceModel", true);
        if (this.f85295k == 0) {
            intent.putExtra(C10883e.f36843a, C10883e.f36826J);
        }
        m91906F(intent, f85292m);
    }

    public C23129w(Activity activity, WebClient webClient) {
        super(activity, webClient);
        this.f85295k = 1;
        this.f85296l = 0;
    }
}
