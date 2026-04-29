package com.chaoxing.mobile.main.home.p233ui;

import android.R;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.IResourceInfo;
import com.chaoxing.mobile.main.home.p233ui.C16986e;
import com.chaoxing.mobile.rss.RssChannelInfo;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.main.home.ui.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C16982a extends C16986e {

    /* renamed from: j */
    public String f60444j;

    /* renamed from: k */
    public String f60445k;

    /* renamed from: l */
    public boolean f60446l;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.home.ui.a$a */
    public class a implements View.OnTouchListener {
        public a() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v11, MotionEvent event) {
            int action = event.getAction();
            C16986e.f fVar = (C16986e.f) v11.getTag();
            if (action == 0) {
                fVar.f60473b.setImageDrawable(new ColorDrawable(Integer.MIN_VALUE));
                return false;
            }
            if (action == 1 || action == 3) {
                fVar.f60473b.setImageResource(R.color.transparent);
                return false;
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.main.home.ui.a$b */
    public class b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f60448a;

        public b(final int val$position) {
            this.f60448a = val$position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C16982a c16982a = C16982a.this;
            if (!c16982a.f60460d) {
                c16982a.f60462f.mo65833i1(this.f60448a, true);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    public C16982a(Context context, List<IResourceInfo> channelList) {
        super(context, channelList, C8207R.layout.audio);
        this.f60445k = context.getString(C8207R.string.episodeCount);
    }

    @Override // com.chaoxing.mobile.main.home.p233ui.C16986e
    /* renamed from: h */
    public void mo65843h(C16986e.f viewHolder) {
        viewHolder.f60474c.setText("");
        viewHolder.f60474c.setBackgroundResource(C8207R.drawable.audio_add);
    }

    @Override // com.chaoxing.mobile.main.home.p233ui.C16986e
    /* renamed from: o */
    public void mo65846o(View convertView) {
        convertView.setOnTouchListener(new a());
    }

    /* renamed from: p */
    public String m65847p() {
        return this.f60444j;
    }

    /* renamed from: q */
    public boolean m65848q() {
        return this.f60446l;
    }

    /* renamed from: r */
    public void m65849r(boolean isPlaying) {
        this.f60446l = isPlaying;
    }

    /* renamed from: s */
    public void m65850s(String playingUuid) {
        this.f60444j = playingUuid;
    }

    @Override // com.chaoxing.mobile.main.home.p233ui.C16986e
    /* renamed from: e */
    public void mo65842e(View convertView, C16986e.f viewHolder) {
        super.mo65842e(convertView, viewHolder);
        viewHolder.f60479h = (ImageView) convertView.findViewById(C8207R.id.ivState);
        viewHolder.f60480i = convertView.findViewById(C8207R.id.pbWait);
    }

    @Override // com.chaoxing.mobile.main.home.p233ui.C16986e
    /* renamed from: k */
    public void mo65844k(C16986e.f viewHolder, IResourceInfo resourceInfo) {
        super.mo65844k(viewHolder, resourceInfo);
        if (resourceInfo instanceof RssChannelInfo) {
            RssChannelInfo rssChannelInfo = (RssChannelInfo) resourceInfo;
            if (rssChannelInfo.getEpisode() > 0) {
                viewHolder.f60475d.setVisibility(0);
                viewHolder.f60475d.setText(String.format(this.f60445k, Integer.valueOf(rssChannelInfo.getEpisode())));
            } else {
                viewHolder.f60475d.setVisibility(8);
            }
            if (this.f60444j != null && rssChannelInfo.getUuid().equals(this.f60444j)) {
                viewHolder.f60478g.setBackgroundResource(C8207R.drawable.audio_title_paly);
                if (this.f60446l) {
                    viewHolder.f60479h.setImageResource(C8207R.drawable.audio_pause);
                    viewHolder.f60480i.setVisibility(8);
                    viewHolder.f60474c.setText(rssChannelInfo.getChannel());
                    viewHolder.f60475d.setVisibility(0);
                } else {
                    viewHolder.f60479h.setImageResource(C8207R.drawable.audio_loading);
                    viewHolder.f60480i.setVisibility(0);
                    viewHolder.f60474c.setText("正在加载，片刻后尽享畅听。");
                    viewHolder.f60475d.setVisibility(8);
                }
                viewHolder.f60474c.setTextColor(this.f60465i.getResources().getColor(C25727R.color.side_menu_bg));
                viewHolder.f60475d.setTextColor(this.f60465i.getResources().getColor(C25727R.color.side_menu_bg));
                return;
            }
            viewHolder.f60478g.setBackgroundResource(C8207R.drawable.audio_title_normal);
            viewHolder.f60479h.setImageResource(C8207R.drawable.audio_normal);
            viewHolder.f60480i.setVisibility(8);
            viewHolder.f60474c.setTextColor(this.f60465i.getResources().getColor(C8207R.color.normal_black));
            viewHolder.f60475d.setTextColor(this.f60465i.getResources().getColor(C8207R.color.normal_gray));
        }
    }

    @Override // com.chaoxing.mobile.main.home.p233ui.C16986e
    /* renamed from: n */
    public void mo65845n(C16986e.f viewHolder, final int position) {
        super.mo65845n(viewHolder, position);
        viewHolder.f60479h.setOnClickListener(new b(position));
    }
}
