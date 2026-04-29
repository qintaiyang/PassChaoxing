package com.chaoxing.mobile.fanya.p229ui;

import ae.C0133a;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.TranslateAnimation;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.ViewFlipper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Observer;
import com.alibaba.android.arouter.launcher.C3731a;
import com.chaoxing.android.cxhttp.ResponseData;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.fanya.aphone.C6934g;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.library.app.swipeback.C8121c;
import com.chaoxing.library.app.swipeback.InterfaceC8122d;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.clouddisk.C10355f0;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.clouddisk.bean.CloudSelectRules;
import com.chaoxing.mobile.editor.EditorForTaskFragment;
import com.chaoxing.mobile.fanya.CourseAuthority;
import com.chaoxing.mobile.fanya.p229ui.MissionOperationFragment;
import com.chaoxing.mobile.live.C16689r1;
import com.chaoxing.mobile.login.C16753a;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppCommonViewer;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.router.clouddisk.services.ICloudDiskService;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.screencast.ClassCastScreenManager;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import ma.C37703b;
import okhttp3.FormBody;
import okhttp3.ResponseBody;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONArray;
import org.json.JSONObject;
import p514df.C32548f;
import p678j9.C35095f;
import p678j9.C35109t;
import p678j9.InterfaceC35110u;
import p716kf.C35305a;
import p983ub.C40492a;
import tf.C40279a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
@Deprecated
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ClassMissionActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: a */
    public RelativeLayout f42804a;

    /* renamed from: b */
    public View f42805b;

    /* renamed from: c */
    public TextView f42806c;

    /* renamed from: d */
    public TextView f42807d;

    /* renamed from: e */
    public RadioButton f42808e;

    /* renamed from: f */
    public RadioButton f42809f;

    /* renamed from: g */
    public RadioButton f42810g;

    /* renamed from: h */
    public ImageView f42811h;

    /* renamed from: i */
    public ViewFlipper f42812i;

    /* renamed from: j */
    public Clazz f42813j;

    /* renamed from: k */
    public Course f42814k;

    /* renamed from: l */
    public CourseAuthority f42815l;

    /* renamed from: m */
    public MissionOperationFragment f42816m;

    /* renamed from: n */
    public Context f42817n;

    /* renamed from: o */
    public ClassMissionFragment f42818o;

    /* renamed from: p */
    public ClassMissionFragment f42819p;

    /* renamed from: q */
    public ClassMissionFragment f42820q;

    /* renamed from: r */
    public boolean f42821r;

    /* renamed from: u */
    public int f42824u;

    /* renamed from: w */
    public String f42826w;

    /* renamed from: x */
    public String f42827x;

    /* renamed from: y */
    public String f42828y;

    /* renamed from: z */
    public int f42829z;

    /* renamed from: s */
    public Handler f42822s = new Handler();

    /* renamed from: t */
    public int f42823t = -1;

    /* renamed from: v */
    public int f42825v = 0;

    /* renamed from: A */
    public InterfaceC8122d f42803A = new C12457e();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassMissionActivity$a */
    public class C12453a implements Observer<C35109t<ResponseData<Void>>> {
        public C12453a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C35109t<ResponseData<Void>> response) {
            ClassMissionActivity.this.f42805b.setVisibility(8);
            if (!response.isSuccessful()) {
                ClassMissionActivity classMissionActivity = ClassMissionActivity.this;
                C6518a.m23606k(classMissionActivity, C37703b.m154883g(classMissionActivity, response.m139289q())).m23623s();
            } else if (response.m139286g().status == 1) {
                ClassMissionActivity.this.m48247S6(0, true);
            } else {
                C6518a.m23606k(ClassMissionActivity.this, response.m139286g().message).m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassMissionActivity$b */
    public class C12454b implements InterfaceC35110u<ResponseData<Void>> {

        /* renamed from: a */
        public final /* synthetic */ Context f42831a;

        @Override // p678j9.InterfaceC35110u
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ResponseData<Void> mo48250a(@NonNull ResponseBody rawBody) throws IOException {
            try {
                JSONObject jSONObject = new JSONObject(rawBody.string());
                int iOptInt = jSONObject.optInt("result");
                return new ResponseData<>(iOptInt, null, jSONObject.optString(iOptInt == 1 ? "msg" : "errorMsg"));
            } catch (Exception e11) {
                e11.printStackTrace();
                return new ResponseData<>(0, null, C37703b.m154883g(this.f42831a, e11));
            }
        }

        public C12454b(final Context val$appContext) {
            this.f42831a = val$appContext;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassMissionActivity$c */
    public class C12455c implements Observer<C35109t<ResponseData<Integer>>> {

        /* renamed from: a */
        public final /* synthetic */ boolean f42833a;

        public C12455c(final boolean val$checkStatus) {
            this.f42833a = val$checkStatus;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C35109t<ResponseData<Integer>> response) {
            ClassMissionActivity.this.f42805b.setVisibility(8);
            if (response.isSuccessful() && response.m139286g().status == 1) {
                int iIntValue = response.m139286g().data.intValue();
                if (iIntValue != 2) {
                    ClassMissionActivity.this.f42823t = iIntValue;
                    ClassCastScreenManager.m101093h().m101121Z(ClassMissionActivity.this.f42823t);
                } else if (!this.f42833a) {
                    ClassMissionActivity.this.m48180N6();
                }
                ClassMissionActivity.this.m48186R6();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassMissionActivity$d */
    public class C12456d implements InterfaceC35110u<ResponseData<Integer>> {

        /* renamed from: a */
        public final /* synthetic */ Context f42835a;

        @Override // p678j9.InterfaceC35110u
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ResponseData<Integer> mo48250a(@NonNull ResponseBody rawBody) throws IOException {
            try {
                JSONObject jSONObject = new JSONObject(rawBody.string());
                int iOptInt = jSONObject.optInt("result");
                return iOptInt == 1 ? new ResponseData<>(iOptInt, Integer.valueOf(jSONObject.optInt("data")), null) : new ResponseData<>(iOptInt, null, jSONObject.optString("errorMsg"));
            } catch (Exception e11) {
                e11.printStackTrace();
                return new ResponseData<>(0, null, C37703b.m154883g(this.f42835a, e11));
            }
        }

        public C12456d(final Context val$appContext) {
            this.f42835a = val$appContext;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassMissionActivity$e */
    public class C12457e implements InterfaceC8122d {
        public C12457e() {
        }

        @Override // com.chaoxing.library.app.swipeback.InterfaceC8122d
        /* renamed from: S1 */
        public boolean mo31115S1() {
            return ClassMissionActivity.this.f42816m.isAdded();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassMissionActivity$f */
    public class C12458f implements Observer<C35109t<ResponseData<Integer>>> {
        public C12458f() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C35109t<ResponseData<Integer>> response) {
            ClassMissionActivity.this.f42805b.setVisibility(8);
            if (response.isSuccessful()) {
                ResponseData<Integer> responseDataM139286g = response.m139286g();
                if (responseDataM139286g.status == 1) {
                    ClassMissionActivity.this.f42829z = responseDataM139286g.data.intValue();
                    ClassMissionActivity.this.m48244E6(false);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassMissionActivity$g */
    public class C12459g implements InterfaceC35110u<ResponseData<Integer>> {

        /* renamed from: a */
        public final /* synthetic */ Context f42839a;

        @Override // p678j9.InterfaceC35110u
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ResponseData<Integer> mo48250a(@NonNull ResponseBody rawBody) throws IOException {
            try {
                JSONObject jSONObject = new JSONObject(rawBody.string());
                int iOptInt = jSONObject.optInt("status");
                return iOptInt == 1 ? new ResponseData<>(1, Integer.valueOf(jSONObject.optInt("count")), null) : new ResponseData<>(iOptInt, 0, null);
            } catch (Exception e11) {
                e11.printStackTrace();
                return new ResponseData<>(0, null, C37703b.m154883g(this.f42839a, e11));
            }
        }

        public C12459g(final Context val$appContext) {
            this.f42839a = val$appContext;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassMissionActivity$h */
    public class C12460h implements Observer<C35109t<ResponseData<Map<Integer, String>>>> {

        /* renamed from: a */
        public final /* synthetic */ boolean f42841a;

        public C12460h(final boolean val$refresh) {
            this.f42841a = val$refresh;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C35109t<ResponseData<Map<Integer, String>>> response) {
            ClassMissionActivity.this.f42805b.setVisibility(8);
            if (!response.isSuccessful()) {
                C6518a.m23606k(ClassMissionActivity.this.f42817n, C37703b.m154883g(ClassMissionActivity.this, response.m139289q())).m23623s();
                return;
            }
            ResponseData<Map<Integer, String>> responseDataM139286g = response.m139286g();
            if (responseDataM139286g.status != 1) {
                C6518a.m23606k(ClassMissionActivity.this.f42817n, responseDataM139286g.message).m23623s();
                return;
            }
            ClassMissionActivity.this.f42804a.setVisibility(0);
            Map<Integer, String> map = responseDataM139286g.data;
            ClassMissionActivity.this.f42826w = map.get(0);
            ClassMissionActivity.this.f42827x = map.get(1);
            ClassMissionActivity.this.f42828y = map.get(2);
            if (ClassMissionActivity.this.f42821r) {
                if (C26117w.m106852d("0", ClassMissionActivity.this.f42827x)) {
                    ClassMissionActivity.this.m48189T6(0);
                    ClassMissionActivity classMissionActivity = ClassMissionActivity.this;
                    classMissionActivity.m48245H6(classMissionActivity.f42825v);
                    ClassMissionActivity.this.f42806c.setVisibility(8);
                    ClassMissionActivity.this.f42806c.setText(ClassMissionActivity.this.getResources().getString(C8207R.string.mission_class_manager));
                    ClassMissionActivity.this.f42808e.setTextColor(ClassMissionActivity.this.f42817n.getResources().getColor(C8207R.color.blue_0099ff));
                    ClassMissionActivity.this.f42809f.setTextColor(ClassMissionActivity.this.f42817n.getResources().getColor(C8207R.color.color_808080));
                    ClassMissionActivity.this.f42810g.setTextColor(ClassMissionActivity.this.f42817n.getResources().getColor(C8207R.color.color_808080));
                    ClassMissionActivity.this.f42812i.setDisplayedChild(0);
                    ClassMissionActivity.this.f42818o.m48302S9();
                } else {
                    ClassMissionActivity.this.m48189T6(1);
                    ClassMissionActivity classMissionActivity2 = ClassMissionActivity.this;
                    classMissionActivity2.m48245H6(classMissionActivity2.f42825v);
                    ClassMissionActivity.this.f42806c.setVisibility(8);
                    ClassMissionActivity.this.f42806c.setText(ClassMissionActivity.this.getResources().getString(C8207R.string.mission_class_manager));
                    ClassMissionActivity.this.f42808e.setTextColor(ClassMissionActivity.this.f42817n.getResources().getColor(C8207R.color.color_808080));
                    ClassMissionActivity.this.f42809f.setTextColor(ClassMissionActivity.this.f42817n.getResources().getColor(C8207R.color.blue_0099ff));
                    ClassMissionActivity.this.f42810g.setTextColor(ClassMissionActivity.this.f42817n.getResources().getColor(C8207R.color.color_808080));
                    ClassMissionActivity.this.f42812i.setDisplayedChild(1);
                    ClassMissionActivity.this.f42819p.m48302S9();
                }
                ClassMissionActivity.this.f42821r = false;
            }
            RadioButton radioButton = ClassMissionActivity.this.f42808e;
            ClassMissionActivity classMissionActivity3 = ClassMissionActivity.this;
            radioButton.setText(classMissionActivity3.getString(C8207R.string.mission_unopen, classMissionActivity3.f42826w));
            RadioButton radioButton2 = ClassMissionActivity.this.f42809f;
            ClassMissionActivity classMissionActivity4 = ClassMissionActivity.this;
            radioButton2.setText(classMissionActivity4.getString(C8207R.string.mission_inProgress, classMissionActivity4.f42827x));
            RadioButton radioButton3 = ClassMissionActivity.this.f42810g;
            ClassMissionActivity classMissionActivity5 = ClassMissionActivity.this;
            radioButton3.setText(classMissionActivity5.getString(C8207R.string.mission_finish, classMissionActivity5.f42828y));
            if (this.f42841a) {
                if (ClassMissionActivity.this.f42825v == 0) {
                    ClassMissionActivity.this.f42818o.m48302S9();
                } else if (ClassMissionActivity.this.f42825v == 1) {
                    ClassMissionActivity.this.f42819p.m48302S9();
                } else {
                    ClassMissionActivity.this.f42820q.m48302S9();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassMissionActivity$i */
    public class C12461i implements InterfaceC35110u<ResponseData<Map<Integer, String>>> {

        /* renamed from: a */
        public final /* synthetic */ Context f42843a;

        public C12461i(final Context val$appContext) {
            this.f42843a = val$appContext;
        }

        @Override // p678j9.InterfaceC35110u
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ResponseData<Map<Integer, String>> mo48250a(@NonNull ResponseBody rawBody) throws IOException {
            try {
                JSONObject jSONObject = new JSONObject(rawBody.string());
                int iOptInt = jSONObject.optInt("status");
                String strOptString = jSONObject.optString("messages");
                if (iOptInt != 1) {
                    return new ResponseData<>(iOptInt, null, strOptString);
                }
                HashMap map = new HashMap();
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("data");
                for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i11);
                    int iOptInt2 = jSONObjectOptJSONObject.optInt("status");
                    map.put(Integer.valueOf(iOptInt2), jSONObjectOptJSONObject.optString("count"));
                }
                if (map.size() == 0) {
                    iOptInt = -1;
                }
                return new ResponseData<>(iOptInt, map, strOptString);
            } catch (Exception e11) {
                e11.printStackTrace();
                return new ResponseData<>(0, null, C37703b.m154883g(this.f42843a, e11));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassMissionActivity$j */
    public class DialogInterfaceOnClickListenerC12462j implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC12462j() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ClassMissionActivity.this.m48179L6(false);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassMissionActivity$k */
    public class C12463k implements C40279a.h {
        public C12463k() {
        }

        @Override // tf.C40279a.h
        /* renamed from: a */
        public void mo26404a(String item) {
            if (C26117w.m106852d(item, ClassMissionActivity.this.getResources().getString(C8207R.string.choose_from_cloud))) {
                ClassMissionActivity.this.m48218k6();
            } else if (C26117w.m106852d(item, ClassMissionActivity.this.getResources().getString(C8207R.string.cloud_pc_upload))) {
                ClassMissionActivity.this.m48164A6();
            }
        }

        @Override // tf.C40279a.h
        public void onCancel() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassMissionActivity$l */
    public class C12464l implements Observer<List<Object>> {
        public C12464l() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<Object> selectedCloudList) {
            if (selectedCloudList != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : selectedCloudList) {
                    if (obj instanceof CloudDiskFile1) {
                        arrayList.add((CloudDiskFile1) obj);
                    }
                }
                ClassMissionActivity.this.m48165B6(arrayList);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassMissionActivity$m */
    public class C12465m implements C16753a.c {
        public C12465m() {
        }

        @Override // com.chaoxing.mobile.login.C16753a.c
        /* renamed from: a */
        public void mo35347a() {
            ClassMissionActivity.this.m48226r6();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassMissionActivity$n */
    public class C12466n implements MissionOperationFragment.InterfaceC12919g {
        public C12466n() {
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.MissionOperationFragment.InterfaceC12919g
        /* renamed from: F1 */
        public void mo48259F1(int operation) {
            if (operation == C8207R.string.attach_take_pic || operation == C8207R.string.attach_picture || operation == C8207R.string.attach_note) {
                return;
            }
            if (operation == C8207R.string.attach_vote_question) {
                ClassMissionActivity.this.m48242z6();
                return;
            }
            if (operation == C8207R.string.attach_my || operation == C8207R.string.attach_qa || operation == C8207R.string.attach_topic) {
                return;
            }
            if (operation == C8207R.string.attach_live) {
                ClassMissionActivity.this.m48215i6();
                return;
            }
            if (operation == C8207R.string.attach_sign_in) {
                ClassMissionActivity.this.m48234v6();
                return;
            }
            if (operation == C8207R.string.attach_preemptive_answer) {
                ClassMissionActivity.this.m48230t6();
                return;
            }
            if (operation == C8207R.string.attach_sel_person) {
                ClassMissionActivity.this.m48232u6();
                return;
            }
            if (operation == C8207R.string.attach_red_packet || operation == C8207R.string.attach_grouplist || operation == C8207R.string.attach_wechat || operation == C8207R.string.attach_yun_pan) {
                return;
            }
            if (operation == C8207R.string.attach_discuss_mission) {
                ClassMissionActivity.this.m48221n6();
                return;
            }
            if (operation == C8207R.string.attach_group_mission) {
                ClassMissionActivity.this.m48223p6();
                return;
            }
            if (operation == C8207R.string.attach_grade) {
                ClassMissionActivity.this.m48222o6();
                return;
            }
            if (operation == C8207R.string.attach_mission_ppt) {
                ClassMissionActivity.this.m48228s6();
                return;
            }
            if (operation == C8207R.string.attach_thesis) {
                ClassMissionActivity.this.m48240y6();
                return;
            }
            if (operation == C8207R.string.attach_knowledge) {
                ClassMissionActivity.this.m48225q6();
                return;
            }
            if (operation == C8207R.string.attach_datum) {
                ClassMissionActivity.this.m48248m6();
                return;
            }
            if (operation == C8207R.string.attach_test_mission) {
                ClassMissionActivity.this.m48238x6();
                return;
            }
            if (operation == C8207R.string.attach_missions) {
                ClassMissionActivity.this.m48236w6();
            } else if (operation == C8207R.string.attach_ppt) {
                ClassMissionActivity.this.m48192U6();
            } else if (operation == C8207R.string.att_class_task_timer) {
                ClassMissionActivity.this.m48217j6();
            }
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.MissionOperationFragment.InterfaceC12919g
        /* renamed from: a */
        public void mo48260a() {
            ClassMissionActivity.this.m48184Q6();
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.MissionOperationFragment.InterfaceC12919g
        /* renamed from: b */
        public void mo48261b() {
            ClassMissionActivity.this.getSupportFragmentManager().beginTransaction().remove(ClassMissionActivity.this.f42816m).commitAllowingStateLoss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: A6 */
    public void m48164A6() {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(C35305a.m140470a(10, ""));
        webViewerParams.setUseClientTool(0);
        webViewerParams.setToolbarType(0);
        Intent intent = new Intent(this, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* renamed from: D6 */
    private List<String> m48167D6() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(getResources().getString(C8207R.string.choose_from_cloud));
        arrayList.add(getResources().getString(C8207R.string.cloud_pc_upload));
        return arrayList;
    }

    /* renamed from: F6 */
    private void m48170F6() {
        Clazz clazz = this.f42813j;
        String str = clazz.f23564id;
        Course course = this.f42814k;
        TeacherClassManagerActivity.m50357v7(this, str, course.f23564id, clazz.name, course.isMirror);
    }

    /* renamed from: K6 */
    private void m48177K6() {
        ((TextView) findViewById(C8207R.id.title)).setText(this.f42813j.name);
        TextView textView = (TextView) findViewById(C8207R.id.btn_right);
        this.f42806c = textView;
        textView.setVisibility(8);
        this.f42806c.setOnClickListener(this);
        this.f42811h = (ImageView) findViewById(C8207R.id.iv_tab_bottom_img);
        this.f42812i = (ViewFlipper) findViewById(C8207R.id.vfMission);
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(C8207R.id.rl_head);
        this.f42804a = relativeLayout;
        relativeLayout.setVisibility(8);
        View viewFindViewById = findViewById(C8207R.id.viewLoading);
        this.f42805b = viewFindViewById;
        viewFindViewById.setVisibility(0);
        this.f42808e = (RadioButton) findViewById(C8207R.id.rb_tab_left);
        this.f42809f = (RadioButton) findViewById(C8207R.id.rb_tab_middle);
        this.f42810g = (RadioButton) findViewById(C8207R.id.rb_tab_right);
        TextView textView2 = (TextView) findViewById(C8207R.id.mission_chat);
        ImageView imageView = (ImageView) findViewById(C8207R.id.mission_add);
        this.f42807d = (TextView) findViewById(C8207R.id.mission_control);
        this.f42808e.setOnClickListener(this);
        this.f42809f.setOnClickListener(this);
        this.f42810g.setOnClickListener(this);
        imageView.setOnClickListener(this);
        textView2.setOnClickListener(this);
        this.f42807d.setOnClickListener(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: N6 */
    public void m48180N6() {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(C21883s.m86616B5(this.f42813j.f23564id));
        webViewerParams.setUseClientTool(0);
        webViewerParams.setToolbarType(0);
        Intent intent = new Intent(this, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: R6 */
    public void m48186R6() {
        if (this.f42823t == 1) {
            this.f42807d.setText(getResources().getString(C8207R.string.mission_control_close));
            this.f42807d.setCompoundDrawablesWithIntrinsicBounds(0, C8207R.drawable.mission_control_close, 0, 0);
        } else {
            this.f42807d.setText(getResources().getString(C8207R.string.mission_control_open));
            this.f42807d.setCompoundDrawablesWithIntrinsicBounds(0, C8207R.drawable.mission_control_open, 0, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: T6 */
    public void m48189T6(int position) {
        int i11 = this.f42824u;
        TranslateAnimation translateAnimation = new TranslateAnimation(this.f42825v * i11, i11 * position, 0.0f, 0.0f);
        translateAnimation.setFillAfter(true);
        translateAnimation.setDuration(300L);
        this.f42811h.startAnimation(translateAnimation);
        this.f42825v = position;
    }

    /* renamed from: V6 */
    private void m48194V6() {
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.m24858C(getResources().getString(C8207R.string.close_ppt)).m24867L(C25727R.string.dialog_confirm_button, new DialogInterfaceOnClickListenerC12462j()).m24862G(C25727R.string.dialog_cancel_button, null);
        customerDialog.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i6 */
    public void m48215i6() {
        C16753a.m64942c(this, new C12465m());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j6 */
    public void m48217j6() {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(C21883s.m86763L2(this.f42814k.f23564id, this.f42813j.f23564id));
        webViewerParams.setUseClientTool(0);
        webViewerParams.setToolbarType(2);
        Intent intent = new Intent(this, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k6 */
    public void m48218k6() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("ppt");
        arrayList.add("pptx");
        CloudSelectRules cloudSelectRules = new CloudSelectRules();
        cloudSelectRules.setMaxCount(100);
        cloudSelectRules.setFolderEnable(1);
        cloudSelectRules.setTitleClickAble(1);
        cloudSelectRules.setSupportExp(arrayList);
        cloudSelectRules.setChooseResource(1);
        ((ICloudDiskService) C3731a.m9676j().m9692p(ICloudDiskService.class)).mo39767l(this, cloudSelectRules).observe(this, new C12464l());
    }

    /* renamed from: H6 */
    public final void m48245H6(int current_index) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("clazz", this.f42813j);
        bundle.putParcelable("course", this.f42814k);
        bundle.putInt("status", 0);
        bundle.putInt("index", current_index);
        Bundle bundle2 = new Bundle();
        bundle2.putParcelable("clazz", this.f42813j);
        bundle2.putParcelable("course", this.f42814k);
        bundle2.putInt("status", 1);
        bundle2.putInt("index", current_index);
        Bundle bundle3 = new Bundle();
        bundle3.putParcelable("clazz", this.f42813j);
        bundle3.putParcelable("course", this.f42814k);
        bundle3.putInt("status", 2);
        bundle3.putInt("index", current_index);
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        this.f42818o = ClassMissionFragment.m48268K9(bundle);
        this.f42819p = ClassMissionFragment.m48268K9(bundle2);
        this.f42820q = ClassMissionFragment.m48268K9(bundle3);
        supportFragmentManager.beginTransaction().replace(C8207R.id.flMissionLeft, this.f42818o).commitAllowingStateLoss();
        supportFragmentManager.beginTransaction().replace(C8207R.id.flMissionMiddle, this.f42819p).commitAllowingStateLoss();
        supportFragmentManager.beginTransaction().replace(C8207R.id.flMissionRight, this.f42820q).commitAllowingStateLoss();
    }

    /* renamed from: M6 */
    public boolean m48246M6() {
        return C26117w.m106852d("0", this.f42826w) && C26117w.m106852d("0", this.f42827x) && C26117w.m106852d("0", this.f42828y) && this.f42829z > 0;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f42816m.isAdded()) {
            getSupportFragmentManager().beginTransaction().remove(this.f42816m).commitAllowingStateLoss();
        } else {
            super.onBackPressed();
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, com.chaoxing.library.app.InterfaceC8100a
    public boolean onReceiveMessage(int what, Bundle message) {
        ArrayList<CloudDiskFile1> arrayListM39480g;
        if (what != 14720 || message == null || (arrayListM39480g = C10355f0.m39480g(message.getString("value"), AccountManager.m97946E().m97969F())) == null) {
            return true;
        }
        m48165B6(arrayListM39480g);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: B6 */
    public void m48165B6(List<CloudDiskFile1> attachments) {
        Context applicationContext = getApplicationContext();
        C35095f.m139230l(C40492a.m164800m0()).m139280q(new FormBody.Builder().add("courseId", this.f42814k.f23564id).add("classId", this.f42813j.f23564id).add("pptData", C0133a.m642g(attachments.get(0))).build()).m139277n().m139171a().m139159d(new C12454b(applicationContext)).observe(this, new C12453a());
    }

    /* renamed from: G6 */
    private void m48172G6() {
        this.f42824u = C6515e.m23596a(this).getWidth() / 3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: L6 */
    public void m48179L6(boolean checkStatus) {
        String strM164796l1;
        Context applicationContext = getApplicationContext();
        if (checkStatus) {
            strM164796l1 = C40492a.m164796l1();
        } else if (this.f42823t == 1) {
            strM164796l1 = String.format(C40492a.m164796l1() + "status=%s", 0);
        } else {
            strM164796l1 = String.format(C40492a.m164796l1() + "status=%s", 1);
        }
        C35095f.m139230l(strM164796l1).m139277n().m139171a().m139159d(new C12456d(applicationContext)).observe(this, new C12455c(checkStatus));
    }

    /* renamed from: P6 */
    private void m48183P6() {
        C6934g.m25647g().m25674q(this, "", 2, String.format(C40492a.m164831s1(this.f42813j.f23564id, AccountManager.m97946E().m97969F().getPuid(), this.f42814k.f23564id), new Object[0]));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: U6 */
    public void m48192U6() {
        getSupportFragmentManager().beginTransaction().remove(this.f42816m).commitAllowingStateLoss();
        C40279a c40279a = new C40279a();
        c40279a.m163559i(this, m48167D6());
        c40279a.m163576z(this.f42806c);
        c40279a.m163574x(new C12463k());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n6 */
    public void m48221n6() {
        getSupportFragmentManager().beginTransaction().remove(this.f42816m).commitAllowingStateLoss();
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(String.format(C40492a.m164850w0(), this.f42814k.f23564id, this.f42813j.f23564id, AccountManager.m97946E().m97969F().getPuid(), 2, "", 1));
        webViewerParams.setUseClientTool(1);
        webViewerParams.setToolbarType(2);
        Intent intent = new Intent(this, (Class<?>) WebAppCommonViewer.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o6 */
    public void m48222o6() {
        getSupportFragmentManager().beginTransaction().remove(this.f42816m).commitAllowingStateLoss();
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(String.format(C40492a.m164672J0(), this.f42814k.f23564id, this.f42813j.f23564id, 1, AccountManager.m97946E().m97969F().getPuid(), "", 1));
        webViewerParams.setUseClientTool(1);
        webViewerParams.setToolbarType(2);
        Intent intent = new Intent(this, (Class<?>) WebAppCommonViewer.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: p6 */
    public void m48223p6() {
        getSupportFragmentManager().beginTransaction().remove(this.f42816m).commitAllowingStateLoss();
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(String.format(C40492a.m164704R0(), this.f42814k.f23564id, this.f42813j.f23564id, AccountManager.m97946E().m97969F().getPuid(), 1));
        webViewerParams.setUseClientTool(1);
        webViewerParams.setToolbarType(2);
        webViewerParams.setShowCloseBtnOnForwardPage(0);
        Intent intent = new Intent(this, (Class<?>) WebAppCommonViewer.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q6 */
    public void m48225q6() {
        getSupportFragmentManager().beginTransaction().remove(this.f42816m).commitAllowingStateLoss();
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(String.format(C40492a.m164746b1(), this.f42814k.f23564id, this.f42813j.f23564id, AccountManager.m97946E().m97969F().getPuid(), 1));
        webViewerParams.setUseClientTool(1);
        webViewerParams.setToolbarType(2);
        Intent intent = new Intent(this, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: r6 */
    public void m48226r6() {
        if (C16689r1.m64771c()) {
            C16689r1.m64774f(this.f42817n);
            return;
        }
        getSupportFragmentManager().beginTransaction().remove(this.f42816m).commitAllowingStateLoss();
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(C21883s.m87036e5(this.f42814k.f23564id, this.f42813j.f23564id, AccountManager.m97946E().m97969F().getPuid(), 1));
        webViewerParams.setUseClientTool(1);
        webViewerParams.setToolbarType(2);
        Intent intent = new Intent(this, (Class<?>) WebAppCommonViewer.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: s6 */
    public void m48228s6() {
        getSupportFragmentManager().beginTransaction().remove(this.f42816m).commitAllowingStateLoss();
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(String.format(C40492a.m164631A1(), this.f42814k.f23564id, this.f42813j.f23564id, AccountManager.m97946E().m97969F().getPuid(), 1));
        webViewerParams.setUseClientTool(2);
        webViewerParams.setToolbarType(2);
        Intent intent = new Intent(this, (Class<?>) WebAppCommonViewer.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: t6 */
    public void m48230t6() {
        getSupportFragmentManager().beginTransaction().remove(this.f42816m).commitAllowingStateLoss();
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(String.format(C40492a.m164661G1(), this.f42814k.f23564id, this.f42813j.f23564id, 1, AccountManager.m97946E().m97969F().getPuid(), "", 0));
        webViewerParams.setUseClientTool(1);
        webViewerParams.setToolbarType(2);
        Intent intent = new Intent(this, (Class<?>) WebAppCommonViewer.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: u6 */
    public void m48232u6() {
        getSupportFragmentManager().beginTransaction().remove(this.f42816m).commitAllowingStateLoss();
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(String.format(C40492a.m164685M1(), this.f42814k.f23564id, this.f42813j.f23564id, 1, AccountManager.m97946E().m97969F().getPuid(), "", 1));
        webViewerParams.setUseClientTool(1);
        webViewerParams.setToolbarType(2);
        Intent intent = new Intent(this, (Class<?>) WebAppCommonViewer.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: v6 */
    public void m48234v6() {
        getSupportFragmentManager().beginTransaction().remove(this.f42816m).commitAllowingStateLoss();
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(String.format(C40492a.m164821q1(), this.f42814k.f23564id, this.f42813j.f23564id, AccountManager.m97946E().m97969F().getPuid(), 1, 1));
        webViewerParams.setUseClientTool(1);
        webViewerParams.setToolbarType(2);
        Intent intent = new Intent(this, (Class<?>) WebAppCommonViewer.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: w6 */
    public void m48236w6() {
        getSupportFragmentManager().beginTransaction().remove(this.f42816m).commitAllowingStateLoss();
        Intent intent = new Intent(this, (Class<?>) EditorForTaskFragment.class);
        Bundle bundle = new Bundle();
        bundle.putString("courseId", this.f42814k.f23564id);
        bundle.putString("classId", this.f42813j.f23564id);
        bundle.putInt("mode", 0);
        bundle.putInt("from", 0);
        intent.putExtras(bundle);
        C8107h.m31046a(this, EditorForTaskFragment.class, bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: x6 */
    public void m48238x6() {
        getSupportFragmentManager().beginTransaction().remove(this.f42816m).commitAllowingStateLoss();
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(String.format(C40492a.m164714T2(), this.f42814k.f23564id, this.f42813j.f23564id, AccountManager.m97946E().m97969F().getPuid()));
        webViewerParams.setUseClientTool(1);
        webViewerParams.setToolbarType(2);
        Intent intent = new Intent(this, (Class<?>) WebAppCommonViewer.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: y6 */
    public void m48240y6() {
        getSupportFragmentManager().beginTransaction().remove(this.f42816m).commitAllowingStateLoss();
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(String.format(C40492a.m164722V2(), this.f42814k.f23564id, this.f42813j.f23564id, 1, AccountManager.m97946E().m97969F().getPuid(), ""));
        webViewerParams.setUseClientTool(1);
        webViewerParams.setToolbarType(2);
        Intent intent = new Intent(this, (Class<?>) WebAppCommonViewer.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: z6 */
    public void m48242z6() {
        getSupportFragmentManager().beginTransaction().remove(this.f42816m).commitAllowingStateLoss();
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(String.format(C40492a.m164816p1(), this.f42814k.f23564id, this.f42813j.f23564id, AccountManager.m97946E().m97969F().getPuid(), AccountManager.m97946E().m97969F().getUid(), 1, 1));
        webViewerParams.setUseClientTool(1);
        webViewerParams.setToolbarType(2);
        Intent intent = new Intent(this, (Class<?>) WebAppCommonViewer.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* renamed from: C6 */
    public final void m48243C6() {
        Context applicationContext = getApplicationContext();
        String strM164832s2 = C40492a.m164832s2(this.f42814k.f23564id, AccountManager.m97946E().m97969F().getPuid(), this.f42813j.f23564id);
        this.f42805b.setVisibility(0);
        C35095f.m139230l(strM164832s2).m139277n().m139171a().m139159d(new C12459g(applicationContext)).observe(this, new C12458f());
    }

    /* renamed from: E6 */
    public void m48244E6(boolean refresh) {
        C35095f.m139230l(C40492a.m164801m1(this.f42814k.f23564id, this.f42813j.f23564id, AccountManager.m97946E().m97969F().getPuid(), this.f42814k.role)).m139277n().m139171a().m139159d(new C12461i(getApplicationContext())).observe(this, new C12460h(refresh));
    }

    /* renamed from: S6 */
    public void m48247S6(int mode, boolean refresh) {
        m48244E6(refresh);
        if (mode == 0) {
            m48189T6(0);
            this.f42806c.setVisibility(8);
            this.f42806c.setText(getResources().getString(C8207R.string.mission_class_manager));
            this.f42808e.setTextColor(this.f42817n.getResources().getColor(C8207R.color.blue_0099ff));
            this.f42809f.setTextColor(this.f42817n.getResources().getColor(C8207R.color.color_808080));
            this.f42810g.setTextColor(this.f42817n.getResources().getColor(C8207R.color.color_808080));
            this.f42812i.setDisplayedChild(0);
            return;
        }
        if (mode == 1) {
            m48189T6(1);
            this.f42806c.setVisibility(8);
            this.f42806c.setText(getResources().getString(C8207R.string.mission_class_manager));
            this.f42808e.setTextColor(this.f42817n.getResources().getColor(C8207R.color.color_808080));
            this.f42809f.setTextColor(this.f42817n.getResources().getColor(C8207R.color.blue_0099ff));
            this.f42810g.setTextColor(this.f42817n.getResources().getColor(C8207R.color.color_808080));
            this.f42812i.setDisplayedChild(1);
            return;
        }
        if (mode == 2) {
            m48189T6(2);
            this.f42806c.setVisibility(8);
            this.f42806c.setText(getResources().getString(C8207R.string.mission_class_manager));
            this.f42808e.setTextColor(this.f42817n.getResources().getColor(C8207R.color.color_808080));
            this.f42809f.setTextColor(this.f42817n.getResources().getColor(C8207R.color.color_808080));
            this.f42810g.setTextColor(this.f42817n.getResources().getColor(C8207R.color.blue_0099ff));
            this.f42812i.setDisplayedChild(2);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void addMission(C32548f event) {
        m48247S6(event.m132450a(), true);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: m6 */
    public final void m48248m6() {
        getSupportFragmentManager().beginTransaction().remove(this.f42816m).commitAllowingStateLoss();
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(String.format(C40492a.m164830s0(), this.f42814k.f23564id, this.f42813j.f23564id, 1, AccountManager.m97946E().m97969F().getPuid()));
        webViewerParams.setUseClientTool(1);
        webViewerParams.setToolbarType(2);
        Intent intent = new Intent(this, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        int id2 = v11.getId();
        if (id2 == C8207R.id.rb_tab_left) {
            m48189T6(0);
            this.f42806c.setVisibility(8);
            this.f42806c.setText(getResources().getString(C8207R.string.mission_class_manager));
            this.f42808e.setTextColor(this.f42817n.getResources().getColor(C8207R.color.blue_0099ff));
            this.f42809f.setTextColor(this.f42817n.getResources().getColor(C8207R.color.color_808080));
            this.f42810g.setTextColor(this.f42817n.getResources().getColor(C8207R.color.color_808080));
            this.f42812i.setDisplayedChild(0);
            m48244E6(true);
        } else if (id2 == C8207R.id.rb_tab_middle) {
            m48189T6(1);
            this.f42806c.setVisibility(8);
            this.f42806c.setText(getResources().getString(C8207R.string.mission_class_manager));
            this.f42808e.setTextColor(this.f42817n.getResources().getColor(C8207R.color.color_808080));
            this.f42809f.setTextColor(this.f42817n.getResources().getColor(C8207R.color.blue_0099ff));
            this.f42810g.setTextColor(this.f42817n.getResources().getColor(C8207R.color.color_808080));
            this.f42812i.setDisplayedChild(1);
            m48244E6(true);
        } else if (id2 == C8207R.id.rb_tab_right) {
            m48189T6(2);
            this.f42806c.setVisibility(8);
            this.f42806c.setText(getResources().getString(C8207R.string.mission_class_manager));
            this.f42808e.setTextColor(this.f42817n.getResources().getColor(C8207R.color.color_808080));
            this.f42809f.setTextColor(this.f42817n.getResources().getColor(C8207R.color.color_808080));
            this.f42810g.setTextColor(this.f42817n.getResources().getColor(C8207R.color.blue_0099ff));
            this.f42812i.setDisplayedChild(2);
            m48244E6(true);
        } else if (id2 == C8207R.id.mission_chat) {
            m48170F6();
        } else if (id2 == C8207R.id.mission_add) {
            getSupportFragmentManager().beginTransaction().replace(C8207R.id.fl_operation, this.f42816m).commitAllowingStateLoss();
        } else if (id2 == C8207R.id.mission_student || id2 == C8207R.id.btn_right) {
            m48170F6();
        } else if (id2 == C8207R.id.mission_control) {
            if (this.f42823t == 1) {
                m48194V6();
            } else {
                m48179L6(false);
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.class_mission_activity);
        C8121c.m31110c(this).m31127l(this.f42803A);
        this.f42817n = this;
        this.f42821r = true;
        Intent intent = getIntent();
        this.f42813j = (Clazz) intent.getParcelableExtra("clazz");
        this.f42814k = (Course) intent.getParcelableExtra("course");
        this.f42815l = (CourseAuthority) intent.getParcelableExtra("courseAuthority");
        m48177K6();
        m48172G6();
        m48243C6();
        this.f42816m = new MissionOperationFragment();
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            extras.putInt("type", 0);
            extras.putParcelable("courseAuthority", this.f42815l);
            extras.putParcelable("course", this.f42814k);
        }
        this.f42816m.setArguments(extras);
        this.f42816m.m49904o9(new C12466n());
        EventBus.getDefault().register(this);
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        EventBus.getDefault().unregister(this);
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
        m48179L6(true);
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

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Q6 */
    public void m48184Q6() {
    }
}
