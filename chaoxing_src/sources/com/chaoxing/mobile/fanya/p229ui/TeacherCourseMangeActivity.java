package com.chaoxing.mobile.fanya.p229ui;

import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Paint;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.RadioGroup;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import ax.C2815a;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.fanya.aphone.C6932e;
import com.chaoxing.fanya.aphone.C6934g;
import com.chaoxing.fanya.aphone.p212ui.course.CourseManageFooter;
import com.chaoxing.fanya.aphone.p212ui.course.CourseManageHeader;
import com.chaoxing.fanya.aphone.p212ui.course.InterfaceC7327k;
import com.chaoxing.fanya.aphone.p212ui.course.TeacherCourseDataActivity;
import com.chaoxing.fanya.aphone.p212ui.course.TeacherCourseKnowledgeActivity;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.fanya.common.model.CourseSetting;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.bean.CourseCloneJson;
import com.chaoxing.mobile.course.persistence.C11594o0;
import com.chaoxing.mobile.fanya.C12265d;
import com.chaoxing.mobile.fanya.CourseAuthority;
import com.chaoxing.mobile.fanya.CourseManageItem;
import com.chaoxing.mobile.fanya.CourseTeacher;
import com.chaoxing.mobile.fanya.model.CourseSync;
import com.chaoxing.mobile.fanya.model.HeaderItem;
import com.chaoxing.mobile.fanya.model.TeacherCourseManageResponse;
import com.chaoxing.mobile.fanya.p229ui.CourseManageAdapter;
import com.chaoxing.mobile.fanya.persistence.C12315i;
import com.chaoxing.mobile.fanya.view.TeacherCourseHeader;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.group.branch.C14125v;
import com.chaoxing.mobile.notify.p239ui.NoticeListFragment;
import com.chaoxing.mobile.resource.C21097f;
import com.chaoxing.mobile.resource.p246ui.CreateCourseActivity;
import com.chaoxing.mobile.study.course.AbstractC22114a;
import com.chaoxing.mobile.study.course.InterfaceC22118e;
import com.chaoxing.mobile.study.model.Data;
import com.chaoxing.mobile.study.util.C22674c;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppCommonViewer;
import com.chaoxing.mobile.widget.C23401b;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.webkit.WebLink;
import com.fanzhou.C25727R;
import com.fanzhou.loader.DataParser;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import cu.C32300a;
import de.C32518b;
import de.C32535s;
import ge.AbstractC33340c;
import ge.C33346i;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import m30.C37624f;
import m30.C37625g;
import m30.C37627i;
import m30.InterfaceC37621c;
import m30.InterfaceC37623e;
import m30.InterfaceC37626h;
import ml.C37768e;
import okhttp3.ResponseBody;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p047bk.C2986a;
import p1063wv.C41243d;
import p684jg.C35143b;
import p746lm.C37477c;
import p746lm.InterfaceC37478d;
import p770mj.C37762k;
import p963tb.C40267b;
import p983ub.C40492a;
import retrofit2.C39533e0;
import retrofit2.InterfaceC39530d;
import retrofit2.InterfaceC39534f;
import tf.C40279a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
@Deprecated
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TeacherCourseMangeActivity extends BaseActivity {

    /* renamed from: A */
    public static final int f44976A = 0;

    /* renamed from: B */
    public static final int f44977B = 34960;

    /* renamed from: C */
    public static final int f44978C = 34961;

    /* renamed from: D */
    public static final int f44979D = 34962;

    /* renamed from: E */
    public static final int f44980E = 34963;

    /* renamed from: z */
    public static final int f44981z = 1;

    /* renamed from: a */
    public CToolbar f44982a;

    /* renamed from: b */
    public SwipeRecyclerView f44983b;

    /* renamed from: c */
    public View f44984c;

    /* renamed from: d */
    public Course f44985d;

    /* renamed from: e */
    public Clazz f44986e;

    /* renamed from: g */
    public CourseManageAdapter f44988g;

    /* renamed from: h */
    public CourseCloneJson f44989h;

    /* renamed from: i */
    public CourseManageHeader f44990i;

    /* renamed from: j */
    public TeacherCourseHeader f44991j;

    /* renamed from: k */
    public CourseManageFooter f44992k;

    /* renamed from: l */
    public CourseAuthority f44993l;

    /* renamed from: m */
    public int f44994m;

    /* renamed from: f */
    public List<CourseManageItem> f44987f = new ArrayList();

    /* renamed from: n */
    public int f44995n = -1;

    /* renamed from: o */
    public TeacherCourseHeader.InterfaceC13259e f44996o = new C13128n0();

    /* renamed from: p */
    public InterfaceC7327k f44997p = new C13101a();

    /* renamed from: q */
    public CourseManageHeader.InterfaceC7067h f44998q = new C13125m();

    /* renamed from: r */
    public InterfaceC37623e f44999r = new C13129o();

    /* renamed from: s */
    public CourseManageAdapter.InterfaceC12748k f45000s = new C13135r();

    /* renamed from: t */
    public InterfaceC37626h f45001t = new C13143x();

    /* renamed from: u */
    public Paint f45002u = new Paint();

    /* renamed from: v */
    public InterfaceC37621c f45003v = new C13144y();

    /* renamed from: w */
    public C40279a.h f45004w = new C13145z();

    /* renamed from: x */
    public C23401b.d f45005x = new C13102a0();

    /* renamed from: y */
    public CToolbar.InterfaceC8173c f45006y = new C13126m0();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherCourseMangeActivity$a */
    public class C13101a implements InterfaceC7327k {
        public C13101a() {
        }

        @Override // com.chaoxing.fanya.aphone.p212ui.course.InterfaceC7327k
        /* renamed from: a */
        public void mo27231a() {
            if (TeacherCourseMangeActivity.this.f44985d.role == 1) {
                TeacherCourseMangeActivity.this.m50592l8();
            }
        }

        @Override // com.chaoxing.fanya.aphone.p212ui.course.InterfaceC7327k
        /* renamed from: b */
        public void mo27232b() {
            TeacherCourseMangeActivity.this.m50667o8();
        }

        @Override // com.chaoxing.fanya.aphone.p212ui.course.InterfaceC7327k
        /* renamed from: c */
        public void mo27233c(CompoundButton buttonView, boolean isChecked) {
            TeacherCourseMangeActivity.this.m50625G6(isChecked);
        }

        @Override // com.chaoxing.fanya.aphone.p212ui.course.InterfaceC7327k
        /* renamed from: d */
        public void mo27234d() {
            TeacherCourseMangeActivity teacherCourseMangeActivity = TeacherCourseMangeActivity.this;
            CourseTeacherListActivity.m49434x5(teacherCourseMangeActivity, teacherCourseMangeActivity.f44985d);
        }

        @Override // com.chaoxing.fanya.aphone.p212ui.course.InterfaceC7327k
        /* renamed from: e */
        public void mo27235e(CompoundButton buttonView, boolean isChecked) {
            TeacherCourseMangeActivity.this.m50618C6(isChecked);
        }

        @Override // com.chaoxing.fanya.aphone.p212ui.course.InterfaceC7327k
        /* renamed from: f */
        public void mo27236f() {
            TeacherCourseMangeActivity teacherCourseMangeActivity = TeacherCourseMangeActivity.this;
            CourseClazzListActivity.m49298H5(teacherCourseMangeActivity, teacherCourseMangeActivity.f44985d.f23564id, TeacherCourseMangeActivity.this.f44985d.role, TeacherCourseMangeActivity.f44980E);
        }

        @Override // com.chaoxing.fanya.aphone.p212ui.course.InterfaceC7327k
        /* renamed from: g */
        public void mo27237g(CompoundButton buttonView, boolean isChecked) {
            TeacherCourseMangeActivity.this.m50619D6(isChecked);
        }

        @Override // com.chaoxing.fanya.aphone.p212ui.course.InterfaceC7327k
        /* renamed from: h */
        public void mo27238h() {
            C32300a.m131644a().m131646b().mo4595a(TeacherCourseMangeActivity.this, new WebLink().setUrl(C37477c.m154046l(TeacherCourseMangeActivity.this.f44985d.f23564id)));
        }

        @Override // com.chaoxing.fanya.aphone.p212ui.course.InterfaceC7327k
        /* renamed from: i */
        public void mo27239i() {
            TeacherCourseMangeActivity.this.m50640Q7();
        }

        @Override // com.chaoxing.fanya.aphone.p212ui.course.InterfaceC7327k
        /* renamed from: j */
        public void mo27240j() {
            C32300a.m131644a().m131646b().mo4595a(TeacherCourseMangeActivity.this, new WebLink().setUrl(C37477c.m154045k(TeacherCourseMangeActivity.this.f44985d.f23564id)));
        }

        @Override // com.chaoxing.fanya.aphone.p212ui.course.InterfaceC7327k
        /* renamed from: k */
        public void mo27241k() {
            if (TeacherCourseMangeActivity.this.f44985d.clazzList == null || TeacherCourseMangeActivity.this.f44985d.clazzList.isEmpty()) {
                return;
            }
            TeacherCourseMangeActivity.this.m50626G7();
        }

        @Override // com.chaoxing.fanya.aphone.p212ui.course.InterfaceC7327k
        /* renamed from: l */
        public void mo27242l() {
            TeacherCourseMangeActivity.this.m50590k8();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherCourseMangeActivity$a0 */
    public class C13102a0 implements C23401b.d {
        public C13102a0() {
        }

        @Override // com.chaoxing.mobile.widget.C23401b.d
        public void onClickItem(String item) {
            if (C26117w.m106852d(item, TeacherCourseMangeActivity.this.getString(C8207R.string.course_clone_self))) {
                TeacherCourseMangeActivity.this.m50562U6();
                return;
            }
            if (C26117w.m106852d(item, TeacherCourseMangeActivity.this.getString(C8207R.string.course_clone_other))) {
                TeacherCourseMangeActivity.this.m50559T6();
            } else if (C26117w.m106852d(item, TeacherCourseMangeActivity.this.getString(C8207R.string.course_task_publish_to_student))) {
                TeacherCourseMangeActivity.this.m50623F6(1);
            } else if (C26117w.m106852d(item, TeacherCourseMangeActivity.this.getString(C8207R.string.course_task_publish_qr_code))) {
                TeacherCourseMangeActivity.this.m50623F6(2);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherCourseMangeActivity$b */
    public class C13103b implements Observer<C32518b<Result>> {

        /* renamed from: a */
        public final /* synthetic */ int f45009a;

        public C13103b(final int val$status) {
            this.f45009a = val$status;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> apiResponse) {
            if (apiResponse.m132375f()) {
                TeacherCourseMangeActivity.this.f44984c.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                TeacherCourseMangeActivity.this.f44984c.setVisibility(8);
                TeacherCourseMangeActivity.this.m50663j7(apiResponse.f125855c, this.f45009a);
            } else if (apiResponse.m132373d()) {
                TeacherCourseMangeActivity.this.f44984c.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherCourseMangeActivity$b0 */
    public class C13104b0 implements Observer<C32518b<Result>> {

        /* renamed from: a */
        public final /* synthetic */ int f45011a;

        public C13104b0(final int val$activityTranMode) {
            this.f45011a = val$activityTranMode;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> apiResponse) {
            if (apiResponse.m132375f()) {
                TeacherCourseMangeActivity.this.f44984c.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                TeacherCourseMangeActivity.this.f44984c.setVisibility(8);
                TeacherCourseMangeActivity.this.m50647Y6(apiResponse.f125855c, this.f45011a);
            } else if (apiResponse.m132373d()) {
                TeacherCourseMangeActivity.this.f44984c.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherCourseMangeActivity$c */
    public class C13105c extends AbstractC22114a<Result> {
        public C13105c(AppCompatActivity activity, InterfaceC22118e callback) {
            super(activity, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Result mo25639c(String json) throws IOException {
            Result result = new Result();
            result.setRawData(json);
            DataParser.parseResultStatus(TeacherCourseMangeActivity.this, result);
            return result;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherCourseMangeActivity$c0 */
    public class C13106c0 extends AbstractC22114a<Result> {
        public C13106c0(AppCompatActivity activity, InterfaceC22118e callback) {
            super(activity, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Result mo25639c(String json) throws IOException {
            Result result = new Result();
            result.setRawData(json);
            TeacherCourseMangeActivity.this.m50654e8(result);
            return result;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherCourseMangeActivity$d */
    public class C13107d implements Observer<C32518b<Result>> {

        /* renamed from: a */
        public final /* synthetic */ int f45015a;

        public C13107d(final int val$status) {
            this.f45015a = val$status;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> apiResponse) {
            if (apiResponse.m132375f()) {
                TeacherCourseMangeActivity.this.f44984c.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                TeacherCourseMangeActivity.this.f44984c.setVisibility(8);
                TeacherCourseMangeActivity.this.m50644W6(apiResponse.f125855c, this.f45015a);
            } else if (apiResponse.m132373d()) {
                TeacherCourseMangeActivity.this.f44984c.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherCourseMangeActivity$d0 */
    public class DialogInterfaceOnClickListenerC13108d0 implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC13108d0() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
            TeacherCourseMangeActivity.this.m50632L6();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherCourseMangeActivity$e */
    public class C13109e extends AbstractC22114a<Result> {
        public C13109e(AppCompatActivity activity, InterfaceC22118e callback) {
            super(activity, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Result mo25639c(String json) throws IOException {
            Result result = new Result();
            result.setRawData(json);
            TeacherCourseMangeActivity.this.m50643V7(result);
            return result;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherCourseMangeActivity$e0 */
    public class DialogInterfaceOnClickListenerC13110e0 implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC13110e0() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherCourseMangeActivity$f */
    public class C13111f implements Observer<C32518b<Result>> {
        public C13111f() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> apiResponse) {
            if (apiResponse.m132375f()) {
                TeacherCourseMangeActivity.this.f44984c.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                TeacherCourseMangeActivity.this.f44984c.setVisibility(8);
                TeacherCourseMangeActivity.this.m50664k7(apiResponse.f125855c);
            } else if (apiResponse.m132373d()) {
                TeacherCourseMangeActivity.this.f44984c.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherCourseMangeActivity$f0 */
    public class C13112f0 implements Observer<C32518b<Result>> {
        public C13112f0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> apiResponse) {
            if (apiResponse.m132375f()) {
                TeacherCourseMangeActivity.this.f44984c.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                TeacherCourseMangeActivity.this.f44984c.setVisibility(8);
                TeacherCourseMangeActivity.this.m50657g7(apiResponse.f125855c);
            } else if (apiResponse.m132373d()) {
                TeacherCourseMangeActivity.this.f44984c.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherCourseMangeActivity$g */
    public class C13113g extends AbstractC22114a<Result> {
        public C13113g(AppCompatActivity activity, InterfaceC22118e callback) {
            super(activity, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Result mo25639c(String json) throws IOException {
            Result result = new Result();
            result.setRawData(json);
            TeacherCourseMangeActivity.this.m50649Z7(result);
            return result;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherCourseMangeActivity$g0 */
    public class C13114g0 extends C2815a<List<CourseAuthority>> {
        public C13114g0() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherCourseMangeActivity$h */
    public class C13115h implements Observer<C32518b<Result>> {
        public C13115h() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> apiResponse) {
            if (apiResponse.m132375f()) {
                TeacherCourseMangeActivity.this.f44984c.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                TeacherCourseMangeActivity.this.f44984c.setVisibility(8);
                TeacherCourseMangeActivity.this.m50653e7(apiResponse.f125855c);
            } else if (apiResponse.m132373d()) {
                TeacherCourseMangeActivity.this.f44984c.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherCourseMangeActivity$h0 */
    public class C13116h0 extends AbstractC22114a<Result> {
        public C13116h0(AppCompatActivity activity, InterfaceC22118e callback) {
            super(activity, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Result mo25639c(String json) throws IOException {
            Result result = new Result();
            result.setRawData(json);
            TeacherCourseMangeActivity.this.m50652d8(result);
            return result;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherCourseMangeActivity$i */
    public class C13117i extends AbstractC22114a<Result> {
        public C13117i(AppCompatActivity activity, InterfaceC22118e callback) {
            super(activity, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Result mo25639c(String json) throws IOException {
            Result result = new Result();
            result.setRawData(json);
            TeacherCourseMangeActivity.this.m50646X7(result);
            return result;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherCourseMangeActivity$i0 */
    public class C13118i0 implements Observer<C32518b<Result>> {
        public C13118i0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> apiResponse) {
            if (apiResponse.m132375f()) {
                TeacherCourseMangeActivity.this.f44984c.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                TeacherCourseMangeActivity.this.f44984c.setVisibility(8);
                TeacherCourseMangeActivity.this.m50648Z6(apiResponse.f125855c);
            } else if (apiResponse.m132373d()) {
                TeacherCourseMangeActivity.this.f44984c.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherCourseMangeActivity$j */
    public class C13119j implements Observer<C32518b<Result>> {

        /* renamed from: a */
        public final /* synthetic */ int f45028a;

        public C13119j(final int val$status) {
            this.f45028a = val$status;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> apiResponse) {
            if (apiResponse.m132375f()) {
                TeacherCourseMangeActivity.this.f44984c.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                TeacherCourseMangeActivity.this.f44984c.setVisibility(8);
                TeacherCourseMangeActivity.this.m50661i7(apiResponse.f125855c, this.f45028a);
            } else if (apiResponse.m132373d()) {
                TeacherCourseMangeActivity.this.f44984c.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherCourseMangeActivity$j0 */
    public class C13120j0 extends AbstractC22114a<Result> {
        public C13120j0(AppCompatActivity activity, InterfaceC22118e callback) {
            super(activity, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Result mo25639c(String json) throws IOException {
            Result result = new Result();
            result.setRawData(json);
            TeacherCourseMangeActivity.this.m50654e8(result);
            return result;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherCourseMangeActivity$k */
    public class C13121k implements Observer<CourseAuthority> {
        public C13121k() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable CourseAuthority courseAuthority) {
            TeacherCourseMangeActivity.this.m50565V6(courseAuthority);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherCourseMangeActivity$k0 */
    public class C13122k0 implements Observer<C32518b<TeacherCourseManageResponse>> {
        public C13122k0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TeacherCourseManageResponse> apiResponse) {
            if (apiResponse.m132375f()) {
                TeacherCourseMangeActivity.this.f44984c.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                TeacherCourseMangeActivity.this.f44984c.setVisibility(8);
                TeacherCourseManageResponse teacherCourseManageResponse = apiResponse.f125855c;
                if (teacherCourseManageResponse != null && teacherCourseManageResponse.getResult() == 1) {
                    TeacherCourseMangeActivity.this.m50645X6(apiResponse.f125855c);
                    return;
                }
                return;
            }
            if (apiResponse.m132373d()) {
                TeacherCourseMangeActivity.this.f44984c.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherCourseMangeActivity$l */
    public class C13123l extends AbstractC22114a<Result> {
        public C13123l(AppCompatActivity activity, InterfaceC22118e callback) {
            super(activity, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Result mo25639c(String json) throws IOException {
            Result result = new Result();
            result.setRawData(json);
            TeacherCourseMangeActivity.this.m50646X7(result);
            return result;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherCourseMangeActivity$l0 */
    public class C13124l0 extends AbstractC33340c<TeacherCourseManageResponse> {
        public C13124l0() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public TeacherCourseManageResponse mo879a(ResponseBody responseBody) throws IOException {
            return (TeacherCourseManageResponse) C41243d.m166798a().m107935r(responseBody.string(), TeacherCourseManageResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherCourseMangeActivity$m */
    public class C13125m implements CourseManageHeader.InterfaceC7067h {
        public C13125m() {
        }

        @Override // com.chaoxing.fanya.aphone.p212ui.course.CourseManageHeader.InterfaceC7067h
        /* renamed from: a */
        public void mo26154a() {
            TeacherCourseMangeActivity.this.m50637O7();
        }

        @Override // com.chaoxing.fanya.aphone.p212ui.course.CourseManageHeader.InterfaceC7067h
        /* renamed from: b */
        public void mo26155b() {
            if (TeacherCourseMangeActivity.this.f44993l == null || TeacherCourseMangeActivity.this.f44993l.getCourseset() != 0) {
                TeacherCourseMangeActivity.this.m50635N6();
            } else {
                TeacherCourseMangeActivity teacherCourseMangeActivity = TeacherCourseMangeActivity.this;
                C6518a.m23606k(teacherCourseMangeActivity, teacherCourseMangeActivity.getString(C8207R.string.no_permission)).m23623s();
            }
        }

        @Override // com.chaoxing.fanya.aphone.p212ui.course.CourseManageHeader.InterfaceC7067h
        /* renamed from: c */
        public void mo26156c() {
            TeacherCourseMangeActivity.this.m50638P6();
        }

        @Override // com.chaoxing.fanya.aphone.p212ui.course.CourseManageHeader.InterfaceC7067h
        /* renamed from: d */
        public void mo26157d() {
            TeacherCourseMangeActivity.this.m50642T7();
        }

        @Override // com.chaoxing.fanya.aphone.p212ui.course.CourseManageHeader.InterfaceC7067h
        /* renamed from: e */
        public void mo26158e() {
            TeacherCourseMangeActivity.this.m50624F7();
        }

        @Override // com.chaoxing.fanya.aphone.p212ui.course.CourseManageHeader.InterfaceC7067h
        /* renamed from: f */
        public void mo26159f() {
            mo26159f();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherCourseMangeActivity$m0 */
    public class C13126m0 implements CToolbar.InterfaceC8173c {
        public C13126m0() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View view) {
            if (view == TeacherCourseMangeActivity.this.f44982a.getLeftAction()) {
                TeacherCourseMangeActivity.this.onBackPressed();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherCourseMangeActivity$n */
    public class C13127n implements Observer<C32518b<String>> {
        public C13127n() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<String> apiResponse) {
            if (apiResponse.m132375f()) {
                TeacherCourseMangeActivity.this.f44984c.setVisibility(8);
                return;
            }
            if (apiResponse.m132376g()) {
                TeacherCourseMangeActivity.this.f44984c.setVisibility(8);
                TeacherCourseMangeActivity.this.m50634M7(apiResponse.f125855c);
            } else if (apiResponse.m132373d()) {
                TeacherCourseMangeActivity.this.f44984c.setVisibility(8);
                C6518a.m23606k(TeacherCourseMangeActivity.this, apiResponse.f125856d.getMessage()).m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherCourseMangeActivity$n0 */
    public class C13128n0 implements TeacherCourseHeader.InterfaceC13259e {
        public C13128n0() {
        }

        @Override // com.chaoxing.mobile.fanya.view.TeacherCourseHeader.InterfaceC13259e
        /* renamed from: d */
        public void mo50698d(HeaderItem item) throws Resources.NotFoundException {
            TeacherCourseMangeActivity.this.m50629J7(item);
        }

        @Override // com.chaoxing.mobile.fanya.view.TeacherCourseHeader.InterfaceC13259e
        /* renamed from: a */
        public void mo50695a() {
        }

        @Override // com.chaoxing.mobile.fanya.view.TeacherCourseHeader.InterfaceC13259e
        /* renamed from: b */
        public void mo50696b() {
        }

        @Override // com.chaoxing.mobile.fanya.view.TeacherCourseHeader.InterfaceC13259e
        /* renamed from: c */
        public void mo50697c() {
        }

        @Override // com.chaoxing.mobile.fanya.view.TeacherCourseHeader.InterfaceC13259e
        /* renamed from: e */
        public void mo50699e(RadioGroup group, int checkedId) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherCourseMangeActivity$o */
    public class C13129o implements InterfaceC37623e {
        public C13129o() {
        }

        @Override // m30.InterfaceC37623e
        /* renamed from: a7 */
        public void mo23861a7(C37625g menuBridge, int position) {
            if (CommonUtils.isFastClick()) {
                return;
            }
            int iM154651c = menuBridge.m154651c();
            CourseManageItem courseManageItemM49347o = TeacherCourseMangeActivity.this.f44988g.m49347o(position);
            if (iM154651c == 0) {
                TeacherCourseMangeActivity.this.m50563U7(courseManageItemM49347o);
                menuBridge.m154649a();
            } else {
                TeacherCourseMangeActivity.this.m50594m8(courseManageItemM49347o);
                menuBridge.m154649a();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherCourseMangeActivity$o0 */
    public class C13130o0 implements Observer<C32518b<Result>> {
        public C13130o0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> apiResponse) {
            String str;
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    Result result = apiResponse.f125855c;
                    if (result != null && result.getStatus() == 1) {
                        TeacherCourseMangeActivity teacherCourseMangeActivity = TeacherCourseMangeActivity.this;
                        String str2 = teacherCourseMangeActivity.f44985d.bbsid;
                        if (TeacherCourseMangeActivity.this.f44986e == null) {
                            str = null;
                        } else {
                            str = TeacherCourseMangeActivity.this.f44986e.f23564id;
                        }
                        teacherCourseMangeActivity.m50628I7(str2, str, -1);
                        return;
                    }
                    return;
                }
                apiResponse.m132373d();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherCourseMangeActivity$p */
    public class DialogInterfaceOnClickListenerC13131p implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CourseManageItem f45041a;

        public DialogInterfaceOnClickListenerC13131p(final CourseManageItem val$item) {
            this.f45041a = val$item;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
            TeacherCourseMangeActivity.this.m50549M6(this.f45041a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherCourseMangeActivity$p0 */
    public class C13132p0 extends AbstractC22114a<Result> {
        public C13132p0(AppCompatActivity activity, InterfaceC22118e callback) {
            super(activity, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Result mo25639c(String json) throws IOException {
            Result result = new Result();
            result.setRawData(json);
            DataParser.parseResultStatus(TeacherCourseMangeActivity.this, result);
            return result;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherCourseMangeActivity$q */
    public class DialogInterfaceOnClickListenerC13133q implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC13133q() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherCourseMangeActivity$q0 */
    public class C13134q0 implements InterfaceC39534f<String> {
        public C13134q0() {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<String> call, C39533e0<String> response) {
            try {
                if (response.m160417g()) {
                    JSONObject jSONObject = new JSONObject(response.m160413a());
                    int i11 = jSONObject.getInt("result");
                    int i12 = jSONObject.getJSONObject("data").getInt("allCount");
                    if (i11 == 1) {
                        if (i12 == 0) {
                            C6934g c6934gM25647g = C6934g.m25647g();
                            TeacherCourseMangeActivity teacherCourseMangeActivity = TeacherCourseMangeActivity.this;
                            c6934gM25647g.m25655H(teacherCourseMangeActivity, teacherCourseMangeActivity.f44985d.f23564id, TeacherCourseMangeActivity.this.f44985d.name, TeacherCourseMangeActivity.this.f44985d.isMirror, TeacherCourseMangeActivity.this.f44985d.clazzList);
                            return;
                        }
                        Bundle bundle = new Bundle();
                        bundle.putString("kw", "");
                        bundle.putString("courseId", TeacherCourseMangeActivity.this.f44985d.f23564id);
                        bundle.putString("courseName", TeacherCourseMangeActivity.this.f44985d.name);
                        bundle.putSerializable("clazzList", TeacherCourseMangeActivity.this.f44985d.clazzList);
                        bundle.putSerializable("isMirror", Integer.valueOf(TeacherCourseMangeActivity.this.f44985d.isMirror));
                        C8107h.m31046a(TeacherCourseMangeActivity.this, NoticeListFragment.class, bundle);
                    }
                }
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<String> call, Throwable t11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherCourseMangeActivity$r */
    public class C13135r implements CourseManageAdapter.InterfaceC12748k {
        public C13135r() {
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.CourseManageAdapter.InterfaceC12748k
        /* renamed from: a */
        public void mo49360a(CourseManageItem item) {
            TeacherCourseMangeActivity.this.m50539B6(item);
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.CourseManageAdapter.InterfaceC12748k
        /* renamed from: b */
        public void mo49361b(boolean checked) {
            TeacherCourseMangeActivity.this.m50669p8(checked);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherCourseMangeActivity$r0 */
    public class C13136r0 implements Observer<C32518b<Data<Course>>> {
        public C13136r0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Data<Course>> apiResponse) {
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    Data<Course> data = apiResponse.f125855c;
                    if (data != null && data.getResult() == 1) {
                        Course course = (Course) apiResponse.f125855c.getData();
                        course.isMirror = TeacherCourseMangeActivity.this.f44985d.isMirror;
                        course.fid = TeacherCourseMangeActivity.this.f44985d.fid;
                        TeacherCourseMangeActivity.this.f44985d = course;
                        TeacherCourseMangeActivity.this.f44992k.setCourse(TeacherCourseMangeActivity.this.f44985d);
                        return;
                    }
                    return;
                }
                apiResponse.m132373d();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherCourseMangeActivity$s */
    public class C13137s implements Observer<C32518b<Result>> {

        /* renamed from: a */
        public final /* synthetic */ boolean f45048a;

        public C13137s(final boolean val$checked) {
            this.f45048a = val$checked;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> apiResponse) {
            if (apiResponse.m132375f()) {
                TeacherCourseMangeActivity.this.f44984c.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                TeacherCourseMangeActivity.this.f44984c.setVisibility(8);
                TeacherCourseMangeActivity.this.m50650c7(apiResponse.f125855c, this.f45048a);
            } else if (apiResponse.m132373d()) {
                TeacherCourseMangeActivity.this.f44984c.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherCourseMangeActivity$s0 */
    public class C13138s0 implements InterfaceC22118e {
        public C13138s0() {
        }

        @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
        /* renamed from: a */
        public void mo25642a() {
            TeacherCourseMangeActivity.this.m50552Q6();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherCourseMangeActivity$t */
    public class C13139t extends AbstractC22114a<Result> {
        public C13139t(AppCompatActivity activity, InterfaceC22118e callback) {
            super(activity, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Result mo25639c(String json) throws IOException {
            Result result = new Result();
            result.setRawData(json);
            TeacherCourseMangeActivity.this.m50656f8(result);
            return result;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherCourseMangeActivity$u */
    public class C13140u implements Observer<C32518b<Result>> {
        public C13140u() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> apiResponse) {
            if (apiResponse.m132375f()) {
                TeacherCourseMangeActivity.this.f44984c.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                TeacherCourseMangeActivity.this.f44984c.setVisibility(8);
                TeacherCourseMangeActivity.this.m50659h7(apiResponse.f125855c);
            } else if (apiResponse.m132373d()) {
                TeacherCourseMangeActivity.this.f44984c.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherCourseMangeActivity$v */
    public class C13141v implements InterfaceC22118e {
        public C13141v() {
        }

        @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
        /* renamed from: a */
        public void mo25642a() {
            TeacherCourseMangeActivity.this.m50554R6();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherCourseMangeActivity$w */
    public class C13142w extends AbstractC22114a<Result> {
        public C13142w(AppCompatActivity activity, InterfaceC22118e callback) {
            super(activity, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Result mo25639c(String json) throws IOException {
            Result result = new Result();
            result.setRawData(json);
            TeacherCourseMangeActivity.this.m50658g8(result);
            return result;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherCourseMangeActivity$x */
    public class C13143x implements InterfaceC37626h {
        public C13143x() {
        }

        @Override // m30.InterfaceC37626h
        /* renamed from: a */
        public void mo23860a(C37624f swipeLeftMenu, C37624f swipeRightMenu, int position) {
            if (TeacherCourseMangeActivity.this.f44988g.getItemViewType(position) == CourseManageAdapter.ItemType.ITEM_TYPE_COURSE_TEACHER.ordinal()) {
                if (TeacherCourseMangeActivity.this.f44993l == null || TeacherCourseMangeActivity.this.f44993l.getCourseset() == 1) {
                    TeacherCourseMangeActivity teacherCourseMangeActivity = TeacherCourseMangeActivity.this;
                    swipeRightMenu.m154641a(teacherCourseMangeActivity.m50555S6(teacherCourseMangeActivity.getString(C8207R.string.common_setting), TeacherCourseMangeActivity.this.getResources().getColor(C8207R.color.common_stick)));
                    TeacherCourseMangeActivity teacherCourseMangeActivity2 = TeacherCourseMangeActivity.this;
                    swipeRightMenu.m154641a(teacherCourseMangeActivity2.m50555S6(teacherCourseMangeActivity2.getString(C8207R.string.delete_resource), TeacherCourseMangeActivity.this.getResources().getColor(C8207R.color.common_delete)));
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherCourseMangeActivity$y */
    public class C13144y implements InterfaceC37621c {
        public C13144y() {
        }

        @Override // m30.InterfaceC37621c
        /* renamed from: a */
        public void mo20919a(View itemView, int position) {
            if (!CommonUtils.isFastClick()) {
                CourseManageItem courseManageItem = (CourseManageItem) TeacherCourseMangeActivity.this.f44987f.get(position);
                if (courseManageItem.getType() == 17920) {
                    if (TeacherCourseMangeActivity.this.f44993l == null || TeacherCourseMangeActivity.this.f44993l.getCourseset() != 0) {
                        TeacherCourseMangeActivity.this.m50635N6();
                        return;
                    } else {
                        TeacherCourseMangeActivity teacherCourseMangeActivity = TeacherCourseMangeActivity.this;
                        C6518a.m23606k(teacherCourseMangeActivity, teacherCourseMangeActivity.getString(C8207R.string.no_permission)).m23623s();
                        return;
                    }
                }
                if (courseManageItem.getType() == 17921) {
                    TeacherCourseMangeActivity.this.m50638P6();
                    return;
                }
                if (courseManageItem.getType() == 17925) {
                    TeacherCourseMangeActivity.this.m50556S7(courseManageItem);
                    return;
                }
                if (courseManageItem.getType() == 17924) {
                    if (TeacherCourseMangeActivity.this.f44985d.role == 1) {
                        TeacherCourseMangeActivity.this.m50592l8();
                    }
                } else if (courseManageItem.getType() == 17927) {
                    TeacherCourseMangeActivity.this.m50590k8();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherCourseMangeActivity$z */
    public class C13145z implements C40279a.h {
        public C13145z() {
        }

        @Override // tf.C40279a.h
        /* renamed from: a */
        public void mo26404a(String item) {
            if (C26117w.m106852d(item, TeacherCourseMangeActivity.this.getString(C8207R.string.course_clone_self))) {
                TeacherCourseMangeActivity.this.m50562U6();
                return;
            }
            if (C26117w.m106852d(item, TeacherCourseMangeActivity.this.getString(C8207R.string.course_clone_other))) {
                TeacherCourseMangeActivity.this.m50559T6();
            } else if (C26117w.m106852d(item, TeacherCourseMangeActivity.this.getString(C8207R.string.course_task_publish_to_student))) {
                TeacherCourseMangeActivity.this.m50623F6(1);
            } else if (C26117w.m106852d(item, TeacherCourseMangeActivity.this.getString(C8207R.string.course_task_publish_qr_code))) {
                TeacherCourseMangeActivity.this.m50623F6(2);
            }
        }

        @Override // tf.C40279a.h
        public void onCancel() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: B6 */
    public void m50539B6(CourseManageItem item) {
        Bundle bundle = new Bundle();
        bundle.putString("courseId", this.f44985d.f23564id);
        bundle.putString("classId", "");
        if (item.getType() == 17922) {
            bundle.putInt("memberType", 1);
        } else if (item.getType() == 17923) {
            bundle.putInt("memberType", 2);
        }
        bundle.putBoolean("needVerification", false);
        bundle.putString("title", getResources().getString(C8207R.string.pcenter_notes_group_new_member));
        Intent intent = new Intent(this, (Class<?>) AddStudentActivity.class);
        intent.putExtra("args", bundle);
        startActivityForResult(intent, f44979D);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: S6 */
    public C37627i m50555S6(String menu, int backgroundColor) {
        this.f45002u.setTextSize(C6514d.m23595d(this, 16.0f));
        return new C37627i(this).m154664m(backgroundColor).m154670s(menu).m154672u(-1).m154674w(16).m154677z((int) (((int) this.f45002u.measureText(menu)) + C6514d.m23592a(this, 24.0f))).m154666o(-1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: T6 */
    public void m50559T6() {
        C13449m.m51833W(this, this.f44985d, this.f44989h, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: U6 */
    public void m50562U6() {
        Intent intent = new Intent(this, (Class<?>) CreateCourseActivity.class);
        Bundle bundle = new Bundle();
        bundle.putInt("mode", 30723);
        bundle.putParcelable("course", this.f44985d);
        bundle.putParcelable("cloneData", this.f44989h);
        intent.putExtras(bundle);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: V6 */
    public void m50565V6(CourseAuthority courseAuthority) {
        this.f44993l = courseAuthority;
        m50662i8();
    }

    private void initView() {
        CToolbar cToolbar = (CToolbar) findViewById(C8207R.id.title_bar);
        this.f44982a = cToolbar;
        cToolbar.setOnActionClickListener(this.f45006y);
        this.f44982a.getTitleView().setText(getResources().getString(C8207R.string.title_course_manage));
        View viewFindViewById = findViewById(C8207R.id.loading_view);
        this.f44984c = viewFindViewById;
        viewFindViewById.setVisibility(8);
        m50666o7();
        m50668p7();
        m50665m7();
        SwipeRecyclerView swipeRecyclerView = (SwipeRecyclerView) findViewById(C8207R.id.rv_course_manage);
        this.f44983b = swipeRecyclerView;
        swipeRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        this.f44983b.setSwipeMenuCreator(this.f45001t);
        this.f44983b.setOnItemClickListener(this.f45003v);
        this.f44983b.setOnItemMenuClickListener(this.f44999r);
        this.f44983b.m131410c(this.f44990i);
        this.f44983b.m131410c(this.f44991j);
        this.f44983b.m131409b(this.f44992k);
        this.f44990i.setOnClickListener(this.f44998q);
        CourseManageAdapter courseManageAdapter = new CourseManageAdapter(this.f44987f, this);
        this.f44988g = courseManageAdapter;
        courseManageAdapter.m49346A(this.f45000s);
        this.f44988g.m49349q(this.f44985d);
        this.f44988g.m49351s(this.f44993l);
        this.f44983b.setAdapter(this.f44988g);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k8 */
    public void m50590k8() {
        C40279a c40279a = new C40279a();
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(Arrays.asList(getResources().getStringArray(C8207R.array.course_clone_menu)));
        c40279a.m163559i(this, arrayList);
        c40279a.m163574x(this.f45004w);
        c40279a.m163576z(getWindow().getDecorView());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l8 */
    public void m50592l8() {
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.m24858C(getResources().getString(C8207R.string.delete_course));
        customerDialog.m24869N(getString(C25727R.string.common_delete), new DialogInterfaceOnClickListenerC13108d0());
        customerDialog.m24864I(getString(C8207R.string.comment_cancle), new DialogInterfaceOnClickListenerC13110e0());
        customerDialog.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: m8 */
    public void m50594m8(final CourseManageItem item) {
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.m24858C(item.getCourseTeacher().getRole() == 1 ? getResources().getString(C8207R.string.delete_course_teacehr) : getResources().getString(C8207R.string.delete_course_assistant));
        customerDialog.m24869N(getString(C25727R.string.common_delete), new DialogInterfaceOnClickListenerC13131p(item));
        customerDialog.m24864I(getString(C8207R.string.comment_cancle), new DialogInterfaceOnClickListenerC13133q());
        customerDialog.show();
    }

    /* renamed from: C6 */
    public final void m50618C6(final boolean z11) {
        int i11 = !z11 ? 1 : 0;
        ((InterfaceC37478d) new C33346i().m135176k(new C13109e(this, new InterfaceC22118e() { // from class: com.chaoxing.mobile.fanya.ui.o1
            @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
            /* renamed from: a */
            public final void mo25642a() {
                this.f45267a.m50618C6(z11);
            }
        })).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154072F1(C40492a.m164838t3(this.f44985d.f23564id, i11)).observe(this, new C13107d(i11));
    }

    /* renamed from: D6 */
    public final void m50619D6(final boolean z11) {
        String strM164828r3 = C40492a.m164828r3(this.f44985d.f23564id, AccountManager.m97946E().m97969F().getPuid(), z11 ? 1 : 0);
        this.f44984c.setVisibility(0);
        ((InterfaceC37478d) new C33346i().m135176k(new C13123l(this, new InterfaceC22118e() { // from class: com.chaoxing.mobile.fanya.ui.s1
            @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
            /* renamed from: a */
            public final void mo25642a() {
                this.f45284a.m50619D6(z11);
            }
        })).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154072F1(strM164828r3).observe(this, new C13119j(z11 ? 1 : 0));
    }

    /* renamed from: E6 */
    public final void m50621E6() {
        Iterator<CourseManageItem> it = this.f44987f.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            CourseManageItem next = it.next();
            if (next.getType() == 17921) {
                next.setEmpty(false);
                break;
            }
        }
        this.f44988g.m49349q(this.f44985d);
        this.f44988g.notifyDataSetChanged();
    }

    /* renamed from: F6 */
    public final void m50623F6(final int activityTranMode) {
        if (activityTranMode == this.f44995n) {
            return;
        }
        ((InterfaceC37478d) new C33346i().m135176k(new C13106c0(this, new InterfaceC22118e() { // from class: com.chaoxing.mobile.fanya.ui.q1
            @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
            /* renamed from: a */
            public final void mo25642a() {
                this.f45277a.m50623F6(activityTranMode);
            }
        })).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154072F1(C40492a.m164833s3(this.f44985d.f23564id, activityTranMode)).observe(this, new C13104b0(activityTranMode));
    }

    /* renamed from: G6 */
    public final void m50625G6(final boolean z11) {
        ((InterfaceC37478d) new C33346i().m135176k(new C13105c(this, new InterfaceC22118e() { // from class: com.chaoxing.mobile.fanya.ui.p1
            @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
            /* renamed from: a */
            public final void mo25642a() {
                this.f45273a.m50625G6(z11);
            }
        })).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154072F1(C40492a.m164842u2(this.f44985d.f23564id, z11 ? 1 : 0)).observe(this, new C13103b(z11 ? 1 : 0));
    }

    /* renamed from: H6 */
    public final void m50627H6() {
        ((InterfaceC37478d) C32535s.m132434f(C2986a.f3180f).m160426g(InterfaceC37478d.class)).m154159l0("1", 10, "", "courseId" + this.f44985d.f23564id, 1, 10, AccountManager.m97946E().m97969F().getPuid()).observe(this, new C13127n());
    }

    /* renamed from: K6 */
    public final void m50630K6(final int position) {
        ((InterfaceC37478d) new C33346i().m135176k(new C13132p0(this, new InterfaceC22118e() { // from class: com.chaoxing.mobile.fanya.ui.n1
            @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
            /* renamed from: a */
            public final void mo25642a() {
                this.f45257a.m50630K6(position);
            }
        })).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154064D(C40492a.m164774h(this.f44985d.f23564id)).observe(this, new C13130o0());
    }

    /* renamed from: L6 */
    public final void m50632L6() {
        ((InterfaceC37478d) new C33346i().m135176k(new C13116h0(this, new InterfaceC22118e() { // from class: com.chaoxing.mobile.fanya.ui.v1
            @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
            /* renamed from: a */
            public final void mo25642a() {
                this.f45336a.m50632L6();
            }
        })).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154072F1(C21883s.m86957Z0(this.f44985d.f23564id, "", 0L, 0, "")).observe(this, new C13112f0());
    }

    /* renamed from: L7 */
    public final void m50633L7() {
        ArrayList<Clazz> arrayList = this.f44985d.clazzList;
        if (arrayList == null || arrayList.isEmpty()) {
            C6518a.m23606k(this, "请先新建班级").m23623s();
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("kw", "");
        C12265d.m47318b().m47322e("course", this.f44985d);
        bundle.putInt("isMirror", this.f44985d.isMirror);
        bundle.putString("fid", this.f44985d.fid);
        C8107h.m31046a(this, NoticeListFragment.class, bundle);
    }

    /* renamed from: M7 */
    public final void m50634M7(String data) {
        try {
            if (C26117w.m106867s(data)) {
                return;
            }
            JSONObject jSONObject = new JSONObject(data);
            try {
                if (jSONObject.getInt("result") != 1) {
                    String strOptString = jSONObject.optString("errorMsg");
                    if (C26117w.m106867s(strOptString)) {
                        C6518a.m23606k(this, "打开通知列表失败了").m23623s();
                        return;
                    } else {
                        C6518a.m23606k(this, strOptString).m23623s();
                        return;
                    }
                }
                if (jSONObject.getJSONObject("data").getInt("allCount") == 0) {
                    C6934g c6934gM25647g = C6934g.m25647g();
                    Course course = this.f44985d;
                    c6934gM25647g.m25655H(this, course.f23564id, course.name, course.isMirror, C6932e.m25622d(course));
                    return;
                }
                Intent intent = new Intent(this, (Class<?>) NoticeListFragment.class);
                Bundle bundle = new Bundle();
                bundle.putString("kw", "");
                bundle.putString("courseId", this.f44985d.f23564id);
                bundle.putString("courseName", this.f44985d.name);
                bundle.putSerializable("clazzList", C6932e.m25622d(this.f44985d));
                bundle.putSerializable("isMirror", Integer.valueOf(this.f44985d.isMirror));
                intent.putExtras(bundle);
                C8107h.m31046a(this, NoticeListFragment.class, bundle);
            } catch (JSONException e11) {
                e = e11;
                e.printStackTrace();
            }
        } catch (JSONException e12) {
            e = e12;
        }
    }

    /* renamed from: N6 */
    public final void m50635N6() {
        Intent intent = new Intent(this, (Class<?>) CreateCourseActivity.class);
        intent.putExtra("mode", 30722);
        intent.putExtra("course", (Parcelable) this.f44985d);
        startActivityForResult(intent, 34960);
    }

    /* renamed from: N7 */
    public final void m50636N7() {
        StringBuilder sb2;
        String str;
        if (this.f44985d.isMirror == 1) {
            sb2 = new StringBuilder();
            str = "fyjxcourseId";
        } else {
            sb2 = new StringBuilder();
            str = "courseId";
        }
        sb2.append(str);
        sb2.append(this.f44985d.f23564id);
        ((InterfaceC37478d) C32535s.m132431c(C2986a.f3180f).m160426g(InterfaceC37478d.class)).m154079I(C21883s.m87154m3(this, "1", 10, "", sb2.toString(), 1, 10)).mo160392i(new C13134q0());
    }

    /* renamed from: O7 */
    public final void m50637O7() {
        ArrayList<Clazz> arrayList = this.f44985d.clazzList;
        if (arrayList == null || arrayList.isEmpty()) {
            C6518a.m23606k(this, "请先新建班级").m23623s();
        } else {
            m50627H6();
        }
    }

    /* renamed from: P6 */
    public final void m50638P6() {
        Intent intent = new Intent(this, (Class<?>) EditCourseIntroduceActivity.class);
        intent.putExtra("course", (Parcelable) this.f44985d);
        intent.putExtra("courseAuthority", this.f44993l);
        startActivityForResult(intent, 34961);
    }

    /* renamed from: P7 */
    public final void m50639P7() {
        Intent intent = new Intent(this, (Class<?>) ClassPPTActivity.class);
        C12265d.m47318b().m47322e("course", this.f44985d);
        startActivity(intent);
    }

    /* renamed from: Q7 */
    public final void m50640Q7() {
        Intent intent = new Intent(this, (Class<?>) CreateCourseActivity.class);
        Bundle bundle = new Bundle();
        bundle.putInt("mode", CreateCourseActivity.f78421K);
        bundle.putParcelable("course", this.f44985d);
        intent.putExtras(bundle);
        startActivity(intent);
    }

    /* renamed from: R7 */
    public final void m50641R7() {
        Course course = this.f44985d;
        if (course.isMirror == 1) {
            C22674c.m90871b(this, "", C35143b.m139392q(course.f23564id, "", "t"));
            return;
        }
        Intent intent = new Intent(this, (Class<?>) TeacherCourseDataActivity.class);
        intent.putExtra("courseId", this.f44985d.f23564id);
        intent.putExtra(TeacherCourseDataActivity.f23045c, this.f44985d.mappingcourseid);
        intent.putExtra("courseName", this.f44985d.name);
        startActivity(intent);
    }

    /* renamed from: T7 */
    public final void m50642T7() {
        Intent intent = new Intent(this, (Class<?>) TeacherCourseDataActivity.class);
        intent.putExtra("courseId", this.f44985d.f23564id);
        intent.putExtra("courseName", this.f44985d.name);
        startActivity(intent);
    }

    /* renamed from: c8 */
    public final List<CourseAuthority> m50651c8(String rawData) {
        ArrayList arrayList = new ArrayList();
        if (!C26117w.m106865q(rawData)) {
            try {
                JSONArray jSONArrayOptJSONArray = new JSONObject(rawData).optJSONArray("data");
                if (jSONArrayOptJSONArray != null) {
                    return (List) C41243d.m166798a().m107936s(jSONArrayOptJSONArray.toString(), new C13114g0().m2969g());
                }
            } catch (JSONException e11) {
                e11.printStackTrace();
                return arrayList;
            }
        }
        return arrayList;
    }

    /* renamed from: h8 */
    public final void m50660h8() {
        this.f44990i.setCourse(this.f44985d);
        this.f44990i.m26148j();
        this.f44990i.m26146h();
        this.f44990i.m26147i();
        if (this.f44994m != 1 || this.f44986e == null) {
            return;
        }
        Iterator<Clazz> it = this.f44985d.clazzList.iterator();
        while (it.hasNext()) {
            Clazz next = it.next();
            if (C26117w.m106852d(next.f23564id, this.f44986e.f23564id)) {
                next.name = this.f44986e.name;
                return;
            }
        }
    }

    /* renamed from: i8 */
    public final void m50662i8() {
        ArrayList arrayList = new ArrayList();
        if (this.f44993l == null) {
            int i11 = this.f44985d.role;
            this.f44991j.m50976k();
        } else {
            this.f44991j.m50976k();
            CourseManageAdapter courseManageAdapter = this.f44988g;
            if (courseManageAdapter != null) {
                courseManageAdapter.m49351s(this.f44993l);
            }
        }
        this.f44991j.setUp(arrayList);
        this.f44992k.setCourseAuthority(this.f44993l);
        this.f44990i.setCourseAuthority(this.f44993l);
    }

    /* renamed from: m7 */
    public final void m50665m7() {
        CourseManageFooter courseManageFooter = new CourseManageFooter(this);
        this.f44992k = courseManageFooter;
        courseManageFooter.setOnClickListener(this.f44997p);
        this.f44992k.setUser(AccountManager.m97946E().m97969F());
        this.f44992k.setCourse(this.f44985d);
        this.f44992k.m26124l();
        if (this.f44994m == 1) {
            this.f44992k.m26128p();
            this.f44992k.m26138z();
            this.f44992k.m26115A();
        } else {
            this.f44992k.m26119g();
            this.f44992k.m26125m();
            this.f44992k.m26115A();
        }
    }

    /* renamed from: o7 */
    public final void m50666o7() {
        CourseManageHeader courseManageHeader = new CourseManageHeader(this);
        this.f44990i = courseManageHeader;
        courseManageHeader.setCourse(this.f44985d);
        this.f44990i.m26146h();
        this.f44990i.m26148j();
        this.f44990i.m26140b();
    }

    /* renamed from: o8 */
    public final void m50667o8() {
        C40279a c40279a = new C40279a();
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(Arrays.asList(getResources().getStringArray(C8207R.array.course_publish_task_menu)));
        c40279a.m163559i(this, arrayList);
        c40279a.m163574x(this.f45004w);
        c40279a.m163576z(getWindow().getDecorView());
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        Intent intent = new Intent();
        C12265d.m47318b().m47322e("course", this.f44985d);
        setResult(0, intent);
        super.onBackPressed();
    }

    @Override // com.chaoxing.library.app.BaseActivity, com.chaoxing.library.app.swipeback.InterfaceC8124f
    public void onSwipeToCloseBefore() {
        Intent intent = new Intent();
        C12265d.m47318b().m47322e("course", this.f44985d);
        setResult(0, intent);
        super.onSwipeToCloseBefore();
    }

    /* renamed from: p7 */
    public final void m50668p7() {
        TeacherCourseHeader teacherCourseHeader = new TeacherCourseHeader(this);
        this.f44991j = teacherCourseHeader;
        teacherCourseHeader.m50979n();
        this.f44991j.m50978m();
        this.f44991j.m50977l();
        this.f44991j.m50976k();
        this.f44991j.setOnItemOperationListener(this.f44996o);
        this.f44991j.m50984s();
    }

    /* renamed from: r7 */
    public final void m50670r7() {
        ((InterfaceC37478d) new C33346i().m135176k(new C13117i(this, new InterfaceC22118e() { // from class: com.chaoxing.mobile.fanya.ui.r1
            @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
            /* renamed from: a */
            public final void mo25642a() {
                this.f45281a.m50670r7();
            }
        })).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154072F1(C40492a.m164780i0(this.f44985d.f23564id, AccountManager.m97946E().m97969F().getPuid())).observe(this, new C13115h());
    }

    /* renamed from: u7 */
    public final void m50671u7() {
        ((InterfaceC37478d) new C33346i().m135176k(new C13120j0(this, new InterfaceC22118e() { // from class: com.chaoxing.mobile.fanya.ui.w1
            @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
            /* renamed from: a */
            public final void mo25642a() {
                this.f45339a.m50671u7();
            }
        })).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154072F1(C40492a.m164785j0(this.f44985d.f23564id)).observe(this, new C13118i0());
    }

    /* renamed from: v7 */
    public final void m50672v7() {
        ((InterfaceC37478d) new C33346i().m135176k(new C13113g(this, new InterfaceC22118e() { // from class: com.chaoxing.mobile.fanya.ui.t1
            @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
            /* renamed from: a */
            public final void mo25642a() {
                this.f45289a.m50672v7();
            }
        })).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154072F1(C40492a.m164842u2(this.f44985d.f23564id, -1)).observe(this, new C13111f());
    }

    /* renamed from: x7 */
    public final void m50673x7() {
        InterfaceC37478d interfaceC37478d = (InterfaceC37478d) new C33346i().m135176k(new C13124l0()).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class);
        Course course = this.f44985d;
        interfaceC37478d.m154190v1(course.f23564id, course.personid).observe(this, new C13122k0());
    }

    /* renamed from: y7 */
    public final void m50674y7() {
        Intent intent = new Intent(this, (Class<?>) TeacherCourseKnowledgeActivity.class);
        C12265d.m47318b().m47322e("course", this.f44985d);
        intent.putExtra("authority", this.f44993l);
        intent.putExtra("role", this.f44985d.role);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: M6 */
    public void m50549M6(final CourseManageItem item) {
        ((InterfaceC37478d) new C33346i().m135176k(new C13142w(this, new InterfaceC22118e() { // from class: com.chaoxing.mobile.fanya.ui.x1
            @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
            /* renamed from: a */
            public final void mo25642a() {
                this.f45344a.m50549M6(item);
            }
        })).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154072F1(C21883s.m86972a1(this.f44985d.f23564id, item.getCourseTeacher().getId())).observe(this, new C13140u());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Q6 */
    public void m50552Q6() {
        C37768e.m155323q(this).m155333p(AccountManager.m97946E().m97969F().getUid(), this.f44985d.f23564id);
        C11594o0.m44630i().m44635f(this, AccountManager.m97946E().m97969F().getPuid(), this.f44985d.f23564id, this, new C13138s0()).observe(this, new C13136r0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: R6 */
    public void m50554R6() {
        C37768e.m155323q(this).m155333p(AccountManager.m97946E().m97969F().getUid(), this.f44985d.f23564id);
        C12315i.m47565A().m47602v(this.f44985d.f23564id, this, new C13141v()).observe(this, new C13121k());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: S7 */
    public void m50556S7(CourseManageItem item) {
        C37762k.m155294d(this, item.getCourseTeacher().getUserId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: U7 */
    public void m50563U7(CourseManageItem item) {
        CourseTeacher courseTeacher = item.getCourseTeacher();
        Course course = this.f44985d;
        if (course.isMirror == 1) {
            String strM164698P2 = C40492a.m164698P2(course.f23564id, courseTeacher.getPersonId());
            WebViewerParams webViewerParams = new WebViewerParams();
            webViewerParams.setUrl(strM164698P2);
            webViewerParams.setUseClientTool(1);
            webViewerParams.setToolbarType(2);
            Intent intent = new Intent(this, (Class<?>) WebAppCommonViewer.class);
            intent.putExtra("webViewerParams", webViewerParams);
            startActivity(intent);
            return;
        }
        String strM164763e3 = C40492a.m164763e3(this.f44985d.f23564id, courseTeacher.getPersonId(), C37768e.m155323q(this).m155333p(AccountManager.m97946E().m97969F().getUid(), this.f44985d.f23564id));
        WebViewerParams webViewerParams2 = new WebViewerParams();
        webViewerParams2.setUrl(strM164763e3);
        webViewerParams2.setUseClientTool(1);
        webViewerParams2.setToolbarType(2);
        Intent intent2 = new Intent(this, (Class<?>) WebAppCommonViewer.class);
        intent2.putExtra("webViewerParams", webViewerParams2);
        startActivity(intent2);
    }

    /* renamed from: D7 */
    public final void m50620D7() {
        C6934g.m25647g().m25674q(this, "已发放", 1, String.format(C40492a.m164674J2(), this.f44985d.f23564id));
    }

    /* renamed from: E7 */
    public final void m50622E7() throws Resources.NotFoundException {
        String str;
        String str2;
        C6934g c6934gM25647g = C6934g.m25647g();
        String string = getResources().getString(C8207R.string.course_statistics);
        Clazz clazz = this.f44986e;
        if (clazz != null) {
            str = clazz.f23564id;
        } else {
            ArrayList<Clazz> arrayList = this.f44985d.clazzList;
            if (arrayList != null && !arrayList.isEmpty()) {
                str = this.f44985d.clazzList.get(0).f23564id;
            } else {
                str = "";
            }
        }
        if (this.f44985d.isMirror == 1) {
            str2 = String.format(C40492a.m164791k1(), this.f44985d.f23564id, str);
        } else {
            String strM164721V1 = C40492a.m164721V1();
            Course course = this.f44985d;
            str2 = String.format(strM164721V1, course.f23564id, str, course.personid);
        }
        c6934gM25647g.m25672o(this, string, 2, str2, this.f44985d);
    }

    /* renamed from: F7 */
    public final void m50624F7() {
        C6934g.m25647g().m25674q(this, "已发放", 1, String.format(C40492a.m164674J2(), this.f44985d.f23564id));
    }

    /* renamed from: G7 */
    public final void m50626G7() {
        C12265d.m47318b().m47322e("course", this.f44985d);
        startActivity(new Intent(this, (Class<?>) CourseWeightActivity.class));
    }

    /* renamed from: I7 */
    public final void m50628I7(String bbsid, String classId, int position) {
        if (!C26117w.m106865q(bbsid)) {
            ArrayList<Clazz> arrayList = this.f44985d.clazzList;
            if (arrayList != null && !arrayList.isEmpty()) {
                Course course = this.f44985d;
                startActivity(C14125v.m54290e(this, null, bbsid, null, course, 1, position, course.clazzList));
                return;
            } else {
                m50630K6(position);
                return;
            }
        }
        C6518a.m23606k(this, "课程bbsid不能为空").m23623s();
    }

    /* renamed from: J7 */
    public final void m50629J7(HeaderItem item) throws Resources.NotFoundException {
        String str;
        String title = item.getTitle();
        if (!C26117w.m106867s(title)) {
            if (C26117w.m106852d(getResources().getString(C8207R.string.course_ppt), title)) {
                m50639P7();
                return;
            }
            if (C26117w.m106852d(getResources().getString(C8207R.string.course_chapter), title)) {
                m50674y7();
                return;
            }
            if (C26117w.m106852d(getResources().getString(C8207R.string.course_teacher_resource), title)) {
                m50641R7();
                return;
            }
            if (C26117w.m106852d(getResources().getString(C8207R.string.course_teacher_notice), title)) {
                m50633L7();
                return;
            }
            if (C26117w.m106852d(getResources().getString(C8207R.string.course_homework), title)) {
                m50631K7();
                return;
            }
            if (C26117w.m106852d(getResources().getString(C8207R.string.course_exam), title)) {
                m50620D7();
                return;
            }
            if (C26117w.m106852d(getResources().getString(C8207R.string.course_discuss), title)) {
                String str2 = this.f44985d.bbsid;
                Clazz clazz = this.f44986e;
                if (clazz == null) {
                    str = null;
                } else {
                    str = clazz.f23564id;
                }
                m50628I7(str2, str, -1);
                return;
            }
            if (C26117w.m106852d(getResources().getString(C8207R.string.course_teacher_statistic), title)) {
                m50622E7();
            }
        }
    }

    /* renamed from: K7 */
    public final void m50631K7() {
        C6934g.m25647g().m25674q(this, "", 2, String.format(C40492a.m164682L2(), this.f44985d.f23564id));
    }

    /* renamed from: V7 */
    public final void m50643V7(Result result) {
        String rawData = result.getRawData();
        if (C26117w.m106867s(rawData)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(rawData);
            boolean zOptBoolean = jSONObject.optBoolean("status");
            String strOptString = jSONObject.optString("msg");
            result.setStatus(zOptBoolean ? 1 : 0);
            result.setMessage(strOptString);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: W6 */
    public final void m50644W6(Result data, int hiddencoursecover) {
        CourseSetting.Setting setting;
        if (data.getStatus() == 1) {
            C6518a.m23606k(this, data.getMessage()).m23623s();
            CourseSetting courseSetting = this.f44985d.coursesetting;
            if (courseSetting != null && courseSetting.getData() != null && !this.f44985d.coursesetting.getData().isEmpty() && (setting = this.f44985d.coursesetting.getData().get(0)) != null) {
                setting.setHiddencoursecover(hiddencoursecover);
                return;
            }
            return;
        }
        String message = data.getMessage();
        if (C26117w.m106867s(message)) {
            message = "设置失败";
        }
        C6518a.m23606k(this, message).m23623s();
    }

    /* renamed from: X6 */
    public final void m50645X6(TeacherCourseManageResponse data) {
        if (data.getResult() == 1) {
            m50655f7(data);
            this.f44989h = data.getCloneJson();
            if (data.getClonecourse() == 1) {
                this.f44992k.m26129q();
            } else {
                this.f44992k.m26120h();
            }
            if (data.getIsCreater() == 1) {
                this.f44992k.m26131s();
            } else {
                this.f44992k.m26121i();
            }
        }
    }

    /* renamed from: X7 */
    public final void m50646X7(Result result) {
        String rawData = result.getRawData();
        if (C26117w.m106867s(rawData)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(rawData);
            int iOptInt = jSONObject.optInt("result");
            result.setStatus(iOptInt);
            if (iOptInt == 1) {
                result.setData((CourseSync) C41243d.m166798a().m107935r(jSONObject.optJSONObject("data").toString(), CourseSync.class));
            } else {
                result.setMessage(jSONObject.optString("errorMsg"));
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: Y6 */
    public final void m50647Y6(Result data, int activityTranMode) {
        if (data.getStatus() == 1) {
            this.f44995n = activityTranMode;
            this.f44992k.setTvPublish(activityTranMode);
        } else {
            C6518a.m23606k(this, data.getMessage()).m23623s();
        }
    }

    /* renamed from: Z6 */
    public final void m50648Z6(Result data) {
        if (data.getData() != null) {
            int iIntValue = ((Integer) data.getData()).intValue();
            this.f44995n = iIntValue;
            m50647Y6(data, iIntValue);
        }
    }

    /* renamed from: Z7 */
    public final void m50649Z7(Result result) {
        String rawData = result.getRawData();
        if (C26117w.m106867s(rawData)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(rawData);
            int iOptInt = jSONObject.optInt("result");
            result.setStatus(iOptInt);
            if (iOptInt == 1) {
                result.setData(Integer.valueOf(jSONObject.optInt("data")));
            } else {
                result.setMessage(jSONObject.optString("errorMsg"));
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: c7 */
    public final void m50650c7(Result data, boolean checked) {
        if (data.getStatus() == 0) {
            C6518a.m23606k(this, data.getMessage()).m23623s();
            return;
        }
        if (checked) {
            this.f44985d.bulletformat = "Number";
        } else {
            this.f44985d.bulletformat = "Dot";
        }
        this.f44988g.m49349q(this.f44985d);
        this.f44988g.notifyDataSetChanged();
    }

    /* renamed from: d8 */
    public final void m50652d8(Result result) {
        if (C26117w.m106865q(result.getRawData())) {
            return;
        }
        DataParser.parseResultStatus(this, result);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: e7 */
    public final void m50653e7(Result data) {
        CourseSync courseSync;
        if (data.getStatus() == 1 && (courseSync = (CourseSync) data.getData()) != null) {
            this.f44992k.m26117C(courseSync);
        }
    }

    /* renamed from: e8 */
    public final void m50654e8(Result result) {
        String rawData = result.getRawData();
        if (C26117w.m106865q(rawData)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(rawData);
            int iOptInt = jSONObject.optInt("result");
            String strOptString = jSONObject.optString("msg");
            int iOptInt2 = jSONObject.optJSONObject("data").optInt("activityTranMode");
            if (iOptInt == 1) {
                result.setStatus(1);
                result.setMessage(strOptString);
                result.setData(Integer.valueOf(iOptInt2));
            } else {
                String strOptString2 = jSONObject.optString("errorMsg");
                result.setStatus(0);
                result.setMessage(strOptString2);
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: f7 */
    public final void m50655f7(TeacherCourseManageResponse data) {
        if (data.getData() != null) {
            ArrayList arrayList = new ArrayList();
            List<CourseTeacher> teamTeacherList = data.getData().getTeamTeacherList();
            CourseManageItem courseManageItem = new CourseManageItem();
            courseManageItem.setType(CourseManageItem.COURSE_TEACHER_TEAM);
            if (teamTeacherList != null && !teamTeacherList.isEmpty()) {
                courseManageItem.setEmpty(false);
            } else {
                courseManageItem.setEmpty(true);
            }
            arrayList.add(courseManageItem);
            for (CourseTeacher courseTeacher : teamTeacherList) {
                CourseManageItem courseManageItem2 = new CourseManageItem();
                courseManageItem2.setType(CourseManageItem.COURSE_TEACHER_ITEM);
                courseManageItem2.setCourseTeacher(courseTeacher);
                arrayList.add(courseManageItem2);
            }
            List<CourseTeacher> teamAssistantList = data.getData().getTeamAssistantList();
            CourseManageItem courseManageItem3 = new CourseManageItem();
            courseManageItem3.setType(CourseManageItem.COURSE_ASSISTANT_TEAM);
            if (teamAssistantList != null && !teamAssistantList.isEmpty()) {
                courseManageItem3.setEmpty(false);
            } else {
                courseManageItem3.setEmpty(true);
            }
            arrayList.add(courseManageItem3);
            for (CourseTeacher courseTeacher2 : teamAssistantList) {
                CourseManageItem courseManageItem4 = new CourseManageItem();
                courseManageItem4.setType(CourseManageItem.COURSE_TEACHER_ITEM);
                courseManageItem4.setCourseTeacher(courseTeacher2);
                arrayList.add(courseManageItem4);
            }
            if (this.f44994m != 1) {
                this.f44987f.clear();
                this.f44987f.addAll(arrayList);
            }
            this.f44988g.notifyDataSetChanged();
        }
    }

    /* renamed from: f8 */
    public final void m50656f8(Result result) {
        String rawData = result.getRawData();
        if (C26117w.m106865q(rawData)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(rawData);
            if (jSONObject.optBoolean("succ")) {
                result.setStatus(1);
                return;
            }
            String strOptString = jSONObject.optString("msg");
            result.setStatus(0);
            if (C26117w.m106865q(strOptString)) {
                strOptString = "设置章节序号状态失败";
            }
            result.setMessage(strOptString);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: g7 */
    public final void m50657g7(Result data) {
        if (data.getStatus() == 1) {
            C21097f.m83252H().m83271K(this, this);
            C6518a.m23606k(this, getResources().getString(C8207R.string.show_delete_course_in_end)).m23623s();
            Intent intent = new Intent();
            intent.putExtra("deleteCourse", true);
            setResult(-1, intent);
            finish();
            return;
        }
        C6518a.m23606k(this, "删除课程出错了").m23623s();
    }

    /* renamed from: g8 */
    public final void m50658g8(Result result) {
        String rawData = result.getRawData();
        if (C26117w.m106865q(rawData)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(rawData);
            if (jSONObject.optBoolean("status")) {
                result.setStatus(1);
                result.setMessage(jSONObject.optString("msg"));
            } else {
                result.setMessage(jSONObject.optString("errorMsg"));
                result.setStatus(0);
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: h7 */
    public final void m50659h7(Result data) {
        if (data.getStatus() == 1) {
            m50673x7();
            C6518a.m23606k(this, data.getMessage()).m23623s();
        } else {
            C6518a.m23606k(this, data.getMessage()).m23623s();
        }
    }

    /* renamed from: i7 */
    public final void m50661i7(Result data, int switchStatus) {
        if (data.getStatus() == 1) {
            CourseSync courseSync = (CourseSync) data.getData();
            if (courseSync != null) {
                courseSync.setStatus(switchStatus);
                this.f44992k.m26117C(courseSync);
            }
            C6518a.m23606k(this, data.getMessage()).m23623s();
            return;
        }
        C6518a.m23606k(this, data.getMessage()).m23623s();
    }

    /* renamed from: j7 */
    public final void m50663j7(Result data, int activityTranMode) {
        if (data.getStatus() == 1) {
            String message = data.getMessage();
            if (C26117w.m106867s(message)) {
                message = "设置成功";
            }
            C6518a.m23606k(this, message).m23623s();
            return;
        }
        String message2 = data.getMessage();
        if (C26117w.m106867s(message2)) {
            message2 = "设置失败";
        }
        C6518a.m23606k(this, message2).m23623s();
    }

    /* renamed from: k7 */
    public final void m50664k7(Result data) {
        if (data.getStatus() == 1) {
            this.f44992k.m26116B(((Integer) data.getData()).intValue());
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 34960) {
            if (resultCode == -1 && data != null) {
                Course course = (Course) data.getParcelableExtra("course");
                Clazz clazz = (Clazz) data.getParcelableExtra("clazz");
                this.f44985d = course;
                this.f44986e = clazz;
                m50660h8();
                return;
            }
            return;
        }
        if (requestCode == 34961) {
            if (resultCode == -1 && data != null) {
                this.f44985d = (Course) data.getParcelableExtra("course");
                m50660h8();
                return;
            }
            return;
        }
        if (requestCode == 34962 && resultCode == -1) {
            m50673x7();
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_teacher_course_mange);
        this.f44985d = (Course) getIntent().getParcelableExtra("course");
        this.f44986e = (Clazz) getIntent().getParcelableExtra("clazz");
        this.f44994m = getIntent().getIntExtra("from", 0);
        this.f44993l = (CourseAuthority) getIntent().getParcelableExtra("authority");
        initView();
        m50552Q6();
        m50671u7();
        m50672v7();
        m50673x7();
        if (this.f44993l == null) {
            m50554R6();
        } else {
            m50662i8();
        }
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

    /* renamed from: p8 */
    public final void m50669p8(final boolean checked) {
        String strM87253sc = C21883s.m87253sc();
        HashMap map = new HashMap();
        map.put("courseId", this.f44985d.f23564id);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(!checked);
        sb2.append("");
        map.put("isHiddenVal", sb2.toString());
        ((InterfaceC37478d) new C33346i().m135176k(new C13139t(this, new InterfaceC22118e() { // from class: com.chaoxing.mobile.fanya.ui.u1
            @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
            /* renamed from: a */
            public final void mo25642a() {
                this.f45294a.m50669p8(checked);
            }
        })).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154083J0(strM87253sc, map).observe(this, new C13137s(checked));
    }
}
