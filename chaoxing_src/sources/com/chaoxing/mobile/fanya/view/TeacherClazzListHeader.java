package com.chaoxing.mobile.fanya.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.GridLayoutManager;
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
public class TeacherClazzListHeader extends RelativeLayout {

    /* renamed from: a */
    public StiffSearchBar f45451a;

    /* renamed from: b */
    public View f45452b;

    /* renamed from: c */
    public SwipeRecyclerView f45453c;

    /* renamed from: d */
    public ImageView f45454d;

    /* renamed from: e */
    public ImageView f45455e;

    /* renamed from: f */
    public TextView f45456f;

    /* renamed from: g */
    public TextView f45457g;

    /* renamed from: h */
    public TextView f45458h;

    /* renamed from: i */
    public RelativeLayout f45459i;

    /* renamed from: j */
    public View f45460j;

    /* renamed from: k */
    public TeacherHeaderAdapter f45461k;

    /* renamed from: l */
    public List<HeaderItem> f45462l;

    /* renamed from: m */
    public InterfaceC13254d f45463m;

    /* renamed from: n */
    public final View.OnClickListener f45464n;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.view.TeacherClazzListHeader$a */
    public class ViewOnClickListenerC13251a implements View.OnClickListener {
        public ViewOnClickListenerC13251a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (TeacherClazzListHeader.this.f45463m != null) {
                TeacherClazzListHeader.this.f45463m.mo50524b();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.view.TeacherClazzListHeader$b */
    public class C13252b implements InterfaceC37621c {
        public C13252b() {
        }

        @Override // m30.InterfaceC37621c
        /* renamed from: a */
        public void mo20919a(View itemView, int position) {
            HeaderItem headerItem = (HeaderItem) TeacherClazzListHeader.this.f45462l.get(position);
            if (TeacherClazzListHeader.this.f45463m != null) {
                TeacherClazzListHeader.this.f45463m.mo50526d(headerItem);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.view.TeacherClazzListHeader$c */
    public class ViewOnClickListenerC13253c implements View.OnClickListener {
        public ViewOnClickListenerC13253c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            int id2 = v11.getId();
            if (v11 == TeacherClazzListHeader.this.f45451a) {
                if (TeacherClazzListHeader.this.f45463m != null) {
                    TeacherClazzListHeader.this.f45463m.mo50524b();
                }
            } else if (id2 == C8207R.id.tv_add_clazz) {
                if (TeacherClazzListHeader.this.f45463m != null) {
                    TeacherClazzListHeader.this.f45463m.mo50523a();
                }
            } else if (id2 == C8207R.id.video_play && TeacherClazzListHeader.this.f45463m != null) {
                TeacherClazzListHeader.this.f45463m.mo50525c();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.view.TeacherClazzListHeader$d */
    public interface InterfaceC13254d {
        /* renamed from: a */
        void mo50523a();

        /* renamed from: b */
        void mo50524b();

        /* renamed from: c */
        void mo50525c();

        /* renamed from: d */
        void mo50526d(HeaderItem item);
    }

    public TeacherClazzListHeader(Context context) {
        this(context, null);
    }

    /* renamed from: i */
    public void m50960i(String url, boolean showPlay) {
        if (showPlay) {
            this.f45455e.setVisibility(0);
            this.f45455e.setOnClickListener(this.f45464n);
        } else {
            this.f45455e.setVisibility(8);
        }
        this.f45454d.setVisibility(0);
        C26119y.m106942q(getContext(), url, this.f45454d, C8207R.drawable.ic_default_image_bg);
    }

    public TeacherClazzListHeader(Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: d */
    public void m50955d() {
        this.f45460j.setVisibility(8);
    }

    /* renamed from: e */
    public void m50956e() {
        this.f45458h.setVisibility(8);
    }

    /* renamed from: f */
    public void m50957f() {
        this.f45452b.setVisibility(8);
    }

    /* renamed from: g */
    public void m50958g() {
        StiffSearchBar stiffSearchBar = this.f45451a;
        if (stiffSearchBar != null) {
            stiffSearchBar.setVisibility(8);
        }
    }

    public InterfaceC13254d getOnItemOprationListener() {
        return this.f45463m;
    }

    /* renamed from: h */
    public void m50959h() {
        this.f45457g.setVisibility(8);
    }

    /* renamed from: j */
    public void m50961j() {
        this.f45460j.setVisibility(0);
    }

    /* renamed from: k */
    public void m50962k() {
        this.f45458h.setVisibility(0);
    }

    /* renamed from: l */
    public void m50963l() {
        this.f45452b.setVisibility(0);
    }

    /* renamed from: m */
    public void m50964m() {
        this.f45451a.setVisibility(0);
    }

    /* renamed from: n */
    public void m50965n() {
        this.f45457g.setVisibility(0);
    }

    public void setOnItemOperationListener(InterfaceC13254d onItemOperationListener) {
        this.f45463m = onItemOperationListener;
    }

    public void setUp(List<HeaderItem> list) {
        this.f45462l.clear();
        this.f45462l.addAll(list);
        if (list.size() < 4) {
            this.f45453c.setLayoutManager(new GridLayoutManager(getContext(), list.size()));
        } else {
            this.f45453c.setLayoutManager(new GridLayoutManager(getContext(), 4));
        }
        this.f45461k.notifyDataSetChanged();
    }

    public TeacherClazzListHeader(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f45462l = new ArrayList();
        ViewOnClickListenerC13253c viewOnClickListenerC13253c = new ViewOnClickListenerC13253c();
        this.f45464n = viewOnClickListenerC13253c;
        View.inflate(getContext(), C8207R.layout.header_teacher_clazz_list, this);
        this.f45460j = findViewById(C8207R.id.content_view);
        StiffSearchBar stiffSearchBar = (StiffSearchBar) findViewById(C8207R.id.search_bar);
        this.f45451a = stiffSearchBar;
        stiffSearchBar.setHint(getContext().getString(C8207R.string.search_clazz));
        this.f45451a.setVisibility(8);
        this.f45451a.setOnClickListener(new ViewOnClickListenerC13251a());
        this.f45452b = findViewById(C8207R.id.rl_cover);
        this.f45454d = (ImageView) findViewById(C8207R.id.iv_cover);
        ImageView imageView = (ImageView) findViewById(C8207R.id.video_play);
        this.f45455e = imageView;
        imageView.setVisibility(8);
        this.f45454d.setVisibility(8);
        this.f45456f = (TextView) findViewById(C8207R.id.tv_label_clazz);
        TextView textView = (TextView) findViewById(C8207R.id.tv_label_clazz_tip);
        this.f45457g = textView;
        textView.setVisibility(8);
        TextView textView2 = (TextView) findViewById(C8207R.id.tv_add_clazz);
        this.f45458h = textView2;
        textView2.setCompoundDrawablesRelativeWithIntrinsicBounds(C8207R.drawable.ic_teacher_clazz_list_add, 0, 0, 0);
        this.f45458h.setVisibility(8);
        this.f45458h.setOnClickListener(viewOnClickListenerC13253c);
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(C8207R.id.rl_class_label);
        this.f45459i = relativeLayout;
        relativeLayout.setVisibility(0);
        this.f45453c = (SwipeRecyclerView) findViewById(C8207R.id.rv_header);
        this.f45461k = new TeacherHeaderAdapter(getContext(), this.f45462l, 1);
        this.f45453c.setOnItemClickListener(new C13252b());
        this.f45453c.setAdapter(this.f45461k);
    }
}
