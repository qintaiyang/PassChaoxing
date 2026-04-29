package com.chaoxing.mobile.note.p238ui;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.dao.C14164z;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.dao.C17342n;
import com.chaoxing.mobile.note.viewmodel.NoteListViewModel;
import com.chaoxing.mobile.util.C22796u;
import com.chaoxing.study.contacts.C24207u;
import com.fanzhou.C25727R;
import com.fanzhou.p295ui.AbstractC26085a;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.note.ui.m0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C18537m0 extends AbstractC26085a<NoteBook> {

    /* renamed from: d */
    public int f66981d;

    /* renamed from: e */
    public Context f66982e;

    /* renamed from: f */
    public b f66983f;

    /* renamed from: g */
    public String f66984g;

    /* renamed from: h */
    public C24207u f66985h;

    /* renamed from: i */
    public List<Group> f66986i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.m0$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ NoteBook f66987a;

        public a(final NoteBook val$noteBook) {
            this.f66987a = val$noteBook;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C18537m0.this.f66983f != null) {
                C18537m0.this.f66983f.mo70047M1(this.f66987a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.m0$b */
    public interface b {
        /* renamed from: M1 */
        void mo70047M1(NoteBook noteBook);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.m0$c */
    public class c {

        /* renamed from: a */
        public ImageView f66989a;

        /* renamed from: b */
        public TextView f66990b;

        /* renamed from: c */
        public Button f66991c;

        /* renamed from: d */
        public TextView f66992d;

        public c() {
        }
    }

    @Override // com.fanzhou.p295ui.AbstractC26085a, android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        c cVar;
        String authorName = null;
        if (convertView == null) {
            convertView = this.f100183c.inflate(C8207R.layout.note_book_selector_item_layout, (ViewGroup) null);
            cVar = new c();
            cVar.f66989a = (ImageView) convertView.findViewById(C8207R.id.ivIcon);
            cVar.f66990b = (TextView) convertView.findViewById(C8207R.id.tvName);
            cVar.f66991c = (Button) convertView.findViewById(C8207R.id.btnNext);
            cVar.f66992d = (TextView) convertView.findViewById(C8207R.id.tvIntroduction);
            convertView.setTag(cVar);
        } else {
            cVar = (c) convertView.getTag();
        }
        NoteBook noteBook = (NoteBook) this.f100182b.get(position);
        C22796u.m91479f(cVar.f66990b, noteBook.getName());
        int i11 = C25727R.drawable.ic_folder_private;
        String string = this.f66982e.getString(C8207R.string.note_private);
        if (noteBook.getOpenedState() == 1) {
            i11 = C25727R.drawable.ic_cloud_share_folder;
            string = this.f66982e.getString(C8207R.string.note_SharewithFriends);
        } else if (noteBook.getOpenedState() == 2) {
            i11 = C25727R.drawable.ic_cloud_share_folder;
            string = this.f66982e.getString(C8207R.string.note_SharewithsomeFriends);
            String introduce = noteBook.getIntroduce();
            if (TextUtils.isEmpty(introduce)) {
                String friendsGroupIds = noteBook.getFriendsGroupIds();
                m72791c(noteBook.getGroupInfos());
                String strM98801S = this.f66985h.m98801S((friendsGroupIds == null || TextUtils.isEmpty(friendsGroupIds)) ? null : friendsGroupIds.split(","), this.f66986i);
                if (!TextUtils.isEmpty(strM98801S)) {
                    string = this.f66982e.getString(C8207R.string.note_Share_to) + strM98801S;
                }
            } else {
                string = this.f66982e.getString(C8207R.string.note_Share_to) + introduce;
            }
        } else if (noteBook.getOpenedState() == 3) {
            i11 = C25727R.drawable.ic_cloud_share_folder;
            string = this.f66982e.getString(C8207R.string.note_SharewithPublic);
        } else if (noteBook.getOpenedState() < 0) {
            string = null;
            i11 = 0;
        }
        if (!noteBook.isShowIcon()) {
            i11 = 0;
        }
        if (TextUtils.equals(noteBook.getCid(), "-2")) {
            i11 = C8207R.drawable.ic_folder_draft;
        } else if (TextUtils.equals(noteBook.getCid(), "-3")) {
            i11 = C8207R.drawable.icon_recycle_note;
        } else if (TextUtils.equals(noteBook.getCid(), "-4")) {
            i11 = C8207R.drawable.icon_cooperate_note;
        } else if (TextUtils.equals(noteBook.getCid(), NoteListViewModel.f67886y)) {
            i11 = C8207R.drawable.icon_subject_note;
        } else {
            authorName = string;
        }
        cVar.f66991c.setOnClickListener(new a(noteBook));
        if (noteBook.getSubNoteBookCount() > 0) {
            cVar.f66991c.setVisibility(0);
        } else {
            cVar.f66991c.setVisibility(8);
        }
        if (i11 > 0) {
            cVar.f66989a.setVisibility(0);
            if (noteBook.getCategory() != 5) {
                cVar.f66989a.setImageResource(i11);
            } else {
                if (TextUtils.isEmpty(noteBook.getAuthorName()) && !TextUtils.isEmpty(noteBook.getTag())) {
                    try {
                        noteBook.setAuthorName(new JSONObject(noteBook.getTag()).optString(C17342n.f61919C, ""));
                    } catch (JSONException e11) {
                        e11.printStackTrace();
                    }
                }
                authorName = noteBook.getAuthorName();
                if (TextUtils.isEmpty(noteBook.getLogo())) {
                    cVar.f66989a.setImageResource(C8207R.drawable.icon_note_heji_default_logo);
                } else {
                    C26119y.m106942q(this.f66982e, noteBook.getLogo(), cVar.f66989a, C8207R.drawable.icon_note_heji_default_logo);
                }
                cVar.f66991c.setVisibility(0);
            }
        } else {
            cVar.f66989a.setVisibility(8);
        }
        if (TextUtils.isEmpty(authorName) || !noteBook.isShowIcon()) {
            cVar.f66992d.setVisibility(8);
        } else {
            cVar.f66992d.setVisibility(0);
            cVar.f66992d.setText(authorName);
        }
        if (m72790b(this.f66984g, noteBook.getCid()) || TextUtils.equals(noteBook.getCid(), NoteListViewModel.f67886y)) {
            cVar.f66990b.setTextColor(this.f66982e.getResources().getColor(C8207R.color.gray_999999));
        } else {
            cVar.f66990b.setTextColor(this.f66982e.getResources().getColor(C8207R.color.color_333333));
        }
        return convertView;
    }

    /* renamed from: c */
    public void m72791c(String groupNames) {
        this.f66986i.clear();
        if (TextUtils.isEmpty(groupNames)) {
            return;
        }
        try {
            JSONArray jSONArrayOptJSONArray = new JSONObject(groupNames).optJSONArray("circleGroup");
            if (jSONArrayOptJSONArray != null) {
                for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
                    JSONObject jSONObject = jSONArrayOptJSONArray.getJSONObject(i11);
                    if (jSONObject != null) {
                        Group group = new Group();
                        String strOptString = jSONObject.optString("groupId");
                        String strOptString2 = jSONObject.optString(C14164z.f48667f);
                        group.setId(strOptString);
                        group.setName(strOptString2);
                        this.f66986i.add(group);
                    }
                }
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: d */
    public int m72792d() {
        return this.f66981d;
    }

    /* renamed from: e */
    public void m72793e(b itemLisenter) {
        this.f66983f = itemLisenter;
    }

    /* renamed from: f */
    public void m72794f(String selItem) {
        this.f66984g = selItem;
    }

    /* renamed from: g */
    public void m72795g(int selectedItem) {
        this.f66981d = selectedItem;
    }

    public C18537m0(Context context, List<NoteBook> dataList) {
        super(context, dataList);
        this.f66984g = "-1";
        this.f66986i = new ArrayList();
        this.f66982e = context;
        this.f66985h = C24207u.m98746M(context);
    }

    /* renamed from: b */
    private boolean m72790b(String str1, String str2) {
        if ((TextUtils.isEmpty(str1) && TextUtils.isEmpty(str2)) || TextUtils.equals(str1, str2)) {
            return true;
        }
        return false;
    }
}
