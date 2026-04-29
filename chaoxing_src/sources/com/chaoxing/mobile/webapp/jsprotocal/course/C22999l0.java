package com.chaoxing.mobile.webapp.jsprotocal.course;

import android.app.Activity;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.fanya.aphone.C6930c;
import com.chaoxing.fanya.aphone.p212ui.course.CourseListAdapter;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.lib_calculator.C7649b;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.editor.EditorForHtmlFragment;
import com.chaoxing.mobile.resource.C21097f;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.ResourceClassBridge;
import com.chaoxing.mobile.resource.p246ui.CreateCourseActivity;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import m30.InterfaceC37621c;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_IMPORT_TO_COURSE")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.course.l0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22999l0 extends AbstractC22898a {

    /* renamed from: k */
    public List<Course> f84882k;

    /* renamed from: l */
    public CourseListAdapter f84883l;

    /* renamed from: m */
    public C21097f.g0 f84884m;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.course.l0$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f84885a;

        public a(final CustomerDialog val$dialog) {
            this.f84885a = val$dialog;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C22999l0.this.m92295N();
            this.f84885a.dismiss();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.course.l0$b */
    public class b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f84887a;

        public b(final CustomerDialog val$dialog) {
            this.f84887a = val$dialog;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C6930c.m25609d();
            this.f84887a.dismiss();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.course.l0$c */
    public class c implements InterfaceC37621c {
        public c() {
        }

        @Override // m30.InterfaceC37621c
        /* renamed from: a */
        public void mo20919a(View itemView, int position) {
            ((CheckBox) itemView.findViewById(C8207R.id.cb_selector)).setChecked(!r1.isChecked());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.course.l0$d */
    public class d implements C21097f.g0 {
        public d() {
        }

        @Override // com.chaoxing.mobile.resource.C21097f.g0
        /* renamed from: a */
        public void mo26204a(List<Resource> courseList) {
            C22999l0.this.f84882k.clear();
            Iterator<Resource> it = C21097f.m83252H().m83264C().iterator();
            while (it.hasNext()) {
                Object objM82675A = ResourceClassBridge.m82675A(it.next());
                if (objM82675A instanceof Course) {
                    C22999l0.this.f84882k.add((Course) objM82675A);
                }
            }
            C22999l0.this.m92293P();
        }

        @Override // com.chaoxing.mobile.resource.C21097f.g0
        public void onStart() {
        }
    }

    /* renamed from: K */
    private void m92290K() {
        Intent intent = new Intent(this.f84530a, (Class<?>) CreateCourseActivity.class);
        intent.putExtra("folderId", "-1");
        intent.putExtra("mode", 30721);
        this.f84530a.startActivity(intent);
    }

    /* renamed from: M */
    private void m92291M(View view, CustomerDialog dialog) {
        if (this.f84882k.isEmpty()) {
            m92292O();
            return;
        }
        ((TextView) view.findViewById(C8207R.id.tvTitle)).setText("选择课程");
        Button button = (Button) view.findViewById(C8207R.id.btnOk);
        button.setText(C7649b.f24733I);
        button.setOnClickListener(new a(dialog));
        Button button2 = (Button) view.findViewById(C8207R.id.btnCancel);
        button2.setText(EditorForHtmlFragment.f41743O1);
        button2.setOnClickListener(new b(dialog));
        SwipeRecyclerView swipeRecyclerView = (SwipeRecyclerView) view.findViewById(C8207R.id.rv_course);
        swipeRecyclerView.setLayoutManager(new LinearLayoutManager(this.f84530a));
        this.f84883l = new CourseListAdapter(this.f84530a, this.f84882k);
        swipeRecyclerView.setOnItemClickListener(new c());
        swipeRecyclerView.setAdapter(this.f84883l);
        this.f84883l.notifyDataSetChanged();
    }

    /* renamed from: O */
    private void m92292O() {
        if (this.f84882k.isEmpty()) {
            CustomerDialog customerDialog = new CustomerDialog(this.f84530a);
            customerDialog.m24879v("未检测到引用课程，请至首页课程模块新建课程");
            customerDialog.m24869N(C7649b.f24733I, null);
            customerDialog.show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: P */
    public void m92293P() {
        if (this.f84530a.isFinishing()) {
            return;
        }
        if (this.f84882k.isEmpty()) {
            m92292O();
            return;
        }
        CustomerDialog customerDialog = new CustomerDialog(this.f84530a);
        customerDialog.setTitle("选择课程");
        View viewInflate = LayoutInflater.from(this.f84530a).inflate(C8207R.layout.dialog_select_course_content_view, (ViewGroup) null, false);
        m92291M(viewInflate, customerDialog);
        customerDialog.setContentView(viewInflate);
        customerDialog.show();
    }

    /* renamed from: N */
    public final void m92295N() {
        try {
            if (this.f84883l.m26108o() != null) {
                Course courseM26108o = this.f84883l.m26108o();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("courseId", courseM26108o.f23564id);
                m91916q(jSONObject.toString());
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    public C22999l0(Activity activity, WebClient webClient) {
        super(activity, webClient);
        this.f84882k = new ArrayList();
        this.f84884m = new d();
    }

    /* renamed from: G */
    private void m92286G() {
        C21097f.m83252H().m83269I(this.f84530a);
        C21097f.m83252H().m83283W(this.f84884m);
    }

    /* renamed from: L */
    public void m92294L(String value) {
        m92286G();
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void destory() {
        C21097f.m83252H().m83276P(this.f84884m);
        super.destory();
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        m92294L(value);
    }
}
