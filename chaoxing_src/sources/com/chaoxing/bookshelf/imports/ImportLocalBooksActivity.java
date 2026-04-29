package com.chaoxing.bookshelf.imports;

import android.content.Context;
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
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.chaoxing.android.res.C6447R;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.bookshelf.dao.C6619i;
import com.chaoxing.core.DefaultFragmentActivity;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.dao.InterfaceC6831d;
import com.chaoxing.dao.InterfaceC6834g;
import com.chaoxing.dao.SqliteBookDao;
import com.fanzhou.C25727R;
import com.fanzhou.task.C26058b;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;
import mm.C37784b;
import p20.C38876c;
import r40.InterfaceC39432g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ImportLocalBooksActivity extends DefaultFragmentActivity implements View.OnClickListener, AdapterView.OnItemClickListener {

    /* renamed from: a */
    public TextView f20528a;

    /* renamed from: b */
    public Button f20529b;

    /* renamed from: c */
    public ImageView f20530c;

    /* renamed from: d */
    public TextView f20531d;

    /* renamed from: e */
    public Button f20532e;

    /* renamed from: f */
    public ListView f20533f;

    /* renamed from: g */
    public View f20534g;

    /* renamed from: h */
    public View f20535h;

    /* renamed from: i */
    public View f20536i;

    /* renamed from: j */
    public View f20537j;

    /* renamed from: k */
    public TextView f20538k;

    /* renamed from: l */
    public View f20539l;

    /* renamed from: m */
    public C6654l f20540m;

    /* renamed from: n */
    public C6647e f20541n;

    /* renamed from: o */
    public List<ImportFileInfo> f20542o;

    /* renamed from: p */
    public C6652j f20543p;

    /* renamed from: q */
    public C6650h f20544q;

    /* renamed from: r */
    public File f20545r;

    /* renamed from: s */
    public Stack<List<ImportFileInfo>> f20546s;

    /* renamed from: u */
    public Animation f20548u;

    /* renamed from: v */
    public Animation f20549v;

    /* renamed from: w */
    public InterfaceC6834g f20550w;

    /* renamed from: x */
    public InterfaceC6831d f20551x;

    /* renamed from: z */
    public C38876c f20553z;

    /* renamed from: t */
    public Context f20547t = this;

    /* renamed from: y */
    public String f20552y = C37784b.m155439e();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.bookshelf.imports.ImportLocalBooksActivity$a */
    public class AnimationAnimationListenerC6628a implements Animation.AnimationListener {
        public AnimationAnimationListenerC6628a() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            ImportLocalBooksActivity.this.f20539l.setVisibility(0);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.bookshelf.imports.ImportLocalBooksActivity$b */
    public class AnimationAnimationListenerC6629b implements Animation.AnimationListener {
        public AnimationAnimationListenerC6629b() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            ImportLocalBooksActivity.this.f20539l.setVisibility(8);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.bookshelf.imports.ImportLocalBooksActivity$c */
    public class AnimationAnimationListenerC6630c implements Animation.AnimationListener {

        /* renamed from: a */
        public final /* synthetic */ View f20556a;

        public AnimationAnimationListenerC6630c(final View val$v) {
            this.f20556a = val$v;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            this.f20556a.setVisibility(0);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.bookshelf.imports.ImportLocalBooksActivity$d */
    public class AnimationAnimationListenerC6631d implements Animation.AnimationListener {

        /* renamed from: a */
        public final /* synthetic */ View f20558a;

        public AnimationAnimationListenerC6631d(final View val$v) {
            this.f20558a = val$v;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            this.f20558a.setVisibility(8);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.bookshelf.imports.ImportLocalBooksActivity$e */
    public class AnimationAnimationListenerC6632e implements Animation.AnimationListener {

        /* renamed from: a */
        public final /* synthetic */ View f20560a;

        public AnimationAnimationListenerC6632e(final View val$v) {
            this.f20560a = val$v;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            this.f20560a.setVisibility(0);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.bookshelf.imports.ImportLocalBooksActivity$f */
    public class AnimationAnimationListenerC6633f implements Animation.AnimationListener {

        /* renamed from: a */
        public final /* synthetic */ View f20562a;

        public AnimationAnimationListenerC6633f(final View val$v) {
            this.f20562a = val$v;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            this.f20562a.setVisibility(8);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.bookshelf.imports.ImportLocalBooksActivity$g */
    public class C6634g extends C26058b {

        /* renamed from: a */
        public List<ImportFileInfo> f20564a = new ArrayList();

        public C6634g() {
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            super.onPostExecute(obj);
            if (this.f20564a.isEmpty()) {
                ImportLocalBooksActivity.this.f20534g.setVisibility(0);
            } else {
                ImportLocalBooksActivity.this.f20534g.setVisibility(8);
                ImportLocalBooksActivity.this.f20542o.addAll(this.f20564a);
                ImportLocalBooksActivity.this.f20541n.notifyDataSetChanged();
            }
            ImportLocalBooksActivity.this.f20546s.push(this.f20564a);
            ImportLocalBooksActivity.this.f20535h.setVisibility(8);
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPreExecute() {
            super.onPreExecute();
            ImportLocalBooksActivity.this.f20535h.setVisibility(0);
            ImportLocalBooksActivity.this.f20534g.setVisibility(8);
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onUpdateProgress(Object obj) {
            super.onUpdateProgress(obj);
            if (obj != null) {
                this.f20564a.add((ImportFileInfo) obj);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.bookshelf.imports.ImportLocalBooksActivity$h */
    public class C6635h extends C26058b {

        /* renamed from: a */
        public int f20566a;

        /* renamed from: b */
        public int f20567b;

        public C6635h() {
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            super.onPostExecute(obj);
            ImportLocalBooksActivity importLocalBooksActivity = ImportLocalBooksActivity.this;
            importLocalBooksActivity.m24071w5(importLocalBooksActivity.f20536i, false);
            ImportLocalBooksActivity importLocalBooksActivity2 = ImportLocalBooksActivity.this;
            importLocalBooksActivity2.m24072x5(importLocalBooksActivity2.f20537j, false, 1);
            C6518a.m23606k(ImportLocalBooksActivity.this.getApplicationContext(), ImportLocalBooksActivity.this.getString(C25727R.string.import_success_import_books, Integer.valueOf(this.f20566a))).m23623s();
            ImportLocalBooksActivity.this.f20541n.m24111b();
            ImportLocalBooksActivity.this.f20541n.notifyDataSetChanged();
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPreExecute() {
            super.onPreExecute();
            ImportLocalBooksActivity importLocalBooksActivity = ImportLocalBooksActivity.this;
            importLocalBooksActivity.m24071w5(importLocalBooksActivity.f20536i, true);
            ImportLocalBooksActivity importLocalBooksActivity2 = ImportLocalBooksActivity.this;
            importLocalBooksActivity2.m24072x5(importLocalBooksActivity2.f20537j, true, 1);
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onUpdateProgress(Object obj) {
            super.onUpdateProgress(obj);
            if (obj != null) {
                ImportFileInfo importFileInfo = (ImportFileInfo) obj;
                if (importFileInfo.isImported()) {
                    this.f20566a++;
                } else {
                    this.f20567b++;
                    C6518a.m23606k(ImportLocalBooksActivity.this.getApplicationContext(), ImportLocalBooksActivity.this.getString(C25727R.string.import_fail, importFileInfo.getName())).m23623s();
                }
                ImportLocalBooksActivity.this.f20538k.setText(ImportLocalBooksActivity.this.getString(C25727R.string.importing_file_progress, importFileInfo.getName(), Integer.valueOf(this.f20566a), Integer.valueOf(ImportLocalBooksActivity.this.f20541n.m24112c())));
                Button button = ImportLocalBooksActivity.this.f20532e;
                ImportLocalBooksActivity importLocalBooksActivity = ImportLocalBooksActivity.this;
                button.setText(importLocalBooksActivity.getString(C25727R.string.import_to_bookshelf, Integer.valueOf((importLocalBooksActivity.f20541n.m24112c() - this.f20566a) - this.f20567b)));
                ImportLocalBooksActivity.this.f20541n.notifyDataSetChanged();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.bookshelf.imports.ImportLocalBooksActivity$i */
    public class C6636i implements PopupWindow.OnDismissListener {
        public C6636i() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            if (ImportLocalBooksActivity.this.f20540m != null) {
                ImportLocalBooksActivity.this.f20540m.m24200n();
            }
            ImportLocalBooksActivity.this.f20539l.startAnimation(ImportLocalBooksActivity.this.f20549v);
        }
    }

    /* renamed from: s5 */
    private void m24065s5() {
        this.f20528a = (TextView) view(C25727R.id.tvPath);
        this.f20529b = (Button) view(C25727R.id.btnScan);
        this.f20530c = (ImageView) view(C25727R.id.btnBack);
        this.f20531d = (TextView) view(C25727R.id.btnBackprlevel);
        this.f20534g = view(C25727R.id.vEmptyFolder);
        this.f20533f = (ListView) view(C25727R.id.lvFiles);
        this.f20535h = view(C25727R.id.pbWait);
        this.f20536i = view(C25727R.id.vBlackLayer);
        this.f20537j = view(C25727R.id.vImportPorgress);
        this.f20538k = (TextView) view(C25727R.id.tvImporting);
        this.f20532e = (Button) view(C25727R.id.btnImport);
        this.f20539l = view(C25727R.id.lltopView);
        this.f20532e.setOnClickListener(this);
        this.f20529b.setOnClickListener(this);
        this.f20530c.setOnClickListener(this);
        this.f20533f.setOnItemClickListener(this);
        this.f20538k.setText(C25727R.string.import_ing);
        this.f20531d.setOnClickListener(this);
    }

    /* renamed from: n5 */
    public final String m24066n5(String curpath) {
        return curpath.equals("/") ? "" : curpath.substring(0, curpath.lastIndexOf("/") - 1);
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f20545r.getAbsolutePath().equals("/")) {
            super.onBackPressed();
            return;
        }
        if (!this.f20546s.isEmpty()) {
            this.f20546s.pop();
        }
        this.f20534g.setVisibility(8);
        File parentFile = this.f20545r.getParentFile();
        this.f20545r = parentFile;
        this.f20528a.setText(parentFile.getAbsolutePath());
        if (this.f20546s.isEmpty()) {
            m24069u5(this.f20545r);
            return;
        }
        this.f20542o.clear();
        this.f20542o.addAll(this.f20546s.peek());
        this.f20541n.notifyDataSetChanged();
    }

    /* renamed from: q5 */
    public final void m24067q5() {
        C6650h c6650h = this.f20544q;
        if (c6650h != null && !c6650h.m106460k()) {
            this.f20544q.m106455d(true);
        }
        C6650h c6650h2 = new C6650h(this);
        this.f20544q = c6650h2;
        c6650h2.m24155L(this.f20551x);
        this.f20544q.m24161R(this.f20550w);
        this.f20544q.m24160Q(this.f20541n.m24113d());
        this.f20544q.m24159P(new C6635h());
        this.f20544q.m24162S(this.f20552y);
        this.f20544q.m106456f(new Void[0]);
    }

    /* renamed from: t5 */
    public final void m24068t5(String path) {
        C6652j c6652j = this.f20543p;
        if (c6652j != null && !c6652j.m106460k()) {
            this.f20543p.m106455d(true);
        }
        C6652j c6652j2 = new C6652j(this);
        this.f20543p = c6652j2;
        c6652j2.m24176H(new C6634g());
        this.f20543p.m24173E(new C6648f().m24116b());
        this.f20543p.m24175G(new C6644b());
        this.f20543p.m24172D(this.f20551x);
        this.f20543p.m24177I(this.f20550w);
        this.f20543p.m106456f(path);
    }

    /* renamed from: u5 */
    public final void m24069u5(File file) {
        this.f20541n.m24111b();
        this.f20532e.setVisibility(8);
        this.f20545r = file;
        this.f20528a.setText(file.getAbsolutePath());
        this.f20542o.clear();
        this.f20541n.notifyDataSetChanged();
        m24068t5(file.getAbsolutePath());
    }

    /* renamed from: w5 */
    public final void m24071w5(final View v11, boolean isShow) {
        if (isShow) {
            if (v11.getVisibility() != 0) {
                AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
                alphaAnimation.setDuration(400L);
                alphaAnimation.setAnimationListener(new AnimationAnimationListenerC6632e(v11));
                v11.startAnimation(alphaAnimation);
                return;
            }
            return;
        }
        if (v11.getVisibility() == 0) {
            AlphaAnimation alphaAnimation2 = new AlphaAnimation(1.0f, 0.0f);
            alphaAnimation2.setDuration(400L);
            alphaAnimation2.setAnimationListener(new AnimationAnimationListenerC6633f(v11));
            v11.startAnimation(alphaAnimation2);
        }
    }

    /* renamed from: x5 */
    public final void m24072x5(final View v11, boolean isShow, int showFrom) {
        if (isShow) {
            if (v11.getVisibility() != 0) {
                TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, showFrom, 1, 0.0f);
                translateAnimation.setDuration(400L);
                translateAnimation.setAnimationListener(new AnimationAnimationListenerC6630c(v11));
                v11.startAnimation(translateAnimation);
                return;
            }
            return;
        }
        if (v11.getVisibility() == 0) {
            TranslateAnimation translateAnimation2 = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 0.0f, 1, showFrom);
            translateAnimation2.setDuration(400L);
            translateAnimation2.setAnimationListener(new AnimationAnimationListenerC6631d(v11));
            v11.startAnimation(translateAnimation2);
        }
    }

    /* renamed from: Q4 */
    public static /* synthetic */ void m24050Q4(ImportLocalBooksActivity importLocalBooksActivity, Boolean bool) throws Resources.NotFoundException {
        importLocalBooksActivity.getClass();
        if (bool.booleanValue()) {
            importLocalBooksActivity.m24065s5();
            importLocalBooksActivity.m24070v5();
            importLocalBooksActivity.f20542o = new ArrayList();
            importLocalBooksActivity.f20546s = new Stack<>();
            C6647e c6647e = new C6647e(importLocalBooksActivity, importLocalBooksActivity.f20542o);
            importLocalBooksActivity.f20541n = c6647e;
            importLocalBooksActivity.f20533f.setAdapter((ListAdapter) c6647e);
            String stringExtra = importLocalBooksActivity.getIntent().getStringExtra("path");
            if (stringExtra == null) {
                stringExtra = Environment.getExternalStorageDirectory().getAbsolutePath();
            }
            importLocalBooksActivity.m24069u5(new File(stringExtra));
            return;
        }
        C6518a.m23605j(importLocalBooksActivity, C25727R.string.fz_permission_write_external_storage).m23623s();
        importLocalBooksActivity.finish();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        int id2 = v11.getId();
        if (id2 == C25727R.id.btnImport) {
            if (this.f20541n.m24112c() > 0) {
                m24067q5();
            } else {
                C6518a.m23605j(getApplicationContext(), C25727R.string.import_please_select_file).m23623s();
            }
        } else if (id2 == C25727R.id.btnBack) {
            finish();
        } else if (id2 == C25727R.id.btnBackprlevel) {
            onBackPressed();
        } else if (id2 == C25727R.id.btnScan) {
            C6654l c6654l = new C6654l(this.f20547t, this.f20545r.getAbsolutePath(), 0);
            this.f20540m = c6654l;
            c6654l.setOnDismissListener(new C6636i());
            this.f20540m.showAtLocation(getWindow().getDecorView(), 80, 0, 0);
            C6778g.m24682d().m24684b(this.f20540m);
            this.f20539l.setVisibility(0);
            this.f20539l.startAnimation(this.f20548u);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C25727R.layout.add_book_import_local);
        this.f20550w = new C6619i(this);
        this.f20551x = new SqliteBookDao(this);
        C38876c c38876c = new C38876c(this);
        this.f20553z = c38876c;
        c38876c.m158743q("android.permission.WRITE_EXTERNAL_STORAGE").subscribe(new InterfaceC39432g() { // from class: com.chaoxing.bookshelf.imports.i
            @Override // r40.InterfaceC39432g
            public final void accept(Object obj) throws Resources.NotFoundException {
                ImportLocalBooksActivity.m24050Q4(this.f20656a, (Boolean) obj);
            }
        });
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
        NBSActionInstrumentation.onItemClickEnter(view, position);
        ImportFileInfo importFileInfo = this.f20542o.get(position);
        if (!importFileInfo.isFile()) {
            m24069u5(importFileInfo);
        } else {
            if (importFileInfo.isImported()) {
                NBSActionInstrumentation.onItemClickExit();
                return;
            }
            this.f20541n.m24114e(importFileInfo);
            if (this.f20541n.m24112c() > 0) {
                this.f20532e.setVisibility(0);
                this.f20532e.setText(getString(C25727R.string.import_to_bookshelf, Integer.valueOf(this.f20541n.m24112c())));
            } else {
                this.f20532e.setVisibility(8);
            }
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

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }

    /* renamed from: v5 */
    public final void m24070v5() throws Resources.NotFoundException {
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(getApplicationContext(), C6447R.anim.cx_fade_in_short);
        this.f20548u = animationLoadAnimation;
        animationLoadAnimation.setAnimationListener(new AnimationAnimationListenerC6628a());
        Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(getApplicationContext(), C6447R.anim.cx_fade_out_short);
        this.f20549v = animationLoadAnimation2;
        animationLoadAnimation2.setAnimationListener(new AnimationAnimationListenerC6629b());
    }
}
