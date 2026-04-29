package com.chaoxing.bookshelf.imports;

import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.exifinterface.media.ExifInterface;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.bookshelf.dao.C6619i;
import com.chaoxing.core.DefaultActivity;
import com.chaoxing.dao.InterfaceC6831d;
import com.chaoxing.dao.InterfaceC6834g;
import com.chaoxing.dao.SqliteBookDao;
import com.chaoxing.upload.entity.UploadFileInfo;
import com.fanzhou.C25727R;
import com.fanzhou.task.C26058b;
import com.networkbench.agent.impl.NBSSpanMetricUnit;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.Serializable;
import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import mm.C37784b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ScanBookResultActivity extends DefaultActivity implements View.OnClickListener {

    /* renamed from: r */
    public static final DecimalFormat f20570r = new DecimalFormat("#,##0.00");

    /* renamed from: a */
    public LinearLayout f20571a;

    /* renamed from: b */
    public List<ImportFileInfo> f20572b;

    /* renamed from: c */
    public LayoutInflater f20573c;

    /* renamed from: d */
    public Set<ImportFileInfo> f20574d;

    /* renamed from: e */
    public Set<C6641e> f20575e;

    /* renamed from: f */
    public C6650h f20576f;

    /* renamed from: g */
    public View f20577g;

    /* renamed from: h */
    public View f20578h;

    /* renamed from: i */
    public View f20579i;

    /* renamed from: j */
    public View f20580j;

    /* renamed from: k */
    public TextView f20581k;

    /* renamed from: l */
    public Button f20582l;

    /* renamed from: m */
    public ImageView f20583m;

    /* renamed from: n */
    public InterfaceC6834g f20584n;

    /* renamed from: o */
    public InterfaceC6831d f20585o;

    /* renamed from: p */
    public String f20586p = C37784b.m155439e();

    /* renamed from: q */
    public int f20587q;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.bookshelf.imports.ScanBookResultActivity$a */
    public class AnimationAnimationListenerC6637a implements Animation.AnimationListener {

        /* renamed from: a */
        public final /* synthetic */ View f20588a;

        public AnimationAnimationListenerC6637a(final View val$v) {
            this.f20588a = val$v;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            this.f20588a.setVisibility(0);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.bookshelf.imports.ScanBookResultActivity$b */
    public class AnimationAnimationListenerC6638b implements Animation.AnimationListener {

        /* renamed from: a */
        public final /* synthetic */ View f20590a;

        public AnimationAnimationListenerC6638b(final View val$v) {
            this.f20590a = val$v;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            this.f20590a.setVisibility(8);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.bookshelf.imports.ScanBookResultActivity$c */
    public class AnimationAnimationListenerC6639c implements Animation.AnimationListener {

        /* renamed from: a */
        public final /* synthetic */ View f20592a;

        public AnimationAnimationListenerC6639c(final View val$v) {
            this.f20592a = val$v;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            this.f20592a.setVisibility(0);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.bookshelf.imports.ScanBookResultActivity$d */
    public class AnimationAnimationListenerC6640d implements Animation.AnimationListener {

        /* renamed from: a */
        public final /* synthetic */ View f20594a;

        public AnimationAnimationListenerC6640d(final View val$v) {
            this.f20594a = val$v;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            this.f20594a.setVisibility(8);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.bookshelf.imports.ScanBookResultActivity$e */
    public class C6641e {

        /* renamed from: a */
        public View f20596a;

        /* renamed from: b */
        public TextView f20597b;

        /* renamed from: c */
        public CheckBox f20598c;

        /* renamed from: d */
        public TextView f20599d;

        /* renamed from: e */
        public TextView f20600e;

        /* renamed from: f */
        public View f20601f;

        /* renamed from: g */
        public ImageView f20602g;

        /* renamed from: h */
        public ImportFileInfo f20603h;

        public C6641e() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.bookshelf.imports.ScanBookResultActivity$f */
    public class C6642f extends C26058b {

        /* renamed from: a */
        public int f20605a;

        /* renamed from: b */
        public int f20606b;

        public C6642f() {
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            super.onPostExecute(obj);
            ScanBookResultActivity scanBookResultActivity = ScanBookResultActivity.this;
            scanBookResultActivity.m24083n5(scanBookResultActivity.f20578h, false);
            ScanBookResultActivity scanBookResultActivity2 = ScanBookResultActivity.this;
            scanBookResultActivity2.m24084q5(scanBookResultActivity2.f20579i, false, 1);
            C6518a.m23606k(ScanBookResultActivity.this.getApplicationContext(), ScanBookResultActivity.this.getString(C25727R.string.import_success_import_books, Integer.valueOf(this.f20605a))).m23623s();
            ScanBookResultActivity.this.f20574d.clear();
            ScanBookResultActivity.this.f20582l.setText(ScanBookResultActivity.this.getString(C25727R.string.import_to_bookshelf, 0));
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPreExecute() {
            super.onPreExecute();
            ScanBookResultActivity scanBookResultActivity = ScanBookResultActivity.this;
            scanBookResultActivity.m24083n5(scanBookResultActivity.f20578h, true);
            ScanBookResultActivity scanBookResultActivity2 = ScanBookResultActivity.this;
            scanBookResultActivity2.m24084q5(scanBookResultActivity2.f20579i, true, 1);
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onUpdateProgress(Object obj) {
            super.onUpdateProgress(obj);
            if (obj != null) {
                ImportFileInfo importFileInfo = (ImportFileInfo) obj;
                if (importFileInfo.isImported()) {
                    this.f20605a++;
                } else {
                    this.f20606b++;
                    C6518a.m23606k(ScanBookResultActivity.this.getApplicationContext(), ScanBookResultActivity.this.getString(C25727R.string.import_fail, importFileInfo.getName())).m23623s();
                }
                ScanBookResultActivity.this.f20581k.setText(ScanBookResultActivity.this.getString(C25727R.string.importing_file_progress, importFileInfo.getName(), Integer.valueOf(this.f20605a), Integer.valueOf(ScanBookResultActivity.this.f20574d.size())));
                Button button = ScanBookResultActivity.this.f20582l;
                ScanBookResultActivity scanBookResultActivity = ScanBookResultActivity.this;
                button.setText(scanBookResultActivity.getString(C25727R.string.import_to_bookshelf, Integer.valueOf((scanBookResultActivity.f20574d.size() - this.f20605a) - this.f20606b)));
                for (C6641e c6641e : ScanBookResultActivity.this.f20575e) {
                    if (c6641e.f20603h.equals(importFileInfo)) {
                        if (c6641e.f20603h.isImported()) {
                            c6641e.f20599d.setVisibility(0);
                            c6641e.f20598c.setVisibility(4);
                        } else {
                            c6641e.f20599d.setVisibility(4);
                            c6641e.f20598c.setVisibility(0);
                            c6641e.f20598c.setChecked(false);
                        }
                    }
                }
            }
        }
    }

    /* renamed from: i5 */
    private void m24081i5() {
        C6650h c6650h = this.f20576f;
        if (c6650h != null && !c6650h.m106460k()) {
            this.f20576f.m106455d(true);
        }
        C6650h c6650h2 = new C6650h(this);
        this.f20576f = c6650h2;
        c6650h2.m24155L(this.f20585o);
        this.f20576f.m24161R(this.f20584n);
        this.f20576f.m24160Q(this.f20574d);
        this.f20576f.m24159P(new C6642f());
        this.f20576f.m24162S(this.f20586p);
        this.f20576f.m106456f(new Void[0]);
    }

    /* renamed from: j5 */
    private void m24082j5() {
        this.f20582l = (Button) view(C25727R.id.btnImport);
        this.f20583m = (ImageView) view(C25727R.id.btnBack);
        this.f20571a = (LinearLayout) view(C25727R.id.viewContainer);
        this.f20578h = view(C25727R.id.vBlackLayer);
        this.f20579i = view(C25727R.id.vImportPorgress);
        this.f20581k = (TextView) view(C25727R.id.tvImporting);
        this.f20582l = (Button) view(C25727R.id.btnImport);
        this.f20577g = view(C25727R.id.pbWait);
        this.f20580j = view(C25727R.id.vEmptyFolder);
        this.f20583m.setOnClickListener(this);
        this.f20582l.setOnClickListener(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n5 */
    public void m24083n5(final View v11, boolean isShow) {
        if (isShow) {
            if (v11.getVisibility() != 0) {
                AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
                alphaAnimation.setDuration(400L);
                alphaAnimation.setAnimationListener(new AnimationAnimationListenerC6639c(v11));
                v11.startAnimation(alphaAnimation);
                return;
            }
            return;
        }
        if (v11.getVisibility() == 0) {
            AlphaAnimation alphaAnimation2 = new AlphaAnimation(1.0f, 0.0f);
            alphaAnimation2.setDuration(400L);
            alphaAnimation2.setAnimationListener(new AnimationAnimationListenerC6640d(v11));
            v11.startAnimation(alphaAnimation2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q5 */
    public void m24084q5(final View v11, boolean isShow, int showFrom) {
        if (isShow) {
            if (v11.getVisibility() != 0) {
                TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, showFrom, 1, 0.0f);
                translateAnimation.setDuration(400L);
                translateAnimation.setAnimationListener(new AnimationAnimationListenerC6637a(v11));
                v11.startAnimation(translateAnimation);
                return;
            }
            return;
        }
        if (v11.getVisibility() == 0) {
            TranslateAnimation translateAnimation2 = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 0.0f, 1, showFrom);
            translateAnimation2.setDuration(400L);
            translateAnimation2.setAnimationListener(new AnimationAnimationListenerC6638b(v11));
            v11.startAnimation(translateAnimation2);
        }
    }

    /* renamed from: f5 */
    public final void m24086f5(ViewGroup parentView, ImportFileInfo file) {
        C6641e c6641e = new C6641e();
        View viewInflate = this.f20573c.inflate(C25727R.layout.add_book_scan_item, (ViewGroup) null);
        c6641e.f20597b = (TextView) view(viewInflate, C25727R.id.tvFileName);
        c6641e.f20600e = (TextView) view(viewInflate, C25727R.id.tvFileSize);
        c6641e.f20598c = (CheckBox) view(viewInflate, C25727R.id.cbSelector);
        c6641e.f20601f = view(viewInflate, C25727R.id.ivDivider);
        c6641e.f20599d = (TextView) view(viewInflate, C25727R.id.tvState);
        c6641e.f20602g = (ImageView) view(viewInflate, C25727R.id.ivNext);
        c6641e.f20596a = viewInflate;
        c6641e.f20603h = file;
        viewInflate.setOnClickListener(this);
        viewInflate.setTag(c6641e);
        String str = String.format("  (%s)", m24088h5(file.length()));
        c6641e.f20597b.setText(file.getName() + str);
        if (parentView.getChildCount() > 0) {
            c6641e.f20601f.setVisibility(0);
        } else {
            c6641e.f20601f.setVisibility(4);
        }
        if (this.f20587q != 0) {
            c6641e.f20602g.setVisibility(0);
            c6641e.f20598c.setVisibility(4);
            c6641e.f20599d.setVisibility(4);
        } else if (file.isImported()) {
            c6641e.f20599d.setVisibility(0);
            c6641e.f20598c.setVisibility(4);
        } else {
            c6641e.f20599d.setVisibility(4);
            c6641e.f20598c.setVisibility(0);
        }
        parentView.addView(viewInflate);
        this.f20575e.add(c6641e);
    }

    /* renamed from: g5 */
    public final void m24087g5(ImportFileInfo file) {
        LinearLayout linearLayout = (LinearLayout) this.f20573c.inflate(C25727R.layout.add_book_scan_group, (ViewGroup) this.f20571a, false);
        LinearLayout linearLayout2 = (LinearLayout) view(linearLayout, C25727R.id.groupContianer);
        ((TextView) linearLayout.findViewById(C25727R.id.tvGroupTitle)).setText(file.getName());
        this.f20571a.addView(linearLayout);
        Iterator<ImportFileInfo> it = file.getChilds().iterator();
        while (it.hasNext()) {
            m24086f5(linearLayout2, it.next());
        }
    }

    /* renamed from: h5 */
    public final String m24088h5(long btyes) {
        String[] strArr = {NBSSpanMetricUnit.Byte, "K", "M", "G", ExifInterface.GPS_DIRECTION_TRUE};
        float f11 = btyes;
        int i11 = 0;
        while (i11 < 4 && f11 >= 1024.0f) {
            f11 /= 1024.0f;
            i11++;
        }
        return f20570r.format(f11) + strArr[i11];
    }

    /* renamed from: l5 */
    public void m24089l5() {
        this.f20571a.removeAllViews();
        Iterator<ImportFileInfo> it = this.f20572b.iterator();
        while (it.hasNext()) {
            m24087g5(it.next());
        }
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
        if (id2 == C25727R.id.vChild) {
            C6641e c6641e = (C6641e) v11.getTag();
            int i11 = this.f20587q;
            if (i11 != UploadFileInfo.bookType && i11 != UploadFileInfo.audioType) {
                if (c6641e.f20603h.isImported()) {
                    NBSActionInstrumentation.onClickEventExit();
                    return;
                }
                if (this.f20574d.contains(c6641e.f20603h)) {
                    this.f20574d.remove(c6641e.f20603h);
                    c6641e.f20598c.setChecked(false);
                } else {
                    this.f20574d.add(c6641e.f20603h);
                    c6641e.f20598c.setChecked(true);
                }
                if (this.f20574d.size() > 0) {
                    if (this.f20587q == 0) {
                        this.f20582l.setVisibility(0);
                        this.f20582l.setText(getString(C25727R.string.import_to_bookshelf, Integer.valueOf(this.f20574d.size())));
                    }
                } else {
                    this.f20582l.setVisibility(8);
                }
            } else {
                mo24085Q4(c6641e.f20603h);
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
        } else if (id2 == C25727R.id.btnImport) {
            if (this.f20574d.size() > 0) {
                m24081i5();
            } else {
                C6518a.m23605j(getApplicationContext(), C25727R.string.import_please_select_file).m23623s();
            }
        } else if (id2 == C25727R.id.btnBack) {
            finish();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C25727R.layout.add_book_scan_result);
        this.f20584n = new C6619i(this);
        this.f20585o = new SqliteBookDao(this);
        this.f20573c = (LayoutInflater) getSystemService("layout_inflater");
        this.f20574d = new HashSet();
        this.f20575e = new HashSet();
        m24082j5();
        this.f20587q = getIntent().getIntExtra("scanType", 0);
        Serializable serializableExtra = getIntent().getSerializableExtra("files");
        if (serializableExtra != null) {
            List<ImportFileInfo> list = (List) ((HashMap) serializableExtra).get("data");
            this.f20572b = list;
            if (list != null && list.size() > 0) {
                m24089l5();
            } else {
                this.f20580j.setVisibility(0);
            }
            this.f20577g.setVisibility(8);
        }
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

    /* renamed from: Q4 */
    public void mo24085Q4(ImportFileInfo file) {
    }
}
