package com.chaoxing.mobile.fanya.p229ui;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.fanya.C12265d;
import com.chaoxing.mobile.fanya.model.Config;
import com.chaoxing.mobile.fanya.model.CourseBaseResponse;
import com.chaoxing.mobile.fanya.model.CourseWeight;
import com.chaoxing.mobile.fanya.model.CourseWeightItem;
import com.chaoxing.mobile.fanya.model.FlagConfig;
import com.chaoxing.mobile.fanya.model.WeightItem;
import com.chaoxing.mobile.fanya.p229ui.CourseWeightAdapter;
import com.chaoxing.mobile.fanya.view.C13268a;
import com.chaoxing.mobile.group.C14537u;
import com.chaoxing.mobile.group.widget.CourseTopicListTitleBarDialog;
import com.chaoxing.mobile.study.course.AbstractC22114a;
import com.chaoxing.mobile.study.course.InterfaceC22118e;
import com.chaoxing.mobile.webapp.jsprotocal.SpinnerMenu;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import de.C32518b;
import de.C32535s;
import ge.C33346i;
import ie.C33960f;
import io.noties.markwon.image.C34306j;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import org.json.JSONObject;
import p1063wv.C41243d;
import p678j9.C35095f;
import p678j9.C35109t;
import p746lm.InterfaceC37478d;
import p963tb.C40267b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class CourseWeightActivity extends BaseActivity {

    /* renamed from: n */
    public static final int f43773n = 152;

    /* renamed from: a */
    public CToolbar f43774a;

    /* renamed from: b */
    public SwipeRecyclerView f43775b;

    /* renamed from: c */
    public Course f43776c;

    /* renamed from: d */
    public CourseTopicListTitleBarDialog f43777d;

    /* renamed from: e */
    public SpinnerMenu.SpinnerChild f43778e;

    /* renamed from: f */
    public View f43779f;

    /* renamed from: h */
    public CourseWeightAdapter f43781h;

    /* renamed from: g */
    public List<CourseWeightItem> f43780g = new ArrayList();

    /* renamed from: i */
    public CourseWeightAdapter.InterfaceC12790g f43782i = new C12775d();

    /* renamed from: j */
    public CToolbar.InterfaceC8173c f43783j = new C12780i();

    /* renamed from: k */
    public View.OnClickListener f43784k = new ViewOnClickListenerC12781j();

    /* renamed from: l */
    public CourseTopicListTitleBarDialog.InterfaceC15974e<SpinnerMenu.SpinnerChild> f43785l = new C12773b();

    /* renamed from: m */
    public DialogInterface.OnDismissListener f43786m = new DialogInterfaceOnDismissListenerC12774c();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.CourseWeightActivity$a */
    public class C12772a extends AbstractC22114a<CourseBaseResponse> {
        public C12772a(AppCompatActivity activity, InterfaceC22118e callback) {
            super(activity, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public CourseBaseResponse mo25639c(String json) throws IOException {
            return (CourseBaseResponse) C41243d.m166798a().m107935r(json, CourseBaseResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.CourseWeightActivity$b */
    public class C12773b implements CourseTopicListTitleBarDialog.InterfaceC15974e<SpinnerMenu.SpinnerChild> {
        public C12773b() {
        }

        @Override // com.chaoxing.mobile.group.widget.CourseTopicListTitleBarDialog.InterfaceC15974e
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo49479a(SpinnerMenu.SpinnerChild item) {
            if (CourseWeightActivity.this.f43777d != null) {
                CourseWeightActivity.this.f43777d.dismiss();
            }
            if (item == null) {
                return;
            }
            CourseWeightActivity.this.f43778e = item;
            CourseWeightActivity.this.f43774a.getTitleView().setText(item.getMenu());
            CourseWeightActivity.this.initData();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.CourseWeightActivity$c */
    public class DialogInterfaceOnDismissListenerC12774c implements DialogInterface.OnDismissListener {
        public DialogInterfaceOnDismissListenerC12774c() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialog) {
            CourseWeightActivity.this.m49465y5(0);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.CourseWeightActivity$d */
    public class C12775d implements CourseWeightAdapter.InterfaceC12790g {
        public C12775d() {
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.CourseWeightAdapter.InterfaceC12790g
        /* renamed from: a */
        public void mo49481a(WeightItem weightItem) {
            CourseWeightActivity.this.m49467E5(weightItem);
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.CourseWeightAdapter.InterfaceC12790g
        /* renamed from: b */
        public void mo49482b(CourseWeightItem item) {
            CourseWeightActivity.this.m49469G5(item);
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.CourseWeightAdapter.InterfaceC12790g
        /* renamed from: c */
        public void mo49483c(CourseWeightItem courseWeightItem, Config config) {
            CourseWeightActivity.this.m49477z5(courseWeightItem, config);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.CourseWeightActivity$e */
    public class DialogInterfaceOnClickListenerC12776e implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC12776e() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.CourseWeightActivity$f */
    public class C12777f implements C14537u.f {

        /* renamed from: a */
        public final /* synthetic */ Config f43792a;

        public C12777f(final Config val$config) {
            this.f43792a = val$config;
        }

        @Override // com.chaoxing.mobile.group.C14537u.f
        /* renamed from: a */
        public void mo49484a(int score) {
            if (score == this.f43792a.getValue()) {
                return;
            }
            this.f43792a.setValue(score);
            CourseWeightActivity.this.f43781h.notifyDataSetChanged();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.CourseWeightActivity$g */
    public class C12778g implements C13268a.c {

        /* renamed from: a */
        public final /* synthetic */ CourseWeightItem f43794a;

        public C12778g(final CourseWeightItem val$courseWeightItem) {
            this.f43794a = val$courseWeightItem;
        }

        @Override // com.chaoxing.mobile.fanya.view.C13268a.c
        /* renamed from: a */
        public void mo45515a(int index, String item) {
            if (!C26117w.m106867s(item) && this.f43794a.getWeightItem().getProportion() != null) {
                this.f43794a.getWeightItem().getProportion().setValue(item);
                CourseWeightActivity.this.f43781h.notifyDataSetChanged();
            }
        }

        @Override // com.chaoxing.mobile.fanya.view.C13268a.c
        public void onDismiss() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.CourseWeightActivity$h */
    public class C12779h implements Observer<C35109t<DataModel<CourseWeight>>> {
        public C12779h() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C35109t<DataModel<CourseWeight>> apiResponse) {
            DataModel<CourseWeight> dataModelM139286g;
            if (apiResponse == null || !apiResponse.isSuccessful()) {
                return;
            }
            if (apiResponse.m139286g() != null && (dataModelM139286g = apiResponse.m139286g()) != null && dataModelM139286g.getResult() == 1) {
                CourseWeightActivity.this.m49476x5(dataModelM139286g.getData());
            }
            CourseWeightActivity.this.f43779f.setVisibility(8);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.CourseWeightActivity$i */
    public class C12780i implements CToolbar.InterfaceC8173c {
        public C12780i() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar cToolbar, View view) throws NumberFormatException {
            if (view == CourseWeightActivity.this.f43774a.getLeftAction()) {
                CourseWeightActivity.this.onBackPressed();
                return;
            }
            if (view == CourseWeightActivity.this.f43774a.getRightAction()) {
                CourseWeightActivity.this.m49471q5();
            } else if (view == CourseWeightActivity.this.f43774a.getTitleLayout()) {
                CourseWeightActivity.this.m49465y5(1);
                CourseWeightActivity.this.m49466A5();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.CourseWeightActivity$j */
    public class ViewOnClickListenerC12781j implements View.OnClickListener {
        public ViewOnClickListenerC12781j() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (v11 == CourseWeightActivity.this.f43774a.getTitleView()) {
                CourseWeightActivity.this.m49465y5(1);
                CourseWeightActivity.this.m49466A5();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.CourseWeightActivity$k */
    public class DialogInterfaceOnClickListenerC12782k implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ String f43799a;

        /* renamed from: b */
        public final /* synthetic */ int f43800b;

        public DialogInterfaceOnClickListenerC12782k(final String val$json, final int val$flag) {
            this.f43799a = val$json;
            this.f43800b = val$flag;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            CourseWeightActivity.this.m49470H5(this.f43799a, this.f43800b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.CourseWeightActivity$l */
    public class C12783l implements Observer<C32518b<CourseBaseResponse>> {
        public C12783l() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CourseBaseResponse> apiResponse) {
            if (apiResponse.m132375f()) {
                CourseWeightActivity.this.f43779f.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                if (apiResponse.f125855c.isStatus()) {
                    CourseBaseResponse courseBaseResponse = apiResponse.f125855c;
                    if (courseBaseResponse != null) {
                        C6518a.m23606k(CourseWeightActivity.this, courseBaseResponse.getMsg()).m23623s();
                        CourseWeightActivity.this.finish();
                    }
                } else {
                    C6518a.m23606k(CourseWeightActivity.this, apiResponse.f125855c.getMsg()).m23623s();
                }
                CourseWeightActivity.this.f43779f.setVisibility(8);
                return;
            }
            if (apiResponse.m132373d()) {
                CourseWeightActivity.this.f43779f.setVisibility(8);
            }
        }
    }

    /* renamed from: C5 */
    private void m49448C5() {
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.m24879v("各项权重值相加等于100%才可以完成哦~");
        customerDialog.m24869N("知道了", null);
        customerDialog.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initData() {
        ((InterfaceC37478d) C35095f.m139223e(C40267b.f146614d).m140462o(InterfaceC37478d.class)).m154109S(this.f43778e.getOption(), this.f43776c.f23564id).observe(this, new C12779h());
    }

    private void initView() {
        CToolbar cToolbar = (CToolbar) findViewById(C8207R.id.toolBar);
        this.f43774a = cToolbar;
        cToolbar.setOnActionClickListener(this.f43783j);
        this.f43774a.getRightAction().setVisibility(0);
        this.f43774a.getRightAction().setText(getResources().getString(C8207R.string.finish));
        this.f43774a.getRightAction().setTextColor(getResources().getColor(C8207R.color.chaoxing_blue));
        if (!this.f43776c.clazzList.isEmpty()) {
            this.f43774a.getTitleView().setText(this.f43776c.clazzList.get(0).name);
        }
        m49465y5(0);
        View viewFindViewById = findViewById(C8207R.id.loading_view);
        this.f43779f = viewFindViewById;
        viewFindViewById.setVisibility(8);
        SwipeRecyclerView swipeRecyclerView = (SwipeRecyclerView) findViewById(C8207R.id.rv_weight);
        this.f43775b = swipeRecyclerView;
        swipeRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        CourseWeightAdapter courseWeightAdapter = new CourseWeightAdapter(this, this.f43780g);
        this.f43781h = courseWeightAdapter;
        this.f43775b.setAdapter(courseWeightAdapter);
        this.f43781h.m49492s(this.f43782i);
    }

    /* renamed from: s5 */
    private List<String> m49464s5() {
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 <= 100; i11++) {
            arrayList.add(i11 + C34306j.f129810a);
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: y5 */
    public void m49465y5(int folder) {
        if (folder == 0) {
            this.f43774a.getTitleView().setOnClickListener(this.f43784k);
            this.f43774a.getTitleView().setCompoundDrawablePadding((int) C6514d.m23592a(this, 8.0f));
            this.f43774a.getTitleView().setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.blue_ic_down, 0);
        } else if (folder != 1) {
            this.f43774a.getTitleView().setOnClickListener(null);
            this.f43774a.getTitleView().setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
        } else {
            this.f43774a.getTitleView().setOnClickListener(this.f43784k);
            this.f43774a.getTitleView().setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.blue_ic_up, 0);
            this.f43774a.getTitleView().setCompoundDrawablePadding((int) C6514d.m23592a(this, 8.0f));
        }
    }

    /* renamed from: A5 */
    public final void m49466A5() {
        CourseTopicListTitleBarDialog courseTopicListTitleBarDialog = new CourseTopicListTitleBarDialog(this, C8207R.style.StudyTheme_Light_Dialog);
        this.f43777d = courseTopicListTitleBarDialog;
        courseTopicListTitleBarDialog.m61820m(this.f43785l);
        this.f43777d.setCanceledOnTouchOutside(false);
        this.f43777d.setOnDismissListener(this.f43786m);
        this.f43777d.m61819l(m49472t5());
        this.f43777d.m61821n(152);
        this.f43777d.m61818k(this.f43778e);
        this.f43777d.m61823p(true);
        this.f43777d.m61822o("搜索班级");
        this.f43777d.show();
    }

    /* renamed from: E5 */
    public final void m49467E5(WeightItem weightItem) {
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.setCanceledOnTouchOutside(true);
        customerDialog.m24858C(weightItem.getTips());
        customerDialog.m24866K(getResources().getString(C8207R.string.positive), new DialogInterfaceOnClickListenerC12776e());
        customerDialog.show();
    }

    /* renamed from: F5 */
    public final void m49468F5(String json, int flag) {
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.m24879v(getString(C8207R.string.course_weight_re_check_tips));
        customerDialog.m24869N(getResources().getString(C8207R.string.positive), new DialogInterfaceOnClickListenerC12782k(json, flag));
        customerDialog.m24864I(getResources().getString(C8207R.string.cancel), null);
        customerDialog.show();
    }

    /* renamed from: H5 */
    public final void m49470H5(final String analysisWeight, final int flag) {
        ((InterfaceC37478d) new C33346i().m135176k(new C12772a(this, new InterfaceC22118e() { // from class: com.chaoxing.mobile.fanya.ui.p0
            @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
            /* renamed from: a */
            public final void mo25642a() {
                this.f45270a.m49470H5(analysisWeight, flag);
            }
        })).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154152j(this.f43776c.f23564id, this.f43778e.getOption(), analysisWeight, flag).observe(this, new C12783l());
    }

    /* renamed from: q5 */
    public final void m49471q5() throws NumberFormatException {
        JSONObject jSONObject = new JSONObject();
        try {
            int i11 = 0;
            int flag = 0;
            for (CourseWeightItem courseWeightItem : this.f43780g) {
                if (courseWeightItem.getItemType() == 1) {
                    flag = courseWeightItem.getFlagConfig().getFlag();
                } else if (courseWeightItem.getItemType() == 2) {
                    WeightItem weightItem = courseWeightItem.getWeightItem();
                    if (weightItem.getProportion() != null) {
                        int i12 = Integer.parseInt(weightItem.getProportion().getValue().replace(C34306j.f129810a, ""));
                        i11 += i12;
                        jSONObject.put(weightItem.getProportion().getKey(), i12);
                    }
                    if (weightItem.getConfig() != null && !weightItem.getConfig().isEmpty()) {
                        for (Config config : weightItem.getConfig()) {
                            jSONObject.put(config.getKey(), config.getValue());
                        }
                    }
                }
            }
            if (i11 != 100) {
                m49448C5();
                return;
            }
            String option = this.f43778e.getOption();
            Course course = this.f43776c;
            if (course == null || !C33960f.m137141q(course.clazzList)) {
                m49470H5(jSONObject.toString(), flag);
                return;
            }
            Clazz clazz = this.f43776c.clazzList.get(0);
            Iterator<Clazz> it = this.f43776c.clazzList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Clazz next = it.next();
                if (Objects.equals(option, next.f23564id)) {
                    clazz = next;
                    break;
                }
            }
            if (clazz.visiblescore == 1) {
                m49468F5(jSONObject.toString(), flag);
            } else {
                m49470H5(jSONObject.toString(), flag);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: t5 */
    public final List m49472t5() {
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < this.f43776c.clazzList.size(); i11++) {
            Clazz clazz = this.f43776c.clazzList.get(i11);
            SpinnerMenu.SpinnerChild spinnerChild = new SpinnerMenu.SpinnerChild();
            spinnerChild.setMenu(clazz.name);
            spinnerChild.setbName(clazz.name);
            spinnerChild.setSelect(true);
            spinnerChild.setbId(i11);
            spinnerChild.setOption(clazz.f23564id);
            arrayList.add(spinnerChild);
        }
        return arrayList;
    }

    /* renamed from: u5 */
    public final CourseWeightItem m49473u5(FlagConfig flagConfig) {
        CourseWeightItem courseWeightItem = new CourseWeightItem();
        courseWeightItem.setItemType(1);
        courseWeightItem.setFlagConfig(flagConfig);
        return courseWeightItem;
    }

    /* renamed from: v5 */
    public final CourseWeightItem m49474v5(WeightItem weightItem) {
        CourseWeightItem courseWeightItem = new CourseWeightItem();
        courseWeightItem.setItemType(2);
        courseWeightItem.setWeightItem(weightItem);
        return courseWeightItem;
    }

    /* renamed from: w5 */
    public final SpinnerMenu.SpinnerChild m49475w5() {
        Clazz clazz = this.f43776c.clazzList.get(0);
        SpinnerMenu.SpinnerChild spinnerChild = new SpinnerMenu.SpinnerChild();
        spinnerChild.setMenu(clazz.name);
        spinnerChild.setbName(clazz.name);
        spinnerChild.setSelect(true);
        spinnerChild.setbId(0);
        spinnerChild.setOption(clazz.f23564id);
        return spinnerChild;
    }

    /* renamed from: x5 */
    public final void m49476x5(CourseWeight courseWeight) {
        this.f43780g.clear();
        ArrayList arrayList = new ArrayList();
        if (courseWeight.getFlagConfig() != null) {
            arrayList.add(m49473u5(courseWeight.getFlagConfig()));
        }
        Iterator<WeightItem> it = courseWeight.getList().iterator();
        while (it.hasNext()) {
            arrayList.add(m49474v5(it.next()));
        }
        this.f43780g.addAll(arrayList);
        this.f43781h.notifyDataSetChanged();
    }

    /* renamed from: z5 */
    public final void m49477z5(CourseWeightItem courseWeightItem, Config config) {
        C14537u c14537u = new C14537u();
        c14537u.m56076k(0.0f, 9999.0f);
        c14537u.m56075j(config.getValue());
        c14537u.m56077l(new C12777f(config));
        c14537u.m56080o(this.f43774a, this, config.getTitle());
    }

    /* renamed from: G5 */
    public final void m49469G5(CourseWeightItem courseWeightItem) {
        List<String> listM49464s5 = m49464s5();
        C13268a c13268a = new C13268a(this);
        c13268a.m51008f(3);
        c13268a.m51011i(courseWeightItem.getWeightItem().getTitle());
        c13268a.m51007e(listM49464s5);
        try {
            if (courseWeightItem.getWeightItem().getProportion() != null) {
                c13268a.m51010h(Integer.parseInt(courseWeightItem.getWeightItem().getProportion().getValue().replace(C34306j.f129810a, "")));
            }
        } catch (Exception e11) {
            e11.printStackTrace();
            c13268a.m51010h(listM49464s5.size() / 2);
        }
        c13268a.m51009g(new C12778g(courseWeightItem));
        c13268a.m51012j();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        CourseTopicListTitleBarDialog courseTopicListTitleBarDialog;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 152 && resultCode == -1 && (courseTopicListTitleBarDialog = this.f43777d) != null) {
            courseTopicListTitleBarDialog.m61817j(data);
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_course_weight);
        Course course = (Course) C12265d.m47318b().m47320c("course");
        this.f43776c = course;
        if (course == null) {
            C6518a.m23606k(this, "参数错误").m23623s();
            finish();
        }
        initView();
        this.f43778e = m49475w5();
        initData();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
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

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }
}
