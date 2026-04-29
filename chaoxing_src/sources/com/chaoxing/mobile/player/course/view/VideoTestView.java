package com.chaoxing.mobile.player.course.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.login.personalInfo.HeaderAndFooterViewRecyclerAdapter;
import com.chaoxing.mobile.player.course.VideoTestItemAdapter;
import com.chaoxing.mobile.player.course.model.TestItem;
import com.chaoxing.mobile.player.course.model.TestOptionItem;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class VideoTestView extends RelativeLayout {

    /* renamed from: a */
    public CToolbar f75697a;

    /* renamed from: b */
    public TextView f75698b;

    /* renamed from: c */
    public TextView f75699c;

    /* renamed from: d */
    public TextView f75700d;

    /* renamed from: e */
    public RecyclerView f75701e;

    /* renamed from: f */
    public TextView f75702f;

    /* renamed from: g */
    public TextView f75703g;

    /* renamed from: h */
    public VideoTestItemAdapter f75704h;

    /* renamed from: i */
    public HeaderAndFooterViewRecyclerAdapter f75705i;

    /* renamed from: j */
    public ArrayList<String> f75706j;

    /* renamed from: k */
    public ArrayList<String> f75707k;

    /* renamed from: l */
    public TestItem f75708l;

    /* renamed from: m */
    public CToolbar.InterfaceC8173c f75709m;

    /* renamed from: n */
    public VideoTestItemAdapter.InterfaceC20535b f75710n;

    /* renamed from: o */
    public InterfaceC20583c f75711o;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.view.VideoTestView$a */
    public class C20581a implements CToolbar.InterfaceC8173c {
        public C20581a() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar cToolbar, View view) {
            if (view == cToolbar.getLeftAction() && VideoTestView.this.f75711o != null) {
                VideoTestView.this.f75711o.mo80932j();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.view.VideoTestView$b */
    public class C20582b implements VideoTestItemAdapter.InterfaceC20535b {
        public C20582b() {
        }

        @Override // com.chaoxing.mobile.player.course.VideoTestItemAdapter.InterfaceC20535b
        /* renamed from: a */
        public void mo81322a(int position, boolean isMoreChoose, TestOptionItem item) {
            if (isMoreChoose) {
                VideoTestView.this.f75707k.remove(item.getName());
            }
        }

        @Override // com.chaoxing.mobile.player.course.VideoTestItemAdapter.InterfaceC20535b
        /* renamed from: b */
        public void mo81323b(int position, boolean isMoreChoose, TestOptionItem item) {
            if (!isMoreChoose) {
                VideoTestView.this.f75707k.clear();
            }
            VideoTestView.this.f75707k.add(item.getName());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.view.VideoTestView$c */
    public interface InterfaceC20583c {
        /* renamed from: a */
        void mo80930a();

        /* renamed from: b */
        void mo80931b(TestItem test, List<String> answerList);

        /* renamed from: j */
        void mo80932j();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.player.course.view.VideoTestView$d */
    public class ViewOnClickListenerC20584d implements View.OnClickListener {
        public ViewOnClickListenerC20584d() {
        }

        public /* synthetic */ ViewOnClickListenerC20584d(VideoTestView videoTestView, C20581a c20581a) {
            this();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (v11 == VideoTestView.this.f75698b) {
                if (VideoTestView.this.f75706j != null) {
                    if (VideoTestView.this.f75706j.containsAll(VideoTestView.this.f75707k) && VideoTestView.this.f75707k.containsAll(VideoTestView.this.f75706j)) {
                        VideoTestView.this.f75698b.setVisibility(8);
                        VideoTestView.this.f75699c.setVisibility(0);
                        VideoTestView.this.f75700d.setText(C8207R.string.tv_right_answer);
                        VideoTestView.this.f75700d.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.right_answer, 0, 0, 0);
                        VideoTestView.this.f75700d.setVisibility(0);
                    } else {
                        VideoTestView.this.f75700d.setText(C8207R.string.tv_wrong_answer);
                        VideoTestView.this.f75700d.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.wrong_answer, 0, 0, 0);
                        VideoTestView.this.f75700d.setVisibility(0);
                        if (VideoTestView.this.f75711o != null) {
                            VideoTestView.this.f75711o.mo80931b(VideoTestView.this.f75708l, VideoTestView.this.f75707k);
                        }
                    }
                }
            } else if (v11 == VideoTestView.this.f75699c) {
                VideoTestView.this.f75707k.clear();
                VideoTestView.this.f75706j.clear();
                if (VideoTestView.this.f75711o != null) {
                    VideoTestView.this.f75711o.mo80930a();
                }
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    public VideoTestView(Context context) {
        this(context, null);
    }

    public VideoTestView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: i */
    public final void m81479i(Context context) {
        View.inflate(context, C8207R.layout.view_video_test, this);
        CToolbar cToolbar = (CToolbar) findViewById(C8207R.id.toolbar);
        this.f75697a = cToolbar;
        if (cToolbar.getBottomLine() != null) {
            this.f75697a.getBottomLine().setVisibility(8);
        }
        this.f75697a.setOnActionClickListener(this.f75709m);
        this.f75698b = (TextView) findViewById(C8207R.id.btn_check_answer);
        this.f75699c = (TextView) findViewById(C8207R.id.btn_next);
        this.f75700d = (TextView) findViewById(C8207R.id.tv_answer);
        RecyclerView recyclerView = (RecyclerView) findViewById(C8207R.id.rv_test);
        this.f75701e = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(context));
        VideoTestItemAdapter videoTestItemAdapter = new VideoTestItemAdapter(context);
        this.f75704h = videoTestItemAdapter;
        videoTestItemAdapter.m81321r(this.f75710n);
        this.f75705i = new HeaderAndFooterViewRecyclerAdapter(this.f75704h);
        m81478h(context);
        this.f75701e.setAdapter(this.f75705i);
        C20581a c20581a = null;
        this.f75698b.setOnClickListener(new ViewOnClickListenerC20584d(this, c20581a));
        this.f75699c.setOnClickListener(new ViewOnClickListenerC20584d(this, c20581a));
    }

    /* renamed from: j */
    public void m81480j() {
        this.f75702f.setText(this.f75708l.questionType + Constants.COLON_SEPARATOR);
        this.f75703g.setText(this.f75708l.description);
        List<TestOptionItem> options = this.f75708l.getOptions();
        this.f75704h.m81320q(options, this.f75708l.getQuestionType());
        this.f75700d.setVisibility(8);
        this.f75698b.setVisibility(0);
        this.f75699c.setVisibility(8);
        this.f75706j.clear();
        this.f75707k.clear();
        if ("单选题".equals(this.f75708l.questionType) || "判断题".equals(this.f75708l.questionType)) {
            for (TestOptionItem testOptionItem : options) {
                if (testOptionItem.isRight()) {
                    this.f75706j.add(testOptionItem.getName());
                    return;
                }
            }
            return;
        }
        if ("多选题".equals(this.f75708l.questionType)) {
            for (TestOptionItem testOptionItem2 : options) {
                if (testOptionItem2.isRight()) {
                    this.f75706j.add(testOptionItem2.getName());
                }
            }
        }
    }

    public void setCallBackListener(InterfaceC20583c callBackListener) {
        this.f75711o = callBackListener;
    }

    public void setTestData(TestItem test) {
        if (test == null) {
            return;
        }
        this.f75708l = test;
        m81480j();
    }

    public VideoTestView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f75706j = new ArrayList<>();
        this.f75707k = new ArrayList<>();
        this.f75709m = new C20581a();
        this.f75710n = new C20582b();
        m81479i(context);
    }

    /* renamed from: h */
    public final void m81478h(Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(C8207R.layout.video_test_header, (ViewGroup) null);
        this.f75702f = (TextView) viewInflate.findViewById(C8207R.id.test_tv_title);
        this.f75703g = (TextView) viewInflate.findViewById(C8207R.id.test_tv_question);
        this.f75705i.m65057o(viewInflate);
    }
}
