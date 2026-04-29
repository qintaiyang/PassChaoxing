package com.chaoxing.mobile.notify.p239ui;

import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import ax.C2815a;
import com.android.common.utils.DateUtils;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6784m;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.libhtmleditor.C7662R;
import com.chaoxing.libhtmleditor.manager.C7690g;
import com.chaoxing.libhtmleditor.p215ui.CommonHtmlEditorFragment;
import com.chaoxing.libhtmleditor.p215ui.EditorOperationBottomFragment;
import com.chaoxing.libhtmleditor.widget.EditorWebView;
import com.chaoxing.library.helper.C8162a;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.login.C16753a;
import com.chaoxing.mobile.note.p238ui.C18548p;
import com.chaoxing.mobile.notify.NoticeInfo;
import com.chaoxing.mobile.notify.p239ui.NoticeEditorBottomFragment;
import com.chaoxing.mobile.notify.widget.NoticeScrollView;
import com.chaoxing.mobile.notify.widget.ViewNoticeReceiver;
import com.chaoxing.mobile.redpaper.RedPaperParam;
import com.chaoxing.mobile.util.C22775j0;
import com.chaoxing.mobile.util.C22784o;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.SelPersonInfo;
import com.chaoxing.study.contacts.statistic.C24204b;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.Date;
import md.AbstractC37734d;
import org.greenrobot.eventbus.Subscribe;
import p1063wv.C41243d;
import p658ik.C33983e;
import tj.C40307a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoticeHtmlEditorFragment extends CommonHtmlEditorFragment {

    /* renamed from: b4 */
    public static final String f70474b4 = "NoticeHtmlEditorFragment";

    /* renamed from: I3 */
    public NoticeScrollView f70475I3;

    /* renamed from: J3 */
    public ViewNoticeReceiver f70476J3;

    /* renamed from: K3 */
    public View f70477K3;

    /* renamed from: L3 */
    public EditText f70478L3;

    /* renamed from: M3 */
    public View f70479M3;

    /* renamed from: N3 */
    public int f70480N3;

    /* renamed from: O3 */
    public int f70481O3;

    /* renamed from: P3 */
    public boolean f70482P3;

    /* renamed from: Q3 */
    public boolean f70483Q3;

    /* renamed from: R3 */
    public boolean f70484R3;

    /* renamed from: S3 */
    public boolean f70485S3;

    /* renamed from: T3 */
    public ArrayList<NoticeInfo> f70486T3;

    /* renamed from: U3 */
    public boolean f70487U3;

    /* renamed from: V3 */
    public C18548p f70488V3;

    /* renamed from: W3 */
    public InterfaceC19271k f70489W3;

    /* renamed from: X3 */
    public TextView f70490X3;

    /* renamed from: Y3 */
    public boolean f70491Y3;

    /* renamed from: Z3 */
    public long f70492Z3;

    /* renamed from: a4 */
    public int f70493a4;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeHtmlEditorFragment$a */
    public class ViewOnFocusChangeListenerC19261a implements View.OnFocusChangeListener {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.notify.ui.NoticeHtmlEditorFragment$a$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ boolean val$hasFocus;

            public a(final boolean val$hasFocus) {
                this.val$hasFocus = val$hasFocus;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (NoticeHtmlEditorFragment.this.f25228l != null) {
                    ((NoticeEditorBottomFragment) NoticeHtmlEditorFragment.this.f25228l).m75770X9(this.val$hasFocus);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public ViewOnFocusChangeListenerC19261a() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View v11, boolean hasFocus) {
            if (NoticeHtmlEditorFragment.this.f70487U3 != hasFocus) {
                new Handler().postDelayed(new a(hasFocus), 100L);
            }
            NoticeHtmlEditorFragment.this.f70487U3 = hasFocus;
            if (hasFocus) {
                NoticeHtmlEditorFragment.this.f70476J3.m77651n();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeHtmlEditorFragment$b */
    public class C19262b implements C16753a.c {
        public C19262b() {
        }

        @Override // com.chaoxing.mobile.login.C16753a.c
        /* renamed from: a */
        public void mo35347a() {
            NoticeHtmlEditorFragment.this.m29575ec();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeHtmlEditorFragment$c */
    public class C19263c implements NoticeEditorBottomFragment.InterfaceC19243b {
        public C19263c() {
        }

        @Override // com.chaoxing.mobile.notify.p239ui.NoticeEditorBottomFragment.InterfaceC19243b
        /* renamed from: c */
        public void mo75773c(boolean show) {
            NoticeHtmlEditorFragment.this.f70479M3.setVisibility(show ? 0 : 8);
            if (NoticeHtmlEditorFragment.this.f70489W3 != null) {
                NoticeHtmlEditorFragment.this.f70489W3.mo75599c(show);
            }
        }

        @Override // com.chaoxing.mobile.notify.p239ui.NoticeEditorBottomFragment.InterfaceC19243b
        /* renamed from: d */
        public void mo75774d(boolean isShow) {
            if (isShow) {
                C8162a.m31305e(NoticeHtmlEditorFragment.this.f25222i);
            } else {
                C8162a.m31301a(NoticeHtmlEditorFragment.this.f25222i);
            }
        }

        @Override // com.chaoxing.mobile.notify.p239ui.NoticeEditorBottomFragment.InterfaceC19243b
        /* renamed from: e */
        public void mo75775e() {
            if (NoticeHtmlEditorFragment.this.f70489W3 != null) {
                NoticeHtmlEditorFragment.this.f70489W3.mo75600d(3);
            }
        }

        @Override // com.chaoxing.mobile.notify.p239ui.NoticeEditorBottomFragment.InterfaceC19243b
        /* renamed from: f */
        public void mo75776f(String result) {
            if (NoticeHtmlEditorFragment.this.f25226k != null) {
                NoticeHtmlEditorFragment.this.f25226k.m30244O0(result);
                NoticeHtmlEditorFragment.this.f25226k.m30205B2();
            }
        }

        @Override // com.chaoxing.mobile.notify.p239ui.NoticeEditorBottomFragment.InterfaceC19243b
        /* renamed from: g */
        public void mo75777g() {
            if (NoticeHtmlEditorFragment.this.f70489W3 != null) {
                NoticeHtmlEditorFragment.this.f70489W3.mo75600d(2);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeHtmlEditorFragment$d */
    public class RunnableC19264d implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC19264d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NoticeHtmlEditorFragment.this.f25226k.m30288d0("zss_editor.clientscrollToCursorPos()");
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeHtmlEditorFragment$e */
    public class C19265e implements Observer<String> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.notify.ui.NoticeHtmlEditorFragment$e$a */
        public class a extends C2815a<ArrayList<String>> {
            public a() {
            }
        }

        public C19265e() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable String s11) {
            ArrayList arrayList;
            if (!TextUtils.isEmpty(s11) && (arrayList = (ArrayList) C41243d.m166798a().m107936s(s11, new a().m2969g())) != null) {
                int unused = CommonHtmlEditorFragment.f25066A2 = arrayList.size() + 20;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeHtmlEditorFragment$f */
    public class RunnableC19266f implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ int val$cursorPos;

        public RunnableC19266f(final int val$cursorPos) {
            this.val$cursorPos = val$cursorPos;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (C26119y.m106919e0(NoticeHtmlEditorFragment.this.getActivity())) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            int scrollY = NoticeHtmlEditorFragment.this.f70475I3.getScrollY();
            int measuredHeight = NoticeHtmlEditorFragment.this.f70475I3.getMeasuredHeight();
            int scale = ((((int) (this.val$cursorPos * NoticeHtmlEditorFragment.this.f25222i.getScale())) + NoticeHtmlEditorFragment.this.f70476J3.getMeasuredHeight()) + NoticeHtmlEditorFragment.this.f70477K3.getMeasuredHeight()) - scrollY;
            if (scale > measuredHeight) {
                NoticeHtmlEditorFragment.this.f70475I3.smoothScrollBy(0, scale - measuredHeight);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeHtmlEditorFragment$g */
    public class C19267g implements ViewNoticeReceiver.InterfaceC19714c {
        public C19267g() {
        }

        @Override // com.chaoxing.mobile.notify.widget.ViewNoticeReceiver.InterfaceC19714c
        /* renamed from: a */
        public void mo75435a(ContactPersonInfo personInfo) {
            if (NoticeHtmlEditorFragment.this.f70489W3 != null) {
                NoticeHtmlEditorFragment.this.f70489W3.mo75597a(personInfo);
            }
        }

        @Override // com.chaoxing.mobile.notify.widget.ViewNoticeReceiver.InterfaceC19714c
        /* renamed from: b */
        public void mo75436b(Clazz clazz) {
            if (NoticeHtmlEditorFragment.this.f70489W3 != null) {
                NoticeHtmlEditorFragment.this.f70489W3.mo75598b(clazz);
            }
        }

        @Override // com.chaoxing.mobile.notify.widget.ViewNoticeReceiver.InterfaceC19714c
        /* renamed from: c */
        public void mo75437c() {
            if (NoticeHtmlEditorFragment.this.f70489W3 != null) {
                NoticeHtmlEditorFragment.this.f70489W3.mo75601e();
            }
        }

        @Override // com.chaoxing.mobile.notify.widget.ViewNoticeReceiver.InterfaceC19714c
        /* renamed from: d */
        public void mo75438d(int offset) {
            NoticeHtmlEditorFragment.this.f70475I3.smoothScrollBy(0, offset);
        }

        @Override // com.chaoxing.mobile.notify.widget.ViewNoticeReceiver.InterfaceC19714c
        /* renamed from: e */
        public void mo75439e(boolean z11) {
            if (NoticeHtmlEditorFragment.this.f70489W3 != null) {
                NoticeHtmlEditorFragment.this.f70489W3.mo75600d(!z11 ? 1 : 0);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeHtmlEditorFragment$h */
    public class C19268h implements TextWatcher {

        /* renamed from: a */
        public int f70500a = 0;

        public C19268h() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
            if (!NoticeHtmlEditorFragment.this.f70491Y3) {
                C24204b.m98730m0();
                NoticeHtmlEditorFragment.this.f70491Y3 = true;
            }
            if (s11 != null) {
                String string = s11.toString();
                if (string.length() > 128) {
                    NoticeHtmlEditorFragment.this.f70478L3.setText(string.substring(0, 128));
                    NoticeHtmlEditorFragment.this.f70478L3.setSelection(128);
                    C6518a.m23606k(NoticeHtmlEditorFragment.this.f26984e, "最多128个字哦").m23623s();
                }
                int length = s11.toString().length();
                int i11 = this.f70500a;
                if (((i11 != 0 || length <= 0) && ((i11 <= 0 || length != 0) && (i11 <= 0 || length <= 0))) || NoticeHtmlEditorFragment.this.f70489W3 == null) {
                    return;
                }
                NoticeHtmlEditorFragment.this.f70489W3.mo75601e();
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s11, int start, int count, int after) {
            this.f70500a = s11.toString().length();
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s11, int start, int before, int count) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeHtmlEditorFragment$i */
    public class C19269i implements Observer<String> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.notify.ui.NoticeHtmlEditorFragment$i$a */
        public class a extends C2815a<ArrayList<String>> {
            public a() {
            }
        }

        public C19269i() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable String s11) {
            if (!TextUtils.isEmpty(s11)) {
                if (((ArrayList) C41243d.m166798a().m107936s(s11, new a().m2969g())).size() < CommonHtmlEditorFragment.f25066A2) {
                    NoticeHtmlEditorFragment.this.m29588hc(0);
                } else {
                    C6518a.m23605j(NoticeHtmlEditorFragment.this.f26984e, C7662R.string.choose_pic_max_count_tip).m23623s();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeHtmlEditorFragment$j */
    public class C19270j implements Observer<String> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.notify.ui.NoticeHtmlEditorFragment$j$a */
        public class a extends C2815a<ArrayList<String>> {
            public a() {
            }
        }

        public C19270j() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable String s11) {
            if (!TextUtils.isEmpty(s11)) {
                ArrayList arrayList = (ArrayList) C41243d.m166798a().m107936s(s11, new a().m2969g());
                NoticeHtmlEditorFragment.this.f25207Y = arrayList.size();
                NoticeHtmlEditorFragment.this.m29588hc(2);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeHtmlEditorFragment$k */
    public interface InterfaceC19271k {
        /* renamed from: a */
        void mo75597a(ContactPersonInfo personInfo);

        /* renamed from: b */
        void mo75598b(Clazz clazz);

        /* renamed from: c */
        void mo75599c(boolean show);

        /* renamed from: d */
        void mo75600d(int type);

        /* renamed from: e */
        void mo75601e();
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.CommonHtmlEditorFragment, com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: U5 */
    public void mo29538U5(int cursorPos, int windowHeight) {
        int scale = (int) (windowHeight * this.f25222i.getScale());
        ViewGroup.LayoutParams layoutParams = this.f25222i.getLayoutParams();
        layoutParams.height = scale;
        this.f25222i.setLayoutParams(layoutParams);
        this.f25174G1.postDelayed(new RunnableC19266f(cursorPos), 100L);
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.CommonHtmlEditorFragment, com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: t8 */
    public void mo29640t8(int windowHeight) {
        int scale = (int) (windowHeight * this.f25222i.getScale());
        ViewGroup.LayoutParams layoutParams = this.f25222i.getLayoutParams();
        layoutParams.height = scale;
        this.f25222i.setLayoutParams(layoutParams);
    }

    /* renamed from: Ie */
    public static /* synthetic */ void m75862Ie(NoticeHtmlEditorFragment noticeHtmlEditorFragment, View view, boolean z11) {
        if (z11) {
            noticeHtmlEditorFragment.f70476J3.m77651n();
        } else {
            noticeHtmlEditorFragment.getClass();
        }
    }

    private void initView(View view) {
        this.f70475I3 = (NoticeScrollView) view.findViewById(C8207R.id.scrollView);
        this.f70476J3 = (ViewNoticeReceiver) view.findViewById(C8207R.id.view_receiver);
        this.f70477K3 = view.findViewById(C8207R.id.ll_title);
        this.f70478L3 = (EditText) view.findViewById(C8207R.id.et_title);
        this.f70479M3 = view.findViewById(C8207R.id.view_cover);
        this.f25222i = (EditorWebView) view.findViewById(C8207R.id.wv_editor);
        this.f70490X3 = (TextView) view.findViewById(C8207R.id.tv_time_send_tip_header);
        this.f25222i.setOnFocusChangeListener(new ViewOnFocusChangeListenerC19261a());
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f70482P3 = arguments.getBoolean("allowDrag");
            this.f70483Q3 = arguments.getBoolean("canChangeReceiver");
            this.f70484R3 = arguments.getBoolean("showCc");
            this.f70485S3 = arguments.getBoolean("showReplyMode");
            this.f70478L3.setText(arguments.getString("notice_title", ""));
        }
        this.f25205X = true;
        m75905wf();
        this.f70475I3.setDropListener(new NoticeScrollView.InterfaceC19677a() { // from class: com.chaoxing.mobile.notify.ui.q
            @Override // com.chaoxing.mobile.notify.widget.NoticeScrollView.InterfaceC19677a
            /* renamed from: U */
            public final void mo77416U(int i11, int i12) {
                NoticeHtmlEditorFragment noticeHtmlEditorFragment = this.f72007a;
                noticeHtmlEditorFragment.f70476J3.m77660w(i11, i12, noticeHtmlEditorFragment.f70480N3, noticeHtmlEditorFragment.f70481O3);
            }
        });
        this.f70478L3.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.chaoxing.mobile.notify.ui.r
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view2, boolean z11) {
                NoticeHtmlEditorFragment.m75862Ie(this.f72060a, view2, z11);
            }
        });
    }

    /* renamed from: Af */
    public void m75890Af(InterfaceC19271k noticeReceiverListener) {
        this.f70489W3 = noticeReceiverListener;
    }

    /* renamed from: Bf */
    public void m75891Bf(long time) {
        this.f70492Z3 = time;
        C6335d.m22919d().m23008u().mo22909i(f70474b4, "setSendTime = " + time);
        m75895mf();
    }

    /* renamed from: Cf */
    public void m75892Cf(int type) {
        this.f70493a4 = type;
        m75896nf();
    }

    /* renamed from: Df */
    public void m75893Df(CharSequence s11) {
        EditText editText = this.f70478L3;
        if (editText != null) {
            editText.setText(s11);
        }
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.CommonHtmlEditorFragment
    /* renamed from: Uc */
    public void mo29540Uc() {
        NoticeEditorBottomFragment noticeEditorBottomFragment = new NoticeEditorBottomFragment();
        this.f25228l = noticeEditorBottomFragment;
        noticeEditorBottomFragment.m75772Z9(new C19263c());
    }

    /* renamed from: lf */
    public final void m75894lf() {
        RedPaperParam redPaperParam = new RedPaperParam();
        redPaperParam.setStype("5");
        Bundle bundle = new Bundle();
        bundle.putParcelable("attachs", redPaperParam);
        bundle.putInt(C10883e.f36843a, C10883e.f36822F);
        C40307a.m163709c().mo63223j(this.f26984e, this, bundle, 65346);
    }

    /* renamed from: mf */
    public void m75895mf() {
        C6784m.m24779o(this.f70490X3, this.f70492Z3 > 0);
        if (this.f70492Z3 > 0) {
            C6784m.m24777m(this.f70490X3, "通知将在 " + DateUtils.getTimedSendTime(new Date(this.f70492Z3)) + " 发送到对方收件箱。");
        }
    }

    /* renamed from: nf */
    public void m75896nf() {
        ViewNoticeReceiver viewNoticeReceiver = this.f70476J3;
        if (viewNoticeReceiver != null) {
            viewNoticeReceiver.setViewWordwrapCsVisibility(this.f70493a4 != 1);
            if (this.f70483Q3 && this.f70484R3) {
                this.f70476J3.setViewWordwrapCsVisibility(false);
            }
        }
    }

    /* renamed from: of */
    public final void m75897of() {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl("https://mobilelearn.chaoxing.com/newGrade/createGrade?&appType=2");
        webViewerParams.setUseClientTool(1);
        webViewerParams.setPostFields(m29504Mc());
        Bundle bundle = new Bundle();
        bundle.putParcelable("webViewerParams", webViewerParams);
        C40307a.m163729w().mo63346b(getActivity(), this, bundle, 65320);
    }

    /* renamed from: pf */
    public final void m75898pf() {
        C16753a.m64942c(this.f26984e, new C19262b());
    }

    /* renamed from: qf */
    public final void m75899qf() {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(C21883s.m87346z0(this.f26984e, 2));
        webViewerParams.setUseClientTool(1);
        webViewerParams.setPostFields(m29504Mc());
        Bundle bundle = new Bundle();
        bundle.putParcelable("webViewerParams", webViewerParams);
        C40307a.m163729w().mo63346b(getActivity(), this, bundle, 65320);
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.CommonHtmlEditorFragment, com.chaoxing.libhtmleditor.p215ui.EditorOperationBottomFragment.InterfaceC7829m
    /* renamed from: r1 */
    public void mo29631r1(int operation, boolean isSelected) {
        boolean zBooleanValue = ((Boolean) C22775j0.m91366e(this.f26984e, C22784o.f84163e, Boolean.FALSE)).booleanValue();
        if (operation == C7662R.string.attach_video) {
            if (zBooleanValue) {
                C22784o.m91400F(this.f26984e, this.f25244t);
                return;
            } else {
                C22784o.m91417q(this.f26984e);
                return;
            }
        }
        if (zBooleanValue) {
            C6518a.m23606k(this.f26984e, "视频上传中,请稍后...").m23623s();
            return;
        }
        if (operation == C7662R.string.attach_picture) {
            if (this.f25205X) {
                this.f25226k.m30312l0().observe(this, new C19269i());
                return;
            } else {
                m29588hc(0);
                return;
            }
        }
        if (operation == C7662R.string.attach_qa) {
            m75900rf();
            return;
        }
        if (operation == C7662R.string.attach_red_packet) {
            m75894lf();
            return;
        }
        if (operation == C7662R.string.attach_live) {
            m75898pf();
            return;
        }
        if (operation == C7662R.string.attach_sign_in) {
            m75901sf();
            return;
        }
        if (operation == C7662R.string.attach_preemptive_answer) {
            m75899qf();
            return;
        }
        if (operation == C8207R.string.attach_grade) {
            m75897of();
            return;
        }
        if (operation != C8207R.string.attach_aubum) {
            super.mo29631r1(operation, isSelected);
        } else if (this.f25205X) {
            this.f25226k.m30312l0().observe(this, new C19270j());
        } else {
            m29588hc(2);
        }
    }

    /* renamed from: rf */
    public final void m75900rf() {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(C21883s.m86611B0(this.f26984e, 2));
        webViewerParams.setPostFields(m29504Mc());
        webViewerParams.setUseClientTool(2);
        Bundle bundle = new Bundle();
        bundle.putParcelable("webViewerParams", webViewerParams);
        C40307a.m163729w().mo63346b(getActivity(), this, bundle, 65320);
    }

    /* renamed from: sf */
    public final void m75901sf() {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(C21883s.m86671F0(this.f26984e, 2));
        webViewerParams.setUseClientTool(1);
        webViewerParams.setPostFields(m29504Mc());
        Bundle bundle = new Bundle();
        bundle.putParcelable("webViewerParams", webViewerParams);
        C40307a.m163729w().mo63346b(getActivity(), this, bundle, 65320);
    }

    /* renamed from: tf */
    public void m75902tf() {
        this.f70476J3.m77649l();
    }

    /* renamed from: uf */
    public void m75903uf() {
        this.f70476J3.m77650m();
    }

    /* renamed from: vf */
    public String m75904vf() {
        return this.f70478L3.getText().toString();
    }

    /* renamed from: wf */
    public final void m75905wf() {
        this.f70476J3.m77658u(this.f70482P3, this.f70483Q3, this.f70484R3);
        this.f70476J3.setReceiverListener(new C19267g());
        this.f70478L3.addTextChangedListener(new C19268h());
    }

    /* renamed from: xf */
    public void m75906xf(AbstractC37734d jsCallBack) {
        this.f25226k.m30271X0(jsCallBack);
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.CommonHtmlEditorFragment
    /* renamed from: yd */
    public void mo29661yd() {
        EditorOperationBottomFragment editorOperationBottomFragment = this.f25228l;
        if (editorOperationBottomFragment != null) {
            ((NoticeEditorBottomFragment) editorOperationBottomFragment).m75771Y9(2, this.f70485S3);
        }
        C8162a.m31305e(this.f25222i);
        this.f25226k.m30288d0("zss_editor.focusEditor()");
    }

    /* renamed from: yf */
    public void m75907yf(SelPersonInfo selPersonInfo) {
        this.f70476J3.m77659v(true, selPersonInfo);
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.CommonHtmlEditorFragment
    /* renamed from: zd */
    public void mo29667zd() {
        this.f25174G1.postDelayed(new RunnableC19264d(), 300L);
        this.f25226k.m30312l0().observe(this, new C19265e());
    }

    /* renamed from: zf */
    public void m75908zf(SelPersonInfo selPersonInfoCs) {
        this.f70476J3.m77659v(false, selPersonInfoCs);
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.CommonHtmlEditorFragment
    /* renamed from: Gc */
    public String mo29480Gc() {
        return C7690g.m29186T(getContext()).m29236c0();
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.CommonHtmlEditorFragment, com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: f8 */
    public void mo29580f8(String title) {
        if (TextUtils.isEmpty(m75904vf().trim())) {
            this.f70478L3.setText(title);
        }
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.CommonHtmlEditorFragment, com.chaoxing.mobile.app.BaseFragment2
    /* renamed from: m9 */
    public void mo29607m9() {
        super.mo29607m9();
        if (this.f70487U3) {
            this.f25226k.m30288d0("zss_editor.clientscrollToCursorPos()");
        }
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.CommonHtmlEditorFragment, com.chaoxing.mobile.app.BaseFragment2, androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        this.f70488V3.m72821k(this.f25226k);
        this.f70488V3.m72823m(this.f25222i);
        this.f70488V3.m72822l(this.f70475I3);
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.CommonHtmlEditorFragment, androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        this.f70488V3 = new C18548p();
        super.onCreateView(inflater, container, savedInstanceState);
        View viewInflate = inflater.inflate(C8207R.layout.layout_notice_editor, container, false);
        this.f25194Q.removeView(this.f25222i);
        this.f25194Q.addView(viewInflate, 0);
        initView(this.f25194Q);
        View view = this.f25244t;
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return view;
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.CommonHtmlEditorFragment, androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        m75895mf();
        m75896nf();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.CommonHtmlEditorFragment, androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Subscribe
    public void onStartDragReveiver(C33983e event) {
        if (event.m137265a() == this.f26984e) {
            this.f70480N3 = event.m137268d();
            int iM137267c = event.m137267c();
            this.f70481O3 = iM137267c;
            this.f70475I3.m77558c(event.m137266b(), this.f70476J3.m77655r(this.f70480N3, iM137267c));
        }
    }
}
