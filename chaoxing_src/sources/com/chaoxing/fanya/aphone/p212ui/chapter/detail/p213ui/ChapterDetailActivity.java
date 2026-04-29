package com.chaoxing.fanya.aphone.p212ui.chapter.detail.p213ui;

import android.R;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.android.common.widget.LoadingView;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.fanya.aphone.C6929b;
import com.chaoxing.fanya.aphone.C6934g;
import com.chaoxing.fanya.aphone.p212ui.chapter.detail.bean.ChapterDiscuss;
import com.chaoxing.fanya.aphone.p212ui.chapter.detail.bean.Clazz2;
import com.chaoxing.fanya.aphone.p212ui.chapter.detail.bean.Course2;
import com.chaoxing.fanya.aphone.p212ui.chapter.detail.bean.Knowledge2;
import com.chaoxing.fanya.aphone.p212ui.chapter.detail.bean.KnowledgeCard;
import com.chaoxing.fanya.aphone.p212ui.chapter.detail.p213ui.ChapterViewPager;
import com.chaoxing.fanya.aphone.p212ui.chapter.detail.viewmodel.ChapterDetailViewModel;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.C8528c;
import com.chaoxing.mobile.chat.C8560b;
import com.chaoxing.mobile.chat.ChatCourseInfo;
import com.chaoxing.mobile.chat.manager.C8768q1;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.course.bean.StudentInClazzResult;
import com.chaoxing.mobile.editor.EditorForHtmlFragment;
import com.chaoxing.mobile.fanya.C12265d;
import com.chaoxing.mobile.group.branch.C14125v;
import com.chaoxing.mobile.note.util.C18595m;
import com.chaoxing.mobile.notify.p239ui.CreateNoticeEditorActivity;
import com.chaoxing.mobile.study.course.InterfaceC22118e;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.screencast.ClassCastScreenManager;
import com.chaoxing.study.screencast.view.ScreenCastController;
import com.fanzhou.C25727R;
import com.fanzhou.loader.SimpleData;
import com.fanzhou.util.C26117w;
import com.google.android.material.tabs.TabLayout;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import de.C32518b;
import ie.C33960f;
import ie.C33967m;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;
import ml.C37768e;
import org.json.JSONObject;
import p011aa.C0117a;
import p1082xd.C41380a;
import p856pb.C38965a;
import p879qb.C39267b;
import p879qb.C39271f;
import p963tb.C40266a;
import p963tb.C40267b;
import p968ts.C40349c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ChapterDetailActivity extends BaseActivity implements View.OnClickListener, ChapterViewPager.InterfaceC6992b, LoadingView.OnRetryListener {

    /* renamed from: J */
    public static final String f21973J = "sp_course_chapter_detail";

    /* renamed from: K */
    public static final String f21974K = "show_review_tip";

    /* renamed from: L */
    public static final String f21975L = "ChapterDetailActivity";

    /* renamed from: M */
    public static final int f21976M = 0;

    /* renamed from: N */
    public static final int f21977N = 1;

    /* renamed from: O */
    public static final int f21978O = 39169;

    /* renamed from: P */
    public static final String f21979P = "student";

    /* renamed from: Q */
    public static final String f21980Q = "teacher";

    /* renamed from: R */
    public static final String f21981R = "watch";

    /* renamed from: S */
    public static final String f21982S = "review";

    /* renamed from: a */
    public TextView f21992a;

    /* renamed from: b */
    public RelativeLayout f21993b;

    /* renamed from: c */
    public TextView f21994c;

    /* renamed from: d */
    public TextView f21995d;

    /* renamed from: e */
    public TextView f21996e;

    /* renamed from: f */
    public ChapterTabLayout f21997f;

    /* renamed from: g */
    public ChapterViewPager f21998g;

    /* renamed from: h */
    public ChapterDetailAdapter f21999h;

    /* renamed from: i */
    public View f22000i;

    /* renamed from: j */
    public ScreenCastController f22001j;

    /* renamed from: k */
    public AlertDialog f22002k;

    /* renamed from: l */
    public View f22003l;

    /* renamed from: m */
    public TextView f22004m;

    /* renamed from: n */
    public ImageView f22005n;

    /* renamed from: o */
    public ChapterDetailViewModel f22006o;

    /* renamed from: r */
    public boolean f22009r;

    /* renamed from: s */
    public CToolbar f22010s;

    /* renamed from: t */
    public C37768e f22011t;

    /* renamed from: p */
    public int f22007p = -1;

    /* renamed from: q */
    public boolean f22008q = true;

    /* renamed from: u */
    public BroadcastReceiver f22012u = new C6975k();

    /* renamed from: v */
    public C39271f.f f22013v = new C6990z();

    /* renamed from: w */
    public Observer<StudentInClazzResult> f22014w = new C6965a0();

    /* renamed from: x */
    public Observer<Course2> f22015x = new C6966b();

    /* renamed from: y */
    public Observer<Boolean> f22016y = new C6967c();

    /* renamed from: z */
    public Observer<Knowledge2> f22017z = new C6968d();

    /* renamed from: A */
    public final TabLayout.OnTabSelectedListener f21983A = new C6969e();

    /* renamed from: B */
    public Observer<Boolean> f21984B = new C6970f();

    /* renamed from: C */
    public Observer<Boolean> f21985C = new C6971g();

    /* renamed from: D */
    public Observer<Boolean> f21986D = new C6972h();

    /* renamed from: E */
    public Observer<Integer> f21987E = new C6973i();

    /* renamed from: F */
    public Observer<SimpleData> f21988F = new C6974j();

    /* renamed from: G */
    public Observer<String> f21989G = new C6976l();

    /* renamed from: H */
    public CToolbar.InterfaceC8173c f21990H = new C6978n();

    /* renamed from: I */
    public C18595m.g f21991I = new C6983s();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.chapter.detail.ui.ChapterDetailActivity$a */
    public class C6964a implements InterfaceC22118e {
        public C6964a() {
        }

        @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
        /* renamed from: a */
        public void mo25642a() {
            ChapterDetailActivity.this.m25853L5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.chapter.detail.ui.ChapterDetailActivity$a0 */
    public class C6965a0 implements Observer<StudentInClazzResult> {
        public C6965a0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable StudentInClazzResult result) {
            if (result != null) {
                if (result.getWhetherStudentInClazz() == 0 || result.getWhetherStudentInClazz() == 3 || result.getWhetherStudentInClazz() == 2) {
                    ChapterDetailActivity.this.f22006o.m25970G().m159772F(ChapterDetailActivity.f21981R);
                    ChapterDetailActivity.this.f22006o.m25968E(false, ChapterDetailActivity.this);
                } else if (result.getWhetherStudentInClazz() != 4) {
                    C39267b c39267bM25970G = ChapterDetailActivity.this.f22006o.m25970G();
                    if (TextUtils.isEmpty(c39267bM25970G.m159792k()) || "0".equals(c39267bM25970G.m159792k())) {
                        c39267bM25970G.m159771E(result.getClazzid());
                        c39267bM25970G.m159780N(ChapterDetailActivity.this.m25852K5());
                    }
                    ChapterDetailActivity.this.f22006o.m25968E(true, ChapterDetailActivity.this);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.chapter.detail.ui.ChapterDetailActivity$b */
    public class C6966b implements Observer<Course2> {
        public C6966b() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Course2 course2) {
            if (course2 == null) {
                C6518a.m23606k(ChapterDetailActivity.this, "连接服务器失败，请稍后重试!").m23623s();
                return;
            }
            ChapterDetailActivity.this.m25853L5();
            ChapterDetailActivity.this.m25865b6();
            ChapterDetailActivity.this.f22006o.m25970G().m159780N(ChapterDetailActivity.this.f22006o.m25970G().m159804w());
            ChapterDetailActivity.this.f22006o.m25976M(0, ChapterDetailActivity.this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.chapter.detail.ui.ChapterDetailActivity$c */
    public class C6967c implements Observer<Boolean> {
        public C6967c() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Boolean aBoolean) {
            if (aBoolean == Boolean.TRUE) {
                ChapterDetailActivity.this.m25873n6();
                ChapterDetailActivity.this.m25870i6();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.chapter.detail.ui.ChapterDetailActivity$d */
    public class C6968d implements Observer<Knowledge2> {
        public C6968d() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Knowledge2 knowledge2) throws Resources.NotFoundException {
            ChapterDetailActivity.this.f22000i.setVisibility(8);
            if (knowledge2 == null) {
                ChapterDetailActivity.this.f22006o.m25977N(2);
                return;
            }
            if (knowledge2.layer < 1) {
                ChapterDetailActivity chapterDetailActivity = ChapterDetailActivity.this;
                chapterDetailActivity.mo25854O2(chapterDetailActivity.f22008q);
                return;
            }
            ChapterDetailActivity.this.f22006o.m25977N(1);
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            List<KnowledgeCard> list = knowledge2.cardList;
            if (list == null || list.isEmpty()) {
                arrayList2.add(ChapterWrapperFragment.m25921s9(knowledge2.f21929id, "", 1));
            } else {
                for (int i11 = 0; i11 < knowledge2.cardList.size(); i11++) {
                    KnowledgeCard knowledgeCard = knowledge2.cardList.get(i11);
                    knowledgeCard.position = i11;
                    arrayList.add(C33960f.m137127c(knowledgeCard.title) ? "无标题" : knowledgeCard.title);
                    arrayList2.add(ChapterWrapperFragment.m25921s9(knowledge2.f21929id, knowledgeCard.f21930id, knowledgeCard.getUsetp()));
                    if (C33960f.m137127c(knowledgeCard.title)) {
                        knowledgeCard.knowledgeTitile = knowledge2.name;
                    }
                }
            }
            ChapterDetailActivity chapterDetailActivity2 = ChapterDetailActivity.this;
            chapterDetailActivity2.f21999h = new ChapterDetailAdapter(chapterDetailActivity2.getSupportFragmentManager());
            ChapterDetailActivity.this.f21998g.setAdapter(ChapterDetailActivity.this.f21999h);
            ChapterDetailActivity.this.f21998g.setOffscreenPageLimit(1);
            ChapterDetailActivity.this.f21997f.setupWithViewPager(ChapterDetailActivity.this.f21998g);
            ChapterDetailActivity.this.f21999h.m25905f(arrayList);
            ChapterDetailActivity.this.f21999h.m25904e(arrayList2);
            ChapterDetailActivity.this.f21999h.notifyDataSetChanged();
            ChapterDetailActivity.this.m25856R5(arrayList);
            ChapterDetailActivity.this.f21998g.setCurrentItem(0);
            ChapterDetailActivity.this.f21998g.m25917J();
            knowledge2.label = ChapterDetailActivity.this.f22006o.m25970G().m159790i();
            Course2 course2M159795n = ChapterDetailActivity.this.f22006o.m25970G().m159795n();
            String str = knowledge2.name;
            if (C33960f.m137129e(course2M159795n.bulletformat) || "Number".equals(course2M159795n.bulletformat)) {
                str = knowledge2.label + " " + knowledge2.name;
            } else if ("Dot".equals(course2M159795n.bulletformat)) {
                str = knowledge2.name;
            }
            ChapterDetailActivity.this.f21992a.setText(str);
            ChapterDetailActivity.this.f21994c.setVisibility(8);
            ChapterDetailActivity.this.m25870i6();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.chapter.detail.ui.ChapterDetailActivity$e */
    public class C6969e implements TabLayout.OnTabSelectedListener {
        public C6969e() {
        }

        @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
        public void onTabSelected(TabLayout.Tab tab) throws Resources.NotFoundException {
            AppCompatTextView appCompatTextView;
            if (tab.getCustomView() != null && (appCompatTextView = (AppCompatTextView) tab.getCustomView().findViewById(C8207R.id.tv_title)) != null) {
                appCompatTextView.setSelected(true);
                appCompatTextView.setTextColor(ChapterDetailActivity.this.getResources().getColor(C8207R.color.white));
                ChapterDetailActivity.this.f21998g.setCurrentItem(tab.getPosition());
            }
        }

        @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
        public void onTabUnselected(TabLayout.Tab tab) {
            AppCompatTextView appCompatTextView;
            if (tab.getCustomView() != null && (appCompatTextView = (AppCompatTextView) tab.getCustomView().findViewById(C8207R.id.tv_title)) != null) {
                appCompatTextView.setSelected(false);
                appCompatTextView.setTextColor(ChapterDetailActivity.this.getResources().getColor(C8207R.color.color_474C59));
            }
        }

        @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
        public void onTabReselected(TabLayout.Tab tab) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.chapter.detail.ui.ChapterDetailActivity$f */
    public class C6970f implements Observer<Boolean> {
        public C6970f() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Boolean success) {
            if (success == null || !success.booleanValue()) {
                return;
            }
            C6335d.m22919d().mo22905d(ChapterDetailActivity.f21975L, "submit study success");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.chapter.detail.ui.ChapterDetailActivity$g */
    public class C6971g implements Observer<Boolean> {
        public C6971g() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Boolean result) {
            C39267b c39267bM25970G = ChapterDetailActivity.this.f22006o.m25970G();
            if (c39267bM25970G.m159805x()) {
                if (c39267bM25970G.m159786e(c39267bM25970G.m159788g()).layer <= 1 || result == Boolean.TRUE) {
                    c39267bM25970G.m159769C(c39267bM25970G.m159788g() + 1);
                    ChapterDetailActivity.this.f22006o.m25978O();
                } else {
                    ChapterDetailActivity.this.m25875p6(ChapterDetailActivity.this.getString(C8207R.string.knowledge_is_task));
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.chapter.detail.ui.ChapterDetailActivity$h */
    public class C6972h implements Observer<Boolean> {
        public C6972h() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Boolean startLoad) {
            ChapterDetailActivity.this.f22000i.setVisibility(8);
            if (startLoad == Boolean.TRUE) {
                ChapterDetailActivity.this.f21997f.setVisibility(8);
                ChapterDetailActivity.this.f21998g.mo25920v();
                if (ChapterDetailActivity.this.f21999h != null) {
                    ChapterDetailActivity.this.f21999h.m25903d();
                }
                ChapterDetailActivity.this.m25855O5();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.chapter.detail.ui.ChapterDetailActivity$i */
    public class C6973i implements Observer<Integer> {
        public C6973i() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Integer loadState) {
            if (loadState.intValue() == 0) {
                ChapterDetailActivity.this.f22000i.setVisibility(0);
            } else if (loadState.intValue() == 1) {
                ChapterDetailActivity.this.f22000i.setVisibility(8);
            } else if (loadState.intValue() == 2) {
                ChapterDetailActivity.this.f22000i.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.chapter.detail.ui.ChapterDetailActivity$j */
    public class C6974j implements Observer<SimpleData> {
        public C6974j() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable SimpleData simpleData) {
            if (simpleData != null) {
                if (simpleData.getResult() != 1) {
                    C6518a.m23606k(ChapterDetailActivity.this, simpleData.getMsg()).m23623s();
                } else if (ChapterDetailActivity.this.f22006o.m25970G().m159785d().cardList.size() > 1) {
                    ChapterDetailActivity.this.f22006o.m25978O();
                } else {
                    ChapterDetailActivity.this.setResult(-1);
                    ChapterDetailActivity.this.finish();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.chapter.detail.ui.ChapterDetailActivity$k */
    public class C6975k extends BroadcastReceiver {
        public C6975k() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("android.intent.action.CLOSE_SYSTEM_DIALOGS".equals(intent.getAction()) && TextUtils.equals(intent.getStringExtra(C8560b.f28065B), "homekey")) {
                C39271f.m159822n().m159830u();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.chapter.detail.ui.ChapterDetailActivity$l */
    public class C6976l implements Observer<String> {
        public C6976l() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable String tip) {
            if (!TextUtils.isEmpty(tip)) {
                ChapterDetailActivity.this.m25875p6(tip);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.chapter.detail.ui.ChapterDetailActivity$m */
    public class DialogInterfaceOnClickListenerC6977m implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC6977m() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ChapterDetailActivity.this.onBackPressed();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.chapter.detail.ui.ChapterDetailActivity$n */
    public class C6978n implements CToolbar.InterfaceC8173c {
        public C6978n() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar cToolbar, View view) {
            if (view == ChapterDetailActivity.this.f22010s.getLeftAction()) {
                ChapterDetailActivity.this.onBackPressed();
            } else if (view == ChapterDetailActivity.this.f22010s.getRightAction()) {
                ChapterDetailActivity.this.m25860W5();
            } else if (view == ChapterDetailActivity.this.f22010s.getRightAction2()) {
                ChapterDetailActivity.this.m25863Z5();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.chapter.detail.ui.ChapterDetailActivity$o */
    public class C6979o implements C38965a.e {
        public C6979o() {
        }

        @Override // p856pb.C38965a.e
        /* renamed from: a */
        public void mo25890a() {
            Intent intent = new Intent(ChapterDetailActivity.this, (Class<?>) CreateNoticeEditorActivity.class);
            Course2 course2M159795n = ChapterDetailActivity.this.f22006o.m25970G().m159795n();
            if (course2M159795n != null) {
                Bundle bundle = new Bundle();
                Course course = new Course();
                course.name = course2M159795n.name;
                course.bbsid = course2M159795n.bbsid;
                course.f23564id = course2M159795n.f21927id;
                course.imageurl = course2M159795n.imageurl;
                course.teacherfactor = course2M159795n.teacherfactor;
                course.clazzList = course2M159795n.getOldClazzList();
                course.fid = ChapterDetailActivity.this.f22006o.m25970G().m159799r();
                course.isMirror = ChapterDetailActivity.this.f22006o.m25970G().m159801t();
                C12265d.m47318b().m47322e("course", course);
                bundle.putInt("mFrom", 1);
                ArrayList arrayList = (ArrayList) ChapterDetailActivity.this.f22006o.m25970G().m159783b();
                if (arrayList != null) {
                    intent.putExtra("attachmentList", arrayList);
                }
                intent.putExtra("args", bundle);
                intent.putExtra(C10883e.f36843a, C10883e.f36861j);
                ChapterDetailActivity.this.startActivity(intent);
            }
        }

        @Override // p856pb.C38965a.e
        /* renamed from: b */
        public void mo25891b() {
            C39267b c39267bM25970G = ChapterDetailActivity.this.f22006o.m25970G();
            Course2 course2M159795n = c39267bM25970G.m159795n();
            if (course2M159795n != null) {
                C6934g.m25647g().m25660b(ChapterDetailActivity.this, course2M159795n, c39267bM25970G.m159785d());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.chapter.detail.ui.ChapterDetailActivity$p */
    public class DialogInterfaceOnClickListenerC6980p implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC6980p() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.chapter.detail.ui.ChapterDetailActivity$q */
    public class DialogInterfaceOnClickListenerC6981q implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ String f22035a;

        public DialogInterfaceOnClickListenerC6981q(final String val$cardId) {
            this.f22035a = val$cardId;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
            ChapterDetailActivity.this.f22006o.m25986s(this.f22035a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.chapter.detail.ui.ChapterDetailActivity$r */
    public class C6982r implements ScreenCastController.InterfaceC24791e {

        /* renamed from: a */
        public final /* synthetic */ int f22037a;

        @Override // com.chaoxing.study.screencast.view.ScreenCastController.InterfaceC24791e
        /* renamed from: a */
        public void mo25892a(int clickMode) {
            if (clickMode == 2) {
                C40349c.m163836b().m163841g(1);
            } else {
                C40349c.m163836b().m163841g(0);
            }
        }

        @Override // com.chaoxing.study.screencast.view.ScreenCastController.InterfaceC24791e
        /* renamed from: c */
        public void mo25893c(int clickMode) {
            if (clickMode == 2) {
                C40349c.m163836b().m163841g(2);
            } else {
                C40349c.m163836b().m163841g(0);
            }
        }

        public C6982r(final int val$position) {
            this.f22037a = val$position;
        }

        @Override // com.chaoxing.study.screencast.view.ScreenCastController.InterfaceC24791e
        /* renamed from: d */
        public void mo25894d(int clickMode) {
            C40349c.m163836b().m163841g(0);
            C39267b c39267bM25970G = ChapterDetailActivity.this.f22006o.m25970G();
            ClassCastScreenManager.m101093h().m101142z(c39267bM25970G.m159796o(), c39267bM25970G.m159802u(), this.f22037a + 1, 0, clickMode);
        }

        @Override // com.chaoxing.study.screencast.view.ScreenCastController.InterfaceC24791e
        /* renamed from: e */
        public void mo25895e(int clickMode) {
            C40349c.m163836b().m163841g(0);
            C39267b c39267bM25970G = ChapterDetailActivity.this.f22006o.m25970G();
            ClassCastScreenManager.m101093h().m101142z(c39267bM25970G.m159796o(), c39267bM25970G.m159802u(), this.f22037a + 1, 1, clickMode);
        }

        @Override // com.chaoxing.study.screencast.view.ScreenCastController.InterfaceC24791e
        /* renamed from: t */
        public void mo25896t() {
            C40349c.m163836b().m163841g(0);
            C39267b c39267bM25970G = ChapterDetailActivity.this.f22006o.m25970G();
            ClassCastScreenManager.m101093h().m101142z(c39267bM25970G.m159796o(), c39267bM25970G.m159802u(), this.f22037a + 1, -1, -1);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.chapter.detail.ui.ChapterDetailActivity$s */
    public class C6983s implements C18595m.g {
        public C6983s() {
        }

        @Override // com.chaoxing.mobile.note.util.C18595m.g
        /* renamed from: a */
        public void mo25897a() {
            ChapterDetailActivity.this.f22009r = true;
            ChapterDetailActivity.this.finish();
        }

        @Override // com.chaoxing.mobile.note.util.C18595m.g
        /* renamed from: b */
        public void mo25898b() {
            ChapterDetailActivity.this.f22009r = true;
            ChapterDetailActivity.this.finish();
        }

        @Override // com.chaoxing.mobile.note.util.C18595m.g
        /* renamed from: c */
        public void mo25899c() {
            ChapterDetailActivity.this.f22009r = true;
            ChapterDetailActivity.this.finish();
        }

        @Override // com.chaoxing.mobile.note.util.C18595m.g
        public void onCancel() {
            ChapterDetailActivity.this.f22009r = false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.chapter.detail.ui.ChapterDetailActivity$t */
    public class C6984t implements InterfaceC22118e {
        public C6984t() {
        }

        @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
        /* renamed from: a */
        public void mo25642a() {
            ChapterDetailActivity.this.m25849H5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.chapter.detail.ui.ChapterDetailActivity$u */
    public class DialogInterfaceOnClickListenerC6985u implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ boolean f22041a;

        /* renamed from: b */
        public final /* synthetic */ int f22042b;

        public DialogInterfaceOnClickListenerC6985u(final boolean val$cardChange, final int val$direction) {
            this.f22041a = val$cardChange;
            this.f22042b = val$direction;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) throws Resources.NotFoundException {
            if (this.f22041a && this.f22042b != -1) {
                ChapterDetailActivity.this.f21998g.setCurrentItem(this.f22042b);
            }
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.chapter.detail.ui.ChapterDetailActivity$v */
    public class DialogInterfaceOnClickListenerC6986v implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f22044a;

        public DialogInterfaceOnClickListenerC6986v(final int val$direction) {
            this.f22044a = val$direction;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
            ChapterDetailActivity chapterDetailActivity = ChapterDetailActivity.this;
            boolean z11 = true;
            if (this.f22044a == 1) {
                z11 = false;
            }
            chapterDetailActivity.m25857T5(z11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.chapter.detail.ui.ChapterDetailActivity$w */
    public class DialogInterfaceOnClickListenerC6987w implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC6987w() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
            ChapterDetailActivity.this.m25864a6();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.chapter.detail.ui.ChapterDetailActivity$x */
    public class C6988x implements Observer<C32518b<Boolean>> {
        public C6988x() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Boolean> dataWrapperApiResponse) {
            C6335d.m22919d().mo22905d(ChapterDetailActivity.f21975L, "student visit statistics");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.chapter.detail.ui.ChapterDetailActivity$y */
    public class C6989y implements InterfaceC22118e {
        public C6989y() {
        }

        @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
        /* renamed from: a */
        public void mo25642a() {
            ChapterDetailActivity.this.m25879t6();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.chapter.detail.ui.ChapterDetailActivity$z */
    public class C6990z implements C39271f.f {
        public C6990z() {
        }

        @Override // p879qb.C39271f.f
        /* renamed from: a */
        public void mo25901a(String msg) throws Resources.NotFoundException {
            if (ChapterDetailActivity.this.isFinishing()) {
                return;
            }
            ChapterDetailActivity.this.m25874o6(msg);
        }
    }

    /* renamed from: j6 */
    public static void m25832j6(int isMirror, String fid) {
        if (isMirror != 1) {
            C40267b.m163477b(null, null, null, null, null, null);
        } else if (C26117w.m106865q(fid)) {
            C8528c.m32295b();
        } else {
            C8528c.m32296c(fid);
        }
    }

    /* renamed from: F5 */
    public final void m25846F5(int lastPosition) {
        ChapterCardFragment chapterCardFragment;
        if (lastPosition != -1) {
            Fragment fragment = this.f21999h.m25902c().get(lastPosition);
            if (!(fragment instanceof ChapterWrapperFragment) || (chapterCardFragment = (ChapterCardFragment) ((ChapterWrapperFragment) fragment).m25924r9()) == null || chapterCardFragment.m25810ub() != 1 || chapterCardFragment.m25812yb()) {
                return;
            }
            String strM25811vb = chapterCardFragment.m25811vb();
            if (C0117a.m582d(strM25811vb)) {
                strM25811vb = getString(C8207R.string.course_chapter_save_work_tips);
            }
            m25878s6(strM25811vb, true, lastPosition);
        }
    }

    /* renamed from: U5 */
    public void m25858U5(int option, int cardNum) throws Resources.NotFoundException {
        if (cardNum == -1) {
            cardNum = 0;
        }
        if (this.f21999h.getCount() <= 1) {
            if (option == 1) {
                m25868e6(1);
                return;
            } else {
                m25868e6(16);
                return;
            }
        }
        if (option == 1) {
            if (cardNum == 0) {
                m25868e6(1);
                return;
            } else {
                this.f21998g.setCurrentItem(cardNum - 1, true);
                return;
            }
        }
        if (cardNum == this.f21999h.getCount() - 1) {
            m25868e6(16);
        } else {
            this.f21998g.setCurrentItem(cardNum + 1, true);
        }
    }

    /* renamed from: P5 */
    private void m25818P5() {
        this.f22010s.setOnActionClickListener(this.f21990H);
        this.f21995d.setOnClickListener(this);
        this.f21996e.setOnClickListener(this);
        this.f21998g.setOnChapterLoadListener(this);
        m25866c6();
    }

    private void init() {
        this.f22006o = (ChapterDetailViewModel) new ViewModelProvider(this).get(ChapterDetailViewModel.class);
        this.f22011t = C37768e.m155323q(this);
        C39267b c39267bM25970G = this.f22006o.m25970G();
        Intent intent = getIntent();
        c39267bM25970G.m159779M(intent.getStringExtra("knowledgeId"));
        c39267bM25970G.m159774H(intent.getStringExtra("courseId"));
        c39267bM25970G.m159771E(intent.getStringExtra("clazzId"));
        c39267bM25970G.m159772F(intent.getStringExtra("comefrom"));
        int intExtra = intent.getIntExtra("isMirror", 0);
        String stringExtra = intent.getStringExtra("fid");
        if (intExtra == 0) {
            intExtra = C40267b.f146615e;
        }
        m25832j6(intExtra, stringExtra);
        c39267bM25970G.m159778L(intExtra);
        c39267bM25970G.m159777K(stringExtra);
        c39267bM25970G.m159781O(intent.getBooleanExtra("singleBrowse", false));
        c39267bM25970G.m159780N(m25852K5());
    }

    private void initData() {
        C39267b c39267bM25970G = this.f22006o.m25970G();
        this.f22000i.setVisibility(0);
        if (c39267bM25970G.m159806y()) {
            this.f22006o.m25985r(this);
            return;
        }
        this.f22006o.m25968E(false, this);
        if ("teacher".equals(c39267bM25970G.m159793l())) {
            m25849H5();
        }
    }

    private void initView() {
        this.f22010s = (CToolbar) findViewById(C8207R.id.toolBar);
        this.f21992a = (TextView) findViewById(C8207R.id.tv_chapter_name);
        this.f21993b = (RelativeLayout) findViewById(C8207R.id.rl_edit_bar);
        this.f21994c = (TextView) findViewById(C8207R.id.tv_edit_time);
        this.f21995d = (TextView) findViewById(C8207R.id.tv_edit);
        this.f21996e = (TextView) findViewById(C8207R.id.tv_delete);
        this.f22010s.getTitleView().setText(C6929b.f21820f);
        this.f22010s.getTitleView().setFocusable(false);
        this.f22010s.getTitleView().setImportantForAccessibility(2);
        this.f22010s.getLeftAction().setContentDescription(getResources().getString(C8207R.string.accessibility_back_content_description));
        this.f21995d.setText(getResources().getString(C8207R.string.common_edit));
        this.f21996e.setText(getResources().getString(C25727R.string.common_delete));
        this.f21997f = (ChapterTabLayout) findViewById(C8207R.id.tb_chapter);
        this.f21998g = (ChapterViewPager) findViewById(C8207R.id.vp_chapter);
        this.f22000i = findViewById(C8207R.id.loading_view);
        this.f22001j = (ScreenCastController) findViewById(C8207R.id.screen_control);
        this.f22004m = (TextView) findViewById(C8207R.id.tv_review);
        View viewFindViewById = findViewById(C8207R.id.reviewTipsView);
        this.f22003l = viewFindViewById;
        viewFindViewById.setVisibility(8);
        ImageView imageView = (ImageView) findViewById(C8207R.id.icon_close);
        this.f22005n = imageView;
        imageView.setOnClickListener(this);
    }

    /* renamed from: u6 */
    private void m25839u6() {
        this.f22006o.m25973J().observe(this, this.f22014w);
        this.f22006o.m25969F().observe(this, this.f22015x);
        this.f22006o.m25989v().observe(this, this.f22017z);
        this.f22006o.m25965B().observe(this, this.f21984B);
        this.f22006o.m25964A().observe(this, this.f21986D);
        this.f22006o.m25990w().observe(this, this.f21985C);
        this.f22006o.m25987t().observe(this, this.f21988F);
        this.f22006o.m25992y().observe(this, this.f21987E);
        this.f22006o.m25993z().observe(this, this.f21989G);
        this.f22006o.m25967D().observe(this, this.f22016y);
    }

    @Override // com.chaoxing.fanya.aphone.p212ui.chapter.detail.p213ui.ChapterViewPager.InterfaceC6992b
    /* renamed from: H3 */
    public void mo25848H3(int lastPosition, int position) {
        if (this.f22006o.m25975L()) {
            return;
        }
        C39267b c39267bM25970G = this.f22006o.m25970G();
        ClassCastScreenManager.m101093h().m101103H(c39267bM25970G.m159796o(), c39267bM25970G.m159802u(), position + 1, 1, 1);
        m25869g6(position);
        m25871k6();
        m25846F5(lastPosition);
    }

    /* renamed from: H5 */
    public final void m25849H5() {
        this.f22006o.m25966C(this, new C6984t());
    }

    /* renamed from: I5 */
    public final Fragment m25850I5() {
        List<Fragment> listM25902c;
        int currentPage;
        ChapterDetailAdapter chapterDetailAdapter = this.f21999h;
        if (chapterDetailAdapter == null || (listM25902c = chapterDetailAdapter.m25902c()) == null || listM25902c.isEmpty() || (currentPage = this.f21998g.getCurrentPage()) >= listM25902c.size()) {
            return null;
        }
        Fragment fragment = listM25902c.get(currentPage);
        return fragment instanceof ChapterWrapperFragment ? ((ChapterWrapperFragment) fragment).m25924r9() : fragment;
    }

    /* renamed from: J5 */
    public final String m25851J5() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("label", this.f22006o.m25970G().m159790i());
            jSONObject.put("name", this.f22006o.m25970G().m159785d().name);
            return jSONObject.toString();
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: K5 */
    public final String m25852K5() {
        return !TextUtils.isEmpty(this.f22006o.m25970G().m159792k()) ? this.f22011t.m155332o(AccountManager.m97946E().m97969F().getUid(), this.f22006o.m25970G().m159792k()) : this.f22011t.m155333p(AccountManager.m97946E().m97969F().getUid(), this.f22006o.m25970G().m159796o());
    }

    /* renamed from: L5 */
    public final void m25853L5() {
        this.f22006o.m25974K(this, new C6964a());
    }

    /* renamed from: O5 */
    public final void m25855O5() {
        C39267b c39267bM25970G = this.f22006o.m25970G();
        ClassCastScreenManager.m101093h().m101103H(c39267bM25970G.m159796o(), c39267bM25970G.m159802u(), 1, 1, this.f22007p);
        m25869g6(0);
        this.f22006o.m25988u(this);
        m25879t6();
    }

    /* renamed from: R5 */
    public final void m25856R5(List<String> titleList) {
        AppCompatTextView appCompatTextView;
        this.f21997f.setVisibility(titleList.size() > 1 ? 0 : 8);
        this.f21997f.setTabMode(0);
        for (int i11 = 0; i11 < titleList.size(); i11++) {
            TabLayout.Tab tabAt = this.f21997f.getTabAt(i11);
            if (tabAt != null) {
                tabAt.setCustomView(C8207R.layout.chapter_tab_item);
                if (tabAt.getCustomView() != null && (appCompatTextView = (AppCompatTextView) tabAt.getCustomView().findViewById(C8207R.id.tv_title)) != null) {
                    if (i11 == 0) {
                        appCompatTextView.setSelected(true);
                        appCompatTextView.setTextColor(getResources().getColor(C8207R.color.white));
                    }
                    appCompatTextView.setText(titleList.get(i11));
                }
            }
        }
        this.f21997f.addOnTabSelectedListener(this.f21983A);
    }

    /* renamed from: T5 */
    public final void m25857T5(boolean nextPage) {
        if (this.f22006o.m25970G().m159807z()) {
            return;
        }
        this.f22007p = 1;
        this.f22008q = nextPage;
        this.f22006o.m25976M(nextPage ? 1 : -1, this);
    }

    /* renamed from: V5 */
    public final void m25859V5() {
        Knowledge2 knowledge2M159785d = this.f22006o.m25970G().m159785d();
        if (knowledge2M159785d == null) {
            return;
        }
        boolean z11 = knowledge2M159785d.cardList.size() <= 1;
        new CustomerDialog(this).m24858C(z11 ? "确定删除该章节吗？" : "确定删除该卡片吗？").m24869N(getString(C8207R.string.course_teacher_student_delete), new DialogInterfaceOnClickListenerC6981q(z11 ? null : knowledge2M159785d.cardList.get(this.f21998g.getCurrentPage()).f21930id)).m24864I(getString(C8207R.string.comment_cancle), new DialogInterfaceOnClickListenerC6980p()).show();
    }

    /* renamed from: W5 */
    public final void m25860W5() {
        ChapterDiscuss chapterDiscuss = new ChapterDiscuss();
        chapterDiscuss.setChapterId(this.f22006o.m25970G().m159802u());
        chapterDiscuss.setBbsid(this.f22006o.m25970G().m159784c());
        chapterDiscuss.setJsonExtra(m25851J5());
        Clazz2 clazz2 = this.f22006o.m25970G().m159795n().clazz;
        Course2 course2M159795n = this.f22006o.m25970G().m159795n();
        Course course = new Course();
        course.name = course2M159795n.name;
        course.bbsid = course2M159795n.bbsid;
        course.f23564id = course2M159795n.f21927id;
        course.imageurl = course2M159795n.imageurl;
        course.teacherfactor = course2M159795n.teacherfactor;
        Clazz clazz = new Clazz();
        ArrayList<Clazz2> arrayList = course2M159795n.clazzList;
        if ((arrayList == null || arrayList.isEmpty()) && clazz2 != null) {
            clazz.name = clazz2.name;
            clazz.f23564id = clazz2.f21925id;
            clazz.chatid = clazz2.chatid;
            clazz.bbsid = clazz2.bbsid;
            ArrayList<Clazz> arrayList2 = new ArrayList<>();
            course.clazzList = arrayList2;
            arrayList2.add(clazz);
        }
        Intent intentM54289d = C14125v.m54289d(this, null, this.f22006o.m25970G().m159784c(), null, course, 0, 0, course.clazzList, chapterDiscuss);
        clazz.course = course;
        ChatCourseInfo chatCourseInfoM33903s0 = C8768q1.m33733O0(this).m33903s0(clazz, false);
        if (chatCourseInfoM33903s0 != null) {
            intentM54289d.putExtra(C10883e.f36845b, C10883e.f36854f0);
            intentM54289d.putExtra("clazzData", chatCourseInfoM33903s0);
        }
        startActivity(intentM54289d);
    }

    /* renamed from: X5 */
    public final void m25861X5() throws UnsupportedEncodingException {
        Knowledge2 knowledge2M159785d = this.f22006o.m25970G().m159785d();
        C39267b c39267bM25970G = this.f22006o.m25970G();
        if (knowledge2M159785d == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("courseid", c39267bM25970G.m159796o());
            jSONObject.put("knowledgeid", knowledge2M159785d.f21929id);
            if (C33960f.m137141q(knowledge2M159785d.cardList)) {
                jSONObject.put("cardid", knowledge2M159785d.cardList.get(this.f21998g.getCurrentPage()).f21930id);
            }
            String string = jSONObject.toString();
            String strEncode = URLEncoder.encode("{}", "UTF-8");
            String strEncode2 = URLEncoder.encode(string, "UTF-8");
            String str = String.format(C40267b.f146632v + "ananas/editor-inner.html?conf=%s&params=%s&t=%s", strEncode, strEncode2, System.currentTimeMillis() + "");
            WebViewerParams webViewerParams = new WebViewerParams();
            webViewerParams.setUrl(str);
            webViewerParams.setTitle(getString(C8207R.string.course_chapter_edit_title));
            webViewerParams.setUseClientTool(1);
            Bundle bundle = new Bundle();
            bundle.putParcelable("webViewerParams", webViewerParams);
            bundle.putString("params", string);
            bundle.putString("conf", strEncode);
            bundle.putInt("isMirror", c39267bM25970G.m159801t());
            bundle.putString("fid", c39267bM25970G.m159799r());
            C8107h.m31049d(this, EditorForHtmlFragment.class, bundle, 39169, false);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: Z5 */
    public final void m25863Z5() {
        C38965a c38965a = new C38965a(this, this.f22010s);
        c38965a.m158946b(new C6979o());
        c38965a.m158947c();
    }

    /* renamed from: b6 */
    public final void m25865b6() {
        Clazz2 clazz2;
        Course2 course2M159795n = this.f22006o.m25970G().m159795n();
        if (!m25877r6()) {
            this.f22003l.setVisibility(8);
            return;
        }
        if (course2M159795n == null || (clazz2 = course2M159795n.clazz) == null) {
            return;
        }
        if (clazz2.state != 1) {
            this.f22003l.setVisibility(8);
        } else {
            this.f22004m.setText(getResources().getString(C8207R.string.review_knowledge_chapter));
            this.f22003l.setVisibility(0);
        }
    }

    /* renamed from: c6 */
    public void m25866c6() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.CLOSE_SYSTEM_DIALOGS");
        registerReceiver(this.f22012u, intentFilter, C41380a.m167629a(this), null);
    }

    /* renamed from: d6 */
    public void m25867d6() {
        this.f22006o.m25978O();
    }

    /* renamed from: g6 */
    public final void m25869g6(int position) {
        try {
            this.f22001j.setOnOptionListener(new C6982r(position));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: i6 */
    public final void m25870i6() {
        C39267b c39267bM25970G = this.f22006o.m25970G();
        if (c39267bM25970G.m159807z()) {
            this.f21993b.setVisibility(8);
            return;
        }
        if (!"teacher".equals(c39267bM25970G.m159793l())) {
            this.f21993b.setVisibility(8);
            return;
        }
        Course2 course2M159795n = this.f22006o.m25970G().m159795n();
        if ((course2M159795n == null || (course2M159795n.mappingcourseid == 0 && course2M159795n.role != 3)) && c39267bM25970G.m159801t() != 1) {
            this.f21993b.setVisibility(this.f22006o.m25983p() ? 0 : 8);
        } else {
            this.f21993b.setVisibility(8);
        }
    }

    /* renamed from: m6 */
    public void m25872m6(boolean scroll) {
        this.f21998g.setScroll(scroll);
    }

    /* renamed from: n6 */
    public final void m25873n6() {
        C39267b c39267bM25970G = this.f22006o.m25970G();
        if ("teacher".equals(c39267bM25970G.m159793l())) {
            this.f22010s.getRightAction().setVisibility(8);
            if (this.f22006o.m25970G().m159801t() == 1 || c39267bM25970G.m159807z()) {
                this.f22010s.getRightAction2().setVisibility(8);
            } else {
                this.f22010s.getRightAction2().setVisibility(0);
            }
            this.f22010s.getRightAction2().setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.ic_shared, 0, 0, 0);
            return;
        }
        if (f21979P.equals(c39267bM25970G.m159793l()) && c39267bM25970G.m159797p() == 1) {
            this.f22010s.getRightAction().setVisibility(0);
            this.f22010s.getRightAction().setText(getResources().getString(C8207R.string.course_discuss));
            this.f22010s.getRightAction().setTextColor(getResources().getColor(C8207R.color.chaoxing_blue));
        }
        this.f22010s.getRightAction2().setVisibility(8);
    }

    /* renamed from: o6 */
    public final void m25874o6(String msg) throws Resources.NotFoundException {
        sendBroadcast(new Intent(C40266a.f146607f));
        if (C33960f.m137127c(msg)) {
            msg = getResources().getString(C8207R.string.page_only_one_client);
        }
        if (this.f22002k == null) {
            this.f22002k = new AlertDialog.Builder(this).setCancelable(false).setTitle(R.string.dialog_alert_title).setMessage(msg).setPositiveButton(C8207R.string.f26861ok, new DialogInterfaceOnClickListenerC6977m()).create();
        }
        if (this.f22002k.isShowing()) {
            return;
        }
        this.f22002k.show();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        BroadcastReceiver broadcastReceiver = this.f22012u;
        if (broadcastReceiver != null) {
            unregisterReceiver(broadcastReceiver);
        }
        ChapterTabLayout chapterTabLayout = this.f21997f;
        if (chapterTabLayout != null) {
            chapterTabLayout.removeOnTabSelectedListener(this.f21983A);
        }
        ClassCastScreenManager.m101093h().m101138v(0);
        C39271f.m159822n().m159830u();
        C18595m.m73170e().m73173g();
        super.onDestroy();
    }

    /* renamed from: p6 */
    public final void m25875p6(String msg) {
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.m24858C(msg);
        customerDialog.m24866K(getResources().getString(C8207R.string.common_know), null);
        customerDialog.show();
    }

    /* renamed from: r6 */
    public final boolean m25877r6() {
        return !C33967m.m137199f(this, f21973J, f21974K, false);
    }

    @Override // com.android.common.widget.LoadingView.OnRetryListener
    public void retry() {
        this.f22006o.m25978O();
    }

    /* renamed from: s6 */
    public final void m25878s6(String msg, boolean cardChange, int direction) {
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.m24858C(msg);
        customerDialog.setCanceledOnTouchOutside(false);
        customerDialog.m24864I(getString(C8207R.string.positive), new DialogInterfaceOnClickListenerC6985u(cardChange, direction));
        customerDialog.show();
    }

    /* renamed from: t6 */
    public final void m25879t6() {
        if (this.f22006o.m25970G().m159767A()) {
            return;
        }
        this.f22006o.m25980Q(this, new C6989y()).observe(this, new C6988x());
    }

    @Override // com.chaoxing.fanya.aphone.p212ui.chapter.detail.p213ui.ChapterViewPager.InterfaceC6992b
    /* renamed from: C3 */
    public void mo25845C3(int direction) {
        m25868e6(direction);
    }

    /* renamed from: G5 */
    public final boolean m25847G5() {
        if (m25850I5() instanceof ChapterCardFragment) {
            ChapterCardFragment chapterCardFragment = (ChapterCardFragment) m25850I5();
            if (chapterCardFragment.m25810ub() == 1 && !chapterCardFragment.m25812yb()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.chaoxing.fanya.aphone.p212ui.chapter.detail.p213ui.ChapterViewPager.InterfaceC6992b
    /* renamed from: O2 */
    public void mo25854O2(boolean nextPage) {
        m25857T5(nextPage);
    }

    /* renamed from: a6 */
    public final void m25864a6() {
        if (m25850I5() instanceof ChapterCardFragment) {
            ChapterCardFragment chapterCardFragment = (ChapterCardFragment) m25850I5();
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("optionType", 2);
                chapterCardFragment.m93507Ha("CLIENT_CHAPTER_OPTION", jSONObject.toString());
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: e6 */
    public final void m25868e6(int direction) {
        if (m25850I5() instanceof ChapterCardFragment) {
            ChapterCardFragment chapterCardFragment = (ChapterCardFragment) m25850I5();
            boolean z11 = false;
            if (chapterCardFragment.m25812yb()) {
                if (direction != 1) {
                    z11 = true;
                }
                m25857T5(z11);
            } else {
                if (chapterCardFragment.m25810ub() == 1) {
                    String strM25811vb = chapterCardFragment.m25811vb();
                    if (C0117a.m582d(strM25811vb)) {
                        strM25811vb = getString(C8207R.string.course_chapter_save_work_tips);
                    }
                    m25878s6(strM25811vb, false, -1);
                    return;
                }
                if (chapterCardFragment.m25810ub() == 2) {
                    m25876q6(chapterCardFragment.m25811vb(), direction);
                }
            }
        }
    }

    /* renamed from: k6 */
    public void m25871k6() {
        if (m25850I5() instanceof ChapterCardFragment) {
            this.f21998g.setScroll(((ChapterCardFragment) m25850I5()).m25812yb());
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 26744) {
            if (resultCode == -1) {
                this.f22006o.m25978O();
                return;
            }
            return;
        }
        if (requestCode == 39169) {
            if (resultCode == -1) {
                m25867d6();
                return;
            }
            return;
        }
        if (requestCode == 20565 && resultCode == -1 && data != null) {
            int intExtra = data.getIntExtra("level", -1);
            if (intExtra != -1) {
                if (intExtra > 0) {
                    data.putExtra("level", intExtra - 1);
                    setResult(-1, data);
                    finish();
                    return;
                }
                return;
            }
            String stringExtra = data.getStringExtra("value");
            if (stringExtra != null && (m25850I5() instanceof ChapterCardFragment)) {
                ((ChapterCardFragment) m25850I5()).m93507Ha("CLIENT_WEB_EXTRAINFO", stringExtra);
            }
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (m25847G5()) {
            m25846F5(this.f21998g.getCurrentPage());
        } else {
            if (this.f22009r) {
                super.onBackPressed();
                return;
            }
            C18595m.m73170e().m73175i(this.f21991I);
            C18595m.m73170e().m73171d(this, 4, this.f22006o.m25970G().m159792k(), true, true);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) throws UnsupportedEncodingException {
        NBSActionInstrumentation.onClickEventEnter(v11);
        int id2 = v11.getId();
        if (id2 == C8207R.id.iv_chapter_edit_status) {
            m25862Y5();
        } else if (id2 == C8207R.id.tv_edit) {
            m25861X5();
        } else if (id2 == C8207R.id.tv_delete) {
            m25859V5();
        } else if (id2 == C8207R.id.icon_close) {
            C33967m.m137211r(this, f21973J, f21974K, true);
            m25865b6();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_chapter_detail);
        init();
        initView();
        m25839u6();
        m25818P5();
        initData();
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
        if (C26117w.m106852d(f21979P, this.f22006o.m25970G().m159793l())) {
            C39271f.m159822n().m159829t(true, this.f22013v);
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

    /* renamed from: q6 */
    public final void m25876q6(String tipMsg, int direction) {
        int i11;
        if (C33960f.m137127c(tipMsg)) {
            tipMsg = getString(C8207R.string.course_chapter_task_unfinish_tips);
        }
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.m24858C(tipMsg);
        customerDialog.setCanceledOnTouchOutside(false);
        if (direction == 1) {
            i11 = C8207R.string.course_pre_chapter;
        } else {
            i11 = C8207R.string.course_next_chapter;
        }
        customerDialog.m24864I(getString(i11), new DialogInterfaceOnClickListenerC6986v(direction));
        customerDialog.m24869N(getString(C8207R.string.course_chapter_go_study), new DialogInterfaceOnClickListenerC6987w());
        customerDialog.show();
    }

    /* renamed from: Y5 */
    public final void m25862Y5() {
    }
}
