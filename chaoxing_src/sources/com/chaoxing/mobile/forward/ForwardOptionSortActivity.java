package com.chaoxing.mobile.forward;

import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ListAdapter;
import android.widget.TextView;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C8207R;
import com.fanzhou.util.C26117w;
import com.mobeta.android.dslv.DragSortListView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ForwardOptionSortActivity extends BaseActivity implements View.OnClickListener, DragSortListView.InterfaceC29071j, AdapterView.OnItemClickListener {

    /* renamed from: a */
    public DragSortListView f46078a;

    /* renamed from: b */
    public TextView f46079b;

    /* renamed from: c */
    public Button f46080c;

    /* renamed from: e */
    public C13445i f46082e;

    /* renamed from: d */
    public ArrayList<ForwardOption> f46081d = new ArrayList<>();

    /* renamed from: f */
    public List<ForwardOption> f46083f = new ArrayList();

    private void initView() {
        TextView textView = (TextView) findViewById(C8207R.id.tvTitle);
        this.f46079b = textView;
        textView.setText(getString(C8207R.string.forward_forward));
        Button button = (Button) findViewById(C8207R.id.btnLeft);
        this.f46080c = button;
        button.setOnClickListener(this);
        DragSortListView dragSortListView = (DragSortListView) findViewById(C8207R.id.listView);
        this.f46078a = dragSortListView;
        dragSortListView.setDragEnabled(false);
        C13445i c13445i = new C13445i(this, m51684U4());
        this.f46082e = c13445i;
        this.f46078a.setAdapter((ListAdapter) c13445i);
        this.f46078a.setOnItemClickListener(this);
    }

    /* renamed from: T4 */
    public final void m51683T4() {
        Intent intent = new Intent();
        intent.putParcelableArrayListExtra("forwardOptionList", this.f46081d);
        setResult(-1, intent);
        finish();
    }

    @Override // com.mobeta.android.dslv.DragSortListView.InterfaceC29071j
    /* renamed from: U */
    public void mo27104U(int from, int to2) {
        if (from == to2) {
            return;
        }
        ArrayList<ForwardOption> arrayList = this.f46081d;
        arrayList.add(to2, arrayList.remove(from));
        this.f46082e.notifyDataSetChanged();
    }

    /* renamed from: U4 */
    public List<ForwardOption> m51684U4() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f46081d);
        ForwardHeader.m51628c0(arrayList);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.addAll(this.f46081d);
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            ForwardOption forwardOption = (ForwardOption) it.next();
            Iterator it2 = arrayList.iterator();
            while (true) {
                if (it2.hasNext()) {
                    if (C26117w.m106852d(forwardOption.getOption(), ((ForwardOption) it2.next()).getOption())) {
                        it.remove();
                        break;
                    }
                }
            }
        }
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            ForwardOption forwardOption2 = (ForwardOption) it3.next();
            if (!forwardOption2.isAvailable() && !C26117w.m106852d(forwardOption2.getOption(), ForwardActivity.f45723Z) && !C26117w.m106852d(forwardOption2.getOption(), ForwardActivity.f45725a0) && !C26117w.m106852d(forwardOption2.getOption(), ForwardActivity.f45716V0)) {
                it3.remove();
            }
        }
        this.f46083f.addAll(arrayList2);
        return this.f46083f;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        m51683T4();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.getId() == C8207R.id.btnLeft) {
            m51683T4();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_forward_option_selector);
        Bundle bundleExtra = getIntent().getBundleExtra("args");
        if (bundleExtra != null) {
            this.f46081d = bundleExtra.getParcelableArrayList("forwardOptionList");
        }
        initView();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
        NBSActionInstrumentation.onItemClickEnter(view, position);
        ForwardOption forwardOption = (ForwardOption) parent.getItemAtPosition(position);
        Intent intent = new Intent();
        intent.putExtra("option", forwardOption);
        intent.putParcelableArrayListExtra("forwardOptionList", this.f46081d);
        setResult(-1, intent);
        finish();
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
}
