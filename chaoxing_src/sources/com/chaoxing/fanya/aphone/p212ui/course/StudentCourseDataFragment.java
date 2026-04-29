package com.chaoxing.fanya.aphone.p212ui.course;

import ae.C0133a;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.android.common.utils.StringUtils;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.fanya.aphone.p212ui.course.CourseResourceDataAdapter;
import com.chaoxing.fanya.model.CourseResourceDataListResponse;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.AppInfo;
import com.chaoxing.mobile.app.LoadMoreFooter;
import com.chaoxing.mobile.clouddisk.C10355f0;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.course.persistence.C11602w;
import com.chaoxing.mobile.group.TopicImage;
import com.chaoxing.mobile.group.p230ui.TopicImageViewerActivity;
import com.chaoxing.mobile.resource.C21081a0;
import com.chaoxing.mobile.resource.C21234p;
import com.chaoxing.mobile.resource.FolderInfo;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.YunPan;
import com.chaoxing.mobile.rss.RssChannelInfo;
import com.chaoxing.mobile.study.course.AbstractC22114a;
import com.chaoxing.mobile.study.course.InterfaceC22118e;
import com.chaoxing.mobile.util.C22766f;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppCommonViewer;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.mobile.widget.StiffSearchBar;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.C25727R;
import com.fanzhou.common.ImageObject;
import com.fanzhou.common.PreviewConfig;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import de.C32518b;
import de.C32535s;
import ge.C33346i;
import ie.C33960f;
import java.io.IOException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import jm.C35161a;
import m30.InterfaceC37621c;
import org.json.JSONException;
import org.json.JSONObject;
import p1063wv.C41243d;
import p540e9.SharedPreferencesC32779b;
import p678j9.C35109t;
import p746lm.C37477c;
import p746lm.InterfaceC37478d;
import p961t9.C40262a;
import p963tb.C40267b;
import p983ub.C40492a;
import retrofit2.C39533e0;
import retrofit2.InterfaceC39530d;
import retrofit2.InterfaceC39534f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class StudentCourseDataFragment extends BaseFragment {

    /* renamed from: D */
    public static final String f22741D = "sp_course_resource_";

    /* renamed from: E */
    public static final String f22742E = "student_resource_show_tasks_tips";

    /* renamed from: F */
    public static final String f22743F = "StudentCourseDataFragment";

    /* renamed from: G */
    public static final int f22744G = Integer.MAX_VALUE;

    /* renamed from: H */
    public static final int f22745H = 0;

    /* renamed from: A */
    public Resource f22746A;

    /* renamed from: e */
    public SwipeRecyclerView f22749e;

    /* renamed from: f */
    public CourseResourceDataAdapter f22750f;

    /* renamed from: g */
    public LoadMoreFooter f22751g;

    /* renamed from: h */
    public StiffSearchBar f22752h;

    /* renamed from: i */
    public View f22753i;

    /* renamed from: j */
    public TextView f22754j;

    /* renamed from: n */
    public String f22758n;

    /* renamed from: o */
    public String f22759o;

    /* renamed from: p */
    public String f22760p;

    /* renamed from: q */
    public int f22761q;

    /* renamed from: t */
    public String f22764t;

    /* renamed from: u */
    public String f22765u;

    /* renamed from: v */
    public boolean f22766v;

    /* renamed from: w */
    public boolean f22767w;

    /* renamed from: z */
    public String f22770z;

    /* renamed from: k */
    public List<Resource> f22755k = new ArrayList();

    /* renamed from: l */
    public List<Resource> f22756l = new ArrayList();

    /* renamed from: m */
    public int f22757m = 1;

    /* renamed from: r */
    public String f22762r = "";

    /* renamed from: s */
    public String f22763s = "";

    /* renamed from: x */
    public boolean f22768x = true;

    /* renamed from: y */
    public C21234p f22769y = new C21234p();

    /* renamed from: B */
    public InterfaceC37621c f22747B = new C7183j();

    /* renamed from: C */
    public SwipeRecyclerView.InterfaceC32249g f22748C = new C7178e();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentCourseDataFragment$a */
    public class C7174a extends AbstractC22114a<CourseResourceDataListResponse> {
        public C7174a(Fragment fragment, InterfaceC22118e callback) {
            super(fragment, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public CourseResourceDataListResponse mo25639c(String json) throws IOException {
            return (CourseResourceDataListResponse) C41243d.m166798a().m107935r(json, CourseResourceDataListResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentCourseDataFragment$b */
    public class C7175b implements Observer<C32518b<CourseResourceDataListResponse>> {
        public C7175b() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CourseResourceDataListResponse> apiResponse) {
            if (apiResponse.m132375f()) {
                return;
            }
            if (apiResponse.m132376g()) {
                StudentCourseDataFragment.this.m26564P9(apiResponse.f125855c);
            } else {
                apiResponse.m132373d();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentCourseDataFragment$c */
    public class C7176c implements InterfaceC22118e {

        /* renamed from: a */
        public final /* synthetic */ String f22773a;

        /* renamed from: b */
        public final /* synthetic */ String f22774b;

        /* renamed from: c */
        public final /* synthetic */ String f22775c;

        /* renamed from: d */
        public final /* synthetic */ String f22776d;

        /* renamed from: e */
        public final /* synthetic */ String f22777e;

        public C7176c(final String val$courseId, final String val$searchKey, final String val$finalRootId, final String val$clazzId, final String val$personId) {
            this.f22773a = val$courseId;
            this.f22774b = val$searchKey;
            this.f22775c = val$finalRootId;
            this.f22776d = val$clazzId;
            this.f22777e = val$personId;
        }

        @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
        /* renamed from: a */
        public void mo25642a() {
            StudentCourseDataFragment.this.m26570ba(this.f22773a, this.f22774b, this.f22775c, this.f22776d, this.f22777e);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentCourseDataFragment$d */
    public class C7177d extends AbstractC22114a<CourseResourceDataListResponse> {
        public C7177d(Fragment fragment, InterfaceC22118e callback) {
            super(fragment, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public CourseResourceDataListResponse mo25639c(String json) throws IOException {
            return (CourseResourceDataListResponse) C41243d.m166798a().m107935r(json, CourseResourceDataListResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentCourseDataFragment$e */
    public class C7178e implements SwipeRecyclerView.InterfaceC32249g {
        public C7178e() {
        }

        @Override // com.yanzhenjie.recyclerview.SwipeRecyclerView.InterfaceC32249g
        /* renamed from: b */
        public void mo26576b() {
            StudentCourseDataFragment.this.m26533M9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentCourseDataFragment$f */
    public class ViewOnClickListenerC7179f implements View.OnClickListener {
        public ViewOnClickListenerC7179f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            SharedPreferencesC32779b.m133260k(StudentCourseDataFragment.this.getContext(), "sp_course_resource_").edit().putBoolean(StudentCourseDataFragment.this.m26535O9(), false).apply();
            StudentCourseDataFragment.this.m26572da();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentCourseDataFragment$g */
    public class C7180g implements CourseResourceDataAdapter.InterfaceC7095f {
        @Override // com.chaoxing.fanya.aphone.p212ui.course.CourseResourceDataAdapter.InterfaceC7095f
        /* renamed from: a */
        public boolean mo26249a(Resource resource) {
            return false;
        }

        public C7180g() {
        }

        @Override // com.chaoxing.fanya.aphone.p212ui.course.CourseResourceDataAdapter.InterfaceC7095f
        /* renamed from: b */
        public void mo26250b(Resource resource) {
            StudentCourseDataFragment.this.m26568Y9(resource);
        }

        @Override // com.chaoxing.fanya.aphone.p212ui.course.CourseResourceDataAdapter.InterfaceC7095f
        /* renamed from: c */
        public void mo26251c(boolean isChecked, Resource resource) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentCourseDataFragment$h */
    public class C7181h extends RecyclerView.OnScrollListener {
        public C7181h() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
            super.onScrollStateChanged(recyclerView, newState);
            StudentCourseDataFragment.this.m26539U9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentCourseDataFragment$i */
    public class ViewOnClickListenerC7182i implements View.OnClickListener {
        public ViewOnClickListenerC7182i() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            Intent intent = new Intent(StudentCourseDataFragment.this.getContext(), (Class<?>) ResourceDataSearchActivity.class);
            CourseArgs courseArgs = new CourseArgs();
            courseArgs.setCourseId(StudentCourseDataFragment.this.f22758n);
            courseArgs.setPersonId(StudentCourseDataFragment.this.f22760p);
            courseArgs.setClazzId(StudentCourseDataFragment.this.f22759o);
            courseArgs.setTeacher(false);
            courseArgs.setRootId(StudentCourseDataFragment.this.f22764t);
            courseArgs.setMicroTopicId(StudentCourseDataFragment.this.f22762r);
            intent.putExtra("courseArgs", courseArgs);
            StudentCourseDataFragment.this.startActivity(intent);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentCourseDataFragment$j */
    public class C7183j implements InterfaceC37621c {
        public C7183j() {
        }

        @Override // m30.InterfaceC37621c
        /* renamed from: a */
        public void mo20919a(View itemView, int position) {
            Resource resource = (Resource) StudentCourseDataFragment.this.f22755k.get(position);
            if (StudentCourseDataFragment.this.f22750f.getItemViewType(position) == CourseResourceDataAdapter.ViewType.TYPE_FOLDER.ordinal()) {
                if (C21081a0.m83141a(resource).getCfid() == -1000) {
                    StudentCourseDataFragment.this.m26569Z9(resource);
                    return;
                } else {
                    StudentCourseDataFragment studentCourseDataFragment = StudentCourseDataFragment.this;
                    studentCourseDataFragment.m26567X9(studentCourseDataFragment.f22758n, String.valueOf(C21081a0.m83141a(resource).getCfid()), C21081a0.m83141a(resource).getFolderName());
                    return;
                }
            }
            StudentCourseDataFragment.this.m26566V9(resource);
            if (C26117w.m106852d(resource.getCataid(), "100000019")) {
                Object contents = resource.getContents();
                if (contents instanceof YunPan) {
                    StudentCourseDataFragment.this.m26540W9(resource, (YunPan) contents);
                    return;
                }
                return;
            }
            if (C33960f.m137137m(StudentCourseDataFragment.this.f22770z)) {
                HashMap map = new HashMap();
                try {
                    map.put("_from_", URLEncoder.encode(StudentCourseDataFragment.this.f22770z, "UTF-8"));
                    map.put("uid", AccountManager.m97946E().m97969F().getPuid());
                    map.put("busi", "1");
                    map.put(SocializeProtocolConstants.PROTOCOL_KEY_EXTEND, StudentCourseDataFragment.this.m26534N9());
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
                resource.setAnalysisMap(map);
            }
            StudentCourseDataFragment.this.f22769y.m83857i(StudentCourseDataFragment.this.getContext(), StudentCourseDataFragment.this, resource);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentCourseDataFragment$k */
    public class C7184k implements InterfaceC39534f<String> {
        public C7184k() {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<String> call, Throwable t11) {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<String> call, C39533e0<String> response) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentCourseDataFragment$l */
    public class C7185l implements Observer<C32518b<CourseResourceDataListResponse>> {
        public C7185l() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CourseResourceDataListResponse> apiResponse) {
            if (apiResponse.m132375f()) {
                return;
            }
            if (apiResponse.m132376g()) {
                StudentCourseDataFragment.this.m26564P9(apiResponse.f125855c);
            } else {
                apiResponse.m132373d();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentCourseDataFragment$m */
    public class C7186m extends AbstractC22114a<CourseResourceDataListResponse> {
        public C7186m(Fragment fragment, InterfaceC22118e callback) {
            super(fragment, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public CourseResourceDataListResponse mo25639c(String json) throws IOException {
            return (CourseResourceDataListResponse) C41243d.m166798a().m107935r(json, CourseResourceDataListResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentCourseDataFragment$n */
    public class C7187n implements Observer<C32518b<CourseResourceDataListResponse>> {
        public C7187n() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CourseResourceDataListResponse> apiResponse) {
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    StudentCourseDataFragment.this.m26564P9(apiResponse.f125855c);
                } else if (apiResponse.m132373d()) {
                    StudentCourseDataFragment.this.f22766v = false;
                }
            }
        }
    }

    /* renamed from: H9 */
    private void m26532H9() {
        LoadMoreFooter loadMoreFooter = new LoadMoreFooter(getContext());
        this.f22751g = loadMoreFooter;
        this.f22749e.m131409b(loadMoreFooter);
        this.f22749e.setLoadMoreView(this.f22751g);
        this.f22749e.setAutoLoadMore(true);
        this.f22751g.mo31679a(this.f22748C);
        this.f22749e.setLoadMoreListener(this.f22748C);
        this.f22751g.m31681c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: M9 */
    public void m26533M9() {
        ((InterfaceC37478d) new C33346i().m135176k(new C7186m(this, new InterfaceC22118e() { // from class: com.chaoxing.fanya.aphone.ui.course.r
            @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
            /* renamed from: a */
            public final void mo25642a() {
                this.f23469a.m26533M9();
            }
        })).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154099O1(C40492a.m164733Y1(this.f22758n, this.f22764t, this.f22765u, this.f22757m, this.f22759o, this.f22760p, this.f22762r + "")).observe(getViewLifecycleOwner(), new C7185l());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: N9 */
    public String m26534N9() {
        try {
            JSONObject jSONObject = new JSONObject();
            if (!C33960f.m137137m(this.f22770z)) {
                return "";
            }
            jSONObject.put("_from_", this.f22770z);
            return URLEncoder.encode(jSONObject.toString(), "UTF-8");
        } catch (Exception e11) {
            e11.printStackTrace();
            return "";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: O9 */
    public String m26535O9() {
        return AccountManager.m97946E().m97969F().getPuid() + "_" + f22742E;
    }

    /* renamed from: Q9 */
    private void m26536Q9(View view) {
        this.f22749e = (SwipeRecyclerView) view.findViewById(C8207R.id.resourceList);
        this.f22754j = (TextView) view.findViewById(C8207R.id.noDataTv);
        this.f22753i = view.findViewById(C8207R.id.tipsView);
        ImageView imageView = (ImageView) view.findViewById(C8207R.id.icon_close);
        m26572da();
        imageView.setOnClickListener(new ViewOnClickListenerC7179f());
        this.f22749e.setLayoutManager(new LinearLayoutManager(getActivity()));
        LoadMoreFooter loadMoreFooter = new LoadMoreFooter(getActivity());
        this.f22751g = loadMoreFooter;
        loadMoreFooter.m31681c();
        StiffSearchBar stiffSearchBar = new StiffSearchBar(getContext());
        this.f22752h = stiffSearchBar;
        this.f22749e.m131410c(stiffSearchBar);
        this.f22752h.m93833a();
        m26532H9();
        this.f22749e.setOnItemClickListener(this.f22747B);
        CourseResourceDataAdapter courseResourceDataAdapter = new CourseResourceDataAdapter(getActivity(), this.f22755k);
        this.f22750f = courseResourceDataAdapter;
        this.f22749e.setAdapter(courseResourceDataAdapter);
        this.f22750f.m26214C(new C7180g());
        this.f22749e.addOnScrollListener(new C7181h());
        this.f22752h.setOnClickListener(new ViewOnClickListenerC7182i());
    }

    /* renamed from: R9 */
    public static StudentCourseDataFragment m26537R9(String courseId, String clazzId, String rootId, String searchKey, int pageIndex, String personId, int clazzState, String belongschoolid) {
        return m26538S9(courseId, clazzId, rootId, searchKey, pageIndex, personId, clazzState, belongschoolid, "");
    }

    /* renamed from: S9 */
    public static StudentCourseDataFragment m26538S9(String courseId, String clazzId, String rootId, String searchKey, int pageIndex, String personId, int clazzState, String belongschoolid, String microTopicId) {
        StudentCourseDataFragment studentCourseDataFragment = new StudentCourseDataFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("mNextPage", pageIndex);
        bundle.putString("courseId", courseId);
        bundle.putString("clazzId", clazzId);
        bundle.putString("searchKey", searchKey);
        bundle.putString("rootId", rootId);
        bundle.putString("personId", personId);
        bundle.putInt("clazzState", clazzState);
        bundle.putString("microTopicId", microTopicId);
        bundle.putString("belongschoolid", belongschoolid);
        studentCourseDataFragment.setArguments(bundle);
        return studentCourseDataFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: U9 */
    public void m26539U9() {
        if (this.f22751g.m31680b()) {
            return;
        }
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) this.f22749e.getLayoutManager();
        int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
        int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
        if (((this.f22749e.getAdapter().getItemCount() - this.f22749e.getHeaderCount()) - this.f22749e.getFooterCount()) - 1 <= iFindLastVisibleItemPosition - iFindFirstVisibleItemPosition || iFindLastVisibleItemPosition <= 1) {
            this.f22751g.m31681c();
        } else {
            this.f22751g.m31683e();
        }
    }

    /* renamed from: aa */
    private void m26541aa(YunPan yunPan) {
        ArrayList arrayList = new ArrayList();
        Iterator<Resource> it = this.f22755k.iterator();
        int iIndexOf = 0;
        while (it.hasNext()) {
            Object contents = it.next().getContents();
            if (contents instanceof YunPan) {
                YunPan yunPan2 = (YunPan) contents;
                if (C10355f0.m39467Z(yunPan2)) {
                    TopicImage topicImage = new TopicImage();
                    PreviewConfig previewConfig = new PreviewConfig();
                    ImageObject imageObject = new ImageObject();
                    previewConfig.setEdit(1);
                    imageObject.setNeedLoadUrl(1);
                    imageObject.setPreviewName(yunPan2.getName());
                    imageObject.setObjectId(yunPan2.getObjectId());
                    imageObject.setResId(yunPan2.getResid());
                    topicImage.setImageObject(imageObject);
                    previewConfig.setShowOpt(1);
                    previewConfig.setJustShowOriginImg(1);
                    topicImage.setConfig(previewConfig);
                    arrayList.add(topicImage);
                    if (Objects.equals(yunPan.getResid(), yunPan2.getResid()) && Objects.equals(yunPan.getObjectId(), yunPan2.getObjectId())) {
                        iIndexOf = arrayList.indexOf(topicImage);
                    }
                }
            }
        }
        TopicImageViewerActivity.m60135G5(getContext(), arrayList, iIndexOf, true);
    }

    /* renamed from: I9 */
    public final void m26560I9() {
        Resource resource;
        if (this.f22764t != null || (resource = this.f22746A) == null) {
            return;
        }
        this.f22755k.add(0, resource);
    }

    /* renamed from: J9 */
    public final void m26561J9() {
        if (TextUtils.isEmpty(this.f22764t)) {
            C11602w.m44678c().m44679a(this.f22763s, this.f22758n).observe(getViewLifecycleOwner(), new Observer() { // from class: com.chaoxing.fanya.aphone.ui.course.q
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    StudentCourseDataFragment.m26543j9(this.f23468a, (C35109t) obj);
                }
            });
        }
    }

    @NonNull
    /* renamed from: K9 */
    public final Resource m26562K9() {
        Resource resource = new Resource();
        resource.setCataid("100000017");
        resource.setDataId("-1000");
        resource.setDataName(getResources().getString(C8207R.string.course_teaching_staff));
        FolderInfo folderInfo = new FolderInfo();
        folderInfo.setFolderName(getResources().getString(C8207R.string.course_teaching_staff));
        folderInfo.setIsOpen("-1");
        folderInfo.setCfid(-1000L);
        resource.setContent(C40262a.m163454g(folderInfo));
        return resource;
    }

    /* renamed from: L9 */
    public boolean m26563L9() {
        return C22766f.m91330a(this.f22755k);
    }

    /* renamed from: P9 */
    public final void m26564P9(CourseResourceDataListResponse result) {
        if (this.f22757m == 1) {
            this.f22755k.clear();
        }
        m26560I9();
        if (result.getResult() == 1) {
            this.f22766v = false;
            this.f22770z = result.get_from_();
            this.f22756l = result.getData();
            this.f22749e.m131417o(false, false);
            this.f22751g.mo31685g(false, false);
            if (!C22766f.m91330a(this.f22756l)) {
                this.f22755k.addAll(this.f22756l);
                this.f22750f.notifyDataSetChanged();
            }
            m26565T9();
        }
    }

    /* renamed from: V9 */
    public final void m26566V9(Resource resource) {
        HashMap<String, Object> map = new HashMap<>();
        map.put("dataId", resource.getDataId());
        map.put("courseId", StringUtils.isEmpty(this.f22758n) ? "" : this.f22758n);
        map.put("clazzId", StringUtils.isEmpty(this.f22759o) ? "" : this.f22759o);
        map.put("cpi", StringUtils.isEmpty(this.f22760p) ? "" : this.f22760p);
        map.put("ut", "s");
        ((InterfaceC37478d) C32535s.m132431c(C40267b.f146629s).m160426g(InterfaceC37478d.class)).m154145g1(map).mo160392i(new C7184k());
    }

    /* renamed from: X9 */
    public final void m26567X9(String courseId, String rootId, String title) {
        Intent intent = new Intent(getActivity(), (Class<?>) FolderChildListActivity.class);
        CourseArgs courseArgs = new CourseArgs();
        courseArgs.setTitle(title);
        courseArgs.setCourseId(courseId);
        courseArgs.setClazzId(this.f22759o);
        courseArgs.setPersonId(this.f22760p);
        courseArgs.setRootId(rootId);
        courseArgs.setClazzState(this.f22761q);
        courseArgs.setMicroTopicId(this.f22762r);
        intent.putExtra("courseArgs", courseArgs);
        startActivity(intent);
    }

    /* renamed from: Z9 */
    public final void m26569Z9(Resource resource) {
        Intent intent = new Intent(getContext(), (Class<?>) WebAppViewerActivity.class);
        WebViewerParams webViewerParams = new WebViewerParams();
        String strM154053s = C37477c.m154053s(this.f22758n, this.f22763s);
        if (!StringUtils.isEmpty(resource.getExtInfo())) {
            try {
                strM154053s = new JSONObject(resource.getExtInfo()).optString("fanyaCoursePageUrl");
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
        webViewerParams.setUrl(strM154053s);
        webViewerParams.setUseClientTool(2);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* renamed from: ba */
    public void m26570ba(String rootId, String courseId, String searchKey, String clazzId, String personId) {
        this.f22758n = courseId;
        this.f22765u = searchKey;
        this.f22757m = 1;
        this.f22755k.clear();
        this.f22750f.notifyDataSetChanged();
        this.f22767w = true;
        this.f22768x = false;
        this.f22751g.m31681c();
        if (C26117w.m106867s(rootId)) {
            rootId = "-1";
        }
        String str = rootId;
        ((InterfaceC37478d) new C33346i().m135176k(new C7177d(this, new C7176c(courseId, searchKey, str, clazzId, personId))).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154099O1(C40492a.m164733Y1(courseId, str, searchKey, this.f22757m, clazzId, personId, this.f22762r + "")).observe(this, new C7175b());
    }

    /* renamed from: ca */
    public void m26571ca(boolean search) {
        this.f22767w = search;
    }

    public void onRefresh() {
        if (this.f22766v) {
            return;
        }
        this.f22766v = true;
        this.f22751g.m31681c();
        this.f22757m = 1;
        ((InterfaceC37478d) new C33346i().m135176k(new C7174a(this, new InterfaceC22118e() { // from class: com.chaoxing.fanya.aphone.ui.course.s
            @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
            /* renamed from: a */
            public final void mo25642a() {
                this.f23470a.onRefresh();
            }
        })).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154099O1(C40492a.m164733Y1(this.f22758n, this.f22764t, this.f22765u, 1, this.f22759o, this.f22760p, this.f22762r + "")).observe(this, new C7187n());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: W9 */
    public void m26540W9(Resource resource, YunPan yunPan) {
        CloudDiskFile1 cloudDiskFile1M39449H0 = C10355f0.m39449H0(yunPan);
        if (!C10355f0.m39491l0(cloudDiskFile1M39449H0)) {
            cloudDiskFile1M39449H0.setResid("");
            cloudDiskFile1M39449H0.setPreview("");
            yunPan.setResid("");
            yunPan.setPreview("");
            resource.setContent(C0133a.m642g(yunPan));
        }
        if (C10355f0.m39466Y(cloudDiskFile1M39449H0)) {
            m26541aa(yunPan);
            return;
        }
        if (C33960f.m137137m(this.f22770z)) {
            HashMap map = new HashMap();
            try {
                map.put(SocializeProtocolConstants.PROTOCOL_KEY_EXTEND, C35161a.m139543a(this.f22770z));
                map.put("canStartClass", "1");
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            resource.setAnalysisMap(map);
            resource.setSourceFrom(1);
        }
        this.f22769y.m83857i(getContext(), this, resource);
    }

    /* renamed from: ea */
    private boolean m26542ea() {
        if (SharedPreferencesC32779b.m133260k(getContext(), "sp_course_resource_").getBoolean(m26535O9(), true) && this.f22761q != 1) {
            return true;
        }
        return false;
    }

    /* renamed from: j9 */
    public static /* synthetic */ void m26543j9(StudentCourseDataFragment studentCourseDataFragment, C35109t c35109t) {
        DataModel dataModel;
        studentCourseDataFragment.getClass();
        if (c35109t.isSuccessful() && (dataModel = (DataModel) c35109t.m139286g()) != null && dataModel.getResult() == 1) {
            Resource resourceM26562K9 = studentCourseDataFragment.m26562K9();
            studentCourseDataFragment.f22746A = resourceM26562K9;
            resourceM26562K9.setExtInfo((String) dataModel.getData());
            studentCourseDataFragment.m26560I9();
            CourseResourceDataAdapter courseResourceDataAdapter = studentCourseDataFragment.f22750f;
            if (courseResourceDataAdapter != null) {
                courseResourceDataAdapter.notifyDataSetChanged();
            }
            studentCourseDataFragment.m26565T9();
        }
    }

    /* renamed from: T9 */
    public final void m26565T9() {
        FragmentActivity activity = getActivity();
        if (this.f22767w && (!this.f22768x || (activity instanceof ResourceDataSearchActivity))) {
            this.f22754j.setText(C25727R.string.common_no_search_result);
        } else if (!C26117w.m106867s(this.f22764t)) {
            this.f22754j.setText(C8207R.string.no_share_file_tip);
        } else {
            this.f22754j.setText(getString(C8207R.string.no_upload_material));
        }
        if (this.f22750f.getItemCount() >= 1) {
            if (this.f22767w) {
                this.f22752h.m93833a();
            } else {
                this.f22752h.m93836d();
            }
            this.f22749e.setVisibility(0);
            this.f22754j.setVisibility(8);
            return;
        }
        if (this.f22767w && !this.f22768x) {
            this.f22749e.setVisibility(0);
            this.f22752h.m93833a();
        }
        this.f22754j.setVisibility(0);
    }

    /* renamed from: Y9 */
    public final void m26568Y9(Resource resource) {
        String channel;
        if (C26117w.m106865q(resource.getKey())) {
            return;
        }
        String key = resource.getKey();
        if (resource.getContents() instanceof AppInfo) {
            AppInfo appInfo = (AppInfo) resource.getContents();
            if (C26117w.m106852d(appInfo.getCataId(), "100000001") && appInfo.getCataId().length() > 5) {
                key = key.substring(5);
            }
            channel = appInfo.getName();
        } else if (resource.getContents() instanceof RssChannelInfo) {
            channel = ((RssChannelInfo) resource.getContents()).getChannel();
        } else {
            channel = "";
        }
        String str = String.format("https://yz4.chaoxing.com/circlemarket/relative?resourceId=%s&cataid=%s", key, resource.getCataid());
        Intent intent = new Intent(getContext(), (Class<?>) WebAppCommonViewer.class);
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUseClientTool(2);
        webViewerParams.setUrl(str);
        if (!C26117w.m106865q(channel)) {
            webViewerParams.setTitle(channel);
        }
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* renamed from: da */
    public final void m26572da() {
        if (m26542ea()) {
            this.f22753i.setVisibility(0);
        } else {
            this.f22753i.setVisibility(8);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f22757m = arguments.getInt("mNextPage");
            this.f22758n = arguments.getString("courseId");
            this.f22765u = arguments.getString("searchKey");
            this.f22764t = arguments.getString("rootId");
            this.f22759o = arguments.getString("clazzId");
            this.f22760p = arguments.getString("personId");
            this.f22761q = arguments.getInt("clazzState");
            this.f22762r = arguments.getString("microTopicId");
            this.f22763s = arguments.getString("belongschoolid");
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.student_course_data_resource_fragment, container, false);
        m26536Q9(viewInflate);
        m26533M9();
        m26561J9();
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }
}
