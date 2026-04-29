package com.chaoxing.mobile.fanya.p229ui;

import ae.C0133a;
import android.app.Activity;
import android.content.ComponentName;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import ax.C2815a;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.fanya.aphone.C6932e;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.gallery.AlbumSelector;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.app.InterfaceC8100a;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.chat.ChatCourseInfo;
import com.chaoxing.mobile.chat.manager.C8722h0;
import com.chaoxing.mobile.chat.manager.VoiceCallManager;
import com.chaoxing.mobile.chat.p217ui.ChattingActivity;
import com.chaoxing.mobile.clouddisk.upload.C10808c;
import com.chaoxing.mobile.course.bean.DiscussImage;
import com.chaoxing.mobile.course.bean.DiscussionDetail;
import com.chaoxing.mobile.course.persistence.C11603x;
import com.chaoxing.mobile.fanya.ClassTask;
import com.chaoxing.mobile.fanya.TaskGroup;
import com.chaoxing.mobile.fanya.p229ui.C13163b;
import com.chaoxing.mobile.fanya.p229ui.TopicDiscussionImageAdapter;
import com.chaoxing.mobile.fanya.p229ui.TopicDiscussionSettingActivity;
import com.chaoxing.mobile.group.bean.JCameraConfig;
import com.chaoxing.mobile.group.bean.JCameraResult;
import com.chaoxing.mobile.group.p230ui.AlbumGalleryActivity;
import com.chaoxing.mobile.group.p230ui.JCameraActivity;
import com.chaoxing.mobile.group.p230ui.TopicBodyFragment;
import com.chaoxing.mobile.group.widget.TopicGridView;
import com.chaoxing.mobile.webapp.C23365x;
import com.chaoxing.mobile.webapp.jsprotocal.web.C23252g;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerFragment;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.screencast.ClassCastScreenManager;
import com.fanzhou.C25727R;
import com.fanzhou.common.AlbumItem;
import com.fanzhou.common.PreviewConfig;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import de.C32518b;
import ie.C33960f;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONArray;
import org.json.JSONObject;
import p1063wv.C41240a;
import p1063wv.C41243d;
import p514df.C32548f;
import p740le.C37443h;
import p921rh.C39569b;
import tf.C40279a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ClassTopicDiscussionActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: F */
    public static final int f43485F = 43521;

    /* renamed from: G */
    public static final int f43486G = 43522;

    /* renamed from: H */
    public static final int f43487H = 43523;

    /* renamed from: I */
    public static final int f43488I = 43524;

    /* renamed from: J */
    public static final int f43489J = 43525;

    /* renamed from: K */
    public static final int f43490K = 0;

    /* renamed from: L */
    public static final int f43491L = 1;

    /* renamed from: M */
    public static final int f43492M = 200;

    /* renamed from: N */
    public static final int f43493N = 13107;

    /* renamed from: O */
    public static final int f43494O = 1;

    /* renamed from: P */
    public static final int f43495P = 2;

    /* renamed from: C */
    public String f43498C;

    /* renamed from: E */
    public C40279a f43500E;

    /* renamed from: a */
    public CToolbar f43501a;

    /* renamed from: b */
    public View f43502b;

    /* renamed from: c */
    public EditText f43503c;

    /* renamed from: d */
    public ImageView f43504d;

    /* renamed from: e */
    public TopicGridView f43505e;

    /* renamed from: f */
    public TextView f43506f;

    /* renamed from: g */
    public TextView f43507g;

    /* renamed from: h */
    public View f43508h;

    /* renamed from: m */
    public DiscussImage f43513m;

    /* renamed from: n */
    public C13163b f43514n;

    /* renamed from: o */
    public Course f43515o;

    /* renamed from: p */
    public Clazz f43516p;

    /* renamed from: q */
    public TaskGroup f43517q;

    /* renamed from: r */
    public ClassTask f43518r;

    /* renamed from: z */
    public int f43526z;

    /* renamed from: i */
    public ArrayList<DiscussImage> f43509i = new ArrayList<>();

    /* renamed from: j */
    public List<DiscussImage> f43510j = new ArrayList();

    /* renamed from: k */
    public ArrayList<Clazz> f43511k = new ArrayList<>();

    /* renamed from: l */
    public int f43512l = 9;

    /* renamed from: s */
    public long f43519s = 86400000;

    /* renamed from: t */
    public int f43520t = 0;

    /* renamed from: u */
    public int f43521u = -1;

    /* renamed from: v */
    public int f43522v = -1;

    /* renamed from: w */
    public int f43523w = 0;

    /* renamed from: x */
    public int f43524x = 1;

    /* renamed from: y */
    public long f43525y = 10;

    /* renamed from: A */
    public int f43496A = 0;

    /* renamed from: B */
    public String f43497B = "";

    /* renamed from: D */
    public CToolbar.InterfaceC8173c f43499D = new C12692k();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTopicDiscussionActivity$a */
    public class C12682a implements Observer<C32518b<Result>> {
        public C12682a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> apiResponse) {
            if (apiResponse.m132375f()) {
                ClassTopicDiscussionActivity.this.f43508h.setVisibility(0);
                ClassTopicDiscussionActivity.this.f43506f.setEnabled(false);
            } else if (apiResponse.m132376g()) {
                ClassTopicDiscussionActivity.this.f43508h.setVisibility(8);
                ClassTopicDiscussionActivity.this.m49191g6(apiResponse.f125855c);
            } else if (apiResponse.m132373d()) {
                ClassTopicDiscussionActivity.this.f43508h.setVisibility(8);
                ClassTopicDiscussionActivity.this.f43506f.setEnabled(true);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTopicDiscussionActivity$b */
    public class C12683b implements Observer<C32518b<Result>> {
        public C12683b() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> apiResponse) {
            if (apiResponse.m132375f()) {
                ClassTopicDiscussionActivity.this.f43507g.setEnabled(false);
                ClassTopicDiscussionActivity.this.f43508h.setVisibility(0);
            } else if (apiResponse.m132376g()) {
                ClassTopicDiscussionActivity.this.f43508h.setVisibility(8);
                ClassTopicDiscussionActivity.this.m49198t6(apiResponse.f125855c);
            } else if (apiResponse.m132373d()) {
                ClassTopicDiscussionActivity.this.f43507g.setEnabled(true);
                ClassTopicDiscussionActivity.this.f43508h.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTopicDiscussionActivity$c */
    public class C12684c implements Observer<C32518b<Result>> {
        public C12684c() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> apiResponse) {
            if (apiResponse.m132375f()) {
                ClassTopicDiscussionActivity.this.f43508h.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                ClassTopicDiscussionActivity.this.f43508h.setVisibility(8);
                ClassTopicDiscussionActivity.this.m49190e6(apiResponse.f125855c);
            } else if (apiResponse.m132373d()) {
                ClassTopicDiscussionActivity.this.f43508h.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTopicDiscussionActivity$d */
    public class C12685d implements Observer<C32518b<Result>> {
        public C12685d() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> apiResponse) {
            if (apiResponse.m132375f()) {
                ClassTopicDiscussionActivity.this.f43508h.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                ClassTopicDiscussionActivity.this.f43508h.setVisibility(8);
                ClassTopicDiscussionActivity.this.m49191g6(apiResponse.f125855c);
            } else if (apiResponse.m132373d()) {
                ClassTopicDiscussionActivity.this.f43508h.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTopicDiscussionActivity$e */
    public class C12686e extends C2815a<ArrayList<Attachment>> {
        public C12686e() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTopicDiscussionActivity$f */
    public class C12687f implements Observer<Course> {
        public C12687f() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Course course) {
            if (course != null) {
                ClassTopicDiscussionActivity.this.f43515o = course;
                if (!ClassTopicDiscussionActivity.this.f43515o.clazzList.isEmpty() && ClassTopicDiscussionActivity.this.f43516p != null) {
                    Iterator<Clazz> it = ClassTopicDiscussionActivity.this.f43515o.clazzList.iterator();
                    while (it.hasNext()) {
                        Clazz next = it.next();
                        if (C26117w.m106852d(ClassTopicDiscussionActivity.this.f43516p.f23564id, next.f23564id)) {
                            ClassTopicDiscussionActivity.this.f43516p = next;
                        }
                    }
                }
            }
            ClassTopicDiscussionActivity.this.m49184X5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTopicDiscussionActivity$g */
    public class C12688g implements TopicGridView.InterfaceC15992d {

        /* renamed from: a */
        public final /* synthetic */ TopicDiscussionImageAdapter f43533a;

        public C12688g(final TopicDiscussionImageAdapter val$adpater) {
            this.f43533a = val$adpater;
        }

        @Override // com.chaoxing.mobile.group.widget.TopicGridView.InterfaceC15992d
        /* renamed from: a */
        public void mo49206a(View v11, int position) {
            DiscussImage discussImageM50709c = this.f43533a.m50709c(position);
            if (discussImageM50709c == null) {
                return;
            }
            if (discussImageM50709c.getSelectType() == TopicDiscussionImageAdapter.SELECT_TYPE.SELECT_TYPE_ADD.ordinal()) {
                ClassTopicDiscussionActivity.this.m49171G5();
            } else {
                ClassTopicDiscussionActivity.this.m49192k6(position);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTopicDiscussionActivity$h */
    public class C12689h implements TopicDiscussionImageAdapter.InterfaceC13147b {
        public C12689h() {
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.TopicDiscussionImageAdapter.InterfaceC13147b
        /* renamed from: a */
        public void mo49207a(int position) {
            ClassTopicDiscussionActivity.this.m49161q6(position);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTopicDiscussionActivity$i */
    public class DialogInterfaceOnClickListenerC12690i implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC12690i() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTopicDiscussionActivity$j */
    public class DialogInterfaceOnClickListenerC12691j implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f43537a;

        public DialogInterfaceOnClickListenerC12691j(final int val$position) {
            this.f43537a = val$position;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ClassTopicDiscussionActivity.this.m49177O5(this.f43537a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTopicDiscussionActivity$k */
    public class C12692k implements CToolbar.InterfaceC8173c {
        public C12692k() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar cToolbar, View view) {
            if (view != ClassTopicDiscussionActivity.this.f43501a.getRightAction()) {
                if (view == ClassTopicDiscussionActivity.this.f43501a.getLeftAction()) {
                    ClassTopicDiscussionActivity.this.finish();
                    return;
                }
                return;
            }
            TopicDiscussionSettingActivity.Params params = new TopicDiscussionSettingActivity.Params();
            params.setTime(ClassTopicDiscussionActivity.this.f43519s);
            params.setNoAllowReply(ClassTopicDiscussionActivity.this.f43520t);
            params.setAllowViewReply(ClassTopicDiscussionActivity.this.f43524x);
            params.setEnableReplyTimes(ClassTopicDiscussionActivity.this.f43522v);
            params.setEnableReplyWords(ClassTopicDiscussionActivity.this.f43521u);
            params.setUrgePrompt(ClassTopicDiscussionActivity.this.f43523w);
            params.setPromptBeforeTime(ClassTopicDiscussionActivity.this.f43525y);
            TopicDiscussionSettingActivity.m50726s5(ClassTopicDiscussionActivity.this, params, ClassTopicDiscussionActivity.f43489J);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTopicDiscussionActivity$l */
    public class C12693l implements C40279a.h {
        public C12693l() {
        }

        @Override // tf.C40279a.h
        /* renamed from: a */
        public void mo26404a(String item) {
            if (C26117w.m106852d(item, ClassTopicDiscussionActivity.this.getResources().getString(C8207R.string.choose_camera))) {
                ClassTopicDiscussionActivity.this.m49157j6();
            } else if (C26117w.m106852d(item, ClassTopicDiscussionActivity.this.getResources().getString(C8207R.string.choose_pick))) {
                ClassTopicDiscussionActivity classTopicDiscussionActivity = ClassTopicDiscussionActivity.this;
                classTopicDiscussionActivity.m49175K5(classTopicDiscussionActivity, ClassTopicDiscussionActivity.f43486G);
            }
        }

        @Override // tf.C40279a.h
        public void onCancel() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTopicDiscussionActivity$m */
    public class C12694m implements C13163b.m {
        public C12694m() {
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.C13163b.m
        /* renamed from: a */
        public void mo49208a() {
            ClassTopicDiscussionActivity.this.m49189d6(false);
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.C13163b.m
        /* renamed from: b */
        public void mo49209b(TaskGroup taskGroup) {
            ClassTopicDiscussionActivity.this.f43517q = taskGroup;
            ClassTopicDiscussionActivity.this.m49199u6(0);
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.C13163b.m
        /* renamed from: c */
        public void mo49210c() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTopicDiscussionActivity$n */
    public class C12695n implements Observer<Object> {

        /* renamed from: a */
        public final /* synthetic */ JSONArray f43542a;

        /* renamed from: b */
        public final /* synthetic */ int f43543b;

        public C12695n(final JSONArray val$jsonArray, final int val$createType) {
            this.f43542a = val$jsonArray;
            this.f43543b = val$createType;
        }

        @Override // androidx.lifecycle.Observer
        public void onChanged(@Nullable Object object) {
            ClassTopicDiscussionActivity.this.f43508h.setVisibility(8);
            if (object instanceof List) {
                for (JSONObject jSONObject : (List) object) {
                    jSONObject.remove("localUri");
                    this.f43542a.put(jSONObject);
                }
                if (this.f43543b == 0) {
                    ClassTopicDiscussionActivity.this.m49176L5(this.f43542a.toString());
                } else {
                    ClassTopicDiscussionActivity.this.m49197s6(this.f43542a.toString());
                }
            }
        }
    }

    /* renamed from: b6 */
    private List<String> m49148b6() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(getResources().getString(C8207R.string.choose_camera));
        arrayList.add(getResources().getString(C8207R.string.choose_pick));
        return arrayList;
    }

    /* renamed from: i6 */
    private boolean m49155i6() {
        return this.f43518r != null;
    }

    private void initView() {
        this.f43501a = (CToolbar) findViewById(C8207R.id.topBar);
        this.f43502b = findViewById(C8207R.id.option_bar);
        EditText editText = (EditText) findViewById(C8207R.id.etTheme);
        this.f43503c = editText;
        editText.requestFocus();
        this.f43504d = (ImageView) findViewById(C8207R.id.ivCamera);
        this.f43505e = (TopicGridView) findViewById(C8207R.id.imgGrid);
        this.f43506f = (TextView) findViewById(C8207R.id.tvSave);
        this.f43507g = (TextView) findViewById(C8207R.id.tvStart);
        View viewFindViewById = findViewById(C8207R.id.pbWait);
        this.f43508h = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f43501a.getRightAction().setText(C8207R.string.setting);
        this.f43501a.setOnActionClickListener(this.f43499D);
        this.f43501a.getRightAction().setTextColor(Color.parseColor("#0099ff"));
        if (this.f43518r == null) {
            this.f43501a.getRightAction().setVisibility(0);
            this.f43502b.setVisibility(0);
        } else {
            this.f43501a.getRightAction().setVisibility(8);
            this.f43502b.setVisibility(8);
        }
        this.f43501a.getTitleView().setText(C8207R.string.attach_topic);
        TopicDiscussionImageAdapter topicDiscussionImageAdapter = new TopicDiscussionImageAdapter(this, this.f43510j);
        this.f43505e.setAdpter(topicDiscussionImageAdapter);
        this.f43505e.setOnItemClickListener(new C12688g(topicDiscussionImageAdapter));
        topicDiscussionImageAdapter.m50711e(new C12689h());
        this.f43504d.setOnClickListener(this);
        this.f43506f.setOnClickListener(this);
        this.f43506f.setVisibility(0);
        this.f43507g.setOnClickListener(this);
        DiscussImage discussImage = new DiscussImage();
        this.f43513m = discussImage;
        discussImage.setSelectType(TopicDiscussionImageAdapter.SELECT_TYPE.SELECT_TYPE_ADD.ordinal());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j6 */
    public void m49157j6() {
        JCameraConfig.C13697b c13697b = new JCameraConfig.C13697b();
        c13697b.m52633h(9 - this.f43509i.size());
        c13697b.m52642q(true);
        c13697b.m52641p(257);
        if (VoiceCallManager.m32820i0()) {
            c13697b.m52640o("正在语音通话，请稍后再试");
        }
        JCameraActivity.m58700j6(this, c13697b.m52626a(), 43521);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q6 */
    public void m49161q6(int position) {
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.m24879v(getResources().getString(C8207R.string.course_discuss_img_delete));
        customerDialog.m24864I(getResources().getString(C8207R.string.cancel), new DialogInterfaceOnClickListenerC12690i());
        customerDialog.m24869N(getResources().getString(C25727R.string.delete), new DialogInterfaceOnClickListenerC12691j(position));
        customerDialog.show();
    }

    /* renamed from: r6 */
    private void m49162r6() {
        C40279a c40279a = new C40279a();
        this.f43500E = c40279a;
        c40279a.m163559i(this, m49148b6());
        this.f43500E.m163574x(new C12693l());
        this.f43500E.m163576z(this.f43501a);
    }

    /* renamed from: H5 */
    public final void m49172H5(Uri item) {
        if (item == null) {
            return;
        }
        this.f43509i.add(m49185Y5(item));
        this.f43510j.clear();
        this.f43510j.addAll(this.f43509i);
        this.f43510j.add(this.f43513m);
        this.f43505e.m61871d();
        if (this.f43510j.isEmpty()) {
            this.f43505e.setVisibility(8);
            this.f43504d.setVisibility(0);
        } else {
            this.f43504d.setVisibility(8);
            this.f43505e.setVisibility(0);
        }
        if (this.f43510j.isEmpty()) {
            this.f43504d.setVisibility(0);
        } else {
            this.f43504d.setVisibility(8);
        }
    }

    /* renamed from: I5 */
    public final void m49173I5(List<DiscussImage> items) {
        if (items == null) {
            return;
        }
        this.f43509i.clear();
        this.f43510j.clear();
        this.f43509i.addAll(items);
        this.f43510j.addAll(this.f43509i);
        this.f43510j.add(this.f43513m);
        this.f43505e.m61871d();
        if (this.f43510j.isEmpty()) {
            this.f43505e.setVisibility(8);
            this.f43504d.setVisibility(0);
        } else {
            this.f43504d.setVisibility(8);
            this.f43505e.setVisibility(0);
        }
        if (this.f43510j.isEmpty()) {
            this.f43504d.setVisibility(0);
        } else {
            this.f43504d.setVisibility(8);
        }
    }

    /* renamed from: J5 */
    public final void m49174J5(List<Uri> items) {
        this.f43509i.clear();
        this.f43510j.clear();
        if (items != null && !items.isEmpty()) {
            this.f43509i.addAll(m49186Z5(items));
            this.f43510j.addAll(this.f43509i);
            this.f43510j.add(this.f43513m);
        }
        this.f43505e.m61871d();
        if (this.f43510j.isEmpty()) {
            this.f43505e.setVisibility(8);
            this.f43504d.setVisibility(0);
        } else {
            this.f43504d.setVisibility(8);
            this.f43505e.setVisibility(0);
        }
        if (this.f43510j.isEmpty()) {
            this.f43504d.setVisibility(0);
        } else {
            this.f43504d.setVisibility(8);
        }
    }

    /* renamed from: L5 */
    public final void m49176L5(String picJson) {
        String strTrim = this.f43503c.getText().toString().trim();
        if (this.f43518r != null) {
            m49178P5(strTrim, picJson);
            return;
        }
        Iterator<Clazz> it = this.f43511k.iterator();
        String strSubstring = "";
        while (it.hasNext()) {
            strSubstring = strSubstring + it.next().f23564id + ",";
        }
        if (!C26117w.m106865q(strSubstring)) {
            strSubstring = strSubstring.substring(0, strSubstring.length() - 1);
        }
        m49194n6(strTrim, picJson, strSubstring);
    }

    /* renamed from: O5 */
    public final void m49177O5(int position) {
        this.f43509i.remove(position);
        this.f43510j.remove(position);
        this.f43505e.m61871d();
        if (this.f43509i.size() == 0) {
            this.f43505e.setVisibility(8);
            this.f43504d.setVisibility(0);
        }
    }

    /* renamed from: R5 */
    public final String m49179R5(Result data) {
        JSONArray jSONArray;
        String rawData;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONArray = new JSONArray();
            rawData = data.getRawData();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        if (C26117w.m106867s(rawData)) {
            return jSONObject.toString();
        }
        JSONObject jSONObjectOptJSONObject = new JSONObject(rawData).optJSONObject("attachmentMessage");
        if (jSONObjectOptJSONObject != null) {
            jSONArray.put(jSONObjectOptJSONObject);
        }
        jSONObject.put("message", jSONArray);
        return jSONObject.toString();
    }

    /* renamed from: T5 */
    public String m49180T5(String classId) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("typeflag", C23252g.f85767t);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("classId", classId);
            jSONObject.put(C39569b.a.f143600m, jSONObject2);
            return jSONObject.toString();
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: U5 */
    public final String m49181U5() {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("classId", this.f43516p.f23564id);
            jSONObject2.put("name", this.f43516p.name);
            jSONObject.put("clazz", jSONObject2);
            jSONObject.put("typeflag", C23252g.f85750G);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        return jSONObject.toString();
    }

    /* renamed from: V5 */
    public final ArrayList<Clazz> m49182V5() {
        ArrayList<Clazz> arrayList = new ArrayList<>();
        ArrayList<Clazz> arrayList2 = this.f43515o.clazzList;
        if (arrayList2 != null) {
            arrayList.addAll(arrayList2);
            if (this.f43516p != null) {
                Iterator<Clazz> it = arrayList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Clazz next = it.next();
                    if (C26117w.m106852d(next.f23564id, this.f43516p.f23564id)) {
                        arrayList.remove(next);
                        break;
                    }
                }
            }
        }
        return arrayList;
    }

    /* renamed from: W5 */
    public final void m49183W5() {
        C6932e.m25629k(this, this.f43515o.f23564id, this, new C12687f());
    }

    /* renamed from: X5 */
    public final void m49184X5() {
        C11603x.m44687f().m44690d(C21883s.m87020d4(this.f43518r.getAid())).observe(this, new C12684c());
    }

    /* renamed from: Y5 */
    public final DiscussImage m49185Y5(Uri item) {
        DiscussImage discussImage = new DiscussImage();
        discussImage.setUri(item);
        return discussImage;
    }

    /* renamed from: Z5 */
    public final List<DiscussImage> m49186Z5(List<Uri> items) {
        ArrayList arrayList = new ArrayList();
        for (Uri uri : items) {
            DiscussImage discussImage = new DiscussImage();
            discussImage.setUri(uri);
            arrayList.add(discussImage);
        }
        return arrayList;
    }

    /* renamed from: a6 */
    public final List<DiscussImage> m49187a6(List<String> items) {
        ArrayList arrayList = new ArrayList();
        for (String str : items) {
            DiscussImage discussImage = new DiscussImage();
            discussImage.setImageUrl(str);
            arrayList.add(discussImage);
        }
        return arrayList;
    }

    /* renamed from: c6 */
    public final ArrayList<AlbumItem> m49188c6() {
        ArrayList<AlbumItem> arrayList = new ArrayList<>();
        ArrayList<DiscussImage> arrayList2 = this.f43509i;
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            Iterator<DiscussImage> it = this.f43509i.iterator();
            while (it.hasNext()) {
                DiscussImage next = it.next();
                if (next != null) {
                    AlbumItem albumItem = new AlbumItem();
                    if (next.getUri() != null) {
                        albumItem.setFromServer(false);
                        albumItem.setMediaPath(next.getUri().toString());
                    } else {
                        albumItem.setFromServer(true);
                        albumItem.setMediaUrl(next.getImageUrl());
                    }
                    PreviewConfig config = albumItem.getConfig();
                    if (config == null) {
                        config = new PreviewConfig();
                    }
                    config.setEdit(1);
                    config.setReplace(1);
                    config.setShowOpt(1);
                    albumItem.setConfig(config);
                    arrayList.add(albumItem);
                }
            }
        }
        return arrayList;
    }

    /* renamed from: d6 */
    public final void m49189d6(boolean singleChoose) {
        Bundle bundle = new Bundle();
        ArrayList<Clazz> arrayListM49182V5 = m49182V5();
        bundle.putString("courseId", this.f43515o.f23564id);
        bundle.putBoolean("singleChoose", singleChoose);
        bundle.putParcelableArrayList("clazzList", arrayListM49182V5);
        bundle.putParcelableArrayList("selectedClazz", this.f43511k);
        C13163b.m50746A(this, bundle, f43488I);
    }

    /* renamed from: e6 */
    public final void m49190e6(Result data) {
        if (data == null || data.getData() == null) {
            return;
        }
        DiscussionDetail discussionDetail = (DiscussionDetail) data.getData();
        this.f43503c.setText(discussionDetail.getName() == null ? "" : discussionDetail.getName());
        EditText editText = this.f43503c;
        editText.setSelection(editText.getText().length());
        if (discussionDetail.getImagesInfos() != null) {
            this.f43510j.clear();
            this.f43509i.clear();
            for (DiscussImage discussImage : discussionDetail.getImagesInfos()) {
                this.f43509i.add(discussImage);
                this.f43510j.add(discussImage);
            }
            this.f43510j.add(this.f43513m);
        }
        if (this.f43509i.size() > 0) {
            this.f43504d.setVisibility(8);
            this.f43505e.setVisibility(0);
            this.f43505e.m61871d();
        }
        this.f43520t = discussionDetail.getNoAllowReply();
        this.f43521u = discussionDetail.getEnableReplyWords();
        this.f43524x = discussionDetail.getAllowViewReply();
        this.f43522v = discussionDetail.getEnableReplyTimes();
        this.f43523w = discussionDetail.getIsPrompt();
        this.f43525y = discussionDetail.getPromptBeforeTime();
        if (discussionDetail.getDetail() != null && discussionDetail.getDetail().getTimeLong() != null) {
            this.f43519s = discussionDetail.getDetail().getTimeLong().longValue();
        }
        this.f43501a.getRightAction().setVisibility(0);
        this.f43502b.setVisibility(0);
    }

    /* renamed from: k6 */
    public final void m49192k6(int position) {
        Intent intent = new Intent();
        intent.setClass(this, AlbumGalleryActivity.class);
        intent.putExtra(C41240a.f149751n, m49188c6());
        intent.putExtra("position", position);
        startActivityForResult(intent, f43487H);
    }

    /* renamed from: p6 */
    public final void m49196p6() {
        if (this.f43514n == null) {
            C13163b c13163b = new C13163b(this);
            this.f43514n = c13163b;
            c13163b.m50775J(this.f43515o);
            this.f43514n.m50773H(new C12694m());
            ArrayList<Clazz> arrayList = this.f43515o.clazzList;
            if (arrayList == null || arrayList.size() > 1) {
                this.f43514n.m50774I(8);
            } else {
                this.f43514n.m50774I(8);
            }
            this.f43514n.m50767B(this);
        }
        this.f43514n.m50777L(findViewById(C8207R.id.parentView));
    }

    /* renamed from: s6 */
    public final void m49197s6(String picJson) {
        String strTrim = this.f43503c.getText().toString().trim();
        String puid = AccountManager.m97946E().m97969F().getPuid();
        String strM87058fc = C21883s.m87058fc();
        new Bundle().putString("apiUrl", strM87058fc);
        HashMap<String, Object> map = new HashMap<>();
        try {
            map.put("title", strTrim);
            map.put("picobjectid", picJson);
            map.put("courseId", this.f43515o.f23564id);
            Clazz clazz = this.f43516p;
            if (clazz != null) {
                map.put("classId", clazz.f23564id);
            }
            if (this.f43496A == 13107) {
                map.put("isTeachingCalendar", 1);
            }
            map.put("toClassId", this.f43516p.f23564id);
            map.put("puid", puid);
            map.put("timelong", Long.valueOf(this.f43519s));
            map.put("noAllowReply", Integer.valueOf(this.f43520t));
            map.put("allowViewReply", Integer.valueOf(this.f43524x));
            map.put("enableReplyWords", Integer.valueOf(this.f43521u));
            map.put("enableReplyTimes", Integer.valueOf(this.f43522v));
            map.put("isPrompt", Integer.valueOf(this.f43523w));
            map.put("promptBeforeTime", Long.valueOf(this.f43525y));
            if (this.f43518r != null) {
                map.put("activePriId", this.f43518r.getAid() + "");
            }
            if (!C26117w.m106867s(this.f43497B)) {
                JSONObject jSONObject = new JSONObject(this.f43497B);
                Iterator itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String str = (String) itKeys.next();
                    map.put(str, jSONObject.optString(str));
                }
            }
            C11603x.m44687f().m44695j(strM87058fc, map).observe(this, new C12683b());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: u6 */
    public final void m49199u6(int createType) {
        String strTrim = this.f43503c.getText().toString().trim();
        if (!C26117w.m106867s(strTrim) && strTrim.length() == 200) {
            C6518a.m23606k(this, String.format(getString(C8207R.string.theme_name_count_tip), 200)).m23623s();
            return;
        }
        ArrayList<DiscussImage> arrayList = this.f43509i;
        if (arrayList != null && !arrayList.isEmpty()) {
            m49200v6(createType);
        } else if (createType == 0) {
            m49176L5("");
        } else {
            m49197s6("");
        }
    }

    /* renamed from: v6 */
    public final void m49200v6(int createType) {
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArray = new JSONArray();
        try {
            Iterator<DiscussImage> it = this.f43509i.iterator();
            while (it.hasNext()) {
                DiscussImage next = it.next();
                if (next == null || next.getUri() == null) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("objectid", next.getObjectid());
                    jSONObject.put("width", next.getWidth());
                    jSONObject.put("height", next.getHeight());
                    jSONObject.put("size", next.getSize());
                    jSONObject.put("resid", next.getResid());
                    jSONArray.put(jSONObject);
                } else {
                    arrayList.add(next.getUri());
                }
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        if (!arrayList.isEmpty() || jSONArray.length() <= 0) {
            this.f43508h.setVisibility(0);
            C10808c.m41099q().m41108l(this, arrayList, new C12695n(jSONArray, createType));
            return;
        }
        String string = jSONArray.toString();
        if (createType == 0) {
            m49176L5(string);
        } else {
            m49197s6(string);
        }
    }

    /* renamed from: G5 */
    public void m49171G5() {
        C37443h.m153810a(getWindow().getDecorView());
        if (this.f43509i.size() >= this.f43512l) {
            C6518a.m23606k(this, String.format(getString(C8207R.string.discussion_pic_max), Integer.valueOf(this.f43512l))).m23623s();
        } else {
            m49162r6();
        }
    }

    /* renamed from: K5 */
    public void m49175K5(Activity activity, int requestCode) {
        AlbumSelector.m27593c().m27601d(2).m27604g(this.f43512l - this.f43509i.size()).m27605h(true).m27603f(new ArrayList()).m27606i(AlbumSelector.UriMode.MEDIA).m27609l(this, requestCode);
    }

    /* renamed from: P5 */
    public final void m49178P5(String title, String picJson) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        String strM86607Ab = C21883s.m86607Ab();
        HashMap<String, Object> map = new HashMap<>();
        try {
            map.put("title", title);
            map.put("picobjectid", picJson);
            map.put("courseId", this.f43515o.f23564id);
            Clazz clazz = this.f43516p;
            if (clazz != null) {
                map.put("classId", clazz.f23564id);
            }
            map.put("puid", puid);
            map.put("activePriId", this.f43518r.getAid() + "");
            if (this.f43496A == 13107) {
                map.put("isTeachingCalendar", 1);
            }
            map.put("timelong", Long.valueOf(this.f43519s));
            map.put("noAllowReply", Integer.valueOf(this.f43520t));
            map.put("allowViewReply", Integer.valueOf(this.f43524x));
            map.put("enableReplyWords", Integer.valueOf(this.f43521u));
            map.put("enableReplyTimes", Integer.valueOf(this.f43522v));
            map.put("isPrompt", Integer.valueOf(this.f43523w));
            map.put("promptBeforeTime", Long.valueOf(this.f43525y));
            if (!C26117w.m106867s(this.f43497B)) {
                JSONObject jSONObject = new JSONObject(this.f43497B);
                Iterator itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String str = (String) itKeys.next();
                    map.put(str, jSONObject.optString(str));
                }
            }
            C11603x.m44687f().m44691e(strM86607Ab, map).observe(this, new C12685d());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: g6 */
    public final void m49191g6(Result data) {
        WebAppViewerFragment webAppViewerFragmentM93662d;
        if (data.getStatus() == 1) {
            if (this.f43496A == 13107 && !m49155i6()) {
                m49195o6(data);
            }
            if (!C26117w.m106867s(this.f43498C) && (webAppViewerFragmentM93662d = C23365x.m93659c().m93662d(this.f43498C)) != null) {
                webAppViewerFragmentM93662d.m93507Ha("CLIENT_WEB_EXTRAINFO", m49181U5());
                if (!m49155i6()) {
                    webAppViewerFragmentM93662d.m93507Ha("CLIENT_WEB_EXTRAINFO", m49179R5(data));
                }
            }
            EventBus.getDefault().post(new C32548f(0));
            setResult(-1);
            finish();
            return;
        }
        String message = data.getMessage();
        if (C26117w.m106865q(message)) {
            message = "保存失败";
        }
        this.f43506f.setEnabled(true);
        C6518a.m23606k(this, message).m23623s();
    }

    /* renamed from: m6 */
    public final void m49193m6(Result data) {
        JSONArray jSONArrayOptJSONArray;
        ChatCourseInfo chatCourseInfo;
        try {
            String rawData = data.getRawData();
            if (!C26117w.m106867s(rawData) && (jSONArrayOptJSONArray = new JSONObject(rawData).optJSONArray("activesArray")) != null && jSONArrayOptJSONArray.length() > 0) {
                for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
                    JSONObject jSONObject = jSONArrayOptJSONArray.getJSONObject(0);
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("courseChatInfo");
                    if (jSONObjectOptJSONObject != null) {
                        chatCourseInfo = (ChatCourseInfo) C41243d.m166798a().m107935r(jSONObjectOptJSONObject.toString(), ChatCourseInfo.class);
                    } else {
                        chatCourseInfo = null;
                    }
                    ArrayList<? extends Parcelable> arrayList = (ArrayList) C41243d.m166798a().m107936s(jSONObject.optJSONArray("message").toString(), new C12686e().m2969g());
                    if (jSONObject.optBoolean("openChatView", true)) {
                        ComponentName callingActivity = getCallingActivity();
                        if (callingActivity != null && ChattingActivity.class.isAssignableFrom(Class.forName(callingActivity.getClassName()))) {
                            Intent intent = new Intent();
                            intent.putParcelableArrayListExtra("attachmentList", arrayList);
                            setResult(-1, intent);
                            finish();
                            return;
                        }
                    } else if (chatCourseInfo != null && !C26117w.m106867s(chatCourseInfo.getChatid())) {
                        new C8722h0(this).m33446g(chatCourseInfo.getChatid(), true, arrayList);
                    }
                }
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: n6 */
    public final void m49194n6(String title, String picJson, String otherClassIds) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        String strM86607Ab = C21883s.m86607Ab();
        HashMap<String, Object> map = new HashMap<>();
        try {
            map.put("title", title);
            map.put("picobjectid", picJson);
            map.put("courseId", this.f43515o.f23564id);
            Clazz clazz = this.f43516p;
            if (clazz != null) {
                map.put("classId", clazz.f23564id);
            }
            if (this.f43496A == 13107) {
                map.put("isTeachingCalendar", 1);
            }
            map.put("puid", puid);
            if (!C26117w.m106867s(otherClassIds)) {
                map.put("asynId", otherClassIds);
            }
            if (this.f43517q != null) {
                map.put("planId", this.f43517q.getId() + "");
            }
            map.put("timelong", Long.valueOf(this.f43519s));
            map.put("noAllowReply", Integer.valueOf(this.f43520t));
            map.put("allowViewReply", Integer.valueOf(this.f43524x));
            map.put("enableReplyWords", Integer.valueOf(this.f43521u));
            map.put("enableReplyTimes", Integer.valueOf(this.f43522v));
            if (!C26117w.m106867s(this.f43497B)) {
                JSONObject jSONObject = new JSONObject(this.f43497B);
                Iterator itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String str = (String) itKeys.next();
                    map.put(str, jSONObject.optString(str));
                }
            }
            C11603x.m44687f().m44694i(strM86607Ab, map).observe(this, new C12682a());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: o6 */
    public final void m49195o6(Result data) {
        try {
            String rawData = data.getRawData();
            if (C26117w.m106867s(rawData)) {
                return;
            }
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
            JSONObject jSONObjectOptJSONObject = new JSONObject(rawData).optJSONObject("attachmentMessage");
            if (jSONObjectOptJSONObject != null) {
                arrayList.add((Attachment) C0133a.m637b(jSONObjectOptJSONObject.toString(), Attachment.class));
            }
            if (previousActivity() instanceof InterfaceC8100a) {
                Bundle bundle = new Bundle();
                bundle.putParcelableArrayList("list", arrayList);
                ((InterfaceC8100a) previousActivity()).sendMessage(65369, bundle);
            }
            Intent intent = new Intent();
            intent.putExtra("attachmentList", arrayList);
            setResult(-1, intent);
            finish();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        TopicDiscussionSettingActivity.Params params;
        JCameraResult jCameraResult;
        List<Uri> imageUris;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 43521) {
            if (resultCode == -1 && data != null && (jCameraResult = (JCameraResult) data.getParcelableExtra("data")) != null && jCameraResult.getOptMode() == 1 && (imageUris = jCameraResult.getImageUris()) != null && !imageUris.isEmpty()) {
                Iterator<Uri> it = imageUris.iterator();
                while (it.hasNext()) {
                    m49172H5(it.next());
                }
                return;
            }
            return;
        }
        if (requestCode == 43522) {
            if (resultCode == -1) {
                List<Uri> selectedList = AlbumSelector.m27595e(data).getSelectedList();
                if (!selectedList.isEmpty()) {
                    Iterator<Uri> it2 = selectedList.iterator();
                    while (it2.hasNext()) {
                        m49172H5(it2.next());
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (requestCode == 43524) {
            if (data != null) {
                this.f43511k.clear();
                ArrayList parcelableArrayList = data.getExtras().getParcelableArrayList("selectedClazz");
                if (parcelableArrayList != null) {
                    this.f43511k.addAll(parcelableArrayList);
                }
                int size = 0;
                if (this.f43526z == 1 && !this.f43511k.isEmpty()) {
                    this.f43516p = this.f43511k.get(0);
                    if (previousActivity() instanceof InterfaceC8100a) {
                        Bundle bundle = new Bundle();
                        bundle.putString("value", m49180T5(this.f43516p.f23564id));
                        ((InterfaceC8100a) previousActivity()).sendMessage(14720, bundle);
                    }
                    m49199u6(this.f43526z);
                }
                if (this.f43514n != null) {
                    if (parcelableArrayList != null) {
                        size = parcelableArrayList.size();
                    }
                    this.f43514n.m50779v(size);
                    return;
                }
                return;
            }
            return;
        }
        if (requestCode == 43523) {
            if (resultCode == -1 && data != null) {
                List<AlbumItem> list = (List) data.getSerializableExtra(C41240a.f149751n);
                ArrayList arrayList = new ArrayList();
                for (AlbumItem albumItem : list) {
                    DiscussImage discussImage = new DiscussImage();
                    String mediaPath = albumItem.getMediaPath();
                    if (C33960f.m137137m(mediaPath)) {
                        discussImage.setUri(Uri.fromFile(new File(mediaPath)));
                    } else if (C33960f.m137137m(albumItem.getMediaUrl())) {
                        discussImage.setImageUrl(albumItem.getMediaUrl());
                    }
                    arrayList.add(discussImage);
                }
                m49173I5(arrayList);
                return;
            }
            return;
        }
        if (requestCode == 43525 && resultCode == -1 && data != null && (params = (TopicDiscussionSettingActivity.Params) data.getParcelableExtra("params")) != null) {
            this.f43519s = params.getTime();
            this.f43520t = params.getNoAllowReply();
            this.f43524x = params.getAllowViewReply();
            this.f43521u = params.getEnableReplyWords();
            this.f43522v = params.getEnableReplyTimes();
            this.f43523w = params.getUrgePrompt();
            this.f43525y = params.getPromptBeforeTime();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f43504d) {
            C37443h.m153810a(getWindow().getDecorView());
            m49162r6();
        } else if (v11 == this.f43506f) {
            this.f43526z = 0;
            C37443h.m153810a(getWindow().getDecorView());
            int i11 = this.f43496A;
            if (i11 != 1 && this.f43518r == null && i11 != 13107) {
                m49196p6();
            } else {
                m49199u6(0);
            }
        } else if (v11 == this.f43507g) {
            this.f43526z = 1;
            C37443h.m153810a(getWindow().getDecorView());
            Clazz clazz = this.f43516p;
            if (clazz != null && !C26117w.m106867s(clazz.f23564id) && !C26117w.m106852d("0", this.f43516p.f23564id)) {
                m49199u6(1);
            } else {
                m49189d6(true);
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.layout_topic_discussion);
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            this.f43515o = (Course) extras.getParcelable("course");
            this.f43516p = (Clazz) extras.getParcelable("curClazz");
            this.f43518r = (ClassTask) extras.getParcelable("editClassTask");
            this.f43496A = extras.getInt("from", 0);
            this.f43497B = extras.getString("extraInfo");
            this.f43498C = extras.getString("webId");
            initView();
            if (this.f43518r != null) {
                m49183W5();
            }
            NBSAppInstrumentation.activityCreateEndIns();
            return;
        }
        finish();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f43509i.clear();
        this.f43510j.clear();
        this.f43511k.clear();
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

    /* renamed from: t6 */
    public final void m49198t6(Result data) {
        Exception exc;
        WebAppViewerFragment webAppViewerFragmentM93662d;
        if (data.getStatus() == 1) {
            if (this.f43496A == 13107 && !m49155i6()) {
                m49195o6(data);
            }
            if (!C26117w.m106867s(this.f43498C) && (webAppViewerFragmentM93662d = C23365x.m93659c().m93662d(this.f43498C)) != null) {
                webAppViewerFragmentM93662d.m93507Ha("CLIENT_WEB_EXTRAINFO", m49181U5());
                if (!m49155i6()) {
                    webAppViewerFragmentM93662d.m93507Ha("CLIENT_WEB_EXTRAINFO", m49179R5(data));
                }
            }
            EventBus.getDefault().post(new C32548f(1));
            ClassTask classTask = (ClassTask) data.getData();
            ClassCastScreenManager.m101093h().m101104I(classTask.getExtraInfo());
            try {
                m49193m6(data);
                if (this.f43496A != 2 && !C26117w.m106865q(classTask.getExtraInfo())) {
                    JSONObject jSONObject = new JSONObject(classTask.getExtraInfo());
                    String strOptString = jSONObject.optString("topicId");
                    String strOptString2 = jSONObject.optString("groupId");
                    String strOptString3 = jSONObject.optString("uuid");
                    if (C26117w.m106867s(strOptString)) {
                        try {
                            if (C26117w.m106867s(strOptString2)) {
                                C6518a.m23606k(this, "小组id不能为空").m23623s();
                                return;
                            }
                        } catch (Exception e11) {
                            exc = e11;
                            exc.printStackTrace();
                            setResult(-1);
                            finish();
                            return;
                        }
                    }
                    try {
                        TopicBodyFragment.m59307Ad(this, strOptString2, "", "", Long.parseLong(strOptString), classTask.getAid(), strOptString3);
                    } catch (Exception e12) {
                        e = e12;
                        exc = e;
                        exc.printStackTrace();
                        setResult(-1);
                        finish();
                        return;
                    }
                }
            } catch (Exception e13) {
                e = e13;
            }
            setResult(-1);
            finish();
            return;
        }
        String message = data.getMessage();
        if (C26117w.m106865q(message)) {
            message = "失败了";
        }
        this.f43507g.setEnabled(true);
        C6518a.m23606k(this, message).m23623s();
    }
}
