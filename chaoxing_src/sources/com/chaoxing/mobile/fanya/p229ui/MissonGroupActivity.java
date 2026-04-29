package com.chaoxing.mobile.fanya.p229ui;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.fanya.common.model.MissionGroup;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.fanya.C12265d;
import com.chaoxing.mobile.fanya.MissionListData;
import com.chaoxing.mobile.fanya.p229ui.C13171d1;
import com.chaoxing.mobile.fanya.view.WheelView;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.p230ui.CreateTopicActivityNew;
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
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p983ub.C40492a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class MissonGroupActivity extends BaseActivity implements View.OnClickListener, AdapterView.OnItemClickListener, DragSortListView.InterfaceC29071j, DataLoader.OnCompleteListener {

    /* renamed from: q */
    public static final int f44311q = 61328;

    /* renamed from: r */
    public static final int f44312r = 61329;

    /* renamed from: s */
    public static final int f44313s = 61330;

    /* renamed from: t */
    public static final int f44314t = 61331;

    /* renamed from: u */
    public static final int f44315u = 61056;

    /* renamed from: v */
    public static final int f44316v = 0;

    /* renamed from: w */
    public static final int f44317w = 1;

    /* renamed from: a */
    public Button f44318a;

    /* renamed from: b */
    public Button f44319b;

    /* renamed from: c */
    public TextView f44320c;

    /* renamed from: d */
    public DragSortListView f44321d;

    /* renamed from: e */
    public int f44322e;

    /* renamed from: f */
    public int f44323f;

    /* renamed from: g */
    public View f44324g;

    /* renamed from: h */
    public C13171d1 f44325h;

    /* renamed from: i */
    public List<MissionListData> f44326i;

    /* renamed from: k */
    public Course f44328k;

    /* renamed from: l */
    public Group f44329l;

    /* renamed from: m */
    public String f44330m;

    /* renamed from: n */
    public MissionGroup f44331n;

    /* renamed from: j */
    public List<Attachment> f44327j = new ArrayList();

    /* renamed from: o */
    public List<Attachment> f44332o = new ArrayList();

    /* renamed from: p */
    public List<MissionGroup> f44333p = new ArrayList();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.MissonGroupActivity$a */
    public class C12920a implements C13171d1.b {
        public C12920a() {
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.C13171d1.b
        /* renamed from: a */
        public void mo49887a(MissionGroup group, int position) {
            MissonGroupActivity.this.m49925v5(group, position);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.MissonGroupActivity$b */
    public class DialogInterfaceOnClickListenerC12921b implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC12921b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.MissonGroupActivity$c */
    public class DialogInterfaceOnClickListenerC12922c implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ MissionGroup f44336a;

        /* renamed from: b */
        public final /* synthetic */ int f44337b;

        public DialogInterfaceOnClickListenerC12922c(final MissionGroup val$group, final int val$position) {
            this.f44336a = val$group;
            this.f44337b = val$position;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            MissonGroupActivity.this.m49915f5(this.f44336a, this.f44337b);
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.MissonGroupActivity$d */
    public class DialogInterfaceOnClickListenerC12923d implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC12923d() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.MissonGroupActivity$e */
    public class DialogInterfaceOnClickListenerC12924e implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ EditText f44340a;

        /* renamed from: b */
        public final /* synthetic */ MissionGroup f44341b;

        /* renamed from: c */
        public final /* synthetic */ int f44342c;

        public DialogInterfaceOnClickListenerC12924e(final EditText val$etName, final MissionGroup val$missionGroup, final int val$position) {
            this.f44340a = val$etName;
            this.f44341b = val$missionGroup;
            this.f44342c = val$position;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            MissonGroupActivity.this.f44330m = this.f44340a.getText().toString();
            MissonGroupActivity missonGroupActivity = MissonGroupActivity.this;
            missonGroupActivity.m49916g5(this.f44341b, missonGroupActivity.f44330m, this.f44342c);
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.MissonGroupActivity$f */
    public class C12925f implements LoaderManager.LoaderCallbacks<Result> {

        /* renamed from: a */
        public HashMap<String, String> f44344a;

        /* renamed from: b */
        public MissionGroup f44345b;

        /* renamed from: c */
        public String f44346c;

        public C12925f(HashMap<String, String> fieldsMap, MissionGroup group, String name) {
            this.f44344a = fieldsMap;
            this.f44345b = group;
            this.f44346c = name;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<Result> loader, Result data) {
            MissonGroupActivity.this.getSupportLoaderManager().destroyLoader(loader.getId());
            MissonGroupActivity.this.f44324g.setVisibility(8);
            MissonGroupActivity.this.m49921n5(loader.getId(), data, this.f44345b, this.f44346c);
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<Result> onCreateLoader(int id2, Bundle args) {
            args.putSerializable("fieldsMap", this.f44344a);
            DataLoader dataLoader = new DataLoader(MissonGroupActivity.this, args);
            dataLoader.setOnCompleteListener(MissonGroupActivity.this);
            return dataLoader;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<Result> loader) {
        }
    }

    /* renamed from: e5 */
    private void m49912e5() {
        Intent intent = new Intent(this, (Class<?>) CreateMissonGroupActivity.class);
        Bundle bundle = new Bundle();
        if (this.f44323f == 0) {
            bundle.putParcelable("course", this.f44328k);
        } else {
            bundle.putParcelable("group", this.f44329l);
        }
        bundle.putInt("type", this.f44323f);
        intent.putExtras(bundle);
        startActivityForResult(intent, 61056);
    }

    private void initView() {
        Button button = (Button) findViewById(C8207R.id.btnLeft);
        this.f44319b = button;
        button.setOnClickListener(this);
        Button button2 = (Button) findViewById(C8207R.id.btnRight);
        this.f44318a = button2;
        button2.setOnClickListener(this);
        this.f44320c = (TextView) findViewById(C8207R.id.tvTitle);
        this.f44324g = findViewById(C8207R.id.viewLoading);
        if (this.f44322e == 0) {
            this.f44318a.setVisibility(0);
            this.f44320c.setText(getString(C8207R.string.sub_moveToFolder));
            this.f44318a.setTextColor(Color.parseColor(WheelView.f45509w));
            this.f44318a.setText(getResources().getString(C8207R.string.mission_create_new_group));
        } else {
            this.f44318a.setVisibility(8);
            this.f44320c.setText("编辑分组");
            this.f44318a.setTextColor(Color.parseColor(WheelView.f45509w));
            this.f44318a.setText("完成");
        }
        DragSortListView dragSortListView = (DragSortListView) findViewById(C8207R.id.listView);
        this.f44321d = dragSortListView;
        dragSortListView.setDragEnabled(true);
        this.f44321d.setDropListener(this);
        this.f44321d.setOnItemClickListener(this);
        C13171d1 c13171d1 = new C13171d1(this, this.f44326i, this.f44322e);
        this.f44325h = c13171d1;
        this.f44321d.setAdapter((ListAdapter) c13171d1);
        this.f44325h.m50793b(new C12920a());
    }

    /* renamed from: t5 */
    private void m49913t5(Result result) {
        try {
            JSONObject jSONObject = new JSONObject(result.getRawData());
            int iOptInt = jSONObject.optInt("status");
            String strOptString = jSONObject.optString("messages");
            result.setStatus(iOptInt);
            result.setMessage(strOptString);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: w5 */
    private void m49914w5() {
        getSupportLoaderManager().destroyLoader(61331);
        Bundle bundle = new Bundle();
        HashMap map = new HashMap();
        try {
            JSONArray jSONArray = new JSONArray();
            for (MissionListData missionListData : this.f44326i) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("id", missionListData.getMissionGroup().getId());
                jSONArray.put(jSONObject);
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("data", jSONArray);
            map.put("data", jSONObject2.toString());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        bundle.putString("apiUrl", this.f44323f == 0 ? String.format(C40492a.m164863y3(this.f44328k.f23564id), new Object[0]) : String.format(C40492a.m164858x3(), new Object[0]));
        getSupportLoaderManager().initLoader(61331, bundle, new C12925f(map, null, ""));
        this.f44324g.setVisibility(0);
    }

    @Override // com.mobeta.android.dslv.DragSortListView.InterfaceC29071j
    /* renamed from: U */
    public void mo27104U(int from, int to2) {
        this.f44318a.setVisibility(0);
        if (from == to2) {
            return;
        }
        List<MissionListData> list = this.f44326i;
        list.add(to2, list.remove(from));
        this.f44325h.notifyDataSetChanged();
    }

    /* renamed from: h5 */
    public final String m49917h5() {
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < this.f44327j.size(); i11++) {
            Attachment attachment = this.f44327j.get(i11);
            if (attachment.getAttachmentType() == 15) {
                if (i11 == this.f44327j.size() - 1) {
                    sb2.append(attachment.getAtt_chat_course().getAid() + "");
                } else {
                    sb2.append(attachment.getAtt_chat_course().getAid() + ",");
                }
            }
        }
        return sb2.toString();
    }

    /* renamed from: i5 */
    public final void m49918i5(Result result, MissionGroup group) {
        this.f44333p.clear();
        this.f44332o.clear();
        if (result.getStatus() != 1) {
            C6518a.m23606k(this, result.getMessage()).m23623s();
            return;
        }
        Iterator<MissionListData> it = this.f44326i.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            MissionListData next = it.next();
            MissionGroup missionGroup = next.getMissionGroup();
            this.f44332o.addAll(next.getMissionList());
            if (C26117w.m106852d(group.getId(), missionGroup.getId())) {
                this.f44333p.add(missionGroup);
                it.remove();
                break;
            }
        }
        this.f44325h.notifyDataSetChanged();
        C6518a.m23606k(this, result.getMessage()).m23623s();
    }

    /* renamed from: u5 */
    public final void m49924u5(final MissionGroup missionGroup, final int position) {
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.m24879v("编辑分组名称");
        View viewInflate = LayoutInflater.from(this).inflate(C8207R.layout.mission_group_et, (ViewGroup) null);
        EditText editText = (EditText) viewInflate.findViewById(C8207R.id.et_name);
        editText.setText(missionGroup.getName());
        editText.setSelection(editText.length());
        customerDialog.m24870i(viewInflate);
        customerDialog.m24862G(C8207R.string.cancel, new DialogInterfaceOnClickListenerC12923d());
        customerDialog.m24867L(C8207R.string.positive, new DialogInterfaceOnClickListenerC12924e(editText, missionGroup, position));
        customerDialog.show();
    }

    /* renamed from: v5 */
    public final void m49925v5(final MissionGroup group, final int position) {
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.m24879v("删除此分组，组下的活动会移动到未分组，确认删除？");
        customerDialog.m24862G(C8207R.string.cancel, new DialogInterfaceOnClickListenerC12921b());
        customerDialog.m24867L(C8207R.string.positive, new DialogInterfaceOnClickListenerC12922c(group, position));
        customerDialog.show();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: f5 */
    public final void m49915f5(MissionGroup group, int position) {
        String str;
        getSupportLoaderManager().destroyLoader(61330);
        Bundle bundle = new Bundle();
        HashMap map = new HashMap();
        map.put("id", group.getId());
        if (this.f44323f == 0) {
            str = String.format(C40492a.m164794l(), group.getId());
        } else {
            str = String.format(C40492a.m164789k(), group.getId());
        }
        bundle.putString("apiUrl", str);
        getSupportLoaderManager().initLoader(61330, bundle, new C12925f(map, group, ""));
        this.f44324g.setVisibility(0);
    }

    /* renamed from: g5 */
    public final void m49916g5(MissionGroup missionGroup, String name, int position) {
        String str;
        getSupportLoaderManager().destroyLoader(61329);
        Bundle bundle = new Bundle();
        HashMap map = new HashMap();
        map.put("id", missionGroup.getId());
        map.put("name", name);
        if (this.f44323f == 0) {
            str = String.format(C40492a.m164829s(), new Object[0]);
        } else {
            str = String.format(C40492a.m164824r(), new Object[0]);
        }
        bundle.putString("apiUrl", str);
        getSupportLoaderManager().initLoader(61329, bundle, new C12925f(map, missionGroup, name));
        this.f44324g.setVisibility(0);
    }

    /* renamed from: j5 */
    public final void m49919j5(Result result, MissionGroup group, String name) {
        if (result.getStatus() == 1) {
            Iterator<MissionListData> it = this.f44326i.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                MissionGroup missionGroup = it.next().getMissionGroup();
                if (C26117w.m106852d(group.getId(), missionGroup.getId())) {
                    missionGroup.setName(name);
                    break;
                }
            }
            this.f44325h.notifyDataSetChanged();
            C6518a.m23606k(this, result.getMessage()).m23623s();
            return;
        }
        C6518a.m23606k(this, result.getMessage()).m23623s();
    }

    /* renamed from: l5 */
    public final void m49920l5(Result result, MissionGroup group) {
        if (result.getStatus() == 1) {
            C6518a.m23606k(this, result.getMessage()).m23623s();
            Intent intent = new Intent();
            intent.putExtra("moveGroup", group);
            setResult(-1, intent);
            finish();
            return;
        }
        C6518a.m23606k(this, result.getMessage()).m23623s();
    }

    /* renamed from: n5 */
    public final void m49921n5(int loaderId, Result result, MissionGroup group, String name) {
        switch (loaderId) {
            case 61328:
                m49920l5(result, group);
                break;
            case 61329:
                m49919j5(result, group, name);
                break;
            case 61330:
                m49918i5(result, group);
                break;
            case 61331:
                m49922q5(result);
                break;
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        MissionGroup missionGroup;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 61056 && resultCode == -1 && data != null && (missionGroup = (MissionGroup) data.getParcelableExtra("data")) != null) {
            MissionListData missionListData = new MissionListData();
            missionListData.setMissionGroup(missionGroup);
            ArrayList arrayList = new ArrayList();
            arrayList.add(missionListData);
            this.f44326i.addAll(arrayList);
            this.f44325h.notifyDataSetChanged();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        int id2 = v11.getId();
        if (id2 == C8207R.id.btnLeft) {
            finish();
        } else if (id2 == C8207R.id.btnRight) {
            if (this.f44322e == 0) {
                m49912e5();
            } else {
                m49914w5();
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.fanzhou.loader.support.DataLoader.OnCompleteListener
    public void onCompleteInBackground(Context context, int loaderId, Result result) {
        if (C26117w.m106865q(result.getRawData())) {
            return;
        }
        switch (loaderId) {
            case 61328:
            case 61329:
            case 61330:
            case 61331:
                m49913t5(result);
                break;
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        Bundle bundleExtra = getIntent().getBundleExtra("args");
        setContentView(C8207R.layout.activity_misson_group);
        if (bundleExtra != null) {
            this.f44322e = bundleExtra.getInt("mode");
            this.f44323f = bundleExtra.getInt("type");
            Object objM47321d = C12265d.m47318b().m47321d("data");
            if (objM47321d == null) {
                this.f44326i = new ArrayList();
            } else {
                this.f44326i = (ArrayList) objM47321d;
            }
            this.f44331n = (MissionGroup) bundleExtra.getParcelable("group");
            if (this.f44322e == 1) {
                this.f44326i.remove(0);
            }
            this.f44327j = (List) C12265d.m47318b().m47321d("attachments");
            if (this.f44323f == 0) {
                this.f44328k = (Course) bundleExtra.getParcelable("course");
            } else {
                this.f44329l = (Group) bundleExtra.getParcelable(CreateTopicActivityNew.f51311b1);
            }
        }
        initView();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
        NBSActionInstrumentation.onItemClickEnter(view, position);
        if (this.f44322e == 1) {
            m49924u5(this.f44326i.get(position).getMissionGroup(), position);
        } else {
            MissionGroup missionGroup = this.f44326i.get(position).getMissionGroup();
            if (this.f44331n != null && C26117w.m106852d(missionGroup.getId(), this.f44331n.getId())) {
                C6518a.m23606k(this, "该活动已在此分组").m23623s();
                NBSActionInstrumentation.onItemClickExit();
                return;
            }
            m49923s5(missionGroup, position);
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

    /* renamed from: q5 */
    public final void m49922q5(Result result) {
        if (result.getStatus() == 1) {
            C6518a.m23606k(this, result.getMessage()).m23623s();
            Intent intent = new Intent();
            intent.putExtra("removeGroup", (ArrayList) this.f44333p);
            intent.putExtra("removeMission", (ArrayList) this.f44332o);
            setResult(-1, intent);
            finish();
            return;
        }
        C6518a.m23606k(this, result.getMessage()).m23623s();
    }

    /* renamed from: s5 */
    public final void m49923s5(MissionGroup missionGroup, int position) {
        String str;
        getSupportLoaderManager().destroyLoader(61328);
        Bundle bundle = new Bundle();
        HashMap map = new HashMap();
        map.put("aids", m49917h5());
        map.put("planId", missionGroup.getId());
        if (this.f44323f == 0) {
            str = String.format(C40492a.m164793k3(), new Object[0]);
        } else {
            str = String.format(C40492a.m164788j3(), new Object[0]);
        }
        bundle.putString("apiUrl", str);
        getSupportLoaderManager().initLoader(61328, bundle, new C12925f(map, missionGroup, ""));
        this.f44324g.setVisibility(0);
    }
}
