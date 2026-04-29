package com.fanzhou.scholarship.p293ui;

import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.view.GestureDetector;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.bookshelf.dao.C6619i;
import com.chaoxing.core.DefaultFragmentActivity;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.core.util.C6782k;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.dao.InterfaceC6834g;
import com.fanzhou.C25727R;
import com.fanzhou.document.BookDetailUrlInfo;
import com.fanzhou.document.RssFavoriteInfo;
import com.fanzhou.document.SearchResultInfo;
import com.fanzhou.p295ui.TitledWebViewer;
import com.fanzhou.scholarship.document.C25893a;
import com.fanzhou.util.C26109o;
import com.fanzhou.util.C26112r;
import com.fanzhou.util.GestureDetectorOnGestureListenerC26105k;
import com.fanzhou.widget.GestureRelativeLayout;
import com.fort.andjni.JniLib;
import com.networkbench.agent.impl.fragmentadapt.FragmentTrackHelper;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import cw.C32306b;
import cw.C32307c;
import cw.C32308d;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;
import mm.C37784b;
import org.json.JSONObject;
import p1100xv.C41488a;
import p1119yd.C41628a;
import p1161zl.C41948a;
import p501d1.InterfaceC32369r;
import p556ew.C32910b;
import p678j9.C35095f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class JournalDetailActivity extends DefaultFragmentActivity {

    /* renamed from: a */
    public static final int f99326a = 1;

    /* renamed from: b */
    public static final int f99327b = 2;

    /* renamed from: c */
    public static final String f99328c = "JournalDetailActivity_lanuage_chinese";

    /* renamed from: d */
    public static final int f99329d = 1;

    /* renamed from: e */
    public static final int f99330e = 2;

    /* renamed from: f */
    public static final int f99331f = 3;

    /* renamed from: g */
    public static int f99332g = 1;

    /* renamed from: h */
    public static String f99333h = "_key_jourjal_detail";

    /* renamed from: i */
    public static String f99334i = "dxNumberUrl";

    /* renamed from: j */
    public static String f99335j = "d";

    /* renamed from: k */
    public static String f99336k = "mf.email";

    /* renamed from: l */
    public static String f99337l = "mf.title";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public static class JournalDetailFragment extends Fragment {

        /* renamed from: K */
        public static final int f99338K = 1026561;

        /* renamed from: L */
        public static final int f99339L = 50;

        /* renamed from: A */
        public ImageView f99340A;

        /* renamed from: B */
        public HandlerC25952f f99341B;

        /* renamed from: C */
        public ProgressDialog f99342C;

        /* renamed from: F */
        public View f99345F;

        /* renamed from: G */
        public C32307c f99346G;

        /* renamed from: I */
        public String f99348I;

        /* renamed from: J */
        public C26023n f99349J;

        /* renamed from: d */
        public InterfaceC6834g f99350d;

        /* renamed from: f */
        public GestureRelativeLayout f99352f;

        /* renamed from: g */
        public TextView f99353g;

        /* renamed from: h */
        public TextView f99354h;

        /* renamed from: i */
        public TextView f99355i;

        /* renamed from: j */
        public TextView f99356j;

        /* renamed from: k */
        public TextView f99357k;

        /* renamed from: l */
        public TextView f99358l;

        /* renamed from: m */
        public TextView f99359m;

        /* renamed from: n */
        public TextView f99360n;

        /* renamed from: o */
        public TextView f99361o;

        /* renamed from: p */
        public LinearLayout f99362p;

        /* renamed from: q */
        public LinearLayout f99363q;

        /* renamed from: r */
        public LinearLayout f99364r;

        /* renamed from: s */
        public TextView f99365s;

        /* renamed from: t */
        public View f99366t;

        /* renamed from: u */
        public GestureDetector f99367u;

        /* renamed from: v */
        public SearchResultInfo f99368v;

        /* renamed from: w */
        public String f99369w;

        /* renamed from: x */
        public String f99370x;

        /* renamed from: y */
        public ImageView f99371y;

        /* renamed from: z */
        public ImageView f99372z;

        /* renamed from: e */
        public String f99351e = C37784b.m155439e();

        /* renamed from: D */
        public boolean f99343D = false;

        /* renamed from: E */
        public boolean f99344E = true;

        /* renamed from: H */
        public int f99347H = 1;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.fanzhou.scholarship.ui.JournalDetailActivity$JournalDetailFragment$a */
        public class C25947a extends GestureDetectorOnGestureListenerC26105k {
            public C25947a(Context context) {
                super(context);
            }

            @Override // com.fanzhou.util.GestureDetectorOnGestureListenerC26105k
            /* renamed from: g */
            public void mo43977g() {
                JournalDetailFragment.this.requireActivity().finish();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.fanzhou.scholarship.ui.JournalDetailActivity$JournalDetailFragment$b */
        public class ViewOnClickListenerC25948b implements View.OnClickListener {
            public ViewOnClickListenerC25948b() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                JournalDetailFragment.this.getActivity().onBackPressed();
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.fanzhou.scholarship.ui.JournalDetailActivity$JournalDetailFragment$c */
        public class C25949c extends Thread {
            final /* synthetic */ String val$detailUrl;

            public C25949c(final String val$detailUrl) {
                this.val$detailUrl = val$detailUrl;
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                try {
                    C6335d.m22919d().mo22911w("wsg", "phone's detailUrl = " + this.val$detailUrl);
                    JournalDetailFragment.this.f99348I = this.val$detailUrl;
                    BookDetailUrlInfo bookDetailUrlInfoM133822v = C32910b.m133822v(this.val$detailUrl, JournalDetailFragment.this.f99368v, true, JournalDetailFragment.this.f99344E);
                    JournalDetailFragment.this.f99341B.obtainMessage(4, JournalDetailFragment.this.f99368v).sendToTarget();
                    if (!C6782k.m24737l(JournalDetailFragment.this.f99368v.getDetailUrl())) {
                        JournalDetailFragment.this.f99368v.setDetailUrl(JournalDetailFragment.this.f99368v.getDetailUrl());
                    }
                    JournalDetailFragment journalDetailFragment = JournalDetailFragment.this;
                    journalDetailFragment.f99368v = journalDetailFragment.f99368v;
                    JournalDetailFragment.this.f99341B.obtainMessage(3, bookDetailUrlInfoM133822v).sendToTarget();
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.fanzhou.scholarship.ui.JournalDetailActivity$JournalDetailFragment$d */
        public class DialogInterfaceOnClickListenerC25950d implements DialogInterface.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ EditText f99375a;

            public DialogInterfaceOnClickListenerC25950d(final EditText val$etEmail) {
                this.f99375a = val$etEmail;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                String strM106265b = JournalDetailFragment.this.f99349J.m106265b();
                String string = this.f99375a.getText().toString();
                if (!C26109o.m106681a(string)) {
                    C6518a.m23605j(JournalDetailFragment.this.getActivity(), C25727R.string.please_input_your_email_correctly).m23623s();
                } else if (TextUtils.isEmpty(strM106265b)) {
                    C6518a.m23606k(JournalDetailFragment.this.getActivity(), "请输入验证码").m23623s();
                } else {
                    JournalDetailFragment.this.m105981T9(string, strM106265b);
                }
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.fanzhou.scholarship.ui.JournalDetailActivity$JournalDetailFragment$e */
        public class C25951e extends Thread {
            final /* synthetic */ String val$email;
            final /* synthetic */ String val$verifyCode;

            public C25951e(final String val$email, final String val$verifyCode) {
                this.val$email = val$email;
                this.val$verifyCode = val$verifyCode;
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                try {
                    if (!C6782k.m24737l(this.val$email)) {
                        C25893a c25893aM106008U9 = JournalDetailFragment.this.m106008U9(this.val$email);
                        if (c25893aM106008U9 != null && c25893aM106008U9.m105746a() == 0) {
                            JournalDetailFragment.this.f99341B.obtainMessage(2, c25893aM106008U9.m105747b()).sendToTarget();
                            JournalDetailFragment.this.f99342C.dismiss();
                            return;
                        }
                        JournalDetailFragment journalDetailFragment = JournalDetailFragment.this;
                        journalDetailFragment.f99370x = C32910b.m133812l(journalDetailFragment.f99348I);
                        if (C6782k.m24737l(JournalDetailFragment.this.f99370x)) {
                            JournalDetailFragment.this.f99341B.obtainMessage(2, "获取文献传递地址失败").sendToTarget();
                            JournalDetailFragment.this.f99342C.dismiss();
                            return;
                        }
                    }
                    if (C6782k.m24737l(JournalDetailFragment.this.f99370x) || !JournalDetailFragment.this.f99370x.contains(JournalDetailActivity.f99337l)) {
                        JournalDetailFragment.this.f99341B.obtainMessage(2, "咨询提交失败！").sendToTarget();
                        return;
                    }
                    C25893a c25893aM133802b = C32910b.m133802b(C32308d.f124826p0 + (JournalDetailFragment.this.f99370x.substring(JournalDetailFragment.this.f99370x.indexOf(JournalDetailActivity.f99337l)) + "&mf.verifycode=" + this.val$verifyCode));
                    int iM105746a = c25893aM133802b.m105746a();
                    if (iM105746a != 0 && iM105746a != 1) {
                        JournalDetailFragment.this.f99341B.obtainMessage(2, c25893aM133802b.m105747b()).sendToTarget();
                        return;
                    }
                    JournalDetailFragment.this.f99341B.obtainMessage(1, c25893aM133802b.m105747b()).sendToTarget();
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.fanzhou.scholarship.ui.JournalDetailActivity$JournalDetailFragment$f */
        public class HandlerC25952f extends Handler {
            private static final int INFO_READY = 4;
            private static final int TRANSFER_ERROR = 2;
            private static final int TRANSFER_OK = 1;
            private static final int URL_READY = 3;
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public HandlerC25952f() {
            }

            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                NBSRunnableInstrumentation.preRunMethod(this);
                int i11 = msg.what;
                if (i11 != 1) {
                    if (i11 != 2) {
                        if (i11 != 3) {
                            if (i11 == 4) {
                                JournalDetailFragment.this.m106006P9((SearchResultInfo) msg.obj);
                            }
                        } else {
                            JournalDetailFragment.this.f99366t.setVisibility(8);
                            BookDetailUrlInfo bookDetailUrlInfo = (BookDetailUrlInfo) msg.obj;
                            if (bookDetailUrlInfo != null) {
                                JournalDetailFragment.this.f99369w = bookDetailUrlInfo.getReadurl();
                                JournalDetailFragment.this.f99370x = bookDetailUrlInfo.getFirsturl();
                            } else {
                                JournalDetailFragment journalDetailFragment = JournalDetailFragment.this;
                                journalDetailFragment.f99369w = journalDetailFragment.f99368v.getReaderUrl();
                                JournalDetailFragment journalDetailFragment2 = JournalDetailFragment.this;
                                journalDetailFragment2.f99370x = journalDetailFragment2.f99368v.getFirsturl();
                            }
                            JournalDetailFragment.this.m106002K9();
                        }
                    } else {
                        JournalDetailFragment.this.f99342C.dismiss();
                        JournalDetailFragment.this.m105979Q9((String) msg.obj);
                    }
                } else {
                    JournalDetailFragment.this.f99342C.dismiss();
                    JournalDetailFragment.this.m105979Q9((String) msg.obj);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.fanzhou.scholarship.ui.JournalDetailActivity$JournalDetailFragment$g */
        public class ViewOnClickListenerC25953g implements View.OnClickListener {
            public ViewOnClickListenerC25953g() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                if (v11.getId() == C25727R.id.llRead) {
                    JournalDetailFragment journalDetailFragment = JournalDetailFragment.this;
                    journalDetailFragment.m106001J9(journalDetailFragment.f99369w);
                } else if (v11.getId() == C25727R.id.llTransfer) {
                    JournalDetailFragment.this.m105980R9();
                } else if (v11.getId() == C25727R.id.rss_read_collect) {
                    if (JournalDetailFragment.this.f99343D) {
                        JournalDetailFragment.this.f99346G.m131661d(JournalDetailFragment.this.m105975G9());
                        JournalDetailFragment.this.m105978L9(false);
                    } else {
                        JournalDetailFragment.this.f99346G.m131658a(JournalDetailFragment.this.m105975G9());
                        JournalDetailFragment.this.m105978L9(true);
                    }
                }
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        /* renamed from: E9 */
        private String m105974E9() {
            return C41488a.m167905e(this.f99368v.getDetailUrl(), "d", "");
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: G9 */
        public RssFavoriteInfo m105975G9() {
            RssFavoriteInfo rssFavoriteInfo = new RssFavoriteInfo();
            rssFavoriteInfo.setNewsId(this.f99368v.getDxid());
            if (!this.f99343D) {
                StringBuffer stringBuffer = new StringBuffer();
                if (!C6782k.m24737l(this.f99368v.getYear())) {
                    stringBuffer.append(this.f99368v.getYear());
                }
                if (!C6782k.m24737l(this.f99368v.getQiHao())) {
                    stringBuffer.append(" - " + this.f99368v.getQiHao());
                }
                rssFavoriteInfo.setTitle(this.f99368v.getTitle());
                rssFavoriteInfo.setCover(this.f99368v.getCoverUrl());
                if (!C6782k.m24737l(this.f99368v.getIntroduce())) {
                    rssFavoriteInfo.setAbstracts(this.f99368v.getIntroduce());
                }
                rssFavoriteInfo.setAuthor(this.f99368v.getKname());
                rssFavoriteInfo.setDetailUrl(this.f99368v.getDetailUrl());
                rssFavoriteInfo.setPubData(stringBuffer.toString());
                rssFavoriteInfo.setResourceType(12);
                rssFavoriteInfo.setInsertTime((int) System.currentTimeMillis());
            }
            return rssFavoriteInfo;
        }

        /* renamed from: H9 */
        private String m105976H9(String url) {
            try {
                return C41488a.m167905e(url, JournalDetailActivity.f99336k, "");
            } catch (Exception e11) {
                e11.printStackTrace();
                return "";
            }
        }

        /* renamed from: I9 */
        private void m105977I9() {
            Map<String, String> mapM167906f;
            String strM167905e;
            this.f99352f = (GestureRelativeLayout) this.f99345F.findViewById(C25727R.id.grlContainer);
            this.f99345F.findViewById(C25727R.id.tv_left).setOnClickListener(new ViewOnClickListenerC25948b());
            this.f99353g = (TextView) this.f99345F.findViewById(C25727R.id.tvTitle);
            this.f99354h = (TextView) this.f99345F.findViewById(C25727R.id.tvName);
            this.f99355i = (TextView) this.f99345F.findViewById(C25727R.id.tvAuthor);
            this.f99356j = (TextView) this.f99345F.findViewById(C25727R.id.tvJourName);
            this.f99357k = (TextView) this.f99345F.findViewById(C25727R.id.tvPublishDate);
            this.f99358l = (TextView) this.f99345F.findViewById(C25727R.id.tvStageNum);
            this.f99359m = (TextView) this.f99345F.findViewById(C25727R.id.tvPageNum);
            this.f99360n = (TextView) this.f99345F.findViewById(C25727R.id.tvKeyword);
            this.f99361o = (TextView) this.f99345F.findViewById(C25727R.id.tvFrom);
            this.f99362p = (LinearLayout) this.f99345F.findViewById(C25727R.id.llRead);
            this.f99363q = (LinearLayout) this.f99345F.findViewById(C25727R.id.llTransfer);
            this.f99364r = (LinearLayout) this.f99345F.findViewById(C25727R.id.llIntroduce);
            this.f99365s = (TextView) this.f99345F.findViewById(C25727R.id.tvContentData);
            this.f99366t = this.f99345F.findViewById(C25727R.id.pbWait);
            View viewFindViewById = this.f99345F.findViewById(C25727R.id.bottom_bar);
            this.f99372z = (ImageView) viewFindViewById.findViewById(C25727R.id.rss_read_collect);
            this.f99371y = (ImageView) viewFindViewById.findViewById(C25727R.id.rss_read_share);
            this.f99340A = (ImageView) viewFindViewById.findViewById(C25727R.id.rss_read_text);
            if (!C32306b.f124755a) {
                this.f99372z.setVisibility(8);
                this.f99345F.findViewById(C25727R.id.bottom_bar).setVisibility(8);
            }
            this.f99372z.setEnabled(false);
            this.f99340A.setVisibility(8);
            this.f99371y.setVisibility(8);
            this.f99368v = (SearchResultInfo) getArguments().getParcelable("searchResultInfo");
            boolean z11 = getArguments().getBoolean("isFromFavorite", false);
            if (z11) {
                this.f99347H = 2;
            }
            if (getArguments().getInt(JournalDetailActivity.f99333h) == 3) {
                this.f99347H = 3;
                String string = getArguments().getString(JournalDetailActivity.f99335j);
                String string2 = getArguments().getString(JournalDetailActivity.f99334i);
                String str = this.f99344E ? String.format(C32308d.f124772D, string2, string) : String.format(C32308d.f124770C, string2, string);
                SearchResultInfo searchResultInfo = new SearchResultInfo();
                this.f99368v = searchResultInfo;
                searchResultInfo.setDxid(string2);
                m106004N9(string2);
                m106000F9(str);
                return;
            }
            if (z11) {
                m106006P9(this.f99368v);
            }
            if (C6782k.m24737l(this.f99368v.getDxid())) {
                String str2 = "";
                if (C6782k.m24737l(this.f99368v.getUrl())) {
                    mapM167906f = null;
                    strM167905e = null;
                } else {
                    mapM167906f = C41488a.m167906f(this.f99368v.getUrl());
                    strM167905e = C41488a.m167905e(this.f99368v.getUrl(), "dxNumber", "");
                }
                if (C6782k.m24737l(strM167905e)) {
                    if (!C6782k.m24737l(this.f99368v.getFirsturl())) {
                        mapM167906f = C41488a.m167906f(this.f99368v.getFirsturl());
                    } else if (!C6782k.m24737l(this.f99368v.getReaderUrl())) {
                        mapM167906f = C41488a.m167906f(this.f99368v.getReaderUrl());
                    }
                    if (mapM167906f != null && mapM167906f.containsKey(C41948a.c.f152355i)) {
                        str2 = mapM167906f.get(C41948a.c.f152355i);
                    }
                    strM167905e = str2;
                }
                if (!C6782k.m24737l(strM167905e)) {
                    m106004N9(strM167905e);
                    this.f99368v.setDxid(strM167905e);
                }
            } else {
                m106004N9(this.f99368v.getDxid());
            }
            if (C6782k.m24737l(this.f99368v.getDetailUrl())) {
                return;
            }
            m106000F9(this.f99368v.getDetailUrl());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: L9 */
        public void m105978L9(boolean favorite) {
            if (favorite) {
                this.f99343D = true;
                this.f99372z.setImageResource(C25727R.drawable.rss_collected);
                C6518a.m23606k(getActivity(), getActivity().getString(C25727R.string.message_add_to_favorite)).m23623s();
            } else {
                this.f99343D = false;
                this.f99372z.setImageResource(C25727R.drawable.rss_uncollected);
                C6518a.m23606k(getActivity(), getActivity().getString(C25727R.string.message_remove_from_favorite)).m23623s();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: Q9 */
        public void m105979Q9(String msg) {
            CustomerDialog customerDialog = new CustomerDialog(getActivity());
            customerDialog.m24858C(msg);
            customerDialog.m24867L(C25727R.string.ok_button, null);
            customerDialog.show();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: R9 */
        public void m105980R9() {
            CustomerDialog customerDialog = new CustomerDialog(getActivity());
            View viewInflate = LayoutInflater.from(getActivity()).inflate(C25727R.layout.document_transfer, (ViewGroup) null);
            ((TextView) viewInflate.findViewById(C25727R.id.tvTitle)).setText(C25727R.string.transfer_message);
            EditText editText = (EditText) viewInflate.findViewById(C25727R.id.etEmail);
            EditText editText2 = (EditText) viewInflate.findViewById(C25727R.id.etVerifyCode);
            C26023n c26023n = new C26023n();
            this.f99349J = c26023n;
            c26023n.m106269f(viewInflate);
            String strM105976H9 = m105976H9(this.f99370x);
            if (!TextUtils.isEmpty(strM105976H9)) {
                editText.setText(strM105976H9);
            } else if (TextUtils.isEmpty(this.f99346G.m131664g())) {
                editText.setEnabled(true);
            } else {
                editText.setText(this.f99346G.m131664g());
                editText.setEnabled(false);
            }
            customerDialog.m24870i(viewInflate);
            customerDialog.m24867L(C25727R.string.submit, new DialogInterfaceOnClickListenerC25950d(editText)).m24862G(C25727R.string.cancel, null);
            customerDialog.show();
            this.f99349J.m106266c();
            if (editText.length() == 0) {
                editText.requestFocus();
            } else {
                editText2.requestFocus();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: T9 */
        public void m105981T9(final String email, final String verifyCode) {
            this.f99342C.setMessage("正在进行文献传递…");
            this.f99342C.show();
            C6778g.m24682d().m24683a(this.f99342C);
            new C25951e(email, verifyCode).start();
        }

        /* renamed from: F9 */
        public final void m106000F9(final String detailUrl) {
            new C25949c(detailUrl).start();
        }

        /* renamed from: J9 */
        public final void m106001J9(String url) {
            if (url.startsWith(C32308d.f124808g0)) {
                m106007S9(url.substring(url.indexOf("readurl=") + 8));
                return;
            }
            if (url.contains(C32308d.f124816k0)) {
                String strM167905e = C41488a.m167905e(url, C41948a.c.f152355i, "");
                Intent intent = new Intent(getActivity(), (Class<?>) LoadingJournalActivity.class);
                intent.putExtra(C41948a.c.f152355i, strM167905e);
                startActivityForResult(intent, 2);
                return;
            }
            if (url.contains("eng.m.5read.com/")) {
                m106007S9(url);
                return;
            }
            Intent intent2 = new Intent(getActivity(), (Class<?>) TitledWebViewer.class);
            intent2.putExtra("url", url);
            intent2.putExtra("title", this.f99368v.getTitle());
            startActivity(intent2);
        }

        /* renamed from: K9 */
        public final void m106002K9() {
            if (!C6782k.m24737l(this.f99369w)) {
                this.f99362p.setVisibility(0);
            }
            if (!C6782k.m24737l(this.f99370x) || this.f99368v.isHasFirst()) {
                this.f99363q.setVisibility(0);
            }
        }

        /* renamed from: M9 */
        public void m106003M9(InterfaceC6834g shelfDao, String uniqueId) {
            this.f99350d = shelfDao;
            this.f99351e = uniqueId;
        }

        /* renamed from: N9 */
        public final void m106004N9(String id2) {
            if (this.f99346G.m131670n(id2)) {
                this.f99343D = true;
                this.f99372z.setImageResource(C25727R.drawable.rss_collected);
            } else {
                this.f99343D = false;
                this.f99372z.setImageResource(C25727R.drawable.rss_uncollected);
            }
            this.f99372z.setEnabled(true);
        }

        /* renamed from: S9 */
        public void m106007S9(String readUrl) {
            Intent intent = new Intent(getActivity(), (Class<?>) ReadOnlinePdf.class);
            intent.putExtra("url", readUrl);
            intent.putExtra(ReadOnlinePdf.f99459e, true);
            startActivityForResult(intent, 1);
        }

        /* renamed from: U9 */
        public C25893a m106008U9(String email) {
            C25893a c25893a = new C25893a();
            try {
                JSONObject jSONObject = new JSONObject(C35095f.m139230l(String.format(C32308d.f124771C0, URLEncoder.encode(email, "UTF-8"))).m139277n().m139179k());
                c25893a.m105748c(jSONObject.optInt("result"));
                c25893a.m105749d(jSONObject.optString("errorMsg"));
                return c25893a;
            } catch (Exception e11) {
                e11.printStackTrace();
                c25893a.m105749d(C41628a.m168537a(e11));
                return c25893a;
            }
        }

        /* renamed from: O9 */
        public final void m106005O9(String text, TextView view, String itemString) {
            if (!C6782k.m24737l(text)) {
                view.setText(itemString + text);
                view.setVisibility(0);
                return;
            }
            view.setVisibility(8);
        }

        /* renamed from: P9 */
        public final void m106006P9(SearchResultInfo searchResultInfo) {
            m106005O9(searchResultInfo.getKname(), this.f99353g, "");
            m106005O9(searchResultInfo.getTitle(), this.f99354h, "");
            m106005O9(searchResultInfo.getAuthor(), this.f99355i, "作者：");
            m106005O9(searchResultInfo.getKname(), this.f99356j, "刊名：");
            m106005O9(searchResultInfo.getYear(), this.f99357k, "出版日期：");
            m106005O9(searchResultInfo.getQiHao(), this.f99358l, "期号：");
            m106005O9(searchResultInfo.getPages(), this.f99359m, "页码：");
            m106005O9(searchResultInfo.getKeyword(), this.f99360n, "关键词：");
            m106005O9(searchResultInfo.getFrom(), this.f99361o, "来源：");
            if (!C6782k.m24737l(searchResultInfo.getIntroduce())) {
                this.f99365s.setText(searchResultInfo.getIntroduce());
                this.f99364r.setVisibility(0);
            }
        }

        @Override // androidx.fragment.app.Fragment
        public void onActivityCreated(Bundle savedInstanceState) {
            super.onActivityCreated(savedInstanceState);
            this.f99346G = C32307c.m131657h();
            Bundle arguments = getArguments();
            if (arguments != null) {
                this.f99344E = arguments.getBoolean(JournalDetailActivity.f99328c, true);
            }
            m105977I9();
            this.f99341B = new HandlerC25952f();
            GestureDetector gestureDetector = new GestureDetector(getActivity(), new C25947a(getActivity()));
            this.f99367u = gestureDetector;
            this.f99352f.setGestureDetector(gestureDetector);
            this.f99362p.setOnClickListener(new ViewOnClickListenerC25953g());
            this.f99363q.setOnClickListener(new ViewOnClickListenerC25953g());
            this.f99371y.setOnClickListener(new ViewOnClickListenerC25953g());
            this.f99372z.setOnClickListener(new ViewOnClickListenerC25953g());
            ProgressDialog progressDialog = new ProgressDialog(getActivity());
            this.f99342C = progressDialog;
            progressDialog.setCancelable(true);
        }

        @Override // androidx.fragment.app.Fragment
        public void onActivityResult(int requestCode, int resultCode, Intent data) {
            super.onActivityResult(requestCode, resultCode, data);
            if (requestCode == 1) {
                if (resultCode == -1 && data != null) {
                    HashMap map = new HashMap();
                    map.put("d", m105974E9());
                    map.put("dxNumber", this.f99368v.getDxid());
                    C26112r.m106764j0(getActivity(), C41488a.m167902b(map));
                    return;
                }
                return;
            }
            if (requestCode == 2 && resultCode == -1 && data != null) {
                HashMap map2 = new HashMap();
                map2.put("d", m105974E9());
                map2.put("dxNumber", this.f99368v.getDxid());
                C26112r.m106764j0(getActivity(), C41488a.m167902b(map2));
            }
        }

        @Override // androidx.fragment.app.Fragment
        public void onAttach(Activity activity) {
            super.onAttach(activity);
            this.f99350d = new C6619i(requireContext());
        }

        @Override // androidx.fragment.app.Fragment
        public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
            NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
            View viewInflate = inflater.inflate(C25727R.layout.jouranl_detail, (ViewGroup) null);
            this.f99345F = viewInflate;
            NBSFragmentSession.fragmentOnCreateViewEnd(this);
            return viewInflate;
        }

        @Override // androidx.fragment.app.Fragment
        @NBSInstrumented
        public void onHiddenChanged(boolean z11) {
            super.onHiddenChanged(z11);
            FragmentTrackHelper.trackOnHiddenChanged(this, z11);
        }

        @Override // androidx.fragment.app.Fragment
        @NBSInstrumented
        public void onPause() {
            super.onPause();
            FragmentTrackHelper.trackFragmentPause(this);
        }

        @Override // androidx.fragment.app.Fragment
        public void onResume() {
            NBSFragmentSession.fragmentResumeBegin(this);
            super.onResume();
            NBSFragmentSession.fragmentResumeEnd(this);
        }

        @Override // androidx.fragment.app.Fragment
        public void onStart() {
            NBSFragmentSession.fragmentStartBegin(this);
            super.onStart();
            NBSFragmentSession.fragmentStartEnd(this);
        }

        @Override // androidx.fragment.app.Fragment
        @NBSInstrumented
        public void onViewCreated(View view, Bundle bundle) {
            super.onViewCreated(view, bundle);
            FragmentTrackHelper.onFragmentViewCreated(this, view, bundle);
        }

        @Override // androidx.fragment.app.Fragment
        @NBSInstrumented
        public void setUserVisibleHint(boolean z11) {
            super.setUserVisibleHint(z11);
            FragmentTrackHelper.trackFragmentSetUserVisibleHint(this, z11);
        }
    }

    @Override // android.app.Activity
    public void finish() {
        setResult(-1);
        super.finish();
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        JniLib.m107279cV(JournalDetailActivity.class, this, savedInstanceState, Integer.valueOf(InterfaceC32369r.f125177W0));
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        C26112r.m106754e0(this);
    }

    @Override // android.app.Activity
    public void onRestart() {
        NBSAppInstrumentation.activityRestartBeginIns(this);
        super.onRestart();
        NBSAppInstrumentation.activityRestartEndIns();
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }
}
