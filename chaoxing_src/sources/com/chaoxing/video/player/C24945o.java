package com.chaoxing.video.player;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.chaoxing.video.database.SSVideoLocalVideoBean;
import com.chaoxing.video.database.SSVideoPlayListBean;
import com.chaoxing.video.download.C24893f;
import com.chaoxing.video.download.FileDownloadService;
import com.fanzhou.C25727R;
import ht.C33691f;
import ht.C33692g;
import java.util.HashMap;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.video.player.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C24945o extends BaseAdapter {

    /* renamed from: a */
    public List<SSVideoPlayListBean> f95062a;

    /* renamed from: b */
    public int f95063b;

    /* renamed from: c */
    public LayoutInflater f95064c;

    /* renamed from: d */
    public int f95065d;

    /* renamed from: e */
    public FileDownloadService.BinderC24884b f95066e;

    /* renamed from: f */
    public C33691f f95067f;

    /* renamed from: g */
    public C33692g f95068g;

    /* renamed from: h */
    public String f95069h;

    /* renamed from: i */
    public HashMap<Integer, Boolean> f95070i;

    /* renamed from: j */
    public int f95071j;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.video.player.o$a */
    public class a extends C24893f {
        public a(String seriesId, String videoId) {
            super(seriesId, videoId);
        }

        @Override // com.chaoxing.video.download.C24893f
        /* renamed from: l */
        public void mo80219l() {
            super.mo80219l();
            C24945o.this.f95068g.m136385v(this.f94626f, 0);
        }

        @Override // com.chaoxing.video.download.C24893f
        /* renamed from: m */
        public void mo80220m() {
            super.mo80220m();
            C24945o.this.f95068g.m136387x(this.f94626f, this.f94627g);
        }

        @Override // com.chaoxing.video.download.C24893f
        /* renamed from: p */
        public void mo80222p() {
            super.mo80222p();
            SSVideoLocalVideoBean sSVideoLocalVideoBeanM136374j = C24945o.this.f95068g.m136374j(this.f94626f);
            C24945o.this.f95066e.m101722n(sSVideoLocalVideoBeanM136374j);
            if (sSVideoLocalVideoBeanM136374j != null) {
                sSVideoLocalVideoBeanM136374j.setDownloadStatus(-1);
            }
            m101741o(-1);
            C24945o.this.f95068g.m136367c(this.f94626f);
            C24945o.this.notifyDataSetChanged();
        }
    }

    public C24945o(Context context, List<SSVideoPlayListBean> list) {
        this.f95065d = 1;
        this.f95070i = new HashMap<>();
        this.f95071j = 0;
        this.f95062a = list;
        this.f95064c = LayoutInflater.from(context);
        this.f95063b = C25727R.layout.video_download_list_item;
    }

    /* renamed from: c */
    public void m102194c() {
        this.f95070i.clear();
        this.f95071j = 0;
        notifyDataSetChanged();
    }

    /* renamed from: d */
    public FileDownloadService.BinderC24884b m102195d() {
        return this.f95066e;
    }

    /* renamed from: e */
    public C33691f m102196e() {
        return this.f95067f;
    }

    /* renamed from: f */
    public C33692g m102197f() {
        return this.f95068g;
    }

    /* renamed from: g */
    public int m102198g() {
        return this.f95071j;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f95062a.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        return this.f95062a.get(position);
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        View viewInflate;
        C24893f aVar;
        SSVideoPlayListBean sSVideoPlayListBean = this.f95062a.get(position);
        SSVideoLocalVideoBean sSVideoLocalVideoBeanM136374j = this.f95068g.m136374j(sSVideoPlayListBean.getStrVideoId());
        if (convertView == null) {
            aVar = new a(this.f95069h, sSVideoPlayListBean.getStrVideoId());
            viewInflate = this.f95064c.inflate(this.f95063b, (ViewGroup) null);
            aVar.f94621a = (TextView) viewInflate.findViewById(C25727R.id.tvNum);
            aVar.f94622b = (ProgressBar) viewInflate.findViewById(C25727R.id.pbDownloadSize);
            aVar.f94624d = (ImageView) viewInflate.findViewById(C25727R.id.ivDownloadArrow);
            viewInflate.setTag(aVar);
        } else {
            C24893f c24893f = (C24893f) convertView.getTag();
            if (!c24893f.m101739j().equals(sSVideoPlayListBean.getStrVideoId())) {
                this.f95066e.m101725t(c24893f.m101739j(), c24893f);
            }
            viewInflate = convertView;
            aVar = c24893f;
        }
        if (sSVideoLocalVideoBeanM136374j != null) {
            m102204m(sSVideoPlayListBean, sSVideoLocalVideoBeanM136374j, aVar, position);
        }
        aVar.f94621a.setText(sSVideoPlayListBean.getStrVideoFileName());
        return viewInflate;
    }

    /* renamed from: h */
    public String m102199h() {
        return this.f95069h;
    }

    /* renamed from: i */
    public int m102200i() {
        return this.f95065d;
    }

    /* renamed from: j */
    public boolean m102201j(int position) {
        Boolean bool = this.f95070i.get(Integer.valueOf(position));
        return bool != null && bool.booleanValue();
    }

    /* renamed from: k */
    public void m102202k(FileDownloadService.BinderC24884b mBinder) {
        this.f95066e = mBinder;
    }

    /* renamed from: l */
    public void m102203l(C33691f downloadDataDao) {
        this.f95067f = downloadDataDao;
    }

    /* renamed from: m */
    public void m102204m(SSVideoPlayListBean playListBean, SSVideoLocalVideoBean localVideoBean, C24893f downloadView, int position) {
        FileDownloadService.BinderC24884b binderC24884b;
        if (localVideoBean == null || localVideoBean.getDownloadStatus().intValue() == -1) {
            if (m102201j(position)) {
                downloadView.f94624d.setVisibility(0);
                downloadView.f94624d.setImageResource(C25727R.drawable.video_download_arrow);
            } else {
                downloadView.f94624d.setVisibility(8);
            }
            downloadView.f94622b.setProgress(0);
            downloadView.m101741o(-1);
            return;
        }
        downloadView.m101741o(localVideoBean.getDownloadStatus().intValue());
        if (localVideoBean.getDownloadStatus().intValue() == 0) {
            downloadView.f94624d.setVisibility(8);
            ProgressBar progressBar = downloadView.f94622b;
            progressBar.setProgress(progressBar.getMax());
            return;
        }
        if (localVideoBean.getDownloadStatus().intValue() == 1 && (binderC24884b = this.f95066e) != null && !binderC24884b.m101723r(localVideoBean.getVideoId())) {
            this.f95066e.m101726u(localVideoBean, downloadView);
        }
        int iM136360d = this.f95067f.m136360d(playListBean.getStrVideoId());
        int iIntValue = localVideoBean.getFileLength().intValue();
        if (iM136360d > -1 && iIntValue > -1) {
            FileDownloadService.BinderC24884b binderC24884b2 = this.f95066e;
            if (binderC24884b2 != null) {
                binderC24884b2.m101721k(playListBean.getStrVideoId(), downloadView);
            }
            downloadView.mo26083e(playListBean.getStrVideoId(), iM136360d, iIntValue);
        }
        downloadView.f94624d.setVisibility(0);
        if (downloadView.m101737h() == 1) {
            downloadView.f94624d.setImageResource(C25727R.drawable.video_downloading);
        } else if (downloadView.m101737h() == 2) {
            downloadView.f94624d.setImageResource(C25727R.drawable.video_download_pause);
        } else if (downloadView.m101737h() == 3) {
            downloadView.f94624d.setImageResource(C25727R.drawable.video_download_wait);
        }
    }

    /* renamed from: n */
    public void m102205n(C33692g localVideoDao) {
        this.f95068g = localVideoDao;
    }

    /* renamed from: o */
    public void m102206o(int position, boolean b11) {
        if (b11) {
            this.f95071j++;
        } else {
            this.f95071j--;
        }
        this.f95070i.put(Integer.valueOf(position), Boolean.valueOf(b11));
        notifyDataSetChanged();
    }

    /* renamed from: p */
    public void m102207p(String seriesId) {
        this.f95069h = seriesId;
    }

    /* renamed from: q */
    public void m102208q(int type) {
        this.f95065d = type;
    }

    public C24945o(Context context, List<SSVideoPlayListBean> list, int layout) {
        this.f95065d = 1;
        this.f95070i = new HashMap<>();
        this.f95071j = 0;
        this.f95062a = list;
        this.f95064c = LayoutInflater.from(context);
        this.f95063b = layout;
    }
}
