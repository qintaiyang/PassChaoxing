package com.chaoxing.mobile.resource.p246ui;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import be.C2947a;
import com.android.common.utils.CommonUtils;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.bumptech.glide.request.C5576h;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.gallery.AlbumResult;
import com.chaoxing.gallery.AlbumSelector;
import com.chaoxing.gallery.CropConfig;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.async2.CallData;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.library.helper.C8162a;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.bean.CourseCloneJson;
import com.chaoxing.mobile.chat.manager.C8698c2;
import com.chaoxing.mobile.common.C10882d;
import com.chaoxing.mobile.course.p225ui.CourseUnitListActivity;
import com.chaoxing.mobile.fanya.p229ui.EditCourseIntroduceActivity;
import com.chaoxing.mobile.fanya.view.WheelView;
import com.chaoxing.mobile.group.bean.JCameraConfig;
import com.chaoxing.mobile.group.bean.JCameraResult;
import com.chaoxing.mobile.group.p230ui.JCameraActivity;
import com.chaoxing.mobile.resource.C21097f;
import com.chaoxing.mobile.resource.C21226j;
import com.chaoxing.mobile.resource.C21234p;
import com.chaoxing.mobile.resource.FolderInfo;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.bean.CourseUnitDataList;
import com.chaoxing.mobile.resource.home.HomeResource;
import com.chaoxing.mobile.resource.viewmodel.CreateCourseViewModel;
import com.chaoxing.mobile.study.course.AbstractC22114a;
import com.chaoxing.mobile.study.course.InterfaceC22118e;
import com.chaoxing.mobile.util.C22784o;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.jsprotocal.web.C23252g;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.fanzhou.C25727R;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import de.C32518b;
import de.C32535s;
import ge.C33346i;
import ie.C33960f;
import ie.C33968n;
import ie.InterfaceC33958d;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import jm.C35163c;
import ml.C37764a;
import ml.C37768e;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p011aa.C0117a;
import p1015vd.C40729a;
import p1015vd.InterfaceC40731c;
import p1063wv.C41243d;
import p1063wv.C41244e;
import p514df.C32562m;
import p514df.C32565n0;
import p746lm.C37477c;
import p746lm.InterfaceC37478d;
import p921rh.C39569b;
import p951t.C40111a;
import p963tb.C40267b;
import tf.C40279a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class CreateCourseActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: E */
    public static final int f78415E = 30465;

    /* renamed from: F */
    public static final int f78416F = 30466;

    /* renamed from: G */
    public static final String f78417G = "funTag";

    /* renamed from: H */
    public static final int f78418H = 30721;

    /* renamed from: I */
    public static final int f78419I = 30722;

    /* renamed from: J */
    public static final int f78420J = 30723;

    /* renamed from: K */
    public static final int f78421K = 30724;

    /* renamed from: L */
    public static final int f78422L = 30725;

    /* renamed from: M */
    public static final int f78423M = 30726;

    /* renamed from: N */
    public static final int f78424N = 30727;

    /* renamed from: O */
    public static final String f78425O = "create_course_success";

    /* renamed from: P */
    public static int f78426P = 5;

    /* renamed from: Q */
    public static int f78427Q = 3;

    /* renamed from: D */
    public String f78431D;

    /* renamed from: a */
    public EditText f78432a;

    /* renamed from: b */
    public EditText f78433b;

    /* renamed from: c */
    public View f78434c;

    /* renamed from: d */
    public ImageView f78435d;

    /* renamed from: e */
    public CToolbar f78436e;

    /* renamed from: f */
    public View f78437f;

    /* renamed from: g */
    public ImageView f78438g;

    /* renamed from: h */
    public ImageView f78439h;

    /* renamed from: i */
    public TextView f78440i;

    /* renamed from: j */
    public View f78441j;

    /* renamed from: k */
    public EditText f78442k;

    /* renamed from: l */
    public View f78443l;

    /* renamed from: m */
    public TextView f78444m;

    /* renamed from: n */
    public TextView f78445n;

    /* renamed from: o */
    public View f78446o;

    /* renamed from: p */
    public TextView f78447p;

    /* renamed from: q */
    public Uri f78448q;

    /* renamed from: s */
    public long f78450s;

    /* renamed from: t */
    public int f78451t;

    /* renamed from: u */
    public Course f78452u;

    /* renamed from: v */
    public Clazz f78453v;

    /* renamed from: w */
    public CourseCloneJson f78454w;

    /* renamed from: y */
    public CreateCourseViewModel f78456y;

    /* renamed from: z */
    public CourseUnitDataList.CourseUnit f78457z;

    /* renamed from: r */
    public Handler f78449r = new Handler();

    /* renamed from: x */
    public int f78455x = 0;

    /* renamed from: A */
    public TextWatcher f78428A = new C21338l();

    /* renamed from: B */
    public TextWatcher f78429B = new C21339m();

    /* renamed from: C */
    public CToolbar.InterfaceC8173c f78430C = new C21340n();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.CreateCourseActivity$a */
    public class C21327a extends AbstractC22114a<Result> {
        public C21327a(AppCompatActivity activity, InterfaceC22118e callback) {
            super(activity, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Result mo25639c(String json) throws IOException {
            return CreateCourseActivity.this.m84240k6(json);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.CreateCourseActivity$b */
    public class C21328b implements Observer<C32518b<Result>> {
        public C21328b() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> apiResponse) throws InterruptedException {
            if (apiResponse.m132375f()) {
                CreateCourseActivity.this.f78436e.getRightAction().setEnabled(false);
                CreateCourseActivity.this.f78446o.setVisibility(0);
            } else if (apiResponse.m132376g()) {
                CreateCourseActivity.this.f78436e.getRightAction().setEnabled(false);
                CreateCourseActivity.this.f78446o.setVisibility(8);
                CreateCourseActivity.this.m84197a6(apiResponse.f125855c);
            } else if (apiResponse.m132373d()) {
                CreateCourseActivity.this.f78436e.getRightAction().setEnabled(true);
                CreateCourseActivity.this.f78446o.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.CreateCourseActivity$c */
    public class C21329c extends AbstractC22114a<Result> {
        public C21329c(AppCompatActivity activity, InterfaceC22118e callback) {
            super(activity, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Result mo25639c(String json) throws IOException {
            return CreateCourseActivity.this.f78451t == 30721 ? CreateCourseActivity.this.m84239j6(json) : CreateCourseActivity.this.m84237g6(json);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.CreateCourseActivity$d */
    public class C21330d implements InterfaceC33958d {

        /* renamed from: a */
        public final /* synthetic */ JSONObject f78461a;

        /* renamed from: b */
        public final /* synthetic */ Clazz f78462b;

        public C21330d(final JSONObject val$joClazz, final Clazz val$clazz) {
            this.f78461a = val$joClazz;
            this.f78462b = val$clazz;
        }

        @Override // ie.InterfaceC33958d
        public void run() throws Throwable {
            this.f78461a.put("id", this.f78462b.f23564id);
            this.f78461a.put("bbsid", this.f78462b.bbsid);
            this.f78461a.put("name", this.f78462b.name);
            JSONArray jSONArray = new JSONArray();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("id", CreateCourseActivity.this.f78452u.f23564id);
            jSONObject.put("name", CreateCourseActivity.this.f78452u.name);
            jSONObject.put("imageurl", CreateCourseActivity.this.f78452u.imageurl);
            jSONObject.put("isMirror", CreateCourseActivity.this.f78452u.isMirror);
            jSONArray.put(jSONObject);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("data", jSONArray);
            this.f78461a.put("course", jSONObject2);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.CreateCourseActivity$e */
    public class C21331e implements Observer<C32518b<Result>> {
        public C21331e() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> apiResponse) throws InterruptedException {
            if (apiResponse.m132375f()) {
                CreateCourseActivity.this.f78446o.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                CreateCourseActivity.this.f78446o.setVisibility(8);
                CreateCourseActivity.this.m84234Z5(apiResponse.f125855c);
            } else if (apiResponse.m132373d()) {
                CreateCourseActivity.this.f78446o.setVisibility(8);
                CreateCourseActivity.this.f78436e.getRightAction().setEnabled(true);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.CreateCourseActivity$f */
    public class C21332f extends AbstractC22114a<Result> {
        public C21332f(AppCompatActivity activity, InterfaceC22118e callback) {
            super(activity, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Result mo25639c(String json) throws IOException {
            return CreateCourseActivity.this.m84238i6(json);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.CreateCourseActivity$g */
    public class C21333g implements C40279a.h {
        public C21333g() {
        }

        @Override // tf.C40279a.h
        /* renamed from: a */
        public void mo26404a(String item) {
            if (C26117w.m106852d(item, CreateCourseActivity.this.getResources().getString(C8207R.string.choose_camera))) {
                CreateCourseActivity.this.m84222x6();
            } else if (C26117w.m106852d(item, CreateCourseActivity.this.getResources().getString(C8207R.string.choose_pick))) {
                CreateCourseActivity.this.m84213q6();
            }
        }

        @Override // tf.C40279a.h
        public void onCancel() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ui.CreateCourseActivity$h */
    public class RunnableC21334h implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC21334h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            CreateCourseActivity.this.finish();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ui.CreateCourseActivity$i */
    public class RunnableC21335i implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC21335i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            CreateCourseActivity.this.finish();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ui.CreateCourseActivity$j */
    public class RunnableC21336j implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC21336j() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            CreateCourseActivity.this.finish();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.CreateCourseActivity$k */
    public class C21337k implements Observer<DataModel<CourseUnitDataList>> {
        public C21337k() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(DataModel<CourseUnitDataList> dataModel) {
            if (dataModel == null || dataModel.getResult() != 1) {
                return;
            }
            CreateCourseActivity.this.m84247z6(dataModel);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.CreateCourseActivity$l */
    public class C21338l implements TextWatcher {
        public C21338l() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
            if (C26117w.m106865q(s11.toString())) {
                CreateCourseActivity.this.f78438g.setVisibility(8);
            } else {
                CreateCourseActivity.this.f78438g.setVisibility(0);
            }
            CreateCourseActivity.this.m84214r6();
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s11, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s11, int start, int before, int count) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.CreateCourseActivity$m */
    public class C21339m implements TextWatcher {
        public C21339m() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
            if (C26117w.m106865q(s11.toString())) {
                CreateCourseActivity.this.f78439h.setVisibility(8);
            } else {
                CreateCourseActivity.this.f78439h.setVisibility(0);
            }
            CreateCourseActivity.this.m84214r6();
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s11, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s11, int start, int before, int count) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.CreateCourseActivity$n */
    public class C21340n implements CToolbar.InterfaceC8173c {
        public C21340n() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View view) {
            if (view == CreateCourseActivity.this.f78436e.getLeftAction()) {
                CreateCourseActivity.this.finish();
                return;
            }
            if (view == CreateCourseActivity.this.f78436e.getRightAction()) {
                CreateCourseActivity.this.m84201d6();
                if (CreateCourseActivity.this.f78451t == 30721) {
                    CreateCourseActivity.this.m84245u6();
                    return;
                }
                if (CreateCourseActivity.this.f78451t == 30723) {
                    CreateCourseActivity.this.m84230T5();
                } else if (CreateCourseActivity.this.f78451t == 30724) {
                    CreateCourseActivity.this.m84211p6();
                } else {
                    CreateCourseActivity.this.m84246v6();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.CreateCourseActivity$o */
    public class C21341o implements Observer<CallData<String>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f78471a;

        public C21341o(final MediatorLiveData val$liveData) {
            this.f78471a = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable CallData<String> callData) {
            this.f78471a.postValue(callData != null ? callData.getData() : null);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ui.CreateCourseActivity$p */
    public class C21342p implements InterfaceC40731c<String> {

        /* renamed from: a */
        public final /* synthetic */ Context f78473a;

        public C21342p(final Context val$appContext) {
            this.f78473a = val$appContext;
        }

        /* renamed from: a */
        public String m84255a() throws Exception {
            String strM91410j;
            NBSRunnableInstrumentation.preRunMethod(this);
            String strM166804f = C41244e.m166804f(this.f78473a, CreateCourseActivity.this.f78448q);
            if (C33960f.m137137m(strM166804f)) {
                strM91410j = C22784o.m91410j(strM166804f);
            } else {
                strM91410j = null;
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return strM91410j;
        }

        @Override // p1015vd.InterfaceC40731c
        public /* bridge */ /* synthetic */ String doInBackground() throws Exception {
            NBSRunnableInstrumentation.preRunMethod(this);
            String strM84255a = m84255a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return strM84255a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.CreateCourseActivity$q */
    public class C21343q implements Observer<C32518b<Result>> {
        public C21343q() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> apiResponse) {
            if (apiResponse.m132375f()) {
                CreateCourseActivity.this.f78446o.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                CreateCourseActivity.this.f78446o.setVisibility(8);
                CreateCourseActivity.this.m84235c6(apiResponse.f125855c);
            } else if (apiResponse.m132373d()) {
                CreateCourseActivity.this.f78436e.getRightAction().setEnabled(true);
                CreateCourseActivity.this.f78446o.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.CreateCourseActivity$r */
    public class C21344r extends AbstractC22114a<Result> {
        public C21344r(AppCompatActivity activity, InterfaceC22118e callback) {
            super(activity, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Result mo25639c(String json) throws IOException {
            return CreateCourseActivity.this.m84241m6(json);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.CreateCourseActivity$s */
    public class C21345s implements Observer<C32518b<Result>> {
        public C21345s() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> apiResponse) throws InterruptedException {
            if (apiResponse.m132375f()) {
                CreateCourseActivity.this.f78446o.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                CreateCourseActivity.this.f78446o.setVisibility(8);
                CreateCourseActivity.this.m84199b6(apiResponse.f125855c);
            } else if (apiResponse.m132373d()) {
                CreateCourseActivity.this.f78446o.setVisibility(8);
            }
        }
    }

    /* renamed from: s6 */
    public final void m84243s6(boolean show) {
        if (show) {
            this.f78441j.setVisibility(0);
            this.f78442k.setVisibility(0);
        } else {
            this.f78441j.setVisibility(8);
            this.f78442k.setVisibility(8);
        }
        Course course = this.f78452u;
        if (course == null || C26117w.m106867s(course.schools)) {
            this.f78442k.setHintTextColor(getResources().getColor(C8207R.color.color_cccccc));
            this.f78442k.setHint(getResources().getString(C8207R.string.course_introduce));
            this.f78442k.setVisibility(0);
        } else {
            this.f78442k.setText(this.f78452u.schools);
            this.f78442k.setVisibility(0);
            this.f78442k.setTextColor(getResources().getColor(C8207R.color.color_333333));
            this.f78442k.setSelection(C33960f.m137137m(this.f78442k.getText()) ? this.f78442k.getText().length() : 0);
        }
    }

    /* renamed from: U5 */
    private void m84192U5() {
        Intent intent = new Intent(this, (Class<?>) EditCourseIntroduceActivity.class);
        intent.putExtra("course", (Parcelable) this.f78452u);
        startActivityForResult(intent, f78422L);
    }

    /* renamed from: X5 */
    private List<String> m84195X5() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(getResources().getString(C8207R.string.choose_camera));
        arrayList.add(getResources().getString(C8207R.string.choose_pick));
        return arrayList;
    }

    private void initData() {
        int i11 = this.f78451t;
        if (i11 == 30721 || i11 == 30724) {
            this.f78456y.m85311b(this);
        }
    }

    private void initView() {
        CToolbar cToolbar = (CToolbar) findViewById(C8207R.id.viewTitleBar);
        this.f78436e = cToolbar;
        cToolbar.setOnActionClickListener(this.f78430C);
        this.f78436e.getRightAction().setVisibility(0);
        EditText editText = (EditText) findViewById(C8207R.id.et_course_name);
        this.f78432a = editText;
        editText.requestFocus();
        EditText editText2 = (EditText) findViewById(C8207R.id.et_teacher);
        this.f78433b = editText2;
        editText2.addTextChangedListener(this.f78429B);
        this.f78432a.addTextChangedListener(this.f78428A);
        View viewFindViewById = findViewById(C8207R.id.cover);
        this.f78434c = viewFindViewById;
        viewFindViewById.setOnClickListener(this);
        this.f78435d = (ImageView) findViewById(C8207R.id.iv_cover);
        View viewFindViewById2 = findViewById(C8207R.id.loading_transparent);
        this.f78446o = viewFindViewById2;
        viewFindViewById2.setVisibility(8);
        this.f78447p = (TextView) findViewById(C8207R.id.tvLoading);
        this.f78437f = findViewById(C8207R.id.ll_teacher);
        this.f78440i = (TextView) findViewById(C8207R.id.tv_upload_pic);
        this.f78438g = (ImageView) findViewById(C8207R.id.iv_delete);
        ImageView imageView = (ImageView) findViewById(C8207R.id.iv_delete_teacher);
        this.f78439h = imageView;
        imageView.setOnClickListener(this);
        this.f78439h.setVisibility(8);
        this.f78438g.setVisibility(8);
        this.f78438g.setOnClickListener(this);
        this.f78441j = findViewById(C8207R.id.rl_description);
        this.f78442k = (EditText) findViewById(C8207R.id.tv_description);
        this.f78441j.setOnClickListener(new ViewOnClickListenerC21564d(this));
        View viewFindViewById3 = findViewById(C8207R.id.rl_resource_lib);
        this.f78443l = viewFindViewById3;
        viewFindViewById3.setOnClickListener(this);
        TextView textView = (TextView) findViewById(C8207R.id.tv_semester);
        this.f78444m = textView;
        textView.setOnClickListener(new ViewOnClickListenerC21564d(this));
        this.f78445n = (TextView) findViewById(C8207R.id.tv_unit);
        int i11 = this.f78451t;
        if (i11 == 30721) {
            this.f78436e.getTitleView().setText(getString(C8207R.string.create_course));
            this.f78437f.setVisibility(8);
            this.f78441j.setVisibility(8);
            this.f78442k.setVisibility(8);
            this.f78443l.setVisibility(0);
            this.f78444m.setVisibility(0);
        } else if (i11 == 30723) {
            this.f78436e.getTitleView().setText(C8207R.string.create_course);
            this.f78432a.setText(this.f78452u.name);
            EditText editText3 = this.f78432a;
            editText3.setSelection(editText3.getText().length());
            this.f78437f.setVisibility(8);
            C26119y.m106942q(this, ImageUrlBuilder.m98169l(this.f78452u.imageurl).m98180k(120).m98171b(), this.f78435d, C8207R.drawable.ic_course_cover_select);
            this.f78441j.setVisibility(8);
            this.f78442k.setVisibility(8);
            this.f78443l.setVisibility(8);
            this.f78444m.setVisibility(8);
            this.f78445n.setVisibility(8);
        } else if (i11 == 30724) {
            this.f78436e.getTitleView().setText(C8207R.string.course_restart);
            this.f78432a.setText(this.f78452u.name);
            EditText editText4 = this.f78432a;
            editText4.setSelection(editText4.getText().length());
            this.f78437f.setVisibility(8);
            C26119y.m106942q(this, ImageUrlBuilder.m98169l(this.f78452u.imageurl).m98180k(120).m98171b(), this.f78435d, C8207R.drawable.ic_course_cover_select);
            this.f78441j.setVisibility(8);
            this.f78442k.setVisibility(8);
            this.f78443l.setVisibility(8);
            this.f78444m.setVisibility(0);
            this.f78445n.setVisibility(8);
        } else {
            this.f78443l.setVisibility(8);
            this.f78444m.setVisibility(8);
            this.f78445n.setVisibility(8);
            this.f78436e.getTitleView().setText(C8207R.string.fanya_course_info);
            this.f78437f.setVisibility(0);
            this.f78432a.setText(this.f78452u.name);
            EditText editText5 = this.f78432a;
            editText5.setSelection(editText5.getText().length());
            this.f78433b.setText(this.f78452u.teacherfactor);
            EditText editText6 = this.f78433b;
            editText6.setSelection(editText6.getText().length());
            this.f78440i.setText(getResources().getString(C8207R.string.edit_course_cover));
            C26119y.m106942q(this, ImageUrlBuilder.m98169l(this.f78452u.imageurl).m98180k(120).m98171b(), this.f78435d, C8207R.drawable.ic_course_cover_select);
            m84243s6(true);
        }
        m84214r6();
    }

    /* renamed from: n6 */
    private void m84210n6() {
        C40279a c40279a = new C40279a();
        c40279a.m163559i(this, m84195X5());
        c40279a.m163574x(new C21333g());
        c40279a.m163576z(this.f78436e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: p6 */
    public void m84211p6() {
        this.f78447p.setText(getResources().getString(C8207R.string.loading_data_please_wait));
        C8162a.m31301a(getCurrentFocus());
        final String string = this.f78432a.getText().toString();
        if (C26117w.m106865q(string)) {
            C6518a.m23606k(this, getString(C8207R.string.course_name_empty)).m23623s();
        } else {
            m84227O5(this, this.f78448q).observe(this, new Observer() { // from class: com.chaoxing.mobile.resource.ui.e
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    CreateCourseActivity.m84191U4(this.f79297a, string, (String) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: r6 */
    public void m84214r6() {
        if (this.f78451t == 30722) {
            this.f78436e.getRightAction().setText(C8207R.string.course_edit_save);
        } else {
            this.f78436e.getRightAction().setText(C8207R.string.oprate_ok);
        }
        if (this.f78432a.getText().length() > 0) {
            this.f78436e.getRightAction().setTextColor(Color.parseColor(WheelView.f45509w));
            this.f78436e.getRightAction().setVisibility(0);
        } else {
            this.f78436e.getRightAction().setTextColor(Color.parseColor("#999999"));
            this.f78436e.getRightAction().setVisibility(0);
        }
    }

    /* renamed from: w6 */
    private void m84220w6() {
        this.f78456y.m85312c().observe(this, new C21337k());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: x6 */
    public void m84222x6() {
        JCameraConfig.C13697b c13697b = new JCameraConfig.C13697b();
        c13697b.m52629d(1);
        c13697b.m52641p(257);
        JCameraActivity.m58700j6(this, c13697b.m52626a(), 30465);
    }

    /* renamed from: y6 */
    private void m84224y6() {
        if (this.f78457z != null) {
            if (this.f78456y.m85312c().getValue().getData() != null && this.f78456y.m85312c().getValue().getData().getSelectlist() != null) {
                for (CourseUnitDataList.CourseUnit courseUnit : this.f78456y.m85312c().getValue().getData().getSelectlist()) {
                    if (Objects.equals(this.f78457z.getFid(), courseUnit.getFid())) {
                        courseUnit.setSelected(1);
                    } else {
                        courseUnit.setSelected(0);
                    }
                }
            }
            this.f78445n.setText(this.f78457z.getSchoolName());
        }
    }

    /* renamed from: O5 */
    public final LiveData<String> m84227O5(Context context, Uri imageUri) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        if (imageUri == null) {
            mediatorLiveData.postValue(null);
            return mediatorLiveData;
        }
        mediatorLiveData.addSource(C40729a.m165576b(new C21342p(context.getApplicationContext())).execute(), new C21341o(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: P5 */
    public final void m84228P5() {
        if (this.f78456y.m85312c().getValue() == null || this.f78456y.m85312c().getValue().getData() == null || this.f78456y.m85312c().getValue().getData().getSelectlist() == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f78456y.m85312c().getValue().getData().getSelectlist());
        CourseUnitListActivity.m45154a5(arrayList, this, f78424N);
    }

    /* renamed from: R5 */
    public final void m84229R5() {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(C21883s.m86673F2());
        webViewerParams.setToolbarType(2);
        HashMap<String, String> map = new HashMap<>();
        if (C33960f.m137137m(this.f78431D)) {
            map.put("semesterJson", this.f78431D);
        }
        Course course = this.f78452u;
        map.put("courseId", course != null ? course.f23564id : "0");
        CourseUnitDataList.CourseUnit courseUnit = this.f78457z;
        map.put("fid", courseUnit != null ? courseUnit.getFid() : "0");
        webViewerParams.setPostFields(map);
        Intent intent = new Intent(this, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* renamed from: T5 */
    public final void m84230T5() {
        this.f78447p.setText(getResources().getString(C8207R.string.loading_data_please_wait));
        C8162a.m31301a(getCurrentFocus());
        final String string = this.f78432a.getText().toString();
        if (C26117w.m106865q(string)) {
            C6518a.m23606k(this, getString(C8207R.string.course_name_empty)).m23623s();
        } else {
            m84227O5(this, this.f78448q).observe(this, new Observer() { // from class: com.chaoxing.mobile.resource.ui.f
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    CreateCourseActivity.m84200c5(this.f79299a, string, (String) obj);
                }
            });
        }
    }

    /* renamed from: V5 */
    public final Clazz m84231V5(String data) {
        Clazz clazz = new Clazz();
        try {
            JSONObject jSONObject = new JSONObject(new JSONObject(data).optString("content"));
            clazz.f23564id = jSONObject.optString("clazzId");
            clazz.name = jSONObject.optString("clazzName");
            clazz.bbsid = jSONObject.optString("bbsid");
            return clazz;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return clazz;
        }
    }

    /* renamed from: W5 */
    public final Course m84232W5(String data) {
        Course course = new Course();
        try {
            JSONObject jSONObject = new JSONObject(new JSONObject(data).optString("content"));
            course.f23564id = jSONObject.optString("id");
            course.imageurl = jSONObject.optString("imageurl");
            course.name = jSONObject.optString("name");
            return course;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return course;
        }
    }

    /* renamed from: Y5 */
    public final String m84233Y5(Clazz clazz, Course course) {
        if (C26117w.m106867s(course.f23564id)) {
            return "";
        }
        JSONObject jSONObject = new JSONObject();
        C33968n.m137221b(new C21330d(jSONObject, clazz));
        return jSONObject.toString();
    }

    /* renamed from: e6 */
    public final void m84236e6() {
        WebViewerParams webViewerParams = new WebViewerParams();
        int i11 = this.f78455x;
        if (i11 == 1) {
            webViewerParams.setUrl(C37477c.m154041g(C10882d.f36811a, i11, this.f78450s + ""));
            webViewerParams.setToolbarType(2);
        } else {
            webViewerParams.setToolbarType(0);
            webViewerParams.setUrl(C37477c.m154040f(C10882d.f36811a, this.f78455x, this.f78450s + ""));
        }
        webViewerParams.setUseClientTool(0);
        Intent intent = new Intent(this, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivityForResult(intent, f78423M);
    }

    /* renamed from: g6 */
    public final Result m84237g6(String rawData) {
        Result result = new Result();
        result.setRawData(rawData);
        if (C26117w.m106865q(rawData)) {
            return result;
        }
        try {
            JSONObject jSONObject = new JSONObject(rawData);
            int iOptInt = jSONObject.optInt("result");
            String strOptString = jSONObject.optString("msg");
            String strOptString2 = jSONObject.optString("data");
            if (iOptInt != 1) {
                String strOptString3 = jSONObject.optString("errorMsg");
                result.setStatus(iOptInt);
                result.setMessage(strOptString3);
                return result;
            }
            result.setStatus(iOptInt);
            result.setMessage(strOptString);
            Clazz clazzM84231V5 = m84231V5(strOptString2);
            clazzM84231V5.course = m84232W5(strOptString2);
            result.setData(clazzM84231V5);
            return result;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return result;
        }
    }

    /* renamed from: i6 */
    public final Result m84238i6(String rawData) {
        Result result = new Result();
        result.setRawData(rawData);
        if (!C26117w.m106865q(rawData)) {
            try {
                JSONObject jSONObject = new JSONObject(rawData);
                int iOptInt = jSONObject.optInt("status");
                String strOptString = jSONObject.optString("msg");
                result.setStatus(iOptInt);
                result.setMessage(strOptString);
                String strOptString2 = jSONObject.optString("data");
                if (iOptInt == 1) {
                    result.setData((Resource) C41243d.m166798a().m107935r(strOptString2, Resource.class));
                    return result;
                }
            } catch (JSONException e11) {
                e11.printStackTrace();
                return result;
            }
        }
        return result;
    }

    /* renamed from: j6 */
    public final Result m84239j6(String rawData) {
        Result result = new Result();
        result.setRawData(rawData);
        if (C26117w.m106865q(rawData)) {
            return result;
        }
        try {
            JSONObject jSONObject = new JSONObject(rawData);
            int iOptInt = jSONObject.optInt("result");
            String strOptString = jSONObject.optString("msg");
            String strOptString2 = jSONObject.optString("data");
            if (iOptInt == 1) {
                result.setStatus(iOptInt);
                result.setMessage(strOptString);
                result.setData((Resource) C41243d.m166798a().m107935r(strOptString2, Resource.class));
                return result;
            }
            String strOptString3 = jSONObject.optString("errorMsg");
            result.setStatus(iOptInt);
            result.setMessage(strOptString3);
            return result;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return result;
        }
    }

    /* renamed from: k6 */
    public final Result m84240k6(String rawData) {
        Result result = new Result();
        result.setRawData(rawData);
        if (C26117w.m106865q(rawData)) {
            return result;
        }
        try {
            JSONObject jSONObject = new JSONObject(rawData);
            int iOptInt = jSONObject.optInt("result");
            Resource resource = (Resource) C41243d.m166798a().m107935r(jSONObject.optString("data"), Resource.class);
            if (iOptInt == 1) {
                result.setStatus(1);
                result.setData(resource);
                return result;
            }
            result.setStatus(0);
            result.setMessage(jSONObject.optString("errorMsg"));
            return result;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return result;
        }
    }

    /* renamed from: m6 */
    public final Result m84241m6(String rawData) {
        Result result = new Result();
        result.setRawData(rawData);
        if (C26117w.m106865q(rawData)) {
            return result;
        }
        try {
            JSONObject jSONObject = new JSONObject(rawData);
            int iOptInt = jSONObject.optInt("status");
            String strOptString = jSONObject.optString("msg");
            result.setStatus(iOptInt);
            result.setMessage(strOptString);
            return result;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return result;
        }
    }

    /* renamed from: o6 */
    public final void m84242o6(Resource course) throws InterruptedException {
        C37764a c37764a = new C37764a(this);
        HomeResource homeResource = new HomeResource();
        homeResource.setUserId(AccountManager.m97946E().m97969F().getUid());
        homeResource.setUpdateTime(System.currentTimeMillis());
        homeResource.setCataid(course.getCataid());
        homeResource.setKey(course.getKey());
        homeResource.setResourceJson(C41243d.m166798a().m107913D(course));
        c37764a.m155301g(homeResource);
        C21226j.m83806b().m83808c();
    }

    @Override // com.chaoxing.library.app.BaseActivity, com.chaoxing.library.app.InterfaceC8100a
    public boolean onReceiveMessage(int what, Bundle message) {
        JSONObject jSONObjectOptJSONObject;
        if (message != null) {
            try {
                JSONObject jSONObject = new JSONObject(message.getString("value"));
                String strOptString = jSONObject.optString("typeflag");
                if (C23252g.f85748E.equals(strOptString)) {
                    JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject(C39569b.a.f143600m);
                    if (jSONObjectOptJSONObject2 != null) {
                        Resource resource = (Resource) C41243d.m166798a().m107935r(jSONObjectOptJSONObject2.toString(), Resource.class);
                        C2947a.m4224h(f78425O, Resource.class).postValue(resource);
                        if (this.f78455x != 1) {
                            new C21234p().m83857i(this, this, resource);
                        }
                    }
                    finish();
                    return true;
                }
                if (C23252g.f85749F.equals(strOptString) && (jSONObjectOptJSONObject = jSONObject.optJSONObject(C39569b.a.f143600m)) != null) {
                    String strOptString2 = jSONObjectOptJSONObject.optString("semesterName");
                    if (C33960f.m137137m(strOptString2)) {
                        this.f78444m.setText(strOptString2);
                    }
                    this.f78431D = jSONObjectOptJSONObject.toString();
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        return super.onReceiveMessage(what, message);
    }

    /* renamed from: t6 */
    public final void m84244t6(Uri imageUri) {
        this.f78448q = imageUri;
        ComponentCallbacks2C5403c.m17357H(this).mo17592t().mo17509k(imageUri).mo17535b(new C5576h().mo18336x0(C8207R.drawable.ic_course_cover_select)).m17547m1(this.f78435d);
    }

    /* renamed from: u6 */
    public final void m84245u6() {
        this.f78447p.setText("正在创建课程");
        C8162a.m31301a(getCurrentFocus());
        final String string = this.f78432a.getText().toString();
        final String string2 = this.f78433b.getText().toString();
        final HashMap map = new HashMap();
        if (C26117w.m106865q(string)) {
            C6518a.m23606k(this, getString(C8207R.string.course_name_empty)).m23623s();
        } else {
            m84227O5(this, this.f78448q).observe(this, new Observer() { // from class: com.chaoxing.mobile.resource.ui.h
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    CreateCourseActivity.m84193W4(this.f79302a, map, string, string2, (String) obj);
                }
            });
        }
    }

    /* renamed from: v6 */
    public final void m84246v6() {
        this.f78447p.setText(getResources().getString(C8207R.string.loading_data_please_wait));
        C8162a.m31301a(getCurrentFocus());
        final String string = this.f78432a.getText().toString();
        final String string2 = this.f78433b.getText().toString();
        final String string3 = this.f78442k.getText().toString();
        if (C26117w.m106865q(string)) {
            C6518a.m23606k(this, getString(C8207R.string.create_course_tips_noname)).m23623s();
        } else if (C26117w.m106865q(string2)) {
            C6518a.m23606k(this, getString(C8207R.string.create_course_tips_no_teacher)).m23623s();
        } else {
            m84227O5(this, this.f78448q).observe(this, new Observer() { // from class: com.chaoxing.mobile.resource.ui.c
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    CreateCourseActivity.m84198b5(this.f79292a, string, string3, string2, (String) obj);
                }
            });
        }
    }

    /* renamed from: U4 */
    public static /* synthetic */ void m84191U4(final CreateCourseActivity createCourseActivity, String str, String str2) {
        createCourseActivity.getClass();
        try {
            createCourseActivity.f78436e.getRightAction().setEnabled(false);
            HashMap map = new HashMap();
            if (!C26117w.m106865q(str2)) {
                map.put("destImgUrl", str2);
            }
            if (!C26117w.m106865q(str)) {
                map.put("courseName", str);
            }
            if (!C26117w.m106865q(createCourseActivity.f78452u.f23564id)) {
                map.put("courseId", createCourseActivity.f78452u.f23564id);
            }
            if (C33960f.m137137m(createCourseActivity.f78431D)) {
                map.put("semesterJson", createCourseActivity.f78431D);
            }
            ((InterfaceC37478d) new C33346i().m135176k(createCourseActivity.new C21344r(createCourseActivity, new InterfaceC22118e() { // from class: com.chaoxing.mobile.resource.ui.k
                @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
                /* renamed from: a */
                public final void mo25642a() {
                    this.f79308a.m84211p6();
                }
            })).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154158l(map).observe(createCourseActivity, createCourseActivity.new C21343q());
        } catch (Exception e11) {
            createCourseActivity.f78436e.getRightAction().setEnabled(true);
            e11.printStackTrace();
        }
    }

    /* renamed from: W4 */
    public static /* synthetic */ void m84193W4(final CreateCourseActivity createCourseActivity, Map map, String str, String str2, String str3) {
        String fid;
        createCourseActivity.getClass();
        try {
            String personId = "";
            if (createCourseActivity.f78450s > 0) {
                map.put("catalogId", createCourseActivity.f78450s + "");
            }
            if (!C26117w.m106865q(str3)) {
                map.put("coverLandUrl", str3 + "");
            }
            if (!C26117w.m106865q(str)) {
                map.put("name", str);
            }
            if (!C26117w.m106865q(AccountManager.m97946E().m97989P())) {
                map.put("teacher", str2);
            }
            if (C33960f.m137137m(createCourseActivity.f78431D)) {
                map.put("semesterJson", createCourseActivity.f78431D);
            }
            CourseUnitDataList.CourseUnit courseUnit = createCourseActivity.f78457z;
            if (courseUnit != null) {
                if (C0117a.m582d(courseUnit.getFid())) {
                    fid = "";
                } else {
                    fid = createCourseActivity.f78457z.getFid();
                }
                map.put("fid", fid);
                if (!C0117a.m582d(createCourseActivity.f78457z.getPersonId())) {
                    personId = createCourseActivity.f78457z.getPersonId();
                }
                map.put("personId", personId);
            }
            map.put("isInterface", C40111a.f146200j);
            map.put("opertaion", "createCourse");
            ((InterfaceC37478d) new C33346i().m135176k(createCourseActivity.new C21329c(createCourseActivity, new InterfaceC22118e() { // from class: com.chaoxing.mobile.resource.ui.i
                @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
                /* renamed from: a */
                public final void mo25642a() {
                    this.f79306a.m84245u6();
                }
            })).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154080I0(map).observe(createCourseActivity, createCourseActivity.new C21328b());
        } catch (Exception e11) {
            e11.printStackTrace();
            createCourseActivity.f78436e.getRightAction().setEnabled(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a6 */
    public void m84197a6(Result result) throws InterruptedException {
        if (result.getStatus() == 1) {
            if (this.f78451t == 30721) {
                Resource resource = (Resource) result.getData();
                m84226L5(resource);
                m84242o6(resource);
                C21097f.m83252H().m83271K(this, this);
                if (this.f78455x != 1) {
                    new C21234p().m83857i(this, this, resource);
                }
                C2947a.m4224h(f78425O, Resource.class).postValue(resource);
                EventBus.getDefault().post(new C32562m(resource));
            }
            this.f78449r.postDelayed(new RunnableC21336j(), 500L);
            return;
        }
        this.f78436e.getRightAction().setEnabled(true);
        C6518a.m23606k(this, result.getMessage()).m23623s();
    }

    /* renamed from: b5 */
    public static /* synthetic */ void m84198b5(final CreateCourseActivity createCourseActivity, String str, String str2, String str3, String str4) {
        createCourseActivity.getClass();
        try {
            createCourseActivity.f78436e.getRightAction().setEnabled(false);
            HashMap map = new HashMap();
            if (!C26117w.m106865q(str4)) {
                map.put("coverLandUrl", str4);
            } else {
                map.put("coverLandUrl", "noChange");
            }
            if (!C26117w.m106865q(str)) {
                map.put("name", str);
            }
            if (C26117w.m106865q(str2)) {
                str2 = "";
            }
            map.put("schools", str2);
            map.put("teachers", str3);
            map.put("courseId", createCourseActivity.f78452u.f23564id);
            ((InterfaceC37478d) new C33346i().m135176k(createCourseActivity.new C21327a(createCourseActivity, new InterfaceC22118e() { // from class: com.chaoxing.mobile.resource.ui.j
                @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
                /* renamed from: a */
                public final void mo25642a() {
                    this.f79307a.m84246v6();
                }
            })).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154199y1(map).observe(createCourseActivity, createCourseActivity.new C21345s());
        } catch (Exception e11) {
            createCourseActivity.f78436e.getRightAction().setEnabled(true);
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b6 */
    public void m84199b6(Result result) throws InterruptedException {
        if (result.getStatus() == 1) {
            this.f78452u.teacherfactor = this.f78433b.getText().toString();
            this.f78452u.name = this.f78432a.getText().toString();
            if (result.getData() != null) {
                Resource resource = (Resource) result.getData();
                if (resource != null) {
                    if (resource.getContents() instanceof Course) {
                        Course course = (Course) resource.getContents();
                        if (!C26117w.m106865q(course.imageurl)) {
                            this.f78452u.imageurl = course.imageurl;
                        }
                        this.f78452u.schools = course.schools;
                        C8698c2.m32992l(this).m33009s(course.getId());
                        EventBus.getDefault().post(new C32565n0(course.f23564id, this.f78452u.name));
                    }
                    resource.setOwner(AccountManager.m97946E().m97969F().getUid());
                    new C37768e(this).m155339w(resource);
                }
                C21097f.m83252H().m83271K(this, this);
            }
            Intent intent = new Intent();
            intent.putExtra("course", (Parcelable) this.f78452u);
            Clazz clazz = this.f78453v;
            if (clazz != null) {
                intent.putExtra("clazz", (Parcelable) clazz);
            }
            setResult(-1, intent);
            finish();
            return;
        }
        C6518a.m23606k(this, result.getMessage()).m23623s();
        this.f78436e.getRightAction().setEnabled(true);
    }

    /* renamed from: c5 */
    public static /* synthetic */ void m84200c5(final CreateCourseActivity createCourseActivity, String str, String str2) {
        createCourseActivity.getClass();
        try {
            createCourseActivity.f78436e.getRightAction().setEnabled(false);
            HashMap map = new HashMap();
            if (!C26117w.m106865q(str2)) {
                map.put("imageData", str2);
            }
            if (!C26117w.m106865q(str)) {
                map.put("courseName", str);
            }
            ((InterfaceC37478d) new C33346i().m135176k(createCourseActivity.new C21332f(createCourseActivity, new InterfaceC22118e() { // from class: com.chaoxing.mobile.resource.ui.g
                @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
                /* renamed from: a */
                public final void mo25642a() {
                    this.f79301a.m84230T5();
                }
            })).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154201z0(createCourseActivity.f78454w.getCloneCourseUrl(), map).observe(createCourseActivity, createCourseActivity.new C21331e());
        } catch (Exception e11) {
            createCourseActivity.f78436e.getRightAction().setEnabled(true);
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d6 */
    public void m84201d6() {
        C8162a.m31301a(getCurrentFocus());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q6 */
    public void m84213q6() {
        AlbumSelector.m27593c().m27601d(0).m27604g(1).m27598a(CropConfig.create(true).setSupportSettingSize(false).setAspectRatioX(f78426P).setAspectRatioY(f78427Q)).m27606i(AlbumSelector.UriMode.MEDIA).m27609l(this, 30466);
    }

    /* renamed from: L5 */
    public final void m84226L5(Resource resource) throws InterruptedException {
        String cpi;
        C37768e c37768eM155323q = C37768e.m155323q(this);
        Object contents = resource.getContents();
        if (contents instanceof Course) {
            cpi = ((Course) contents).cpi;
        } else if (contents instanceof Clazz) {
            cpi = ((Clazz) contents).cpi;
        } else if (contents instanceof FolderInfo) {
            cpi = ((FolderInfo) contents).getCpi();
        } else {
            cpi = "";
        }
        if (!c37768eM155323q.m155328k(AccountManager.m97946E().m97969F().getUid(), resource.getCataid(), resource.getKey(), cpi)) {
            resource.setOwner(AccountManager.m97946E().m97969F().getUid());
            c37768eM155323q.m155324g(resource);
        }
    }

    /* renamed from: Z5 */
    public final void m84234Z5(Result result) throws InterruptedException {
        if (result.getStatus() == 1) {
            Resource resource = (Resource) result.getData();
            m84242o6(resource);
            C21097f.m83252H().m83271K(this, this);
            Intent intent = new Intent(this, (Class<?>) CourseQrCodeActivity.class);
            intent.putExtra("resource", resource);
            startActivity(intent);
            this.f78449r.postDelayed(new RunnableC21335i(), 500L);
            return;
        }
        this.f78436e.getRightAction().setEnabled(true);
        C6518a.m23606k(this, result.getMessage()).m23623s();
    }

    /* renamed from: c6 */
    public final void m84235c6(Result result) {
        if (result.getStatus() == 1) {
            C21097f.m83252H().m83271K(this, this);
            this.f78449r.postDelayed(new RunnableC21334h(), 500L);
        } else {
            this.f78436e.getRightAction().setEnabled(true);
            C6518a.m23606k(this, result.getMessage()).m23623s();
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        JCameraResult jCameraResult;
        List<Uri> imageUris;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 30465) {
            if (resultCode == -1 && data != null && (jCameraResult = (JCameraResult) data.getParcelableExtra("data")) != null && jCameraResult.getOptMode() == 1 && (imageUris = jCameraResult.getImageUris()) != null && !imageUris.isEmpty()) {
                m84244t6(imageUris.get(0));
                return;
            }
            return;
        }
        if (requestCode == 30466) {
            if (resultCode == -1 && data != null) {
                AlbumResult albumResultM27595e = AlbumSelector.m27595e(data);
                if (!albumResultM27595e.getSelectedList().isEmpty()) {
                    m84244t6(albumResultM27595e.getSelectedList().get(0));
                    return;
                }
                return;
            }
            return;
        }
        if (requestCode == 30725) {
            if (resultCode == -1 && data != null) {
                this.f78452u = (Course) data.getParcelableExtra("course");
                m84243s6(true);
                return;
            }
            return;
        }
        if (requestCode == 30726) {
            if (resultCode == -1) {
                setResult(-1, data);
                finish();
                return;
            }
            return;
        }
        if (requestCode == 30727 && resultCode == -1 && data != null) {
            this.f78457z = (CourseUnitDataList.CourseUnit) data.getParcelableExtra("unitData");
            this.f78444m.setText("");
            this.f78431D = null;
            m84224y6();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (CommonUtils.isFastClick()) {
            NBSActionInstrumentation.onClickEventExit();
            NBSActionInstrumentation.onClickEventExit();
            return;
        }
        int id2 = v11.getId();
        if (id2 == C8207R.id.cover || id2 == C8207R.id.iv_cover) {
            m84201d6();
            m84210n6();
            C35163c.m139643w();
        } else if (id2 == C8207R.id.iv_delete) {
            this.f78432a.setText("");
        } else if (id2 == C8207R.id.iv_delete_teacher) {
            this.f78433b.setText("");
        } else if (id2 == C8207R.id.rl_resource_lib) {
            m84236e6();
            C35163c.m139624m0();
        } else if (id2 == C8207R.id.tv_semester) {
            m84229R5();
        } else if (id2 == C8207R.id.tv_unit) {
            m84228P5();
        }
        NBSActionInstrumentation.onClickEventExit();
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_create_course);
        this.f78456y = (CreateCourseViewModel) new ViewModelProvider(this).get(CreateCourseViewModel.class);
        this.f78450s = getIntent().getLongExtra("folderId", 0L);
        this.f78451t = getIntent().getIntExtra("mode", 30721);
        this.f78452u = (Course) getIntent().getParcelableExtra("course");
        this.f78453v = (Clazz) getIntent().getParcelableExtra("clazz");
        this.f78454w = (CourseCloneJson) getIntent().getParcelableExtra("cloneData");
        this.f78455x = getIntent().getIntExtra(f78417G, 0);
        initView();
        initData();
        m84220w6();
        NBSAppInstrumentation.activityCreateEndIns();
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

    /* renamed from: z6 */
    public final void m84247z6(DataModel<CourseUnitDataList> dataModel) {
        if (dataModel.getData() != null && dataModel.getData().getShowunit() == 1) {
            if (dataModel.getData().getSelectlist() != null) {
                for (CourseUnitDataList.CourseUnit courseUnit : dataModel.getData().getSelectlist()) {
                    if (Objects.equals(dataModel.getData().getFid(), courseUnit.getFid())) {
                        this.f78457z = courseUnit;
                        m84224y6();
                    }
                }
            } else {
                CourseUnitDataList.CourseUnit courseUnit2 = new CourseUnitDataList.CourseUnit();
                this.f78457z = courseUnit2;
                courseUnit2.setSelected(1);
                this.f78457z.setFid(dataModel.getData().getFid());
                this.f78457z.setPersonId(dataModel.getData().getPersonid());
                this.f78457z.setSchoolName(dataModel.getData().getSchoolName());
            }
            if (dataModel.getData().getSelectlist().size() > 1) {
                this.f78445n.setOnClickListener(new ViewOnClickListenerC21564d(this));
                this.f78445n.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, C25727R.drawable.arrow_right, 0);
            } else {
                this.f78445n.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, 0, 0);
            }
            if (C0117a.m582d(dataModel.getData().getSchoolName())) {
                this.f78445n.setVisibility(8);
                return;
            } else {
                this.f78445n.setVisibility(0);
                this.f78445n.setText(dataModel.getData().getSchoolName());
                return;
            }
        }
        this.f78445n.setVisibility(8);
    }
}
