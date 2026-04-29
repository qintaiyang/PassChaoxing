package com.chaoxing.mobile.player.course;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Color;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.ViewFlipper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.chaoxing.aicore.analysis.AiAnalysisFile;
import com.chaoxing.aicore.analysis.AnalysisFileType;
import com.chaoxing.aicore.config.preset.AiCoze;
import com.chaoxing.aicore.coze.CozeCourse;
import com.chaoxing.aicore.coze.bean.MultiPlatformAgent;
import com.chaoxing.aicore.data.AiAgentImage;
import com.chaoxing.aicore.persistent.message.AiPlatform;
import com.chaoxing.aivoiceui.p209ui.chat.MultiPlatformChatFragment;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.fanya.aphone.p212ui.chapter.detail.p213ui.ChapterDetailActivity;
import com.chaoxing.fanya.aphone.view.tablayout.ScaleTransitionPagerTitleView;
import com.chaoxing.libhtmleditor.manager.C7685b;
import com.chaoxing.libhtmleditor.p215ui.CommonHtmlEditorFragment;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.helper.C8162a;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.p238ui.CreateNote4VideoFragment;
import com.chaoxing.mobile.note.p238ui.CreateNoteEditorFragment;
import com.chaoxing.mobile.player.course.CoursePlayerFragment;
import com.chaoxing.mobile.player.course.model.CourseVideo;
import com.chaoxing.mobile.player.course.model.TestItem;
import com.chaoxing.mobile.player.course.view.EventDragView;
import com.chaoxing.mobile.player.course.viewmodel.CourseViewModel;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerFragment;
import com.chaoxing.webkit.WebLink;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import h80.C33605b;
import i80.AbstractC33877a;
import i80.InterfaceC33879c;
import i80.InterfaceC33880d;
import ie.C33960f;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import net.lucode.hackware.magicindicator.MagicIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.indicators.LinePagerIndicator;
import p007a6.C0100a;
import p045b9.C2929l;
import p045b9.InterfaceC2930m;
import p684jg.C35143b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class CoursePlayerWithNoteActivity extends BaseActivity implements CreateNote4VideoFragment.InterfaceC17551d, InterfaceC2930m, CreateNoteEditorFragment.InterfaceC17561c1 {

    /* renamed from: C */
    public TestItem f75420C;

    /* renamed from: a */
    public CoursePlayerFragment f75423a;

    /* renamed from: b */
    public WebAppViewerFragment f75424b;

    /* renamed from: c */
    public CreateNote4VideoFragment f75425c;

    /* renamed from: d */
    public MultiPlatformChatFragment f75426d;

    /* renamed from: e */
    public WebAppViewerFragment f75427e;

    /* renamed from: f */
    public String f75428f;

    /* renamed from: g */
    public CourseViewModel f75429g;

    /* renamed from: i */
    public ConstraintLayout f75431i;

    /* renamed from: j */
    public EventDragView f75432j;

    /* renamed from: k */
    public AppCompatImageView f75433k;

    /* renamed from: l */
    public AppCompatImageView f75434l;

    /* renamed from: m */
    public int f75435m;

    /* renamed from: n */
    public int f75436n;

    /* renamed from: p */
    public View f75438p;

    /* renamed from: q */
    public View f75439q;

    /* renamed from: r */
    public NoteBook f75440r;

    /* renamed from: s */
    public PlayerNoteMarkData f75441s;

    /* renamed from: t */
    public String f75442t;

    /* renamed from: u */
    public View f75443u;

    /* renamed from: v */
    public View f75444v;

    /* renamed from: w */
    public View f75445w;

    /* renamed from: x */
    public ViewFlipper f75446x;

    /* renamed from: y */
    public MagicIndicator f75447y;

    /* renamed from: h */
    public boolean f75430h = true;

    /* renamed from: o */
    public boolean f75437o = true;

    /* renamed from: z */
    public int f75448z = 0;

    /* renamed from: A */
    public ArrayList<String> f75418A = new ArrayList<>();

    /* renamed from: B */
    public final AbstractC33877a f75419B = new C20504b();

    /* renamed from: D */
    public int f75421D = 0;

    /* renamed from: E */
    public CoursePlayerFragment.InterfaceC20450a1 f75422E = new C20508f();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.CoursePlayerWithNoteActivity$a */
    public class C20503a implements Observer<InterfaceC2930m.a> {

        /* renamed from: a */
        public final /* synthetic */ int f75449a;

        /* renamed from: b */
        public final /* synthetic */ int f75450b;

        /* renamed from: c */
        public final /* synthetic */ int f75451c;

        public C20503a(final int val$left, final int val$right, final int val$bottom) {
            this.f75449a = val$left;
            this.f75450b = val$right;
            this.f75451c = val$bottom;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable InterfaceC2930m.a insets) {
            if (CoursePlayerWithNoteActivity.this.getResources().getConfiguration().orientation != 2) {
                CoursePlayerWithNoteActivity.this.f75432j.setPadding(0, 0, 0, 0);
                return;
            }
            EventDragView eventDragView = CoursePlayerWithNoteActivity.this.f75432j;
            int i11 = this.f75449a + insets.f2962a.left;
            int paddingTop = CoursePlayerWithNoteActivity.this.f75432j.getPaddingTop();
            int i12 = this.f75450b;
            Rect rect = insets.f2962a;
            eventDragView.setPadding(i11, paddingTop, i12 + rect.right, this.f75451c + rect.bottom);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.CoursePlayerWithNoteActivity$b */
    public class C20504b extends AbstractC33877a {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.player.course.CoursePlayerWithNoteActivity$b$a */
        public class a implements View.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ int f75454a;

            public a(final int val$index) {
                this.f75454a = val$index;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                CoursePlayerWithNoteActivity.this.f75448z = this.f75454a;
                if (CoursePlayerWithNoteActivity.this.f75418A.size() > 1 && CoursePlayerWithNoteActivity.this.f75448z == 1) {
                    CoursePlayerWithNoteActivity.this.m81170O5();
                }
                CoursePlayerWithNoteActivity.this.f75446x.setDisplayedChild(this.f75454a);
                CoursePlayerWithNoteActivity.this.f75447y.m156238c(this.f75454a);
                CoursePlayerWithNoteActivity.this.f75419B.m136930e();
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        public C20504b() {
        }

        @Override // i80.AbstractC33877a
        /* renamed from: a */
        public int mo21812a() {
            return CoursePlayerWithNoteActivity.this.f75418A.size();
        }

        @Override // i80.AbstractC33877a
        /* renamed from: b */
        public InterfaceC33879c mo21813b(Context context) {
            LinePagerIndicator linePagerIndicator = new LinePagerIndicator(context);
            linePagerIndicator.setColors(Integer.valueOf(Color.parseColor("#0099ff")));
            linePagerIndicator.setMode(2);
            linePagerIndicator.setRoundRadius(C33605b.m135900a(context, 3.0d));
            linePagerIndicator.setLineHeight(C33605b.m135900a(context, 3.0d));
            linePagerIndicator.setLineWidth(C33605b.m135900a(context, 16.0d));
            return linePagerIndicator;
        }

        @Override // i80.AbstractC33877a
        /* renamed from: c */
        public InterfaceC33880d mo21814c(Context context, int index) {
            ScaleTransitionPagerTitleView scaleTransitionPagerTitleView = new ScaleTransitionPagerTitleView(context);
            scaleTransitionPagerTitleView.setText((CharSequence) CoursePlayerWithNoteActivity.this.f75418A.get(index));
            scaleTransitionPagerTitleView.setTextSize(17.0f);
            scaleTransitionPagerTitleView.setNormalColor(Color.parseColor("#999999"));
            scaleTransitionPagerTitleView.setSelectedColor(Color.parseColor("#333333"));
            scaleTransitionPagerTitleView.setOnClickListener(new a(index));
            return scaleTransitionPagerTitleView;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.CoursePlayerWithNoteActivity$c */
    public class C20505c implements Observer<NoteBook> {
        public C20505c() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(NoteBook noteBook) {
            CoursePlayerWithNoteActivity.this.f75440r = noteBook;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.player.course.CoursePlayerWithNoteActivity$d */
    public class ViewOnClickListenerC20506d implements View.OnClickListener {
        public ViewOnClickListenerC20506d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (CoursePlayerWithNoteActivity.this.f75437o) {
                CoursePlayerWithNoteActivity.this.f75437o = false;
                CoursePlayerWithNoteActivity.this.f75434l.setVisibility(8);
            } else {
                CoursePlayerWithNoteActivity.this.f75434l.setVisibility(0);
                CoursePlayerWithNoteActivity.this.f75437o = true;
            }
            if (CoursePlayerWithNoteActivity.this.f75430h) {
                CoursePlayerWithNoteActivity.this.m81191v5();
            } else {
                CoursePlayerWithNoteActivity.this.m81192w5();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.player.course.CoursePlayerWithNoteActivity$e */
    public class RunnableC20507e implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC20507e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            CoursePlayerWithNoteActivity.this.f75431i.setVisibility(0);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.CoursePlayerWithNoteActivity$f */
    public class C20508f implements CoursePlayerFragment.InterfaceC20450a1 {
        public C20508f() {
        }

        @Override // com.chaoxing.mobile.player.course.CoursePlayerFragment.InterfaceC20450a1
        /* renamed from: a */
        public void mo81116a() {
            if (CoursePlayerWithNoteActivity.this.f75423a != null) {
                CoursePlayerWithNoteActivity.this.f75423a.isAdded();
            }
            if (CoursePlayerWithNoteActivity.this.f75425c == null || !CoursePlayerWithNoteActivity.this.f75425c.isAdded()) {
                return;
            }
            CoursePlayerWithNoteActivity.this.f75425c.m68491nd();
        }

        @Override // com.chaoxing.mobile.player.course.CoursePlayerFragment.InterfaceC20450a1
        public void onComplete() {
            if (CoursePlayerWithNoteActivity.this.f75423a != null) {
                CoursePlayerWithNoteActivity.this.f75423a.isAdded();
            }
            if (CoursePlayerWithNoteActivity.this.f75425c == null || !CoursePlayerWithNoteActivity.this.f75425c.isAdded()) {
                return;
            }
            CoursePlayerWithNoteActivity.this.f75425c.m68483hd();
        }

        @Override // com.chaoxing.mobile.player.course.CoursePlayerFragment.InterfaceC20450a1
        public void onPause() {
            if (CoursePlayerWithNoteActivity.this.f75423a != null) {
                CoursePlayerWithNoteActivity.this.f75423a.isAdded();
            }
            if (CoursePlayerWithNoteActivity.this.f75425c == null || !CoursePlayerWithNoteActivity.this.f75425c.isAdded()) {
                return;
            }
            CoursePlayerWithNoteActivity.this.f75425c.m68483hd();
        }

        @Override // com.chaoxing.mobile.player.course.CoursePlayerFragment.InterfaceC20450a1
        public void onProgress(long curTime, long duration) {
            if (CoursePlayerWithNoteActivity.this.f75423a != null) {
                CoursePlayerWithNoteActivity.this.f75423a.isAdded();
            }
            if (CoursePlayerWithNoteActivity.this.f75425c == null || !CoursePlayerWithNoteActivity.this.f75425c.isAdded()) {
                return;
            }
            CoursePlayerWithNoteActivity.this.f75425c.m68491nd();
        }
    }

    /* renamed from: K5 */
    public void m81168K5() {
        this.f75420C = null;
        ConstraintLayout constraintLayout = this.f75431i;
        if (constraintLayout == null || constraintLayout.getVisibility() != 0) {
            return;
        }
        this.f75431i.setVisibility(8);
    }

    /* renamed from: t5 */
    public void m81189t5() {
        this.f75421D = 0;
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f75431i.getLayoutParams();
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) this.f75438p.getLayoutParams();
        ((ViewGroup.MarginLayoutParams) layoutParams2).width = this.f75435m / 3;
        ((ViewGroup.MarginLayoutParams) layoutParams2).height = -1;
        layoutParams2.rightToRight = 0;
        layoutParams2.leftToLeft = -1;
        this.f75438p.setLayoutParams(layoutParams2);
        layoutParams.width = -1;
        if (this.f75430h) {
            layoutParams.height = -1;
        } else {
            layoutParams.height = (int) C6514d.m23592a(this, 211.0f);
        }
        layoutParams.topMargin = (int) C6514d.m23592a(this, 0.0f);
        this.f75431i.setBackgroundColor(0);
        this.f75431i.setLayoutParams(layoutParams);
        this.f75423a.m81107oc();
        this.f75423a.m81087Xb(false);
        this.f75434l.setVisibility(8);
        this.f75433k.setVisibility(8);
    }

    /* renamed from: u5 */
    public void m81190u5() {
        this.f75421D = 1;
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f75431i.getLayoutParams();
        ViewGroup.LayoutParams layoutParams2 = this.f75438p.getLayoutParams();
        layoutParams2.width = (int) C6514d.m23592a(this, 60.0f);
        layoutParams2.height = (int) C6514d.m23592a(this, 60.0f);
        this.f75438p.setLayoutParams(layoutParams2);
        layoutParams.width = (int) C6514d.m23592a(this, 50.0f);
        layoutParams.height = (int) C6514d.m23592a(this, 50.0f);
        if (this.f75430h) {
            layoutParams.topMargin = (int) C6514d.m23592a(this, 30.0f);
        } else {
            layoutParams.topMargin = (int) C6514d.m23592a(this, 50.0f);
        }
        layoutParams.removeRule(9);
        this.f75431i.setBackgroundColor(0);
        layoutParams.addRule(11);
        this.f75431i.setLayoutParams(layoutParams);
        this.f75434l.setVisibility(8);
        this.f75433k.setVisibility(8);
    }

    /* renamed from: E5 */
    public static List<AiAnalysisFile> m81140E5(Uri imageUri) {
        ArrayList arrayList = new ArrayList();
        AiAgentImage aiAgentImage = new AiAgentImage();
        aiAgentImage.setLocalUri(imageUri.toString());
        aiAgentImage.setMimeType("image/jpeg");
        arrayList.add(new AiAnalysisFile(aiAgentImage, AnalysisFileType.image));
        return arrayList;
    }

    @NonNull
    /* renamed from: G5 */
    public static CozeCourse m81141G5(CourseVideo courseVideo, String mComeFrom) {
        CozeCourse cozeCourse = new CozeCourse();
        cozeCourse.setCourseId(courseVideo.getCourseId());
        cozeCourse.setTeacher(!ChapterDetailActivity.f21979P.equals(mComeFrom));
        cozeCourse.setClazzId(courseVideo.getClazzId());
        cozeCourse.setPersonId(courseVideo.getCpi());
        cozeCourse.setUnitId(courseVideo.getBelongschoolid());
        HashMap<String, String> map = new HashMap<>();
        map.put("courseId", courseVideo.getCourseId());
        map.put("clazzId", courseVideo.getClazzId());
        map.put("cpi", courseVideo.getCpi());
        map.put("knowledgeId", courseVideo.getKnowledgeId());
        map.put("_jobId", courseVideo.getJobid());
        cozeCourse.setReportParams(map);
        return cozeCourse;
    }

    /* renamed from: X5 */
    public static void m81146X5(FragmentActivity context, Attachment attachment, int time, String cid, String noteId) {
        Intent intent = new Intent(context, (Class<?>) CoursePlayerWithNoteActivity.class);
        PlayerNoteMarkData playerNoteMarkData = new PlayerNoteMarkData();
        playerNoteMarkData.setAttachment(attachment);
        playerNoteMarkData.setTime(time);
        playerNoteMarkData.setCid(cid);
        intent.putExtra("noteId", noteId);
        intent.putExtra("markData", playerNoteMarkData);
        context.startActivity(intent);
    }

    private void initView() {
        this.f75431i = (ConstraintLayout) findViewById(C8207R.id.event_window);
        this.f75432j = (EventDragView) findViewById(C8207R.id.dragView);
        this.f75438p = findViewById(C8207R.id.fl_web);
        this.f75439q = findViewById(C8207R.id.fl_video);
        this.f75444v = findViewById(C8207R.id.fl_write_note);
        this.f75443u = findViewById(C8207R.id.fl_ai_chat);
        this.f75445w = findViewById(C8207R.id.fl_ai_interpret);
        this.f75446x = (ViewFlipper) findViewById(C8207R.id.view_flipper);
        this.f75447y = (MagicIndicator) findViewById(C8207R.id.tabs);
        this.f75433k = (AppCompatImageView) findViewById(C8207R.id.iv_scale);
        this.f75434l = (AppCompatImageView) findViewById(C8207R.id.iv_move);
        FrameLayout frameLayout = (FrameLayout) findViewById(C8207R.id.fl_video);
        ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
        layoutParams.width = -1;
        layoutParams.height = -1;
        frameLayout.setLayoutParams(layoutParams);
        m81159n6();
        m81172R5();
        m81151e6();
        m81171P5();
        m81160p6();
    }

    /* renamed from: n6 */
    private void m81159n6() {
        this.f75423a = new CoursePlayerFragment();
        Bundle extras = getIntent().getExtras();
        if (extras == null) {
            extras = new Bundle();
        }
        extras.putString("webPageId", this.f75428f);
        extras.putParcelable("markData", this.f75441s);
        this.f75423a.setArguments(extras);
        this.f75423a.m81090Zb(this.f75422E);
        getSupportFragmentManager().beginTransaction().add(C8207R.id.fl_video, this.f75423a).commitAllowingStateLoss();
    }

    /* renamed from: p6 */
    private void m81160p6() {
        this.f75429g.m81532z().observe(this, new C20505c());
    }

    @Override // com.chaoxing.mobile.note.p238ui.CreateNote4VideoFragment.InterfaceC17551d
    /* renamed from: F0 */
    public void mo68496F0() {
        CreateNote4VideoFragment createNote4VideoFragment = this.f75425c;
        if (createNote4VideoFragment == null || !createNote4VideoFragment.isAdded()) {
            return;
        }
        this.f75425c.m68486jd(this.f75423a.m81094cb(), this.f75423a.m81096db());
    }

    /* renamed from: H5 */
    public final String m81165H5(String str) {
        StringBuilder sb2 = new StringBuilder(str);
        if (str.contains("?")) {
            sb2.append("&mode=" + (!this.f75430h ? 1 : 0));
            sb2.append("&annostatus=" + this.f75421D);
        } else {
            sb2.append("?mode=" + (!this.f75430h ? 1 : 0));
            sb2.append("&annostatus=" + this.f75421D);
        }
        return sb2.toString();
    }

    /* renamed from: I5 */
    public void m81166I5() {
        MultiPlatformChatFragment multiPlatformChatFragment = this.f75426d;
        if (multiPlatformChatFragment != null && multiPlatformChatFragment.isAdded()) {
            getSupportFragmentManager().beginTransaction().remove(this.f75426d).commitAllowingStateLoss();
            this.f75426d = null;
            this.f75443u.setVisibility(0);
        }
        m81181c6();
    }

    /* renamed from: J5 */
    public void m81167J5() {
        CreateNote4VideoFragment createNote4VideoFragment = this.f75425c;
        if (createNote4VideoFragment != null && createNote4VideoFragment.isAdded()) {
            getSupportFragmentManager().beginTransaction().remove(this.f75425c).commitAllowingStateLoss();
            this.f75425c = null;
            this.f75443u.setVisibility(8);
        }
        C7685b.m29117f(getApplicationContext()).m29129c();
    }

    /* renamed from: L5 */
    public void m81169L5() {
        if (this.f75430h) {
            WindowInsetsControllerCompat insetsController = WindowCompat.getInsetsController(getWindow(), getWindow().getDecorView());
            insetsController.setAppearanceLightStatusBars(false);
            insetsController.setAppearanceLightNavigationBars(false);
            insetsController.hide(WindowInsetsCompat.Type.statusBars());
        }
    }

    /* renamed from: O5 */
    public void m81170O5() {
        if (this.f75425c == null) {
            CreateNote4VideoFragment createNote4VideoFragment = new CreateNote4VideoFragment();
            this.f75425c = createNote4VideoFragment;
            createNote4VideoFragment.m68489md(this);
            Bundle extras = getIntent().getExtras();
            if (extras == null) {
                extras = new Bundle();
            }
            String strM81523q = this.f75429g.m81523q();
            if (C33960f.m137127c(strM81523q)) {
                return;
            }
            String objectid = this.f75429g.m81527u().getObjectid();
            NoteBook noteBook = this.f75440r;
            if (noteBook != null) {
                extras.putParcelable("noteBook", noteBook);
            }
            if (!TextUtils.isEmpty(this.f75442t)) {
                extras.putString("noteId", this.f75442t);
            }
            extras.putBoolean("canRecord", false);
            extras.putBoolean(CommonHtmlEditorFragment.f25131l3, false);
            extras.putBoolean("isSaveDraft", true);
            extras.putString("releateId", objectid);
            extras.putString("other", strM81523q);
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
            CoursePlayerFragment coursePlayerFragment = this.f75423a;
            if (coursePlayerFragment != null && coursePlayerFragment.isAdded()) {
                arrayList.add(this.f75423a.m81094cb());
            }
            extras.putParcelableArrayList("listAttachment", arrayList);
            this.f75425c.setArguments(extras);
            this.f75425c.m68674Lc(this);
        }
        if (this.f75425c.isAdded()) {
            return;
        }
        getSupportFragmentManager().beginTransaction().add(C8207R.id.fl_write_note, this.f75425c).commitAllowingStateLoss();
        m81181c6();
    }

    /* renamed from: P5 */
    public void m81171P5() {
        CommonNavigator commonNavigator = new CommonNavigator(this);
        commonNavigator.setAdapter(this.f75419B);
        commonNavigator.setAdjustMode(true);
        commonNavigator.setIndicatorOnTop(true);
        this.f75447y.setNavigator(commonNavigator);
        this.f75447y.m156238c(this.f75448z);
    }

    /* renamed from: R5 */
    public final void m81172R5() {
        ViewGroup.LayoutParams layoutParams = this.f75438p.getLayoutParams();
        layoutParams.width = this.f75435m / 2;
        layoutParams.height = this.f75436n / 2;
        this.f75438p.setLayoutParams(layoutParams);
        this.f75431i.setVisibility(8);
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(WebLink.URL_ABOUT_BLANK);
        webViewerParams.setUseClientTool(0);
        webViewerParams.setToolbarType(0);
        webViewerParams.setTransparentWebView(1);
        new WebAppViewerFragment();
        WebAppViewerFragment webAppViewerFragmentM93488qa = WebAppViewerFragment.m93488qa(webViewerParams);
        this.f75424b = webAppViewerFragmentM93488qa;
        webAppViewerFragmentM93488qa.m93526Ra(0);
        getSupportFragmentManager().beginTransaction().add(C8207R.id.fl_web, this.f75424b).commitAllowingStateLoss();
    }

    /* renamed from: T5 */
    public void m81173T5(Uri uri) {
        CreateNote4VideoFragment createNote4VideoFragment = this.f75425c;
        if (createNote4VideoFragment == null || !createNote4VideoFragment.isAdded()) {
            return;
        }
        this.f75425c.m68479ed(uri);
    }

    /* renamed from: V5 */
    public boolean m81175V5() {
        return this.f75430h;
    }

    /* renamed from: Z5 */
    public final void m81178Z5() {
        if (this.f75420C != null) {
            WebViewerParams webViewerParams = new WebViewerParams();
            webViewerParams.setUrl(m81165H5(this.f75420C.getUrl()));
            webViewerParams.setUseClientTool(0);
            webViewerParams.setToolbarType(0);
            webViewerParams.setTransparentWebView(1);
            this.f75424b.m93570oa(webViewerParams);
        }
    }

    /* renamed from: a6 */
    public void m81179a6() {
        CreateNote4VideoFragment createNote4VideoFragment = this.f75425c;
        if (createNote4VideoFragment == null || !createNote4VideoFragment.isAdded()) {
            return;
        }
        this.f75425c.m68669Bc();
        this.f75425c.m68674Lc(this);
    }

    /* renamed from: d6 */
    public final void m81182d6() {
        ViewGroup.LayoutParams layoutParams = this.f75433k.getLayoutParams();
        ViewGroup.LayoutParams layoutParams2 = this.f75434l.getLayoutParams();
        layoutParams.width = (int) C6514d.m23592a(this, 30.0f);
        layoutParams.height = (int) C6514d.m23592a(this, 30.0f);
        this.f75433k.setLayoutParams(layoutParams);
        layoutParams2.width = (int) C6514d.m23592a(this, 30.0f);
        layoutParams2.height = (int) C6514d.m23592a(this, 30.0f);
        this.f75434l.setLayoutParams(layoutParams2);
    }

    @Override // com.chaoxing.library.app.BaseActivity, android.app.Activity
    public void finish() {
        CreateNote4VideoFragment createNote4VideoFragment = this.f75425c;
        if (createNote4VideoFragment != null && createNote4VideoFragment.isAdded()) {
            m81139C5();
            CoursePlayerFragment coursePlayerFragment = this.f75423a;
            if (coursePlayerFragment == null || !coursePlayerFragment.isAdded()) {
                return;
            }
            this.f75423a.m81092bb();
            return;
        }
        MultiPlatformChatFragment multiPlatformChatFragment = this.f75426d;
        if (multiPlatformChatFragment != null && multiPlatformChatFragment.isAdded()) {
            m81195z5();
            CoursePlayerFragment coursePlayerFragment2 = this.f75423a;
            if (coursePlayerFragment2 == null || !coursePlayerFragment2.isAdded()) {
                return;
            }
            this.f75423a.m81092bb();
            return;
        }
        WebAppViewerFragment webAppViewerFragment = this.f75427e;
        if (webAppViewerFragment == null || !webAppViewerFragment.isAdded()) {
            super.finish();
            return;
        }
        m81163A5();
        CoursePlayerFragment coursePlayerFragment3 = this.f75423a;
        if (coursePlayerFragment3 == null || !coursePlayerFragment3.isAdded()) {
            return;
        }
        this.f75423a.m81092bb();
    }

    /* renamed from: g6 */
    public final void m81183g6() {
        if (this.f75420C == null || !Objects.equals(TestItem.STYLE.PPT.name(), this.f75420C.getStyle())) {
            return;
        }
        this.f75432j.setDragAble(true);
    }

    @Override // com.chaoxing.mobile.note.p238ui.CreateNoteEditorFragment.InterfaceC17561c1
    /* renamed from: i0 */
    public void mo68697i0() {
        C6518a.m23606k(this, "保存成功").m23623s();
        CreateNote4VideoFragment createNote4VideoFragment = this.f75425c;
        if (createNote4VideoFragment == null || !createNote4VideoFragment.isAdded()) {
            return;
        }
        this.f75425c.m68668Ac();
        this.f75425c.m68674Lc(this);
    }

    /* renamed from: i6 */
    public final void m81184i6() {
        CoursePlayerFragment coursePlayerFragment = this.f75423a;
        if (coursePlayerFragment == null || !coursePlayerFragment.isAdded()) {
            return;
        }
        this.f75423a.m81084Vb();
    }

    /* renamed from: j6 */
    public void m81185j6(CourseVideo courseVideo, String mComeFrom, Uri imageUri) {
        if (courseVideo == null) {
            return;
        }
        if (this.f75426d == null) {
            MultiPlatformAgent multiPlatformAgent = new MultiPlatformAgent();
            multiPlatformAgent.setAgentId(UUID.randomUUID().toString());
            multiPlatformAgent.setNativeAgent(AiCoze.course_video.config());
            if (imageUri != null) {
                C0100a c0100a = new C0100a();
                c0100a.m446g(m81140E5(imageUri));
                multiPlatformAgent.setRequestConfig(c0100a);
            }
            multiPlatformAgent.setCozeCourse(m81141G5(courseVideo, mComeFrom));
            multiPlatformAgent.setPlatform(AiPlatform.coze);
            this.f75426d = MultiPlatformChatFragment.m20789E9(multiPlatformAgent, true);
        }
        this.f75418A.clear();
        this.f75418A.add("不懂");
        this.f75447y.setVisibility(8);
        this.f75446x.setDisplayedChild(2);
        if (this.f75426d.isAdded()) {
            return;
        }
        getSupportFragmentManager().beginTransaction().add(C8207R.id.fl_ai_chat, this.f75426d).commitAllowingStateLoss();
        m81180b6();
    }

    /* renamed from: k6 */
    public void m81186k6(CourseVideo courseVideo, String mComeFrom) {
        if (courseVideo == null) {
            return;
        }
        if (this.f75427e == null) {
            WebViewerParams webViewerParams = new WebViewerParams();
            webViewerParams.setUrl(C35143b.m139376a(courseVideo.getCourseId(), courseVideo.getKnowledgeId(), courseVideo.getCardId(), courseVideo.getClazzId(), courseVideo.getCpi(), courseVideo.getObjectid(), ChapterDetailActivity.f21979P.equals(mComeFrom) ? "s" : "t"));
            webViewerParams.setUseClientTool(0);
            webViewerParams.setToolbarType(0);
            webViewerParams.setTransparentWebView(1);
            this.f75427e = WebAppViewerFragment.m93488qa(webViewerParams);
        }
        this.f75418A.clear();
        this.f75418A.add("AI解读");
        this.f75418A.add("笔记");
        this.f75447y.setVisibility(0);
        this.f75448z = 0;
        this.f75447y.m156238c(0);
        this.f75419B.m136930e();
        this.f75446x.setDisplayedChild(0);
        if (this.f75427e.isAdded()) {
            return;
        }
        this.f75447y.setVisibility(0);
        getSupportFragmentManager().beginTransaction().add(C8207R.id.fl_ai_interpret, this.f75427e).commitAllowingStateLoss();
        m81180b6();
    }

    /* renamed from: o6 */
    public void m81188o6(TestItem testItem) {
        TestItem testItem2 = this.f75420C;
        if (testItem2 == null || !Objects.equals(testItem2.getUrl(), testItem.getUrl())) {
            this.f75420C = testItem;
            if (testItem != null) {
                if (Objects.equals(TestItem.STYLE.WEB.name(), testItem.getStyle()) || Objects.equals(TestItem.STYLE.QUIZ.name(), testItem.getStyle()) || Objects.equals(TestItem.STYLE.IMG.name(), testItem.getStyle()) || Objects.equals(TestItem.STYLE.FACE.name(), testItem.getStyle())) {
                    m81193x5();
                } else if (Objects.equals(TestItem.STYLE.ANNOTATION.name(), testItem.getStyle())) {
                    m81189t5();
                } else if (Objects.equals(TestItem.STYLE.PPT.name(), testItem.getStyle())) {
                    if (testItem.getFp() == 0) {
                        this.f75423a.m81105nc(testItem);
                        m81168K5();
                        return;
                    } else {
                        this.f75437o = true;
                        m81183g6();
                        if (this.f75430h) {
                            m81191v5();
                        } else {
                            m81192w5();
                        }
                    }
                }
                WebAppViewerFragment webAppViewerFragment = this.f75424b;
                if (webAppViewerFragment == null || !webAppViewerFragment.isAdded()) {
                    return;
                }
                WebViewerParams webViewerParams = new WebViewerParams();
                webViewerParams.setUrl(m81165H5(testItem.getUrl()));
                webViewerParams.setUseClientTool(0);
                webViewerParams.setToolbarType(0);
                this.f75424b.m93570oa(webViewerParams);
                getWeakHandler().postDelayed(new RunnableC20507e(), 200L);
            }
        }
    }

    /* renamed from: x5 */
    public final void m81193x5() {
        if (this.f75420C != null) {
            if (Objects.equals(TestItem.STYLE.PPT.name(), this.f75420C.getStyle())) {
                if (this.f75430h) {
                    this.f75437o = true;
                    m81191v5();
                    return;
                } else {
                    this.f75437o = true;
                    m81192w5();
                    return;
                }
            }
            if (Objects.equals(TestItem.STYLE.ANNOTATION.name(), this.f75420C.getStyle())) {
                m81190u5();
                return;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f75438p.getLayoutParams();
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f75431i.getLayoutParams();
            marginLayoutParams.width = -1;
            marginLayoutParams.height = -1;
            layoutParams.width = -1;
            layoutParams.height = -1;
            layoutParams.topMargin = 0;
            this.f75431i.setLayoutParams(layoutParams);
            this.f75438p.setLayoutParams(marginLayoutParams);
            this.f75437o = false;
            this.f75434l.setVisibility(8);
            this.f75433k.setVisibility(8);
            C8162a.m31301a(this.f75431i);
        }
    }

    /* renamed from: y5 */
    public void m81194y5(CommonHtmlEditorFragment.InterfaceC7753n2 listener) {
        CreateNote4VideoFragment createNote4VideoFragment = this.f75425c;
        if (createNote4VideoFragment == null || !createNote4VideoFragment.isAdded()) {
            return;
        }
        this.f75425c.m68484id(listener);
    }

    /* renamed from: C5 */
    private void m81139C5() {
        C8162a.m31301a(getCurrentFocus());
        CreateNote4VideoFragment createNote4VideoFragment = this.f75425c;
        if (createNote4VideoFragment != null && createNote4VideoFragment.isAdded()) {
            this.f75425c.m68488ld();
            getSupportFragmentManager().beginTransaction().remove(this.f75425c).commitAllowingStateLoss();
        }
        C7685b.m29117f(getApplicationContext()).m29129c();
        this.f75425c = null;
    }

    /* renamed from: e6 */
    private void m81151e6() {
        m81183g6();
        this.f75433k.setOnClickListener(new ViewOnClickListenerC20506d());
    }

    private void initData() {
        this.f75435m = C6515e.m23596a(this).getWidth();
        this.f75436n = C6515e.m23596a(this).getHeight();
        this.f75429g.m81492C();
    }

    /* renamed from: A5 */
    public final void m81163A5() {
        C8162a.m31301a(getCurrentFocus());
        WebAppViewerFragment webAppViewerFragment = this.f75427e;
        if (webAppViewerFragment != null && webAppViewerFragment.isAdded()) {
            getSupportFragmentManager().beginTransaction().remove(this.f75427e).commitAllowingStateLoss();
        }
        this.f75427e = null;
    }

    /* renamed from: F5 */
    public void m81164F5() {
        C8162a.m31301a(getCurrentFocus());
        CreateNote4VideoFragment createNote4VideoFragment = this.f75425c;
        if (createNote4VideoFragment != null && createNote4VideoFragment.isAdded()) {
            this.f75425c.m68488ld();
        }
        m81167J5();
        CoursePlayerFragment coursePlayerFragment = this.f75423a;
        if (coursePlayerFragment != null && coursePlayerFragment.isAdded()) {
            this.f75423a.m81092bb();
        }
    }

    @Override // p045b9.InterfaceC2930m
    /* renamed from: L0 */
    public /* synthetic */ LiveData mo4115L0() {
        return C2929l.m4112a(this);
    }

    /* renamed from: U5 */
    public final void m81174U5() {
        mo4116Z1(getWindow().getDecorView());
        int paddingLeft = this.f75432j.getPaddingLeft();
        this.f75432j.getPaddingTop();
        mo4115L0().observe(this, new C20503a(paddingLeft, this.f75432j.getPaddingRight(), this.f75432j.getPaddingBottom()));
    }

    /* renamed from: W5 */
    public void m81176W5() {
        Window window = getWindow();
        window.addFlags(Integer.MIN_VALUE);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(-16777216);
        WindowCompat.setDecorFitsSystemWindows(window, false);
        WindowInsetsControllerCompat insetsController = WindowCompat.getInsetsController(getWindow(), getWindow().getDecorView());
        insetsController.setAppearanceLightStatusBars(false);
        insetsController.setAppearanceLightNavigationBars(false);
        insetsController.hide(WindowInsetsCompat.Type.statusBars());
        mo4116Z1(getWindow().getDecorView());
    }

    /* renamed from: Y5 */
    public void m81177Y5() {
        Window window = getWindow();
        window.addFlags(Integer.MIN_VALUE);
        window.setStatusBarColor(-16777216);
        window.setNavigationBarColor(-16777216);
        WindowCompat.setDecorFitsSystemWindows(window, true);
        WindowInsetsControllerCompat insetsController = WindowCompat.getInsetsController(getWindow(), getWindow().getDecorView());
        insetsController.setAppearanceLightStatusBars(false);
        insetsController.setAppearanceLightNavigationBars(false);
        insetsController.show(WindowInsetsCompat.Type.statusBars());
    }

    @Override // p045b9.InterfaceC2930m
    /* renamed from: Z1 */
    public /* synthetic */ void mo4116Z1(View view) {
        C2929l.m4113b(this, view);
    }

    /* renamed from: b6 */
    public final void m81180b6() {
        if (getWindow() != null) {
            getWindow().setSoftInputMode(50);
        }
    }

    /* renamed from: c6 */
    public final void m81181c6() {
        if (getWindow() != null) {
            getWindow().setSoftInputMode(18);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: m6 */
    public void m81187m6() {
        m81170O5();
        this.f75418A.clear();
        this.f75418A.add("笔记");
        this.f75447y.setVisibility(8);
        this.f75446x.setDisplayedChild(1);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.finish();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
        m81184i6();
        if (newConfig.orientation == 2) {
            m81178Z5();
            FrameLayout frameLayout = (FrameLayout) findViewById(C8207R.id.fl_video);
            ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
            layoutParams.width = -1;
            layoutParams.height = -1;
            frameLayout.setLayoutParams(layoutParams);
            CoursePlayerFragment coursePlayerFragment = this.f75423a;
            if (coursePlayerFragment != null && coursePlayerFragment.isAdded()) {
                this.f75423a.m81081Pb();
            }
            this.f75430h = true;
            m81193x5();
            m81176W5();
            return;
        }
        m81178Z5();
        FrameLayout frameLayout2 = (FrameLayout) findViewById(C8207R.id.fl_video);
        ViewGroup.LayoutParams layoutParams2 = frameLayout2.getLayoutParams();
        layoutParams2.width = -1;
        layoutParams2.height = (int) C6514d.m23592a(this, 211.0f);
        frameLayout2.setLayoutParams(layoutParams2);
        CoursePlayerFragment coursePlayerFragment2 = this.f75423a;
        if (coursePlayerFragment2 != null && coursePlayerFragment2.isAdded()) {
            this.f75423a.m81082Qb();
        }
        this.f75430h = false;
        m81193x5();
        m81177Y5();
        CoursePlayerFragment coursePlayerFragment3 = this.f75423a;
        if (coursePlayerFragment3 != null && coursePlayerFragment3.isAdded()) {
            this.f75423a.m81087Xb(true);
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.layout_course_player_with_note);
        this.f75429g = (CourseViewModel) new ViewModelProvider(this).get(CourseViewModel.class);
        this.f75428f = getIntent().getStringExtra("webPageId");
        this.f75441s = (PlayerNoteMarkData) getIntent().getParcelableExtra("markData");
        this.f75442t = getIntent().getStringExtra("noteId");
        initData();
        if (this.f75441s != null) {
            setRequestedOrientation(-1);
            m81177Y5();
        } else {
            setRequestedOrientation(0);
            m81176W5();
        }
        initView();
        m81174U5();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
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

    /* renamed from: v5 */
    public final void m81191v5() {
        m81182d6();
        this.f75432j.setPortrait(false);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f75438p.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f75431i.getLayoutParams();
        if (this.f75437o) {
            layoutParams.removeRule(11);
            layoutParams.addRule(9);
            layoutParams.width = (int) C6514d.m23592a(this, 270.0f);
            layoutParams.height = (int) C6514d.m23592a(this, 152.0f);
            this.f75431i.setLayoutParams(layoutParams);
            marginLayoutParams.width = (int) C6514d.m23592a(this, 270.0f);
            marginLayoutParams.height = (int) C6514d.m23592a(this, 152.0f);
            this.f75438p.setLayoutParams(marginLayoutParams);
            this.f75437o = true;
            this.f75434l.setVisibility(0);
        } else {
            marginLayoutParams.width = -1;
            marginLayoutParams.height = -1;
            layoutParams.width = -1;
            layoutParams.height = -1;
            this.f75431i.setLayoutParams(layoutParams);
            this.f75438p.setLayoutParams(marginLayoutParams);
            this.f75437o = false;
            this.f75434l.setVisibility(8);
        }
        this.f75433k.setVisibility(0);
    }

    /* renamed from: w5 */
    public final void m81192w5() {
        m81182d6();
        this.f75432j.setPortrait(true);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f75438p.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f75431i.getLayoutParams();
        if (this.f75437o) {
            layoutParams.removeRule(11);
            layoutParams.addRule(9);
            marginLayoutParams.width = (int) C6514d.m23592a(this, 165.0f);
            marginLayoutParams.height = (int) C6514d.m23592a(this, 94.0f);
            layoutParams.width = (int) C6514d.m23592a(this, 165.0f);
            layoutParams.height = (int) C6514d.m23592a(this, 94.0f);
            this.f75431i.setLayoutParams(layoutParams);
            this.f75438p.setLayoutParams(marginLayoutParams);
            this.f75437o = true;
            this.f75434l.setVisibility(0);
        } else {
            marginLayoutParams.width = -1;
            marginLayoutParams.height = (int) C6514d.m23592a(this, 211.0f);
            layoutParams.width = -1;
            layoutParams.height = (int) C6514d.m23592a(this, 211.0f);
            this.f75431i.setLayoutParams(layoutParams);
            this.f75438p.setLayoutParams(marginLayoutParams);
            this.f75437o = false;
            this.f75434l.setVisibility(8);
        }
        this.f75433k.setVisibility(0);
    }

    /* renamed from: z5 */
    public final void m81195z5() {
        C8162a.m31301a(getCurrentFocus());
        MultiPlatformChatFragment multiPlatformChatFragment = this.f75426d;
        if (multiPlatformChatFragment != null && multiPlatformChatFragment.isAdded()) {
            getSupportFragmentManager().beginTransaction().remove(this.f75426d).commitAllowingStateLoss();
        }
        this.f75426d = null;
    }

    @Override // com.chaoxing.library.app.BaseActivity
    public void setStatusBarColor() {
    }
}
