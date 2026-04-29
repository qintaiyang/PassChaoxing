package com.chaoxing.mobile.course.p225ui;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.library.helper.C8163b;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.course.bean.ClazzGroupPlan;
import com.chaoxing.mobile.main.C16970h;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.course.ui.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class DialogC11937q extends Dialog {

    /* renamed from: a */
    public List<ClazzGroupPlan> f40948a;

    /* renamed from: b */
    public String f40949b;

    /* renamed from: c */
    public c f40950c;

    /* renamed from: d */
    public Context f40951d;

    /* renamed from: e */
    public GridView f40952e;

    /* renamed from: f */
    public boolean f40953f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.course.ui.q$a */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            DialogC11937q.this.dismiss();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.q$b */
    public class b extends BaseAdapter {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.course.ui.q$b$a */
        public class a implements View.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ ClazzGroupPlan f40956a;

            public a(final ClazzGroupPlan val$clazzGroupPlan) {
                this.f40956a = val$clazzGroupPlan;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                if (DialogC11937q.this.f40950c != null) {
                    DialogC11937q.this.f40950c.mo45516a(this.f40956a);
                    DialogC11937q.this.dismiss();
                }
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.course.ui.q$b$b, reason: collision with other inner class name */
        public class ViewOnClickListenerC42092b implements View.OnClickListener {
            public ViewOnClickListenerC42092b() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                if (DialogC11937q.this.f40950c != null) {
                    DialogC11937q.this.f40950c.mo45517b();
                    DialogC11937q.this.dismiss();
                }
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        public b() {
        }

        @Override // android.widget.Adapter
        public long getItemId(int position) {
            return position;
        }

        public /* synthetic */ b(DialogC11937q dialogC11937q, a aVar) {
            this();
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return DialogC11937q.this.f40953f ? DialogC11937q.this.f40948a.size() + 1 : DialogC11937q.this.f40948a.size();
        }

        @Override // android.widget.Adapter
        public Object getItem(int position) {
            if (position >= DialogC11937q.this.f40948a.size()) {
                return null;
            }
            return DialogC11937q.this.f40948a.get(position);
        }

        @Override // android.widget.Adapter
        public View getView(final int position, View convertView, ViewGroup parent) {
            if (convertView == null) {
                convertView = LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.popupwindow_item_clazz_group_plan, (ViewGroup) null);
            }
            TextView textView = (TextView) convertView.findViewById(C8207R.id.tv_item);
            ImageView imageView = (ImageView) convertView.findViewById(C8207R.id.iv_default);
            LinearLayout linearLayout = (LinearLayout) convertView.findViewById(C8207R.id.ll_container);
            textView.setTextColor(C16970h.m65782d(DialogC11937q.this.f40951d, C8207R.color.CommentTextColor));
            if (position >= DialogC11937q.this.f40948a.size()) {
                imageView.setVisibility(8);
                textView.setText(DialogC11937q.this.f40951d.getString(C8207R.string.pcenter_message_my_GroupPlanManage));
                textView.setTextColor(DialogC11937q.this.f40951d.getResources().getColor(C8207R.color.blue_0099ff));
                linearLayout.setBackgroundResource(C8207R.drawable.dynamic_title_item_blue_bg);
                linearLayout.setOnClickListener(new ViewOnClickListenerC42092b());
                return convertView;
            }
            ClazzGroupPlan clazzGroupPlan = (ClazzGroupPlan) DialogC11937q.this.f40948a.get(position);
            textView.setText(clazzGroupPlan.getGroupPlanName());
            linearLayout.setBackgroundResource(C8207R.drawable.dynamic_title_item_gray_bg);
            if (TextUtils.equals(clazzGroupPlan.getDefaultPlan(), "1")) {
                imageView.setVisibility(0);
            } else {
                imageView.setVisibility(8);
            }
            linearLayout.setOnClickListener(new a(clazzGroupPlan));
            if (DialogC11937q.this.m45869h(clazzGroupPlan.getGroupPlanId(), DialogC11937q.this.f40949b)) {
                textView.setTextColor(DialogC11937q.this.f40951d.getResources().getColor(C8207R.color.blue_0099ff));
                return convertView;
            }
            textView.setTextColor(DialogC11937q.this.f40951d.getResources().getColor(C8207R.color.color_333333));
            return convertView;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.q$c */
    public interface c {
        /* renamed from: a */
        void mo45516a(ClazzGroupPlan clazzGroupPlan);

        /* renamed from: b */
        void mo45517b();
    }

    public DialogC11937q(Context context) {
        super(context);
        this.f40948a = new ArrayList();
        this.f40953f = false;
        this.f40951d = context;
    }

    /* renamed from: g */
    public void m45868g() {
        this.f40952e.setBackgroundResource(C16970h.m65785g(this.f40951d, C8207R.color.background));
    }

    /* renamed from: i */
    public ClazzGroupPlan m45870i(String groupId) {
        for (ClazzGroupPlan clazzGroupPlan : this.f40948a) {
            if (m45869h(clazzGroupPlan.getGroupPlanId(), groupId)) {
                return clazzGroupPlan;
            }
        }
        if (this.f40948a.isEmpty()) {
            return null;
        }
        return this.f40948a.get(0);
    }

    /* renamed from: j */
    public void m45871j() {
        GridView gridView = this.f40952e;
        if (gridView == null || gridView.getAdapter() == null) {
            return;
        }
        ((b) this.f40952e.getAdapter()).notifyDataSetChanged();
    }

    /* renamed from: k */
    public void m45872k(List<ClazzGroupPlan> listGroup) {
        this.f40948a.clear();
        this.f40948a.addAll(listGroup);
        m45871j();
    }

    /* renamed from: l */
    public void m45873l(boolean manageEnable) {
        this.f40953f = manageEnable;
    }

    /* renamed from: m */
    public void m45874m(c listener) {
        this.f40950c = listener;
    }

    /* renamed from: n */
    public void m45875n(String selGroupId) {
        this.f40949b = selGroupId;
    }

    /* renamed from: h */
    public final boolean m45869h(String str1, String str2) {
        if (TextUtils.isEmpty(str1) && TextUtils.isEmpty(str2)) {
            return true;
        }
        return TextUtils.equals(str1, str2);
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.dialog_student_group);
        findViewById(C8207R.id.rlcontainer).setOnClickListener(new a());
        GridView gridView = (GridView) findViewById(C8207R.id.gridView);
        this.f40952e = gridView;
        gridView.setAdapter((ListAdapter) new b(this, null));
        m45868g();
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
        C8163b.m31314g(getWindow());
        if (C8104e.m30969l().m30986t()) {
            C8163b.m31316i(getWindow(), C8104e.m30969l().m30982p(), -1, true);
        } else {
            C8163b.m31317j(getWindow(), -1, true);
        }
    }

    public DialogC11937q(Context context, int themeResId) {
        super(context, themeResId);
        this.f40948a = new ArrayList();
        this.f40953f = false;
        this.f40951d = context;
    }
}
