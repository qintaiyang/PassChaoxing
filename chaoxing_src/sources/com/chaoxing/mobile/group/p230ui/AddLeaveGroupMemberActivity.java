package com.chaoxing.mobile.group.p230ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.p230ui.C15851c;
import com.chaoxing.study.contacts.C24133R;
import com.chaoxing.study.contacts.ContactsDepartmentInfo;
import com.chaoxing.study.contacts.widget.LieaveItemView;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p693js.C35187a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class AddLeaveGroupMemberActivity extends BaseActivity implements AdapterView.OnItemClickListener, View.OnClickListener, C15851c.c {

    /* renamed from: o */
    public static final int f50288o = 65330;

    /* renamed from: b */
    public LinearLayout f50290b;

    /* renamed from: c */
    public TextView f50291c;

    /* renamed from: d */
    public CheckBox f50292d;

    /* renamed from: e */
    public View f50293e;

    /* renamed from: f */
    public Button f50294f;

    /* renamed from: g */
    public Button f50295g;

    /* renamed from: h */
    public ListView f50296h;

    /* renamed from: l */
    public C15851c f50300l;

    /* renamed from: m */
    public C35187a f50301m;

    /* renamed from: a */
    public int f50289a = 0;

    /* renamed from: i */
    public List<ContactsDepartmentInfo> f50297i = new ArrayList();

    /* renamed from: j */
    public List<ContactsDepartmentInfo> f50298j = new ArrayList();

    /* renamed from: k */
    public ArrayList<ContactsDepartmentInfo> f50299k = new ArrayList<>();

    /* renamed from: n */
    public String f50302n = "";

    /* renamed from: W4 */
    private void m56113W4() {
        ArrayList<ContactsDepartmentInfo> arrayList = this.f50299k;
        if (arrayList == null) {
            return;
        }
        Iterator<ContactsDepartmentInfo> it = arrayList.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            it.next();
            i11++;
        }
        this.f50294f.setText(getString(C8207R.string.comment_done) + "(" + i11 + ")");
    }

    private void initData() {
        this.f50291c.setText(getString(C24133R.string.pcenter_contents_selectcontants));
        m56113W4();
        ArrayList parcelableArrayListExtra = getIntent().getParcelableArrayListExtra("DeptItemsData");
        String stringExtra = getIntent().getStringExtra("fid_mu");
        this.f50289a = getIntent().getIntExtra("isChild", 0);
        if (parcelableArrayListExtra == null || parcelableArrayListExtra.size() <= 0 || this.f50289a != 3) {
            this.f50297i = this.f50301m.m139827x(true, stringExtra);
            this.f50300l = new C15851c(this, this.f50297i);
        } else {
            m56116U4(true);
            this.f50292d.setVisibility(0);
            this.f50290b.setVisibility(8);
            this.f50302n = getIntent().getStringExtra("departmentName");
            this.f50291c.setText(this.f50302n + "");
            this.f50300l = new C15851c(this, parcelableArrayListExtra);
        }
        this.f50300l.m61099c(this);
        this.f50300l.m61100d(this.f50299k);
        this.f50296h.setAdapter((ListAdapter) this.f50300l);
    }

    private void initView() {
        this.f50290b = (LinearLayout) findViewById(C8207R.id.itemContainer);
        this.f50291c = (TextView) findViewById(C8207R.id.tvTitle);
        Button button = (Button) findViewById(C8207R.id.btnLeft);
        this.f50295g = button;
        button.setVisibility(0);
        this.f50295g.setOnClickListener(this);
        Button button2 = (Button) findViewById(C8207R.id.btnRight);
        this.f50294f = button2;
        button2.setVisibility(0);
        this.f50294f.setOnClickListener(this);
        ListView listView = (ListView) findViewById(C8207R.id.lv_listview);
        this.f50296h = listView;
        listView.setOnItemClickListener(this);
        View viewFindViewById = findViewById(C8207R.id.pbWait);
        this.f50293e = viewFindViewById;
        viewFindViewById.setVisibility(8);
        CheckBox checkBox = (CheckBox) findViewById(C8207R.id.btnAllSel);
        this.f50292d = checkBox;
        checkBox.setVisibility(8);
        this.f50292d.setOnClickListener(this);
    }

    /* renamed from: T4 */
    public final void m56115T4(ContactsDepartmentInfo departmentInfo) {
        if (departmentInfo != null) {
            int i11 = 0;
            while (true) {
                if (i11 >= this.f50299k.size()) {
                    break;
                }
                if (departmentInfo.getId().equals(this.f50299k.get(i11).getId())) {
                    this.f50299k.remove(i11);
                    break;
                }
                i11++;
            }
            m56113W4();
        }
    }

    /* renamed from: U4 */
    public final void m56116U4(boolean selAll) {
        if (selAll) {
            this.f50292d.setChecked(true);
            this.f50292d.setText(getString(C25727R.string.public_select_all));
        } else {
            this.f50292d.setChecked(false);
            this.f50292d.setText(getString(C25727R.string.public_cancel_select_all));
        }
    }

    @Override // com.chaoxing.mobile.group.p230ui.C15851c.c
    /* renamed from: J1 */
    public void mo56114J1(int position, LieaveItemView itemView) {
        ContactsDepartmentInfo departmentInfo = itemView.getDepartmentInfo();
        if (itemView.m100285b()) {
            this.f50299k.add(departmentInfo);
        } else {
            int i11 = 0;
            while (true) {
                if (i11 >= this.f50299k.size()) {
                    break;
                }
                if (departmentInfo.getId().equals(this.f50299k.get(i11).getId())) {
                    this.f50299k.remove(i11);
                    break;
                }
                i11++;
            }
        }
        m56113W4();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode == 65330 && resultCode == -1 && data != null) {
            setResult(resultCode, data);
            finish();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        int id2 = view.getId();
        if (id2 == C8207R.id.btnRight) {
            ArrayList<ContactsDepartmentInfo> arrayList = this.f50299k;
            if (arrayList != null && arrayList.size() > 0) {
                Intent intent = new Intent();
                intent.putParcelableArrayListExtra("selectedDeptItems", this.f50299k);
                setResult(-1, intent);
                finish();
            } else {
                C6518a.m23606k(this, "请至少选择一个部门!").m23623s();
            }
        } else if (id2 == C8207R.id.btnLeft) {
            setResult(-1);
            finish();
        } else if (id2 == C8207R.id.btnAllSel) {
            if (!this.f50292d.isChecked()) {
                this.f50300l.m61098b();
                m56116U4(false);
            } else {
                this.f50300l.m61097a();
                m56116U4(true);
            }
            m56113W4();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_leave_add_group_member);
        this.f50301m = C35187a.m139803v(this);
        initView();
        initData();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i11, long l11) {
        NBSActionInstrumentation.onItemClickEnter(view, i11);
        Object item = this.f50300l.getItem(i11);
        if (item instanceof ContactsDepartmentInfo) {
            ContactsDepartmentInfo contactsDepartmentInfo = (ContactsDepartmentInfo) item;
            this.f50298j = this.f50301m.m139823s(contactsDepartmentInfo.getId());
            CheckBox checkBox = (CheckBox) view.findViewById(C8207R.id.cb_selected);
            if (this.f50298j.size() > 0) {
                if (checkBox.isChecked()) {
                    checkBox.setChecked(false);
                    m56115T4(contactsDepartmentInfo);
                } else {
                    Intent intent = new Intent(this, (Class<?>) AddLeaveGroupMemberActivity.class);
                    intent.putExtra("isChild", 3);
                    intent.putExtra("departmentName", contactsDepartmentInfo.getName() + "");
                    intent.putParcelableArrayListExtra("DeptItemsData", (ArrayList) this.f50298j);
                    startActivityForResult(intent, 65330);
                }
            } else if (checkBox.isChecked()) {
                checkBox.setChecked(false);
                m56115T4(contactsDepartmentInfo);
            } else {
                checkBox.setChecked(true);
                this.f50299k.add(contactsDepartmentInfo);
                m56113W4();
            }
        }
        NBSActionInstrumentation.onItemClickExit();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        NBSActionInstrumentation.onKeyDownAction(keyCode);
        if (keyCode == 4) {
            setResult(-1);
            finish();
        }
        return super.onKeyDown(keyCode, event);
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
}
