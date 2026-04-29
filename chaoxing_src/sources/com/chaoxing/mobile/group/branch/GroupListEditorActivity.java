package com.chaoxing.mobile.group.branch;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.widget.ActionView;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.fanya.view.WheelView;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.branch.GroupListAdapter;
import com.chaoxing.mobile.group.viewmodel.GroupListEditorViewModel;
import com.chaoxing.mobile.resource.C21091c;
import com.fanzhou.loader.SimpleData;
import com.fanzhou.util.C26117w;
import com.mobeta.android.dslv.DragSortListView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import de.C32518b;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import jm.C35164d;
import org.json.JSONArray;
import org.json.JSONObject;
import p1119yd.C41628a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class GroupListEditorActivity extends BaseActivity implements View.OnClickListener, AdapterView.OnItemClickListener, DragSortListView.InterfaceC29071j, GroupListAdapter.InterfaceC13766y, GroupListAdapter.InterfaceC13765x, GroupListAdapter.InterfaceC13736a0 {

    /* renamed from: F */
    public static final String f47147F = "option";

    /* renamed from: G */
    public static final String f47148G = "editArea";

    /* renamed from: H */
    public static final String f47149H = "move";

    /* renamed from: I */
    public static final String f47150I = "edit";

    /* renamed from: J */
    public static final int f47151J = 0;

    /* renamed from: K */
    public static final int f47152K = 1;

    /* renamed from: L */
    public static final int f47153L = 36912;

    /* renamed from: M */
    public static final int f47154M = 36913;

    /* renamed from: N */
    public static final int f47155N = 36914;

    /* renamed from: C */
    public Group f47158C;

    /* renamed from: E */
    public View f47160E;

    /* renamed from: a */
    public String f47161a;

    /* renamed from: b */
    public int f47162b;

    /* renamed from: c */
    public Group f47163c;

    /* renamed from: d */
    public Group f47164d;

    /* renamed from: g */
    public CToolbar f47167g;

    /* renamed from: h */
    public ActionView f47168h;

    /* renamed from: i */
    public ActionView f47169i;

    /* renamed from: j */
    public AppCompatTextView f47170j;

    /* renamed from: k */
    public ActionView f47171k;

    /* renamed from: l */
    public DragSortListView f47172l;

    /* renamed from: n */
    public GroupListAdapter f47174n;

    /* renamed from: o */
    public View f47175o;

    /* renamed from: p */
    public View f47176p;

    /* renamed from: q */
    public View f47177q;

    /* renamed from: r */
    public Button f47178r;

    /* renamed from: s */
    public Button f47179s;

    /* renamed from: u */
    public boolean f47181u;

    /* renamed from: v */
    public boolean f47182v;

    /* renamed from: w */
    public boolean f47183w;

    /* renamed from: y */
    public TextView f47185y;

    /* renamed from: z */
    public GroupListEditorViewModel f47186z;

    /* renamed from: e */
    public Map<Long, Integer> f47165e = new HashMap();

    /* renamed from: f */
    public List<Group> f47166f = new ArrayList();

    /* renamed from: m */
    public List<Group> f47173m = new ArrayList();

    /* renamed from: t */
    public List<Group> f47180t = new ArrayList();

    /* renamed from: x */
    public List<Group> f47184x = new ArrayList();

    /* renamed from: A */
    public int f47156A = -1;

    /* renamed from: B */
    public int f47157B = -1;

    /* renamed from: D */
    public CToolbar.InterfaceC8173c f47159D = new C13768a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.GroupListEditorActivity$a */
    public class C13768a implements CToolbar.InterfaceC8173c {
        public C13768a() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View view) {
            if (view == GroupListEditorActivity.this.f47168h) {
                GroupListEditorActivity.this.onBackPressed();
                return;
            }
            if (view == GroupListEditorActivity.this.f47169i) {
                GroupListEditorActivity.this.m52875X5();
                return;
            }
            if (view == GroupListEditorActivity.this.f47171k) {
                if (GroupListEditorActivity.this.m52887G5()) {
                    GroupListEditorActivity.this.m52893P5();
                } else if (GroupListEditorActivity.this.m52886F5()) {
                    GroupListEditorActivity.this.m52877a6();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.GroupListEditorActivity$b */
    public class C13769b implements Observer<C32518b<SimpleData>> {
        public C13769b() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<SimpleData> response) {
            if (response.m132375f()) {
                GroupListEditorActivity.this.f47175o.setVisibility(0);
                GroupListEditorActivity.this.f47171k.setEnabled(false);
                return;
            }
            GroupListEditorActivity.this.f47175o.setVisibility(8);
            GroupListEditorActivity.this.f47171k.setEnabled(true);
            if (response.m132376g()) {
                GroupListEditorActivity.this.m52910x5(response.f125855c);
            } else if (response.m132373d()) {
                C6518a.m23606k(GroupListEditorActivity.this, C41628a.m168537a(response.f125856d)).m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.GroupListEditorActivity$c */
    public class RunnableC13770c implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC13770c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            GroupListEditorActivity.this.m52890K5();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.GroupListEditorActivity$d */
    public class C13771d extends ClickableSpan {
        public C13771d() {
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            NBSActionInstrumentation.onClickEventEnter(widget);
            GroupListEditorActivity.this.m52893P5();
            NBSActionInstrumentation.onClickEventExit();
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds2) {
            super.updateDrawState(ds2);
            ds2.setColor(Color.parseColor("#0099ff"));
            ds2.setUnderlineText(false);
        }
    }

    /* renamed from: I5 */
    public final boolean m52889I5(Group group1, Group group2) {
        if (group1 != null && group2 != null) {
            if (!C26117w.m106865q(group1.getId()) && !C26117w.m106865q(group2.getId())) {
                return C26117w.m106852d(group1.getId(), group2.getId());
            }
            if (!C26117w.m106865q(group1.getBbsid()) && !C26117w.m106865q(group2.getBbsid())) {
                return C26117w.m106852d(group1.getBbsid(), group2.getBbsid());
            }
            if (C26117w.m106852d(group1.getName(), group2.getName()) && group1.getIsFolder() == group2.getIsFolder()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: b6 */
    public final void m52900b6() {
        for (int i11 = 0; i11 < this.f47173m.size(); i11++) {
            if (C21091c.m83163b(this.f47173m.get(i11))) {
                C21091c.m83165d(this, i11);
            }
        }
    }

    /* renamed from: A5 */
    private void m52867A5() {
        if (this.f47172l.m116595k0()) {
            View viewInflate = LayoutInflater.from(this).inflate(C8207R.layout.layout_editor_top_group_header, (ViewGroup) null);
            this.f47160E = viewInflate;
            this.f47172l.addHeaderView(viewInflate);
        }
    }

    /* renamed from: E5 */
    private void m52868E5() {
        CToolbar cToolbar = (CToolbar) findViewById(C8207R.id.toolbar);
        this.f47167g = cToolbar;
        cToolbar.setOnActionClickListener(this.f47159D);
        this.f47168h = this.f47167g.getLeftAction();
        this.f47169i = this.f47167g.getLeftAction2();
        this.f47170j = this.f47167g.getTitleView();
        this.f47171k = this.f47167g.getRightAction();
    }

    /* renamed from: J5 */
    private boolean m52869J5() {
        if (this.f47173m.isEmpty()) {
            return false;
        }
        for (Group group : this.f47173m) {
            for (Group group2 : this.f47184x) {
                boolean z11 = !C26117w.m106865q(group2.getId()) && C26117w.m106852d(group2.getId(), group.getId());
                boolean z12 = !C26117w.m106865q(group2.getBbsid()) && C26117w.m106852d(group2.getBbsid(), group.getBbsid());
                if (z11 || z12 || C21091c.m83163b(group)) {
                    break;
                }
            }
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a6 */
    public void m52877a6() {
        this.f47171k.setEnabled(false);
        if (!m52888H5()) {
            onBackPressed();
            return;
        }
        try {
            m52900b6();
            JSONArray jSONArray = new JSONArray();
            ArrayList arrayList = new ArrayList();
            for (Group group : this.f47173m) {
                if (group.getTop() == 1) {
                    arrayList.add(group);
                }
            }
            for (Group group2 : this.f47173m) {
                if (group2.getTop() != 1) {
                    C21091c.m83163b(group2);
                }
            }
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                Group group3 = (Group) arrayList.get(i11);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("id", group3.getId());
                jSONObject.put("isFolder", group3.getIsFolder());
                jSONObject.put("sort", i11);
                jSONArray.put(jSONObject);
            }
            this.f47186z.m61603b(jSONArray.toString()).observe(this, new Observer() { // from class: com.chaoxing.mobile.group.branch.e
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    GroupListEditorActivity.m52870T4(this.f48411a, (C32518b) obj);
                }
            });
        } catch (Exception e11) {
            e11.printStackTrace();
            onBackPressed();
        }
    }

    @Override // com.chaoxing.mobile.group.branch.GroupListAdapter.InterfaceC13766y
    /* renamed from: E */
    public void mo52855E(Group item, boolean checked) {
        if (checked) {
            this.f47184x.add(item);
            if (item == null || item.getIsFolder() != 1) {
                C35164d.m139651a(1);
            } else {
                C35164d.m139654d(1);
            }
        } else {
            Iterator<Group> it = this.f47184x.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (C26117w.m106852d(it.next().getId(), item.getId())) {
                    it.remove();
                    break;
                }
            }
        }
        m52896U5();
        m52872V5();
    }

    /* renamed from: F5 */
    public final boolean m52886F5() {
        return C26117w.m106852d(this.f47161a, "edit");
    }

    /* renamed from: G5 */
    public final boolean m52887G5() {
        return C26117w.m106852d(this.f47161a, "move");
    }

    /* renamed from: H5 */
    public final boolean m52888H5() {
        return this.f47182v;
    }

    /* renamed from: K5 */
    public final void m52890K5() {
        if (this.f47158C == null || this.f47173m.isEmpty()) {
            return;
        }
        int i11 = this.f47157B;
        if (i11 >= 0 && i11 < this.f47173m.size() && m52889I5(this.f47173m.get(this.f47157B), this.f47158C)) {
            m52897W5();
            return;
        }
        for (int i12 = 0; i12 < this.f47173m.size(); i12++) {
            if (m52889I5(this.f47173m.get(i12), this.f47158C)) {
                this.f47157B = i12;
                m52897W5();
                return;
            }
        }
    }

    /* renamed from: L5 */
    public final void m52891L5() {
        Intent intent = new Intent();
        Bundle bundle = new Bundle();
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        arrayList.addAll(this.f47180t);
        bundle.putParcelableArrayList("newFolderList", arrayList);
        bundle.putBoolean("moved", this.f47181u);
        intent.putExtra("result", bundle);
        setResult(-1, intent);
        finish();
    }

    /* renamed from: O5 */
    public final void m52892O5(Group folder) {
        String str = "";
        String str2 = str;
        for (int i11 = 0; i11 < this.f47166f.size(); i11++) {
            try {
                Group group = this.f47166f.get(i11);
                if (group.getIsFolder() == 1) {
                    str2 = "".equals(str2) ? str2 + group.getId() : str2 + "," + group.getId();
                } else if ("".equals(str)) {
                    str = str + group.getId();
                } else {
                    str = str + "," + group.getId();
                }
            } catch (Exception e11) {
                e11.printStackTrace();
                return;
            }
        }
        this.f47186z.m61602a(str, str2, folder.getId()).observe(this, new C13769b());
    }

    /* renamed from: P5 */
    public final void m52893P5() {
        startActivityForResult(GroupFolderEditorActivity.m52717j5(this, this.f47164d), 36912);
    }

    /* renamed from: R5 */
    public final void m52894R5(Group folder) {
        int firstVisiblePosition = this.f47172l.getFirstVisiblePosition();
        this.f47164d = folder;
        if (folder.getList() == null) {
            folder.setList(new ArrayList());
        }
        this.f47173m.clear();
        if (m52887G5()) {
            for (Group group : folder.getList()) {
                if (group.getIsFolder() == 1) {
                    this.f47173m.add(group);
                }
            }
            if (!this.f47164d.getId().equals(this.f47163c.getId())) {
                Group group2 = new Group();
                group2.setId(this.f47164d.getId());
                group2.setList(this.f47164d.getList());
                group2.setFolderId(this.f47164d.getFolderId());
                group2.setIsFolder(this.f47164d.getIsFolder());
                group2.setName(this.f47164d.getName());
                this.f47173m.add(0, group2);
            } else if (C14125v.m54288c(this.f47164d) == 0) {
                this.f47173m.add(0, m52906t5());
                m52905s5();
            }
        } else if (m52886F5()) {
            for (Group group3 : folder.getList()) {
                if (group3.getIsFolder() == 1 || group3.getIsFolder() == 0) {
                    if (this.f47162b == 1) {
                        if (group3.getTop() == 1) {
                            this.f47156A++;
                        }
                        this.f47173m.add(group3);
                    } else {
                        if (group3.getTop() == 1) {
                            this.f47156A++;
                        }
                        this.f47173m.add(group3);
                    }
                }
            }
        }
        this.f47174n.notifyDataSetChanged();
        m52905s5();
        if (this.f47158C == null || !m52886F5()) {
            Integer num = this.f47165e.get(Long.valueOf(C14125v.m54288c(this.f47164d)));
            if (num != null && num.intValue() != firstVisiblePosition) {
                this.f47172l.setSelection(num.intValue());
            }
        } else {
            this.f47172l.post(new RunnableC13770c());
        }
        m52872V5();
    }

    /* renamed from: T5 */
    public final void m52895T5(Group folder, boolean back) {
        if (this.f47164d == null) {
            this.f47164d = folder;
        }
        if (back) {
            this.f47165e.remove(Long.valueOf(C14125v.m54288c(this.f47164d)));
        } else {
            this.f47165e.put(Long.valueOf(C14125v.m54288c(this.f47164d)), Integer.valueOf(this.f47172l.getFirstVisiblePosition()));
        }
        m52894R5(folder);
    }

    @Override // com.mobeta.android.dslv.DragSortListView.InterfaceC29071j
    /* renamed from: U */
    public void mo27104U(int from, int to2) {
        if (from == to2) {
            return;
        }
        if (!this.f47182v) {
            this.f47182v = true;
            m52872V5();
        }
        int i11 = this.f47156A;
        if (i11 - 1 < to2) {
            List<Group> list = this.f47173m;
            list.add(i11, list.remove(from));
        } else {
            List<Group> list2 = this.f47173m;
            list2.add(to2, list2.remove(from));
        }
        this.f47174n.notifyDataSetChanged();
    }

    /* renamed from: W5 */
    public final void m52897W5() {
        int i11 = this.f47157B;
        if (i11 < 0 || i11 >= this.f47173m.size()) {
            return;
        }
        Group group = this.f47173m.get(this.f47157B);
        if (!this.f47184x.contains(group)) {
            this.f47184x.add(group);
            this.f47174n.notifyDataSetChanged();
            m52896U5();
            m52872V5();
        }
        int headerViewsCount = this.f47157B + this.f47172l.getHeaderViewsCount();
        if (headerViewsCount >= 0 && headerViewsCount < this.f47172l.getCount()) {
            int firstVisiblePosition = this.f47172l.getFirstVisiblePosition();
            int lastVisiblePosition = this.f47172l.getLastVisiblePosition();
            int i12 = (lastVisiblePosition - firstVisiblePosition) + 1;
            if (headerViewsCount < firstVisiblePosition || headerViewsCount > lastVisiblePosition) {
                this.f47172l.smoothScrollToPosition(Math.max(0, headerViewsCount + (i12 / 2)));
            } else {
                this.f47172l.smoothScrollToPosition(headerViewsCount);
            }
        }
        this.f47157B = -1;
        this.f47158C = null;
    }

    /* renamed from: j5 */
    public final void m52901j5() {
        m52895T5(this.f47164d.getParent(), true);
    }

    /* renamed from: n5 */
    public final boolean m52903n5() {
        return !this.f47184x.isEmpty();
    }

    /* renamed from: q5 */
    public final boolean m52904q5(Group folder) {
        for (Group group : this.f47166f) {
            if (C26117w.m106852d(group.getFolderId() + "", folder.getId())) {
                return false;
            }
            if (group.getIsFolder() == 1 && C26117w.m106852d(group.getId(), folder.getId())) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: s5 */
    public final void m52905s5() {
        View view;
        if (this.f47173m.size() < 1) {
            String string = getString(C8207R.string.topiclist_createfolder);
            String string2 = getString(C8207R.string.topiclist_createfolder_tag);
            int iIndexOf = string.indexOf(string2);
            SpannableString spannableString = new SpannableString(string);
            spannableString.setSpan(new C13771d(), iIndexOf, string2.length() + iIndexOf, 33);
            this.f47185y.setText(spannableString);
            this.f47185y.setMovementMethod(LinkMovementMethod.getInstance());
            this.f47185y.setVisibility(0);
            View view2 = this.f47160E;
            if (view2 != null) {
                this.f47172l.removeHeaderView(view2);
                return;
            }
            return;
        }
        this.f47185y.setVisibility(8);
        this.f47156A = -1;
        List<Group> list = this.f47173m;
        if (list != null && list.size() > 0) {
            for (Group group : this.f47173m) {
                if (group.getIsFolder() == 1 || group.getIsFolder() == 0) {
                    if (this.f47162b == 1) {
                        if (group.getTop() == 1) {
                            this.f47156A++;
                        }
                    } else if (group.getTop() == 1) {
                        this.f47156A++;
                    }
                }
            }
        }
        if (this.f47156A >= 0 || (view = this.f47160E) == null) {
            return;
        }
        this.f47172l.removeHeaderView(view);
    }

    /* renamed from: t5 */
    public final Group m52906t5() {
        Group group = new Group();
        group.setIsFolder(1);
        group.setId("0");
        group.setFolderId(0L);
        group.setName(getString(C8207R.string.comment_root_folder));
        group.setList(new ArrayList());
        return group;
    }

    /* renamed from: u5 */
    public final void m52907u5() {
        Intent intent = new Intent();
        Bundle bundle = new Bundle();
        bundle.putBoolean("changed", this.f47183w);
        intent.putExtra("result", bundle);
        setResult(-1, intent);
        finish();
    }

    @Override // com.chaoxing.mobile.group.branch.GroupListAdapter.InterfaceC13736a0
    /* renamed from: w0 */
    public boolean mo52776w0(Group group) {
        return !this.f47164d.getId().equals(group.getId());
    }

    /* renamed from: w5 */
    public final List<Group> m52909w5(List<GroupId> groupIdList) {
        ArrayList arrayList = new ArrayList();
        if (groupIdList != null) {
            Iterator<GroupId> it = groupIdList.iterator();
            while (it.hasNext()) {
                Group groupM52908v5 = m52908v5(it.next().getId());
                if (groupM52908v5 != null) {
                    if (groupM52908v5.getIsFolder() == 1 && groupM52908v5.getParent() != null && !C26117w.m106867s(groupM52908v5.getParent().getId())) {
                        groupM52908v5.setFolderId(Long.parseLong(groupM52908v5.getParent().getId()));
                    }
                    arrayList.add(groupM52908v5);
                }
            }
        }
        return arrayList;
    }

    /* renamed from: x5 */
    public final void m52910x5(SimpleData data) {
        if (data != null) {
            if (data.getResult() == 1) {
                this.f47181u = true;
                m52891L5();
                m52872V5();
            }
            C6518a.m23606k(this, data.getResult() == 1 ? data.getMsg() : data.getErrorMsg()).m23623s();
        }
    }

    /* renamed from: y5 */
    public final void m52911y5(SimpleData data) {
        if (data != null) {
            if (data.getResult() == 1) {
                this.f47183w = true;
                m52907u5();
            }
            C6518a.m23606k(this, data.getResult() == 1 ? data.getMsg() : data.getErrorMsg()).m23623s();
        }
    }

    @Override // com.chaoxing.mobile.group.branch.GroupListAdapter.InterfaceC13766y
    /* renamed from: z */
    public boolean mo52856z(Group item) {
        Iterator<Group> it = this.f47184x.iterator();
        while (it.hasNext()) {
            if (C26117w.m106852d(it.next().getId(), item.getId())) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: T4 */
    public static /* synthetic */ void m52870T4(GroupListEditorActivity groupListEditorActivity, C32518b c32518b) {
        groupListEditorActivity.getClass();
        if (c32518b.m132375f()) {
            groupListEditorActivity.f47175o.setVisibility(0);
            return;
        }
        groupListEditorActivity.f47171k.setEnabled(true);
        groupListEditorActivity.f47175o.setVisibility(8);
        if (c32518b.m132376g()) {
            groupListEditorActivity.m52911y5((SimpleData) c32518b.f125855c);
        } else if (c32518b.m132373d()) {
            C6518a.m23606k(groupListEditorActivity, C41628a.m168537a(c32518b.f125856d)).m23623s();
        }
    }

    /* renamed from: V5 */
    private void m52872V5() {
        View view;
        if (m52887G5()) {
            this.f47171k.setText("");
            this.f47171k.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.note_create_folder, 0, 0, 0);
            this.f47171k.setVisibility(0);
        } else if (m52886F5()) {
            if (m52869J5()) {
                if (this.f47184x.isEmpty()) {
                    this.f47169i.setText(getString(C8207R.string.grouplist_SelectAll));
                    this.f47169i.setTextColor(-6710887);
                    this.f47169i.setEnabled(false);
                } else {
                    this.f47169i.setText(getString(C8207R.string.grouplist_CancelAll));
                    this.f47169i.setTextColor(-16737793);
                    this.f47169i.setEnabled(true);
                }
            } else {
                this.f47169i.setText(getString(C8207R.string.grouplist_SelectAll));
                this.f47169i.setTextColor(-16737793);
                this.f47169i.setEnabled(true);
            }
            this.f47169i.setVisibility(8);
            this.f47171k.setText(getResources().getString(C8207R.string.topiclist_code_Sure));
            this.f47171k.setTextColor(Color.parseColor(WheelView.f45509w));
            if (m52888H5()) {
                this.f47171k.setVisibility(0);
            } else {
                this.f47171k.setVisibility(8);
            }
        }
        this.f47169i.setVisibility(8);
        if (this.f47156A < 0 && (view = this.f47160E) != null) {
            this.f47172l.removeHeaderView(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: X5 */
    public void m52875X5() {
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        if (m52869J5()) {
            for (Group group : this.f47173m) {
                for (int i11 = 0; i11 < this.f47184x.size(); i11++) {
                    Group group2 = this.f47184x.get(i11);
                    if (!C26117w.m106865q(group2.getId()) && C26117w.m106852d(group2.getId(), group.getId())) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    if (!C26117w.m106865q(group2.getBbsid()) && C26117w.m106852d(group2.getBbsid(), group.getBbsid())) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    if (z13 || z14) {
                        this.f47184x.remove(i11);
                        break;
                    }
                }
            }
        } else {
            for (Group group3 : this.f47173m) {
                Iterator<Group> it = this.f47184x.iterator();
                while (true) {
                    if (it.hasNext()) {
                        Group next = it.next();
                        if (!C26117w.m106865q(next.getId()) && C26117w.m106852d(next.getId(), group3.getId())) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (!C26117w.m106865q(next.getBbsid()) && C26117w.m106852d(next.getBbsid(), group3.getBbsid())) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        if (z11 || z12 || C21091c.m83163b(group3)) {
                            break;
                        }
                    } else {
                        this.f47184x.add(group3);
                        break;
                    }
                }
            }
        }
        this.f47174n.notifyDataSetChanged();
        m52896U5();
        m52872V5();
    }

    private void initView() {
        m52868E5();
        if (m52887G5()) {
            this.f47170j.setText(getString(C8207R.string.sub_moveToFolder));
        } else if (m52886F5()) {
            this.f47170j.setText(getString(C8207R.string.menu_group_list_edit));
        }
        this.f47172l = (DragSortListView) findViewById(C8207R.id.lv_group);
        m52898Y5();
        m52867A5();
        GroupListAdapter groupListAdapter = new GroupListAdapter(this, this.f47173m);
        this.f47174n = groupListAdapter;
        groupListAdapter.m52765q(1);
        this.f47174n.m52748M(this.f47172l.m116595k0());
        this.f47174n.m52745J(false);
        this.f47174n.m52747L(false);
        this.f47174n.m52774z(this);
        this.f47172l.setOnItemClickListener(this);
        this.f47174n.m52744I(true);
        if (m52886F5()) {
            if (this.f47172l.m116595k0()) {
                this.f47174n.m52764p(1);
            } else {
                this.f47174n.m52764p(0);
            }
        }
        this.f47174n.m52754f(this);
        this.f47172l.setAdapter((ListAdapter) this.f47174n);
        this.f47175o = findViewById(C8207R.id.loading);
        this.f47176p = findViewById(C8207R.id.option_bar);
        this.f47177q = findViewById(C8207R.id.edit_toolbar);
        m52899Z5();
        Button button = (Button) findViewById(C8207R.id.btn_move);
        this.f47178r = button;
        button.setOnClickListener(this);
        m52896U5();
        this.f47179s = (Button) findViewById(C8207R.id.btn_delete);
        TextView textView = (TextView) findViewById(C8207R.id.tvEmptyTag);
        this.f47185y = textView;
        textView.setVisibility(8);
    }

    /* renamed from: C5 */
    public final void m52885C5() {
        this.f47163c = GroupManager.m53096a0();
        this.f47163c.getList().addAll(GroupManager.m53092I(this).m53121P().getList());
        if (this.f47163c.getList() == null) {
            this.f47163c.setList(new ArrayList());
        }
    }

    @Override // com.chaoxing.mobile.group.branch.GroupListAdapter.InterfaceC13736a0
    /* renamed from: D */
    public void mo52775D(Group group) {
        m52894R5(group);
    }

    /* renamed from: U5 */
    public final void m52896U5() {
        if (m52903n5()) {
            this.f47178r.setTextColor(-1);
            this.f47177q.setBackgroundColor(Color.parseColor("#3e9cfa"));
        } else {
            this.f47178r.setTextColor(Color.parseColor(WheelView.f45511y));
            this.f47177q.setBackgroundColor(Color.parseColor("#f5f6f8"));
        }
    }

    /* renamed from: Y5 */
    public final void m52898Y5() {
        if (m52887G5()) {
            this.f47172l.setDragEnabled(false);
            return;
        }
        if (m52886F5()) {
            if (this.f47162b == 1) {
                this.f47172l.setDragEnabled(true);
                this.f47172l.setDropListener(this);
                return;
            } else {
                this.f47172l.setDragEnabled(true);
                this.f47172l.setDropListener(this);
                return;
            }
        }
        this.f47172l.setDragEnabled(false);
    }

    /* renamed from: Z5 */
    public final void m52899Z5() {
        if (m52886F5()) {
            this.f47174n.m52736A(this);
            if (this.f47162b == 1) {
                this.f47174n.m52741F(true);
                this.f47174n.m52767s(true);
                this.f47176p.setVisibility(0);
                return;
            } else {
                this.f47174n.m52741F(true);
                this.f47174n.m52767s(true);
                this.f47176p.setVisibility(0);
                return;
            }
        }
        this.f47176p.setVisibility(8);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: l5 */
    public final boolean m52902l5() {
        Group group;
        if (m52886F5() || (group = this.f47164d) == null || group.getParent() == null) {
            return false;
        }
        return true;
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 36912) {
            if (resultCode == -1 && data != null) {
                Group group = (Group) data.getBundleExtra("result").getParcelable("folder");
                group.setParent(this.f47164d);
                Group groupM53157v = GroupManager.m53092I(this).m53157v(this.f47164d.getId());
                if (groupM53157v != null && groupM53157v.getList() != null) {
                    group.setParent(groupM53157v);
                    if (groupM53157v.getList().isEmpty()) {
                        groupM53157v.getList().add(group);
                    } else {
                        int i11 = 0;
                        while (true) {
                            if (i11 >= groupM53157v.getList().size()) {
                                break;
                            }
                            if (groupM53157v.getList().get(i11).getTop() != 1) {
                                groupM53157v.getList().add(i11, group);
                                break;
                            }
                            i11++;
                        }
                    }
                }
                this.f47180t.add(0, group);
                if (this.f47173m.size() <= 1) {
                    this.f47173m.add(group);
                } else {
                    int i12 = 1;
                    while (true) {
                        if (i12 < this.f47173m.size()) {
                            if (this.f47173m.get(i12).getTop() == 1) {
                                i12++;
                            } else {
                                this.f47173m.add(i12, group);
                                break;
                            }
                        } else {
                            this.f47173m.add(group);
                            break;
                        }
                    }
                }
                m52905s5();
                this.f47174n.notifyDataSetChanged();
                return;
            }
            return;
        }
        if (requestCode == 36913) {
            if (resultCode == -1 && data != null) {
                Bundle bundleExtra = data.getBundleExtra("result");
                ArrayList parcelableArrayList = bundleExtra.getParcelableArrayList("newFolderList");
                boolean z11 = bundleExtra.getBoolean("moved");
                if (z11 || !parcelableArrayList.isEmpty()) {
                    this.f47183w = true;
                    if (z11) {
                        Iterator<Group> it = this.f47173m.iterator();
                        for (Group group2 : this.f47184x) {
                            while (true) {
                                if (it.hasNext()) {
                                    if (C26117w.m106852d(it.next().getId(), group2.getId())) {
                                        it.remove();
                                        break;
                                    }
                                } else {
                                    break;
                                }
                            }
                        }
                        this.f47174n.notifyDataSetChanged();
                        this.f47184x.clear();
                    }
                    if (!parcelableArrayList.isEmpty()) {
                        this.f47180t.addAll(parcelableArrayList);
                        this.f47164d.getList().addAll(0, parcelableArrayList);
                        GroupManager.m53092I(this).m53121P().getList().addAll(0, parcelableArrayList);
                        this.f47173m.addAll(0, parcelableArrayList);
                        this.f47174n.notifyDataSetChanged();
                    }
                    m52907u5();
                    return;
                }
                return;
            }
            return;
        }
        if (requestCode == 36914 && resultCode == -1) {
            if (data != null) {
                Intent intent = new Intent();
                intent.putExtra("result", data.getBundleExtra("result"));
                setResult(-1, intent);
            }
            finish();
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (m52902l5()) {
            m52901j5();
            return;
        }
        if (m52886F5()) {
            m52907u5();
        } else if (m52887G5()) {
            finish();
        } else {
            super.onBackPressed();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view.getId() == C8207R.id.btn_move) {
            if (m52903n5()) {
                C35164d.m139651a(2);
                ArrayList arrayList = new ArrayList();
                for (Group group : this.f47184x) {
                    GroupId groupId = new GroupId();
                    groupId.setId(group.getId());
                    groupId.setBbsId(group.getBbsid());
                    groupId.setIsFolder(group.getIsFolder());
                    groupId.setFolderId(group.getFolderId());
                    arrayList.add(groupId);
                }
                C14122s.m54261c(this, arrayList, 36913);
            } else if (this.f47184x.isEmpty()) {
                C6518a.m23606k(this, "请选择要移动的小组").m23623s();
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_group_list_editor);
        this.f47186z = (GroupListEditorViewModel) new ViewModelProvider(this).get(GroupListEditorViewModel.class);
        C35164d.m139651a(0);
        Bundle extras = getIntent().getExtras();
        this.f47161a = extras.getString("option");
        this.f47162b = extras.getInt(f47148G);
        m52885C5();
        if (m52886F5()) {
            this.f47157B = extras.getInt("longClickPosition", -1);
            this.f47158C = (Group) extras.getParcelable("longClickGroup");
            m52912z5((GroupId) extras.getParcelable("editFolderId"));
        } else if (m52887G5()) {
            Group group = (Group) extras.getParcelable("currentFolder");
            if (group == null) {
                this.f47164d = this.f47163c;
            } else {
                this.f47164d = group;
            }
            this.f47166f = m52909w5(extras.getParcelableArrayList("movedIdList"));
        }
        initView();
        m52894R5(this.f47164d);
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int position, long id2) {
        int i11;
        CheckBox checkBox;
        NBSActionInstrumentation.onItemClickEnter(view, position);
        if (CommonUtils.isFastClick(100L)) {
            NBSActionInstrumentation.onItemClickExit();
            return;
        }
        Group group = (Group) adapterView.getItemAtPosition(position);
        if (group == null) {
            NBSActionInstrumentation.onItemClickExit();
            return;
        }
        if (m52887G5()) {
            if (m52904q5(group)) {
                m52892O5(group);
            } else {
                C6518a.m23606k(this, "不能移动到此目录").m23623s();
            }
        } else if (m52886F5() && (((i11 = this.f47162b) == 0 || i11 == 1) && ((group.getIsFolder() == 0 || (group.getIsFolder() == 1 && this.f47174n.m52761m())) && (checkBox = (CheckBox) view.findViewById(C8207R.id.cb_selector)) != null))) {
            checkBox.setChecked(!checkBox.isChecked());
        }
        NBSActionInstrumentation.onItemClickExit();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // android.app.Activity
    public void onRestart() {
        NBSAppInstrumentation.activityRestartBeginIns(this);
        super.onRestart();
        NBSAppInstrumentation.activityRestartEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }

    @Override // com.chaoxing.mobile.group.branch.GroupListAdapter.InterfaceC13765x
    /* renamed from: q0 */
    public boolean mo52854q0(Group folder) {
        if (m52887G5()) {
            return m52904q5(folder);
        }
        return true;
    }

    /* renamed from: v5 */
    public final Group m52908v5(String id2) {
        if (C26117w.m106865q(id2)) {
            return null;
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.add(this.f47163c);
        while (arrayDeque.size() != 0) {
            Group group = (Group) arrayDeque.poll();
            if (group.getList() == null) {
                group.setList(new ArrayList());
            } else {
                for (Group group2 : group.getList()) {
                    if (C26117w.m106852d(group2.getId(), id2)) {
                        return group2;
                    }
                    if (group2.getIsFolder() == 1) {
                        arrayDeque.add(group2);
                    }
                }
            }
        }
        return null;
    }

    @Override // com.chaoxing.mobile.group.branch.GroupListAdapter.InterfaceC13736a0
    /* renamed from: y1 */
    public boolean mo52777y1(Group group) {
        if (group.getId().equals(this.f47164d.getId()) || !m52887G5()) {
            return false;
        }
        if (group.getIsFolder() == 1) {
            for (Group group2 : this.f47166f) {
                if (group2.getIsFolder() == 1 && C26117w.m106852d(group.getId(), group2.getId())) {
                    return false;
                }
            }
        }
        List<Group> list = group.getList();
        if (list != null) {
            Iterator<Group> it = list.iterator();
            while (it.hasNext()) {
                if (it.next().getIsFolder() == 1) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: z5 */
    public final void m52912z5(GroupId folderId) {
        Group groupM52908v5 = m52908v5(folderId.getId());
        if (groupM52908v5 == null) {
            groupM52908v5 = this.f47163c;
        }
        this.f47164d = groupM52908v5;
    }
}
