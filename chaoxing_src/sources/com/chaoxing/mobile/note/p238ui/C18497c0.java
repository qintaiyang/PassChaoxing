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
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.C24207u;
import com.fanzhou.C25727R;
import com.fanzhou.p295ui.AbstractC26085a;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.note.ui.c0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C18497c0 extends AbstractC26085a<NoteBook> {

    /* renamed from: d */
    public int f66576d;

    /* renamed from: e */
    public Context f66577e;

    /* renamed from: f */
    public b f66578f;

    /* renamed from: g */
    public Map<String, Boolean> f66579g;

    /* renamed from: h */
    public C24207u f66580h;

    /* renamed from: i */
    public List<Group> f66581i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.c0$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ NoteBook f66582a;

        public a(final NoteBook val$folder) {
            this.f66582a = val$folder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C18497c0.this.f66578f != null) {
                C18497c0.this.f66578f.mo69570M1(this.f66582a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.c0$b */
    public interface b {
        /* renamed from: M1 */
        void mo69570M1(NoteBook noteBook);

        /* renamed from: i5 */
        boolean mo69586i5();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.c0$c */
    public class c {

        /* renamed from: a */
        public ImageView f66584a;

        /* renamed from: b */
        public TextView f66585b;

        /* renamed from: c */
        public Button f66586c;

        /* renamed from: d */
        public TextView f66587d;

        /* renamed from: e */
        public TextView f66588e;

        public c() {
        }
    }

    @Override // com.fanzhou.p295ui.AbstractC26085a, android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        c cVar;
        int i11;
        b bVar;
        if (convertView == null) {
            convertView = this.f100183c.inflate(C8207R.layout.move_notebook_item_layout, (ViewGroup) null);
            cVar = new c();
            cVar.f66584a = (ImageView) convertView.findViewById(C8207R.id.iv_icon);
            cVar.f66585b = (TextView) convertView.findViewById(C8207R.id.tvName);
            cVar.f66586c = (Button) convertView.findViewById(C8207R.id.btnNext);
            cVar.f66587d = (TextView) convertView.findViewById(C8207R.id.tv_top);
            cVar.f66588e = (TextView) convertView.findViewById(C8207R.id.tvIntroduction);
            convertView.setTag(cVar);
        } else {
            cVar = (c) convertView.getTag();
        }
        NoteBook noteBook = (NoteBook) this.f100182b.get(position);
        C22796u.m91479f(cVar.f66585b, noteBook.getName());
        cVar.f66584a.setVisibility(0);
        if (noteBook.getTop() == 1) {
            cVar.f66587d.setVisibility(0);
        } else {
            cVar.f66587d.setVisibility(8);
        }
        String string = this.f66577e.getString(C8207R.string.note_private);
        if (noteBook.getOpenedState() == 1) {
            string = this.f66577e.getString(C8207R.string.note_SharewithFriends);
        } else if (noteBook.getOpenedState() == 2) {
            string = this.f66577e.getString(C8207R.string.note_SharewithsomeFriends);
            String introduce = noteBook.getIntroduce();
            if (TextUtils.isEmpty(introduce)) {
                String friendsGroupIds = noteBook.getFriendsGroupIds();
                m72542d(noteBook.getGroupInfos());
                String strM98801S = this.f66580h.m98801S((friendsGroupIds == null || TextUtils.isEmpty(friendsGroupIds)) ? null : friendsGroupIds.split(","), this.f66581i);
                if (!TextUtils.isEmpty(strM98801S)) {
                    string = this.f66577e.getString(C8207R.string.note_Share_to) + strM98801S;
                }
            } else {
                string = this.f66577e.getString(C8207R.string.note_Share_to) + introduce;
            }
        } else if (noteBook.getOpenedState() == 3) {
            string = this.f66577e.getString(C8207R.string.note_SharewithPublic);
        } else if (noteBook.getOpenedState() < 0) {
            string = null;
        }
        if (TextUtils.isEmpty(string) || !(TextUtils.isEmpty(noteBook.getCreaterPuid()) || TextUtils.equals(AccountManager.m97946E().m97969F().getPuid(), noteBook.getCreaterPuid()))) {
            cVar.f66588e.setVisibility(8);
        } else {
            cVar.f66588e.setText(string);
            cVar.f66588e.setVisibility(0);
        }
        if (noteBook.isShowIcon()) {
            i11 = C25727R.drawable.ic_folder_private;
            if (noteBook.getOpenedState() == 1 || noteBook.getOpenedState() == 2 || noteBook.getOpenedState() == 3) {
                i11 = C25727R.drawable.ic_cloud_share_folder;
            } else if (m72544f(noteBook)) {
                i11 = C8207R.drawable.icon_subject_note;
                cVar.f66588e.setVisibility(8);
            }
        } else {
            cVar.f66584a.setVisibility(8);
            cVar.f66588e.setVisibility(8);
            i11 = 0;
        }
        if (noteBook.getSubNoteBookCount() > 0 || m72544f(noteBook) || (noteBook.getCategory() == 5 && (bVar = this.f66578f) != null && bVar.mo69586i5())) {
            cVar.f66586c.setVisibility(0);
            cVar.f66586c.setOnClickListener(new a(noteBook));
        } else {
            cVar.f66586c.setOnClickListener(null);
            cVar.f66586c.setVisibility(8);
        }
        if (noteBook.getCategory() != 5) {
            cVar.f66584a.setImageResource(i11);
        } else {
            if (TextUtils.isEmpty(noteBook.getAuthorName()) && !TextUtils.isEmpty(noteBook.getTag())) {
                try {
                    noteBook.setAuthorName(new JSONObject(noteBook.getTag()).optString(C17342n.f61919C, ""));
                } catch (JSONException e11) {
                    e11.printStackTrace();
                }
            }
            String authorName = noteBook.getAuthorName();
            cVar.f66588e.setText(authorName);
            if (TextUtils.isEmpty(authorName)) {
                cVar.f66588e.setVisibility(8);
            } else {
                cVar.f66588e.setVisibility(0);
            }
            if (TextUtils.isEmpty(noteBook.getLogo())) {
                cVar.f66584a.setImageResource(C8207R.drawable.icon_note_heji_default_logo);
            } else {
                C26119y.m106942q(this.f66577e, noteBook.getLogo(), cVar.f66584a, C8207R.drawable.icon_note_heji_default_logo);
            }
        }
        String cid = noteBook.getCid();
        String str = cid != null ? cid : "";
        if (m72541b(noteBook)) {
            cVar.f66585b.setTextColor(this.f66577e.getResources().getColor(C8207R.color.color_333333));
        } else {
            cVar.f66585b.setTextColor(this.f66577e.getResources().getColor(C8207R.color.gray_999999));
            if (!this.f66579g.get(str).booleanValue()) {
                cVar.f66586c.setVisibility(8);
            }
        }
        return convertView;
    }

    /* renamed from: b */
    public boolean m72541b(NoteBook noteBook) {
        Map<String, Boolean> map = this.f66579g;
        if (map == null || map.isEmpty()) {
            return true;
        }
        String cid = noteBook.getCid();
        if (cid == null) {
            cid = "";
        }
        return !this.f66579g.containsKey(cid);
    }

    /* renamed from: d */
    public void m72542d(String groupNames) {
        this.f66581i.clear();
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
                        this.f66581i.add(group);
                    }
                }
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: e */
    public int m72543e() {
        return this.f66576d;
    }

    /* renamed from: f */
    public boolean m72544f(NoteBook mNoteBook) {
        return mNoteBook != null && TextUtils.equals(mNoteBook.getCid(), NoteListViewModel.f67886y);
    }

    /* renamed from: g */
    public void m72545g(b itemLisenter) {
        this.f66578f = itemLisenter;
    }

    /* renamed from: h */
    public void m72546h(Map<String, Boolean> mapSelItem) {
        this.f66579g = mapSelItem;
    }

    /* renamed from: i */
    public void m72547i(String selItem) {
        if (selItem == null) {
            selItem = "";
        }
        HashMap map = new HashMap();
        this.f66579g = map;
        map.put(selItem, Boolean.TRUE);
    }

    /* renamed from: j */
    public void m72548j(NoteBook selNoteBook) {
        HashMap map = new HashMap();
        this.f66579g = map;
        if (selNoteBook != null) {
            map.put(selNoteBook.getCid(), Boolean.FALSE);
            selNoteBook.getPcid();
            this.f66579g.put(selNoteBook.getPcid(), Boolean.TRUE);
        }
    }

    /* renamed from: k */
    public void m72549k(int selectedItem) {
        this.f66576d = selectedItem;
    }

    public C18497c0(Context context, List<NoteBook> dataList) {
        super(context, dataList);
        this.f66581i = new ArrayList();
        this.f66577e = context;
        this.f66580h = C24207u.m98746M(context);
    }

    /* renamed from: c */
    private boolean m72540c(String str1, String str2) {
        if ((TextUtils.isEmpty(str1) && TextUtils.isEmpty(str2)) || TextUtils.equals(str1, str2)) {
            return true;
        }
        return false;
    }
}
