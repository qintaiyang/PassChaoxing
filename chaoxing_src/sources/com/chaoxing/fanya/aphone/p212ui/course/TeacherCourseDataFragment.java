package com.chaoxing.fanya.aphone.p212ui.course;

import ae.C0133a;
import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.graphics.Paint;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import ax.C2815a;
import com.alibaba.android.arouter.launcher.C3731a;
import com.alibaba.android.arouter.utils.C3734b;
import com.android.common.utils.CommonUtils;
import com.android.common.utils.StringUtils;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.fanya.aphone.C6930c;
import com.chaoxing.fanya.aphone.p212ui.course.C7318b;
import com.chaoxing.fanya.aphone.p212ui.course.CourseResourceDataAdapter;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.fanya.model.CourseResourceDataListResponse;
import com.chaoxing.lib_calculator.C7649b;
import com.chaoxing.libhtmleditor.C7662R;
import com.chaoxing.library.app.InterfaceC8100a;
import com.chaoxing.library.app.InterfaceC8101b;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.AppInfo;
import com.chaoxing.mobile.app.LoadMoreFooter;
import com.chaoxing.mobile.clouddisk.C10355f0;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.clouddisk.bean.CloudParams;
import com.chaoxing.mobile.course.p225ui.TeacherDataFolderActivity2;
import com.chaoxing.mobile.course.p225ui.TeacherResourceBatchEditActivity;
import com.chaoxing.mobile.course.viewmodel.TeacherResourcesViewModel;
import com.chaoxing.mobile.fanya.C12265d;
import com.chaoxing.mobile.fanya.CourseAuthority;
import com.chaoxing.mobile.fanya.model.CourseBaseResponse;
import com.chaoxing.mobile.fanya.p229ui.ClassPPTActivity;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.forward.SourceData;
import com.chaoxing.mobile.forward.ViewOnClickListenerC13453q;
import com.chaoxing.mobile.group.TopicImage;
import com.chaoxing.mobile.group.p230ui.TopicImageViewerActivity;
import com.chaoxing.mobile.resource.C21081a0;
import com.chaoxing.mobile.resource.C21234p;
import com.chaoxing.mobile.resource.FolderInfo;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.ResourceClassBridge;
import com.chaoxing.mobile.resource.YunPan;
import com.chaoxing.mobile.rss.RssChannelInfo;
import com.chaoxing.mobile.statistic.YunPanAnalysis;
import com.chaoxing.mobile.study.course.AbstractC22114a;
import com.chaoxing.mobile.study.course.InterfaceC22118e;
import com.chaoxing.mobile.util.C22766f;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.jsprotocal.web.C23252g;
import com.chaoxing.mobile.webapp.p260ui.WebAppCommonViewer;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.mobile.widget.StiffSearchBar;
import com.chaoxing.reminder.C23932R;
import com.chaoxing.router.clouddisk.services.ICloudDiskService;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.screencast.ClassCastScreenManager;
import com.fanzhou.C25727R;
import com.fanzhou.common.ImageObject;
import com.fanzhou.common.PreviewConfig;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26117w;
import com.fanzhou.widget.C26167c;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import de.C32518b;
import de.C32535s;
import e20.InterfaceC32703g;
import ge.AbstractC33340c;
import ge.C33346i;
import i20.InterfaceC33815h;
import ie.C33967m;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;
import jm.C35163c;
import m30.C37624f;
import m30.C37625g;
import m30.C37627i;
import m30.InterfaceC37621c;
import m30.InterfaceC37623e;
import m30.InterfaceC37626h;
import okhttp3.ResponseBody;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p1063wv.C41243d;
import p746lm.C37477c;
import p746lm.InterfaceC37478d;
import p899qv.C39327a;
import p921rh.C39569b;
import p961t9.C40262a;
import p963tb.C40267b;
import p983ub.C40492a;
import retrofit2.C39533e0;
import retrofit2.InterfaceC39530d;
import retrofit2.InterfaceC39534f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class TeacherCourseDataFragment extends BaseFragment implements C7318b.g {

    /* renamed from: b1 */
    public static final String f23047b1 = "sp_course_resource_";

    /* renamed from: c1 */
    public static final String f23048c1 = "show_resource_tip";

    /* renamed from: d1 */
    public static final int f23049d1 = 36864;

    /* renamed from: e1 */
    public static final int f23050e1 = 36865;

    /* renamed from: f1 */
    public static final int f23051f1 = 36866;

    /* renamed from: g1 */
    public static final int f23052g1 = 0;

    /* renamed from: h1 */
    public static final int f23053h1 = 1;

    /* renamed from: i1 */
    public static final String f23054i1 = "TeacherCourseDataFragment";

    /* renamed from: j1 */
    public static final String f23055j1 = "com.chaoxing.teachercourse.resource.change";

    /* renamed from: k1 */
    public static final int f23056k1 = 100;

    /* renamed from: l1 */
    public static final int f23057l1 = 2;

    /* renamed from: m1 */
    public static final int f23058m1 = 3;

    /* renamed from: n1 */
    public static final int f23059n1 = 5;

    /* renamed from: o1 */
    public static final int f23060o1 = 6;

    /* renamed from: p1 */
    public static final int f23061p1 = 7;

    /* renamed from: A */
    public String f23062A;

    /* renamed from: B */
    public String f23063B;

    /* renamed from: C */
    public String f23064C;

    /* renamed from: D */
    public boolean f23066D;

    /* renamed from: E */
    public boolean f23067E;

    /* renamed from: F */
    public String f23068F;

    /* renamed from: H */
    public boolean f23070H;

    /* renamed from: I */
    public int f23071I;

    /* renamed from: J */
    public C7318b f23072J;

    /* renamed from: K */
    public boolean f23073K;

    /* renamed from: L */
    public boolean f23074L;

    /* renamed from: P */
    public boolean f23078P;

    /* renamed from: Q */
    public int f23080Q;

    /* renamed from: R */
    public int f23081R;

    /* renamed from: S */
    public boolean f23082S;

    /* renamed from: T */
    public String f23083T;

    /* renamed from: U */
    public String f23084U;

    /* renamed from: V */
    public String f23085V;

    /* renamed from: W */
    public CourseAuthority f23087W;

    /* renamed from: X */
    public TeacherResourcesViewModel f23089X;

    /* renamed from: Y */
    public Resource f23091Y;

    /* renamed from: a1 */
    public InterfaceC7280h0 f23096a1;

    /* renamed from: e */
    public SwipeRecyclerView f23099e;

    /* renamed from: f */
    public CourseResourceDataAdapter f23100f;

    /* renamed from: g */
    public SmartRefreshLayout f23101g;

    /* renamed from: h */
    public LoadMoreFooter f23102h;

    /* renamed from: i */
    public StiffSearchBar f23103i;

    /* renamed from: j */
    public CToolbar f23104j;

    /* renamed from: k */
    public ViewOnClickListenerC13453q f23105k;

    /* renamed from: l */
    public View f23106l;

    /* renamed from: m */
    public Activity f23107m;

    /* renamed from: n */
    public View f23108n;

    /* renamed from: o */
    public View f23109o;

    /* renamed from: p */
    public TextView f23110p;

    /* renamed from: q */
    public ImageView f23111q;

    /* renamed from: u */
    public CourseArgs f23115u;

    /* renamed from: w */
    public String f23117w;

    /* renamed from: y */
    public String f23119y;

    /* renamed from: z */
    public String f23120z;

    /* renamed from: r */
    public List<Resource> f23112r = new ArrayList();

    /* renamed from: s */
    public List<Resource> f23113s = new ArrayList();

    /* renamed from: t */
    public C21234p f23114t = new C21234p();

    /* renamed from: v */
    public boolean f23116v = false;

    /* renamed from: x */
    public int f23118x = 1;

    /* renamed from: G */
    public boolean f23069G = true;

    /* renamed from: M */
    public List<Resource> f23075M = new ArrayList();

    /* renamed from: N */
    public int f23076N = 0;

    /* renamed from: O */
    public int f23077O = 0;

    /* renamed from: Z */
    public Observer<CourseAuthority> f23093Z = new C7294v();

    /* renamed from: a0 */
    public CourseResourceDataAdapter.InterfaceC7095f f23095a0 = new C7272d0();

    /* renamed from: b0 */
    public InterfaceC37621c f23097b0 = new C7274e0();

    /* renamed from: c0 */
    public InterfaceC37626h f23098c0 = new C7277g();

    /* renamed from: C0 */
    public Paint f23065C0 = new Paint();

    /* renamed from: P0 */
    public InterfaceC37623e f23079P0 = new C7279h();

    /* renamed from: V0 */
    public SwipeRecyclerView.InterfaceC32249g f23086V0 = new C7292t();

    /* renamed from: W0 */
    public CToolbar.InterfaceC8173c f23088W0 = new C7293u();

    /* renamed from: X0 */
    public View.OnClickListener f23090X0 = new ViewOnClickListenerC7295w();

    /* renamed from: Y0 */
    public BroadcastReceiver f23092Y0 = new C7296x();

    /* renamed from: Z0 */
    public InterfaceC8101b f23094Z0 = new C7297y();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.TeacherCourseDataFragment$a */
    public class C7265a extends AbstractC33340c<Result> {
        public C7265a() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Result mo879a(ResponseBody responseBody) throws IOException {
            Result result = new Result();
            result.setRawData(responseBody.string());
            TeacherCourseDataFragment teacherCourseDataFragment = TeacherCourseDataFragment.this;
            teacherCourseDataFragment.m27030Xa(teacherCourseDataFragment.getContext(), result);
            return result;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.TeacherCourseDataFragment$a0 */
    public class ViewOnClickListenerC7266a0 implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TextView f23122a;

        public ViewOnClickListenerC7266a0(final TextView val$tvAdd) {
            this.f23122a = val$tvAdd;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            TeacherCourseDataFragment.this.m27045nb(this.f23122a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.TeacherCourseDataFragment$b */
    public class C7267b implements Observer<C32518b<CourseResourceDataListResponse>> {
        public C7267b() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CourseResourceDataListResponse> apiResponse) {
            if (apiResponse.m132375f()) {
                return;
            }
            if (apiResponse.m132376g()) {
                TeacherCourseDataFragment.this.m26943Ea(apiResponse.f125855c);
            } else {
                apiResponse.m132373d();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.TeacherCourseDataFragment$b0 */
    public class C7268b0 extends RecyclerView.OnScrollListener {
        public C7268b0() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
            super.onScrollStateChanged(recyclerView, newState);
            TeacherCourseDataFragment.this.m26956Na();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.TeacherCourseDataFragment$c */
    public class C7269c extends AbstractC22114a<CourseResourceDataListResponse> {
        public C7269c(Fragment fragment, InterfaceC22118e callback) {
            super(fragment, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public CourseResourceDataListResponse mo25639c(String json) throws IOException {
            return (CourseResourceDataListResponse) C41243d.m166798a().m107935r(json, CourseResourceDataListResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.TeacherCourseDataFragment$c0 */
    public class C7270c0 implements InterfaceC33815h {
        public C7270c0() {
        }

        @Override // i20.InterfaceC33815h
        /* renamed from: Q7 */
        public void mo26508Q7(@NonNull InterfaceC32703g refreshLayout) {
            TeacherCourseDataFragment.this.m27027Qa();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.TeacherCourseDataFragment$d */
    public class C7271d implements Observer<C32518b<CourseResourceDataListResponse>> {
        public C7271d() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CourseResourceDataListResponse> apiResponse) {
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    TeacherCourseDataFragment.this.f23101g.mo121849V();
                    TeacherCourseDataFragment.this.m26943Ea(apiResponse.f125855c);
                } else if (apiResponse.m132373d()) {
                    TeacherCourseDataFragment.this.f23101g.mo121849V();
                    TeacherCourseDataFragment.this.f23066D = false;
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.TeacherCourseDataFragment$d0 */
    public class C7272d0 implements CourseResourceDataAdapter.InterfaceC7095f {
        public C7272d0() {
        }

        @Override // com.chaoxing.fanya.aphone.p212ui.course.CourseResourceDataAdapter.InterfaceC7095f
        /* renamed from: a */
        public boolean mo26249a(Resource resource) {
            return TeacherCourseDataFragment.this.m27021Ha(resource);
        }

        @Override // com.chaoxing.fanya.aphone.p212ui.course.CourseResourceDataAdapter.InterfaceC7095f
        /* renamed from: b */
        public void mo26250b(Resource resource) {
            TeacherCourseDataFragment.this.m26968Va(resource);
        }

        @Override // com.chaoxing.fanya.aphone.p212ui.course.CourseResourceDataAdapter.InterfaceC7095f
        /* renamed from: c */
        public void mo26251c(boolean isChecked, Resource resource) {
            if (isChecked) {
                TeacherCourseDataFragment.this.f23075M.add(resource);
            } else {
                TeacherCourseDataFragment.this.m27031bb(resource);
            }
            C6930c.m25615j(isChecked, resource);
            TeacherCourseDataFragment.this.m27005sb();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.TeacherCourseDataFragment$e */
    public class C7273e implements InterfaceC22118e {
        public C7273e() {
        }

        @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
        /* renamed from: a */
        public void mo25642a() {
            TeacherCourseDataFragment.this.m27008ua();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.TeacherCourseDataFragment$e0 */
    public class C7274e0 implements InterfaceC37621c {
        public C7274e0() {
        }

        @Override // m30.InterfaceC37621c
        /* renamed from: a */
        public void mo20919a(View itemView, int position) {
            Resource resource = (Resource) TeacherCourseDataFragment.this.f23112r.get(position);
            if (C26117w.m106852d(resource.getCataid(), "100000017")) {
                if (TeacherCourseDataFragment.this.f23100f.getItemViewType(position) == CourseResourceDataAdapter.ViewType.TYPE_FOLDER.ordinal()) {
                    FolderInfo folderInfoM83141a = C21081a0.m83141a(resource);
                    if (folderInfoM83141a.getCfid() == -1000) {
                        TeacherCourseDataFragment.this.m26970Wa(resource);
                        return;
                    } else {
                        TeacherCourseDataFragment teacherCourseDataFragment = TeacherCourseDataFragment.this;
                        teacherCourseDataFragment.m26963Sa(teacherCourseDataFragment.f23119y, String.valueOf(folderInfoM83141a.getCfid()), folderInfoM83141a.getFolderName());
                        return;
                    }
                }
                return;
            }
            if (TeacherCourseDataFragment.this.f23100f.getItemViewType(position) == CourseResourceDataAdapter.ViewType.TYPE_RESOURCE.ordinal()) {
                if (TeacherCourseDataFragment.this.m27023Ia()) {
                    if (TeacherCourseDataFragment.this.f23077O == 36865) {
                        ((CheckBox) itemView.findViewById(C8207R.id.cb_selector)).setChecked(!r6.isChecked());
                        return;
                    } else if (!C26117w.m106852d("100000019", resource.getCataid())) {
                        TeacherCourseDataFragment.this.f23114t.m83857i(TeacherCourseDataFragment.this.getContext(), TeacherCourseDataFragment.this, resource);
                        return;
                    } else {
                        TeacherCourseDataFragment.this.m27028Ra(resource, (YunPan) resource.getContents(), 1);
                        return;
                    }
                }
                TeacherCourseDataFragment.this.m26958Oa(resource);
                if (!C26117w.m106852d("100000019", resource.getCataid())) {
                    TeacherCourseDataFragment.this.f23114t.m83857i(TeacherCourseDataFragment.this.getContext(), TeacherCourseDataFragment.this, resource);
                    return;
                }
                YunPan yunPan = (YunPan) resource.getContents();
                if (yunPan.getIsMirror() == 1) {
                    yunPan.setIsMirror(TeacherCourseDataFragment.this.f23081R);
                    yunPan.setFid(TeacherCourseDataFragment.this.f23084U);
                }
                if (ClassCastScreenManager.m101093h().m101129m() != 1) {
                    TeacherCourseDataFragment.this.m27028Ra(resource, yunPan, 0);
                } else if (C10355f0.m39481g0(yunPan)) {
                    TeacherCourseDataFragment.this.m27047qa(yunPan);
                } else {
                    TeacherCourseDataFragment.this.m27028Ra(resource, yunPan, 0);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.TeacherCourseDataFragment$f */
    public class C7275f extends AbstractC22114a<CourseResourceDataListResponse> {
        public C7275f(Fragment fragment, InterfaceC22118e callback) {
            super(fragment, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public CourseResourceDataListResponse mo25639c(String json) throws IOException {
            return (CourseResourceDataListResponse) C41243d.m166798a().m107935r(json, CourseResourceDataListResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.TeacherCourseDataFragment$f0 */
    public class C7276f0 implements InterfaceC39534f<String> {
        public C7276f0() {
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
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.TeacherCourseDataFragment$g */
    public class C7277g implements InterfaceC37626h {
        public C7277g() {
        }

        @Override // m30.InterfaceC37626h
        /* renamed from: a */
        public void mo23860a(C37624f swipeLeftMenu, C37624f swipeRightMenu, int position) {
            if (TeacherCourseDataFragment.this.m27023Ia()) {
                return;
            }
            int itemViewType = TeacherCourseDataFragment.this.f23100f.getItemViewType(position);
            if (TeacherCourseDataFragment.this.m27020Ga()) {
                return;
            }
            if (itemViewType == 0 && TeacherCourseDataFragment.this.f23091Y != null && Objects.equals(TeacherCourseDataFragment.this.f23100f.m26231s(position).getDataId(), TeacherCourseDataFragment.this.f23091Y.getDataId())) {
                return;
            }
            if (itemViewType != 0 && TeacherCourseDataFragment.this.f23087W != null && TeacherCourseDataFragment.this.f23087W.getDownloadCoursedata() == 1) {
                TeacherCourseDataFragment teacherCourseDataFragment = TeacherCourseDataFragment.this;
                swipeRightMenu.m154641a(teacherCourseDataFragment.m27010va(teacherCourseDataFragment.getString(C8207R.string.forward_shard), TeacherCourseDataFragment.this.getResources().getColor(C8207R.color.common_stick)));
            }
            if (TeacherCourseDataFragment.this.f23087W == null || TeacherCourseDataFragment.this.f23087W.getEditCoursedata() != 1) {
                return;
            }
            TeacherCourseDataFragment teacherCourseDataFragment2 = TeacherCourseDataFragment.this;
            swipeRightMenu.m154641a(teacherCourseDataFragment2.m27010va(teacherCourseDataFragment2.getString(C8207R.string.common_move), TeacherCourseDataFragment.this.getResources().getColor(C8207R.color.common_move)));
            if (itemViewType == 0) {
                TeacherCourseDataFragment teacherCourseDataFragment3 = TeacherCourseDataFragment.this;
                swipeRightMenu.m154641a(teacherCourseDataFragment3.m27010va(teacherCourseDataFragment3.getString(C8207R.string.common_modify), TeacherCourseDataFragment.this.getResources().getColor(C8207R.color.common_edit)));
            } else {
                TeacherCourseDataFragment teacherCourseDataFragment4 = TeacherCourseDataFragment.this;
                swipeRightMenu.m154641a(teacherCourseDataFragment4.m27010va(teacherCourseDataFragment4.getString(C8207R.string.common_rename), TeacherCourseDataFragment.this.getResources().getColor(C8207R.color.common_edit)));
            }
            TeacherCourseDataFragment teacherCourseDataFragment5 = TeacherCourseDataFragment.this;
            swipeRightMenu.m154641a(teacherCourseDataFragment5.m27010va(teacherCourseDataFragment5.getString(C25727R.string.common_delete), TeacherCourseDataFragment.this.getResources().getColor(C8207R.color.common_delete)));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.TeacherCourseDataFragment$g0 */
    public class C7278g0 implements Observer<C32518b<Result>> {
        public C7278g0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> apiResponse) {
            if (apiResponse.m132375f()) {
                return;
            }
            if (apiResponse.m132376g()) {
                TeacherCourseDataFragment.this.m27018Ca(apiResponse.f125855c);
            } else {
                apiResponse.m132373d();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.TeacherCourseDataFragment$h */
    public class C7279h implements InterfaceC37623e {
        public C7279h() {
        }

        @Override // m30.InterfaceC37623e
        /* renamed from: a7 */
        public void mo23861a7(C37625g menuBridge, int position) {
            long jM26229q;
            String strM26230r;
            if (!CommonUtils.isFastClick()) {
                int iM154651c = menuBridge.m154651c();
                Resource resource = (Resource) TeacherCourseDataFragment.this.f23112r.get(position);
                String dataId = resource.getDataId();
                String strM26228p = TeacherCourseDataFragment.this.f23100f.m26228p(position);
                boolean zM26232t = TeacherCourseDataFragment.this.f23100f.m26232t(position);
                long cfid = resource.getCfid();
                if (zM26232t) {
                    strM26230r = TeacherCourseDataFragment.this.f23100f.m26230r(position);
                    jM26229q = TeacherCourseDataFragment.this.f23100f.m26229q(position);
                } else {
                    jM26229q = 0;
                    strM26230r = "";
                }
                menuBridge.m154649a();
                if (resource.getCataid().equalsIgnoreCase("100000017")) {
                    if (iM154651c == 0) {
                        TeacherCourseDataFragment.this.m27025Ka(dataId, cfid, strM26228p, jM26229q);
                        return;
                    }
                    if (iM154651c == 1) {
                        TeacherCourseDataFragment.this.m27024Ja(strM26228p, dataId, strM26230r, zM26232t);
                        return;
                    } else {
                        if (iM154651c == 2) {
                            TeacherCourseDataFragment.this.f23071I = position;
                            TeacherCourseDataFragment.this.m27041kb(dataId);
                            return;
                        }
                        return;
                    }
                }
                String str = strM26230r;
                long j11 = jM26229q;
                if (TeacherCourseDataFragment.this.f23087W != null && TeacherCourseDataFragment.this.f23087W.getDownloadCoursedata() == 1) {
                    if (iM154651c == 0) {
                        TeacherCourseDataFragment.this.m27050ta(resource);
                        return;
                    }
                    if (iM154651c == 1) {
                        TeacherCourseDataFragment.this.m27025Ka(dataId, cfid, strM26228p, j11);
                        return;
                    }
                    if (iM154651c == 2) {
                        TeacherCourseDataFragment.this.f23071I = position;
                        TeacherCourseDataFragment.this.m27024Ja(strM26228p, dataId, str, zM26232t);
                        return;
                    } else {
                        if (iM154651c == 3) {
                            TeacherCourseDataFragment.this.f23071I = position;
                            TeacherCourseDataFragment.this.m27041kb(dataId);
                            return;
                        }
                        return;
                    }
                }
                if (iM154651c == 0) {
                    TeacherCourseDataFragment.this.m27025Ka(dataId, cfid, strM26228p, j11);
                    return;
                }
                if (iM154651c == 1) {
                    TeacherCourseDataFragment.this.f23071I = position;
                    TeacherCourseDataFragment.this.m27024Ja(strM26228p, dataId, str, zM26232t);
                } else if (iM154651c == 2) {
                    TeacherCourseDataFragment.this.f23071I = position;
                    TeacherCourseDataFragment.this.m27041kb(dataId);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.TeacherCourseDataFragment$h0 */
    public interface InterfaceC7280h0 {
        /* renamed from: a */
        void mo26331a(List<Resource> selectedList);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.TeacherCourseDataFragment$i */
    public class C7281i implements Observer<C32518b<CourseBaseResponse>> {
        public C7281i() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CourseBaseResponse> apiResponse) {
            if (apiResponse.m132375f()) {
                return;
            }
            if (apiResponse.m132376g()) {
                TeacherCourseDataFragment.this.m27019Da(apiResponse.f125855c);
            } else {
                apiResponse.m132373d();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.TeacherCourseDataFragment$j */
    public class C7282j extends AbstractC22114a<CourseBaseResponse> {
        public C7282j(Fragment fragment, InterfaceC22118e callback) {
            super(fragment, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public CourseBaseResponse mo25639c(String json) throws IOException {
            return (CourseBaseResponse) C41243d.m166798a().m107935r(json, CourseBaseResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.TeacherCourseDataFragment$k */
    public class C7283k implements Observer<DataModel<String>> {
        public C7283k() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(DataModel<String> dataModel) {
            if (dataModel == null || dataModel.getResult() != 1) {
                return;
            }
            TeacherCourseDataFragment teacherCourseDataFragment = TeacherCourseDataFragment.this;
            teacherCourseDataFragment.f23091Y = teacherCourseDataFragment.m27002ra();
            TeacherCourseDataFragment.this.f23091Y.setExtInfo(dataModel.getData());
            TeacherCourseDataFragment.this.m27042l9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.TeacherCourseDataFragment$l */
    public class DialogInterfaceOnClickListenerC7284l implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC7284l() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.TeacherCourseDataFragment$m */
    public class DialogInterfaceOnClickListenerC7285m implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ String f23141a;

        public DialogInterfaceOnClickListenerC7285m(final String val$dataId) {
            this.f23141a = val$dataId;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            TeacherCourseDataFragment.this.m27049sa(this.f23141a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.TeacherCourseDataFragment$n */
    public class C7286n implements ViewOnClickListenerC13453q.d {
        public C7286n() {
        }

        @Override // com.chaoxing.mobile.forward.ViewOnClickListenerC13453q.d
        /* renamed from: a */
        public void mo27064a(String item) {
            TeacherCourseDataFragment.this.f23072J.m27182l(item, TeacherCourseDataFragment.this.f23104j);
            if (TeacherCourseDataFragment.this.f23107m == null || TeacherCourseDataFragment.this.f23107m.isFinishing()) {
                return;
            }
            TeacherCourseDataFragment.this.f23105k.m51871c();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.TeacherCourseDataFragment$o */
    public class C7287o implements C26167c.e {

        /* renamed from: a */
        public final /* synthetic */ C26167c f23144a;

        /* renamed from: b */
        public final /* synthetic */ String f23145b;

        public C7287o(final C26167c val$pwMenu, final String val$menu3) {
            this.f23144a = val$pwMenu;
            this.f23145b = val$menu3;
        }

        @Override // com.fanzhou.widget.C26167c.e
        public void onClickItem(String item) throws Resources.NotFoundException {
            if (!CommonUtils.isFastClick()) {
                this.f23144a.m107252f();
                if (C26117w.m106852d(item, TeacherCourseDataFragment.this.getString(C8207R.string.menu_course_add_resource))) {
                    C35163c.m139582J();
                    TeacherCourseDataFragment.this.m27043lb();
                } else if (C26117w.m106852d(item, TeacherCourseDataFragment.this.getString(C8207R.string.menu_group_list_edit))) {
                    C35163c.m139583K();
                    TeacherCourseDataFragment.this.m27016Aa();
                } else if (C26117w.m106852d(item, this.f23145b)) {
                    C35163c.m139584L();
                    TeacherCourseDataFragment.this.m26999pa();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.TeacherCourseDataFragment$p */
    public class C7288p implements C26167c.e {

        /* renamed from: a */
        public final /* synthetic */ C26167c f23147a;

        public C7288p(final C26167c val$pwMenu) {
            this.f23147a = val$pwMenu;
        }

        @Override // com.fanzhou.widget.C26167c.e
        public void onClickItem(String item) throws Resources.NotFoundException {
            if (!CommonUtils.isFastClick()) {
                this.f23147a.m107252f();
                if (C26117w.m106852d(item, TeacherCourseDataFragment.this.getString(C8207R.string.menu_course_add_resource))) {
                    C35163c.m139582J();
                    TeacherCourseDataFragment.this.m27043lb();
                } else if (C26117w.m106852d(item, TeacherCourseDataFragment.this.getString(C8207R.string.menu_group_list_edit))) {
                    C35163c.m139583K();
                    TeacherCourseDataFragment.this.m27016Aa();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.TeacherCourseDataFragment$q */
    public class C7289q implements Observer<C32518b<CourseResourceDataListResponse>> {
        public C7289q() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CourseResourceDataListResponse> apiResponse) {
            if (apiResponse.m132375f()) {
                return;
            }
            if (apiResponse.m132376g()) {
                TeacherCourseDataFragment.this.m26943Ea(apiResponse.f125855c);
            } else {
                apiResponse.m132373d();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.TeacherCourseDataFragment$r */
    public class C7290r implements InterfaceC22118e {

        /* renamed from: a */
        public final /* synthetic */ String f23150a;

        /* renamed from: b */
        public final /* synthetic */ String f23151b;

        /* renamed from: c */
        public final /* synthetic */ String f23152c;

        public C7290r(final String val$courseId, final String val$searchKey, final String val$finalRootId) {
            this.f23150a = val$courseId;
            this.f23151b = val$searchKey;
            this.f23152c = val$finalRootId;
        }

        @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
        /* renamed from: a */
        public void mo25642a() {
            TeacherCourseDataFragment.this.m27032cb(this.f23150a, this.f23151b, this.f23152c);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.TeacherCourseDataFragment$s */
    public class C7291s extends AbstractC22114a<CourseResourceDataListResponse> {
        public C7291s(Fragment fragment, InterfaceC22118e callback) {
            super(fragment, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public CourseResourceDataListResponse mo25639c(String json) throws IOException {
            return (CourseResourceDataListResponse) C41243d.m166798a().m107935r(json, CourseResourceDataListResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.TeacherCourseDataFragment$t */
    public class C7292t implements SwipeRecyclerView.InterfaceC32249g {
        public C7292t() {
        }

        @Override // com.yanzhenjie.recyclerview.SwipeRecyclerView.InterfaceC32249g
        /* renamed from: b */
        public void mo26576b() {
            if (!TeacherCourseDataFragment.this.f23067E) {
                TeacherCourseDataFragment.this.m27008ua();
            } else {
                TeacherCourseDataFragment teacherCourseDataFragment = TeacherCourseDataFragment.this;
                teacherCourseDataFragment.m27032cb(teacherCourseDataFragment.f23119y, TeacherCourseDataFragment.this.f23064C, TeacherCourseDataFragment.this.f23062A);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.TeacherCourseDataFragment$u */
    public class C7293u implements CToolbar.InterfaceC8173c {
        public C7293u() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View view) {
            if (view == TeacherCourseDataFragment.this.f23104j.getLeftAction()) {
                TeacherCourseDataFragment.this.getActivity().onBackPressed();
            } else if (view == TeacherCourseDataFragment.this.f23104j.getRightAction()) {
                if (TeacherCourseDataFragment.this.m27034db()) {
                    TeacherCourseDataFragment.this.m27046pb();
                } else {
                    TeacherCourseDataFragment.this.m27044mb();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.TeacherCourseDataFragment$v */
    public class C7294v implements Observer<CourseAuthority> {
        public C7294v() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable CourseAuthority courseAuthority) {
            TeacherCourseDataFragment.this.f23087W = courseAuthority;
            TeacherCourseDataFragment.this.m26975Za();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.TeacherCourseDataFragment$w */
    public class ViewOnClickListenerC7295w implements View.OnClickListener {
        public ViewOnClickListenerC7295w() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) throws Resources.NotFoundException {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (v11.getId() == C8207R.id.noDataTv) {
                if (!TeacherCourseDataFragment.this.m27034db() && !TeacherCourseDataFragment.this.f23067E) {
                    TeacherCourseDataFragment.this.m27043lb();
                }
            } else if (v11 == TeacherCourseDataFragment.this.f23103i) {
                TeacherCourseDataFragment.this.m27017Ba();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.TeacherCourseDataFragment$x */
    public class C7296x extends BroadcastReceiver {
        public C7296x() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (!C26117w.m106867s(intent.getAction()) && intent.getAction().equalsIgnoreCase("com.chaoxing.teachercourse.resource.change")) {
                TeacherCourseDataFragment.this.m27027Qa();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.TeacherCourseDataFragment$y */
    public class C7297y implements InterfaceC8101b {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.fanya.aphone.ui.course.TeacherCourseDataFragment$y$a */
        public class a extends C2815a<ArrayList<Resource>> {
            public a() {
            }
        }

        public C7297y() {
        }

        @Override // com.chaoxing.library.app.InterfaceC8101b
        /* renamed from: J3 */
        public void mo27068J3(Activity activity, int what, Bundle message) {
            JSONObject jSONObject;
            String strOptString;
            List list;
            if (what != 14720 || message == null) {
                return;
            }
            try {
                String string = message.getString("value");
                if (C26117w.m106867s(string)) {
                    return;
                }
                try {
                    jSONObject = new JSONObject(string);
                    strOptString = jSONObject.optString("typeflag");
                } catch (Exception unused) {
                }
                if (!C26117w.m106865q(strOptString) && C26117w.m106852d(C23252g.f85764q, strOptString)) {
                    String strOptString2 = jSONObject.optString(C39569b.a.f143600m);
                    if (C26117w.m106867s(strOptString2) || (list = (List) C0133a.m638c(strOptString2, new a().m2969g())) == null || list.isEmpty()) {
                        return;
                    }
                    TeacherCourseDataFragment.this.f23072J.m27177F(C41243d.m166798a().m107913D(list));
                    return;
                }
                int i11 = 0;
                if (C26117w.m106865q(strOptString) || !C26117w.m106852d(C23252g.f85760m, strOptString)) {
                    if (C26117w.m106865q(strOptString) || !C26117w.m106852d(C23252g.f85759l, strOptString)) {
                        return;
                    }
                    try {
                        JSONObject jSONObject2 = new JSONObject(string);
                        ArrayList arrayList = new ArrayList();
                        JSONArray jSONArray = new JSONArray(jSONObject2.getString(C39569b.a.f143600m));
                        while (i11 < jSONArray.length()) {
                            CloudDiskFile1 cloudDiskFile1 = (CloudDiskFile1) C41243d.m166798a().m107935r(jSONArray.getJSONObject(i11).toString(), CloudDiskFile1.class);
                            cloudDiskFile1.setIsMirror(TeacherCourseDataFragment.this.f23081R);
                            cloudDiskFile1.setFid(TeacherCourseDataFragment.this.f23084U);
                            arrayList.add(C10355f0.m39500q(cloudDiskFile1, AccountManager.m97946E().m97969F()));
                            i11++;
                        }
                        String strM107913D = C41243d.m166798a().m107913D(arrayList);
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("selectInfo", strM107913D);
                        TeacherCourseDataFragment.this.f23072J.m27192w(jSONObject3.toString());
                        return;
                    } catch (Exception e11) {
                        C6335d.m22919d().mo22908e(TeacherCourseDataFragment.f23054i1, (String) null, e11);
                        return;
                    }
                }
                try {
                    JSONObject jSONObject4 = new JSONObject(string);
                    ArrayList arrayList2 = new ArrayList();
                    JSONArray jSONArray2 = new JSONArray(jSONObject4.getString(C39569b.a.f143600m));
                    while (i11 < jSONArray2.length()) {
                        JSONObject jSONObject5 = jSONArray2.getJSONObject(i11);
                        CloudDiskFile1 cloudDiskFile12 = new CloudDiskFile1();
                        cloudDiskFile12.setName(jSONObject5.getString("dataName"));
                        cloudDiskFile12.setIsfile(true);
                        cloudDiskFile12.setObjectId(jSONObject5.getString("objectid"));
                        cloudDiskFile12.setSize(jSONObject5.getString("dataSize"));
                        cloudDiskFile12.setSuffix(jSONObject5.getString("dataType"));
                        cloudDiskFile12.setIsMirror(TeacherCourseDataFragment.this.f23081R);
                        cloudDiskFile12.setFid(TeacherCourseDataFragment.this.f23084U);
                        arrayList2.add(C10355f0.m39500q(cloudDiskFile12, AccountManager.m97946E().m97969F()));
                        i11++;
                    }
                    TeacherCourseDataFragment.this.f23072J.m27177F(C41243d.m166798a().m107913D(arrayList2));
                } catch (JSONException e12) {
                    C6335d.m22919d().mo22908e(TeacherCourseDataFragment.f23054i1, (String) null, e12);
                }
            } catch (Exception e13) {
                e13.printStackTrace();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.TeacherCourseDataFragment$z */
    public class ViewOnClickListenerC7298z implements View.OnClickListener {
        public ViewOnClickListenerC7298z() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C33967m.m137211r(TeacherCourseDataFragment.this.getContext(), "sp_course_resource_", TeacherCourseDataFragment.this.m27014ya(), true);
            TeacherCourseDataFragment.this.f23108n.setVisibility(8);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ea */
    public void m26943Ea(CourseResourceDataListResponse result) {
        if (this.f23118x == 1) {
            this.f23112r.clear();
        }
        if (result.getResult() == 1) {
            List<Resource> data = result.getData();
            this.f23113s = data;
            if (!C22766f.m91330a(data)) {
                this.f23112r.addAll(this.f23113s);
                this.f23100f.notifyDataSetChanged();
            }
            this.f23066D = false;
            if (result.getLoadMore() == 0) {
                this.f23099e.m131417o(false, false);
                this.f23102h.mo31685g(false, false);
            } else {
                this.f23118x++;
                this.f23099e.m131417o(false, true);
                this.f23102h.mo31685g(false, true);
            }
            m27042l9();
            m27026Pa(this.f23077O);
        }
    }

    /* renamed from: Fa */
    private void m26945Fa(View view) {
        C7318b c7318b = new C7318b(this, this.f23119y, this.f23063B, this.f23062A, this.f23083T, this.f23081R, this.f23084U, this.f23116v, this.f23117w);
        this.f23072J = c7318b;
        c7318b.m27176E(this);
        CToolbar cToolbar = (CToolbar) view.findViewById(C8207R.id.titleBar);
        this.f23104j = cToolbar;
        cToolbar.setOnActionClickListener(this.f23088W0);
        this.f23110p = (TextView) view.findViewById(C8207R.id.noDataTv);
        this.f23111q = (ImageView) view.findViewById(C8207R.id.ivEmpty);
        if (C26117w.m106867s(this.f23068F)) {
            this.f23104j.getTitleView().setText(C8207R.string.course_teacher_resource);
        } else {
            this.f23104j.getTitleView().setText(this.f23068F);
        }
        this.f23104j.getRightAction().setVisibility(0);
        this.f23110p.setOnClickListener(this.f23090X0);
        this.f23108n = view.findViewById(C8207R.id.tipsView);
        this.f23109o = view.findViewById(C8207R.id.icon_close);
        this.f23108n.setVisibility(8);
        this.f23099e = (SwipeRecyclerView) view.findViewById(C8207R.id.resourceList);
        this.f23101g = (SmartRefreshLayout) view.findViewById(C8207R.id.refresh_layout);
        this.f23099e.setLayoutManager(new LinearLayoutManager(getActivity()));
        if (this.f23116v) {
            View viewInflate = LayoutInflater.from(getContext()).inflate(C8207R.layout.view_stiff_search_bar_knowledge_graph, (ViewGroup) null, false);
            this.f23103i = (StiffSearchBar) viewInflate.findViewById(C8207R.id.view_search_bar);
            TextView textView = (TextView) viewInflate.findViewById(C8207R.id.tv_add);
            textView.setOnClickListener(new ViewOnClickListenerC7266a0(textView));
            this.f23099e.m131410c(viewInflate);
        } else {
            StiffSearchBar stiffSearchBar = new StiffSearchBar(getActivity());
            this.f23103i = stiffSearchBar;
            this.f23099e.m131410c(stiffSearchBar);
        }
        this.f23103i.setOnClickListener(this.f23090X0);
        m27036fb();
        m27048qb();
        m26994na();
        this.f23099e.setSwipeMenuCreator(this.f23098c0);
        this.f23099e.setOnItemMenuClickListener(this.f23079P0);
        this.f23099e.setOnItemClickListener(this.f23097b0);
        CourseResourceDataAdapter courseResourceDataAdapter = new CourseResourceDataAdapter(getActivity(), this.f23112r);
        this.f23100f = courseResourceDataAdapter;
        courseResourceDataAdapter.m26225N(true);
        m27026Pa(this.f23077O);
        this.f23099e.setAdapter(this.f23100f);
        this.f23100f.m26214C(this.f23095a0);
        this.f23099e.addOnScrollListener(new C7268b0());
        SwipeRecyclerView.InterfaceC32249g interfaceC32249g = this.f23086V0;
        if (interfaceC32249g != null) {
            interfaceC32249g.mo26576b();
        }
        this.f23101g.mo121848U(new C7270c0());
    }

    /* renamed from: La */
    public static TeacherCourseDataFragment m26952La(CourseArgs courseArgs) {
        TeacherCourseDataFragment teacherCourseDataFragment = new TeacherCourseDataFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable("courseArgs", courseArgs);
        teacherCourseDataFragment.setArguments(bundle);
        return teacherCourseDataFragment;
    }

    /* renamed from: Ma */
    public static TeacherCourseDataFragment m26954Ma(CourseArgs courseArgs, boolean isFromKnowledgeGraph, String microTopicId) {
        TeacherCourseDataFragment teacherCourseDataFragment = new TeacherCourseDataFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable("courseArgs", courseArgs);
        bundle.putBoolean("isFromKnowledgeGraph", isFromKnowledgeGraph);
        bundle.putString("microTopicId", microTopicId);
        teacherCourseDataFragment.setArguments(bundle);
        return teacherCourseDataFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Na */
    public void m26956Na() {
        if (this.f23102h.m31680b()) {
            return;
        }
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) this.f23099e.getLayoutManager();
        int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
        int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
        if (((this.f23099e.getAdapter().getItemCount() - this.f23099e.getHeaderCount()) - this.f23099e.getFooterCount()) - 1 <= iFindLastVisibleItemPosition - iFindFirstVisibleItemPosition || iFindLastVisibleItemPosition <= 1) {
            this.f23102h.m31681c();
        } else {
            this.f23102h.m31683e();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Oa */
    public void m26958Oa(Resource resource) {
        HashMap<String, Object> map = new HashMap<>();
        map.put("dataId", resource.getDataId());
        map.put("courseId", this.f23119y);
        map.put("cpi", this.f23120z);
        map.put("ut", "t");
        ((InterfaceC37478d) C32535s.m132431c(C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154145g1(map).mo160392i(new C7276f0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Sa */
    public void m26963Sa(String courseId, String rootId, String title) {
        Intent intent = new Intent(getActivity(), (Class<?>) FolderChildListActivity.class);
        CourseArgs courseArgs = new CourseArgs();
        courseArgs.setTitle(title);
        courseArgs.setCourseId(courseId);
        courseArgs.setCourseAuthority(this.f23087W);
        courseArgs.setPersonId(this.f23120z);
        courseArgs.setCourseName(this.f23063B);
        courseArgs.setRootId(rootId);
        courseArgs.setSearch(this.f23067E);
        if (this.f23067E) {
            courseArgs.setSearch(false);
            courseArgs.setShowToolBar(true);
            courseArgs.setShowSearchBar(true);
        } else {
            courseArgs.setShowToolBar(true);
            courseArgs.setShowSearchBar(this.f23074L);
        }
        courseArgs.setShowQuoteButton(this.f23078P);
        courseArgs.setMappingCourse(this.f23080Q);
        courseArgs.setUnitId(this.f23083T);
        courseArgs.setIsMirror(this.f23081R);
        courseArgs.setBusiness(this.f23082S);
        courseArgs.setTeacher(true);
        courseArgs.setJustShow(this.f23076N);
        courseArgs.setSelectMode(this.f23077O);
        intent.putExtra("courseArgs", courseArgs);
        if (m27034db()) {
            startActivityForResult(intent, f23051f1);
        } else {
            startActivity(intent);
        }
    }

    /* renamed from: Ua */
    private void m26966Ua(String url) {
        Intent intent = new Intent(getContext(), (Class<?>) WebAppViewerActivity.class);
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(url);
        webViewerParams.setUseClientTool(2);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Wa */
    public void m26970Wa(Resource resource) {
        Intent intent = new Intent(getContext(), (Class<?>) WebAppViewerActivity.class);
        WebViewerParams webViewerParams = new WebViewerParams();
        String strM154053s = C37477c.m154053s(this.f23119y, this.f23085V);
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

    /* renamed from: Ya */
    private void m26973Ya(YunPan yunPan) {
        ArrayList arrayList = new ArrayList();
        Iterator<Resource> it = this.f23112r.iterator();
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
                    imageObject.setFid(yunPan2.getFid());
                    imageObject.setIsMirror(yunPan2.getIsMirror());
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

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Za */
    public void m26975Za() {
        CourseAuthority courseAuthority;
        if (this.f23104j == null || (courseAuthority = this.f23087W) == null || courseAuthority.getEditCoursedata() == 1) {
            return;
        }
        this.f23104j.getRightAction().setVisibility(8);
    }

    /* renamed from: ab */
    private void m26977ab() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.chaoxing.teachercourse.resource.change");
        LocalBroadcastManager.getInstance(getContext()).registerReceiver(this.f23092Y0, intentFilter);
    }

    /* renamed from: na */
    private void m26994na() {
        LoadMoreFooter loadMoreFooter = new LoadMoreFooter(getContext());
        this.f23102h = loadMoreFooter;
        this.f23099e.m131409b(loadMoreFooter);
        this.f23099e.setLoadMoreView(this.f23102h);
        this.f23099e.setAutoLoadMore(true);
        this.f23102h.mo31679a(this.f23086V0);
        this.f23099e.setLoadMoreListener(this.f23086V0);
        this.f23102h.m31681c();
    }

    /* renamed from: oa */
    private void m26996oa() {
        this.f23089X.m46165f(this, this.f23085V, this.f23119y);
        this.f23089X.m46172m().observe(this, new C7283k());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: pa */
    public void m26999pa() {
        Intent intent = new Intent(getContext(), (Class<?>) TeacherDataFolderActivity2.class);
        intent.putExtra("courseId", this.f23119y);
        intent.putExtra("rootId", this.f23062A);
        intent.putExtra("isFolder", true);
        intent.putExtra("courseName", this.f23063B);
        intent.putExtra("unitId", this.f23083T);
        startActivityForResult(intent, 6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @NonNull
    /* renamed from: ra */
    public Resource m27002ra() {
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

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: sb */
    public void m27005sb() {
        this.f23104j.getRightAction().setVisibility(0);
        if (m27020Ga()) {
            this.f23104j.getRightAction().setVisibility(8);
        } else if (m27023Ia()) {
            if (m27034db()) {
                List<Resource> listM25611f = C6930c.m25611f();
                if (listM25611f == null || listM25611f.isEmpty()) {
                    this.f23104j.getRightAction().setVisibility(8);
                } else {
                    this.f23104j.getRightAction().setText("确定(" + listM25611f.size() + ")");
                    this.f23104j.getRightAction().setTextColor(getResources().getColor(C8207R.color.chaoxing_blue));
                }
                InterfaceC7280h0 interfaceC7280h0 = this.f23096a1;
                if (interfaceC7280h0 != null) {
                    interfaceC7280h0.mo26331a(this.f23075M);
                }
            } else {
                this.f23104j.getRightAction().setVisibility(8);
            }
        } else if (m27034db()) {
            List<Resource> listM25611f2 = C6930c.m25611f();
            if (listM25611f2 == null || listM25611f2.isEmpty()) {
                this.f23104j.getRightAction().setText(C7649b.f24733I);
                this.f23104j.getRightAction().setTextColor(getResources().getColor(C8207R.color.gray_999999));
            } else {
                this.f23104j.getRightAction().setText("确定(" + listM25611f2.size() + ")");
                this.f23104j.getRightAction().setTextColor(getResources().getColor(C8207R.color.chaoxing_blue));
            }
            InterfaceC7280h0 interfaceC7280h02 = this.f23096a1;
            if (interfaceC7280h02 != null) {
                interfaceC7280h02.mo26331a(this.f23075M);
            }
        } else if (m27020Ga()) {
            this.f23104j.getRightAction().setVisibility(8);
        } else {
            this.f23104j.getRightAction().setVisibility(0);
            this.f23104j.getRightAction().setCompoundDrawablesWithIntrinsicBounds(C25727R.drawable.icon_group_add, 0, 0, 0);
        }
        m26975Za();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ua */
    public void m27008ua() {
        String dataId;
        if (this.f23112r.isEmpty()) {
            dataId = "";
        } else {
            dataId = this.f23112r.get(r0.size() - 1).getDataId();
        }
        ((InterfaceC37478d) new C33346i().m135176k(new C7269c(this, new InterfaceC22118e() { // from class: com.chaoxing.fanya.aphone.ui.course.v
            @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
            /* renamed from: a */
            public final void mo25642a() {
                this.f23477a.m27008ua();
            }
        })).m135169d(C32535s.a.f125886a, C40267b.f146629s).m160426g(InterfaceC37478d.class)).m154099O1(m27023Ia() ? C40492a.m164737Z1(this.f23119y, this.f23062A, "", this.f23118x, 100) : this.f23116v ? C40492a.m164637B2(this.f23119y, this.f23062A, this.f23064C, this.f23118x, this.f23120z, this.f23083T, this.f23082S, dataId, this.f23117w) : C40492a.m164632A2(this.f23119y, this.f23062A, this.f23064C, this.f23118x, this.f23120z, this.f23083T, this.f23082S, dataId)).observe(getViewLifecycleOwner(), new C7267b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: va */
    public C37627i m27010va(String menu, int backgroundColor) {
        this.f23065C0.setTextSize(C6514d.m23595d(getContext(), 16.0f));
        return new C37627i(getContext()).m154664m(backgroundColor).m154670s(menu).m154672u(-1).m154674w(16).m154677z((int) (((int) this.f23065C0.measureText(menu)) + C6514d.m23592a(getContext(), 24.0f))).m154666o(-1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ya */
    public String m27014ya() {
        return f23048c1;
    }

    /* renamed from: Aa */
    public void m27016Aa() {
        Intent intent = new Intent(getActivity(), (Class<?>) TeacherResourceBatchEditActivity.class);
        intent.putExtra("courseId", this.f23119y);
        String string = C26117w.m106867s(this.f23062A) ? getContext().getResources().getString(C8207R.string.comment_root_folder) : this.f23068F;
        intent.putExtra("rootId", this.f23062A);
        intent.putExtra("personId", this.f23120z);
        intent.putExtra("currentFolderName", string);
        intent.putExtra("courseName", this.f23063B);
        intent.putExtra("isMirror", this.f23081R);
        intent.putExtra("isBusiness", this.f23082S);
        intent.putExtra("unitId", this.f23083T);
        intent.putExtra("isFromKnowledgeGraph", this.f23116v);
        intent.putExtra("microTopicId", this.f23117w);
        getActivity().startActivityForResult(intent, 5);
    }

    /* renamed from: Ba */
    public final void m27017Ba() {
        Intent intent = new Intent(getActivity(), (Class<?>) ResourceDataSearchActivity.class);
        CourseArgs courseArgs = new CourseArgs();
        courseArgs.setTitle(this.f23068F);
        courseArgs.setCourseId(this.f23119y);
        courseArgs.setPersonId(this.f23120z);
        courseArgs.setCourseName(this.f23063B);
        courseArgs.setRootId(this.f23062A);
        courseArgs.setSearch(true);
        courseArgs.setShowToolBar(this.f23073K);
        courseArgs.setShowSearchBar(false);
        courseArgs.setShowQuoteButton(this.f23078P);
        courseArgs.setMappingCourse(this.f23080Q);
        courseArgs.setUnitId(this.f23083T);
        courseArgs.setIsMirror(this.f23081R);
        courseArgs.setBusiness(this.f23082S);
        courseArgs.setTeacher(true);
        courseArgs.setJustShow(this.f23076N);
        courseArgs.setSelectMode(this.f23077O);
        intent.putExtra("courseArgs", courseArgs);
        startActivityForResult(intent, 7);
    }

    /* renamed from: Ga */
    public final boolean m27020Ga() {
        return this.f23080Q != 0;
    }

    /* renamed from: Ia */
    public boolean m27023Ia() {
        return this.f23076N == 1;
    }

    /* renamed from: Ja */
    public final void m27024Ja(String name, String dataId, String isOpen, boolean isFolder) {
        Intent intent = new Intent(getActivity(), (Class<?>) TeacherDataFolderActivity2.class);
        intent.putExtra("courseId", this.f23119y);
        intent.putExtra("dataId", dataId);
        intent.putExtra("name", name);
        intent.putExtra("isRename", true);
        intent.putExtra("isFolder", isFolder);
        if (isFolder) {
            intent.putExtra("isOpen", isOpen);
        }
        intent.putExtra("unitId", this.f23083T);
        startActivityForResult(intent, 2);
    }

    /* renamed from: Ka */
    public final void m27025Ka(String dataId, long parentFolderId, String parentFolderName, long folderId) {
        Intent intent = new Intent(getActivity(), (Class<?>) MoveCourseDataActivity.class);
        intent.putExtra("courseId", this.f23119y);
        intent.putExtra("dataId", dataId);
        intent.putExtra("folderId", folderId);
        String string = C26117w.m106867s(this.f23062A) ? getContext().getResources().getString(C8207R.string.comment_root_folder) : this.f23068F;
        intent.putExtra("parentFolderName", parentFolderName);
        intent.putExtra("currentFolderName", string);
        intent.putExtra("parentFolderId", parentFolderId);
        intent.putExtra("courseName", this.f23063B);
        intent.putExtra("rootId", "0");
        startActivityForResult(intent, 3);
    }

    /* renamed from: Qa */
    public void m27027Qa() {
        if (this.f23066D) {
            return;
        }
        this.f23066D = true;
        this.f23102h.m31681c();
        this.f23118x = 1;
        ((InterfaceC37478d) new C33346i().m135176k(new C7275f(this, new C7273e())).m135169d(C32535s.a.f125886a, C40267b.f146629s).m160426g(InterfaceC37478d.class)).m154099O1(this.f23116v ? C40492a.m164637B2(this.f23119y, this.f23062A, this.f23064C, 1, this.f23120z, this.f23083T, this.f23082S, "", this.f23117w) : C40492a.m164632A2(this.f23119y, this.f23062A, this.f23064C, 1, this.f23120z, this.f23083T, this.f23082S, "")).observe(this, new C7271d());
    }

    /* renamed from: Ta */
    public final void m27029Ta() {
        Intent intent = new Intent(getContext(), (Class<?>) ClassPPTActivity.class);
        Course course = new Course();
        course.f23564id = this.f23119y;
        C12265d.m47318b().m47322e("course", course);
        startActivity(intent);
    }

    /* renamed from: bb */
    public final void m27031bb(Resource item) {
        Iterator<Resource> it = this.f23075M.iterator();
        while (it.hasNext()) {
            Resource next = it.next();
            if (C26117w.m106852d(item.getKey(), next.getKey())) {
                it.remove();
                C6930c.m25615j(false, next);
                return;
            }
        }
    }

    /* renamed from: db */
    public boolean m27034db() {
        return this.f23077O == 36865;
    }

    /* renamed from: eb */
    public final void m27035eb() {
        Intent intent = new Intent();
        intent.setAction("com.chaoxing.teachercourse.resource.change");
        LocalBroadcastManager.getInstance(getActivity()).sendBroadcast(intent);
    }

    /* renamed from: fb */
    public final void m27036fb() {
        if (!this.f23074L) {
            this.f23103i.m93833a();
        } else if (this.f23067E && (getActivity() instanceof ResourceDataSearchActivity)) {
            this.f23103i.m93833a();
        } else {
            this.f23103i.m93836d();
        }
    }

    /* renamed from: gb */
    public void m27037gb(int from) {
        this.f23076N = from;
    }

    /* renamed from: hb */
    public void m27038hb(InterfaceC7280h0 onSelectedChangedListener) {
        this.f23096a1 = onSelectedChangedListener;
    }

    /* renamed from: ib */
    public void m27039ib(boolean search) {
        this.f23067E = search;
    }

    /* renamed from: jb */
    public void m27040jb(int mode) {
        this.f23077O = mode;
    }

    /* renamed from: kb */
    public void m27041kb(final String dataId) {
        CustomerDialog customerDialog = new CustomerDialog(getActivity());
        customerDialog.m24879v(getString(C8207R.string.delete_course_resource));
        customerDialog.m24864I(getResources().getString(C8207R.string.cancel), new DialogInterfaceOnClickListenerC7284l());
        customerDialog.m24869N(getResources().getString(C25727R.string.common_delete), new DialogInterfaceOnClickListenerC7285m(dataId));
        customerDialog.show();
    }

    /* renamed from: mb */
    public final void m27044mb() {
        C26167c c26167c = new C26167c();
        String string = getString(C8207R.string.menu_course_add_resource);
        String string2 = getString(C8207R.string.menu_group_list_edit);
        String string3 = getString(C8207R.string.public_new_folder);
        ArrayList arrayList = new ArrayList();
        arrayList.add(string);
        arrayList.add(string2);
        arrayList.add(string3);
        c26167c.m107249c(getActivity(), arrayList);
        c26167c.m107256j(new C7287o(c26167c, string3));
        if (arrayList.isEmpty()) {
            return;
        }
        c26167c.m107257k(this.f23104j.getRightAction(), 53);
    }

    /* renamed from: nb */
    public final void m27045nb(View view) {
        C26167c c26167c = new C26167c();
        String string = getString(C8207R.string.menu_course_add_resource);
        String string2 = getString(C8207R.string.menu_group_list_edit);
        ArrayList arrayList = new ArrayList();
        arrayList.add(string);
        arrayList.add(string2);
        c26167c.m107249c(getActivity(), arrayList);
        c26167c.m107256j(new C7288p(c26167c));
        if (arrayList.isEmpty()) {
            return;
        }
        c26167c.m107259m(view, 0, 0, 0);
    }

    /* renamed from: qb */
    public void m27048qb() {
        if (!this.f23073K || this.f23116v) {
            this.f23104j.setVisibility(8);
            return;
        }
        if (this.f23067E && (this.f23107m instanceof ResourceDataSearchActivity)) {
            this.f23104j.setVisibility(8);
        } else {
            this.f23104j.setVisibility(0);
            if (m27023Ia()) {
                m27005sb();
            } else if (m27034db()) {
                List<Resource> listM25611f = C6930c.m25611f();
                if (listM25611f == null || listM25611f.isEmpty()) {
                    this.f23104j.getRightAction().setText(C7649b.f24733I);
                    this.f23104j.getRightAction().setTextColor(getResources().getColor(C8207R.color.gray_999999));
                } else {
                    this.f23104j.getRightAction().setText("确定(" + listM25611f.size() + ")");
                    this.f23104j.getRightAction().setTextColor(getResources().getColor(C8207R.color.chaoxing_blue));
                }
            } else if (m27020Ga()) {
                this.f23104j.getRightAction().setVisibility(8);
            } else {
                this.f23104j.getRightAction().setVisibility(0);
                this.f23104j.getRightAction().setCompoundDrawablesWithIntrinsicBounds(C25727R.drawable.icon_group_add, 0, 0, 0);
            }
        }
        m26975Za();
    }

    /* renamed from: sa */
    public final void m27049sa(final String dataId) {
        ((InterfaceC37478d) new C33346i().m135176k(new C7282j(this, new InterfaceC22118e() { // from class: com.chaoxing.fanya.aphone.ui.course.w
            @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
            /* renamed from: a */
            public final void mo25642a() {
                this.f23478a.m27049sa(dataId);
            }
        })).m135169d(C32535s.a.f125886a, C40267b.f146629s).m160426g(InterfaceC37478d.class)).m154141f0(C40492a.m164670I2(this.f23119y, dataId, this.f23083T)).observe(this, new C7281i());
    }

    /* renamed from: ta */
    public final void m27050ta(Resource resource) {
        SourceData sourceData = new SourceData();
        String cataid = resource.getCataid();
        int i11 = 9;
        if ("100000001".equals(cataid) || "100000021".equals(cataid)) {
            sourceData.setChatAttachment(C13449m.m51860u(resource, AccountManager.m97946E().m97969F()));
        } else if ("100000005".equals(cataid)) {
            i11 = 4;
        } else if ("100000008".equals(cataid)) {
            i11 = 5;
        } else if ("100000006".equals(cataid)) {
            i11 = 6;
        } else if ("100000018".equals(cataid) || "100000015".equals(cataid) || "100000017".equals(cataid) || "100000020".equals(cataid)) {
            sourceData.setChatAttachment(C13449m.m51860u(resource, AccountManager.m97946E().m97969F()));
        } else if (C26117w.m106852d("100000026", cataid)) {
            sourceData.setChatAttachment(C13449m.m51814D(resource));
        } else {
            if (!"100000019".equals(cataid)) {
                return;
            }
            CloudDiskFile1 cloudDiskFile1M39449H0 = C10355f0.m39449H0((YunPan) ResourceClassBridge.m82675A(resource));
            cloudDiskFile1M39449H0.setName(resource.getDataName());
            cloudDiskFile1M39449H0.setIsfile(true);
            try {
                if (!C26117w.m106865q(cloudDiskFile1M39449H0.getObjectId())) {
                    String parentPath = cloudDiskFile1M39449H0.getParentPath();
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("objectId", cloudDiskFile1M39449H0.getObjectId());
                    if (C26117w.m106865q(parentPath) || !parentPath.contains("objectId")) {
                        cloudDiskFile1M39449H0.setParentPath(jSONObject.toString());
                    }
                }
            } catch (Exception e11) {
                C6335d.m22919d().mo22908e(f23054i1, (String) null, e11);
            }
            sourceData.setCloudDiskFile(cloudDiskFile1M39449H0);
            i11 = 18;
        }
        sourceData.setResource(resource);
        sourceData.setSourceType(i11);
        sourceData.setUser(AccountManager.m97946E().m97969F());
        C13449m.m51823M(getActivity(), sourceData);
    }

    /* renamed from: wa */
    public LinkedHashMap<String, Integer> m27052wa() {
        LinkedHashMap<String, Integer> linkedHashMap = new LinkedHashMap<>();
        linkedHashMap.put(this.f23107m.getString(C8207R.string.attach_aubum), Integer.valueOf(C25727R.drawable.image_icon));
        linkedHashMap.put(this.f23107m.getString(C8207R.string.attach_take_pic), Integer.valueOf(C25727R.drawable.photograph_icon));
        linkedHashMap.put(this.f23107m.getString(C7662R.string.course_teach_res_lib), Integer.valueOf(C25727R.drawable.item_att_teach_res_lib));
        linkedHashMap.put(this.f23107m.getString(C8207R.string.attach_yun_pan), Integer.valueOf(C25727R.drawable.item_att_cloud_file));
        linkedHashMap.put(this.f23107m.getString(C8207R.string.attach_file), Integer.valueOf(C8207R.drawable.item_att_file));
        if (C39327a.f143003I) {
            linkedHashMap.put(this.f23107m.getString(C8207R.string.attach_note), Integer.valueOf(C25727R.drawable.item_chat_note));
        }
        linkedHashMap.put(this.f23107m.getString(C8207R.string.attach_linker), Integer.valueOf(C8207R.drawable.item_chat_linkers));
        linkedHashMap.put(this.f23107m.getString(C8207R.string.attach_resource), Integer.valueOf(C25727R.drawable.item_att_reslib));
        return linkedHashMap;
    }

    /* renamed from: xa */
    public final String m27053xa(YunPan cloudDiskFile) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("objectId", cloudDiskFile.getObjectId());
            jSONObject.put("size", cloudDiskFile.getSize());
            String name = cloudDiskFile.getName();
            jSONObject.put("name", name);
            String suffix = cloudDiskFile.getSuffix();
            if (C26117w.m106867s(suffix)) {
                suffix = name.substring(name.lastIndexOf(C3734b.f7400h) + 1, name.length());
            }
            jSONObject.put("suffix", suffix);
            if (!C26117w.m106867s(cloudDiskFile.getResid())) {
                jSONObject.put("resid", cloudDiskFile.getResid());
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        return "pptData=" + jSONObject.toString();
    }

    /* renamed from: za */
    public final SpannableString m27054za() {
        String string = getString(C8207R.string.course_teacher_no_mater);
        String string2 = getString(C8207R.string.course_teacher_no_mater_add);
        int iIndexOf = string.indexOf(string2);
        SpannableString spannableString = new SpannableString(string);
        spannableString.setSpan(new ForegroundColorSpan(getResources().getColor(C23932R.color.chaoxingBlue)), iIndexOf, string2.length() + iIndexOf, 17);
        return spannableString;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Va */
    public void m26968Va(Resource resource) {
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

    /* renamed from: ob */
    private boolean m26997ob() {
        return !C33967m.m137199f(getContext(), "sp_course_resource_", m27014ya(), false);
    }

    /* renamed from: rb */
    private void m27003rb() {
        LocalBroadcastManager.getInstance(getContext()).unregisterReceiver(this.f23092Y0);
    }

    /* renamed from: Ca */
    public final void m27018Ca(Result data) {
        if (data.getStatus() == 1) {
            String str = (String) data.getData();
            if (!C26117w.m106867s(str)) {
                m26966Ua(str);
                return;
            }
            return;
        }
        C6518a.m23606k(getContext(), data.getMessage()).m23623s();
    }

    /* renamed from: Da */
    public final void m27019Da(CourseBaseResponse response) {
        if (response.getResult() == 1) {
            this.f23070H = true;
            if (!C22766f.m91330a(this.f23112r)) {
                this.f23112r.remove(this.f23071I);
                this.f23100f.notifyDataSetChanged();
            }
            if (this.f23070H) {
                m27035eb();
            }
            C6518a.m23606k(getContext(), getString(C8207R.string.resource_delete_success)).m23623s();
            return;
        }
        C6518a.m23606k(getContext(), response.getMsg()).m23623s();
    }

    /* renamed from: Ha */
    public final boolean m27021Ha(Resource item) {
        Iterator<Resource> it = C6930c.m25611f().iterator();
        while (it.hasNext()) {
            if (C26117w.m106852d(item.getKey(), it.next().getKey())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.chaoxing.fanya.aphone.p212ui.course.C7318b.g
    /* renamed from: I7 */
    public void mo27022I7() {
        m27027Qa();
    }

    /* renamed from: Pa */
    public void m27026Pa(int mode) {
        if (mode == 36865) {
            this.f23100f.m26223L(true);
            this.f23100f.notifyDataSetChanged();
        } else {
            this.f23100f.m26223L(false);
            this.f23100f.notifyDataSetChanged();
        }
    }

    /* renamed from: Ra */
    public final void m27028Ra(Resource resource, YunPan yunPan, int canStartClass) {
        CloudDiskFile1 cloudDiskFile1M39449H0 = C10355f0.m39449H0(yunPan);
        if (!C10355f0.m39491l0(cloudDiskFile1M39449H0)) {
            cloudDiskFile1M39449H0.setResid("");
            cloudDiskFile1M39449H0.setPreview("");
            yunPan.setResid("");
            yunPan.setPreview("");
            resource.setContent(C0133a.m642g(yunPan));
        }
        if (C10355f0.m39466Y(cloudDiskFile1M39449H0)) {
            m26973Ya(yunPan);
            return;
        }
        cloudDiskFile1M39449H0.setName(resource.getDataName());
        CloudParams cloudParams = new CloudParams();
        cloudParams.setCloudDiskFile(cloudDiskFile1M39449H0);
        if (this.f23087W.getDownloadCoursedata() != 1) {
            resource.setForbidDownload(1);
        }
        cloudParams.setForbidDownload(resource.getForbidDownload());
        cloudParams.setCanStartClass(canStartClass);
        HashMap map = new HashMap();
        map.put("courseId", this.f23119y);
        map.put("classId", "");
        map.put("hiddenTeachPlan", "1");
        cloudParams.setRequestParams(map);
        YunPanAnalysis yunPanAnalysis = new YunPanAnalysis();
        yunPanAnalysis.setBookFrom(1);
        yunPanAnalysis.setExt("");
        cloudParams.setAnalysisObject(yunPanAnalysis);
        ((ICloudDiskService) C3731a.m9676j().m9692p(ICloudDiskService.class)).mo39769n(getContext(), cloudParams);
    }

    /* renamed from: Xa */
    public final void m27030Xa(Context context, Result result) {
        String rawData = result.getRawData();
        if (C26117w.m106867s(rawData)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(rawData);
            if (jSONObject.optInt("result") == 1) {
                result.setData(jSONObject.optJSONObject("data").optString("url"));
                result.setStatus(1);
                result.setMessage(jSONObject.optString("msg"));
            } else {
                result.setStatus(0);
                result.setMessage(jSONObject.optString("errorMsg"));
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: cb */
    public void m27032cb(String courseId, String searchKey, String rootId) {
        String dataId;
        String str;
        String str2;
        String strM164632A2;
        if (TextUtils.isEmpty(searchKey)) {
            return;
        }
        this.f23119y = courseId;
        this.f23062A = rootId;
        this.f23064C = searchKey;
        this.f23118x = 1;
        this.f23112r.clear();
        CourseResourceDataAdapter courseResourceDataAdapter = this.f23100f;
        if (courseResourceDataAdapter != null) {
            courseResourceDataAdapter.notifyDataSetChanged();
        }
        this.f23067E = true;
        this.f23069G = false;
        this.f23102h.m31681c();
        if (C26117w.m106867s(rootId)) {
            rootId = "-1";
        }
        String str3 = rootId;
        if (this.f23112r.isEmpty()) {
            dataId = "";
        } else {
            List<Resource> list = this.f23112r;
            dataId = list.get(list.size() - 1).getDataId();
        }
        String str4 = dataId;
        if (this.f23116v) {
            str = courseId;
            str2 = searchKey;
            strM164632A2 = C40492a.m164637B2(str, str3, str2, this.f23118x, this.f23120z, this.f23083T, this.f23082S, str4, this.f23117w);
        } else {
            str = courseId;
            str2 = searchKey;
            strM164632A2 = C40492a.m164632A2(str, str3, str2, this.f23118x, this.f23120z, this.f23083T, this.f23082S, str4);
        }
        ((InterfaceC37478d) new C33346i().m135176k(new C7291s(this, new C7290r(str, str2, str3))).m135169d(C32535s.a.f125886a, C40267b.f146629s).m160426g(InterfaceC37478d.class)).m154099O1(strM164632A2).observe(this, new C7289q());
    }

    /* renamed from: d4 */
    public void m27033d4(String title) {
        if (!C26117w.m106867s(title)) {
            this.f23104j.getTitleView().setText(title);
        }
    }

    /* renamed from: l9 */
    public void m27042l9() {
        FragmentActivity activity = getActivity();
        if (m27020Ga()) {
            if (this.f23100f.getItemCount() >= 1) {
                this.f23110p.setVisibility(8);
                this.f23111q.setVisibility(8);
            } else {
                this.f23110p.setText("暂无数据");
                this.f23110p.setVisibility(0);
            }
            this.f23111q.setVisibility(8);
            return;
        }
        if (this.f23067E && ((!this.f23069G && (activity instanceof FolderChildListActivity)) || (activity instanceof ResourceDataSearchActivity))) {
            this.f23110p.setText(C25727R.string.common_no_search_result);
        } else {
            this.f23110p.setText(m27054za());
            if (this.f23091Y != null) {
                if (this.f23112r.isEmpty()) {
                    this.f23112r.add(this.f23091Y);
                } else {
                    this.f23112r.add(0, this.f23091Y);
                }
                CourseResourceDataAdapter courseResourceDataAdapter = this.f23100f;
                if (courseResourceDataAdapter != null) {
                    courseResourceDataAdapter.notifyDataSetChanged();
                }
            }
        }
        if (this.f23100f.getItemCount() >= 1) {
            this.f23110p.setVisibility(8);
            this.f23111q.setVisibility(8);
            this.f23101g.setVisibility(0);
            if (getActivity() instanceof CoursePreparationListActivity) {
                ((CoursePreparationListActivity) getActivity()).m26191H5(true);
            }
            if (getActivity() instanceof FolderChildListActivity) {
                ((FolderChildListActivity) getActivity()).m26277l5(true);
            }
        } else if (m27023Ia()) {
            this.f23110p.setVisibility(8);
            this.f23111q.setVisibility(0);
            if (getActivity() instanceof CoursePreparationListActivity) {
                ((CoursePreparationListActivity) getActivity()).m26191H5(false);
            }
            if (getActivity() instanceof FolderChildListActivity) {
                ((FolderChildListActivity) getActivity()).m26277l5(false);
            }
        } else {
            this.f23110p.setVisibility(0);
            if (m27034db()) {
                this.f23110p.setText("暂无数据");
            } else {
                this.f23111q.setVisibility(8);
                this.f23101g.setVisibility(8);
                CourseAuthority courseAuthority = this.f23087W;
                if (courseAuthority != null && courseAuthority.getDownloadCoursedata() != 1) {
                    this.f23110p.setText("暂无数据");
                }
            }
        }
        m27048qb();
    }

    /* renamed from: lb */
    public void m27043lb() throws Resources.NotFoundException {
        LinkedHashMap<String, Integer> linkedHashMapM27052wa;
        if (!m27020Ga() && (linkedHashMapM27052wa = m27052wa()) != null && !linkedHashMapM27052wa.isEmpty()) {
            ViewOnClickListenerC13453q viewOnClickListenerC13453q = new ViewOnClickListenerC13453q(true, true);
            this.f23105k = viewOnClickListenerC13453q;
            viewOnClickListenerC13453q.m51873e(new C7286n());
            this.f23105k.m51875g(this.f23107m, this.f23106l, linkedHashMapM27052wa);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        m26977ab();
        if (getActivity() instanceof InterfaceC8100a) {
            ((InterfaceC8100a) getActivity()).addMessageReceiver(this.f23094Z0);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode != 2 && requestCode != 3 && requestCode != 5 && requestCode != 6) {
            if (requestCode != 36866 && requestCode != 7) {
                this.f23072J.m27186p(requestCode, resultCode, data, this.f23104j);
                return;
            } else {
                if (resultCode == -1) {
                    getActivity().setResult(resultCode, data);
                    getActivity().finish();
                    return;
                }
                return;
            }
        }
        if (resultCode == -1) {
            m27027Qa();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        this.f23107m = getActivity();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.f23089X = (TeacherResourcesViewModel) new ViewModelProvider(this).get(TeacherResourcesViewModel.class);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f23115u = (CourseArgs) arguments.getParcelable("courseArgs");
            this.f23116v = arguments.getBoolean("isFromKnowledgeGraph", false);
            this.f23117w = arguments.getString("microTopicId", "");
            this.f23087W = this.f23115u.getCourseAuthority();
            this.f23118x = this.f23115u.getmNextPage();
            this.f23119y = this.f23115u.getCourseId();
            this.f23120z = this.f23115u.getPersonId();
            this.f23064C = this.f23115u.getSearchKey();
            this.f23063B = this.f23115u.getCourseName();
            this.f23067E = this.f23115u.isSearch();
            this.f23062A = this.f23115u.getRootId();
            this.f23068F = this.f23115u.getTitle();
            this.f23073K = this.f23115u.isShowToolBar();
            this.f23074L = this.f23115u.isShowSearchBar();
            this.f23078P = this.f23115u.isShowQuoteButton();
            this.f23080Q = this.f23115u.getMappingCourse();
            this.f23083T = this.f23115u.getUnitId();
            this.f23081R = this.f23115u.getIsMirror();
            this.f23082S = this.f23115u.isBusiness();
            this.f23077O = this.f23115u.getSelectMode();
            this.f23084U = this.f23115u.getFid();
            this.f23085V = this.f23115u.getBelongschoolid();
            if (this.f23087W == null) {
                this.f23089X.m46168i(this, this.f23119y);
                this.f23089X.m46167h().observe(this, this.f23093Z);
            }
            m26996oa();
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.teacher_course_data_resource_fragment, container, false);
        this.f23106l = viewInflate;
        m26945Fa(viewInflate);
        View view = this.f23106l;
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return view;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        m27003rb();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        if ((getActivity() instanceof InterfaceC8100a) && this.f23094Z0 != null) {
            ((InterfaceC8100a) getActivity()).removeMessageReceiver(this.f23094Z0);
        }
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        m27005sb();
        m27051tb();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    /* renamed from: pb */
    public void m27046pb() {
        C6930c.m25613h(C6930c.m25611f());
        getActivity().setResult(-1);
        getActivity().finish();
    }

    /* renamed from: qa */
    public final void m27047qa(YunPan yunPan) {
        String strM164805n0 = C40492a.m164805n0();
        HashMap map = new HashMap();
        map.put("courseId", this.f23119y);
        ArrayList arrayList = new ArrayList();
        arrayList.add(C10355f0.m39449H0(yunPan));
        map.put("pptData", C41243d.m166798a().m107913D(arrayList));
        map.put("hiddenTeachPlan", "1");
        map.put("fid", AccountManager.m97946E().m97969F().getFid());
        ((InterfaceC37478d) C32535s.m132429a().m135176k(new C7265a()).m135168c("https://mobilelearn.chaoxing.com/").m160426g(InterfaceC37478d.class)).m154083J0(strM164805n0, map).observe(this, new C7278g0());
    }

    /* renamed from: tb */
    public final void m27051tb() {
        if (m26997ob()) {
            this.f23108n.setVisibility(0);
            this.f23109o.setOnClickListener(new ViewOnClickListenerC7298z());
        } else {
            this.f23108n.setVisibility(8);
        }
    }
}
