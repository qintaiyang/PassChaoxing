package com.chaoxing.mobile.courseschedule.p226ui;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebView;
import androidx.activity.C0264s;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.contentcenter.newspaper.p221ui.NPExpandableListFragmentActivity;
import com.chaoxing.mobile.course.bean.TData;
import com.chaoxing.mobile.courseschedule.C12014c;
import com.chaoxing.mobile.courseschedule.C12015d;
import com.chaoxing.mobile.courseschedule.InterfaceC12011b;
import com.chaoxing.mobile.courseschedule.bean.ScheduleInfo;
import com.chaoxing.mobile.courseschedule.bean.WeekInfo;
import com.chaoxing.mobile.courseschedule.p226ui.C12019a;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerFragment;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSWebLoadInstrument;
import de.C32518b;
import de.C32535s;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import sg.C40053a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class CourseScheduleFragment extends WebAppViewerFragment {

    /* renamed from: l1 */
    public static final String f41319l1 = "kebiao_role";

    /* renamed from: f1 */
    public C12014c f41320f1;

    /* renamed from: g1 */
    public C12019a f41321g1;

    /* renamed from: h1 */
    public C40053a f41322h1;

    /* renamed from: i1 */
    public String f41323i1;

    /* renamed from: j1 */
    public String f41324j1;

    /* renamed from: k1 */
    public int f41325k1;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.courseschedule.ui.CourseScheduleFragment$a */
    public class C12017a implements C12019a.d {
        public C12017a() {
        }

        @Override // com.chaoxing.mobile.courseschedule.p226ui.C12019a.d
        /* renamed from: a */
        public void mo46331a(String config, String jsMethod) {
            try {
                CourseScheduleFragment.this.f41324j1 = jsMethod;
                JSONObject jSONObject = new JSONObject(config);
                CourseScheduleFragment.this.f41323i1 = jSONObject.optString("week");
                String strOptString = jSONObject.optString("queryType");
                int iOptInt = jSONObject.optInt("reload");
                String strOptString2 = jSONObject.optString(NPExpandableListFragmentActivity.f39115f);
                CourseScheduleFragment.this.m46329wb();
                if (iOptInt == 1) {
                    CourseScheduleFragment.this.m46326tb(strOptString2, strOptString);
                }
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.courseschedule.ui.CourseScheduleFragment$b */
    public class C12018b implements Observer<C32518b<TData<String>>> {
        public C12018b() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<String>> response) {
            TData<String> tData;
            if (response.m132376g() && (tData = response.f125855c) != null && tData.getResult() == 1) {
                CourseScheduleFragment.this.m46327ub(tData.getData());
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onUpdateLoadUrl(C12015d event) throws IOException {
        if (this.f86071r.m106541k() == null || C26119y.m106919e0(this.f86071r.m106541k().getContext())) {
            return;
        }
        WebView webViewM106541k = this.f86071r.m106541k();
        String strM46307k = this.f41320f1.m46307k();
        if (C0264s.m968a(webViewM106541k)) {
            NBSWebLoadInstrument.loadUrl((View) webViewM106541k, strM46307k);
        } else {
            webViewM106541k.loadUrl(strM46307k);
        }
    }

    @Override // com.chaoxing.mobile.webapp.p260ui.WebAppViewerFragment
    /* renamed from: pa */
    public void mo25806pa(String html) throws IOException {
        WebView webViewM106541k = this.f86071r.m106541k();
        String strM46307k = this.f41320f1.m46307k();
        if (C0264s.m968a(webViewM106541k)) {
            NBSWebLoadInstrument.loadUrl((View) webViewM106541k, strM46307k);
        } else {
            webViewM106541k.loadUrl(strM46307k);
        }
    }

    /* renamed from: tb */
    public final void m46326tb(String requestUrl, String queryType) {
        String str;
        String lessonCode;
        ScheduleInfo scheduleInfoM162793e = this.f41322h1.m162793e(AccountManager.m97946E().m97969F().getPuid());
        if (scheduleInfoM162793e != null) {
            String curriculumCode = scheduleInfoM162793e.getCurriculumCode();
            lessonCode = scheduleInfoM162793e.getLessonCode();
            str = curriculumCode;
        } else {
            str = null;
            lessonCode = null;
        }
        ((InterfaceC12011b) C32535s.m132434f(InterfaceC12011b.f41301a).m160426g(InterfaceC12011b.class)).m46281e(requestUrl, AccountManager.m97946E().m97969F().getPuid(), str, lessonCode, queryType).observe(this, new C12018b());
    }

    /* renamed from: vb */
    public final void m46328vb() {
        int i11;
        C12019a c12019a = this.f41321g1;
        if (c12019a == null || (i11 = this.f41325k1) <= 0) {
            return;
        }
        c12019a.m46339g("Schedule.setRole(%d)", Integer.valueOf(i11));
    }

    /* renamed from: wb */
    public final void m46329wb() {
        try {
            JSONObject jSONObject = new JSONObject();
            ScheduleInfo scheduleInfoM162793e = this.f41322h1.m162793e(AccountManager.m97946E().m97969F().getPuid());
            if (TextUtils.isEmpty(this.f41323i1) && scheduleInfoM162793e != null && !TextUtils.isEmpty(scheduleInfoM162793e.getCurrentWeek())) {
                this.f41323i1 = scheduleInfoM162793e.getCurrentWeek();
            }
            WeekInfo weekInfoM162794f = this.f41322h1.m162794f(AccountManager.m97946E().m97969F().getPuid(), this.f41323i1);
            if (scheduleInfoM162793e != null && !TextUtils.isEmpty(scheduleInfoM162793e.getCurriculum())) {
                jSONObject.put("curriculum", new JSONObject(scheduleInfoM162793e.getCurriculum()));
            }
            if (weekInfoM162794f != null && !TextUtils.isEmpty(weekInfoM162794f.getLesson())) {
                jSONObject.put("lessonArray", new JSONArray(weekInfoM162794f.getLesson()));
            }
            C6335d.m22919d().m23008u().mo22909i(WebAppViewerFragment.f86030c0, this.f41324j1 + " = setLessonData = " + jSONObject);
            this.f41321g1.m46339g(this.f41324j1 + "(%s)", jSONObject.toString());
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: rb */
    private void m46324rb() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f41325k1 = arguments.getInt(f41319l1);
        }
    }

    /* renamed from: sb */
    private void m46325sb() {
        this.f41320f1 = C12014c.m46298l(getContext());
        this.f41321g1 = new C12019a(this.f86071r.m106541k(), m22178i9());
        this.f41322h1 = C40053a.m162789d(getContext());
        this.f41321g1.m46340h(new C12017a());
    }

    @Override // com.chaoxing.mobile.webapp.p260ui.WebAppViewerFragment
    /* renamed from: ha */
    public void mo25805ha() {
        super.mo25805ha();
        m46325sb();
    }

    @Override // com.chaoxing.mobile.webapp.p260ui.WebAppViewerFragment, p509d9.InterfaceC32467c
    public boolean onBackPressed() {
        getActivity().finish();
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        m46324rb();
    }

    /* renamed from: ub */
    public final void m46327ub(String data) {
        if (TextUtils.isEmpty(data)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(data);
            int iOptInt = jSONObject.optInt("curriculumChangeFlag");
            String strOptString = jSONObject.optString("curriculumCode");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("curriculum");
            int iOptInt2 = jSONObject.optInt("lessonChangeFlag");
            String strOptString2 = jSONObject.optString("lessonCode");
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("allLessons");
            ScheduleInfo scheduleInfoM162793e = this.f41322h1.m162793e(AccountManager.m97946E().m97969F().getPuid());
            if (scheduleInfoM162793e == null) {
                scheduleInfoM162793e = new ScheduleInfo();
                scheduleInfoM162793e.setPuid(AccountManager.m97946E().m97969F().getPuid());
            }
            if (iOptInt == 1 && !TextUtils.isEmpty(strOptString)) {
                scheduleInfoM162793e.setCurriculumCode(strOptString);
                if (jSONObjectOptJSONObject != null) {
                    scheduleInfoM162793e.setCurriculum(jSONObjectOptJSONObject.toString());
                    String strOptString3 = jSONObjectOptJSONObject.optString("currentWeek");
                    if (!TextUtils.isEmpty(strOptString3)) {
                        scheduleInfoM162793e.setCurrentWeek(strOptString3);
                    }
                }
            }
            if (iOptInt2 == 1 && !TextUtils.isEmpty(strOptString2)) {
                scheduleInfoM162793e.setLessonCode(strOptString2);
                if (jSONObjectOptJSONObject2 != null) {
                    ArrayList arrayList = new ArrayList();
                    Iterator itKeys = jSONObjectOptJSONObject2.keys();
                    while (itKeys.hasNext()) {
                        String str = (String) itKeys.next();
                        WeekInfo weekInfo = new WeekInfo();
                        weekInfo.setWeek(str);
                        weekInfo.setPuid(AccountManager.m97946E().m97969F().getPuid());
                        weekInfo.setLesson(jSONObjectOptJSONObject2.optString(str));
                        arrayList.add(weekInfo);
                    }
                    if (!arrayList.isEmpty()) {
                        this.f41322h1.m162791b(arrayList);
                    }
                }
            }
            if (iOptInt == 1 || iOptInt2 == 1) {
                this.f41322h1.m162790a(scheduleInfoM162793e);
            }
            m46329wb();
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    @Override // com.chaoxing.mobile.webapp.p260ui.WebAppViewerFragment
    /* renamed from: ya */
    public void mo46330ya(WebView view, String url) {
        super.mo46330ya(view, url);
        m46328vb();
    }
}
