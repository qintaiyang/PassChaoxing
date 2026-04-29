package com.chaoxing.mobile.note.p238ui;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Environment;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.TranslateAnimation;
import android.widget.AdapterView;
import android.widget.CheckBox;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.chaoxing.android.res.C6447R;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.bookshelf.imports.C6648f;
import com.chaoxing.bookshelf.imports.C6652j;
import com.chaoxing.bookshelf.imports.ImportFileInfo;
import com.chaoxing.lib_calculator.C7649b;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.clouddisk.C10819v;
import com.chaoxing.mobile.clouddisk.C10849w;
import com.chaoxing.mobile.clouddisk.p219ui.CloudFragment;
import com.chaoxing.mobile.login.C16753a;
import com.chaoxing.mobile.resource.p246ui.ResourceSelectorFragment;
import com.fanzhou.C25727R;
import com.fanzhou.task.C26058b;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.Stack;
import p1133ys.C41761b;
import p20.C38876c;
import p899qv.C39327a;
import r40.InterfaceC39432g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class FileSelectActivity extends BaseActivity implements AdapterView.OnItemClickListener {

    /* renamed from: A */
    public static final int f63643A = 32920;

    /* renamed from: a */
    public CToolbar f63644a;

    /* renamed from: b */
    public TextView f63645b;

    /* renamed from: c */
    public TextView f63646c;

    /* renamed from: d */
    public ListView f63647d;

    /* renamed from: e */
    public View f63648e;

    /* renamed from: f */
    public View f63649f;

    /* renamed from: g */
    public View f63650g;

    /* renamed from: h */
    public C10819v f63651h;

    /* renamed from: i */
    public List<ImportFileInfo> f63652i;

    /* renamed from: j */
    public C6652j f63653j;

    /* renamed from: k */
    public File f63654k;

    /* renamed from: l */
    public Stack<List<ImportFileInfo>> f63655l;

    /* renamed from: n */
    public Animation f63657n;

    /* renamed from: o */
    public Animation f63658o;

    /* renamed from: p */
    public String f63659p;

    /* renamed from: q */
    public String f63660q;

    /* renamed from: r */
    public String f63661r;

    /* renamed from: s */
    public int f63662s;

    /* renamed from: u */
    public String f63664u;

    /* renamed from: v */
    public String f63665v;

    /* renamed from: w */
    public String f63666w;

    /* renamed from: m */
    public Set<ImportFileInfo> f63656m = new HashSet();

    /* renamed from: t */
    public int f63663t = 1;

    /* renamed from: x */
    public int f63667x = CloudFragment.CLOUD_TYPE.TYPE_PERSONAL_CLOUD.ordinal();

    /* renamed from: y */
    public C10819v.b f63668y = new C17726d();

    /* renamed from: z */
    public CToolbar.InterfaceC8173c f63669z = new C17727e();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.FileSelectActivity$a */
    public class AnimationAnimationListenerC17723a implements Animation.AnimationListener {

        /* renamed from: a */
        public final /* synthetic */ View f63670a;

        public AnimationAnimationListenerC17723a(final View val$v) {
            this.f63670a = val$v;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            this.f63670a.setVisibility(8);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.FileSelectActivity$b */
    public class C17724b implements C16753a.c {
        public C17724b() {
        }

        @Override // com.chaoxing.mobile.login.C16753a.c
        /* renamed from: a */
        public void mo35347a() {
            FileSelectActivity.this.m69189l5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.FileSelectActivity$c */
    public class C17725c implements C16753a.d {
        public C17725c() {
        }

        @Override // com.chaoxing.mobile.login.C16753a.d
        public void onCancel() {
            FileSelectActivity.this.finish();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.FileSelectActivity$d */
    public class C17726d implements C10819v.b {
        public C17726d() {
        }

        @Override // com.chaoxing.mobile.clouddisk.C10819v.b
        /* renamed from: a */
        public void mo41191a(boolean selected, ImportFileInfo file) {
            if (!selected) {
                FileSelectActivity.this.f63656m.remove(file);
            } else if (FileSelectActivity.this.f63656m.size() >= FileSelectActivity.this.f63663t) {
                C6518a.m23606k(FileSelectActivity.this, "最多只能选择" + FileSelectActivity.this.f63663t + "个文件哦").m23623s();
                FileSelectActivity.this.f63651h.notifyDataSetChanged();
            } else {
                FileSelectActivity.this.f63656m.add(file);
            }
            FileSelectActivity.this.m69197j5();
        }

        @Override // com.chaoxing.mobile.clouddisk.C10819v.b
        /* renamed from: b */
        public boolean mo41192b(ImportFileInfo file) {
            return FileSelectActivity.this.f63656m.contains(file);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.FileSelectActivity$e */
    public class C17727e implements CToolbar.InterfaceC8173c {
        public C17727e() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View view) {
            if (view == FileSelectActivity.this.f63644a.getLeftAction()) {
                FileSelectActivity.this.finish();
                return;
            }
            if (view != FileSelectActivity.this.f63644a.getRightAction() || FileSelectActivity.this.f63656m.isEmpty()) {
                return;
            }
            Iterator it = FileSelectActivity.this.f63656m.iterator();
            if (it.hasNext()) {
                Intent intent = new Intent();
                intent.putExtra("file", (Serializable) it.next());
                FileSelectActivity.this.setResult(-1, intent);
                FileSelectActivity.this.finish();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.FileSelectActivity$f */
    public class AnimationAnimationListenerC17728f implements Animation.AnimationListener {
        public AnimationAnimationListenerC17728f() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            FileSelectActivity.this.f63650g.setVisibility(0);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.FileSelectActivity$g */
    public class AnimationAnimationListenerC17729g implements Animation.AnimationListener {
        public AnimationAnimationListenerC17729g() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            FileSelectActivity.this.f63650g.setVisibility(8);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.FileSelectActivity$h */
    public class AnimationAnimationListenerC17730h implements Animation.AnimationListener {

        /* renamed from: a */
        public final /* synthetic */ View f63678a;

        public AnimationAnimationListenerC17730h(final View val$v) {
            this.f63678a = val$v;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            this.f63678a.setVisibility(0);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.FileSelectActivity$i */
    public class AnimationAnimationListenerC17731i implements Animation.AnimationListener {

        /* renamed from: a */
        public final /* synthetic */ View f63680a;

        public AnimationAnimationListenerC17731i(final View val$v) {
            this.f63680a = val$v;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            this.f63680a.setVisibility(8);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.FileSelectActivity$j */
    public class AnimationAnimationListenerC17732j implements Animation.AnimationListener {

        /* renamed from: a */
        public final /* synthetic */ View f63682a;

        public AnimationAnimationListenerC17732j(final View val$v) {
            this.f63682a = val$v;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            this.f63682a.setVisibility(0);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.FileSelectActivity$k */
    public class C17733k extends C26058b {

        /* renamed from: a */
        public List<ImportFileInfo> f63684a = new ArrayList();

        public C17733k() {
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            super.onPostExecute(obj);
            if (this.f63684a.isEmpty()) {
                FileSelectActivity.this.f63648e.setVisibility(0);
            } else {
                FileSelectActivity.this.f63648e.setVisibility(8);
                FileSelectActivity.this.f63652i.addAll(this.f63684a);
                FileSelectActivity.this.f63651h.notifyDataSetChanged();
            }
            FileSelectActivity.this.f63655l.push(this.f63684a);
            FileSelectActivity.this.f63649f.setVisibility(8);
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPreExecute() {
            super.onPreExecute();
            FileSelectActivity.this.f63649f.setVisibility(0);
            FileSelectActivity.this.f63648e.setVisibility(8);
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onUpdateProgress(Object obj) {
            super.onUpdateProgress(obj);
            if (obj != null) {
                this.f63684a.add((ImportFileInfo) obj);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l5 */
    public void m69189l5() {
        new C38876c(this).m158743q("android.permission.WRITE_EXTERNAL_STORAGE").subscribe(new InterfaceC39432g() { // from class: com.chaoxing.mobile.note.ui.r
            @Override // r40.InterfaceC39432g
            public final void accept(Object obj) throws Resources.NotFoundException {
                FileSelectActivity.m69177T4(this.f67068a, (Boolean) obj);
            }
        });
    }

    /* renamed from: n5 */
    private String m69190n5(String curpath) {
        return curpath.equals("/") ? "" : curpath.substring(0, curpath.lastIndexOf("/") - 1);
    }

    /* renamed from: q5 */
    private void m69191q5() {
        CToolbar cToolbar = (CToolbar) findViewById(C8207R.id.toolBar);
        this.f63644a = cToolbar;
        cToolbar.getLeftAction().setCompoundDrawablesRelativeWithIntrinsicBounds(C8207R.drawable.cl_ic_toolbar_close_left_24dp, 0, 0, 0);
        this.f63644a.getTitleView().setText("选择要解密的文件");
        this.f63644a.getRightAction().setVisibility(0);
        this.f63644a.getRightAction().setText(getResources().getString(C8207R.string.positive));
        this.f63644a.setOnActionClickListener(this.f63669z);
        this.f63646c = (TextView) findViewById(C8207R.id.tvPath);
        this.f63648e = findViewById(C8207R.id.vEmptyFolder);
        this.f63647d = (ListView) findViewById(C8207R.id.lvFiles);
        this.f63649f = findViewById(C8207R.id.pbWait);
        this.f63645b = (TextView) findViewById(C8207R.id.tvSize);
        this.f63650g = findViewById(C8207R.id.lltopView);
        this.f63647d.setOnItemClickListener(this);
        m69197j5();
    }

    /* renamed from: s5 */
    private void m69192s5(String path) {
        C6652j c6652j = this.f63653j;
        if (c6652j != null && !c6652j.m106460k()) {
            this.f63653j.m106455d(true);
        }
        C6652j c6652j2 = new C6652j(this);
        this.f63653j = c6652j2;
        c6652j2.m24176H(new C17733k());
        this.f63653j.m24173E(new C6648f().m24116b());
        this.f63653j.m106456f(path);
    }

    /* renamed from: t5 */
    private void m69193t5(File file) {
        this.f63654k = file;
        this.f63646c.setText(file.getAbsolutePath());
        this.f63652i.clear();
        this.f63651h.notifyDataSetChanged();
        m69192s5(file.getAbsolutePath());
    }

    /* renamed from: v5 */
    private void m69195v5(final View v11, boolean isShow) {
        if (isShow) {
            if (v11.getVisibility() != 0) {
                AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
                alphaAnimation.setDuration(400L);
                alphaAnimation.setAnimationListener(new AnimationAnimationListenerC17732j(v11));
                v11.startAnimation(alphaAnimation);
                return;
            }
            return;
        }
        if (v11.getVisibility() == 0) {
            AlphaAnimation alphaAnimation2 = new AlphaAnimation(1.0f, 0.0f);
            alphaAnimation2.setDuration(400L);
            alphaAnimation2.setAnimationListener(new AnimationAnimationListenerC17723a(v11));
            v11.startAnimation(alphaAnimation2);
        }
    }

    /* renamed from: w5 */
    private void m69196w5(final View v11, boolean isShow, int showFrom) {
        if (isShow) {
            if (v11.getVisibility() != 0) {
                TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, showFrom, 1, 0.0f);
                translateAnimation.setDuration(400L);
                translateAnimation.setAnimationListener(new AnimationAnimationListenerC17730h(v11));
                v11.startAnimation(translateAnimation);
                return;
            }
            return;
        }
        if (v11.getVisibility() == 0) {
            TranslateAnimation translateAnimation2 = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 0.0f, 1, showFrom);
            translateAnimation2.setDuration(400L);
            translateAnimation2.setAnimationListener(new AnimationAnimationListenerC17731i(v11));
            v11.startAnimation(translateAnimation2);
        }
    }

    /* renamed from: j5 */
    public final void m69197j5() {
        if (this.f63656m.isEmpty()) {
            this.f63644a.getRightAction().setText(C7649b.f24733I);
            this.f63644a.getRightAction().setTextColor(getResources().getColor(C25727R.color.gray_b2b2b2));
            this.f63644a.getRightAction().setEnabled(false);
            this.f63645b.setText("");
            return;
        }
        this.f63644a.getRightAction().setText("确定(" + this.f63656m.size() + ")");
        this.f63644a.getRightAction().setTextColor(getResources().getColor(C8207R.color.chaoxing_blue));
        this.f63644a.getRightAction().setEnabled(true);
        try {
            Iterator<ImportFileInfo> it = this.f63656m.iterator();
            long length = 0;
            while (it.hasNext()) {
                length += it.next().length();
            }
            this.f63645b.setText(C10849w.m41364a(length));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        File file = this.f63654k;
        if (file == null) {
            super.onBackPressed();
            return;
        }
        if (file.getAbsolutePath().equals(Environment.getExternalStorageDirectory().getAbsolutePath())) {
            super.onBackPressed();
            return;
        }
        if (!this.f63655l.isEmpty()) {
            this.f63655l.pop();
        }
        this.f63648e.setVisibility(8);
        File parentFile = this.f63654k.getParentFile();
        this.f63654k = parentFile;
        this.f63646c.setText(parentFile.getAbsolutePath());
        if (this.f63655l.isEmpty()) {
            m69193t5(this.f63654k);
            return;
        }
        this.f63652i.clear();
        this.f63652i.addAll(this.f63655l.peek());
        this.f63651h.notifyDataSetChanged();
    }

    /* renamed from: T4 */
    public static /* synthetic */ void m69177T4(FileSelectActivity fileSelectActivity, Boolean bool) throws Resources.NotFoundException {
        fileSelectActivity.getClass();
        if (bool.booleanValue()) {
            fileSelectActivity.init();
        } else {
            C6518a.m23605j(fileSelectActivity, C25727R.string.fz_permission_write_external_storage).m23623s();
            fileSelectActivity.finish();
        }
    }

    private void init() throws Resources.NotFoundException {
        m69194u5();
        this.f63652i = new ArrayList();
        this.f63655l = new Stack<>();
        C10819v c10819v = new C10819v(this, this.f63652i);
        this.f63651h = c10819v;
        c10819v.m41190c(this.f63668y);
        this.f63647d.setAdapter((ListAdapter) this.f63651h);
        Intent intent = getIntent();
        if (intent != null) {
            String stringExtra = intent.getStringExtra("path");
            this.f63659p = intent.getStringExtra(C41761b.f151458f);
            this.f63660q = intent.getStringExtra("uploadConfig");
            this.f63661r = intent.getStringExtra("uploadParams");
            this.f63662s = intent.getIntExtra("mode", 0);
            this.f63664u = intent.getStringExtra("folderId");
            this.f63665v = intent.getStringExtra("shareId");
            this.f63666w = intent.getStringExtra("fid");
            this.f63663t = intent.getIntExtra(ResourceSelectorFragment.f79089Z, 1);
            this.f63667x = intent.getIntExtra(CloudFragment.f35806r1, CloudFragment.CLOUD_TYPE.TYPE_PERSONAL_CLOUD.ordinal());
            this.f63666w = intent.getStringExtra("fid");
            if (stringExtra == null) {
                m69193t5(new File(Environment.getExternalStorageDirectory().getAbsolutePath()));
            }
        }
    }

    /* renamed from: u5 */
    private void m69194u5() throws Resources.NotFoundException {
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(getApplicationContext(), C6447R.anim.cx_fade_in_short);
        this.f63657n = animationLoadAnimation;
        animationLoadAnimation.setAnimationListener(new AnimationAnimationListenerC17728f());
        Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(getApplicationContext(), C6447R.anim.cx_fade_out_short);
        this.f63658o = animationLoadAnimation2;
        animationLoadAnimation2.setAnimationListener(new AnimationAnimationListenerC17729g());
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode == 32920 && resultCode == -1 && data != null) {
            setResult(-1, data);
            finish();
        }
        super.onActivityResult(requestCode, resultCode, data);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_file_manager);
        m69191q5();
        if (C39327a.f143010P) {
            C16753a.m64943d(this, "当前账号暂未实名认证，根据法律法规规定，使用上传文件到云盘功能时，需要您上传身份信息完成实名认证。", new C17724b(), new C17725c());
        } else {
            m69189l5();
        }
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
        NBSActionInstrumentation.onItemClickEnter(view, position);
        ImportFileInfo importFileInfo = this.f63652i.get(position);
        if (!importFileInfo.isFile()) {
            m69193t5(importFileInfo);
        } else {
            ((CheckBox) view.findViewById(C8207R.id.cb_selector)).setChecked(!r1.isChecked());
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
}
