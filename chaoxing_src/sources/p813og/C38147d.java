package p813og;

import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.course.bean.ClazzGroupPlan;
import com.chaoxing.mobile.course.p225ui.view.ClazzGroupManagerItemNewView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: og.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C38147d extends BaseAdapter {

    /* renamed from: a */
    public List<ClazzGroupPlan> f140921a;

    /* renamed from: b */
    public Context f140922b;

    /* renamed from: c */
    public g f140923c;

    /* renamed from: d */
    public int f140924d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: og.d$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ClazzGroupPlan f140925a;

        public a(final ClazzGroupPlan val$clazzGroupPlan1) {
            this.f140925a = val$clazzGroupPlan1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C38147d.this.f140923c != null) {
                C38147d.this.m157068e(this.f140925a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: og.d$b */
    public class b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ClazzGroupPlan f140927a;

        public b(final ClazzGroupPlan val$clazzGroupPlan1) {
            this.f140927a = val$clazzGroupPlan1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C38147d.this.f140923c != null) {
                C38147d.this.f140923c.mo45204c5(this.f140927a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: og.d$c */
    public class c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ClazzGroupPlan f140929a;

        public c(final ClazzGroupPlan val$clazzGroupPlan1) {
            this.f140929a = val$clazzGroupPlan1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C38147d.this.f140923c != null) {
                C38147d.this.m157069f(this.f140929a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: og.d$d */
    public class d implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ClazzGroupPlan f140931a;

        public d(final ClazzGroupPlan val$clazzGroupPlan1) {
            this.f140931a = val$clazzGroupPlan1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C38147d.this.f140923c != null) {
                C38147d.this.f140923c.mo45205f2(this.f140931a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: og.d$e */
    public class e implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ClazzGroupPlan f140933a;

        public e(final ClazzGroupPlan val$groupPlan) {
            this.f140933a = val$groupPlan;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            C38147d.this.f140923c.mo45202O4(this.f140933a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: og.d$f */
    public class f implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ClazzGroupPlan f140935a;

        public f(final ClazzGroupPlan val$groupPlan) {
            this.f140935a = val$groupPlan;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            C38147d.this.f140923c.mo45203Y6(this.f140935a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: og.d$g */
    public interface g {
        /* renamed from: O4 */
        void mo45202O4(ClazzGroupPlan personGroup);

        /* renamed from: Y6 */
        void mo45203Y6(ClazzGroupPlan personGroup);

        /* renamed from: c5 */
        void mo45204c5(ClazzGroupPlan personGroup);

        /* renamed from: f2 */
        void mo45205f2(ClazzGroupPlan personGroup);
    }

    public C38147d(List<ClazzGroupPlan> lists, Context context) {
        this.f140924d = 0;
        this.f140921a = lists;
        this.f140922b = context;
    }

    /* renamed from: d */
    public void m157067d(g deleteItemListener) {
        this.f140923c = deleteItemListener;
    }

    /* renamed from: e */
    public final void m157068e(ClazzGroupPlan groupPlan) {
        CustomerDialog customerDialog = new CustomerDialog(this.f140922b);
        customerDialog.m24858C(this.f140922b.getString(C8207R.string.clazz_group_plan_confirm_delete_plan));
        customerDialog.m24869N(this.f140922b.getString(C8207R.string.ok_button), new f(groupPlan)).m24864I(this.f140922b.getString(C8207R.string.comment_cancle), null);
        customerDialog.show();
    }

    /* renamed from: f */
    public final void m157069f(ClazzGroupPlan groupPlan) {
        CustomerDialog customerDialog = new CustomerDialog(this.f140922b);
        customerDialog.m24858C(this.f140922b.getString(C8207R.string.clazz_group_plan_confirm_set_default_plan));
        customerDialog.m24869N(this.f140922b.getString(C8207R.string.ok_button), new e(groupPlan)).m24864I(this.f140922b.getString(C8207R.string.comment_cancle), null);
        customerDialog.show();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List<ClazzGroupPlan> list = this.f140921a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        List<ClazzGroupPlan> list = this.f140921a;
        if (list == null) {
            return null;
        }
        return list.get(position);
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null || !(convertView instanceof ClazzGroupManagerItemNewView)) {
            convertView = LayoutInflater.from(this.f140922b).inflate(C8207R.layout.fragment_group_manager_new_item, (ViewGroup) null);
        }
        ClazzGroupManagerItemNewView clazzGroupManagerItemNewView = (ClazzGroupManagerItemNewView) convertView;
        ClazzGroupPlan clazzGroupPlan = this.f140921a.get(position);
        clazzGroupManagerItemNewView.setGroupPlanInfo(clazzGroupPlan);
        clazzGroupManagerItemNewView.f40961c.setText(clazzGroupPlan.getGroupPlanName());
        if (TextUtils.equals(clazzGroupPlan.getDefaultPlan(), "1")) {
            clazzGroupManagerItemNewView.f40962d.setVisibility(0);
            clazzGroupManagerItemNewView.f40965g.setText(this.f140922b.getString(C8207R.string.clazz_group_plan_cancel_default_plan));
        } else {
            clazzGroupManagerItemNewView.f40962d.setVisibility(8);
            clazzGroupManagerItemNewView.f40965g.setText(this.f140922b.getString(C8207R.string.clazz_group_plan_set_default_plan));
        }
        int i11 = this.f140924d;
        if (i11 == 9) {
            clazzGroupManagerItemNewView.f40967i.setVisibility(0);
            clazzGroupManagerItemNewView.f40966h.setVisibility(8);
            clazzGroupManagerItemNewView.f40968j.setVisibility(8);
        } else if (i11 == 10) {
            clazzGroupManagerItemNewView.f40967i.setVisibility(8);
            clazzGroupManagerItemNewView.f40966h.setVisibility(0);
            clazzGroupManagerItemNewView.f40968j.setVisibility(8);
        } else {
            clazzGroupManagerItemNewView.f40967i.setVisibility(8);
        }
        clazzGroupManagerItemNewView.f40963e.setOnClickListener(new a(clazzGroupPlan));
        clazzGroupManagerItemNewView.f40969k.setOnClickListener(new b(clazzGroupPlan));
        clazzGroupManagerItemNewView.f40965g.setOnClickListener(new c(clazzGroupPlan));
        clazzGroupManagerItemNewView.f40964f.setOnClickListener(new d(clazzGroupPlan));
        return convertView;
    }

    public C38147d(List<ClazzGroupPlan> lists, Context context, int sort_key) {
        this.f140921a = lists;
        this.f140922b = context;
        this.f140924d = sort_key;
    }
}
