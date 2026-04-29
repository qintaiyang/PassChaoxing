package com.chaoxing.study.settings.log;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.widget.TopicGridView;
import com.chaoxing.study.settings.log.LogImage;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class LogImageAdapter implements TopicGridView.InterfaceC15991c {

    /* renamed from: a */
    public LayoutInflater f94517a;

    /* renamed from: b */
    public Context f94518b;

    /* renamed from: c */
    public List<LogImage> f94519c;

    /* renamed from: d */
    public InterfaceC24864b f94520d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum SELECT_TYPE {
        SELECT_TYPE_IMAGE,
        SELECT_TYPE_ADD
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.settings.log.LogImageAdapter$a */
    public class ViewOnClickListenerC24863a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f94521a;

        public ViewOnClickListenerC24863a(final int val$position) {
            this.f94521a = val$position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (LogImageAdapter.this.f94520d != null) {
                LogImageAdapter.this.f94520d.mo101655a(this.f94521a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.settings.log.LogImageAdapter$b */
    public interface InterfaceC24864b {
        /* renamed from: a */
        void mo101655a(int position);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.settings.log.LogImageAdapter$c */
    public class C24865c {

        /* renamed from: a */
        public ImageView f94523a;

        /* renamed from: b */
        public ImageView f94524b;

        /* renamed from: c */
        public View f94525c;

        public C24865c() {
        }
    }

    @Override // com.chaoxing.mobile.group.widget.TopicGridView.InterfaceC15991c
    /* renamed from: a */
    public View mo50708a(View contentView, final int position) {
        View viewInflate;
        C24865c c24865c;
        if (contentView == null) {
            c24865c = new C24865c();
            viewInflate = this.f94517a.inflate(C8207R.layout.item_activity_select_img, (ViewGroup) null);
            c24865c.f94523a = (ImageView) viewInflate.findViewById(C8207R.id.item_grid_image);
            c24865c.f94525c = viewInflate.findViewById(C8207R.id.ivDelete);
            c24865c.f94524b = (ImageView) viewInflate.findViewById(C8207R.id.iv_video);
            viewInflate.setTag(c24865c);
        } else {
            viewInflate = contentView;
            c24865c = (C24865c) contentView.getTag();
        }
        LogImage logImage = this.f94519c.get(position);
        if (logImage.getImageType() != LogImage.IMAGE_TYPE.TYPE_ADD.ordinal()) {
            c24865c.f94525c.setVisibility(0);
            m101653d(logImage, c24865c, position);
            return viewInflate;
        }
        c24865c.f94524b.setVisibility(8);
        c24865c.f94525c.setVisibility(8);
        c24865c.f94523a.setImageResource(C8207R.drawable.topic_img_add);
        return viewInflate;
    }

    /* renamed from: c */
    public LogImage m101652c(int position) {
        List<LogImage> list = this.f94519c;
        if (list != null) {
            return list.get(position);
        }
        return null;
    }

    /* renamed from: e */
    public void m101654e(InterfaceC24864b listener) {
        this.f94520d = listener;
    }

    @Override // com.chaoxing.mobile.group.widget.TopicGridView.InterfaceC15991c
    public int getCount() {
        List<LogImage> list = this.f94519c;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public LogImageAdapter(Context context, List<LogImage> imageItems) {
        this.f94518b = context;
        this.f94517a = LayoutInflater.from(context);
        this.f94519c = imageItems;
    }

    /* renamed from: d */
    public final void m101653d(LogImage imageItem, C24865c holder, int position) {
        if (imageItem.getImageType() == LogImage.IMAGE_TYPE.TYPE_VIDEO.ordinal()) {
            holder.f94524b.setVisibility(0);
        } else {
            holder.f94524b.setVisibility(8);
        }
        if (imageItem.getImageUri() != null) {
            ComponentCallbacks2C5403c.m17354E(this.f94518b).mo17509k(imageItem.getImageUri()).m17547m1(holder.f94523a);
        }
        holder.f94523a.setBackgroundResource(C8207R.drawable.ic_topic_image_border);
        holder.f94525c.setOnClickListener(new ViewOnClickListenerC24863a(position));
    }
}
