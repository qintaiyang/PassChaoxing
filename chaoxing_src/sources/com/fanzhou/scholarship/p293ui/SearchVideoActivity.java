package com.fanzhou.scholarship.p293ui;

import android.content.Intent;
import android.graphics.Bitmap;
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
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import bw.C3030c;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.DefaultActivity;
import com.chaoxing.video.document.VideoSeriesInfo;
import com.chaoxing.video.player.SsvideoPlayerActivity;
import com.fanzhou.C25727R;
import com.fanzhou.image.loader.C25836a;
import com.fanzhou.image.loader.LoadingException;
import com.fanzhou.util.C26100f;
import com.fanzhou.util.C26104j;
import com.fanzhou.util.C26107m;
import com.fanzhou.util.C26112r;
import com.fanzhou.util.C26115u;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import cw.C32308d;
import ht.C33689d;
import java.io.File;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import lt.C37562f;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p1135yv.InterfaceC41779f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class SearchVideoActivity extends DefaultActivity implements View.OnClickListener, AbsListView.OnScrollListener, GestureDetector.OnGestureListener {

    /* renamed from: E */
    public static final int f99717E = 1026561;

    /* renamed from: A */
    public GestureDetector f99718A;

    /* renamed from: B */
    public String f99719B;

    /* renamed from: d */
    public View f99725d;

    /* renamed from: e */
    public View f99726e;

    /* renamed from: f */
    public View f99727f;

    /* renamed from: g */
    public RelativeLayout f99728g;

    /* renamed from: h */
    public TextView f99729h;

    /* renamed from: i */
    public RelativeLayout f99730i;

    /* renamed from: j */
    public Button f99731j;

    /* renamed from: l */
    public ImageView f99733l;

    /* renamed from: m */
    public String f99734m;

    /* renamed from: p */
    public C26006c f99737p;

    /* renamed from: q */
    public C26007d f99738q;

    /* renamed from: s */
    public List<Map<String, Object>> f99740s;

    /* renamed from: t */
    public String f99741t;

    /* renamed from: u */
    public HandlerC26009f f99742u;

    /* renamed from: v */
    public C26024o f99743v;

    /* renamed from: w */
    public View f99744w;

    /* renamed from: x */
    public ListView f99745x;

    /* renamed from: y */
    public String f99746y;

    /* renamed from: a */
    public String f99722a = SearchVideoActivity.class.getSimpleName();

    /* renamed from: b */
    public String f99723b = C32308d.f124786R;

    /* renamed from: c */
    public int f99724c = 1;

    /* renamed from: k */
    public boolean f99732k = false;

    /* renamed from: n */
    public int f99735n = 1;

    /* renamed from: o */
    public int f99736o = 0;

    /* renamed from: r */
    public int f99739r = 0;

    /* renamed from: z */
    public boolean f99747z = true;

    /* renamed from: C */
    public boolean f99720C = false;

    /* renamed from: D */
    public C25836a f99721D = C25836a.m105597h();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.scholarship.ui.SearchVideoActivity$a */
    public class C26004a extends Thread {
        final /* synthetic */ String val$url;

        public C26004a(final String val$url) {
            this.val$url = val$url;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                C33689d c33689d = new C33689d();
                String str = this.val$url;
                C37562f c37562fM136346c = c33689d.m136346c(str);
                System.out.println(str);
                if (c37562fM136346c != null) {
                    SearchVideoActivity.this.f99736o = c37562fM136346c.m154451g();
                }
                SearchVideoActivity searchVideoActivity = SearchVideoActivity.this;
                int i11 = searchVideoActivity.f99736o;
                if (i11 == -1) {
                    return;
                }
                if (i11 == 0) {
                    searchVideoActivity.f99742u.obtainMessage(4).sendToTarget();
                } else {
                    searchVideoActivity.f99739r = i11;
                    SearchVideoActivity.this.f99742u.obtainMessage(5, Integer.valueOf(SearchVideoActivity.this.f99736o)).sendToTarget();
                }
            } catch (Exception unused) {
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.scholarship.ui.SearchVideoActivity$b */
    public class C26005b implements InterfaceC41779f {

        /* renamed from: a */
        public final /* synthetic */ String f99748a;

        public C26005b(final String val$path) {
            this.f99748a = val$path;
        }

        @Override // p1135yv.InterfaceC41779f
        public void onComplete(String imageUri, View view, Bitmap loadedImage) throws Throwable {
            if (loadedImage != null) {
                C26119y.m106937n0(loadedImage, this.f99748a, 100);
                SearchVideoActivity.this.f99743v.notifyDataSetChanged();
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
    /* renamed from: com.fanzhou.scholarship.ui.SearchVideoActivity$c */
    public class C26006c extends Thread {
        private boolean more;

        public C26006c(boolean more) {
            this.more = more;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            if (!this.more) {
                SearchVideoActivity.this.f99742u.obtainMessage(7).sendToTarget();
            }
            ArrayList arrayList = new ArrayList();
            new ArrayList();
            ArrayList arrayListM106217y5 = SearchVideoActivity.this.m106217y5(SearchVideoActivity.this.f99746y + "&cpage=" + SearchVideoActivity.this.f99735n);
            if (arrayListM106217y5 == null || arrayListM106217y5.size() <= 0) {
                SearchVideoActivity.this.f99742u.obtainMessage(4).sendToTarget();
                return;
            }
            for (int i11 = 0; i11 < arrayListM106217y5.size(); i11++) {
                new VideoSeriesInfo();
                HashMap map = new HashMap();
                map.put("videoInfo", (VideoSeriesInfo) arrayListM106217y5.get(i11));
                arrayList.add(map);
            }
            if (this.more) {
                SearchVideoActivity.this.f99742u.obtainMessage(3, arrayList).sendToTarget();
            } else {
                SearchVideoActivity.this.f99742u.obtainMessage(0, arrayList).sendToTarget();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.scholarship.ui.SearchVideoActivity$d */
    public class C26007d extends Thread {
        private boolean more;

        public C26007d(boolean more) {
            this.more = more;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            if (!this.more) {
                SearchVideoActivity.this.f99742u.obtainMessage(7).sendToTarget();
            }
            ArrayList arrayList = new ArrayList();
            new ArrayList();
            ArrayList arrayListM106224w5 = SearchVideoActivity.this.m106224w5(SearchVideoActivity.this.f99735n == 1 ? SearchVideoActivity.this.f99746y + "&pagesize=3&cpage=" + SearchVideoActivity.this.f99735n : SearchVideoActivity.this.f99746y + "&pagesize=10&cpage=" + SearchVideoActivity.this.f99735n);
            C6335d.m22919d().mo22909i("wzw", SearchVideoActivity.this.f99746y);
            if (arrayListM106224w5 == null || arrayListM106224w5.size() <= 0) {
                SearchVideoActivity.this.f99742u.obtainMessage(4).sendToTarget();
                return;
            }
            for (int i11 = 0; i11 < arrayListM106224w5.size(); i11++) {
                new VideoSeriesInfo();
                HashMap map = new HashMap();
                map.put("videoInfo", (VideoSeriesInfo) arrayListM106224w5.get(i11));
                arrayList.add(map);
            }
            if (this.more) {
                SearchVideoActivity.this.f99742u.obtainMessage(3, arrayList).sendToTarget();
            } else {
                SearchVideoActivity.this.f99742u.obtainMessage(0, arrayList).sendToTarget();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.fanzhou.scholarship.ui.SearchVideoActivity$e */
    public class C26008e implements AdapterView.OnItemClickListener {
        public C26008e() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            if (position > SearchVideoActivity.this.f99740s.size() + 1) {
                NBSActionInstrumentation.onItemClickExit();
                return;
            }
            if (position != 0 && position != 1) {
                VideoSeriesInfo videoSeriesInfo = (VideoSeriesInfo) ((Map) SearchVideoActivity.this.f99740s.get(position - 2)).get("videoInfo");
                Intent intent = new Intent(SearchVideoActivity.this, (Class<?>) SsvideoPlayerActivity.class);
                Bundle bundle = new Bundle();
                bundle.putSerializable("SeriesInfo", videoSeriesInfo);
                bundle.putInt("videoType", 1);
                bundle.putInt("moduleId", 4);
                intent.putExtras(bundle);
                SearchVideoActivity.this.startActivity(intent);
                NBSActionInstrumentation.onItemClickExit();
                return;
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.fanzhou.scholarship.ui.SearchVideoActivity$f */
    public class HandlerC26009f extends Handler {
        public static final int DATA_RESET = 7;
        public static final int VIDEO_DATA_COUNT = 5;
        public static final int VIDEO_ERROR = 4;
        public static final int VIDEO_MORE = 2;
        public static final int VIDEO_MORE_OK = 3;
        public static final int VIDEO_READEY = 0;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public HandlerC26009f() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            int i11 = msg.what;
            if (i11 != 0) {
                if (i11 != 7) {
                    if (i11 != 2) {
                        if (i11 != 3) {
                            if (i11 != 4) {
                                if (i11 == 5) {
                                    SearchVideoActivity searchVideoActivity = SearchVideoActivity.this;
                                    searchVideoActivity.f99729h.setText(String.format(searchVideoActivity.getResources().getString(C25727R.string.search_result_count), Integer.valueOf(SearchVideoActivity.this.f99739r)));
                                    SearchVideoActivity.this.f99728g.setVisibility(0);
                                    SearchVideoActivity.this.f99743v.notifyDataSetChanged();
                                    if (SearchVideoActivity.this.f99739r == 0) {
                                        C6518a.m23605j(SearchVideoActivity.this, C25727R.string.no_search_result_try_other_keyword).m23623s();
                                    }
                                }
                            } else {
                                SearchVideoActivity.this.f99725d.setVisibility(8);
                                SearchVideoActivity.this.f99744w.setVisibility(8);
                                if (SearchVideoActivity.this.f99739r == 0) {
                                    SearchVideoActivity searchVideoActivity2 = SearchVideoActivity.this;
                                    searchVideoActivity2.f99729h.setText(String.format(searchVideoActivity2.getResources().getString(C25727R.string.search_result_count), Integer.valueOf(SearchVideoActivity.this.f99739r)));
                                    C6518a.m23605j(SearchVideoActivity.this, C25727R.string.no_search_result_try_other_keyword).m23623s();
                                }
                            }
                        } else {
                            List list = (List) msg.obj;
                            SearchVideoActivity.this.m106215v5(list);
                            SearchVideoActivity.this.m106221s5(list);
                            SearchVideoActivity.this.f99743v.notifyDataSetChanged();
                            SearchVideoActivity.this.f99732k = false;
                        }
                    } else if (SearchVideoActivity.this.f99720C) {
                        if (SearchVideoActivity.this.f99739r > SearchVideoActivity.this.f99740s.size()) {
                            SearchVideoActivity.m106208g5(SearchVideoActivity.this);
                            SearchVideoActivity.this.m106223u5(true);
                        }
                    } else if (SearchVideoActivity.this.f99739r > SearchVideoActivity.this.f99735n) {
                        SearchVideoActivity.m106208g5(SearchVideoActivity.this);
                        SearchVideoActivity.this.m106222t5(true);
                    }
                } else {
                    SearchVideoActivity.this.f99740s.clear();
                    SearchVideoActivity.this.f99743v.notifyDataSetChanged();
                }
            } else {
                SearchVideoActivity.this.f99744w.setVisibility(8);
                List list2 = (List) msg.obj;
                SearchVideoActivity.this.m106215v5(list2);
                SearchVideoActivity.this.m106221s5(list2);
                SearchVideoActivity.this.f99743v.notifyDataSetChanged();
                if (SearchVideoActivity.this.f99735n == 1 && SearchVideoActivity.this.f99720C) {
                    if (SearchVideoActivity.this.f99739r != 0) {
                        SearchVideoActivity.this.f99735n = 2;
                        SearchVideoActivity.this.m106223u5(true);
                    } else {
                        SearchVideoActivity.this.f99728g.setVisibility(0);
                        SearchVideoActivity searchVideoActivity3 = SearchVideoActivity.this;
                        searchVideoActivity3.f99729h.setText(String.format(searchVideoActivity3.getResources().getString(C25727R.string.search_result_count), Integer.valueOf(SearchVideoActivity.this.f99739r)));
                    }
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: x5 */
    private ArrayList<VideoSeriesInfo> m106216x5(final String url) {
        C37562f c37562f;
        int iM154450f;
        try {
            C6335d.m22919d().mo22905d(this.f99722a, "get-CategoryName");
            c37562f = new C37562f();
            c37562f.m154449e(url);
            iM154450f = c37562f.m154450f();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        if (iM154450f == 0) {
            ArrayList<VideoSeriesInfo> arrayListM154458n = c37562f.m154458n();
            if (arrayListM154458n != null) {
                int size = arrayListM154458n.size();
                C6335d.m22919d().mo22905d(this.f99722a, "get-CategoryName serListCate length is:" + size);
                return arrayListM154458n;
            }
            return null;
        }
        if (iM154450f == -1) {
            C6335d.m22919d().mo22905d(this.f99722a, "初始化失败！-get-CategoryName" + url);
        } else if (iM154450f == 1) {
            C6335d.m22919d().mo22905d(this.f99722a, "下载失败！-get-CategoryName" + url);
        } else if (iM154450f == 2) {
            C6335d.m22919d().mo22905d(this.f99722a, "数据长度为0-get-CategoryName" + url);
        } else {
            C6335d.m22919d().mo22905d(this.f99722a, "解析失败！-get-CategoryName" + url);
        }
        return null;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent e11) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent e12, MotionEvent e22, float distanceX, float distanceY) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent e11) {
        return false;
    }

    /* renamed from: g5 */
    public static /* synthetic */ int m106208g5(SearchVideoActivity searchVideoActivity) {
        int i11 = searchVideoActivity.f99735n;
        searchVideoActivity.f99735n = i11 + 1;
        return i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: v5 */
    public void m106215v5(List<Map<String, Object>> list) {
        if (list == null) {
            return;
        }
        Iterator<Map<String, Object>> it = list.iterator();
        while (it.hasNext()) {
            VideoSeriesInfo videoSeriesInfo = (VideoSeriesInfo) it.next().get("videoInfo");
            String strM4701j = C3030c.m4701j(videoSeriesInfo.getSerid());
            if (!C26117w.m106865q(strM4701j)) {
                File file = new File(strM4701j);
                if (!file.exists() || this.f99721D.m105608m(Uri.fromFile(file).toString()) == null) {
                }
            }
            this.f99721D.m105607l(videoSeriesInfo.getCover(), new C26005b(strM4701j));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: y5 */
    public ArrayList<VideoSeriesInfo> m106217y5(final String url) {
        ArrayList<VideoSeriesInfo> arrayList = new ArrayList<>();
        try {
            String strM106675h = C26107m.m106675h(url);
            if (strM106675h != null) {
                JSONObject jSONObject = new JSONObject(new JSONObject(strM106675h).optString("data"));
                JSONArray jSONArray = jSONObject.getJSONArray("seriesVideoList");
                this.f99739r = jSONObject.optInt("totalPage");
                for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i11);
                    if (jSONObjectOptJSONObject != null) {
                        VideoSeriesInfo videoSeriesInfo = new VideoSeriesInfo();
                        JSONObject jSONObjectOptJSONObject2 = new JSONArray(jSONObjectOptJSONObject.optString("teachers")).optJSONObject(0);
                        if (jSONObjectOptJSONObject2 != null) {
                            videoSeriesInfo.setKeySpeaker(jSONObjectOptJSONObject2.optString("tname"));
                            videoSeriesInfo.setSpeakerPosition(jSONObjectOptJSONObject2.optString("tduty"));
                        }
                        videoSeriesInfo.setSpeakerIntroduction(jSONObjectOptJSONObject.optString("intro"));
                        videoSeriesInfo.setTitle(jSONObjectOptJSONObject.optString("rsname"));
                        videoSeriesInfo.setSerid(jSONObjectOptJSONObject.optString("sid"));
                        videoSeriesInfo.setCover(jSONObjectOptJSONObject.optString("videoCover"));
                        arrayList.add(videoSeriesInfo);
                    }
                }
            }
            return arrayList;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return arrayList;
        }
    }

    /* renamed from: A5 */
    public int m106218A5(final String url) {
        C37562f c37562f = new C37562f();
        c37562f.m154449e(url + "&getcount=1");
        int iM154450f = c37562f.m154450f();
        if (iM154450f != 0) {
            if (iM154450f == -1) {
                C6335d.m22919d().mo22905d(this.f99722a, "初始化失败！- get-DataCountOfServer");
            } else if (iM154450f == 1) {
                C6335d.m22919d().mo22905d(this.f99722a, "下载失败！- get-DataCountOfServer");
            } else if (iM154450f == 2) {
                C6335d.m22919d().mo22905d(this.f99722a, "数据长度为0 - get-DataCountOfServer");
            } else {
                C6335d.m22919d().mo22905d(this.f99722a, "解析失败！- get-DataCountOfServer");
            }
        }
        return c37562f.m154451g();
    }

    /* renamed from: C5 */
    public final void m106219C5() {
        this.f99745x = (ListView) findViewById(C25727R.id.lvContent);
        this.f99744w = findViewById(C25727R.id.pbWait);
        View viewInflate = LayoutInflater.from(this).inflate(C25727R.layout.listview_footer_more, (ViewGroup) null);
        this.f99725d = viewInflate;
        this.f99730i = (RelativeLayout) viewInflate.findViewById(C25727R.id.rlWaitMore);
        this.f99731j = (Button) this.f99725d.findViewById(C25727R.id.btnMore);
        this.f99745x.addFooterView(this.f99725d);
        this.f99731j.setVisibility(8);
        this.f99730i.setVisibility(8);
        this.f99745x.setFooterDividersEnabled(false);
        View viewInflate2 = LayoutInflater.from(this).inflate(C25727R.layout.search_results_top_header_view, (ViewGroup) null);
        this.f99726e = viewInflate2;
        this.f99733l = (ImageView) viewInflate2.findViewById(C25727R.id.ivSearch);
        ((TextView) this.f99726e.findViewById(C25727R.id.tvFilter)).setVisibility(8);
        this.f99745x.addHeaderView(this.f99726e);
        View viewInflate3 = LayoutInflater.from(this).inflate(C25727R.layout.search_results_hitcount_header_view, (ViewGroup) null);
        this.f99727f = viewInflate3;
        this.f99728g = (RelativeLayout) viewInflate3.findViewById(C25727R.id.rlCount);
        this.f99729h = (TextView) this.f99727f.findViewById(C25727R.id.tvCount);
        this.f99728g.setVisibility(8);
        this.f99745x.addHeaderView(this.f99727f);
        this.f99745x.setHeaderDividersEnabled(false);
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {
        if (totalItemCount <= 3 || totalItemCount != firstVisibleItem + visibleItemCount || this.f99732k) {
            return;
        }
        this.f99732k = true;
        this.f99730i.setVisibility(0);
        this.f99742u.obtainMessage(2).sendToTarget();
    }

    /* renamed from: s5 */
    public final void m106221s5(List<Map<String, Object>> tempList) {
        if (tempList != null) {
            this.f99740s.addAll(tempList);
            tempList.clear();
        }
        this.f99730i.setVisibility(8);
        if (this.f99739r <= this.f99740s.size()) {
            this.f99745x.removeFooterView(this.f99725d);
        }
    }

    /* renamed from: t5 */
    public void m106222t5(boolean more) {
        C26006c c26006c = new C26006c(more);
        this.f99737p = c26006c;
        c26006c.start();
    }

    /* renamed from: u5 */
    public void m106223u5(boolean more) {
        C26007d c26007d = new C26007d(more);
        this.f99738q = c26007d;
        c26007d.start();
    }

    /* renamed from: w5 */
    public final ArrayList<VideoSeriesInfo> m106224w5(final String url) {
        ArrayList<VideoSeriesInfo> arrayList = new ArrayList<>();
        try {
            String strM106675h = C26107m.m106675h(url);
            if (strM106675h != null) {
                JSONObject jSONObject = new JSONObject(new JSONObject(strM106675h).optString("data"));
                JSONArray jSONArray = jSONObject.getJSONArray("seriesResult");
                this.f99739r = jSONObject.optInt("seriesTotal");
                for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i11);
                    if (jSONObjectOptJSONObject != null) {
                        VideoSeriesInfo videoSeriesInfo = new VideoSeriesInfo();
                        JSONObject jSONObjectOptJSONObject2 = new JSONArray(jSONObjectOptJSONObject.optString("teachers")).optJSONObject(0);
                        videoSeriesInfo.setKeySpeaker(m106197E5(jSONObjectOptJSONObject2.optString("tname")));
                        videoSeriesInfo.setSpeakerPosition(jSONObjectOptJSONObject2.optString("tduty"));
                        videoSeriesInfo.setSpeakerIntroduction(jSONObjectOptJSONObject.optString("intro"));
                        videoSeriesInfo.setTitle(m106197E5(jSONObjectOptJSONObject.optString("sname")));
                        videoSeriesInfo.setSerid(jSONObjectOptJSONObject.optString("sid"));
                        videoSeriesInfo.setCover(jSONObjectOptJSONObject.optString("videoCover"));
                        arrayList.add(videoSeriesInfo);
                    }
                }
            }
            return arrayList;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return arrayList;
        }
    }

    /* renamed from: z5 */
    public void m106225z5(final String url) {
        new C26004a(url).start();
    }

    /* renamed from: E5 */
    public static String m106197E5(String html) {
        if (!C26115u.m106829l(html)) {
            return Pattern.compile(C26100f.f100205c).matcher(html).replaceAll("");
        }
        return "无";
    }

    /* renamed from: F5 */
    public void m106220F5() throws NoSuchAlgorithmException {
        if (getIntent() != null) {
            String str = this.f99719B;
            if (str != null && !str.equals("")) {
                this.f99746y = String.format(C32308d.f124788T, this.f99719B);
                this.f99720C = false;
                m106222t5(false);
            } else {
                this.f99746y = String.format(this.f99723b, this.f99734m, C26104j.m106658d("[search][0cnQ#8pEljiy3hHT&W]"));
                this.f99720C = true;
                m106223u5(false);
            }
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent ev2) {
        NBSGestureInstrument.dispatchTouchEvent(ev2);
        if (this.f99718A.onTouchEvent(ev2)) {
            return true;
        }
        return super.dispatchTouchEvent(ev2);
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == this.f99724c && data != null && data.getBooleanExtra("isFinish", false)) {
            finish();
        }
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        finish();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        int id2 = v11.getId();
        if (id2 == C25727R.id.btnMore) {
            this.f99742u.obtainMessage(2).sendToTarget();
        } else if (id2 == C25727R.id.ivSearch) {
            Intent intent = new Intent(this, (Class<?>) SearchChannelActivity.class);
            intent.putExtra("channel", getIntent().getIntExtra("channel", AbstractSearchChannelActivity.f99031m));
            startActivityForResult(intent, this.f99724c);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) throws NoSuchAlgorithmException {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C25727R.layout.search_book_list);
        m106219C5();
        Intent intent = getIntent();
        this.f99734m = intent.getStringExtra(AbstractSearchChannelActivity.f99039u);
        this.f99719B = intent.getStringExtra("cId");
        this.f99747z = intent.getBooleanExtra("isBackToResource", true);
        this.f99718A = new GestureDetector(this);
        this.f99740s = new ArrayList();
        this.f99742u = new HandlerC26009f();
        C26024o c26024o = new C26024o(this, this.f99740s);
        this.f99743v = c26024o;
        this.f99745x.setAdapter((ListAdapter) c26024o);
        this.f99745x.setOnItemClickListener(new C26008e());
        this.f99745x.setOnScrollListener(this);
        this.f99733l.setOnClickListener(this);
        m106220F5();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent e12, MotionEvent e22, float velocityX, float velocityY) {
        boolean z11;
        if (e22.getX() - e12.getX() > Math.abs(e22.getY() - e12.getY())) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (e22.getX() - e12.getX() <= 50.0f || Math.abs(velocityX) <= 50.0f || !z11) {
            return false;
        }
        finish();
        return true;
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

    @Override // android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent e11) {
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onShowPress(MotionEvent e11) {
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView view, int scrollState) {
    }
}
