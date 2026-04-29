package com.chaoxing.mobile.conferencesw.view;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.conferencesw.LessonOnlineManager;
import com.chaoxing.mobile.conferencesw.OnlineCourseGroupAdapter;
import com.chaoxing.mobile.conferencesw.bean.LessonGroup;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class LessonGroupView extends LinearLayout implements OnlineCourseGroupAdapter.InterfaceC11183c, View.OnClickListener {

    /* renamed from: a */
    public SwipeRecyclerView f38575a;

    /* renamed from: b */
    public OnlineCourseGroupAdapter f38576b;

    /* renamed from: c */
    public View f38577c;

    /* renamed from: d */
    public View f38578d;

    /* renamed from: e */
    public TextView f38579e;

    /* renamed from: f */
    public View f38580f;

    /* renamed from: g */
    public TextView f38581g;

    /* renamed from: h */
    public TextView f38582h;

    /* renamed from: i */
    public int f38583i;

    /* renamed from: j */
    public InterfaceC11361a f38584j;

    /* renamed from: k */
    public CheckBox f38585k;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.view.LessonGroupView$a */
    public interface InterfaceC11361a {
        /* renamed from: a0 */
        void mo42628a0(LessonGroup lessonGroup);

        /* renamed from: h1 */
        void mo42654h1();

        /* renamed from: o2 */
        void mo42679o2(int mode);

        /* renamed from: v1 */
        void mo42702v1();
    }

    public LessonGroupView(Context context) {
        super(context);
        m43639a(context);
    }

    @Override // com.chaoxing.mobile.conferencesw.OnlineCourseGroupAdapter.InterfaceC11183c
    /* renamed from: a0 */
    public void mo42799a0(LessonGroup lessonGroup) {
        InterfaceC11361a interfaceC11361a = this.f38584j;
        if (interfaceC11361a != null) {
            interfaceC11361a.mo42628a0(lessonGroup);
        }
    }

    /* renamed from: b */
    public void m43640b() {
        if (this.f38583i != 0) {
            this.f38579e.setVisibility(8);
            this.f38580f.setVisibility(8);
            setBackgroundColor(-869980114);
            this.f38581g.setText(C8207R.string.course_online_chaoxing_class);
            this.f38581g.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.icon_meeting_qrcode, 0, 0, 0);
            this.f38581g.setCompoundDrawablePadding((int) C6514d.m23592a(getContext(), 8.0f));
            return;
        }
        String strM41936O4 = LessonOnlineManager.m41732W3(getContext()).m41936O4();
        TextView textView = this.f38579e;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getContext().getString(C8207R.string.course_online_group_talk_header_tip));
        if (TextUtils.isEmpty(strM41936O4)) {
            strM41936O4 = "";
        }
        sb2.append(strM41936O4);
        textView.setText(sb2.toString());
        this.f38579e.setVisibility(0);
        this.f38580f.setVisibility(0);
        setBackgroundColor(-16052977);
        this.f38581g.setText(C8207R.string.course_online_chaoxing_class_group);
        this.f38581g.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.icon_lesson_group, 0, 0, 0);
        this.f38581g.setCompoundDrawablePadding((int) C6514d.m23592a(getContext(), 5.0f));
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = -1;
            setLayoutParams(layoutParams);
        }
    }

    @Override // com.chaoxing.mobile.conferencesw.OnlineCourseGroupAdapter.InterfaceC11183c
    /* renamed from: b0 */
    public void mo42800b0(int visible) {
        this.f38578d.setVisibility(visible);
    }

    public int getMode() {
        return this.f38583i;
    }

    public void setMode(int mode) {
        this.f38583i = mode;
        m43640b();
        invalidate();
    }

    public void setOnGroupClickListener(InterfaceC11361a onGroupClickListener) {
        this.f38584j = onGroupClickListener;
    }

    public LessonGroupView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        m43639a(context);
    }

    /* renamed from: a */
    public final void m43639a(Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(C8207R.layout.activity_lesson_group, (ViewGroup) null);
        this.f38577c = LayoutInflater.from(context).inflate(C8207R.layout.activity_lesson_group_header, (ViewGroup) null);
        addView(viewInflate, new ViewGroup.LayoutParams(-1, -1));
        this.f38575a = (SwipeRecyclerView) viewInflate.findViewById(C8207R.id.rv_group);
        this.f38579e = (TextView) viewInflate.findViewById(C8207R.id.tv_theme);
        View viewFindViewById = viewInflate.findViewById(C8207R.id.rl_group_bottom);
        this.f38580f = viewFindViewById;
        viewFindViewById.setOnClickListener(this);
        this.f38581g = (TextView) this.f38577c.findViewById(C8207R.id.tv_GroupName);
        this.f38582h = (TextView) this.f38577c.findViewById(C8207R.id.tv_group);
        this.f38581g.setOnClickListener(this);
        this.f38582h.setOnClickListener(this);
        this.f38578d = this.f38577c.findViewById(C8207R.id.rl_header);
        CheckBox checkBox = (CheckBox) viewInflate.findViewById(C8207R.id.check_open);
        this.f38585k = checkBox;
        checkBox.setOnClickListener(this);
        OnlineCourseGroupAdapter onlineCourseGroupAdapter = new OnlineCourseGroupAdapter(getContext());
        this.f38576b = onlineCourseGroupAdapter;
        onlineCourseGroupAdapter.m42796t(this);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        linearLayoutManager.setOrientation(1);
        this.f38575a.setLayoutManager(linearLayoutManager);
        this.f38575a.m131410c(this.f38577c);
        this.f38575a.setAdapter(this.f38576b);
        this.f38575a.setHasFixedSize(true);
        this.f38578d.setVisibility(8);
        String strM41936O4 = LessonOnlineManager.m41732W3(getContext()).m41936O4();
        TextView textView = this.f38579e;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getContext().getString(C8207R.string.course_online_group_talk_header_tip));
        if (TextUtils.isEmpty(strM41936O4)) {
            strM41936O4 = "";
        }
        sb2.append(strM41936O4);
        textView.setText(sb2.toString());
        m43640b();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        InterfaceC11361a interfaceC11361a;
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f38581g) {
            InterfaceC11361a interfaceC11361a2 = this.f38584j;
            if (interfaceC11361a2 != null) {
                interfaceC11361a2.mo42679o2(this.f38583i);
            }
        } else if (v11 == this.f38582h) {
            InterfaceC11361a interfaceC11361a3 = this.f38584j;
            if (interfaceC11361a3 != null) {
                interfaceC11361a3.mo42702v1();
            }
        } else if (v11 == this.f38585k && (interfaceC11361a = this.f38584j) != null) {
            interfaceC11361a.mo42654h1();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        if (this.f38583i == 1) {
            int size = View.MeasureSpec.getSize(heightMeasureSpec);
            int size2 = View.MeasureSpec.getSize(widthMeasureSpec);
            if (size > C6514d.m23592a(getContext(), 437.0f)) {
                size = (int) C6514d.m23592a(getContext(), 437.0f);
            }
            setMeasuredDimension(size2, size);
        }
    }

    public LessonGroupView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        m43639a(context);
    }
}
