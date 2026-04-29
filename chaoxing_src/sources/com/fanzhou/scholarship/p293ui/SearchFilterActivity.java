package com.fanzhou.scholarship.p293ui;

import android.R;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import com.chaoxing.core.DefaultActivity;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class SearchFilterActivity extends DefaultActivity {

    /* renamed from: a */
    public View f99548a;

    /* renamed from: b */
    public LinearLayout f99549b;

    /* renamed from: c */
    public EditText f99550c;

    /* renamed from: d */
    public Spinner f99551d;

    /* renamed from: e */
    public Spinner f99552e;

    /* renamed from: f */
    public Spinner f99553f;

    /* renamed from: g */
    public LinearLayout f99554g;

    /* renamed from: h */
    public final int f99555h = 0;

    /* renamed from: i */
    public final int f99556i = 1;

    /* renamed from: j */
    public final int f99557j = 0;

    /* renamed from: k */
    public final int f99558k = 1;

    /* renamed from: l */
    public final int f99559l = 0;

    /* renamed from: m */
    public final int f99560m = 1;

    /* renamed from: n */
    public final int f99561n = 2;

    /* renamed from: o */
    public final int f99562o = 3;

    /* renamed from: p */
    public final int f99563p = 3;

    /* renamed from: q */
    public final int f99564q = 1;

    /* renamed from: r */
    public final int f99565r = 2;

    /* renamed from: s */
    public final int f99566s = 3;

    /* renamed from: t */
    public final int f99567t = 4;

    /* renamed from: u */
    public final int f99568u = 5;

    /* renamed from: v */
    public final int f99569v = 4;

    /* renamed from: w */
    public int f99570w = 0;

    /* renamed from: x */
    public int f99571x = 1;

    /* renamed from: y */
    public int f99572y = 2;

    /* renamed from: z */
    public int f99573z = 3;

    /* renamed from: A */
    public int f99542A = 4;

    /* renamed from: B */
    public int f99543B = 0;

    /* renamed from: C */
    public int f99544C = 0;

    /* renamed from: D */
    public int f99545D = 0;

    /* renamed from: E */
    public int f99546E = 0;

    /* renamed from: F */
    public AdapterView.OnItemSelectedListener f99547F = new C25987a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.fanzhou.scholarship.ui.SearchFilterActivity$a */
    public class C25987a implements AdapterView.OnItemSelectedListener {
        public C25987a() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView<?> parent, View view, int postion, long id2) {
            NBSActionInstrumentation.onItemSelectedEnter(view, postion);
            if (parent.equals(SearchFilterActivity.this.f99551d)) {
                SearchFilterActivity searchFilterActivity = SearchFilterActivity.this;
                searchFilterActivity.f99543B = searchFilterActivity.f99573z;
                if (searchFilterActivity.f99544C == postion) {
                    NBSActionInstrumentation.onItemSelectedExit();
                    return;
                }
                searchFilterActivity.f99544C = postion;
            } else if (parent.equals(SearchFilterActivity.this.f99552e)) {
                SearchFilterActivity searchFilterActivity2 = SearchFilterActivity.this;
                searchFilterActivity2.f99543B = searchFilterActivity2.f99570w;
                if (searchFilterActivity2.f99545D == postion) {
                    NBSActionInstrumentation.onItemSelectedExit();
                    return;
                }
                searchFilterActivity2.f99545D = postion;
            } else if (parent.equals(SearchFilterActivity.this.f99553f)) {
                SearchFilterActivity searchFilterActivity3 = SearchFilterActivity.this;
                searchFilterActivity3.f99543B = searchFilterActivity3.f99542A;
                if (searchFilterActivity3.f99546E == postion) {
                    NBSActionInstrumentation.onItemSelectedExit();
                    return;
                }
                if (postion == 0) {
                    searchFilterActivity3.m106148c5(searchFilterActivity3.f99551d, C25727R.array.all_field_bookch);
                } else {
                    searchFilterActivity3.m106148c5(searchFilterActivity3.f99551d, C25727R.array.all_field_booken);
                }
                SearchFilterActivity searchFilterActivity4 = SearchFilterActivity.this;
                searchFilterActivity4.f99546E = postion;
                searchFilterActivity4.f99544C = 0;
            }
            NBSActionInstrumentation.onItemSelectedExit();
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView<?> parent) {
        }
    }

    /* renamed from: X4 */
    public ArrayAdapter<CharSequence> m106145X4(int res) {
        ArrayAdapter<CharSequence> arrayAdapterCreateFromResource = ArrayAdapter.createFromResource(this, res, C25727R.layout.spinner_item);
        arrayAdapterCreateFromResource.setDropDownViewResource(R.layout.simple_spinner_dropdown_item);
        return arrayAdapterCreateFromResource;
    }

    /* renamed from: b5 */
    public final void m106147b5() {
        ArrayAdapter<CharSequence> arrayAdapterCreateFromResource = ArrayAdapter.createFromResource(this, C25727R.array.all_field_bookch, C25727R.layout.spinner_item);
        arrayAdapterCreateFromResource.setDropDownViewResource(R.layout.simple_spinner_dropdown_item);
        this.f99551d.setAdapter((SpinnerAdapter) arrayAdapterCreateFromResource);
        ArrayAdapter<CharSequence> arrayAdapterCreateFromResource2 = ArrayAdapter.createFromResource(this, C25727R.array.by_relation, C25727R.layout.spinner_item);
        arrayAdapterCreateFromResource.setDropDownViewResource(R.layout.simple_spinner_dropdown_item);
        this.f99552e.setAdapter((SpinnerAdapter) arrayAdapterCreateFromResource2);
        ArrayAdapter<CharSequence> arrayAdapterCreateFromResource3 = ArrayAdapter.createFromResource(this, C25727R.array.by_language, C25727R.layout.spinner_item);
        arrayAdapterCreateFromResource.setDropDownViewResource(R.layout.simple_spinner_dropdown_item);
        this.f99553f.setAdapter((SpinnerAdapter) arrayAdapterCreateFromResource3);
        this.f99551d.setOnItemSelectedListener(this.f99547F);
        this.f99552e.setOnItemSelectedListener(this.f99547F);
        this.f99553f.setOnItemSelectedListener(this.f99547F);
    }

    /* renamed from: a5 */
    public final void m106146a5() {
        View viewInflate = LayoutInflater.from(this).inflate(C25727R.layout.search_filter_view, (ViewGroup) null);
        this.f99548a = viewInflate;
        this.f99549b = (LinearLayout) viewInflate.findViewById(C25727R.id.llFilterView);
        this.f99550c = (EditText) this.f99548a.findViewById(C25727R.id.etSecondSearch);
        this.f99551d = (Spinner) this.f99548a.findViewById(C25727R.id.loAllField).findViewById(C25727R.id.spinner);
        this.f99552e = (Spinner) this.f99548a.findViewById(C25727R.id.loRelation).findViewById(C25727R.id.spinner);
        this.f99553f = (Spinner) this.f99548a.findViewById(C25727R.id.loLanguage).findViewById(C25727R.id.spinner);
        this.f99554g = (LinearLayout) this.f99548a.findViewById(C25727R.id.llSecondSearch);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C25727R.layout.search_filter_view);
        m106146a5();
        m106147b5();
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

    @Override // com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }

    /* renamed from: c5 */
    public final void m106148c5(Spinner spAllField2, int allFieldBookch) {
    }
}
