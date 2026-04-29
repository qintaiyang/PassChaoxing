package com.chaoxing.mobile.fanya.p229ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.course.bean.DiscussImage;
import com.chaoxing.mobile.group.widget.TopicGridView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TopicDiscussionImageAdapter implements TopicGridView.InterfaceC15991c {

    /* renamed from: a */
    public LayoutInflater f45058a;

    /* renamed from: b */
    public Context f45059b;

    /* renamed from: c */
    public List<DiscussImage> f45060c;

    /* renamed from: d */
    public InterfaceC13147b f45061d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum SELECT_TYPE {
        SELECT_TYPE_IMAGE,
        SELECT_TYPE_ADD
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.TopicDiscussionImageAdapter$a */
    public class ViewOnClickListenerC13146a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f45062a;

        public ViewOnClickListenerC13146a(final int val$position) {
            this.f45062a = val$position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (TopicDiscussionImageAdapter.this.f45061d != null) {
                TopicDiscussionImageAdapter.this.f45061d.mo49207a(this.f45062a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TopicDiscussionImageAdapter$b */
    public interface InterfaceC13147b {
        /* renamed from: a */
        void mo49207a(int position);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TopicDiscussionImageAdapter$c */
    public class C13148c {

        /* renamed from: a */
        public ImageView f45064a;

        /* renamed from: b */
        public View f45065b;

        public C13148c() {
        }
    }

    @Override // com.chaoxing.mobile.group.widget.TopicGridView.InterfaceC15991c
    /* renamed from: a */
    public View mo50708a(View contentView, final int position) {
        View viewInflate;
        C13148c c13148c;
        if (contentView == null) {
            c13148c = new C13148c();
            viewInflate = this.f45058a.inflate(C8207R.layout.item_activity_select_img, (ViewGroup) null);
            c13148c.f45064a = (ImageView) viewInflate.findViewById(C8207R.id.item_grid_image);
            c13148c.f45065b = viewInflate.findViewById(C8207R.id.ivDelete);
            viewInflate.setTag(c13148c);
        } else {
            viewInflate = contentView;
            c13148c = (C13148c) contentView.getTag();
        }
        DiscussImage discussImage = this.f45060c.get(position);
        if (discussImage.getSelectType() == SELECT_TYPE.SELECT_TYPE_ADD.ordinal()) {
            c13148c.f45065b.setVisibility(8);
            c13148c.f45064a.setImageResource(C8207R.drawable.topic_img_add);
            return viewInflate;
        }
        c13148c.f45065b.setVisibility(0);
        m50710d(discussImage, c13148c, position);
        return viewInflate;
    }

    /* renamed from: c */
    public DiscussImage m50709c(int position) {
        List<DiscussImage> list = this.f45060c;
        if (list != null) {
            return list.get(position);
        }
        return null;
    }

    /* renamed from: e */
    public void m50711e(InterfaceC13147b listener) {
        this.f45061d = listener;
    }

    @Override // com.chaoxing.mobile.group.widget.TopicGridView.InterfaceC15991c
    public int getCount() {
        List<DiscussImage> list = this.f45060c;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public TopicDiscussionImageAdapter(Context context, List<DiscussImage> imageItems) {
        this.f45059b = context;
        this.f45058a = LayoutInflater.from(context);
        this.f45060c = imageItems;
    }

    /* renamed from: d */
    public final void m50710d(DiscussImage imageItem, C13148c holder, int position) {
        if (C33960f.m137137m(imageItem.getImageUrl())) {
            ComponentCallbacks2C5403c.m17354E(this.f45059b).load(imageItem.getImageUrl()).m17547m1(holder.f45064a);
        } else if (imageItem.getUri() != null) {
            ComponentCallbacks2C5403c.m17354E(this.f45059b).mo17509k(imageItem.getUri()).m17547m1(holder.f45064a);
        }
        holder.f45064a.setBackgroundResource(C8207R.drawable.ic_topic_image_border);
        holder.f45065b.setOnClickListener(new ViewOnClickListenerC13146a(position));
    }
}
