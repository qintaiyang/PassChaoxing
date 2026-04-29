package com.chaoxing.mobile.group.branch;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.widget.ActionView;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.fanya.view.WheelView;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.bean.CreatedGroupFolder;
import com.chaoxing.mobile.group.viewmodel.GroupFolderEditorViewModel;
import com.fanzhou.loader.Data1;
import com.fanzhou.loader.SimpleData;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import de.C32518b;
import java.util.ArrayList;
import jm.C35164d;
import p1119yd.C41628a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class GroupFolderEditorActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: m */
    public static final String f46986m = "option";

    /* renamed from: n */
    public static final String f46987n = "create";

    /* renamed from: o */
    public static final String f46988o = "edit";

    /* renamed from: a */
    public CToolbar f46989a;

    /* renamed from: b */
    public ActionView f46990b;

    /* renamed from: c */
    public ActionView f46991c;

    /* renamed from: d */
    public AppCompatTextView f46992d;

    /* renamed from: e */
    public ActionView f46993e;

    /* renamed from: f */
    public EditText f46994f;

    /* renamed from: g */
    public ImageView f46995g;

    /* renamed from: h */
    public View f46996h;

    /* renamed from: i */
    public String f46997i;

    /* renamed from: j */
    public Group f46998j;

    /* renamed from: k */
    public GroupFolderEditorViewModel f46999k;

    /* renamed from: l */
    public CToolbar.InterfaceC8173c f47000l = new C13733b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.GroupFolderEditorActivity$a */
    public class C13732a implements TextWatcher {
        public C13732a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            int length = editable.toString().trim().length();
            if (length > 16) {
                GroupFolderEditorActivity.this.f46994f.setText(editable.toString().substring(0, 16));
                GroupFolderEditorActivity.this.f46994f.setSelection(16);
                C6518a.m23606k(GroupFolderEditorActivity.this, "最多输入16个字哦").m23623s();
            }
            GroupFolderEditorActivity.this.m52720w5();
            if (length > 0) {
                GroupFolderEditorActivity.this.f46995g.setVisibility(0);
            } else {
                GroupFolderEditorActivity.this.f46995g.setVisibility(8);
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i22) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i22) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.GroupFolderEditorActivity$b */
    public class C13733b implements CToolbar.InterfaceC8173c {
        public C13733b() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View view) {
            if (view == GroupFolderEditorActivity.this.f46990b) {
                GroupFolderEditorActivity.this.m52718q5();
                GroupFolderEditorActivity.this.setResult(0);
                GroupFolderEditorActivity.this.finish();
            } else if (view == GroupFolderEditorActivity.this.f46993e) {
                GroupFolderEditorActivity.this.m52721x5();
            }
        }
    }

    /* renamed from: g5 */
    private void m52716g5() {
        String strTrim = this.f46994f.getText().toString().trim();
        GroupFolderEditorViewModel groupFolderEditorViewModel = this.f46999k;
        Group group = this.f46998j;
        groupFolderEditorViewModel.m61600a(strTrim, group == null ? null : group.getId()).observe(this, new Observer() { // from class: com.chaoxing.mobile.group.branch.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                GroupFolderEditorActivity.m52707T4(this.f48389a, (C32518b) obj);
            }
        });
    }

    /* renamed from: j5 */
    public static Intent m52717j5(Context context, Group folder) {
        Intent intent = new Intent(context, (Class<?>) GroupFolderEditorActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("option", "create");
        bundle.putParcelable("folder", folder);
        intent.putExtra("args", bundle);
        return intent;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: w5 */
    public void m52720w5() {
        this.f46993e.setText(C8207R.string.sure);
        if (this.f46994f.getText().length() > 0) {
            this.f46993e.setTextColor(Color.parseColor(WheelView.f45509w));
            this.f46993e.setVisibility(0);
        } else {
            this.f46993e.setTextColor(Color.parseColor("#999999"));
            this.f46993e.setVisibility(0);
        }
    }

    /* renamed from: h5 */
    public final Group m52722h5(CreatedGroupFolder createdFolder) {
        Group group = new Group();
        group.setIsFolder(1);
        group.setId(createdFolder.getId() + "");
        group.setName(createdFolder.getName());
        group.setList(new ArrayList());
        return group;
    }

    /* renamed from: i5 */
    public final void m52723i5() {
        String strTrim = this.f46994f.getText().toString().trim();
        Group group = this.f46998j;
        this.f46999k.m61601b(group == null ? "" : group.getId(), strTrim).observe(this, new Observer() { // from class: com.chaoxing.mobile.group.branch.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                GroupFolderEditorActivity.m52708U4(this.f48386a, (C32518b) obj);
            }
        });
    }

    /* renamed from: l5 */
    public final void m52724l5(Data1<CreatedGroupFolder> result) {
        if (result != null) {
            if (result.getResult() != 1) {
                C6518a.m23606k(this, result.getErrorMsg()).m23623s();
                return;
            }
            m52718q5();
            CreatedGroupFolder data = result.getData();
            Group groupM52722h5 = data != null ? m52722h5(data) : null;
            Intent intent = new Intent();
            Bundle bundle = new Bundle();
            bundle.putParcelable("folder", groupM52722h5);
            intent.putExtra("result", bundle);
            setResult(-1, intent);
            finish();
        }
    }

    /* renamed from: n5 */
    public final void m52725n5(SimpleData result) {
        if (result != null) {
            if (result.getResult() != 1) {
                C6518a.m23606k(this, result.getErrorMsg()).m23623s();
                return;
            }
            m52718q5();
            this.f46998j.setName(this.f46994f.getText().toString().trim());
            Intent intent = new Intent();
            Bundle bundle = new Bundle();
            bundle.putString("option", this.f46997i);
            bundle.putParcelable("folder", this.f46998j);
            intent.putExtra("result", bundle);
            setResult(-1, intent);
            finish();
        }
    }

    /* renamed from: t5 */
    public final void m52726t5() {
        CToolbar cToolbar = (CToolbar) findViewById(C8207R.id.toolbar);
        this.f46989a = cToolbar;
        cToolbar.setOnActionClickListener(this.f47000l);
        this.f46990b = this.f46989a.getLeftAction();
        this.f46992d = this.f46989a.getTitleView();
        if (m52727u5()) {
            this.f46992d.setText(getString(C8207R.string.menu_group_list_new_folder));
        } else if (m52728v5()) {
            this.f46992d.setText(getString(C8207R.string.note_Rename));
        }
        this.f46993e = this.f46989a.getRightAction();
    }

    /* renamed from: u5 */
    public final boolean m52727u5() {
        return "create".equals(this.f46997i);
    }

    /* renamed from: v5 */
    public final boolean m52728v5() {
        return "edit".equals(this.f46997i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: T4 */
    public static /* synthetic */ void m52707T4(GroupFolderEditorActivity groupFolderEditorActivity, C32518b c32518b) {
        groupFolderEditorActivity.getClass();
        if (c32518b.m132375f()) {
            groupFolderEditorActivity.f46996h.setVisibility(0);
            groupFolderEditorActivity.f46993e.setEnabled(false);
            return;
        }
        groupFolderEditorActivity.f46996h.setVisibility(8);
        groupFolderEditorActivity.f46993e.setEnabled(true);
        if (c32518b.m132376g()) {
            groupFolderEditorActivity.m52724l5((Data1) c32518b.f125855c);
        } else if (c32518b.m132373d()) {
            C6518a.m23606k(groupFolderEditorActivity, C41628a.m168537a(c32518b.f125856d)).m23623s();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: U4 */
    public static /* synthetic */ void m52708U4(GroupFolderEditorActivity groupFolderEditorActivity, C32518b c32518b) {
        groupFolderEditorActivity.getClass();
        if (c32518b.m132375f()) {
            groupFolderEditorActivity.f46996h.setVisibility(0);
            groupFolderEditorActivity.f46993e.setEnabled(false);
            return;
        }
        groupFolderEditorActivity.f46996h.setVisibility(8);
        groupFolderEditorActivity.f46993e.setEnabled(true);
        if (c32518b.m132376g()) {
            groupFolderEditorActivity.m52725n5((SimpleData) c32518b.f125855c);
        } else if (c32518b.m132373d()) {
            C6518a.m23606k(groupFolderEditorActivity, C41628a.m168537a(c32518b.f125856d)).m23623s();
        }
    }

    private void initView() {
        m52726t5();
        EditText editText = (EditText) findViewById(C8207R.id.et_name);
        this.f46994f = editText;
        editText.requestFocus();
        this.f46994f.addTextChangedListener(new C13732a());
        ImageView imageView = (ImageView) findViewById(C8207R.id.iv_clear);
        this.f46995g = imageView;
        imageView.setOnClickListener(this);
        this.f46996h = findViewById(C8207R.id.loading);
        m52720w5();
        m52719s5();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q5 */
    public void m52718q5() {
        ((InputMethodManager) getApplicationContext().getSystemService("input_method")).hideSoftInputFromWindow(this.f46994f.getWindowToken(), 0);
    }

    /* renamed from: s5 */
    private void m52719s5() {
        if (m52728v5()) {
            this.f46994f.setText(this.f46998j.getName());
            EditText editText = this.f46994f;
            editText.setSelection(editText.length());
            this.f46995g.setVisibility(0);
            return;
        }
        this.f46995g.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: x5 */
    public void m52721x5() {
        m52718q5();
        if (m52727u5()) {
            m52716g5();
        } else if (m52728v5()) {
            m52723i5();
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view.getId() == C8207R.id.iv_clear) {
            this.f46994f.setText("");
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_group_folder_editor);
        this.f46999k = (GroupFolderEditorViewModel) new ViewModelProvider(this).get(GroupFolderEditorViewModel.class);
        Bundle bundleExtra = getIntent().getBundleExtra("args");
        this.f46997i = bundleExtra.getString("option");
        if (m52728v5()) {
            this.f46998j = (Group) bundleExtra.getParcelable("folder");
            C35164d.m139654d(5);
        } else if (m52727u5()) {
            this.f46998j = (Group) bundleExtra.getParcelable("folder");
            C35164d.m139652b();
        } else {
            m52718q5();
            finish();
            NBSAppInstrumentation.activityCreateEndIns();
            return;
        }
        initView();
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
}
