package com.chaoxing.mobile.microvideo.p236ui;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import bw.C3030c;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.microvideo.MicroVideoInfo;
import com.chaoxing.video.database.SSVideoPlayListBean;
import com.chaoxing.video.document.VideoSeriesInfo;
import com.chaoxing.video.player.SsvideoPlayerActivity;
import com.fanzhou.image.loader.C25836a;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.microvideo.ui.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ViewOnClickListenerC17180a extends BaseAdapter implements View.OnClickListener, View.OnTouchListener {

    /* renamed from: a */
    public FragmentActivity f61425a;

    /* renamed from: b */
    public List<MicroVideoInfo> f61426b;

    /* renamed from: c */
    public C25836a f61427c = C25836a.m105597h();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.microvideo.ui.a$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ViewOnClickListenerC17180a.this.f61426b.clear();
            ViewOnClickListenerC17180a.this.notifyDataSetChanged();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.microvideo.ui.a$b */
    public class b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ MicroVideoInfo val$recommendInfo;

        public b(final MicroVideoInfo val$recommendInfo) {
            this.val$recommendInfo = val$recommendInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ViewOnClickListenerC17180a.this.f61426b.add(this.val$recommendInfo);
            ViewOnClickListenerC17180a.this.notifyDataSetChanged();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.microvideo.ui.a$c */
    public class c {

        /* renamed from: a */
        public View f61428a;

        /* renamed from: b */
        public TextView f61429b;

        /* renamed from: c */
        public TextView f61430c;

        /* renamed from: d */
        public TextView f61431d;

        /* renamed from: e */
        public ImageView f61432e;

        /* renamed from: f */
        public ImageView f61433f;

        /* renamed from: g */
        public MicroVideoInfo f61434g;

        public c() {
        }
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        return null;
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        View viewInflate;
        c cVar;
        Bitmap bitmapM105612q;
        if (convertView == null) {
            cVar = new c();
            viewInflate = this.f61425a.getLayoutInflater().inflate(C8207R.layout.tittlevideo_gv_item, parent, false);
            cVar.f61432e = (ImageView) viewInflate.findViewById(C8207R.id.ivCover);
            cVar.f61428a = viewInflate.findViewById(C8207R.id.rlCover);
            cVar.f61433f = (ImageView) viewInflate.findViewById(C8207R.id.ivCoverTop);
            cVar.f61431d = (TextView) viewInflate.findViewById(C8207R.id.tvTitle);
            cVar.f61430c = (TextView) viewInflate.findViewById(C8207R.id.tvPlayTime);
            cVar.f61429b = (TextView) viewInflate.findViewById(C8207R.id.tvPlayLength);
            cVar.f61432e.setOnTouchListener(this);
            cVar.f61432e.setTag(cVar);
            viewInflate.setTag(cVar);
        } else {
            viewInflate = convertView;
            cVar = (c) convertView.getTag();
        }
        cVar.f61432e.setOnClickListener(this);
        cVar.f61432e.setTag(cVar);
        MicroVideoInfo microVideoInfo = this.f61426b.get(position);
        cVar.f61434g = microVideoInfo;
        if (microVideoInfo.getCover() != null) {
            bitmapM105612q = this.f61427c.m105612q(C3030c.m4697f(microVideoInfo.getCover()));
        } else {
            bitmapM105612q = null;
        }
        if (bitmapM105612q == null) {
            cVar.f61428a.setBackgroundResource(0);
        } else {
            cVar.f61428a.setBackgroundResource(C8207R.drawable.storke_one_pix);
        }
        cVar.f61432e.setImageBitmap(bitmapM105612q);
        cVar.f61431d.setText(microVideoInfo.getVideoName());
        cVar.f61430c.setText(m66667d(microVideoInfo));
        cVar.f61429b.setText(microVideoInfo.getLonger());
        return viewInflate;
    }

    /* renamed from: e */
    public static void m66664e(Activity activity, MicroVideoInfo videoInfo) {
        VideoSeriesInfo videoSeriesInfo = new VideoSeriesInfo();
        videoSeriesInfo.setSerid("" + videoInfo.getVideodxid());
        videoSeriesInfo.setTitle(videoInfo.getVideoName());
        videoSeriesInfo.setCover(videoInfo.getCover());
        videoSeriesInfo.setAbstracts(videoInfo.getSummary());
        videoSeriesInfo.setCoverLarge(videoInfo.getCover());
        videoSeriesInfo.setKeywords(videoInfo.getKeyword());
        videoSeriesInfo.setKeySpeaker(videoInfo.getAuthor());
        videoSeriesInfo.setSpeakerIntroduction(videoInfo.getAuthorIntroductor());
        videoSeriesInfo.setPlaytimes("" + videoInfo.getPlaytimes());
        SSVideoPlayListBean sSVideoPlayListBean = new SSVideoPlayListBean();
        sSVideoPlayListBean.setStrAbstract(videoInfo.getSummary());
        sSVideoPlayListBean.setStrM3u8Url(videoInfo.getIphoneAddr());
        sSVideoPlayListBean.setStrPlayTimes("" + videoInfo.getPlaytimes());
        sSVideoPlayListBean.setStrRemoteCoverUrl(videoInfo.getCover());
        sSVideoPlayListBean.setStrSpeaker(videoInfo.getAuthor());
        sSVideoPlayListBean.setStrVideoId(videoInfo.getVideodxid());
        sSVideoPlayListBean.setStrVideoName(videoInfo.getVideoName());
        sSVideoPlayListBean.setStrVideoRemoteUrl(videoInfo.getPath());
        sSVideoPlayListBean.setStrSeriesId(videoInfo.getVideodxid());
        Intent intent = new Intent(activity, (Class<?>) SsvideoPlayerActivity.class);
        Bundle bundle = new Bundle();
        bundle.putSerializable("SeriesInfo", videoSeriesInfo);
        bundle.putSerializable("playListBean", sSVideoPlayListBean);
        bundle.putInt("videoType", 1);
        bundle.putBoolean("canTraceAfter", true);
        bundle.putString("from", "tittlevideo");
        bundle.putInt("moduleId", 2);
        intent.putExtras(bundle);
        activity.startActivity(intent);
    }

    /* renamed from: b */
    public void m66665b(final MicroVideoInfo recommendInfo) {
        this.f61425a.runOnUiThread(new b(recommendInfo));
    }

    /* renamed from: c */
    public void m66666c() {
        this.f61425a.runOnUiThread(new a());
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f61426b.size();
    }

    public ViewOnClickListenerC17180a(FragmentActivity activity, List<MicroVideoInfo> videoInfos) {
        this.f61425a = activity;
        this.f61426b = videoInfos;
    }

    /* renamed from: d */
    public final String m66667d(MicroVideoInfo videoInfo) {
        int playtimes = videoInfo.getPlaytimes();
        StringBuffer stringBuffer = new StringBuffer();
        int i11 = 0;
        while (playtimes > 0) {
            stringBuffer.insert(0, playtimes % 10);
            playtimes /= 10;
            i11++;
            if (i11 % 3 == 0 && playtimes > 0) {
                stringBuffer.insert(0, ",");
            }
        }
        return stringBuffer.toString();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        m66664e(this.f61425a, ((c) v11.getTag()).f61434g);
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View v11, MotionEvent event) {
        int action = event.getAction();
        c cVar = (c) v11.getTag();
        if (action == 0) {
            cVar.f61433f.setVisibility(0);
        } else if (action == 1 || action == 3) {
            cVar.f61433f.setVisibility(8);
        }
        return false;
    }
}
