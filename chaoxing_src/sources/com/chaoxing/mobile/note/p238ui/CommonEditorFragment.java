package com.chaoxing.mobile.note.p238ui;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.libhtmleditor.manager.C7684a;
import com.chaoxing.libhtmleditor.manager.C7688e;
import com.chaoxing.libhtmleditor.p215ui.CommonHtmlEditorFragment;
import com.chaoxing.library.data.DataHolder;
import com.chaoxing.library.helper.C8162a;
import com.chaoxing.library.widget.ActionView;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.BaseFragment2;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.bean.UploadAttachment;
import com.chaoxing.mobile.chat.manager.C8700c4;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.editor.bean.EditorData;
import com.chaoxing.mobile.fanya.C12265d;
import com.chaoxing.mobile.fanya.ClassPPT;
import com.chaoxing.mobile.forward.ForwardPictureInfo;
import com.chaoxing.reader.CReader;
import com.chaoxing.reader.epub.mark.PageMark;
import com.chaoxing.record.manager.C23913a;
import com.chaoxing.router.reader.bean.CBook;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import dk.C32605c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Timer;
import java.util.TimerTask;
import java.util.UUID;
import org.greenrobot.eventbus.EventBus;
import p509d9.InterfaceC32467c;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class CommonEditorFragment extends BaseFragment2 implements InterfaceC32467c, View.OnClickListener {

    /* renamed from: i1 */
    public static String f62701i1;

    /* renamed from: B */
    public boolean f62703B;

    /* renamed from: C0 */
    public String f62705C0;

    /* renamed from: D */
    public View f62706D;

    /* renamed from: E */
    public TextView f62707E;

    /* renamed from: G */
    public View f62709G;

    /* renamed from: H */
    public TextView f62710H;

    /* renamed from: I */
    public TextView f62711I;

    /* renamed from: K */
    public Timer f62713K;

    /* renamed from: L */
    public int f62714L;

    /* renamed from: P0 */
    public String f62719P0;

    /* renamed from: Q */
    public String f62720Q;

    /* renamed from: R */
    public String f62721R;

    /* renamed from: S */
    public String f62722S;

    /* renamed from: T */
    public int[] f62723T;

    /* renamed from: U */
    public String f62724U;

    /* renamed from: V */
    public CToolbar f62725V;

    /* renamed from: W */
    public ActionView f62727W;

    /* renamed from: X */
    public ActionView f62729X;

    /* renamed from: X0 */
    public String f62730X0;

    /* renamed from: Y */
    public ActionView f62731Y;

    /* renamed from: Y0 */
    public String f62732Y0;

    /* renamed from: Z */
    public AppCompatTextView f62733Z;

    /* renamed from: a0 */
    public ClassPPT f62735a0;

    /* renamed from: b0 */
    public String f62737b0;

    /* renamed from: b1 */
    public EditorData f62738b1;

    /* renamed from: c0 */
    public int f62739c0;

    /* renamed from: c1 */
    public String f62740c1;

    /* renamed from: d1 */
    public String f62741d1;

    /* renamed from: e1 */
    public String f62742e1;

    /* renamed from: i */
    public CommonHtmlEditorFragment f62746i;

    /* renamed from: j */
    public Context f62747j;

    /* renamed from: k */
    public int f62748k;

    /* renamed from: n */
    public boolean f62751n;

    /* renamed from: o */
    public boolean f62752o;

    /* renamed from: p */
    public boolean f62753p;

    /* renamed from: r */
    public String f62755r;

    /* renamed from: s */
    public boolean f62756s;

    /* renamed from: t */
    public String f62757t;

    /* renamed from: u */
    public int f62758u;

    /* renamed from: v */
    public String f62759v;

    /* renamed from: w */
    public PageMark f62760w;

    /* renamed from: x */
    public CBook f62761x;

    /* renamed from: y */
    public String f62762y;

    /* renamed from: l */
    public String f62749l = "";

    /* renamed from: m */
    public boolean f62750m = true;

    /* renamed from: q */
    public int f62754q = 0;

    /* renamed from: z */
    public boolean f62763z = false;

    /* renamed from: A */
    public boolean f62702A = true;

    /* renamed from: C */
    public boolean f62704C = false;

    /* renamed from: F */
    public Handler f62708F = new Handler();

    /* renamed from: J */
    public long f62712J = 0;

    /* renamed from: M */
    public boolean f62715M = false;

    /* renamed from: N */
    public int f62716N = 0;

    /* renamed from: O */
    public ArrayList<ForwardPictureInfo> f62717O = null;

    /* renamed from: P */
    public ArrayList<Attachment> f62718P = null;

    /* renamed from: V0 */
    public boolean f62726V0 = false;

    /* renamed from: W0 */
    public boolean f62728W0 = false;

    /* renamed from: Z0 */
    public boolean f62734Z0 = true;

    /* renamed from: a1 */
    public boolean f62736a1 = true;

    /* renamed from: f1 */
    public boolean f62743f1 = false;

    /* renamed from: g1 */
    public CToolbar.InterfaceC8173c f62744g1 = new C17469a();

    /* renamed from: h1 */
    public boolean f62745h1 = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CommonEditorFragment$a */
    public class C17469a implements CToolbar.InterfaceC8173c {
        public C17469a() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View actionView) {
            if (actionView == CommonEditorFragment.this.f62725V.getLeftAction()) {
                CommonEditorFragment.this.onBackPressed();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.CommonEditorFragment$b */
    public class ViewOnClickListenerC17470b implements View.OnClickListener {
        public ViewOnClickListenerC17470b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            CommonEditorFragment.this.m68105G9();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CommonEditorFragment$c */
    public class C17471c extends TimerTask {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.note.ui.CommonEditorFragment$c$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                CommonHtmlEditorFragment commonHtmlEditorFragment = CommonEditorFragment.this.f62746i;
                if (commonHtmlEditorFragment != null) {
                    commonHtmlEditorFragment.m29552Xd(2);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C17471c() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            CommonEditorFragment.this.f62708F.post(new a());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CommonEditorFragment$d */
    public class C17472d implements CommonHtmlEditorFragment.InterfaceC7749m2 {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.note.ui.CommonEditorFragment$d$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ boolean val$isContent;

            public a(final boolean val$isContent) {
                this.val$isContent = val$isContent;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                CommonEditorFragment.this.m68116T9("-----isExistContent-----isContent==" + this.val$isContent);
                CommonEditorFragment.this.m68104F9(this.val$isContent);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.note.ui.CommonEditorFragment$d$b */
        public class b implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ UploadAttachment val$attachment;

            public b(final UploadAttachment val$attachment) {
                this.val$attachment = val$attachment;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (CommonEditorFragment.this.f62754q != 2) {
                    C8700c4.m33018k(CommonEditorFragment.this.f62747j).m33022g(this.val$attachment);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C17472d() {
        }

        @Override // com.chaoxing.libhtmleditor.p215ui.CommonHtmlEditorFragment.InterfaceC7749m2
        /* renamed from: O */
        public void mo29692O(int time, String cid, String attachmentStr) {
            CommonEditorFragment.this.m68121Y9(time, cid);
        }

        @Override // com.chaoxing.libhtmleditor.p215ui.CommonHtmlEditorFragment.InterfaceC7749m2
        /* renamed from: X */
        public void mo29695X(boolean isContent) {
            CommonEditorFragment.this.f62708F.post(new a(isContent));
        }

        @Override // com.chaoxing.libhtmleditor.p215ui.CommonHtmlEditorFragment.InterfaceC7749m2
        /* renamed from: Y */
        public void mo29696Y(EditorData editorData, boolean isRecording, int action) {
            if (C26119y.m106919e0(CommonEditorFragment.this.f26984e)) {
                return;
            }
            CommonEditorFragment.this.m68116T9("-----setLisenters-----------------onSaveContent-----action==" + action);
            if (action == 0) {
                if (editorData != null) {
                    CommonEditorFragment.this.m68108J9(editorData, isRecording);
                }
            } else {
                if (action == 1) {
                    CommonEditorFragment.this.m68113Q9(editorData, isRecording);
                    return;
                }
                if (action == 2) {
                    CommonEditorFragment.this.m68117U9(editorData, false, true, isRecording);
                } else if (action == 3) {
                    CommonEditorFragment.this.f26984e.setResult(-1);
                    CommonEditorFragment.this.m68112P9(editorData, false);
                }
            }
        }

        @Override // com.chaoxing.libhtmleditor.p215ui.CommonHtmlEditorFragment.InterfaceC7749m2
        /* renamed from: Z */
        public void mo29697Z() {
            CommonEditorFragment.this.m68111O9();
        }

        @Override // com.chaoxing.libhtmleditor.p215ui.CommonHtmlEditorFragment.InterfaceC7749m2
        /* renamed from: a0 */
        public void mo29698a0(boolean isContent, int action) {
            if (C26119y.m106919e0(CommonEditorFragment.this.f26984e)) {
                return;
            }
            CommonEditorFragment.this.f26984e.finish();
        }

        @Override // com.chaoxing.libhtmleditor.p215ui.CommonHtmlEditorFragment.InterfaceC7749m2
        /* renamed from: b0 */
        public void mo29699b0() {
            CommonEditorFragment.this.f62754q = 0;
            CommonEditorFragment.this.m68116T9("-----onNoWifiCancel-----isChange==true");
            CommonEditorFragment.this.m68104F9(true);
        }

        @Override // com.chaoxing.libhtmleditor.p215ui.CommonHtmlEditorFragment.InterfaceC7749m2
        /* renamed from: c0 */
        public boolean mo29700c0() {
            return CommonEditorFragment.this.m68114R9();
        }

        @Override // com.chaoxing.libhtmleditor.p215ui.CommonHtmlEditorFragment.InterfaceC7749m2
        /* renamed from: f0 */
        public void mo29703f0(boolean isChange) {
            CommonEditorFragment.this.m68116T9("-----onChangeButtonStatus-----isChange==" + isChange);
            CommonEditorFragment.this.m68104F9(isChange);
        }

        @Override // com.chaoxing.libhtmleditor.p215ui.CommonHtmlEditorFragment.InterfaceC7749m2
        /* renamed from: g0 */
        public void mo29704g0(UploadAttachment attachment) {
            CommonEditorFragment.this.f62708F.postDelayed(new b(attachment), 500L);
            if (CommonEditorFragment.this.f62754q == 1) {
                CommonEditorFragment commonEditorFragment = CommonEditorFragment.this;
                CommonHtmlEditorFragment commonHtmlEditorFragment = commonEditorFragment.f62746i;
                if (commonHtmlEditorFragment != null) {
                    commonHtmlEditorFragment.m29556Yd(1, commonEditorFragment.f62745h1);
                }
                CommonEditorFragment.this.f62754q = 0;
                return;
            }
            if (CommonEditorFragment.this.f62754q == 2) {
                CommonEditorFragment.this.f26984e.setResult(-1);
                CommonHtmlEditorFragment commonHtmlEditorFragment2 = CommonEditorFragment.this.f62746i;
                if (commonHtmlEditorFragment2 != null) {
                    commonHtmlEditorFragment2.m29552Xd(3);
                }
                CommonEditorFragment.this.f62754q = 0;
            }
        }

        @Override // com.chaoxing.libhtmleditor.p215ui.CommonHtmlEditorFragment.InterfaceC7749m2
        /* renamed from: K */
        public void mo29691K() {
            if (C23913a.m97492h0() != null) {
                C23913a.m97473M0(CommonEditorFragment.this.f62736a1);
            }
        }

        @Override // com.chaoxing.libhtmleditor.p215ui.CommonHtmlEditorFragment.InterfaceC7749m2
        /* renamed from: T */
        public void mo29693T(String type) {
        }

        @Override // com.chaoxing.libhtmleditor.p215ui.CommonHtmlEditorFragment.InterfaceC7749m2
        /* renamed from: z */
        public void mo29706z(Attachment attachment) {
        }

        @Override // com.chaoxing.libhtmleditor.p215ui.CommonHtmlEditorFragment.InterfaceC7749m2
        /* renamed from: V */
        public void mo29694V() {
        }

        @Override // com.chaoxing.libhtmleditor.p215ui.CommonHtmlEditorFragment.InterfaceC7749m2
        /* renamed from: d0 */
        public void mo29701d0() {
        }

        @Override // com.chaoxing.libhtmleditor.p215ui.CommonHtmlEditorFragment.InterfaceC7749m2
        /* renamed from: e0 */
        public void mo29702e0() {
        }

        @Override // com.chaoxing.libhtmleditor.p215ui.CommonHtmlEditorFragment.InterfaceC7749m2
        /* renamed from: q */
        public void mo29705q() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CommonEditorFragment$e */
    public class C17473e implements InterfaceC40499d<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ EditorData f62767a;

        public C17473e(final EditorData val$editorData) {
            this.f62767a = val$editorData;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Boolean aBoolean) {
            if (C26119y.m106919e0(CommonEditorFragment.this.f62747j)) {
                return;
            }
            CommonEditorFragment.this.f62706D.setVisibility(8);
            CommonEditorFragment.this.m68104F9(true);
            if (!aBoolean.booleanValue()) {
                C6518a.m23606k(CommonEditorFragment.this.f62747j, "保存失败，请重试").m23623s();
                return;
            }
            Intent intent = new Intent();
            intent.putExtra("editorData", this.f62767a);
            CommonEditorFragment.this.f26984e.setResult(-1, intent);
            CommonEditorFragment.this.f26984e.finish();
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            if (C26119y.m106919e0(CommonEditorFragment.this.f62747j)) {
                return;
            }
            CommonEditorFragment.this.f62706D.setVisibility(8);
            CommonEditorFragment.this.m68104F9(true);
            C6518a.m23606k(CommonEditorFragment.this.f62747j, throwable.getMessage()).m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.CommonEditorFragment$f */
    public class C17474f implements InterfaceC40498c<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ EditorData f62769a;

        public C17474f(final EditorData val$editorData) {
            this.f62769a = val$editorData;
        }

        /* renamed from: a */
        public Boolean m68123a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            boolean zIsEmpty = true;
            if (!TextUtils.isEmpty(this.f62769a.getContent())) {
                String strM29099m = C7684a.m29093o(CommonEditorFragment.this.f62747j).m29099m(this.f62769a.getContent());
                zIsEmpty = true ^ TextUtils.isEmpty(strM29099m);
                this.f62769a.setContent(strM29099m);
            }
            Boolean boolValueOf = Boolean.valueOf(zIsEmpty);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolValueOf;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Boolean doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolM68123a = m68123a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolM68123a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CommonEditorFragment$g */
    public class DialogInterfaceOnClickListenerC17475g implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC17475g() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            CommonEditorFragment.this.f26984e.finish();
        }
    }

    /* renamed from: G9 */
    public void m68105G9() {
        m68104F9(false);
        CommonHtmlEditorFragment commonHtmlEditorFragment = this.f62746i;
        if (commonHtmlEditorFragment != null) {
            commonHtmlEditorFragment.m29556Yd(1, this.f62745h1);
        }
    }

    /* renamed from: P9 */
    public final void m68112P9(EditorData editorData, boolean isRecoding) {
        if (!isRecoding) {
            m68107I9(editorData, false, isRecoding);
        } else {
            this.f62754q = 2;
            EventBus.getDefault().post(new C32605c(false));
        }
    }

    /* renamed from: Q9 */
    public void m68113Q9(EditorData editorData, boolean isRecoding) {
        if (isRecoding) {
            C6518a.m23606k(this.f26984e, "正在录音...").m23623s();
            m68116T9("-----onClickOk-----isRecoding==true");
            m68104F9(true);
        } else {
            if (!m68089N9(editorData)) {
                m68107I9(editorData, true, isRecoding);
                return;
            }
            C6518a.m23606k(this.f26984e, "有附件未完成上传").m23623s();
            m68116T9("-----onClickOk-----isRecoding==false");
            m68104F9(true);
        }
    }

    /* renamed from: R9 */
    public boolean m68114R9() {
        return true;
    }

    @Override // p509d9.InterfaceC32467c
    public boolean hasPrevious() {
        return true;
    }

    /* renamed from: E9 */
    public void m68103E9() {
        Timer timer = new Timer();
        this.f62713K = timer;
        timer.schedule(new C17471c(), 1000L, 3000L);
    }

    /* renamed from: F9 */
    public void m68104F9(boolean isChange) {
        m68116T9("-----changeButtonStatus----isChange===" + isChange);
        if (isChange) {
            this.f62729X.setTextColor(-16737793);
            this.f62729X.setClickable(true);
        } else {
            this.f62729X.setTextColor(-10066330);
            this.f62729X.setClickable(false);
        }
    }

    /* renamed from: H9 */
    public final void m68106H9(EditorData editorData) {
        this.f62706D.setVisibility(0);
        C40496a.m164887c().mo31222a(new C17474f(editorData)).mo31204a(this, new C17473e(editorData));
    }

    /* renamed from: I9 */
    public final void m68107I9(EditorData editorData, boolean sync, boolean isRecoding) {
        Timer timer = this.f62713K;
        if (timer != null) {
            timer.cancel();
        }
        m68117U9(editorData, sync, false, isRecoding);
    }

    /* renamed from: J9 */
    public void m68108J9(EditorData editorData, boolean isRecoding) {
        this.f26984e.finish();
    }

    /* renamed from: M9 */
    public void m68110M9(View view) {
        this.f62706D = view.findViewById(C8207R.id.loading_view);
        TextView textView = (TextView) view.findViewById(C8207R.id.tvLoading);
        this.f62707E = textView;
        textView.setText(C8207R.string.note_saving);
        this.f62709G = view.findViewById(C8207R.id.rlcover);
        this.f62710H = (TextView) view.findViewById(C8207R.id.tvTitle3);
        this.f62711I = (TextView) view.findViewById(C8207R.id.tvTitle4);
        CToolbar cToolbar = (CToolbar) view.findViewById(C8207R.id.toolbar);
        this.f62725V = cToolbar;
        this.f62733Z = cToolbar.getTitleView();
        this.f62727W = this.f62725V.getLeftAction();
        ActionView rightAction = this.f62725V.getRightAction();
        this.f62729X = rightAction;
        rightAction.setVisibility(0);
        ActionView rightAction2 = this.f62725V.getRightAction2();
        this.f62731Y = rightAction2;
        rightAction2.setVisibility(8);
        this.f62725V.setOnActionClickListener(this.f62744g1);
        this.f62727W.setVisibility(0);
        this.f62729X.setText(C8207R.string.commen_done);
        this.f62729X.setTextSize(2, 14.0f);
        this.f62729X.setVisibility(0);
        this.f62709G.setVisibility(8);
        this.f62709G.setOnClickListener(this);
    }

    /* renamed from: S9 */
    public final void m68115S9() {
        CommonHtmlEditorFragment commonHtmlEditorFragment = this.f62746i;
        if (commonHtmlEditorFragment != null) {
            commonHtmlEditorFragment.m29541Ud();
        }
    }

    /* renamed from: U9 */
    public final void m68117U9(EditorData editorData, boolean sync, boolean isAutoSave, boolean isRecoding) {
        if (C26119y.m106919e0(this.f26984e)) {
            return;
        }
        if (this.f62712J <= 0 || System.currentTimeMillis() - this.f62712J <= 35000) {
            String title = editorData.getTitle();
            String noteContent = editorData.getNoteContent();
            String content = editorData.getContent();
            if (sync && noteContent != null && noteContent.length() > 20000) {
                C6518a.m23606k(this.f62747j, "内容过长，请确保20000字以内").m23623s();
                m68116T9("-----saveNote-----length > 20000-----------");
                m68104F9(true);
            } else if (TextUtils.isEmpty(content) && TextUtils.isEmpty(title)) {
                if (sync) {
                    this.f26984e.finish();
                }
            } else if (sync) {
                Timer timer = this.f62713K;
                if (timer != null) {
                    timer.cancel();
                    this.f62713K = null;
                }
                m68106H9(editorData);
            }
        }
    }

    /* renamed from: V9 */
    public final void m68118V9() {
        this.f62729X.setOnClickListener(new ViewOnClickListenerC17470b());
    }

    /* renamed from: W9 */
    public final void m68119W9() {
        this.f62746i.m29592ie(new C17472d());
    }

    /* renamed from: X9 */
    public void m68120X9() {
        CustomerDialog customerDialog = new CustomerDialog(this.f26984e);
        customerDialog.m24858C("是否放弃编辑？");
        customerDialog.m24862G(C8207R.string.cancel, null).m24867L(C8207R.string.f26861ok, new DialogInterfaceOnClickListenerC17475g());
        customerDialog.show();
    }

    @Override // com.chaoxing.mobile.app.BaseFragment2, androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        m68088K9();
        m68118V9();
        if (this.f62738b1 == null) {
            this.f62738b1 = new EditorData();
            m68104F9(false);
        }
        if (TextUtils.isEmpty(this.f62738b1.getId())) {
            this.f62738b1.setId(UUID.randomUUID().toString());
        }
        if (this.f62728W0) {
            boolean zM97513w0 = C23913a.m97513w0();
            this.f62736a1 = zM97513w0;
            this.f62751n = zM97513w0;
        } else {
            this.f62736a1 = this.f62751n;
        }
        f62701i1 = this.f62738b1.getId();
        Bundle bundle = new Bundle();
        bundle.putString(CommonHtmlEditorFragment.f25096U1, DataHolder.m31235r(this, EditorData.class).m31239k(this.f62738b1).m31238j(true).m31237g());
        bundle.putParcelableArrayList("listAttachment", this.f62718P);
        bundle.putParcelableArrayList("pictureList", this.f62717O);
        bundle.putString("content", this.f62759v);
        bundle.putString("courseId", this.f62720Q);
        bundle.putString("classId", this.f62721R);
        ClassPPT classPPT = this.f62735a0;
        bundle.putLong("folderId", classPPT == null ? 0L : classPPT.getAid());
        bundle.putString("focusPosition", this.f62724U);
        bundle.putString("action", this.f62719P0);
        bundle.putBoolean("isFromFloatView", this.f62728W0);
        bundle.putBoolean("canRecord", this.f62734Z0);
        bundle.putString("templateType", this.f62732Y0);
        bundle.putString("titlePlaceholder", this.f62741d1);
        bundle.putString("contentPlaceholder", this.f62742e1);
        bundle.putBoolean("titleDiv", this.f62743f1);
        int i11 = this.f62748k;
        if (i11 == C10883e.f36860i0 || i11 == C10883e.f36856g0 || i11 == C10883e.f36846b0) {
            bundle.putInt(C10883e.f36843a, i11);
        } else {
            bundle.putInt(C10883e.f36843a, C10883e.f36851e);
        }
        int[] iArr = this.f62723T;
        if (iArr == null || iArr.length <= 0) {
            this.f62723T = new int[]{C7688e.f24970a0, C7688e.f24971b, C7688e.f24994w, C7688e.f24990s, C7688e.f24950H, C7688e.f24980i, C7688e.f24973c, C7688e.f24975d, C7688e.f24989r, C7688e.f24988q, C7688e.f24981j, C7688e.f24956N, C7688e.f24954L, C7688e.f24987p, C7688e.f24959Q};
        }
        bundle.putIntArray("list_tools", this.f62723T);
        this.f62746i = new CommonHtmlEditorFragment(bundle);
        getChildFragmentManager().beginTransaction().add(C8207R.id.fl_editor, this.f62746i).commitAllowingStateLoss();
        m68119W9();
    }

    @Override // p509d9.InterfaceC32467c
    public boolean onBackPressed() {
        C8162a.m31301a(this.f26984e.getCurrentFocus());
        CommonHtmlEditorFragment commonHtmlEditorFragment = this.f62746i;
        if (commonHtmlEditorFragment == null) {
            return true;
        }
        commonHtmlEditorFragment.m29552Xd(0);
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        C8162a.m31301a(this.f26984e.getCurrentFocus());
        Timer timer = this.f62713K;
        if (timer != null) {
            timer.cancel();
        }
        f62701i1 = null;
        this.f62709G.setVisibility(8);
        super.onDestroy();
    }

    /* renamed from: K9 */
    private void m68088K9() {
        Bundle arguments = getArguments();
        this.f62738b1 = (EditorData) C12265d.m47318b().m47321d("editorData");
        C12265d.m47318b().m47320c("editorData");
        if (arguments != null) {
            this.f62749l = arguments.getString("title");
            this.f62730X0 = arguments.getString("extension");
            this.f62748k = arguments.getInt(C10883e.f36843a);
            this.f62735a0 = (ClassPPT) arguments.getParcelable("folder");
            this.f62752o = arguments.getBoolean("isSaveDraft", false);
            this.f62753p = arguments.getBoolean("isShowSaveDraftPmt", true);
            this.f62756s = arguments.getBoolean("isFromMenu", false);
            this.f62758u = arguments.getInt("loadType", 0);
            this.f62763z = arguments.getBoolean("needReturnData", false);
            this.f62755r = arguments.getString("noteSyncUrl");
            this.f62759v = arguments.getString("content", null);
            this.f62760w = (PageMark) arguments.getParcelable(CReader.ARGS_PAGE_MARK);
            this.f62761x = (CBook) arguments.getParcelable(CReader.ARGS_CBOOK);
            this.f62757t = arguments.getString("other", null);
            this.f62703B = arguments.getBoolean("isReadNoteDraft", false);
            this.f62762y = arguments.getString("releateId", "");
            this.f62704C = arguments.getBoolean("showNoteDetail", false);
            this.f62716N = arguments.getInt("editPos", -1);
            this.f62718P = arguments.getParcelableArrayList("listAttachment");
            this.f62717O = arguments.getParcelableArrayList("pictureList");
            this.f62750m = arguments.getBoolean("canChangeFolder", true);
            this.f62720Q = arguments.getString("courseId", "");
            this.f62721R = arguments.getString("classId", "");
            this.f62737b0 = arguments.getString("teachPlanId");
            this.f62722S = arguments.getString("editorName");
            this.f62723T = arguments.getIntArray("list_tools");
            this.f62724U = arguments.getString("focusPosition");
            this.f62739c0 = arguments.getInt("resourcesType");
            this.f62705C0 = arguments.getString("resourcesId");
            this.f62719P0 = arguments.getString("action");
            this.f62728W0 = arguments.getBoolean("isFromFloatView", false);
            this.f62732Y0 = arguments.getString("templateType");
            this.f62734Z0 = arguments.getBoolean("canRecord", true);
            this.f62740c1 = arguments.getString("rightItemTitle");
            this.f62742e1 = arguments.getString("contentPlaceholder");
            this.f62741d1 = arguments.getString("titlePlaceholder");
            this.f62743f1 = arguments.getBoolean("titleDiv", false);
        }
        if (!TextUtils.isEmpty(this.f62740c1)) {
            this.f62729X.setText(this.f62740c1);
        }
        if (!TextUtils.isEmpty(this.f62722S)) {
            if (this.f62748k == C10883e.f36860i0) {
                this.f62733Z.setText("教案");
                return;
            } else {
                this.f62733Z.setText(this.f62722S);
                return;
            }
        }
        m68109L9(this.f62749l);
    }

    /* renamed from: N9 */
    private boolean m68089N9(EditorData editorData) {
        ArrayList<Attachment> attachmentList = editorData.getAttachmentList();
        if (attachmentList != null && !attachmentList.isEmpty()) {
            Iterator<Attachment> it = attachmentList.iterator();
            while (it.hasNext()) {
                Attachment next = it.next();
                if (next.getAttachmentType() == 26) {
                    if (next.getAtt_voice() != null && TextUtils.isEmpty(next.getAtt_voice().getObjectId2())) {
                        return true;
                    }
                } else if (next.getAttachmentType() == 29 && next.getAtt_video() != null && TextUtils.isEmpty(next.getAtt_video().getObjectId2())) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    /* renamed from: L9 */
    public final void m68109L9(String title) {
        if (TextUtils.isEmpty(title)) {
            this.f62733Z.setTextColor(-13421773);
        } else {
            this.f62733Z.setText(title);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
    }

    @Override // com.chaoxing.mobile.app.BaseFragment2, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        this.f62747j = context;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_create_note_editor, (ViewGroup) null);
        m68110M9(viewInflate);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        this.f62712J = System.currentTimeMillis();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        this.f62712J = 0L;
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    /* renamed from: T9 */
    public void m68116T9(String msg) {
    }

    /* renamed from: O9 */
    public void m68111O9() {
    }

    /* renamed from: Y9 */
    public void m68121Y9(int time, String cid) {
    }
}
