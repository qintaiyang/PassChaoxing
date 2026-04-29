package com.chaoxing.mobile.group.p230ui;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import bw.C3030c;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.res.C6447R;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.widget.ActionView;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.course.bean.TData;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.JoinGroupWithDialogHelper;
import com.chaoxing.mobile.group.bean.JCameraConfig;
import com.chaoxing.mobile.group.bean.JCameraResult;
import com.chaoxing.mobile.group.branch.C14125v;
import com.chaoxing.mobile.group.branch.GroupManager;
import com.chaoxing.mobile.group.p230ui.CreateNewGroupSettingActivity;
import com.chaoxing.mobile.group.viewmodel.CreateGroupViewModel;
import com.chaoxing.mobile.login.C16753a;
import com.chaoxing.mobile.util.C22798v;
import com.chaoxing.mobile.widget.AnimationAnimationListenerC23400a;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.chaoxing.study.contacts.ContactsDepartmentInfo;
import com.chaoxing.study.contacts.p267ui.BuildNewDeptActivity;
import com.chaoxing.study.contacts.p267ui.BuildPersonActivity;
import com.fanzhou.common.AlbumItem;
import com.fanzhou.image.loader.C25836a;
import com.fanzhou.loader.Data1;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26115u;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.Switch;
import com.makeramen.roundedimageview.RoundedImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import de.C32518b;
import io.agora.rtc2.internal.CommonUtility;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.UUID;
import jm.C35164d;
import p1063wv.C41240a;
import p1119yd.C41628a;
import p693js.C35187a;
import p899qv.C39327a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class CreateNewGroupActivity extends BaseActivity implements View.OnClickListener, TextView.OnEditorActionListener {

    /* renamed from: M */
    public static final int f50994M = 65329;

    /* renamed from: N */
    public static final int f50995N = 65330;

    /* renamed from: O */
    public static final int f50996O = 65348;

    /* renamed from: P */
    public static final int f50997P = 65332;

    /* renamed from: Q */
    public static final int f50998Q = 1024;

    /* renamed from: R */
    public static final int f50999R = 180;

    /* renamed from: S */
    public static final int f51000S = 25;

    /* renamed from: T */
    public static final int f51001T = 200;

    /* renamed from: U */
    public static final int f51002U = 65335;

    /* renamed from: A */
    public ImageButton f51003A;

    /* renamed from: E */
    public String f51007E;

    /* renamed from: F */
    public CToolbar f51008F;

    /* renamed from: G */
    public ActionView f51009G;

    /* renamed from: H */
    public AppCompatTextView f51010H;

    /* renamed from: I */
    public ActionView f51011I;

    /* renamed from: J */
    public C35187a f51012J;

    /* renamed from: K */
    public CreateGroupViewModel f51013K;

    /* renamed from: a */
    public Context f51015a;

    /* renamed from: b */
    public TextView f51016b;

    /* renamed from: c */
    public RoundedImageView f51017c;

    /* renamed from: d */
    public EditText f51018d;

    /* renamed from: e */
    public View f51019e;

    /* renamed from: f */
    public LinearLayout f51020f;

    /* renamed from: g */
    public Animation f51021g;

    /* renamed from: h */
    public Animation f51022h;

    /* renamed from: i */
    public PopupWindow f51023i;

    /* renamed from: j */
    public View f51024j;

    /* renamed from: k */
    public File f51025k;

    /* renamed from: l */
    public View f51026l;

    /* renamed from: m */
    public View f51027m;

    /* renamed from: n */
    public Switch f51028n;

    /* renamed from: o */
    public Switch f51029o;

    /* renamed from: p */
    public ImageButton f51030p;

    /* renamed from: q */
    public boolean f51031q;

    /* renamed from: s */
    public File f51033s;

    /* renamed from: u */
    public String f51035u;

    /* renamed from: v */
    public String f51036v;

    /* renamed from: w */
    public TextView f51037w;

    /* renamed from: x */
    public String f51038x;

    /* renamed from: y */
    public String f51039y;

    /* renamed from: z */
    public EditText f51040z;

    /* renamed from: r */
    public boolean f51032r = false;

    /* renamed from: t */
    public C25836a f51034t = C25836a.m105597h();

    /* renamed from: B */
    public boolean f51004B = false;

    /* renamed from: C */
    public Handler f51005C = new Handler();

    /* renamed from: D */
    public int f51006D = 0;

    /* renamed from: L */
    public CToolbar.InterfaceC8173c f51014L = new C14718b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.CreateNewGroupActivity$a */
    public class RunnableC14717a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC14717a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            CreateNewGroupActivity createNewGroupActivity = CreateNewGroupActivity.this;
            createNewGroupActivity.m56777X5(createNewGroupActivity.f51018d);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CreateNewGroupActivity$b */
    public class C14718b implements CToolbar.InterfaceC8173c {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.group.ui.CreateNewGroupActivity$b$a */
        public class a implements C16753a.c {
            public a() {
            }

            @Override // com.chaoxing.mobile.login.C16753a.c
            /* renamed from: a */
            public void mo35347a() {
                CreateNewGroupActivity.this.m56775V5();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.group.ui.CreateNewGroupActivity$b$b */
        public class b implements C16753a.d {
            public b() {
            }

            @Override // com.chaoxing.mobile.login.C16753a.d
            public void onCancel() {
            }
        }

        public C14718b() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View view) {
            if (view == CreateNewGroupActivity.this.f51009G) {
                CreateNewGroupActivity.this.m56737J5();
                CreateNewGroupActivity.this.onBackPressed();
            } else if (view == CreateNewGroupActivity.this.f51011I) {
                if (C39327a.f143012R) {
                    C16753a.m64943d(CreateNewGroupActivity.this, "当前账号暂未实名认证，根据法律法规规定，创建小组时，需要您上传身份信息完成实名认证。", new a(), new b());
                } else {
                    CreateNewGroupActivity.this.m56775V5();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CreateNewGroupActivity$c */
    public class C14719c extends AnimationAnimationListenerC23400a {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.group.ui.CreateNewGroupActivity$c$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                CreateNewGroupActivity.this.f51023i.dismiss();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C14719c() {
        }

        @Override // com.chaoxing.mobile.widget.AnimationAnimationListenerC23400a, android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation arg0) {
            CreateNewGroupActivity.this.f51026l.post(new a());
            CreateNewGroupActivity.this.f51032r = false;
        }

        @Override // com.chaoxing.mobile.widget.AnimationAnimationListenerC23400a, android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            CreateNewGroupActivity.this.f51032r = true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.CreateNewGroupActivity$d */
    public class RunnableC14720d implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC14720d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            CreateNewGroupActivity createNewGroupActivity = CreateNewGroupActivity.this;
            createNewGroupActivity.m56777X5(createNewGroupActivity.f51018d);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CreateNewGroupActivity$e */
    public class C14721e implements C16753a.c {
        public C14721e() {
        }

        @Override // com.chaoxing.mobile.login.C16753a.c
        /* renamed from: a */
        public void mo35347a() {
            CreateNewGroupActivity.this.m56774U5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CreateNewGroupActivity$f */
    public class C14722f implements C16753a.d {
        public C14722f() {
        }

        @Override // com.chaoxing.mobile.login.C16753a.d
        public void onCancel() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CreateNewGroupActivity$g */
    public class C14723g implements C22798v.m {

        /* renamed from: a */
        public final /* synthetic */ String f51047a;

        @Override // com.chaoxing.mobile.util.C22798v.m
        /* renamed from: b */
        public void mo29109b(List<String> listUrl) {
            if (listUrl != null && !listUrl.isEmpty()) {
                CreateNewGroupActivity.this.m56765C5(this.f51047a, listUrl.get(0));
                return;
            }
            CreateNewGroupActivity.this.f51019e.setVisibility(8);
            CreateNewGroupActivity.this.f51004B = false;
            CreateNewGroupActivity.this.m56771O5(true);
        }

        public C14723g(final String val$name) {
            this.f51047a = val$name;
        }

        @Override // com.chaoxing.mobile.util.C22798v.m
        /* renamed from: a */
        public void mo29108a(String errorMsg) {
            CreateNewGroupActivity.this.f51019e.setVisibility(8);
            CreateNewGroupActivity.this.f51004B = false;
            CreateNewGroupActivity.this.m56771O5(true);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CreateNewGroupActivity$h */
    public class C14724h implements TextWatcher {

        /* renamed from: c */
        public static final int f51049c = 1;

        /* renamed from: d */
        public static final int f51050d = 2;

        /* renamed from: a */
        public int f51051a;

        public C14724h(int type) {
            this.f51051a = type;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
            int length = s11.length();
            if (length > 0) {
                if (this.f51051a == 2) {
                    CreateNewGroupActivity.this.f51003A.setVisibility(0);
                    if (CreateNewGroupActivity.this.f51030p.isShown()) {
                        CreateNewGroupActivity.this.f51030p.setVisibility(8);
                    }
                    if (length > 200) {
                        CreateNewGroupActivity.this.f51040z.setText(s11.subSequence(0, 200));
                        CreateNewGroupActivity.this.f51040z.setSelection(200);
                        C6518a.m23606k(CreateNewGroupActivity.this.f51015a, String.format(CreateNewGroupActivity.this.getString(C8207R.string.group_interduce_message), 200)).m23623s();
                        return;
                    }
                    return;
                }
                CreateNewGroupActivity.this.f51011I.setTextColor(CreateNewGroupActivity.this.getResources().getColor(C8207R.color.normal_blue));
                CreateNewGroupActivity.this.f51030p.setVisibility(0);
                CreateNewGroupActivity.this.m56771O5(true);
                if (CreateNewGroupActivity.this.f51003A.isShown()) {
                    CreateNewGroupActivity.this.f51003A.setVisibility(8);
                }
                if (length > 25) {
                    CreateNewGroupActivity.this.f51018d.setText(s11.subSequence(0, 25));
                    CreateNewGroupActivity.this.f51018d.setSelection(25);
                    C6518a.m23606k(CreateNewGroupActivity.this.f51015a, String.format(CreateNewGroupActivity.this.getString(C8207R.string.group_interduce_message), 25)).m23623s();
                    return;
                }
                return;
            }
            if (this.f51051a != 2) {
                CreateNewGroupActivity.this.m56771O5(false);
                CreateNewGroupActivity.this.f51030p.setVisibility(8);
                if (!C26117w.m106867s(CreateNewGroupActivity.this.f51040z.getText().toString().trim())) {
                    return;
                }
            } else {
                CreateNewGroupActivity.this.f51003A.setVisibility(8);
                if (!C26117w.m106867s(CreateNewGroupActivity.this.f51018d.getText().toString().trim())) {
                    return;
                }
            }
            CreateNewGroupActivity.this.f51011I.setTextColor(CreateNewGroupActivity.this.getResources().getColor(C8207R.color.color_cccccc));
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s11, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s11, int start, int before, int count) {
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:283:0x018d
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1178)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* renamed from: T5 */
    public static void m56741T5(java.io.File r9, java.io.File r10) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 474
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.chaoxing.mobile.group.p230ui.CreateNewGroupActivity.m56741T5(java.io.File, java.io.File):void");
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public boolean onEditorAction(TextView v11, int actionId, KeyEvent event) {
        if (actionId == 5 || (event != null && event.getAction() == 1 && event.getKeyCode() == 66)) {
            if (C39327a.f143012R) {
                C16753a.m64943d(this, "当前账号暂未实名认证，根据法律法规规定，创建小组时，需要您上传身份信息完成实名认证。", new C14721e(), new C14722f());
            } else {
                m56774U5();
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: J5 */
    public void m56737J5() {
        ((InputMethodManager) getSystemService("input_method")).hideSoftInputFromWindow(getCurrentFocus().getWindowToken(), 0);
    }

    /* renamed from: K5 */
    private void m56738K5() {
        this.f51023i = new PopupWindow(this);
        View viewInflate = getLayoutInflater().inflate(C8207R.layout.choosemenuview_new, (ViewGroup) null);
        this.f51024j = viewInflate;
        this.f51026l = viewInflate.findViewById(C8207R.id.menuBtns);
        this.f51023i.setWidth(-1);
        this.f51023i.setHeight(-2);
        this.f51023i.setBackgroundDrawable(new BitmapDrawable());
        this.f51023i.setFocusable(true);
        this.f51023i.setOutsideTouchable(true);
        this.f51023i.setContentView(this.f51024j);
        TextView textView = (TextView) this.f51024j.findViewById(C8207R.id.choose_camera);
        TextView textView2 = (TextView) this.f51024j.findViewById(C8207R.id.choose_pick);
        TextView textView3 = (TextView) this.f51024j.findViewById(C8207R.id.choose_canncel);
        textView.setOnClickListener(this);
        textView2.setOnClickListener(this);
        textView3.setOnClickListener(this);
        this.f51026l.setOnClickListener(this);
        this.f51024j.findViewById(C8207R.id.rlMain).setOnClickListener(this);
    }

    /* renamed from: L5 */
    private void m56739L5() {
        CToolbar cToolbar = (CToolbar) findViewById(C8207R.id.toolbar);
        this.f51008F = cToolbar;
        cToolbar.setOnActionClickListener(this.f51014L);
        AppCompatTextView titleView = this.f51008F.getTitleView();
        this.f51016b = titleView;
        if (this.f51031q) {
            titleView.setText(getString(C8207R.string.class_one_click_group));
        } else {
            titleView.setText(C8207R.string.create_group);
        }
        this.f51009G = this.f51008F.getLeftAction();
        ActionView rightAction = this.f51008F.getRightAction();
        this.f51011I = rightAction;
        rightAction.setVisibility(0);
        if (this.f51031q) {
            this.f51011I.setText(getString(C8207R.string.creategroup_store));
        } else {
            this.f51011I.setText(getString(C8207R.string.login_regist_next));
        }
        this.f51011I.setTextColor(getResources().getColor(C8207R.color.color_cccccc));
    }

    /* renamed from: Y5 */
    private void m56745Y5(String imagePath) throws IllegalArgumentException {
        if (imagePath.startsWith(CommonUtility.PREFIX_URI)) {
            String[] strArr = {"_data"};
            Cursor cursorQuery = getContentResolver().query(Uri.parse(imagePath), strArr, null, null, null);
            if (cursorQuery != null) {
                if (cursorQuery.moveToFirst()) {
                    int columnIndexOrThrow = cursorQuery.getColumnIndexOrThrow(strArr[0]);
                    cursorQuery.moveToFirst();
                    imagePath = cursorQuery.getString(columnIndexOrThrow);
                }
                cursorQuery.close();
            }
        } else if (imagePath.startsWith("file://")) {
            imagePath = imagePath.substring(7);
        }
        if (imagePath == null || imagePath.trim().equals("")) {
            C6518a.m23606k(this, "上传小组图标失败").m23623s();
        } else {
            this.f51035u = imagePath;
            C26119y.m106940p(this, imagePath, this.f51017c);
        }
    }

    /* renamed from: A5 */
    public final void m56764A5(String name) {
        if (this.f51004B) {
            return;
        }
        this.f51019e.setVisibility(0);
        this.f51004B = true;
        m56771O5(false);
        if (this.f51035u == null) {
            m56765C5(name, null);
            return;
        }
        ArrayList arrayList = new ArrayList();
        AlbumItem albumItem = new AlbumItem();
        albumItem.setMediaType(AlbumItem.MEDIATYPE.TYPE_PICTURE.ordinal());
        albumItem.setMediaPath(this.f51035u);
        arrayList.add(albumItem);
        C22798v.m91506w(this, arrayList, new C14723g(name));
    }

    /* renamed from: C5 */
    public final void m56765C5(String name, String url) {
        HashMap map = new HashMap();
        map.put("puid", AccountManager.m97946E().m97969F().getPuid());
        if (this.f51007E == null) {
            this.f51007E = UUID.randomUUID().toString();
        }
        map.put("bbsid", this.f51007E);
        map.put("name", name);
        map.put("introduce", this.f51040z.getText().toString().trim());
        if (url != null) {
            map.put("files_url", url);
        }
        map.put("groupChatId", this.f51036v);
        this.f51013K.m61598c(map).observe(this, new Observer() { // from class: com.chaoxing.mobile.group.ui.i
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CreateNewGroupActivity.m56744X4(this.f56076a, (C32518b) obj);
            }
        });
    }

    /* renamed from: E5 */
    public final void m56766E5() {
        m56773R5("getGroupCover");
        HashMap map = new HashMap();
        map.put("puid", AccountManager.m97946E().m97969F().getPuid());
        this.f51013K.m61599d(map).observe(this, new Observer() { // from class: com.chaoxing.mobile.group.ui.k
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CreateNewGroupActivity.m56743W4(this.f56334a, (C32518b) obj);
            }
        });
    }

    /* renamed from: G5 */
    public final void m56768G5(String name) {
        CreateNewGroupSettingActivity.Params params = new CreateNewGroupSettingActivity.Params();
        params.groupName = name;
        params.groupIntroduction = this.f51040z.getText().toString().trim();
        params.folderId = this.f51039y;
        params.groupAvterPath = this.f51035u;
        CreateNewGroupSettingActivity.m56837v5(this, params, f51002U);
    }

    /* renamed from: H5 */
    public final void m56769H5(Data1<ContactsDepartmentInfo> data, Group group) {
        if (data != null) {
            if (data.getResult() != 1) {
                C6518a.m23606k(this, data.getErrorMsg()).m23623s();
                return;
            }
            BuildNewDeptActivity.f91630o = true;
            BuildPersonActivity.f91652H = true;
            if (data.getData() != null) {
                this.f51012J.m139811J(data.getData());
            }
            m56772P5(group);
        }
    }

    /* renamed from: I5 */
    public final void m56770I5(Result<Group> result) throws Throwable {
        if (result == null) {
            this.f51019e.setVisibility(8);
            return;
        }
        C6518a.m23606k(this, result.getMessage()).m23623s();
        if (result.getStatus() != 1) {
            this.f51019e.setVisibility(8);
            return;
        }
        GroupManager.m53092I(this.f51015a).m53128Y(this, GroupManager.LoadMode.REFRESH);
        Group data = result.getData();
        Intent intent = new Intent();
        intent.putExtra("createGropuSuccess", true);
        setResult(-1, intent);
        data.setCreaterId(AccountManager.m97946E().m97969F().getUid());
        data.setMem_count(1);
        data.setStatus_join(0);
        data.setCreateRealName(AccountManager.m97946E().m97969F().getName());
        new Bundle().putParcelable(CreateTopicActivityNew.f51311b1, data);
        String strM4697f = data.getLogo_img() != null ? C3030c.m4697f(data.getLogo_img().getLitimg()) : null;
        if (!TextUtils.isEmpty(strM4697f) && !TextUtils.isEmpty(this.f51035u)) {
            m56741T5(new File(this.f51035u), new File(strM4697f));
        }
        if (this.f51006D == 1) {
            m56778x5(data);
        } else {
            this.f51019e.setVisibility(8);
            m56772P5(data);
        }
    }

    /* renamed from: O5 */
    public final void m56771O5(boolean isClick) {
        ActionView actionView = this.f51011I;
        if (actionView != null) {
            actionView.setClickable(isClick);
        }
    }

    /* renamed from: U5 */
    public final void m56774U5() {
        String strTrim = this.f51018d.getText().toString().trim();
        if (C26115u.m106829l(strTrim)) {
            C6518a.m23605j(this, C8207R.string.fobid_groupname_empty).m23623s();
        } else if (this.f51031q) {
            m56767F5(strTrim);
        } else {
            m56768G5(strTrim);
        }
    }

    /* renamed from: V5 */
    public final void m56775V5() {
        String strTrim = this.f51018d.getText().toString().trim();
        if (C26115u.m106829l(strTrim)) {
            C6518a.m23605j(this, C8207R.string.fobid_groupname_empty).m23623s();
            return;
        }
        m56737J5();
        if (this.f51031q) {
            m56767F5(strTrim);
        } else {
            m56768G5(strTrim);
        }
    }

    /* renamed from: W5 */
    public final void m56776W5(boolean show) {
        if (show && !this.f51023i.isShowing()) {
            this.f51023i.showAtLocation(this.f51027m, 80, 0, 0);
            C6778g.m24682d().m24684b(this.f51023i);
            this.f51026l.startAnimation(this.f51021g);
        } else {
            if (show || !this.f51023i.isShowing() || this.f51032r) {
                return;
            }
            this.f51022h.setAnimationListener(new C14719c());
            this.f51026l.startAnimation(this.f51022h);
        }
    }

    /* renamed from: x5 */
    public final void m56778x5(final Group group) {
        this.f51013K.m61596a(this.f51038x, group.getId()).observe(this, new Observer() { // from class: com.chaoxing.mobile.group.ui.j
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CreateNewGroupActivity.m56740T4(this.f56281a, group, (C32518b) obj);
            }
        });
    }

    /* renamed from: y5 */
    public final void m56779y5() {
        Intent intent = new Intent();
        intent.setClass(this, AlbumActivity.class);
        intent.putExtra("imgMaxSize", 1);
        intent.putExtra(C41240a.f149746i, 0);
        intent.putExtra(C41240a.f149741d, true);
        startActivityForResult(intent, 65330);
    }

    /* renamed from: z5 */
    public final void m56780z5(String name, int isGroupCheck, int isMarketVisible) {
        if (this.f51004B) {
            return;
        }
        String uid = AccountManager.m97946E().m97969F().getUid();
        StringBuilder sb2 = new StringBuilder();
        StringBuilder sb3 = new StringBuilder();
        StringBuilder sb4 = new StringBuilder();
        String str = this.f51038x;
        if (str != null) {
            sb4.append(str);
        }
        this.f51013K.m61597b(C21883s.m87349z3(uid, name, isGroupCheck, isMarketVisible, this.f51039y, this.f51040z.getText().toString().trim()), sb2.toString(), sb3.toString(), sb4.toString(), this.f51035u).observe(this, new Observer() { // from class: com.chaoxing.mobile.group.ui.h
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) throws Throwable {
                CreateNewGroupActivity.m56742U4(this.f56057a, (C32518b) obj);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: T4 */
    public static /* synthetic */ void m56740T4(CreateNewGroupActivity createNewGroupActivity, Group group, C32518b c32518b) {
        createNewGroupActivity.getClass();
        if (c32518b.m132375f()) {
            createNewGroupActivity.f51019e.setVisibility(0);
            return;
        }
        createNewGroupActivity.f51019e.setVisibility(8);
        if (c32518b.m132376g()) {
            createNewGroupActivity.m56769H5((Data1) c32518b.f125855c, group);
        } else if (c32518b.m132373d()) {
            C6518a.m23606k(createNewGroupActivity, C41628a.m168537a(c32518b.f125856d)).m23623s();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: U4 */
    public static /* synthetic */ void m56742U4(CreateNewGroupActivity createNewGroupActivity, C32518b c32518b) throws Throwable {
        createNewGroupActivity.getClass();
        if (c32518b.m132375f()) {
            createNewGroupActivity.f51037w.setText(C8207R.string.creating_group);
            createNewGroupActivity.f51019e.setVisibility(0);
            createNewGroupActivity.f51004B = true;
            createNewGroupActivity.m56771O5(false);
            return;
        }
        if (c32518b.m132376g()) {
            createNewGroupActivity.m56770I5((Result) c32518b.f125855c);
        } else if (c32518b.m132373d()) {
            C6518a.m23606k(createNewGroupActivity, C41628a.m168537a(c32518b.f125856d)).m23623s();
        }
        createNewGroupActivity.m56771O5(true);
        createNewGroupActivity.f51004B = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: W4 */
    public static /* synthetic */ void m56743W4(CreateNewGroupActivity createNewGroupActivity, C32518b c32518b) {
        createNewGroupActivity.getClass();
        if (c32518b.m132375f()) {
            return;
        }
        if (c32518b.m132376g()) {
            TData tData = (TData) c32518b.f125855c;
            if (tData != null && tData.getResult() == 1) {
                String msg = tData.getMsg();
                createNewGroupActivity.f51035u = msg;
                C26119y.m106940p(createNewGroupActivity, ImageUrlBuilder.m98169l(msg).m98180k(120).m98171b(), createNewGroupActivity.f51017c);
            }
        } else if (c32518b.m132373d()) {
            C6518a.m23606k(createNewGroupActivity, C41628a.m168537a(c32518b.f125856d)).m23623s();
        }
        createNewGroupActivity.f51019e.setVisibility(8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: X4 */
    public static /* synthetic */ void m56744X4(CreateNewGroupActivity createNewGroupActivity, C32518b c32518b) {
        createNewGroupActivity.getClass();
        if (c32518b.m132375f()) {
            return;
        }
        if (c32518b.m132376g()) {
            TData tData = (TData) c32518b.f125855c;
            if (tData != null && tData.getResult() == 1) {
                Group group = (Group) tData.getData();
                C14125v.m54296k(createNewGroupActivity, group.getId(), group.getBbsid(), group.getName());
                createNewGroupActivity.setResult(-1);
                createNewGroupActivity.finish();
            }
        } else if (c32518b.m132373d()) {
            C6518a.m23606k(createNewGroupActivity, C41628a.m168537a(c32518b.f125856d)).m23623s();
        }
        createNewGroupActivity.f51019e.setVisibility(8);
        createNewGroupActivity.f51004B = false;
        createNewGroupActivity.m56771O5(true);
    }

    /* renamed from: Z5 */
    private void m56746Z5() {
        if (C15916q.m61442h() == null) {
            C6518a.m23605j(this, C8207R.string.msg_no_sdcard).m23623s();
            return;
        }
        JCameraConfig.C13697b c13697b = new JCameraConfig.C13697b();
        JCameraConfig.CutImageConfig cutImageConfig = new JCameraConfig.CutImageConfig();
        cutImageConfig.aspectX = 1;
        cutImageConfig.aspectY = 1;
        cutImageConfig.maxPx = 1024;
        c13697b.m52631f(cutImageConfig);
        c13697b.m52629d(1);
        c13697b.m52641p(257);
        JCameraActivity.m58700j6(this, c13697b.m52626a(), 65329);
    }

    private void initView() {
        m56739L5();
        this.f51037w = (TextView) findViewById(C8207R.id.tvLoading);
        this.f51017c = (RoundedImageView) findViewById(C8207R.id.iv_group);
        EditText editText = (EditText) findViewById(C8207R.id.group_name);
        this.f51018d = editText;
        editText.addTextChangedListener(new C14724h(1));
        this.f51018d.setOnEditorActionListener(this);
        LinearLayout linearLayout = (LinearLayout) findViewById(C8207R.id.group_ivater);
        this.f51020f = linearLayout;
        linearLayout.setOnClickListener(this);
        this.f51020f.setVisibility(0);
        View viewFindViewById = findViewById(C8207R.id.pbWait);
        this.f51019e = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f51021g = AnimationUtils.loadAnimation(this, C8207R.anim.slide_in_bottom);
        this.f51022h = AnimationUtils.loadAnimation(this, C8207R.anim.slide_out_bottom);
        Switch r02 = (Switch) findViewById(C8207R.id.cbMarketVisible);
        this.f51028n = r02;
        r02.setChecked(true);
        Switch r03 = (Switch) findViewById(C8207R.id.cbGroupCheck);
        this.f51029o = r03;
        r03.setChecked(false);
        ImageButton imageButton = (ImageButton) findViewById(C8207R.id.ibtn_clear);
        this.f51030p = imageButton;
        imageButton.setOnClickListener(this);
        EditText editText2 = (EditText) findViewById(C8207R.id.groupIntroduct);
        this.f51040z = editText2;
        editText2.addTextChangedListener(new C14724h(2));
        ImageButton imageButton2 = (ImageButton) findViewById(C8207R.id.introductBtn_clear);
        this.f51003A = imageButton2;
        imageButton2.setOnClickListener(this);
        this.f51005C.postDelayed(new RunnableC14717a(), 300L);
    }

    /* renamed from: F5 */
    public final void m56767F5(String name) {
        if (CommonUtils.isFastClick()) {
            return;
        }
        this.f51028n.isChecked();
        this.f51029o.isChecked();
        m56737J5();
        if (this.f51031q) {
            m56764A5(name);
        } else {
            m56780z5(name, 0, 1);
        }
    }

    /* renamed from: P5 */
    public final void m56772P5(Group groupInfo) {
        finish();
        Intent intent = new Intent(this.f51015a, (Class<?>) NewGroupInfoActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable(CreateTopicActivityNew.f51311b1, groupInfo);
        bundle.putString("deptId", this.f51038x);
        bundle.putInt("newGroup_flag", 1);
        intent.putExtra("data", bundle);
        startActivity(intent);
        overridePendingTransition(C6447R.anim.cx_empty, R.anim.fade_out);
    }

    /* renamed from: R5 */
    public final void m56773R5(String log) {
        C6335d.m22919d().m23008u().mo22909i(getClass().getSimpleName(), log);
    }

    /* renamed from: X5 */
    public void m56777X5(View view) {
        view.requestFocus();
        ((InputMethodManager) this.f51015a.getApplicationContext().getSystemService("input_method")).showSoftInput(view, 2);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) throws IllegalArgumentException {
        JCameraResult jCameraResult;
        List<Uri> imageUris;
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == -1) {
            switch (requestCode) {
                case 65329:
                    if (data != null && (jCameraResult = (JCameraResult) data.getParcelableExtra("data")) != null && jCameraResult.getOptMode() == 1 && (imageUris = jCameraResult.getImageUris()) != null && !imageUris.isEmpty()) {
                        m56745Y5(imageUris.get(0).toString());
                        break;
                    }
                    break;
                case 65330:
                    if (data != null) {
                        String stringExtra = data.getStringExtra("cutImagePath");
                        if (!C26117w.m106865q(stringExtra)) {
                            m56745Y5(stringExtra);
                            break;
                        }
                    }
                    break;
                case f51002U /* 65335 */:
                    finish();
                    break;
                case 65348:
                    finish();
                    break;
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        int id2 = v11.getId();
        if (id2 == C8207R.id.group_ivater) {
            m56737J5();
            m56776W5(true);
        } else if (id2 == C8207R.id.choose_camera) {
            m56746Z5();
            m56776W5(false);
        } else if (id2 == C8207R.id.choose_pick) {
            m56779y5();
            m56776W5(false);
        } else if (id2 != C8207R.id.choose_canncel && id2 != C8207R.id.rlMain) {
            if (id2 == C8207R.id.ibtn_clear) {
                this.f51018d.setText("");
            } else if (id2 == C8207R.id.introductBtn_clear) {
                this.f51040z.setText("");
            }
        } else {
            m56776W5(false);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        this.f51013K = (CreateGroupViewModel) new ViewModelProvider(this).get(CreateGroupViewModel.class);
        this.f51012J = C35187a.m139803v(this);
        this.f51015a = this;
        View viewInflate = getLayoutInflater().inflate(C8207R.layout.activity_creat_new_group, (ViewGroup) null);
        this.f51027m = viewInflate;
        setContentView(viewInflate);
        C35164d.m139655e(0);
        Intent intent = getIntent();
        if (intent != null) {
            this.f51031q = intent.getBooleanExtra("oneKeyCircle", false);
            this.f51036v = intent.getStringExtra("groupChatId");
            this.f51038x = intent.getStringExtra("deptId");
            this.f51006D = intent.getIntExtra("shouldBindGroup", 0);
            String stringExtra = intent.getStringExtra(JoinGroupWithDialogHelper.f46537m);
            this.f51039y = stringExtra;
            if (C26117w.m106867s(stringExtra)) {
                this.f51039y = "0";
            }
        }
        initView();
        m56738K5();
        if (!this.f51031q) {
            m56766E5();
        }
        if (TextUtils.isEmpty(this.f51018d.getText().toString())) {
            m56771O5(false);
        } else {
            m56771O5(true);
        }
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
        PopupWindow popupWindow = this.f51023i;
        if (popupWindow != null && popupWindow.isShowing()) {
            m56737J5();
        } else {
            this.f51005C.postDelayed(new RunnableC14720d(), 300L);
        }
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
