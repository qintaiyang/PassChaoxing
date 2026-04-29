package com.yancy.imageselector;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.reminder.C23932R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yancy.imageselector.ImageSelectorFragment;
import java.io.File;
import java.util.ArrayList;
import l30.C37318c;
import p045b9.C2929l;
import p045b9.InterfaceC2930m;
import p1063wv.C41240a;
import p878q9.C39258a;
import p951t.C40111a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class ImageSelectorActivity extends FragmentActivity implements InterfaceC2930m, ImageSelectorFragment.InterfaceC32232h {

    /* renamed from: h */
    public static final String f124275h = "select_result";

    /* renamed from: a */
    public ArrayList<String> f124276a = new ArrayList<>();

    /* renamed from: b */
    public ImageConfig f124277b;

    /* renamed from: c */
    public View f124278c;

    /* renamed from: d */
    public TextView f124279d;

    /* renamed from: e */
    public TextView f124280e;

    /* renamed from: f */
    public RelativeLayout f124281f;

    /* renamed from: g */
    public String f124282g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.yancy.imageselector.ImageSelectorActivity$a */
    public class C32222a implements Observer<InterfaceC2930m.a> {

        /* renamed from: a */
        public final /* synthetic */ int f124283a;

        public C32222a(int i11) {
            this.f124283a = i11;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable InterfaceC2930m.a aVar) {
            ImageSelectorActivity.this.f124278c.setPadding(ImageSelectorActivity.this.f124278c.getPaddingLeft(), this.f124283a + aVar.f2962a.top, ImageSelectorActivity.this.f124278c.getPaddingRight(), ImageSelectorActivity.this.f124278c.getPaddingBottom());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.yancy.imageselector.ImageSelectorActivity$b */
    public class ViewOnClickListenerC32223b implements View.OnClickListener {
        public ViewOnClickListenerC32223b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            ImageSelectorActivity.this.setResult(0);
            ImageSelectorActivity.this.m131282W4();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.yancy.imageselector.ImageSelectorActivity$c */
    public class ViewOnClickListenerC32224c implements View.OnClickListener {
        public ViewOnClickListenerC32224c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (ImageSelectorActivity.this.f124276a != null && ImageSelectorActivity.this.f124276a.size() > 0) {
                Intent intent = new Intent();
                intent.putStringArrayListExtra(ImageSelectorActivity.f124275h, ImageSelectorActivity.this.f124276a);
                ImageSelectorActivity.this.setResult(-1, intent);
                ImageSelectorActivity.this.m131282W4();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    @Override // com.yancy.imageselector.ImageSelectorFragment.InterfaceC32232h
    /* renamed from: f1 */
    public void mo131285f1(File file) {
        if (file != null) {
            Intent intent = new Intent();
            this.f124276a.add(file.getAbsolutePath());
            intent.putStringArrayListExtra(f124275h, this.f124276a);
            setResult(-1, intent);
            m131282W4();
        }
        if (file != null) {
            if (this.f124277b.m131276m()) {
                m131284U4(file.getAbsolutePath(), this.f124277b.m131264a(), this.f124277b.m131265b(), this.f124277b.m131269f(), this.f124277b.m131270g());
                return;
            }
            Intent intent2 = new Intent();
            this.f124276a.add(file.getAbsolutePath());
            intent2.putStringArrayListExtra(f124275h, this.f124276a);
            setResult(-1, intent2);
            m131282W4();
        }
    }

    private void init() {
        this.f124280e.setTextColor(this.f124277b.m131274k());
        this.f124279d.setTextColor(this.f124277b.m131275l());
        this.f124281f.setBackgroundColor(this.f124277b.m131273j());
        this.f124276a = this.f124277b.m131271h();
        findViewById(C23932R.id.back).setOnClickListener(new ViewOnClickListenerC32223b());
        ArrayList<String> arrayList = this.f124276a;
        if (arrayList == null || arrayList.size() <= 0) {
            this.f124280e.setText(C23932R.string.finish);
            this.f124280e.setEnabled(false);
        } else {
            this.f124280e.setText(((Object) getResources().getText(C23932R.string.finish)) + "(" + this.f124276a.size() + "/" + this.f124277b.m131268e() + ")");
            this.f124280e.setEnabled(true);
        }
        this.f124280e.setOnClickListener(new ViewOnClickListenerC32224c());
    }

    @Override // com.yancy.imageselector.ImageSelectorFragment.InterfaceC32232h
    /* renamed from: K0 */
    public void mo131283K0(String str) {
        if (!this.f124276a.contains(str)) {
            this.f124276a.add(str);
        }
        if (this.f124276a.size() > 0) {
            this.f124280e.setText(((Object) getResources().getText(C23932R.string.finish)) + "(" + this.f124276a.size() + "/" + this.f124277b.m131268e() + ")");
            if (this.f124280e.isEnabled()) {
                return;
            }
            this.f124280e.setEnabled(true);
        }
    }

    /* renamed from: U4 */
    public final void m131284U4(String str, int i11, int i12, int i13, int i14) {
        File file = new File(new File(C39258a.m159706h(this).getDirectory(), this.f124277b.m131266c()), C37318c.m153569a());
        this.f124282g = file.getAbsolutePath();
        Intent intent = new Intent("com.android.camera.action.CROP");
        intent.setDataAndType(Uri.fromFile(new File(str)), "image/*");
        intent.putExtra(C41240a.f149741d, C40111a.f146200j);
        intent.putExtra(C41240a.f149743f, i11);
        intent.putExtra(C41240a.f149744g, i12);
        intent.putExtra("outputX", i13);
        intent.putExtra("outputY", i14);
        intent.putExtra("return-data", false);
        intent.putExtra("output", Uri.fromFile(file));
        startActivityForResult(intent, 1003);
    }

    @Override // com.yancy.imageselector.ImageSelectorFragment.InterfaceC32232h
    /* renamed from: m4 */
    public void mo131286m4(String str) {
        if (this.f124277b.m131276m()) {
            m131284U4(str, this.f124277b.m131264a(), this.f124277b.m131265b(), this.f124277b.m131269f(), this.f124277b.m131270g());
            return;
        }
        Intent intent = new Intent();
        this.f124276a.add(str);
        intent.putStringArrayListExtra(f124275h, this.f124276a);
        setResult(-1, intent);
        m131282W4();
    }

    @Override // com.yancy.imageselector.ImageSelectorFragment.InterfaceC32232h
    /* renamed from: o4 */
    public void mo131287o4(String str) {
        if (this.f124276a.contains(str)) {
            this.f124276a.remove(str);
            this.f124280e.setText(((Object) getResources().getText(C23932R.string.finish)) + "(" + this.f124276a.size() + "/" + this.f124277b.m131268e() + ")");
        } else {
            this.f124280e.setText(((Object) getResources().getText(C23932R.string.finish)) + "(" + this.f124276a.size() + "/" + this.f124277b.m131268e() + ")");
        }
        if (this.f124276a.size() == 0) {
            this.f124280e.setText(C23932R.string.finish);
            this.f124280e.setEnabled(false);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i11, int i12, Intent intent) {
        if (i11 == 1003 && i12 == -1) {
            Intent intent2 = new Intent();
            this.f124276a.add(this.f124282g);
            intent2.putStringArrayListExtra(f124275h, this.f124276a);
            setResult(-1, intent2);
            m131282W4();
        }
        super.onActivityResult(i11, i12, intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: W4 */
    public void m131282W4() {
        finish();
    }

    private void setSystemUI() {
        mo4116Z1(getWindow().getDecorView());
        mo4115L0().observe(this, new C32222a(this.f124278c.getPaddingTop()));
    }

    @Override // p045b9.InterfaceC2930m
    /* renamed from: L0 */
    public /* synthetic */ LiveData mo4115L0() {
        return C2929l.m4112a(this);
    }

    @Override // p045b9.InterfaceC2930m
    /* renamed from: Z1 */
    public /* synthetic */ void mo4116Z1(View view) {
        C2929l.m4113b(this, view);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(bundle);
        setContentView(C23932R.layout.imageselector_activity);
        getWindow().setFlags(67108864, 67108864);
        this.f124277b = C32233a.m131314a();
        View viewFindViewById = findViewById(C23932R.id.imageselector_activity_layout);
        this.f124278c = viewFindViewById;
        viewFindViewById.setBackgroundColor(this.f124277b.m131272i());
        getSupportFragmentManager().beginTransaction().add(C23932R.id.image_grid, Fragment.instantiate(this, ImageSelectorFragment.class.getName(), null)).commit();
        this.f124280e = (TextView) super.findViewById(C23932R.id.title_right);
        this.f124279d = (TextView) super.findViewById(C23932R.id.title_text);
        this.f124281f = (RelativeLayout) super.findViewById(C23932R.id.imageselector_title_bar_layout);
        init();
        setSystemUI();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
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

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }
}
