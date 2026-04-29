package com.fanzhou.scholarship.p293ui;

import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.GestureDetector;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.inputmethod.InputMethodManager;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.TextView;
import bw.C3030c;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.DefaultActivity;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.core.util.C6782k;
import com.chaoxing.core.widget.CustomerDialog;
import com.fanzhou.C25727R;
import com.fanzhou.document.SearchResultInfo;
import com.fanzhou.image.loader.C25836a;
import com.fanzhou.image.loader.LoadingException;
import com.fanzhou.scholarship.document.C25893a;
import com.fanzhou.scholarship.widget.C26049f;
import com.fanzhou.scholarship.widget.C26050g;
import com.fanzhou.scholarship.widget.MySpinner;
import com.fanzhou.util.AnimationAnimationListenerC26094a;
import com.fanzhou.util.C26112r;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.fanzhou.util.GestureDetectorOnGestureListenerC26105k;
import com.fanzhou.widget.GestureRelativeLayout;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import cw.C32306b;
import cw.C32307c;
import cw.C32308d;
import ie.C33960f;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import p1135yv.InterfaceC41779f;
import p556ew.C32910b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class SearchResultsActivity extends DefaultActivity implements View.OnClickListener, AdapterView.OnItemClickListener, AbsListView.OnScrollListener, View.OnTouchListener, TextView.OnEditorActionListener, MySpinner.InterfaceC26038c {

    /* renamed from: r1 */
    public static final int f99619r1 = 2;

    /* renamed from: s1 */
    public static final int f99620s1 = 3;

    /* renamed from: A */
    public TextView f99621A;

    /* renamed from: B */
    public ListView f99622B;

    /* renamed from: C */
    public View f99623C;

    /* renamed from: D */
    public TextView f99625D;

    /* renamed from: E */
    public ImageView f99626E;

    /* renamed from: F */
    public ArrayList<Map<String, Object>> f99627F;

    /* renamed from: G */
    public String f99628G;

    /* renamed from: H */
    public HandlerC26001g f99629H;

    /* renamed from: I */
    public C26000f f99630I;

    /* renamed from: J */
    public C26022m f99631J;

    /* renamed from: L */
    public boolean f99633L;

    /* renamed from: N */
    public ProgressDialog f99635N;

    /* renamed from: Q */
    public GestureDetector f99639Q;

    /* renamed from: R */
    public PopupWindow f99640R;

    /* renamed from: S */
    public InputMethodManager f99641S;

    /* renamed from: T */
    public String f99642T;

    /* renamed from: U */
    public String f99643U;

    /* renamed from: V */
    public View f99644V;

    /* renamed from: W */
    public View f99646W;

    /* renamed from: X */
    public View f99648X;

    /* renamed from: Y */
    public MySpinner f99650Y;

    /* renamed from: Z */
    public MySpinner f99652Z;

    /* renamed from: a0 */
    public MySpinner f99655a0;

    /* renamed from: b0 */
    public C26049f f99658b0;

    /* renamed from: c0 */
    public ImageView f99661c0;

    /* renamed from: n1 */
    public int f99684n1;

    /* renamed from: o */
    public GestureRelativeLayout f99685o;

    /* renamed from: o1 */
    public int f99686o1;

    /* renamed from: p */
    public View f99687p;

    /* renamed from: p1 */
    public String f99688p1;

    /* renamed from: q */
    public View f99689q;

    /* renamed from: r */
    public View f99691r;

    /* renamed from: s */
    public View f99692s;

    /* renamed from: t */
    public LinearLayout f99693t;

    /* renamed from: u */
    public RelativeLayout f99694u;

    /* renamed from: v */
    public TextView f99695v;

    /* renamed from: w */
    public EditText f99696w;

    /* renamed from: x */
    public LinearLayout f99697x;

    /* renamed from: y */
    public RelativeLayout f99698y;

    /* renamed from: z */
    public Button f99699z;

    /* renamed from: a */
    public int f99654a = 1;

    /* renamed from: b */
    public int f99657b = 0;

    /* renamed from: c */
    public int f99660c = 1;

    /* renamed from: d */
    public int f99663d = 2;

    /* renamed from: e */
    public int f99665e = 3;

    /* renamed from: f */
    public int f99667f = 5;

    /* renamed from: g */
    public int f99669g = 6;

    /* renamed from: h */
    public int f99671h = 7;

    /* renamed from: i */
    public int f99673i = 0;

    /* renamed from: j */
    public int f99675j = 1;

    /* renamed from: k */
    public int f99677k = 2;

    /* renamed from: l */
    public int f99679l = 3;

    /* renamed from: m */
    public int f99681m = 4;

    /* renamed from: n */
    public int f99683n = 0;

    /* renamed from: K */
    public int f99632K = 0;

    /* renamed from: M */
    public int f99634M = 1;

    /* renamed from: O */
    public boolean f99636O = true;

    /* renamed from: P */
    public boolean f99637P = false;

    /* renamed from: C0 */
    public int f99624C0 = 0;

    /* renamed from: P0 */
    public int f99638P0 = 0;

    /* renamed from: V0 */
    public int f99645V0 = 0;

    /* renamed from: W0 */
    public final int f99647W0 = 0;

    /* renamed from: X0 */
    public final int f99649X0 = 1;

    /* renamed from: Y0 */
    public final int f99651Y0 = 0;

    /* renamed from: Z0 */
    public final int f99653Z0 = 1;

    /* renamed from: a1 */
    public final int f99656a1 = 0;

    /* renamed from: b1 */
    public final int f99659b1 = 1;

    /* renamed from: c1 */
    public final int f99662c1 = 2;

    /* renamed from: d1 */
    public final int f99664d1 = 3;

    /* renamed from: e1 */
    public final int f99666e1 = 3;

    /* renamed from: f1 */
    public final int f99668f1 = 1;

    /* renamed from: g1 */
    public final int f99670g1 = 2;

    /* renamed from: h1 */
    public final int f99672h1 = 3;

    /* renamed from: i1 */
    public final int f99674i1 = 4;

    /* renamed from: j1 */
    public final int f99676j1 = 5;

    /* renamed from: k1 */
    public final int f99678k1 = 4;

    /* renamed from: l1 */
    public final Map<Integer, BaseAdapter> f99680l1 = new HashMap();

    /* renamed from: m1 */
    public final String f99682m1 = SearchResultsActivity.class.getSimpleName();

    /* renamed from: q1 */
    public C25836a f99690q1 = C25836a.m105597h();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.scholarship.ui.SearchResultsActivity$a */
    public class C25995a extends GestureDetectorOnGestureListenerC26105k {
        public C25995a(Context context) {
            super(context);
        }

        @Override // com.fanzhou.util.GestureDetectorOnGestureListenerC26105k
        /* renamed from: g */
        public void mo43977g() {
            SearchResultsActivity.this.finish();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.scholarship.ui.SearchResultsActivity$b */
    public class C25996b implements InterfaceC41779f {

        /* renamed from: a */
        public final /* synthetic */ String f99701a;

        public C25996b(final String val$path) {
            this.f99701a = val$path;
        }

        @Override // p1135yv.InterfaceC41779f
        public void onComplete(String imageUri, View view, Bitmap loadedImage) throws Throwable {
            if (loadedImage != null) {
                C26119y.m106937n0(loadedImage, this.f99701a, 100);
                SearchResultsActivity.this.f99631J.notifyDataSetChanged();
            }
        }

        @Override // p1135yv.InterfaceC41779f
        public void onCancelled(String imageUri, View view) {
        }

        @Override // p1135yv.InterfaceC41779f
        public void onStarted(String imageUri, View view) {
        }

        @Override // p1135yv.InterfaceC41779f
        public void onFailed(String imageUri, View view, LoadingException loadingException) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.scholarship.ui.SearchResultsActivity$c */
    public class C25997c implements PopupWindow.OnDismissListener {
        public C25997c() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            C6335d.m22919d().mo22909i(SearchResultsActivity.this.f99682m1, " on dismiss");
            SearchResultsActivity.this.m106173A5(false);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.scholarship.ui.SearchResultsActivity$d */
    public class C25998d extends AnimationAnimationListenerC26094a {
        public C25998d() {
        }

        @Override // com.fanzhou.util.AnimationAnimationListenerC26094a, android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            SearchResultsActivity.this.f99661c0.setVisibility(0);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.scholarship.ui.SearchResultsActivity$e */
    public class C25999e extends AnimationAnimationListenerC26094a {
        public C25999e() {
        }

        @Override // com.fanzhou.util.AnimationAnimationListenerC26094a, android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            SearchResultsActivity.this.f99661c0.setVisibility(8);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.scholarship.ui.SearchResultsActivity$f */
    public class C26000f extends Thread {
        private boolean finished = false;
        private boolean more;

        public C26000f(boolean more) {
            this.more = more;
        }

        public boolean isFinished() {
            return this.finished;
        }

        public void setFinished(boolean finished) {
            this.finished = finished;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            if (!isFinished()) {
                new ArrayList();
                ArrayList<Map<String, Object>> arrayListMo105914e5 = SearchResultsActivity.this.mo105914e5();
                if (isFinished()) {
                    return;
                }
                if (this.more) {
                    SearchResultsActivity.this.f99629H.obtainMessage(4, arrayListMo105914e5).sendToTarget();
                    C6335d.m22919d().mo22905d("SearchResult", "期刊搜索 DATA_MORE_OK>>>>>>> " + getName());
                    return;
                }
                SearchResultsActivity.this.f99629H.obtainMessage(0, arrayListMo105914e5).sendToTarget();
                C6335d.m22919d().mo22905d("SearchResult", "期刊搜索 DATA_READY>>>>>>> " + getName());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.fanzhou.scholarship.ui.SearchResultsActivity$g */
    public class HandlerC26001g extends Handler {
        private static final int COVER_READY = 1;
        private static final int DATA_MORE = 3;
        private static final int DATA_MORE_OK = 4;
        private static final int DATA_READY = 0;
        public static final int NO_RESOURCE_ERROR = 8;
        public static final int TRANSMIT_ERROR = 6;
        public static final int TRANSMIT_ERRORS = 7;
        public static final int TRANSMIT_OK = 5;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public HandlerC26001g() {
        }

        private void addContentList(ArrayList<Map<String, Object>> tempList) {
            if (tempList != null) {
                SearchResultsActivity.this.f99627F.addAll(tempList);
                tempList.clear();
            }
        }

        private boolean hasMoreData() {
            SearchResultsActivity searchResultsActivity = SearchResultsActivity.this;
            return searchResultsActivity.f99632K > searchResultsActivity.f99627F.size();
        }

        private void setIsLoadingMore() {
            if (hasMoreData()) {
                SearchResultsActivity.this.f99637P = false;
            } else {
                SearchResultsActivity.this.f99637P = true;
            }
            SearchResultsActivity searchResultsActivity = SearchResultsActivity.this;
            if (searchResultsActivity.f99632K == 0) {
                searchResultsActivity.f99637P = false;
            }
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            int i11 = msg.what;
            if (i11 != 0) {
                if (i11 != 1) {
                    if (i11 != 3) {
                        if (i11 != 4) {
                            if (i11 != 5) {
                                if (i11 != 7) {
                                    if (i11 == 8) {
                                        C6518a.m23606k(SearchResultsActivity.this, "抱歉，没有找到相关资源").m23623s();
                                    }
                                } else {
                                    ProgressDialog progressDialog = SearchResultsActivity.this.f99635N;
                                    if (progressDialog != null && progressDialog.isShowing()) {
                                        SearchResultsActivity.this.f99635N.dismiss();
                                    }
                                    SearchResultsActivity.this.m106172z5((String) msg.obj);
                                }
                            } else {
                                ProgressDialog progressDialog2 = SearchResultsActivity.this.f99635N;
                                if (progressDialog2 != null && progressDialog2.isShowing()) {
                                    SearchResultsActivity.this.f99635N.dismiss();
                                }
                                SearchResultsActivity.this.m106172z5((String) msg.obj);
                            }
                        } else {
                            C6335d.m22919d().mo22905d("SearchResult", "期刊搜索 DATA_MORE_OK>>>>>>> ");
                            SearchResultsActivity searchResultsActivity = SearchResultsActivity.this;
                            if (searchResultsActivity.f99633L) {
                                searchResultsActivity.m106178c5((ArrayList) msg.obj);
                            }
                            addContentList((ArrayList) msg.obj);
                            SearchResultsActivity.this.f99698y.setVisibility(8);
                            SearchResultsActivity searchResultsActivity2 = SearchResultsActivity.this;
                            if (searchResultsActivity2.f99632K <= searchResultsActivity2.f99627F.size()) {
                                SearchResultsActivity.this.f99687p.setVisibility(8);
                            }
                            SearchResultsActivity searchResultsActivity3 = SearchResultsActivity.this;
                            if (searchResultsActivity3.f99632K == 0) {
                                searchResultsActivity3.f99623C.setVisibility(8);
                                if (!C33960f.m137136l(SearchResultsActivity.this)) {
                                    SearchResultsActivity searchResultsActivity4 = SearchResultsActivity.this;
                                    searchResultsActivity4.f99634M--;
                                    C6518a.m23605j(searchResultsActivity4, C25727R.string.message_no_network).m23623s();
                                }
                            }
                            SearchResultsActivity.this.f99631J.notifyDataSetChanged();
                            setIsLoadingMore();
                        }
                    } else if (hasMoreData()) {
                        SearchResultsActivity searchResultsActivity5 = SearchResultsActivity.this;
                        searchResultsActivity5.f99634M++;
                        searchResultsActivity5.m106176a5(true);
                        C6335d.m22919d().mo22905d("SearchResult", "期刊搜索 DATA_MORE>>>>>>> " + hasMoreData());
                    }
                } else {
                    SearchResultsActivity.this.f99631J.notifyDataSetChanged();
                }
            } else {
                SearchResultsActivity.this.f99623C.setVisibility(8);
                SearchResultsActivity searchResultsActivity6 = SearchResultsActivity.this;
                if (searchResultsActivity6.f99633L) {
                    searchResultsActivity6.m106178c5((ArrayList) msg.obj);
                }
                addContentList((ArrayList) msg.obj);
                SearchResultsActivity searchResultsActivity7 = SearchResultsActivity.this;
                searchResultsActivity7.f99695v.setText(String.format(searchResultsActivity7.getResources().getString(C25727R.string.search_result_count), Integer.valueOf(SearchResultsActivity.this.f99632K)));
                SearchResultsActivity.this.f99694u.setVisibility(0);
                SearchResultsActivity.this.f99622B.setHeaderDividersEnabled(true);
                SearchResultsActivity.this.f99631J.notifyDataSetChanged();
                SearchResultsActivity searchResultsActivity8 = SearchResultsActivity.this;
                if (searchResultsActivity8.f99632K == 0) {
                    C6518a.m23605j(searchResultsActivity8, C25727R.string.no_search_result_try_other_keyword).m23623s();
                }
                setIsLoadingMore();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: C5 */
    public final void m106174C5(View v11) {
        m106173A5(true);
        if (this.f99640R == null) {
            PopupWindow popupWindow = new PopupWindow(this.f99692s, -2, -2, true);
            this.f99640R = popupWindow;
            popupWindow.setBackgroundDrawable(new ColorDrawable());
            this.f99640R.setOutsideTouchable(true);
            this.f99640R.setAnimationStyle(C25727R.style.popupwindow_anmation);
            mo106137x5();
            this.f99640R.setOnDismissListener(new C25997c());
        }
        this.f99640R.showAsDropDown(v11, 0, 10);
        C6778g.m24682d().m24684b(this.f99640R);
        C6335d.m22919d().mo22909i(this.f99682m1, " show as drop down");
    }

    /* renamed from: b5 */
    public void m106177b5() {
        this.f99634M = 1;
        this.f99637P = false;
        if (this.f99622B.getFooterViewsCount() > 0) {
            this.f99687p.setVisibility(8);
            this.f99622B.setFooterDividersEnabled(false);
        }
        m106176a5(false);
        this.f99640R.dismiss();
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public boolean onEditorAction(TextView v11, int actionId, KeyEvent event) {
        if (actionId == 3 || actionId == 6 || actionId == 5 || (event != null && event.getAction() == 1 && event.getKeyCode() == 66)) {
            m106182n5();
        }
        return true;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {
        if (totalItemCount <= 3 || totalItemCount != firstVisibleItem + visibleItemCount || this.f99637P) {
            return;
        }
        if (!C33960f.m137136l(this)) {
            C6518a.m23605j(this, C25727R.string.message_no_network).m23623s();
            return;
        }
        this.f99637P = true;
        this.f99687p.setVisibility(0);
        this.f99698y.setVisibility(0);
        this.f99622B.setFooterDividersEnabled(true);
        this.f99629H.obtainMessage(3).sendToTarget();
    }

    /* renamed from: v5 */
    private void m106171v5() {
        GestureDetector gestureDetector = new GestureDetector(this, new C25995a(this));
        this.f99639Q = gestureDetector;
        this.f99685o.setGestureDetector(gestureDetector);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: z5 */
    public void m106172z5(String msg) {
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.m24858C(msg);
        customerDialog.m24867L(C25727R.string.ok_button, null);
        customerDialog.show();
    }

    /* renamed from: A5 */
    public final void m106173A5(boolean show) {
        if (show) {
            AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
            alphaAnimation.setDuration(200L);
            alphaAnimation.setAnimationListener(new C25998d());
            this.f99661c0.startAnimation(alphaAnimation);
            return;
        }
        AlphaAnimation alphaAnimation2 = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation2.setDuration(200L);
        alphaAnimation2.setAnimationListener(new C25999e());
        this.f99661c0.startAnimation(alphaAnimation2);
    }

    /* renamed from: a5 */
    public void m106176a5(boolean more) {
        C26000f c26000f = this.f99630I;
        if (c26000f != null) {
            c26000f.setFinished(true);
        }
        this.f99630I = new C26000f(more);
        if (!more) {
            this.f99623C.setVisibility(0);
            this.f99627F.clear();
            this.f99631J.notifyDataSetChanged();
        }
        this.f99630I.start();
    }

    /* renamed from: c5 */
    public final void m106178c5(ArrayList<Map<String, Object>> list) {
        if (list == null) {
            return;
        }
        Iterator<Map<String, Object>> it = list.iterator();
        while (it.hasNext()) {
            SearchResultInfo searchResultInfo = (SearchResultInfo) it.next().get("resultInfo");
            String strM4701j = C3030c.m4701j(searchResultInfo.getDxid());
            if (!C26117w.m106865q(strM4701j)) {
                File file = new File(strM4701j);
                if (!file.exists() || this.f99690q1.m105608m(Uri.fromFile(file).toString()) == null) {
                }
            }
            this.f99690q1.m105607l(searchResultInfo.getCoverUrl(), new C25996b(strM4701j));
        }
    }

    /* renamed from: e5 */
    public ArrayList<Map<String, Object>> mo105914e5() {
        return new ArrayList<>();
    }

    /* renamed from: f5 */
    public int m106179f5() {
        return this.f99686o1 - 2;
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity
    public void hideKeyboard() {
        if (this.f99641S == null) {
            this.f99641S = (InputMethodManager) getSystemService("input_method");
        }
        this.f99641S.hideSoftInputFromWindow(this.f99696w.getWindowToken(), 0);
    }

    public void initView() {
        this.f99685o = (GestureRelativeLayout) findViewById(C25727R.id.grlContainer);
        this.f99622B = (ListView) findViewById(C25727R.id.lvContent);
        this.f99623C = findViewById(C25727R.id.pbWait);
        this.f99661c0 = (ImageView) findViewById(C25727R.id.ivTransBlack);
        View viewInflate = LayoutInflater.from(this).inflate(C25727R.layout.listview_footer_more, (ViewGroup) null);
        this.f99687p = viewInflate;
        this.f99698y = (RelativeLayout) viewInflate.findViewById(C25727R.id.rlWaitMore);
        this.f99699z = (Button) this.f99687p.findViewById(C25727R.id.btnMore);
        this.f99622B.addFooterView(this.f99687p);
        this.f99699z.setVisibility(8);
        this.f99698y.setVisibility(8);
        this.f99622B.setFooterDividersEnabled(false);
        View viewInflate2 = LayoutInflater.from(this).inflate(C25727R.layout.search_results_top_header_view, (ViewGroup) this.f99622B, false);
        this.f99689q = viewInflate2;
        this.f99621A = (TextView) viewInflate2.findViewById(C25727R.id.tvTitle);
        this.f99626E = (ImageView) this.f99689q.findViewById(C25727R.id.ivSearch);
        this.f99625D = (TextView) this.f99689q.findViewById(C25727R.id.tvFilter);
        this.f99622B.addHeaderView(this.f99689q);
        if (!C32306b.f124760f) {
            this.f99625D.setVisibility(8);
        }
        View viewInflate3 = LayoutInflater.from(this).inflate(C25727R.layout.search_results_hitcount_header_view, (ViewGroup) this.f99622B, false);
        this.f99691r = viewInflate3;
        this.f99694u = (RelativeLayout) viewInflate3.findViewById(C25727R.id.rlCount);
        this.f99695v = (TextView) this.f99691r.findViewById(C25727R.id.tvCount);
        this.f99694u.setVisibility(8);
        this.f99622B.addHeaderView(this.f99691r);
        this.f99622B.setHeaderDividersEnabled(false);
        m106170h5();
        findViewById(C25727R.id.ivBack).setOnClickListener(this);
    }

    /* renamed from: l5 */
    public void m106181l5() {
        this.f99683n = this.f99677k;
        m106177b5();
    }

    /* renamed from: n5 */
    public final void m106182n5() {
        String string = this.f99696w.getText().toString();
        if (string == null || string.equals("")) {
            C6518a.m23606k(this, "请输入搜索内容").m23623s();
            return;
        }
        try {
            this.f99642T = URLEncoder.encode(string, "GBK");
        } catch (UnsupportedEncodingException e11) {
            e11.printStackTrace();
        }
        m106181l5();
    }

    /* renamed from: q5 */
    public void m106184q5() {
        this.f99683n = this.f99673i;
        this.f99696w.setText("");
        m106177b5();
    }

    /* renamed from: s5 */
    public void m106185s5() {
        this.f99683n = this.f99675j;
        this.f99696w.setText("");
        m106177b5();
    }

    /* renamed from: t5 */
    public String m106186t5(String keyword) {
        try {
            return URLEncoder.encode("#,all" + keyword, "GBK");
        } catch (UnsupportedEncodingException e11) {
            e11.printStackTrace();
            return "";
        }
    }

    /* renamed from: w5 */
    public void m106187w5(MySpinner spinner, int res) {
        BaseAdapter baseAdapterM106180g5 = this.f99680l1.get(Integer.valueOf(res));
        if (baseAdapterM106180g5 == null) {
            baseAdapterM106180g5 = m106180g5(res);
        }
        spinner.setAdapter(baseAdapterM106180g5);
    }

    /* renamed from: h5 */
    private void m106170h5() {
        View viewInflate = LayoutInflater.from(this).inflate(C25727R.layout.search_filter_view, (ViewGroup) null);
        this.f99692s = viewInflate;
        this.f99693t = (LinearLayout) viewInflate.findViewById(C25727R.id.llFilterView);
        this.f99696w = (EditText) this.f99692s.findViewById(C25727R.id.etSecondSearch);
        View viewFindViewById = this.f99692s.findViewById(C25727R.id.loAllField);
        this.f99644V = viewFindViewById;
        this.f99650Y = (MySpinner) viewFindViewById.findViewById(C25727R.id.spinner);
        View viewFindViewById2 = this.f99692s.findViewById(C25727R.id.vSort);
        this.f99646W = viewFindViewById2;
        this.f99652Z = (MySpinner) viewFindViewById2.findViewById(C25727R.id.spinner);
        View viewFindViewById3 = this.f99692s.findViewById(C25727R.id.vLanguage);
        this.f99648X = viewFindViewById3;
        this.f99655a0 = (MySpinner) viewFindViewById3.findViewById(C25727R.id.spinner);
        this.f99650Y.setParentView(getWindow().getDecorView());
        this.f99652Z.setParentView(getWindow().getDecorView());
        this.f99655a0.setParentView(getWindow().getDecorView());
        this.f99650Y.setPopGravity(80);
        this.f99652Z.setPopGravity(80);
        this.f99655a0.setPopGravity(80);
        this.f99650Y.setOnShowPopupWindowListener(this);
        this.f99652Z.setOnShowPopupWindowListener(this);
        this.f99655a0.setOnShowPopupWindowListener(this);
        this.f99697x = (LinearLayout) this.f99692s.findViewById(C25727R.id.llSecondSearch);
    }

    /* renamed from: E5 */
    public void m106175E5(String transferUrl, String email, String url, String verifyCode) {
        boolean z11 = false;
        if (C6782k.m24737l(transferUrl)) {
            if (C6782k.m24737l(C32307c.m131657h().m131664g())) {
                C25893a c25893aM131659b = C32307c.m131657h().m131659b(email);
                if (c25893aM131659b.m105746a() == 0) {
                    this.f99629H.obtainMessage(7, c25893aM131659b.m105747b()).sendToTarget();
                    return;
                }
            }
            transferUrl = C32910b.m133813m(url, true);
            if (C6782k.m24737l(transferUrl)) {
                this.f99629H.obtainMessage(8).sendToTarget();
                return;
            }
            z11 = true;
        }
        if (!transferUrl.contains(C32308d.f124826p0)) {
            transferUrl = C32308d.f124826p0 + (transferUrl.substring(transferUrl.indexOf("&") + 1) + "&mf.verifycode=" + verifyCode);
        }
        C25893a c25893aM133802b = C32910b.m133802b(transferUrl);
        int iM105746a = c25893aM133802b.m105746a();
        if (iM105746a != 0 && iM105746a != 1) {
            this.f99629H.obtainMessage(7, c25893aM133802b.m105747b()).sendToTarget();
        } else {
            this.f99629H.obtainMessage(5, c25893aM133802b.m105747b()).sendToTarget();
        }
        if (z11 && !C6782k.m24737l(transferUrl)) {
            ((SearchResultInfo) this.f99627F.get(m106179f5()).get("resultInfo")).setFirsturl(transferUrl);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent event) {
        if (event.getKeyCode() == 4 && event.getAction() == 0) {
            finish();
            return true;
        }
        return super.dispatchKeyEvent(event);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
    }

    /* renamed from: g5 */
    public BaseAdapter m106180g5(int res) {
        return new C26050g(this, getResources().getStringArray(res));
    }

    @Override // com.fanzhou.scholarship.widget.MySpinner.InterfaceC26038c
    /* renamed from: o0 */
    public void mo106183o0() {
        hideKeyboard();
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == this.f99654a && data != null && data.getBooleanExtra("isFinish", false)) {
            finish();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.getId() == C25727R.id.ivSearch) {
            Intent intent = new Intent(this, (Class<?>) SearchChannelActivity.class);
            intent.putExtra("channel", this.f99684n1);
            intent.putExtra(AbstractSearchChannelActivity.f99039u, this.f99688p1);
            startActivityForResult(intent, this.f99654a);
        } else if (v11.getId() == C25727R.id.tvFilter) {
            m106174C5(v11);
        } else if (v11.getId() == C25727R.id.llSecondSearch) {
            m106182n5();
        } else if (v11.getId() == C25727R.id.ivBack) {
            finish();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C25727R.layout.search_results);
        initView();
        this.f99627F = new ArrayList<>();
        this.f99629H = new HandlerC26001g();
        m106171v5();
        mo106136u5();
        ProgressDialog progressDialog = new ProgressDialog(this);
        this.f99635N = progressDialog;
        progressDialog.setCancelable(true);
        this.f99622B.setAdapter((ListAdapter) this.f99631J);
        this.f99622B.setOnItemClickListener(this);
        this.f99622B.setOnScrollListener(this);
        this.f99626E.setOnClickListener(this);
        this.f99625D.setOnClickListener(this);
        this.f99697x.setOnClickListener(this);
        this.f99696w.setImeOptions(3);
        this.f99696w.setOnEditorActionListener(this);
        mo106134i5();
        Intent intent = getIntent();
        this.f99684n1 = intent.getIntExtra("channel", 0);
        this.f99688p1 = intent.getStringExtra(AbstractSearchChannelActivity.f99039u);
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> arg0, View arg1, int arg2, long arg3) {
        NBSActionInstrumentation.onItemClickEnter(arg1, arg2);
        this.f99686o1 = arg2;
        if (arg2 != 0 && arg2 != 1) {
            ArrayList<Map<String, Object>> arrayList = this.f99627F;
            if (arrayList != null) {
                if (arg2 > arrayList.size() + 1) {
                    NBSActionInstrumentation.onItemClickExit();
                    return;
                }
                SearchResultInfo searchResultInfo = (SearchResultInfo) this.f99627F.get(arg2 - 2).get("resultInfo");
                if (searchResultInfo == null) {
                    NBSActionInstrumentation.onItemClickExit();
                    return;
                }
                mo106135j5(searchResultInfo);
            }
            NBSActionInstrumentation.onItemClickExit();
            return;
        }
        NBSActionInstrumentation.onItemClickExit();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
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

    @Override // com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        if (this.f99627F.isEmpty()) {
            m106176a5(false);
        }
        C26112r.m106774o0(this);
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View v11, MotionEvent event) {
        event.getAction();
        return false;
    }

    /* renamed from: i5 */
    public void mo106134i5() {
    }

    /* renamed from: u5 */
    public void mo106136u5() {
    }

    /* renamed from: x5 */
    public void mo106137x5() {
    }

    /* renamed from: y5 */
    public void mo105915y5() {
    }

    /* renamed from: j5 */
    public void mo106135j5(SearchResultInfo searchResultInfo) {
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView view, int scrollState) {
    }
}
