package com.chaoxing.study.contacts.p267ui;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.mobile.common.C10881c;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.common.DefaultListFragment;
import com.chaoxing.mobile.resource.flower.FriendFlowerData;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.coursebean.ResponseResult;
import com.chaoxing.study.contacts.coursebean.StudentClassMember;
import com.chaoxing.study.contacts.coursebean.TeacherListData;
import com.chaoxing.study.contacts.manager.C24183b;
import com.chaoxing.study.contacts.p267ui.C24467d0;
import com.fanzhou.C25727R;
import com.fanzhou.loader.DataParser;
import com.fanzhou.loader.ListData;
import com.fanzhou.loader.Result;
import com.fanzhou.loader.support.DataLoader;
import com.fanzhou.util.C26117w;
import com.fanzhou.widget.PullToRefreshAndLoadListView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.tencent.open.SocialConstants;
import de.C32518b;
import de.C32535s;
import ge.AbstractC33340c;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import ls.C37555c;
import ls.InterfaceC37556d;
import okhttp3.ResponseBody;
import org.json.JSONArray;
import org.json.JSONObject;
import p1063wv.C41243d;
import p624he.C33627c;
import p837os.C38831a;
import p963tb.C40267b;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;
import tj.C40307a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class MyCoursePersonFragment extends DefaultListFragment {

    /* renamed from: E */
    public static final int f92330E = 1;

    /* renamed from: F */
    public static final int f92331F = 3;

    /* renamed from: G */
    public static final int f92332G = 20;

    /* renamed from: H */
    public static final int f92333H = 64258;

    /* renamed from: I */
    public static Executor f92334I = C10881c.m41487g();

    /* renamed from: J */
    public static final int f92335J = 5;

    /* renamed from: K */
    public static final int f92336K = 65281;

    /* renamed from: C */
    public C24183b f92339C;

    /* renamed from: D */
    public C38831a f92340D;

    /* renamed from: o */
    public int f92341o;

    /* renamed from: p */
    public Clazz f92342p;

    /* renamed from: q */
    public List<ContactPersonInfo> f92343q;

    /* renamed from: r */
    public List<ContactPersonInfo> f92344r;

    /* renamed from: s */
    public C24498y f92345s;

    /* renamed from: w */
    public int f92349w;

    /* renamed from: t */
    public int f92346t = 0;

    /* renamed from: u */
    public Handler f92347u = new Handler();

    /* renamed from: v */
    public String f92348v = "";

    /* renamed from: x */
    public List<StudentClassMember> f92350x = new ArrayList();

    /* renamed from: y */
    public int f92351y = 0;

    /* renamed from: z */
    public String f92352z = "";

    /* renamed from: A */
    public DataLoader.OnCompleteListener f92337A = new C24389a();

    /* renamed from: B */
    public List<FriendFlowerData> f92338B = new ArrayList();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.MyCoursePersonFragment$a */
    public class C24389a implements DataLoader.OnCompleteListener {
        public C24389a() {
        }

        @Override // com.fanzhou.loader.support.DataLoader.OnCompleteListener
        public void onCompleteInBackground(Context applicationContext, int loaderId, Result result) {
            if (loaderId == 64258) {
                MyCoursePersonFragment.this.m99742ma(result);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.ui.MyCoursePersonFragment$b */
    public class RunnableC24390b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC24390b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            MyCoursePersonFragment.this.f36737f.m107075z(true, null);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.ui.MyCoursePersonFragment$c */
    public class RunnableC24391c implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC24391c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            MyCoursePersonFragment.this.f36737f.m107075z(true, null);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.MyCoursePersonFragment$d */
    public class C24392d implements Observer<ResponseResult> {

        /* renamed from: a */
        public final /* synthetic */ Context f92354a;

        /* renamed from: b */
        public final /* synthetic */ ResponseResult f92355b;

        public C24392d(final Context val$mContext, final ResponseResult val$result) {
            this.f92354a = val$mContext;
            this.f92355b = val$result;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable ResponseResult responseResult) {
            if (responseResult != null) {
                MyCoursePersonFragment.this.m99741la(this.f92354a, responseResult.getRawData(), this.f92355b);
            } else {
                this.f92355b.setResult(0);
                this.f92355b.setMsg("操作失败");
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.MyCoursePersonFragment$e */
    public class C24393e implements C24467d0.f {
        public C24393e() {
        }

        @Override // com.chaoxing.study.contacts.p267ui.C24467d0.f
        /* renamed from: c */
        public void mo37239c(ContactPersonInfo personInfo, boolean add) {
            ValidateFriendActivity.m100023s5(MyCoursePersonFragment.this.f36745n, 3, personInfo.getPuid(), !add);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.ui.MyCoursePersonFragment$f */
    public class ViewOnClickListenerC24394f implements View.OnClickListener {
        public ViewOnClickListenerC24394f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            MyCoursePersonFragment.this.f92344r = new ArrayList();
            MyCoursePersonFragment.this.f36739h.setVisibility(8);
            if (MyCoursePersonFragment.this.f92343q != null && MyCoursePersonFragment.this.f92343q.size() > 0) {
                MyCoursePersonFragment.this.f92343q.clear();
            }
            MyCoursePersonFragment.this.m99722ha(false);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.MyCoursePersonFragment$g */
    public class C24395g implements PullToRefreshAndLoadListView.InterfaceC26141b {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.study.contacts.ui.MyCoursePersonFragment$g$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() throws UnsupportedEncodingException {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (TextUtils.isEmpty(MyCoursePersonFragment.this.f92352z)) {
                    MyCoursePersonFragment.this.m99722ha(true);
                } else {
                    MyCoursePersonFragment myCoursePersonFragment = MyCoursePersonFragment.this;
                    myCoursePersonFragment.m99744pa(myCoursePersonFragment.f92352z);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C24395g() {
        }

        @Override // com.fanzhou.widget.PullToRefreshAndLoadListView.InterfaceC26141b
        /* renamed from: a */
        public void mo34648a() {
            MyCoursePersonFragment.this.f92347u.postDelayed(new a(), 50L);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.ui.MyCoursePersonFragment$h */
    public class C24396h implements AdapterView.OnItemClickListener {
        public C24396h() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            ContactPersonInfo contactPersonInfo = (ContactPersonInfo) parent.getItemAtPosition(position);
            if (MyCoursePersonFragment.this.f92341o == C10883e.f36861j) {
                MyCoursePersonFragment.this.f92348v = contactPersonInfo.getName();
                MyCoursePersonFragment myCoursePersonFragment = MyCoursePersonFragment.this;
                myCoursePersonFragment.m99739ia(myCoursePersonFragment.f36745n, contactPersonInfo.getPuid());
            } else {
                C40307a.m163727u().mo63343a(MyCoursePersonFragment.this.getActivity(), null, contactPersonInfo.getPuid());
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.ui.MyCoursePersonFragment$i */
    public class ViewOnClickListenerC24397i implements View.OnClickListener {
        public ViewOnClickListenerC24397i() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            Intent intent = new Intent(MyCoursePersonFragment.this.f36745n, (Class<?>) MyCourseFPersonSearchActivity.class);
            Bundle arguments = MyCoursePersonFragment.this.getArguments();
            if (arguments == null) {
                arguments = new Bundle();
            }
            intent.putExtras(arguments);
            MyCoursePersonFragment.this.startActivityForResult(intent, 1);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.MyCoursePersonFragment$j */
    public class C24398j implements InterfaceC40499d<List<ContactPersonInfo>> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.study.contacts.ui.MyCoursePersonFragment$j$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                MyCoursePersonFragment.this.f36737f.m107075z(true, null);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.study.contacts.ui.MyCoursePersonFragment$j$b */
        public class b implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                MyCoursePersonFragment.this.f36737f.m107075z(true, null);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C24398j() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(List<ContactPersonInfo> listPersonInfo) {
            MyCoursePersonFragment.this.f36738g.setVisibility(8);
            if (MyCoursePersonFragment.this.f36737f.m107122f()) {
                MyCoursePersonFragment.this.f36737f.m107125i();
            }
            if (listPersonInfo == null || listPersonInfo.isEmpty()) {
                MyCoursePersonFragment.this.f36740i.m41461a();
                MyCoursePersonFragment.this.f36740i.setVisibility(0);
                MyCoursePersonFragment.this.f36740i.setTipText("暂无数据");
                MyCoursePersonFragment.this.f36741j.setVisibility(8);
                MyCoursePersonFragment.this.f92345s.notifyDataSetChanged();
                return;
            }
            MyCoursePersonFragment.this.f36740i.m41461a();
            MyCoursePersonFragment.this.f36740i.setVisibility(8);
            MyCoursePersonFragment.this.f92344r.addAll(listPersonInfo);
            MyCoursePersonFragment.this.f92345s.notifyDataSetChanged();
            if (MyCoursePersonFragment.this.f92344r.size() >= MyCoursePersonFragment.this.f92346t) {
                MyCoursePersonFragment.this.f36737f.setHasMoreData(false);
                MyCoursePersonFragment.this.f92347u.postDelayed(new a(), 50L);
            } else {
                MyCoursePersonFragment.this.f36737f.setHasMoreData(true);
                MyCoursePersonFragment.this.f92347u.postDelayed(new b(), 50L);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable pThrowable) {
            MyCoursePersonFragment.this.f36738g.setVisibility(8);
            if (MyCoursePersonFragment.this.f36737f.m107122f()) {
                MyCoursePersonFragment.this.f36737f.m107125i();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.ui.MyCoursePersonFragment$k */
    public class C24399k implements InterfaceC40498c<List<ContactPersonInfo>> {

        /* renamed from: a */
        public final /* synthetic */ String f92363a;

        public C24399k(final String val$finalUrl) {
            this.f92363a = val$finalUrl;
        }

        /* renamed from: a */
        public List<ContactPersonInfo> m99748a() {
            String strM135959g;
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                strM135959g = C33627c.m135959g(this.f92363a);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            if (TextUtils.isEmpty(strM135959g)) {
                C6518a.m23605j(MyCoursePersonFragment.this.f36745n, C25727R.string.exception_data_get_error).m23623s();
                MyCoursePersonFragment.this.f36739h.setVisibility(8);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
            JSONObject jSONObject = new JSONObject(strM135959g);
            if (jSONObject.optInt("result", 0) == 1) {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                ArrayList arrayList = new ArrayList();
                MyCoursePersonFragment.this.f92346t = jSONObjectOptJSONObject.optInt("allCount", 0);
                JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("list");
                if (jSONArrayOptJSONArray != null) {
                    for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
                        JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i11);
                        ContactPersonInfo contactPersonInfo = new ContactPersonInfo();
                        contactPersonInfo.setPuid(jSONObjectOptJSONObject2.optString("uid"));
                        contactPersonInfo.setName(jSONObjectOptJSONObject2.optString("name"));
                        contactPersonInfo.setPic(jSONObjectOptJSONObject2.optString(SocialConstants.PARAM_IMG_URL));
                        arrayList.add(contactPersonInfo);
                    }
                }
                MyCoursePersonFragment.this.f92349w = jSONObjectOptJSONObject.optInt("page", 0);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return arrayList;
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ List<ContactPersonInfo> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<ContactPersonInfo> listM99748a = m99748a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM99748a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.MyCoursePersonFragment$l */
    public class C24400l implements Observer<C32518b<TeacherListData>> {
        public C24400l() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TeacherListData> apiResponse) {
            if (apiResponse.m132375f()) {
                MyCoursePersonFragment.this.f36738g.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                TeacherListData teacherListData = apiResponse.f125855c;
                if (teacherListData != null) {
                    if (teacherListData.getResult() == 1) {
                        MyCoursePersonFragment.this.m99740ka(apiResponse.f125855c);
                    } else {
                        MyCoursePersonFragment.this.m99722ha(false);
                    }
                }
                MyCoursePersonFragment.this.f36738g.setVisibility(8);
                return;
            }
            if (apiResponse.m132373d()) {
                MyCoursePersonFragment.this.f36738g.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.MyCoursePersonFragment$m */
    public class C24401m extends AbstractC33340c<TeacherListData> {
        public C24401m() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public TeacherListData mo879a(ResponseBody responseBody) throws IOException {
            return MyCoursePersonFragment.this.m99743na(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.MyCoursePersonFragment$n */
    public class C24402n implements LoaderManager.LoaderCallbacks<Result> {
        public C24402n() {
        }

        public /* synthetic */ C24402n(MyCoursePersonFragment myCoursePersonFragment, C24393e c24393e) {
            this();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(@NonNull Loader<Result> loader, Result data) {
            MyCoursePersonFragment.this.getLoaderManager().destroyLoader(loader.getId());
            if (loader.getId() != 64258) {
                return;
            }
            MyCoursePersonFragment.this.m99745qa(data);
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        @NonNull
        public Loader<Result> onCreateLoader(int id2, @Nullable Bundle args) {
            if (id2 == 64258) {
                DataLoader dataLoader = new DataLoader(MyCoursePersonFragment.this.getActivity(), args);
                dataLoader.setOnCompleteListener(MyCoursePersonFragment.this.f92337A);
                return dataLoader;
            }
            return null;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(@NonNull Loader<Result> loader) {
        }
    }

    /* renamed from: ka */
    public final void m99740ka(TeacherListData listData) {
        if (listData == null || listData.getTeamTeacherData() == null) {
            m99722ha(false);
            return;
        }
        if (listData.getTeamTeacherData() != null) {
            this.f92350x.addAll(listData.getTeamTeacherData());
            List<StudentClassMember> list = this.f92350x;
            if (list != null && list.size() > 0) {
                ContactPersonInfo contactPersonInfo = new ContactPersonInfo();
                contactPersonInfo.setType(19);
                contactPersonInfo.setResCount(this.f92350x.size());
                this.f92344r.add(contactPersonInfo);
                for (int i11 = 0; i11 < this.f92350x.size(); i11++) {
                    ContactPersonInfo contactPersonInfo2 = new ContactPersonInfo();
                    contactPersonInfo2.setPuid(this.f92350x.get(i11).getUserId());
                    contactPersonInfo2.setName(this.f92350x.get(i11).getName());
                    contactPersonInfo2.setPic(this.f92350x.get(i11).getImg());
                    this.f92344r.add(contactPersonInfo2);
                }
            }
            m99722ha(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ha */
    public void m99722ha(boolean isLoadMore) {
        if (isLoadMore) {
            this.f36738g.setVisibility(8);
        } else {
            this.f36738g.setVisibility(0);
            List<ContactPersonInfo> list = this.f92344r;
            if (list != null && list.size() > 0) {
                this.f92344r.clear();
            }
        }
        int i11 = this.f92349w;
        int i12 = i11 < 1 ? 1 : i11 + 1;
        Clazz clazz = this.f92342p;
        C40496a.m164887c().mo31222a(new C24399k(clazz != null ? clazz.comeFrom == 1 ? C37555c.m154429c(clazz.course.f23564id, clazz.f23564id, -1L, i12, 20, "0") : C37555c.m154430d(clazz.course.f23564id, clazz.f23564id, -1L, i12, 20, "0") : "")).mo31204a(this, new C24398j());
    }

    /* renamed from: ia */
    public void m99739ia(Context mContext, String puid) {
        this.f92340D = new C38831a();
        this.f92340D.m158601b(puid).observe(getViewLifecycleOwner(), new C24392d(mContext, new ResponseResult()));
    }

    /* renamed from: na */
    public final TeacherListData m99743na(String rawData) {
        Exception e11;
        TeacherListData teacherListData;
        TeacherListData teacherListData2 = new TeacherListData();
        if (C26117w.m106865q(rawData)) {
            return teacherListData2;
        }
        try {
            JSONObject jSONObject = new JSONObject(rawData);
            if (jSONObject.optInt("result") != 1) {
                teacherListData2.setResult(0);
                return teacherListData2;
            }
            teacherListData = (TeacherListData) C41243d.m166798a().m107935r(jSONObject.optString("data"), TeacherListData.class);
            try {
                teacherListData.setResult(1);
                return teacherListData;
            } catch (Exception e12) {
                e11 = e12;
                e11.printStackTrace();
                return teacherListData;
            }
        } catch (Exception e13) {
            e11 = e13;
            teacherListData = teacherListData2;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        this.f92339C.m98438q();
        super.onDestroy();
    }

    /* renamed from: ja */
    private void m99723ja() {
        InterfaceC37556d interfaceC37556d = (InterfaceC37556d) C32535s.m132429a().m135176k(new C24401m()).m135168c(C40267b.f146614d).m160426g(InterfaceC37556d.class);
        Clazz clazz = this.f92342p;
        interfaceC37556d.m154433b(clazz.course.f23564id, clazz.f23564id).observe(getViewLifecycleOwner(), new C24400l());
    }

    /* renamed from: oa */
    private void m99726oa(final ContactPersonInfo personInfo) {
        Bundle arguments = getArguments();
        if (arguments == null) {
            return;
        }
        C40307a.m163716j().mo63303o(getActivity(), this, personInfo, arguments, 5);
    }

    @Override // com.chaoxing.mobile.common.DefaultListFragment, am.InterfaceC0165e
    /* renamed from: N8 */
    public void mo925N8(String keyword) throws UnsupportedEncodingException {
        super.mo925N8(keyword);
        m99738e1(keyword);
    }

    /* renamed from: e1 */
    public void m99738e1(String keyWord) throws UnsupportedEncodingException {
        if (C26117w.m106865q(keyWord)) {
            return;
        }
        this.f92352z = keyWord;
        List<ContactPersonInfo> list = this.f92344r;
        if (list != null && list.size() > 0) {
            this.f92344r.clear();
        }
        this.f92351y = 0;
        m99744pa(keyWord);
    }

    /* renamed from: la */
    public final void m99741la(Context mContext, String resultData, ResponseResult result) {
        if (C26117w.m106867s(resultData)) {
            result.setResult(0);
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(resultData);
            int iOptInt = jSONObject.optInt("result");
            result.setResult(iOptInt);
            if (iOptInt == 1) {
                String strOptString = jSONObject.optString("data", "");
                if (!TextUtils.isEmpty(strOptString)) {
                    ContactPersonInfo contactPersonInfo = new ContactPersonInfo();
                    contactPersonInfo.setUid(strOptString);
                    contactPersonInfo.setName(this.f92348v);
                    m99726oa(contactPersonInfo);
                    return;
                }
                return;
            }
            result.setMsg(jSONObject.optString("errorMsg"));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: ma */
    public final void m99742ma(Result result) {
        String rawData = result.getRawData();
        if (!C26117w.m106865q(rawData)) {
            try {
                JSONObject jSONObject = new JSONObject(rawData);
                int iOptInt = jSONObject.optInt("result");
                result.setStatus(iOptInt);
                if (iOptInt == 1) {
                    result.setData((ListData) C41243d.m166798a().m107936s(jSONObject.optString("data"), DataParser.type(ListData.class, StudentClassMember.class)));
                    if (result.getData() == null) {
                        result.setData(new ListData());
                        return;
                    }
                    return;
                }
                result.setMessage(jSONObject.optString("msg"));
            } catch (Exception unused) {
            }
        }
    }

    @Override // com.chaoxing.mobile.common.DefaultListFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        this.f92342p = (Clazz) getArguments().getParcelable("clazz");
        this.f92341o = getArguments().getInt(C10883e.f36843a, 0);
        this.f92339C = new C24183b(this.f36745n);
        if (this.f92342p != null) {
            this.f36736e.f36798c.setText(this.f92342p.name + "(" + this.f92342p.studentcount + ")");
        } else {
            this.f36736e.f36798c.setText("班级成员");
        }
        this.f92344r = new ArrayList();
        this.f92343q = new ArrayList();
        C24498y c24498y = new C24498y(this.f36745n, this.f92344r);
        this.f92345s = c24498y;
        c24498y.m100062g(this.f92339C);
        this.f92345s.m100064i(new C24393e());
        this.f36737f.setAdapter((BaseAdapter) this.f92345s);
        this.f36737f.m107125i();
        this.f36739h.setOnClickListener(new ViewOnClickListenerC24394f());
        this.f36737f.setLoadNextPageListener(new C24395g());
        this.f36737f.setOnItemClickListener(new C24396h());
        if (this.f36742k == null) {
            m41443j9();
            this.f36741j.setOnClickListener(new ViewOnClickListenerC24397i());
            m99722ha(false);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        C24498y c24498y;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1) {
            if (resultCode == -1) {
                this.f36745n.setResult(resultCode, data);
                this.f36745n.finish();
                return;
            }
            return;
        }
        if (requestCode == 5) {
            if (resultCode == -1) {
                this.f36745n.setResult(-1, new Intent());
                this.f36745n.finish();
                return;
            }
            return;
        }
        if (requestCode == 65281) {
            if (resultCode == -1) {
                C40307a.m163716j().mo63289a(requestCode, resultCode, data);
            }
        } else if (requestCode == 3 && resultCode == -1 && (c24498y = this.f92345s) != null) {
            c24498y.notifyDataSetChanged();
        }
    }

    /* renamed from: pa */
    public final void m99744pa(String keyWord) throws UnsupportedEncodingException {
        int i11;
        String strM154431e;
        getLoaderManager().destroyLoader(64258);
        int i12 = this.f92351y;
        if (i12 < 1) {
            i11 = 1;
        } else {
            i11 = i12 + 1;
        }
        Clazz clazz = this.f92342p;
        if (clazz.comeFrom == 1) {
            strM154431e = C37555c.m154428b(clazz.f23564id, clazz.course.f23564id, keyWord, -1L, i11, 20);
        } else {
            strM154431e = C37555c.m154431e(clazz.f23564id, clazz.course.f23564id, keyWord, -1L, i11, 20);
        }
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", strM154431e);
        if (i11 == 1) {
            this.f36738g.setVisibility(0);
        }
        getLoaderManager().initLoader(64258, bundle, new C24402n(this, null));
    }

    /* renamed from: qa */
    public final void m99745qa(Result data) {
        if (data.getStatus() == 1) {
            this.f36738g.setVisibility(8);
            ListData listData = (ListData) data.getData();
            this.f92351y = listData.getPage();
            this.f92346t = listData.getAllCount();
            List list = listData.getList();
            ArrayList arrayList = new ArrayList();
            if (arrayList.size() > 0) {
                arrayList.clear();
            }
            if (list != null && list.size() > 0) {
                for (int i11 = 0; i11 < list.size(); i11++) {
                    ContactPersonInfo contactPersonInfo = new ContactPersonInfo();
                    contactPersonInfo.setPuid(((StudentClassMember) list.get(i11)).getUid());
                    contactPersonInfo.setName(((StudentClassMember) list.get(i11)).getName());
                    contactPersonInfo.setPic(((StudentClassMember) list.get(i11)).getImg());
                    arrayList.add(contactPersonInfo);
                }
            }
            if (this.f36737f.m107122f()) {
                this.f36737f.m107125i();
            }
            if (arrayList.isEmpty()) {
                this.f92351y = 0;
                this.f36740i.m41461a();
                this.f36740i.setVisibility(0);
                this.f36740i.setTipText("暂无数据");
                this.f92345s.notifyDataSetChanged();
                return;
            }
            this.f36740i.m41461a();
            this.f36740i.setVisibility(8);
            this.f92344r.addAll(arrayList);
            this.f92345s.notifyDataSetChanged();
            if (this.f92344r.size() >= this.f92346t) {
                this.f36737f.setHasMoreData(false);
                this.f92347u.postDelayed(new RunnableC24390b(), 50L);
                return;
            } else {
                this.f36737f.setHasMoreData(true);
                this.f92347u.postDelayed(new RunnableC24391c(), 50L);
                return;
            }
        }
        this.f36738g.setVisibility(8);
        C6518a.m23606k(getActivity(), data.getMessage()).m23623s();
    }
}
