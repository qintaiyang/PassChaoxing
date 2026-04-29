package com.chaoxing.mobile.fanya.p229ui;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.fanya.common.model.MissionGroup;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.model.AttChatCourse;
import com.chaoxing.mobile.fanya.C12265d;
import com.chaoxing.mobile.fanya.MissionListData;
import com.chaoxing.mobile.fanya.p229ui.MissionEditAdapter;
import com.chaoxing.mobile.fanya.view.WheelView;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.C25727R;
import com.fanzhou.loader.Result;
import com.fanzhou.loader.support.DataLoader;
import com.fanzhou.util.C26117w;
import com.mobeta.android.dslv.DragSortListView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import ne.C37914j;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p1063wv.C41243d;
import p983ub.C40492a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class MissionEditActivity extends BaseActivity implements View.OnClickListener, DragSortListView.InterfaceC29071j, DataLoader.OnCompleteListener {

    /* renamed from: A */
    public static final int f44165A = 12434;

    /* renamed from: B */
    public static final int f44166B = 20737;

    /* renamed from: C */
    public static final int f44167C = 20738;

    /* renamed from: D */
    public static final int f44168D = 20739;

    /* renamed from: y */
    public static final int f44169y = 12432;

    /* renamed from: z */
    public static final int f44170z = 12433;

    /* renamed from: a */
    public Button f44171a;

    /* renamed from: b */
    public Button f44172b;

    /* renamed from: c */
    public Button f44173c;

    /* renamed from: d */
    public TextView f44174d;

    /* renamed from: e */
    public DragSortListView f44175e;

    /* renamed from: f */
    public View f44176f;

    /* renamed from: g */
    public View f44177g;

    /* renamed from: h */
    public Button f44178h;

    /* renamed from: i */
    public Button f44179i;

    /* renamed from: j */
    public ArrayList<MissionListData> f44180j;

    /* renamed from: k */
    public Course f44181k;

    /* renamed from: l */
    public Clazz f44182l;

    /* renamed from: m */
    public Group f44183m;

    /* renamed from: n */
    public MissionEditAdapter f44184n;

    /* renamed from: o */
    public int f44185o;

    /* renamed from: p */
    public int f44186p;

    /* renamed from: q */
    public LoaderManager f44187q;

    /* renamed from: r */
    public int f44188r;

    /* renamed from: s */
    public boolean f44189s = false;

    /* renamed from: t */
    public List<Attachment> f44190t = new ArrayList();

    /* renamed from: u */
    public List<Attachment> f44191u = new ArrayList();

    /* renamed from: v */
    public AdapterView.OnItemClickListener f44192v = new C12887a();

    /* renamed from: w */
    public MissionEditAdapter.InterfaceC12895d f44193w = new C12888b();

    /* renamed from: x */
    public AdapterView.OnItemLongClickListener f44194x = new C12889c();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.MissionEditActivity$a */
    public class C12887a implements AdapterView.OnItemClickListener {
        public C12887a() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            if (parent.getItemAtPosition(position) instanceof Attachment) {
                ((CheckBox) view.findViewById(C8207R.id.cb_selector)).setChecked(!r1.isChecked());
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.MissionEditActivity$b */
    public class C12888b implements MissionEditAdapter.InterfaceC12895d {
        public C12888b() {
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.MissionEditAdapter.InterfaceC12895d
        /* renamed from: a */
        public void mo49826a(boolean selected, Attachment attachment) {
            if (selected) {
                MissionEditActivity.this.f44190t.add(attachment);
            } else {
                MissionEditActivity.this.f44190t.remove(attachment);
            }
            MissionEditActivity.this.m49815h5();
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.MissionEditAdapter.InterfaceC12895d
        /* renamed from: b */
        public boolean mo49827b(Attachment attachment) {
            return MissionEditActivity.this.f44190t.contains(attachment);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.MissionEditActivity$c */
    public class C12889c implements AdapterView.OnItemLongClickListener {
        public C12889c() {
        }

        @Override // android.widget.AdapterView.OnItemLongClickListener
        public boolean onItemLongClick(AdapterView<?> parent, View view, int position, long id2) {
            if (parent.getItemAtPosition(position) instanceof MissionGroup) {
                MissionEditActivity.this.m49816j5();
                return false;
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.MissionEditActivity$d */
    public class DialogInterfaceOnClickListenerC12890d implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC12890d() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            MissionEditActivity.this.m49813f5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.MissionEditActivity$e */
    public class C12891e implements LoaderManager.LoaderCallbacks<Result> {

        /* renamed from: a */
        public HashMap<String, String> f44199a;

        public C12891e(HashMap<String, String> fieldsMap) {
            this.f44199a = fieldsMap;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<Result> loader, Result data) {
            MissionEditActivity.this.f44187q.destroyLoader(loader.getId());
            MissionEditActivity.this.f44176f.setVisibility(8);
            MissionEditActivity.this.m49807w5(loader, data);
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<Result> onCreateLoader(int id2, Bundle args) {
            args.putSerializable("fieldsMap", this.f44199a);
            DataLoader dataLoader = new DataLoader(MissionEditActivity.this, args);
            dataLoader.setOnCompleteListener(MissionEditActivity.this);
            return dataLoader;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<Result> loader) {
        }
    }

    /* renamed from: E5 */
    public final void m49811E5(int position) {
        int i11 = 0;
        for (int i12 = 0; i12 < this.f44180j.size(); i12++) {
            if (i11 == position) {
                this.f44180j.remove(i12);
                return;
            }
            i11++;
            List<Attachment> missionList = this.f44180j.get(i12).getMissionList();
            if (missionList != null) {
                for (int i13 = 0; i13 < missionList.size(); i13++) {
                    if (i11 == position) {
                        missionList.remove(i13);
                        return;
                    }
                    i11++;
                }
            }
        }
    }

    @Override // com.mobeta.android.dslv.DragSortListView.InterfaceC29071j
    /* renamed from: U */
    public void mo27104U(int from, int to2) {
        this.f44189s = true;
        if (from == to2 || to2 == 0) {
            return;
        }
        Attachment attachment = (Attachment) this.f44184n.getItem(from);
        int i11 = 0;
        int i12 = 0;
        while (true) {
            if (i11 >= this.f44180j.size()) {
                break;
            }
            if (i12 == to2) {
                m49811E5(from);
                MissionListData missionListData = (i11 == 0 || from < to2) ? this.f44180j.get(i11) : this.f44180j.get(i11 - 1);
                List<Attachment> missionList = missionListData.getMissionList();
                if (missionList == null) {
                    missionList = new ArrayList<>();
                }
                if (i11 == 0 || from < to2) {
                    missionList.add(0, attachment);
                } else {
                    missionList.add(missionList.isEmpty() ? 0 : missionList.size(), attachment);
                }
                missionListData.setMissionList(missionList);
            } else {
                i12++;
                List<Attachment> missionList2 = this.f44180j.get(i11).getMissionList();
                if (missionList2 != null) {
                    int i13 = 0;
                    while (i13 < missionList2.size()) {
                        if (i12 == to2) {
                            MissionListData missionListDataM49817l5 = m49817l5(from);
                            MissionListData missionListDataM49817l52 = m49817l5(to2);
                            m49811E5(from);
                            if (from >= to2 || missionListDataM49817l5 == missionListDataM49817l52) {
                                missionList2.add(i13, attachment);
                            } else {
                                missionList2.add(i13 + 1, attachment);
                            }
                        } else {
                            i12++;
                            i13++;
                        }
                    }
                }
                i11++;
            }
        }
        this.f44184n.notifyDataSetChanged();
        m49815h5();
    }

    /* renamed from: l5 */
    public final MissionListData m49817l5(int position) {
        int i11 = 0;
        for (int i12 = 0; i12 < this.f44180j.size(); i12++) {
            if (i11 == position) {
                return this.f44180j.get(i12);
            }
            i11++;
            List<Attachment> missionList = this.f44180j.get(i12).getMissionList();
            if (missionList != null) {
                for (int i13 = 0; i13 < missionList.size(); i13++) {
                    if (i11 == position) {
                        return this.f44180j.get(i12);
                    }
                    i11++;
                }
            }
        }
        return null;
    }

    /* renamed from: F5 */
    private void m49798F5() {
        this.f44187q.destroyLoader(f44169y);
        Bundle bundle = new Bundle();
        HashMap map = new HashMap();
        try {
            map.put("data", m49820s5().toString());
            bundle.putString("apiUrl", this.f44188r == 0 ? String.format(C40492a.m164843u3(), new Object[0]) : String.format(C40492a.m164853w3(), new Object[0]));
            this.f44187q.initLoader(f44169y, bundle, new C12891e(map));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        this.f44176f.setVisibility(0);
    }

    /* renamed from: i5 */
    private void m49806i5() {
        Intent intent = new Intent(this, (Class<?>) CreateMissonGroupActivity.class);
        Bundle bundle = new Bundle();
        if (this.f44188r == 0) {
            bundle.putParcelable("course", this.f44181k);
        } else {
            bundle.putParcelable("group", this.f44183m);
        }
        bundle.putInt("type", this.f44188r);
        intent.putExtras(bundle);
        startActivityForResult(intent, 20737);
    }

    private void initView() {
        Button button = (Button) findViewById(C8207R.id.btnLeft);
        this.f44171a = button;
        button.setOnClickListener(this);
        Button button2 = (Button) findViewById(C8207R.id.btnLeft2);
        this.f44173c = button2;
        button2.setOnClickListener(this);
        this.f44173c.setVisibility(0);
        Button button3 = (Button) findViewById(C8207R.id.btnRight);
        this.f44172b = button3;
        button3.setOnClickListener(this);
        TextView textView = (TextView) findViewById(C8207R.id.tvTitle);
        this.f44174d = textView;
        textView.setText(getResources().getString(C8207R.string.mission_batch_edit));
        this.f44176f = findViewById(C8207R.id.viewLoading);
        this.f44175e = (DragSortListView) findViewById(C8207R.id.list_view);
        MissionEditAdapter missionEditAdapter = new MissionEditAdapter(this, this.f44180j, this.f44185o);
        this.f44184n = missionEditAdapter;
        missionEditAdapter.m49833f(this.f44193w);
        this.f44175e.setAdapter((ListAdapter) this.f44184n);
        this.f44175e.setOnItemLongClickListener(this.f44194x);
        this.f44175e.setOnItemClickListener(this.f44192v);
        this.f44175e.setSelection(this.f44186p);
        this.f44175e.setDragEnabled(true);
        this.f44175e.setDropListener(this);
        this.f44177g = findViewById(C8207R.id.edit_toolbar);
        Button button4 = (Button) findViewById(C8207R.id.btn_delete);
        this.f44178h = button4;
        button4.setOnClickListener(this);
        Button button5 = (Button) findViewById(C8207R.id.btn_move);
        this.f44179i = button5;
        button5.setOnClickListener(this);
        this.f44172b.setVisibility(0);
        this.f44172b.setTextColor(Color.parseColor(WheelView.f45509w));
        this.f44172b.setText("新建分组");
        m49815h5();
    }

    /* renamed from: y5 */
    private boolean m49808y5() {
        return (this.f44190t.isEmpty() || this.f44191u.isEmpty() || this.f44190t.size() != this.f44191u.size()) ? false : true;
    }

    /* renamed from: e5 */
    public final List<MissionListData> m49812e5(List<Attachment> list, List<MissionGroup> taskList) {
        ArrayList arrayList = new ArrayList();
        for (MissionGroup missionGroup : taskList) {
            MissionListData missionListData = new MissionListData();
            missionListData.setMissionGroup(missionGroup);
            ArrayList arrayList2 = new ArrayList();
            for (Attachment attachment : list) {
                AttChatCourse att_chat_course = attachment.getAtt_chat_course();
                if (att_chat_course != null && C26117w.m106852d(missionGroup.getId(), att_chat_course.getPlanId())) {
                    arrayList2.add(attachment);
                }
            }
            missionListData.setMissionList(arrayList2);
            arrayList.add(missionListData);
        }
        return arrayList;
    }

    /* renamed from: f5 */
    public final void m49813f5() {
        if (this.f44190t.isEmpty()) {
            return;
        }
        this.f44189s = true;
        this.f44187q.destroyLoader(f44170z);
        Bundle bundle = new Bundle();
        try {
            bundle.putString("apiUrl", this.f44188r == 0 ? C40492a.m164754d(m49818n5()) : "");
            this.f44187q.initLoader(f44170z, bundle, new C12891e(null));
            this.f44176f.setVisibility(0);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: g5 */
    public final void m49814g5() {
        if (this.f44190t.isEmpty()) {
            return;
        }
        this.f44189s = true;
        Bundle bundle = new Bundle();
        bundle.putInt("mode", 0);
        C12265d.m47318b().m47322e("data", this.f44180j);
        C12265d.m47318b().m47322e("attachments", (ArrayList) this.f44190t);
        bundle.putParcelable("course", this.f44181k);
        bundle.putInt("type", 0);
        Intent intent = new Intent(this, (Class<?>) MissonGroupActivity.class);
        intent.putExtra("args", bundle);
        startActivityForResult(intent, 20739);
    }

    /* renamed from: h5 */
    public final void m49815h5() {
        List<Attachment> list = this.f44190t;
        if (list == null || list.isEmpty()) {
            this.f44179i.setClickable(false);
            this.f44178h.setClickable(false);
            this.f44179i.setTextColor(Color.parseColor("#999999"));
            this.f44178h.setTextColor(Color.parseColor("#999999"));
            this.f44179i.setBackgroundColor(0);
            this.f44178h.setBackgroundColor(0);
        } else {
            this.f44179i.setClickable(true);
            this.f44178h.setClickable(true);
            this.f44179i.setTextColor(-1);
            this.f44178h.setTextColor(-1);
            this.f44179i.setBackgroundColor(getResources().getColor(C8207R.color.color_commen_move));
            this.f44178h.setBackgroundColor(getResources().getColor(C8207R.color.color_commen_del));
        }
        if (this.f44180j.isEmpty()) {
            this.f44173c.setVisibility(8);
            return;
        }
        if (m49808y5()) {
            this.f44173c.setText(getString(C25727R.string.public_cancel_select_all));
            this.f44173c.setTextColor(Color.parseColor(WheelView.f45509w));
            this.f44173c.setVisibility(0);
        } else {
            this.f44173c.setText(getString(C25727R.string.public_select_all));
            this.f44173c.setTextColor(Color.parseColor(WheelView.f45509w));
            this.f44173c.setVisibility(0);
        }
    }

    /* renamed from: j5 */
    public final void m49816j5() {
        Bundle bundle = new Bundle();
        bundle.putInt("mode", 1);
        bundle.putParcelable("course", this.f44181k);
        bundle.putInt("type", 0);
        C12265d.m47318b().m47322e("data", this.f44180j);
        Intent intent = new Intent(this, (Class<?>) MissonGroupActivity.class);
        intent.putExtra("args", bundle);
        startActivityForResult(intent, 20738);
    }

    /* renamed from: n5 */
    public final String m49818n5() {
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < this.f44190t.size(); i11++) {
            Attachment attachment = this.f44190t.get(i11);
            if (attachment.getAttachmentType() == 15) {
                if (i11 == this.f44190t.size() - 1) {
                    sb2.append(attachment.getAtt_chat_course().getAid() + "");
                } else {
                    sb2.append(attachment.getAtt_chat_course().getAid() + ",");
                }
            }
        }
        return sb2.toString();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f44189s) {
            m49798F5();
        } else {
            finish();
        }
    }

    /* renamed from: q5 */
    public final void m49819q5() {
        this.f44191u.clear();
        Iterator<MissionListData> it = this.f44180j.iterator();
        while (it.hasNext()) {
            MissionListData next = it.next();
            if (next != null && next.getMissionList() != null && !next.getMissionList().isEmpty()) {
                this.f44191u.addAll(next.getMissionList());
            }
        }
    }

    /* renamed from: s5 */
    public final JSONObject m49820s5() {
        try {
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            Iterator<MissionListData> it = this.f44180j.iterator();
            while (it.hasNext()) {
                MissionListData next = it.next();
                JSONObject jSONObject2 = new JSONObject();
                String id2 = next.getMissionGroup().getId();
                ArrayList arrayList = (ArrayList) next.getMissionList();
                StringBuilder sb2 = new StringBuilder();
                if (arrayList != null && !arrayList.isEmpty()) {
                    for (int i11 = 0; i11 < arrayList.size(); i11++) {
                        Attachment attachment = (Attachment) arrayList.get(i11);
                        if (i11 == arrayList.size() - 1) {
                            sb2.append(attachment.getAtt_chat_course().getAid() + "");
                        } else {
                            sb2.append(attachment.getAtt_chat_course().getAid() + ",");
                        }
                    }
                }
                jSONObject2.put("plantid", id2);
                jSONObject2.put("aid", sb2.toString());
                jSONArray.put(jSONObject2);
            }
            jSONObject.put("data", jSONArray);
            return jSONObject;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: u5 */
    public final void m49822u5(List<MissionGroup> removeGroups, List<Attachment> removeAttachments) {
        this.f44180j.get(0).getMissionList().addAll(removeAttachments);
        Iterator<MissionListData> it = this.f44180j.iterator();
        while (it.hasNext()) {
            MissionGroup missionGroup = it.next().getMissionGroup();
            Iterator<MissionGroup> it2 = removeGroups.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                } else if (C26117w.m106852d(it2.next().getId(), missionGroup.getId())) {
                    it.remove();
                    break;
                }
            }
        }
        this.f44184n.notifyDataSetChanged();
    }

    /* renamed from: z5 */
    public final void m49825z5() {
        this.f44187q.destroyLoader(f44165A);
        Bundle bundle = new Bundle();
        String str = this.f44181k.f23564id;
        Clazz clazz = this.f44182l;
        bundle.putString("apiUrl", C40492a.m164811o1(str, clazz == null ? "" : clazz.f23564id, AccountManager.m97946E().m97969F().getPuid(), this.f44185o, 0, "", this.f44181k.role));
        this.f44187q.initLoader(f44165A, bundle, new C12891e(null));
        this.f44176f.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: w5 */
    public void m49807w5(Loader<Result> loader, Result data) {
        switch (loader.getId()) {
            case f44169y /* 12432 */:
                m49824x5(loader, data);
                break;
            case f44170z /* 12433 */:
                m49821t5(loader, data);
                break;
            case f44165A /* 12434 */:
                m49823v5(loader, data);
                break;
        }
    }

    /* renamed from: A5 */
    public final void m49809A5(Result result) {
        String rawData = result.getRawData();
        if (!C26117w.m106867s(rawData)) {
            try {
                JSONObject jSONObject = new JSONObject(rawData);
                int iOptInt = jSONObject.optInt("status");
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("message");
                JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("taskList");
                ArrayList<Attachment> arrayList = new ArrayList<>();
                ArrayList arrayList2 = new ArrayList();
                if (jSONArrayOptJSONArray != null) {
                    arrayList = C37914j.m156011c(jSONArrayOptJSONArray.toString());
                }
                if (jSONArrayOptJSONArray2 != null) {
                    for (int i11 = 0; i11 < jSONArrayOptJSONArray2.length(); i11++) {
                        arrayList2.add((MissionGroup) C41243d.m166798a().m107935r(jSONArrayOptJSONArray2.getJSONObject(i11).toString(), MissionGroup.class));
                    }
                }
                List<MissionListData> listM49812e5 = m49812e5(arrayList, arrayList2);
                result.setStatus(iOptInt);
                result.setData(listM49812e5);
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: C5 */
    public final void m49810C5(Result result) {
        String rawData = result.getRawData();
        if (C26117w.m106865q(rawData)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(rawData);
            int iOptInt = jSONObject.optInt("status");
            String strOptString = jSONObject.optString("messages");
            result.setStatus(iOptInt);
            result.setMessage(strOptString);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        MissionGroup missionGroup;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 20737) {
            if (resultCode == -1 && data != null && (missionGroup = (MissionGroup) data.getParcelableExtra("data")) != null) {
                MissionListData missionListData = new MissionListData();
                missionListData.setMissionGroup(missionGroup);
                this.f44180j.add(missionListData);
                this.f44184n.notifyDataSetChanged();
                this.f44175e.setSelection(this.f44184n.getCount());
                return;
            }
            return;
        }
        if (requestCode == 20738) {
            if (resultCode == -1 && data != null) {
                m49822u5(data.getParcelableArrayListExtra("removeGroup"), data.getParcelableArrayListExtra("removeMission"));
                return;
            }
            return;
        }
        if (requestCode == 20739 && resultCode == -1) {
            this.f44190t.clear();
            m49825z5();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        int id2 = v11.getId();
        if (id2 == C8207R.id.btnLeft) {
            onBackPressed();
        } else if (id2 == C8207R.id.btnRight) {
            m49806i5();
        } else if (id2 == C8207R.id.btn_delete) {
            CustomerDialog customerDialog = new CustomerDialog(this);
            customerDialog.m24883z(C8207R.string.activity_delete_message).m24867L(C25727R.string.common_delete, new DialogInterfaceOnClickListenerC12890d()).m24862G(C25727R.string.dialog_cancel_button, null);
            customerDialog.show();
        } else if (id2 == C8207R.id.btn_move) {
            m49814g5();
        } else if (id2 == C8207R.id.btnLeft2) {
            if (m49808y5()) {
                this.f44190t.clear();
                this.f44184n.notifyDataSetChanged();
            } else {
                this.f44190t.clear();
                this.f44190t.addAll(this.f44191u);
                this.f44184n.notifyDataSetChanged();
            }
            m49815h5();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.fanzhou.loader.support.DataLoader.OnCompleteListener
    public void onCompleteInBackground(Context context, int loaderId, Result result) {
        switch (loaderId) {
            case f44169y /* 12432 */:
            case f44170z /* 12433 */:
                m49810C5(result);
                break;
            case f44165A /* 12434 */:
                m49809A5(result);
                break;
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_mission_edit);
        this.f44187q = getSupportLoaderManager();
        Bundle bundleExtra = getIntent().getBundleExtra("args");
        if (bundleExtra != null) {
            Object objM47321d = C12265d.m47318b().m47321d("data");
            if (objM47321d == null) {
                this.f44180j = new ArrayList<>();
            } else {
                this.f44180j = (ArrayList) objM47321d;
            }
            this.f44181k = (Course) bundleExtra.getParcelable("course");
            this.f44182l = (Clazz) bundleExtra.getParcelable("clazz");
            this.f44183m = (Group) bundleExtra.getParcelable("group");
            this.f44185o = bundleExtra.getInt("status");
            this.f44186p = bundleExtra.getInt("position");
            this.f44188r = bundleExtra.getInt("type");
        }
        initView();
        m49819q5();
        NBSAppInstrumentation.activityCreateEndIns();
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

    /* renamed from: t5 */
    public final void m49821t5(Loader<Result> loader, Result data) {
        if (data.getStatus() == 1) {
            this.f44190t.clear();
            C6518a.m23606k(this, data.getMessage()).m23623s();
            m49825z5();
            return;
        }
        C6518a.m23606k(this, data.getMessage()).m23623s();
    }

    /* renamed from: v5 */
    public final void m49823v5(Loader<Result> loader, Result data) {
        if (data.getStatus() == 1) {
            List list = (List) data.getData();
            this.f44180j.clear();
            this.f44180j.addAll(list);
            m49819q5();
            this.f44184n.notifyDataSetChanged();
            m49815h5();
        }
    }

    /* renamed from: x5 */
    public final void m49824x5(Loader<Result> loader, Result data) {
        if (data.getStatus() == 1) {
            C6518a.m23606k(this, data.getMessage()).m23623s();
            setResult(-1);
            finish();
            return;
        }
        C6518a.m23606k(this, data.getMessage()).m23623s();
    }
}
