package com.chaoxing.mobile.note.widget;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.BaseDialog;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.ForwardHistory;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.dao.C14164z;
import com.chaoxing.mobile.group.p230ui.C15932u;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.dao.C17329a;
import com.chaoxing.mobile.note.dao.C17334f;
import com.chaoxing.mobile.note.dao.C17342n;
import com.chaoxing.mobile.note.util.C18590h;
import com.chaoxing.mobile.note.util.C18596n;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.C24207u;
import com.fanzhou.C25727R;
import com.fanzhou.p294to.TDataList;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p985ud.C40496a;
import p985ud.InterfaceC40497b;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoteCreateDialog extends BaseDialog {

    /* renamed from: b */
    public ListView f68666b;

    /* renamed from: c */
    public View f68667c;

    /* renamed from: d */
    public View f68668d;

    /* renamed from: e */
    public TextView f68669e;

    /* renamed from: f */
    public View f68670f;

    /* renamed from: g */
    public List<Group> f68671g;

    /* renamed from: h */
    public InterfaceC18840m f68672h;

    /* renamed from: i */
    public C24207u f68673i;

    /* renamed from: j */
    public int f68674j;

    /* renamed from: k */
    public String f68675k;

    /* renamed from: l */
    public Fragment f68676l;

    /* renamed from: m */
    public FragmentActivity f68677m;

    /* renamed from: n */
    public C18841n f68678n;

    /* renamed from: o */
    public List<ForwardHistory> f68679o;

    /* renamed from: p */
    public View f68680p;

    /* renamed from: q */
    public boolean f68681q;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.widget.NoteCreateDialog$a */
    public class C18828a implements Observer<TDataList<NoteBook>> {
        public C18828a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TDataList<NoteBook> data) {
            if (C26119y.m106919e0(NoteCreateDialog.this.getContext()) || data == null) {
                return;
            }
            if (data.getResult() != 1) {
                String errorMsg = data.getErrorMsg();
                if (TextUtils.isEmpty(errorMsg)) {
                    errorMsg = "获取默认最近使用失败！";
                }
                C6518a.m23606k(NoteCreateDialog.this.getContext(), errorMsg).m23623s();
                return;
            }
            if (data.getData() != null) {
                List<NoteBook> list = data.getData().getList();
                if (list == null || list.isEmpty()) {
                    NoteCreateDialog.this.f68669e.setVisibility(8);
                } else {
                    NoteCreateDialog.this.f68669e.setVisibility(0);
                    NoteCreateDialog.this.m74310i(list);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.widget.NoteCreateDialog$b */
    public class C18829b implements InterfaceC40499d<List<ForwardHistory>> {
        public C18829b() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(List<ForwardHistory> list) {
            if (C26119y.m106919e0(NoteCreateDialog.this.getContext()) || NoteCreateDialog.this.f68678n == null) {
                return;
            }
            NoteCreateDialog.this.f68679o.clear();
            if (list != null) {
                NoteCreateDialog.this.f68679o.addAll(list);
            }
            NoteCreateDialog.this.m74316p();
            NoteCreateDialog.this.f68678n.notifyDataSetChanged();
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.NoteCreateDialog$c */
    public class C18830c implements InterfaceC40498c<List<ForwardHistory>> {

        /* renamed from: a */
        public final /* synthetic */ List f68684a;

        public C18830c(final List val$bookList) {
            this.f68684a = val$bookList;
        }

        /* renamed from: a */
        public List<ForwardHistory> m74325a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C17329a c17329a = new C17329a();
            C15932u c15932u = new C15932u();
            ArrayList arrayList = new ArrayList();
            for (NoteBook noteBook : this.f68684a) {
                NoteBook noteBookM67177D = C17334f.m67173u(NoteCreateDialog.this.getContext()).m67177D(noteBook.getPcid(), noteBook.getName());
                if (noteBookM67177D == null) {
                    C17334f.m67173u(NoteCreateDialog.this.getContext()).m67189R(noteBook);
                    c17329a.m67111d(NoteCreateDialog.this.getContext(), noteBook);
                    c15932u.m61540h(NoteCreateDialog.this.getContext(), noteBook);
                } else {
                    c17329a.m67111d(NoteCreateDialog.this.getContext(), noteBookM67177D);
                    c15932u.m61540h(NoteCreateDialog.this.getContext(), noteBookM67177D);
                }
            }
            arrayList.addAll(C18596n.m73182a(NoteCreateDialog.this.getContext()));
            NBSRunnableInstrumentation.sufRunMethod(this);
            return arrayList;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ List<ForwardHistory> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<ForwardHistory> listM74325a = m74325a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM74325a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.NoteCreateDialog$d */
    public class C18831d implements AdapterView.OnItemClickListener {
        public C18831d() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            ForwardHistory forwardHistory = (ForwardHistory) NoteCreateDialog.this.f68666b.getItemAtPosition(position);
            if (NoteCreateDialog.this.f68672h != null && forwardHistory != null) {
                NoteCreateDialog.this.f68672h.mo68444a(forwardHistory);
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.NoteCreateDialog$e */
    public class ViewOnClickListenerC18832e implements View.OnClickListener {
        public ViewOnClickListenerC18832e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            NoteCreateDialog.this.dismiss();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.NoteCreateDialog$f */
    public class ViewOnClickListenerC18833f implements View.OnClickListener {
        public ViewOnClickListenerC18833f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (NoteCreateDialog.this.f68672h != null) {
                NoteCreateDialog.this.f68672h.mo68447d();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.NoteCreateDialog$g */
    public class ViewOnClickListenerC18834g implements View.OnClickListener {
        public ViewOnClickListenerC18834g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (NoteCreateDialog.this.f68672h != null) {
                NoteCreateDialog.this.f68672h.mo68445b();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.NoteCreateDialog$h */
    public class ViewOnClickListenerC18835h implements View.OnClickListener {
        public ViewOnClickListenerC18835h() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (NoteCreateDialog.this.f68672h != null) {
                NoteCreateDialog.this.f68672h.mo68446c();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.widget.NoteCreateDialog$i */
    public class C18836i implements InterfaceC40499d<List<ForwardHistory>> {
        public C18836i() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(List<ForwardHistory> list) {
            if (C26119y.m106919e0(NoteCreateDialog.this.getContext())) {
                return;
            }
            NoteCreateDialog.this.f68679o.clear();
            if (list != null) {
                NoteCreateDialog.this.f68679o.addAll(list);
            }
            NoteCreateDialog.this.m74316p();
            NoteCreateDialog.this.f68678n.notifyDataSetChanged();
            if (NoteCreateDialog.this.f68679o.isEmpty()) {
                NoteCreateDialog.this.m74311j();
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.NoteCreateDialog$j */
    public class C18837j implements InterfaceC40498c<List<ForwardHistory>> {
        public C18837j() {
        }

        /* renamed from: a */
        public List<ForwardHistory> m74327a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<ForwardHistory> listM73182a = C18596n.m73182a(NoteCreateDialog.this.getContext());
            if (listM73182a == null) {
                listM73182a = new ArrayList<>();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM73182a;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ List<ForwardHistory> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<ForwardHistory> listM74327a = m74327a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM74327a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.widget.NoteCreateDialog$k */
    public class C18838k implements InterfaceC40499d<List<ForwardHistory>> {
        public C18838k() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(List<ForwardHistory> list) {
            if (C26119y.m106919e0(NoteCreateDialog.this.getContext())) {
                return;
            }
            NoteCreateDialog.this.f68679o.clear();
            if (list != null) {
                NoteCreateDialog.this.f68679o.addAll(list);
            }
            NoteCreateDialog.this.m74316p();
            NoteCreateDialog.this.f68678n.notifyDataSetChanged();
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.NoteCreateDialog$l */
    public class C18839l implements InterfaceC40498c<List<ForwardHistory>> {
        public C18839l() {
        }

        /* renamed from: a */
        public List<ForwardHistory> m74329a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<ForwardHistory> listM73182a = C18596n.m73182a(NoteCreateDialog.this.getContext());
            if (listM73182a == null) {
                listM73182a = new ArrayList<>();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM73182a;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ List<ForwardHistory> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<ForwardHistory> listM74329a = m74329a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM74329a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.widget.NoteCreateDialog$m */
    public interface InterfaceC18840m {
        /* renamed from: a */
        void mo68444a(ForwardHistory forwardHistory);

        /* renamed from: b */
        void mo68445b();

        /* renamed from: c */
        void mo68446c();

        /* renamed from: d */
        void mo68447d();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.widget.NoteCreateDialog$n */
    public class C18841n extends BaseAdapter {

        /* renamed from: a */
        public List<ForwardHistory> f68695a;

        /* renamed from: b */
        public Context f68696b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.note.widget.NoteCreateDialog$n$a */
        public class a {

            /* renamed from: a */
            public ImageView f68698a;

            /* renamed from: b */
            public TextView f68699b;

            /* renamed from: c */
            public TextView f68700c;

            /* renamed from: d */
            public TextView f68701d;

            public a() {
            }
        }

        @Override // android.widget.Adapter
        public long getItemId(int position) {
            return position;
        }

        public C18841n(List<ForwardHistory> list, Context context) {
            this.f68695a = list;
            this.f68696b = context;
        }

        @Override // android.widget.Adapter
        public int getCount() {
            List<ForwardHistory> list = this.f68695a;
            if (list == null) {
                return 0;
            }
            return list.size();
        }

        @Override // android.widget.Adapter
        public Object getItem(int position) {
            List<ForwardHistory> list = this.f68695a;
            if (list == null) {
                return null;
            }
            return list.get(position);
        }

        @Override // android.widget.Adapter
        public View getView(int i11, View view, ViewGroup viewGroup) {
            a aVar = new a();
            String string = null;
            strArrSplit = null;
            String[] strArrSplit = null;
            View viewInflate = LayoutInflater.from(this.f68696b).inflate(C8207R.layout.select_group_note_recent_item, (ViewGroup) null);
            aVar.f68700c = (TextView) viewInflate.findViewById(C8207R.id.tvType);
            aVar.f68699b = (TextView) viewInflate.findViewById(C8207R.id.tvName);
            aVar.f68701d = (TextView) viewInflate.findViewById(C8207R.id.tvDescription);
            aVar.f68698a = (ImageView) viewInflate.findViewById(C8207R.id.ivIcon);
            ForwardHistory forwardHistory = this.f68695a.get(i11);
            if (forwardHistory.getTargetType() == 1) {
                aVar.f68700c.setText("[小组]");
                Group group = forwardHistory.getGroup();
                if (!TextUtils.isEmpty(group.getName())) {
                    aVar.f68699b.setText(group.getName());
                }
                aVar.f68698a.setImageResource(0);
                aVar.f68701d.setVisibility(8);
                return viewInflate;
            }
            if (forwardHistory.getTargetType() == 2) {
                NoteBook noteBook = forwardHistory.getNoteBook();
                aVar.f68700c.setText("[" + viewGroup.getContext().getString(C8207R.string.tab_note) + "]");
                String puid = "";
                if (TextUtils.isEmpty(noteBook.getName())) {
                    if (TextUtils.isEmpty(noteBook.getCid()) || TextUtils.equals(noteBook.getCid(), "-1")) {
                        aVar.f68699b.setText(this.f68696b.getString(C8207R.string.note_root));
                    } else {
                        aVar.f68699b.setText("");
                    }
                } else if (TextUtils.isEmpty(noteBook.getCid()) || TextUtils.equals(noteBook.getCid(), "-1")) {
                    aVar.f68699b.setText(this.f68696b.getString(C8207R.string.note_root));
                } else {
                    aVar.f68699b.setText(noteBook.getName());
                }
                aVar.f68701d.setVisibility(0);
                String string2 = this.f68696b.getString(C8207R.string.note_private);
                int i12 = C25727R.drawable.ic_folder_private_36dp;
                if (noteBook.getOpenedState() == 1) {
                    i12 = C25727R.drawable.ic_cloud_share_folder_36dp;
                    string = this.f68696b.getString(C8207R.string.note_SharewithFriends);
                } else {
                    if (noteBook.getOpenedState() == 2) {
                        i12 = C25727R.drawable.ic_cloud_share_folder_36dp;
                        string2 = this.f68696b.getString(C8207R.string.note_SharewithsomeFriends);
                        String introduce = noteBook.getIntroduce();
                        if (TextUtils.isEmpty(introduce)) {
                            String friendsGroupIds = noteBook.getFriendsGroupIds();
                            NoteCreateDialog.this.m74313l(noteBook.getGroupInfos());
                            if (friendsGroupIds != null && !TextUtils.isEmpty(friendsGroupIds)) {
                                strArrSplit = friendsGroupIds.split(",");
                            }
                            String strM98801S = NoteCreateDialog.this.f68673i.m98801S(strArrSplit, NoteCreateDialog.this.f68671g);
                            if (!TextUtils.isEmpty(strM98801S)) {
                                string2 = this.f68696b.getString(C8207R.string.note_Share_to) + strM98801S;
                            }
                        } else {
                            string2 = this.f68696b.getString(C8207R.string.note_Share_to) + introduce;
                        }
                    } else if (noteBook.getOpenedState() == 3) {
                        i12 = C25727R.drawable.ic_cloud_share_folder_36dp;
                        string = this.f68696b.getString(C8207R.string.note_SharewithPublic);
                    } else if (noteBook.getOpenedState() < 0) {
                        aVar.f68701d.setVisibility(8);
                    }
                    string = string2;
                }
                if (noteBook.getCategory() == 6 && noteBook.getParent() != null && noteBook.getParent().getCategory() == 5) {
                    NoteBook parent = noteBook.getParent();
                    aVar.f68699b.setText(parent.getName());
                    if (TextUtils.isEmpty(parent.getAuthorName()) && !TextUtils.isEmpty(parent.getTag())) {
                        try {
                            parent.setAuthorName(new JSONObject(parent.getTag()).optString(C17342n.f61919C, ""));
                        } catch (JSONException e11) {
                            e11.printStackTrace();
                        }
                    }
                    if (!TextUtils.isEmpty(parent.getAuthorName())) {
                        puid = parent.getAuthorName();
                    } else if (TextUtils.equals(noteBook.getCreaterPuid(), AccountManager.m97946E().m97969F().getPuid())) {
                        puid = AccountManager.m97946E().m97969F().getPuid();
                    }
                    if (TextUtils.isEmpty(parent.getLogo())) {
                        aVar.f68698a.setImageResource(C8207R.drawable.icon_note_heji_default_logo);
                    } else {
                        C26119y.m106942q(this.f68696b, parent.getLogo(), aVar.f68698a, C8207R.drawable.icon_note_heji_default_logo);
                    }
                    aVar.f68701d.setText(puid);
                } else {
                    if (noteBook.getCategory() != 5) {
                        aVar.f68698a.setImageResource(i12);
                    } else {
                        if (TextUtils.isEmpty(noteBook.getAuthorName()) && !TextUtils.isEmpty(noteBook.getTag())) {
                            try {
                                noteBook.setAuthorName(new JSONObject(noteBook.getTag()).optString(C17342n.f61919C, ""));
                            } catch (JSONException e12) {
                                e12.printStackTrace();
                            }
                        }
                        if (!TextUtils.isEmpty(noteBook.getAuthorName())) {
                            string = noteBook.getAuthorName();
                        } else if (TextUtils.equals(noteBook.getCreaterPuid(), AccountManager.m97946E().m97969F().getPuid())) {
                            string = AccountManager.m97946E().m97969F().getName();
                        }
                        if (TextUtils.isEmpty(noteBook.getLogo())) {
                            aVar.f68698a.setImageResource(C8207R.drawable.icon_note_heji_default_logo);
                        } else {
                            C26119y.m106942q(this.f68696b, noteBook.getLogo(), aVar.f68698a, C8207R.drawable.icon_note_heji_default_logo);
                        }
                    }
                    aVar.f68701d.setText(string);
                }
            }
            return viewInflate;
        }
    }

    /* renamed from: r */
    public void m74318r(String noteBookCid) {
        this.f68674j = 2;
        if (TextUtils.isEmpty(noteBookCid) || TextUtils.equals(noteBookCid, "-1")) {
            this.f68675k = "";
        } else {
            this.f68675k = noteBookCid;
        }
    }

    /* renamed from: j */
    public void m74311j() {
        LifecycleOwner lifecycleOwner = this.f68676l;
        if (lifecycleOwner == null) {
            lifecycleOwner = this.f68677m;
        }
        m74312k(lifecycleOwner, new C18828a());
    }

    /* renamed from: k */
    public void m74312k(LifecycleOwner owner, Observer<TDataList<NoteBook>> observer) {
        if (owner == null) {
            return;
        }
        C18590h.m73077b(owner, observer);
    }

    /* renamed from: l */
    public void m74313l(String groupNames) {
        this.f68671g.clear();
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
                        this.f68671g.add(group);
                    }
                }
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: m */
    public final int m74314m() {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        getWindow().getWindowManager().getDefaultDisplay().getRealMetrics(displayMetrics);
        return displayMetrics.heightPixels;
    }

    /* renamed from: p */
    public void m74316p() {
        List<ForwardHistory> list;
        if (this.f68681q || (list = this.f68679o) == null || list.isEmpty()) {
            return;
        }
        int i11 = 0;
        while (i11 < this.f68679o.size()) {
            ForwardHistory forwardHistory = this.f68679o.get(i11);
            if (forwardHistory != null && forwardHistory.getTargetType() == 2) {
                NoteBook noteBook = forwardHistory.getNoteBook();
                if (noteBook != null && (noteBook.getCategory() == 5 || noteBook.getCategory() == 6)) {
                    this.f68679o.remove(i11);
                } else if (noteBook != null && noteBook.getParent() != null && noteBook.getParent().getCategory() == 5) {
                    this.f68679o.remove(i11);
                }
                i11--;
            }
            i11++;
        }
    }

    /* renamed from: q */
    public void m74317q(boolean canSelectHeji) {
        this.f68681q = canSelectHeji;
    }

    /* renamed from: t */
    public void m74320t(InterfaceC18840m listener) {
        this.f68672h = listener;
    }

    /* renamed from: u */
    public final void m74321u() {
        this.f68666b.setOnItemClickListener(new C18831d());
        this.f68670f.setOnClickListener(new ViewOnClickListenerC18832e());
        this.f68680p.setOnClickListener(new ViewOnClickListenerC18833f());
        this.f68667c.setOnClickListener(new ViewOnClickListenerC18834g());
        this.f68668d.setOnClickListener(new ViewOnClickListenerC18835h());
    }

    public NoteCreateDialog(@NonNull Context context, int themeResId, Fragment fragment, FragmentActivity fragmentActivity) {
        super(context, themeResId);
        this.f68671g = new ArrayList();
        this.f68679o = new ArrayList();
        this.f68681q = true;
        this.f68676l = fragment;
        this.f68677m = fragmentActivity;
    }

    /* renamed from: n */
    private void m74309n() {
        InterfaceC40497b interfaceC40497bMo31222a = C40496a.m164886b().mo31222a(new C18837j());
        LifecycleOwner lifecycleOwner = this.f68676l;
        if (lifecycleOwner == null) {
            lifecycleOwner = this.f68677m;
        }
        interfaceC40497bMo31222a.mo31204a(lifecycleOwner, new C18836i());
    }

    /* renamed from: i */
    public void m74310i(List<NoteBook> bookList) {
        InterfaceC40497b interfaceC40497bMo31222a = C40496a.m164886b().mo31222a(new C18830c(bookList));
        LifecycleOwner lifecycleOwner = this.f68676l;
        if (lifecycleOwner == null) {
            lifecycleOwner = this.f68677m;
        }
        interfaceC40497bMo31222a.mo31204a(lifecycleOwner, new C18829b());
    }

    /* renamed from: o */
    public void m74315o() {
        InterfaceC40497b interfaceC40497bMo31222a = C40496a.m164886b().mo31222a(new C18839l());
        LifecycleOwner lifecycleOwner = this.f68676l;
        if (lifecycleOwner == null) {
            lifecycleOwner = this.f68677m;
        }
        interfaceC40497bMo31222a.mo31204a(lifecycleOwner, new C18838k());
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.select_group_note_pop);
        this.f68666b = (ListView) findViewById(C8207R.id.lvRecent);
        View viewInflate = LayoutInflater.from(getContext()).inflate(C8207R.layout.select_group_note_recent_header, (ViewGroup) null);
        View viewFindViewById = findViewById(C8207R.id.rl_new_heji);
        this.f68680p = viewFindViewById;
        viewFindViewById.setBackgroundColor(getContext().getResources().getColor(C8207R.color.white));
        this.f68667c = viewInflate.findViewById(C8207R.id.rlNote);
        this.f68668d = viewInflate.findViewById(C8207R.id.rlGroup);
        this.f68669e = (TextView) viewInflate.findViewById(C8207R.id.tvHead);
        this.f68670f = findViewById(C8207R.id.llcontainer);
        this.f68673i = C24207u.m98746M(getContext());
        if (this.f68678n == null) {
            this.f68678n = new C18841n(this.f68679o, getContext());
        }
        if (this.f68681q) {
            this.f68680p.setVisibility(0);
        } else {
            this.f68680p.setVisibility(8);
        }
        this.f68666b.addHeaderView(viewInflate);
        this.f68666b.setAdapter((ListAdapter) this.f68678n);
        m74309n();
        m74321u();
    }

    /* renamed from: s */
    public final void m74319s(WindowManager.LayoutParams lp2, int y11) {
        int height = C6515e.m23597b(getWindow().getWindowManager()).getHeight();
        if (Build.VERSION.SDK_INT >= 30) {
            lp2.height = (height - y11) + C6515e.m23599d(getContext());
        } else {
            lp2.height = height - y11;
        }
    }

    /* renamed from: v */
    public void m74322v(int x11, int y11) {
        Window window = getWindow();
        window.setDimAmount(0.0f);
        WindowManager.LayoutParams attributes = window.getAttributes();
        window.setGravity(48);
        attributes.width = -1;
        attributes.height = m74314m() - y11;
        attributes.x = x11;
        attributes.y = y11;
        window.setAttributes(attributes);
        show();
    }
}
