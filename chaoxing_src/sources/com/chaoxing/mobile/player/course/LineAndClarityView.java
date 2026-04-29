package com.chaoxing.mobile.player.course;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.fanya.aphone.p212ui.video.VideoLineBean;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.player.course.VideoLineClarityAdapter;
import com.chaoxing.mobile.player.course.model.CourseVideo;
import com.chaoxing.study.account.AccountManager;
import ie.C33960f;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p540e9.SharedPreferencesC32779b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class LineAndClarityView extends RelativeLayout {

    /* renamed from: g */
    public static final String f75511g = "course_player_";

    /* renamed from: h */
    public static final String f75512h = "default_line";

    /* renamed from: a */
    public RecyclerView f75513a;

    /* renamed from: b */
    public RecyclerView f75514b;

    /* renamed from: c */
    public VideoLineClarityAdapter f75515c;

    /* renamed from: d */
    public VideoLineClarityAdapter f75516d;

    /* renamed from: e */
    public Map<String, Map<String, VideoLineBean>> f75517e;

    /* renamed from: f */
    public InterfaceC20523c f75518f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.LineAndClarityView$a */
    public class C20521a implements VideoLineClarityAdapter.InterfaceC20533c {
        public C20521a() {
        }

        @Override // com.chaoxing.mobile.player.course.VideoLineClarityAdapter.InterfaceC20533c
        /* renamed from: a */
        public void mo81283a(int position, String item) {
            LineAndClarityView.this.f75516d.m81312s(new ArrayList(((Map) LineAndClarityView.this.f75517e.get(item)).keySet()));
            String strM81309p = LineAndClarityView.this.f75516d.m81309p();
            if (strM81309p != null) {
                Map map = (Map) LineAndClarityView.this.f75517e.get(item);
                VideoLineBean videoLineBean = map != null ? (VideoLineBean) map.get(strM81309p) : null;
                if (map == null || LineAndClarityView.this.f75518f == null) {
                    return;
                }
                SharedPreferencesC32779b.m133260k(LineAndClarityView.this.getContext(), LineAndClarityView.f75511g + AccountManager.m97946E().m97969F().getPuid()).edit().putInt(LineAndClarityView.f75512h, ((VideoLineBean) map.get(strM81309p)).getNetworkType()).apply();
                LineAndClarityView.this.f75518f.mo80939a(videoLineBean);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.LineAndClarityView$b */
    public class C20522b implements VideoLineClarityAdapter.InterfaceC20533c {
        public C20522b() {
        }

        @Override // com.chaoxing.mobile.player.course.VideoLineClarityAdapter.InterfaceC20533c
        /* renamed from: a */
        public void mo81283a(int position, String item) {
            String strM81309p = LineAndClarityView.this.f75515c.m81309p();
            if (strM81309p != null) {
                Map map = (Map) LineAndClarityView.this.f75517e.get(strM81309p);
                VideoLineBean videoLineBean = map != null ? (VideoLineBean) map.get(item) : null;
                if (map == null || LineAndClarityView.this.f75518f == null) {
                    return;
                }
                LineAndClarityView.this.f75518f.mo80939a(videoLineBean);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.LineAndClarityView$c */
    public interface InterfaceC20523c {
        /* renamed from: a */
        void mo80939a(VideoLineBean bean);
    }

    public LineAndClarityView(Context context) {
        this(context, null);
    }

    public LineAndClarityView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: e */
    public final Map<String, Map<String, VideoLineBean>> m81280e(List<VideoLineBean> list) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (list != null && list.size() != 0) {
            for (VideoLineBean videoLineBean : list) {
                if (linkedHashMap.containsKey(videoLineBean.getLine())) {
                    ((Map) linkedHashMap.get(videoLineBean.getLine())).put(videoLineBean.getPx(), videoLineBean);
                } else {
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    linkedHashMap2.put(videoLineBean.getPx(), videoLineBean);
                    linkedHashMap.put(videoLineBean.getLine(), linkedHashMap2);
                }
            }
        }
        return linkedHashMap;
    }

    /* renamed from: f */
    public final int m81281f(int lineCount, int clarityCount) {
        if (clarityCount > lineCount) {
            lineCount = clarityCount;
        }
        if (lineCount <= 1) {
            return 1;
        }
        return (lineCount <= 1 || lineCount > 2) ? 3 : 2;
    }

    /* renamed from: g */
    public final void m81282g(Context context) {
        View.inflate(context, C8207R.layout.view_course_video_line_clarity, this);
        RecyclerView recyclerView = (RecyclerView) findViewById(C8207R.id.rv_video_line);
        this.f75513a = recyclerView;
        recyclerView.setLayoutManager(new GridLayoutManager(context, 3));
        GridItemSpacingDecoration gridItemSpacingDecoration = new GridItemSpacingDecoration(3, (int) C6514d.m23592a(getContext(), 8.0f), (int) C6514d.m23592a(getContext(), 14.0f), false);
        this.f75513a.addItemDecoration(gridItemSpacingDecoration);
        RecyclerView recyclerView2 = (RecyclerView) findViewById(C8207R.id.rv_clarity);
        this.f75514b = recyclerView2;
        recyclerView2.setLayoutManager(new GridLayoutManager(context, 3));
        this.f75514b.addItemDecoration(gridItemSpacingDecoration);
        VideoLineClarityAdapter videoLineClarityAdapter = new VideoLineClarityAdapter(getContext());
        this.f75515c = videoLineClarityAdapter;
        videoLineClarityAdapter.m81314u(new C20521a());
        this.f75513a.setAdapter(this.f75515c);
        VideoLineClarityAdapter videoLineClarityAdapter2 = new VideoLineClarityAdapter(getContext());
        this.f75516d = videoLineClarityAdapter2;
        videoLineClarityAdapter2.m81314u(new C20522b());
        this.f75514b.setAdapter(this.f75516d);
    }

    public VideoLineClarityAdapter getClarityAdapter() {
        return this.f75516d;
    }

    public VideoLineBean getCurrentClarity() {
        if (this.f75517e == null) {
            return null;
        }
        String strM81309p = this.f75515c.m81309p();
        String strM81309p2 = this.f75516d.m81309p();
        Map<String, VideoLineBean> map = this.f75517e.get(strM81309p);
        if (map != null) {
            return map.get(strM81309p2);
        }
        return null;
    }

    public VideoLineClarityAdapter getLineAdapter() {
        return this.f75515c;
    }

    public int getSelectClarityPosition() {
        return this.f75516d.m81311r();
    }

    public int getSelectLinePosition() {
        return this.f75515c.m81311r();
    }

    public void setCurrentClarity(int clarity) {
        if (clarity == this.f75516d.m81311r()) {
            return;
        }
        this.f75516d.m81315v(clarity);
    }

    public void setCurrentLine(int line) {
        if (line == this.f75515c.m81311r()) {
            return;
        }
        this.f75515c.m81315v(line);
    }

    public void setOnChangeVideoLineListener(InterfaceC20523c onChangeVideoLineListener) {
        this.f75518f = onChangeVideoLineListener;
    }

    public void setSelectClarityPosition(int selectClarityPosition) {
        this.f75516d.m81315v(selectClarityPosition);
        this.f75516d.notifyDataSetChanged();
    }

    public void setSelectLinePosition(int selectLinePosition) {
        this.f75515c.m81315v(selectLinePosition);
        this.f75515c.notifyDataSetChanged();
    }

    public void setVideoData(CourseVideo video) {
        List<VideoLineBean> videoLines;
        int iIndexOf;
        if (video == null || (videoLines = video.getVideoLines()) == null || videoLines.isEmpty()) {
            return;
        }
        Map<String, Map<String, VideoLineBean>> mapM81280e = m81280e(videoLines);
        if (mapM81280e != null) {
            this.f75517e.putAll(mapM81280e);
        }
        List<String> arrayList = new ArrayList<>(mapM81280e.keySet());
        int i11 = SharedPreferencesC32779b.m133260k(getContext(), f75511g + AccountManager.m97946E().m97969F().getPuid()).getInt(f75512h, -1);
        String str = arrayList.get(0);
        for (String str2 : arrayList) {
            if (i11 == 1 && C33960f.m137137m(str2) && str2.contains("本校")) {
                iIndexOf = arrayList.indexOf(str2);
            } else if (i11 == 2 && C33960f.m137137m(str2) && str2.contains("公网")) {
                iIndexOf = arrayList.indexOf(str2);
            }
            str = str2;
        }
        iIndexOf = 0;
        int i12 = iIndexOf <= arrayList.size() ? iIndexOf : 0;
        ArrayList arrayList2 = new ArrayList(mapM81280e.get(str).keySet());
        this.f75515c.m81313t(arrayList, i12);
        this.f75516d.m81312s(arrayList2);
    }

    public LineAndClarityView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f75517e = new LinkedHashMap();
        m81282g(context);
    }
}
