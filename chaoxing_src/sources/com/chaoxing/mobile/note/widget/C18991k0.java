package com.chaoxing.mobile.note.widget;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.common.C10881c;
import com.chaoxing.mobile.group.ForwardHistory;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.dao.C14164z;
import com.chaoxing.mobile.group.p230ui.C15932u;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.dao.C17329a;
import com.chaoxing.mobile.note.util.C18590h;
import com.chaoxing.mobile.note.util.C18596n;
import com.chaoxing.study.contacts.C24207u;
import com.fanzhou.C25727R;
import com.fanzhou.p294to.TDataList;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.note.widget.k0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C18991k0 {

    /* renamed from: f */
    public static Executor f69553f = C10881c.m41487g();

    /* renamed from: a */
    public f f69554a;

    /* renamed from: b */
    public C24207u f69555b;

    /* renamed from: c */
    public int f69556c;

    /* renamed from: d */
    public String f69557d;

    /* renamed from: e */
    public List<Group> f69558e = new ArrayList();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.widget.k0$a */
    public class a implements Observer<TDataList<NoteBook>> {

        /* renamed from: a */
        public final /* synthetic */ Context f69559a;

        /* renamed from: b */
        public final /* synthetic */ TextView f69560b;

        /* renamed from: c */
        public final /* synthetic */ List f69561c;

        /* renamed from: d */
        public final /* synthetic */ g f69562d;

        public a(final Context val$context, final TextView val$tvHead, final List val$list, final g val$adapter) {
            this.f69559a = val$context;
            this.f69560b = val$tvHead;
            this.f69561c = val$list;
            this.f69562d = val$adapter;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TDataList<NoteBook> data) {
            if (C26119y.m106919e0(this.f69559a) || data == null) {
                return;
            }
            if (data.getResult() != 1) {
                String errorMsg = data.getErrorMsg();
                if (TextUtils.isEmpty(errorMsg)) {
                    errorMsg = "获取默认最近使用失败！";
                }
                C6518a.m23606k(this.f69559a, errorMsg).m23623s();
                return;
            }
            if (data.getData() != null) {
                List<NoteBook> list = data.getData().getList();
                if (list == null || list.isEmpty()) {
                    this.f69560b.setVisibility(8);
                    return;
                }
                this.f69560b.setVisibility(0);
                C17329a c17329a = new C17329a();
                C15932u c15932u = new C15932u();
                for (NoteBook noteBook : list) {
                    c17329a.m67111d(this.f69559a, noteBook);
                    c15932u.m61540h(this.f69559a, noteBook);
                }
                this.f69561c.addAll(C18596n.m73182a(this.f69559a));
                this.f69562d.notifyDataSetChanged();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.k0$b */
    public class b implements AdapterView.OnItemClickListener {

        /* renamed from: a */
        public final /* synthetic */ ListView f69564a;

        public b(final ListView val$lvRecent) {
            this.f69564a = val$lvRecent;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            ForwardHistory forwardHistory = (ForwardHistory) this.f69564a.getItemAtPosition(position);
            if (C18991k0.this.f69554a != null && forwardHistory != null) {
                C18991k0.this.f69554a.mo57055a(forwardHistory);
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.k0$c */
    public class c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ C18974c f69566a;

        public c(final C18974c val$pop) {
            this.f69566a = val$pop;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            this.f69566a.dismiss();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.k0$d */
    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C18991k0.this.f69554a != null) {
                C18991k0.this.f69554a.mo57056b();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.k0$e */
    public class e implements View.OnClickListener {
        public e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C18991k0.this.f69554a != null) {
                C18991k0.this.f69554a.mo57057c();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.widget.k0$f */
    public interface f {
        /* renamed from: a */
        void mo57055a(ForwardHistory forwardHistory);

        /* renamed from: b */
        void mo57056b();

        /* renamed from: c */
        void mo57057c();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.widget.k0$g */
    public class g extends BaseAdapter {

        /* renamed from: a */
        public List<ForwardHistory> f69570a;

        /* renamed from: b */
        public Context f69571b;

        @Override // android.widget.Adapter
        public View getView(int i11, View view, ViewGroup viewGroup) {
            String string = null;
            strArrSplit = null;
            String[] strArrSplit = null;
            if (view == null) {
                view = LayoutInflater.from(this.f69571b).inflate(C8207R.layout.select_group_note_recent_item, (ViewGroup) null);
            }
            TextView textView = (TextView) view.findViewById(C8207R.id.tvType);
            TextView textView2 = (TextView) view.findViewById(C8207R.id.tvName);
            TextView textView3 = (TextView) view.findViewById(C8207R.id.tvDescription);
            ImageView imageView = (ImageView) view.findViewById(C8207R.id.ivIcon);
            ForwardHistory forwardHistory = this.f69570a.get(i11);
            if (forwardHistory.getTargetType() == 1) {
                textView.setText("[小组]");
                Group group = forwardHistory.getGroup();
                if (!TextUtils.isEmpty(group.getName())) {
                    textView2.setText(group.getName());
                }
                textView3.setVisibility(8);
                return view;
            }
            if (forwardHistory.getTargetType() == 2) {
                NoteBook noteBook = forwardHistory.getNoteBook();
                textView.setText("[" + viewGroup.getContext().getString(C8207R.string.tab_note) + "]");
                if (TextUtils.isEmpty(noteBook.getName())) {
                    textView2.setText("");
                } else {
                    textView2.setText(noteBook.getName());
                }
                textView3.setVisibility(0);
                String string2 = this.f69571b.getString(C8207R.string.note_private);
                int i12 = C25727R.drawable.ic_folder_private;
                if (noteBook.getOpenedState() == 1) {
                    i12 = C25727R.drawable.ic_cloud_share_folder;
                    string = this.f69571b.getString(C8207R.string.note_SharewithFriends);
                } else if (noteBook.getOpenedState() == 2) {
                    i12 = C25727R.drawable.ic_cloud_share_folder;
                    string2 = this.f69571b.getString(C8207R.string.note_SharewithsomeFriends);
                    String introduce = noteBook.getIntroduce();
                    if (TextUtils.isEmpty(introduce)) {
                        String friendsGroupIds = noteBook.getFriendsGroupIds();
                        C18991k0.this.m74772f(noteBook.getGroupInfos());
                        if (friendsGroupIds != null && !TextUtils.isEmpty(friendsGroupIds)) {
                            strArrSplit = friendsGroupIds.split(",");
                        }
                        String strM98801S = C18991k0.this.f69555b.m98801S(strArrSplit, C18991k0.this.f69558e);
                        if (!TextUtils.isEmpty(strM98801S)) {
                            string2 = this.f69571b.getString(C8207R.string.note_Share_to) + strM98801S;
                        }
                        string = string2;
                    } else {
                        string = this.f69571b.getString(C8207R.string.note_Share_to) + introduce;
                    }
                } else if (noteBook.getOpenedState() == 3) {
                    i12 = C25727R.drawable.ic_cloud_share_folder;
                    string = this.f69571b.getString(C8207R.string.note_SharewithPublic);
                } else if (noteBook.getOpenedState() < 0) {
                    textView3.setVisibility(8);
                } else {
                    string = string2;
                }
                imageView.setImageResource(i12);
                textView3.setText(string);
            }
            return view;
        }

        public g(List<ForwardHistory> list, Context context) {
            this.f69570a = list;
            this.f69571b = context;
        }

        @Override // android.widget.Adapter
        public int getCount() {
            List<ForwardHistory> list = this.f69570a;
            if (list == null) {
                return 0;
            }
            return list.size();
        }

        @Override // android.widget.Adapter
        public Object getItem(int position) {
            List<ForwardHistory> list = this.f69570a;
            if (list == null) {
                return null;
            }
            return list.get(position);
        }

        @Override // android.widget.Adapter
        public long getItemId(int position) {
            return 0L;
        }
    }

    /* renamed from: g */
    public void m74773g(String groupId) {
        this.f69556c = 1;
        this.f69557d = groupId;
    }

    /* renamed from: h */
    public void m74774h(String noteBookCid) {
        this.f69556c = 2;
        if (TextUtils.isEmpty(noteBookCid)) {
            this.f69557d = "-1";
        } else {
            this.f69557d = noteBookCid;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: e */
    public void m74771e(Context mContext, Observer<TDataList<NoteBook>> observer) {
        C18590h.m73077b((LifecycleOwner) mContext, observer);
    }

    /* renamed from: f */
    public void m74772f(String groupNames) {
        this.f69558e.clear();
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
                        this.f69558e.add(group);
                    }
                }
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: i */
    public void m74775i(f listener) {
        this.f69554a = listener;
    }

    /* renamed from: d */
    public C18974c m74770d(final Context context) {
        this.f69555b = C24207u.m98746M(context);
        View viewInflate = LayoutInflater.from(context).inflate(C8207R.layout.select_group_note_pop, (ViewGroup) null);
        C18974c c18974c = new C18974c(viewInflate, -1, -1);
        c18974c.setBackgroundDrawable(new ColorDrawable(-2134061876));
        View viewFindViewById = viewInflate.findViewById(C8207R.id.llcontainer);
        ListView listView = (ListView) viewInflate.findViewById(C8207R.id.lvRecent);
        View viewInflate2 = LayoutInflater.from(context).inflate(C8207R.layout.select_group_note_recent_header, (ViewGroup) null);
        View viewFindViewById2 = viewInflate2.findViewById(C8207R.id.rlNote);
        View viewFindViewById3 = viewInflate2.findViewById(C8207R.id.rlGroup);
        TextView textView = (TextView) viewInflate2.findViewById(C8207R.id.tvHead);
        listView.addHeaderView(viewInflate2);
        List<ForwardHistory> listM73182a = C18596n.m73182a(context);
        g gVar = new g(listM73182a, context);
        listView.setAdapter((ListAdapter) gVar);
        if (listM73182a.isEmpty()) {
            m74771e(context, new a(context, textView, listM73182a, gVar));
        }
        listView.setOnItemClickListener(new b(listView));
        viewFindViewById.setOnClickListener(new c(c18974c));
        viewFindViewById2.setOnClickListener(new d());
        viewFindViewById3.setOnClickListener(new e());
        c18974c.setBackgroundDrawable(new BitmapDrawable());
        c18974c.setOutsideTouchable(true);
        c18974c.setFocusable(true);
        return c18974c;
    }
}
