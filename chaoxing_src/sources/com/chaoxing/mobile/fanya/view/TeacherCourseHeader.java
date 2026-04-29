package com.chaoxing.mobile.fanya.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.TranslateAnimation;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.IdRes;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.fanya.model.HeaderItem;
import com.chaoxing.mobile.widget.StiffSearchBar;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import java.util.ArrayList;
import java.util.List;
import m30.InterfaceC37621c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TeacherCourseHeader extends RelativeLayout {

    /* renamed from: a */
    public StiffSearchBar f45468a;

    /* renamed from: b */
    public View f45469b;

    /* renamed from: c */
    public SwipeRecyclerView f45470c;

    /* renamed from: d */
    public ImageView f45471d;

    /* renamed from: e */
    public ImageView f45472e;

    /* renamed from: f */
    public TextView f45473f;

    /* renamed from: g */
    public View f45474g;

    /* renamed from: h */
    public RadioGroup f45475h;

    /* renamed from: i */
    public RadioButton f45476i;

    /* renamed from: j */
    public RadioButton f45477j;

    /* renamed from: k */
    public RadioButton f45478k;

    /* renamed from: l */
    public ImageView f45479l;

    /* renamed from: m */
    public TextView f45480m;

    /* renamed from: n */
    public RelativeLayout f45481n;

    /* renamed from: o */
    public View f45482o;

    /* renamed from: p */
    public TeacherHeaderAdapter f45483p;

    /* renamed from: q */
    public List<HeaderItem> f45484q;

    /* renamed from: r */
    public InterfaceC13259e f45485r;

    /* renamed from: s */
    public int f45486s;

    /* renamed from: t */
    public final View.OnClickListener f45487t;

    /* renamed from: u */
    public RadioGroup.OnCheckedChangeListener f45488u;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.view.TeacherCourseHeader$a */
    public class ViewOnClickListenerC13255a implements View.OnClickListener {
        public ViewOnClickListenerC13255a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (TeacherCourseHeader.this.f45485r != null) {
                TeacherCourseHeader.this.f45485r.mo50696b();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.view.TeacherCourseHeader$b */
    public class C13256b implements InterfaceC37621c {
        public C13256b() {
        }

        @Override // m30.InterfaceC37621c
        /* renamed from: a */
        public void mo20919a(View itemView, int position) {
            HeaderItem headerItem = (HeaderItem) TeacherCourseHeader.this.f45484q.get(position);
            if (TeacherCourseHeader.this.f45485r != null) {
                TeacherCourseHeader.this.f45485r.mo50698d(headerItem);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.view.TeacherCourseHeader$c */
    public class ViewOnClickListenerC13257c implements View.OnClickListener {
        public ViewOnClickListenerC13257c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            int id2 = v11.getId();
            if (v11 == TeacherCourseHeader.this.f45468a) {
                if (TeacherCourseHeader.this.f45485r != null) {
                    TeacherCourseHeader.this.f45485r.mo50696b();
                }
            } else if (id2 == C8207R.id.tv_label_all_mission) {
                if (TeacherCourseHeader.this.f45485r != null) {
                    TeacherCourseHeader.this.f45485r.mo50695a();
                }
            } else if (id2 == C8207R.id.video_play && TeacherCourseHeader.this.f45485r != null) {
                TeacherCourseHeader.this.f45485r.mo50697c();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.view.TeacherCourseHeader$d */
    public class C13258d implements RadioGroup.OnCheckedChangeListener {
        public C13258d() {
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup group, @IdRes int checkedId) {
            if (TeacherCourseHeader.this.f45485r != null) {
                TeacherCourseHeader.this.f45485r.mo50699e(group, checkedId);
            }
            if (checkedId == C8207R.id.rb_begin) {
                TeacherCourseHeader.this.f45476i.setTextColor(TeacherCourseHeader.this.getResources().getColor(C8207R.color.blue_0099ff));
                TeacherCourseHeader.this.f45477j.setTextColor(TeacherCourseHeader.this.getResources().getColor(C8207R.color.color_808080));
                TeacherCourseHeader.this.f45478k.setTextColor(TeacherCourseHeader.this.getResources().getColor(C8207R.color.color_808080));
                TeacherCourseHeader.this.m50973h(0);
                return;
            }
            if (checkedId == C8207R.id.rb_start) {
                TeacherCourseHeader.this.f45476i.setTextColor(TeacherCourseHeader.this.getResources().getColor(C8207R.color.color_808080));
                TeacherCourseHeader.this.f45477j.setTextColor(TeacherCourseHeader.this.getResources().getColor(C8207R.color.blue_0099ff));
                TeacherCourseHeader.this.f45478k.setTextColor(TeacherCourseHeader.this.getResources().getColor(C8207R.color.color_808080));
                TeacherCourseHeader.this.m50973h(1);
                return;
            }
            if (checkedId == C8207R.id.rb_end) {
                TeacherCourseHeader.this.f45476i.setTextColor(TeacherCourseHeader.this.getResources().getColor(C8207R.color.color_808080));
                TeacherCourseHeader.this.f45477j.setTextColor(TeacherCourseHeader.this.getResources().getColor(C8207R.color.color_808080));
                TeacherCourseHeader.this.f45478k.setTextColor(TeacherCourseHeader.this.getResources().getColor(C8207R.color.blue_0099ff));
                TeacherCourseHeader.this.m50973h(2);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.view.TeacherCourseHeader$e */
    public interface InterfaceC13259e {
        /* renamed from: a */
        void mo50695a();

        /* renamed from: b */
        void mo50696b();

        /* renamed from: c */
        void mo50697c();

        /* renamed from: d */
        void mo50698d(HeaderItem item);

        /* renamed from: e */
        void mo50699e(RadioGroup group, int checkedId);
    }

    public TeacherCourseHeader(Context context) {
        this(context, null);
    }

    /* renamed from: p */
    public void m50981p(String url, boolean showPlay) {
        if (showPlay) {
            this.f45472e.setVisibility(0);
            this.f45472e.setOnClickListener(this.f45487t);
        } else {
            this.f45472e.setVisibility(8);
        }
        this.f45471d.setVisibility(0);
        C26119y.m106942q(getContext(), url, this.f45471d, C8207R.drawable.ic_default_image_bg);
    }

    public void setCheck(int index) {
        if (index == 0) {
            this.f45476i.setChecked(true);
        } else if (index == 1) {
            this.f45477j.setChecked(true);
        } else {
            if (index != 2) {
                return;
            }
            this.f45478k.setChecked(true);
        }
    }

    public TeacherCourseHeader(Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public InterfaceC13259e getOnItemOprationListener() {
        return this.f45485r;
    }

    /* renamed from: h */
    public final void m50973h(int position) {
        m50974i(position, 300);
    }

    /* renamed from: j */
    public void m50975j() {
        this.f45482o.setVisibility(8);
    }

    /* renamed from: k */
    public void m50976k() {
        this.f45480m.setVisibility(8);
    }

    /* renamed from: l */
    public void m50977l() {
        this.f45481n.setVisibility(8);
    }

    /* renamed from: m */
    public void m50978m() {
        this.f45469b.setVisibility(8);
    }

    /* renamed from: n */
    public void m50979n() {
        StiffSearchBar stiffSearchBar = this.f45468a;
        if (stiffSearchBar != null) {
            stiffSearchBar.setVisibility(8);
        }
    }

    /* renamed from: o */
    public void m50980o() {
        this.f45474g.setVisibility(8);
    }

    /* renamed from: q */
    public void m50982q(int index, int color) {
        if (index == 0) {
            this.f45476i.setTextColor(color);
        } else if (index == 1) {
            this.f45477j.setTextColor(color);
        } else {
            if (index != 2) {
                return;
            }
            this.f45478k.setTextColor(color);
        }
    }

    /* renamed from: r */
    public void m50983r(int index, String text) {
        if (index == 0) {
            this.f45476i.setText(text);
        } else if (index == 1) {
            this.f45477j.setText(text);
        } else {
            if (index != 2) {
                return;
            }
            this.f45478k.setText(text);
        }
    }

    /* renamed from: s */
    public void m50984s() {
        this.f45482o.setVisibility(0);
    }

    public void setMissionCompoundDrawablesWithIntrinsicBounds(int icon) {
        this.f45480m.setCompoundDrawablesWithIntrinsicBounds(icon, 0, 0, 0);
    }

    public void setOnItemOperationListener(InterfaceC13259e onItemOperationListener) {
        this.f45485r = onItemOperationListener;
    }

    public void setTabLabel(String text) {
        this.f45473f.setText(text);
    }

    public void setUp(List<HeaderItem> list) {
        this.f45484q.clear();
        this.f45484q.addAll(list);
        this.f45470c.setLayoutManager(new LinearLayoutManager(getContext()));
        this.f45483p.notifyDataSetChanged();
    }

    /* renamed from: t */
    public void m50985t() {
        this.f45480m.setVisibility(0);
    }

    /* renamed from: u */
    public void m50986u() {
        this.f45481n.setVisibility(0);
    }

    /* renamed from: v */
    public void m50987v() {
        this.f45469b.setVisibility(0);
    }

    /* renamed from: w */
    public void m50988w() {
        this.f45468a.setVisibility(0);
    }

    /* renamed from: x */
    public void m50989x() {
        this.f45474g.setVisibility(0);
    }

    public TeacherCourseHeader(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f45484q = new ArrayList();
        this.f45486s = 0;
        ViewOnClickListenerC13257c viewOnClickListenerC13257c = new ViewOnClickListenerC13257c();
        this.f45487t = viewOnClickListenerC13257c;
        this.f45488u = new C13258d();
        View.inflate(getContext(), C8207R.layout.header_teacher_course_new, this);
        this.f45482o = findViewById(C8207R.id.content_view);
        StiffSearchBar stiffSearchBar = (StiffSearchBar) findViewById(C8207R.id.search_bar);
        this.f45468a = stiffSearchBar;
        stiffSearchBar.setHint(getContext().getString(C8207R.string.search_clazz));
        this.f45468a.setOnClickListener(new ViewOnClickListenerC13255a());
        this.f45469b = findViewById(C8207R.id.rl_cover);
        this.f45471d = (ImageView) findViewById(C8207R.id.iv_cover);
        ImageView imageView = (ImageView) findViewById(C8207R.id.video_play);
        this.f45472e = imageView;
        imageView.setVisibility(8);
        this.f45471d.setVisibility(8);
        this.f45473f = (TextView) findViewById(C8207R.id.tv_label_clazz);
        View viewFindViewById = findViewById(C8207R.id.tabs_mission);
        this.f45474g = viewFindViewById;
        viewFindViewById.setVisibility(8);
        RadioGroup radioGroup = (RadioGroup) findViewById(C8207R.id.rg_tabs);
        this.f45475h = radioGroup;
        radioGroup.setOnCheckedChangeListener(this.f45488u);
        this.f45476i = (RadioButton) findViewById(C8207R.id.rb_begin);
        this.f45477j = (RadioButton) findViewById(C8207R.id.rb_start);
        this.f45478k = (RadioButton) findViewById(C8207R.id.rb_end);
        this.f45479l = (ImageView) findViewById(C8207R.id.iv_indicator);
        TextView textView = (TextView) findViewById(C8207R.id.tv_label_all_mission);
        this.f45480m = textView;
        textView.setVisibility(8);
        this.f45480m.setOnClickListener(viewOnClickListenerC13257c);
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(C8207R.id.rl_class_label);
        this.f45481n = relativeLayout;
        relativeLayout.setVisibility(0);
        this.f45470c = (SwipeRecyclerView) findViewById(C8207R.id.rv_header);
        this.f45483p = new TeacherHeaderAdapter(getContext(), this.f45484q);
        this.f45470c.setOnItemClickListener(new C13256b());
        this.f45470c.setAdapter(this.f45483p);
    }

    /* renamed from: i */
    public void m50974i(int position, int duration) {
        int width = C6515e.m23597b(C6515e.m23600e(getContext())).getWidth() / 3;
        TranslateAnimation translateAnimation = new TranslateAnimation(this.f45486s * width, width * position, 0.0f, 0.0f);
        translateAnimation.setFillAfter(true);
        translateAnimation.setDuration(duration);
        this.f45479l.startAnimation(translateAnimation);
        this.f45486s = position;
    }
}
