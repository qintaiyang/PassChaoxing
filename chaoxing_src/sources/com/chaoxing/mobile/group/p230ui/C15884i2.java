package com.chaoxing.mobile.group.p230ui;

import android.R;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import bw.C3030c;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.core.C6759c;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.Topic;
import com.chaoxing.mobile.group.TopicImage;
import com.chaoxing.mobile.group.ViewAttachment;
import com.chaoxing.mobile.group.branch.C14125v;
import com.chaoxing.mobile.mobileoa.approval.C17202j;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.fanzhou.C25727R;
import com.fanzhou.image.loader.C25836a;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.CircleImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import l30.C37317b;
import p1135yv.C41774a;
import p1135yv.C41775b;
import p1135yv.C41778e;
import p1135yv.C41783j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.group.ui.i2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C15884i2 extends ArrayAdapter<Topic> {

    /* renamed from: i */
    public static int f56079i = C8207R.layout.item_my_topic;

    /* renamed from: a */
    public Context f56080a;

    /* renamed from: b */
    public LayoutInflater f56081b;

    /* renamed from: c */
    public C25836a f56082c;

    /* renamed from: d */
    public List<String> f56083d;

    /* renamed from: e */
    public C41774a f56084e;

    /* renamed from: f */
    public j f56085f;

    /* renamed from: g */
    public C41778e f56086g;

    /* renamed from: h */
    public int f56087h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.i2$a */
    public class a extends C41783j {

        /* renamed from: a */
        public final /* synthetic */ String f56088a;

        /* renamed from: b */
        public final /* synthetic */ k f56089b;

        /* renamed from: c */
        public final /* synthetic */ String f56090c;

        public a(final String val$avatarUrl, final k val$viewHolder, final String val$avatarPath) {
            this.f56088a = val$avatarUrl;
            this.f56089b = val$viewHolder;
            this.f56090c = val$avatarPath;
        }

        @Override // p1135yv.C41783j, p1135yv.InterfaceC41779f
        public void onComplete(String imageUri, View view, Bitmap loadedImage) {
            if (loadedImage == null) {
                C15884i2.this.m61296g(this.f56089b.f56111a, this.f56088a, this.f56090c);
                return;
            }
            if ((this.f56088a + "").equals(this.f56089b.f56111a.getTag())) {
                this.f56089b.f56111a.setImageBitmap(loadedImage);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.i2$b */
    public class b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Topic f56092a;

        public b(final Topic val$item) {
            this.f56092a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C15884i2.this.f56085f != null) {
                C15884i2.this.f56085f.mo58818a(this.f56092a.getCreaterId());
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.i2$c */
    public class c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Topic f56094a;

        public c(final Topic val$item) {
            this.f56094a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C15884i2.this.f56085f != null) {
                C15884i2.this.f56085f.mo58818a(this.f56094a.getCreaterId());
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.i2$d */
    public class d implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Topic f56096a;

        public d(final Topic val$item) {
            this.f56096a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C15884i2.this.f56085f != null) {
                C15884i2.this.f56085f.mo58820c(this.f56096a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.i2$e */
    public class e implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Topic f56098a;

        public e(final Topic val$item) {
            this.f56098a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C15884i2.this.f56085f != null) {
                C15884i2.this.f56085f.mo58819b(this.f56098a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.i2$f */
    public class f implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Topic f56100a;

        public f(final Topic val$item) {
            this.f56100a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C14125v.m54296k(C15884i2.this.getContext(), this.f56100a.getCircle().getcId() + "", null, this.f56100a.getCircle().getcName());
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.i2$g */
    public class g extends C41783j {

        /* renamed from: a */
        public final /* synthetic */ ImageView f56102a;

        public g(final ImageView val$ivImage) {
            this.f56102a = val$ivImage;
        }

        @Override // p1135yv.C41783j, p1135yv.InterfaceC41779f
        public void onComplete(String imageUri, View view, Bitmap loadedImage) {
            if (loadedImage != null) {
                if ((this.f56102a.getTag() + "").equals(imageUri)) {
                    this.f56102a.setImageBitmap(loadedImage);
                    this.f56102a.setBackgroundResource(C8207R.drawable.ic_topic_image_border);
                    if (C15884i2.this.f56083d.contains(imageUri)) {
                        return;
                    }
                    C41775b.m169029a(this.f56102a, 500);
                    C15884i2.this.f56083d.add(imageUri);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.i2$h */
    public class h implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f56104a;

        /* renamed from: b */
        public final /* synthetic */ ArrayList f56105b;

        public h(final int val$finalI, final ArrayList val$imageUrlList) {
            this.f56104a = val$finalI;
            this.f56105b = val$imageUrlList;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C15884i2.this.m61301l(this.f56104a, this.f56105b);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.i2$i */
    public class i extends C41783j {

        /* renamed from: a */
        public final /* synthetic */ String f56107a;

        /* renamed from: b */
        public final /* synthetic */ ImageView f56108b;

        /* renamed from: c */
        public final /* synthetic */ String f56109c;

        public i(final String val$url, final ImageView val$ivAvatar, final String val$savePath) {
            this.f56107a = val$url;
            this.f56108b = val$ivAvatar;
            this.f56109c = val$savePath;
        }

        @Override // p1135yv.C41783j, p1135yv.InterfaceC41779f
        public void onComplete(String imageUri, View view, Bitmap loadedImage) {
            if (loadedImage != null) {
                if ((this.f56107a + "").equals(this.f56108b.getTag())) {
                    this.f56108b.setImageBitmap(loadedImage);
                }
                C26119y.m106935m0(loadedImage, this.f56109c);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.i2$j */
    public interface j {
        /* renamed from: a */
        void mo58818a(int uId);

        /* renamed from: b */
        void mo58819b(Topic topic);

        /* renamed from: c */
        void mo58820c(Topic topic);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.i2$k */
    public static class k {

        /* renamed from: a */
        public CircleImageView f56111a;

        /* renamed from: b */
        public TextView f56112b;

        /* renamed from: c */
        public TextView f56113c;

        /* renamed from: d */
        public TextView f56114d;

        /* renamed from: e */
        public TextView f56115e;

        /* renamed from: f */
        public TextView f56116f;

        /* renamed from: g */
        public RelativeLayout f56117g;

        /* renamed from: h */
        public ImageView f56118h;

        /* renamed from: i */
        public ImageView f56119i;

        /* renamed from: j */
        public ImageView f56120j;

        /* renamed from: k */
        public ImageView f56121k;

        /* renamed from: l */
        public RelativeLayout f56122l;

        /* renamed from: m */
        public ImageView f56123m;

        /* renamed from: n */
        public TextView f56124n;

        /* renamed from: o */
        public RelativeLayout f56125o;

        /* renamed from: p */
        public TextView f56126p;

        /* renamed from: q */
        public View f56127q;

        /* renamed from: r */
        public TextView f56128r;

        /* renamed from: s */
        public FrameLayout f56129s;

        /* renamed from: t */
        public ViewAttachment f56130t;
    }

    public C15884i2(Context context, List<Topic> objects) {
        super(context, f56079i, objects);
        this.f56082c = C25836a.m105597h();
        this.f56083d = Collections.synchronizedList(new LinkedList());
        this.f56081b = LayoutInflater.from(context);
        this.f56080a = context;
        this.f56086g = new C41778e(context.getResources().getInteger(C8207R.integer.avatar_width), this.f56080a.getResources().getInteger(C8207R.integer.avatar_height));
        this.f56087h = (int) ((C6515e.m23597b(C6515e.m23600e(context)).getWidth() - C6514d.m23592a(context, 64.0f)) / 3.0f);
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inPreferredConfig = Bitmap.Config.RGB_565;
        this.f56084e = new C41774a.b().m169018m(true).m169019n(false).m169020o(options).m169017l();
    }

    /* renamed from: f */
    public final void m61295f(ImageView ivImage) {
        if (ivImage == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = ivImage.getLayoutParams();
        int i11 = this.f56087h;
        layoutParams.width = i11;
        layoutParams.height = i11;
        ivImage.setLayoutParams(layoutParams);
        ivImage.setScaleType(ImageView.ScaleType.CENTER_CROP);
        ivImage.setVisibility(8);
        ivImage.setBackgroundResource(C8207R.drawable.ic_default_image);
        ivImage.setImageDrawable(new ColorDrawable(this.f56080a.getResources().getColor(R.color.transparent)));
        ivImage.setOnClickListener(null);
    }

    /* renamed from: g */
    public final void m61296g(final ImageView ivAvatar, final String url, final String savePath) {
        this.f56082c.m105606k(url, this.f56086g, this.f56084e, new i(url, ivAvatar, savePath), null);
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        k kVar;
        int measuredHeight;
        if (convertView == null) {
            convertView = this.f56081b.inflate(f56079i, (ViewGroup) null);
            kVar = new k();
            kVar.f56111a = (CircleImageView) convertView.findViewById(C8207R.id.ivAvatar);
            kVar.f56112b = (TextView) convertView.findViewById(C8207R.id.tvAuthor);
            kVar.f56113c = (TextView) convertView.findViewById(C8207R.id.tvPublishTime);
            kVar.f56114d = (TextView) convertView.findViewById(C8207R.id.tvOrganization);
            kVar.f56115e = (TextView) convertView.findViewById(C8207R.id.tvTitle);
            kVar.f56116f = (TextView) convertView.findViewById(C8207R.id.tvContent);
            kVar.f56117g = (RelativeLayout) convertView.findViewById(C8207R.id.rlImage);
            kVar.f56118h = (ImageView) convertView.findViewById(C8207R.id.ivImage0);
            kVar.f56119i = (ImageView) convertView.findViewById(C8207R.id.ivImage1);
            kVar.f56120j = (ImageView) convertView.findViewById(C8207R.id.ivImage2);
            kVar.f56121k = (ImageView) convertView.findViewById(C8207R.id.ivMore);
            kVar.f56122l = (RelativeLayout) convertView.findViewById(C8207R.id.rlPraise);
            kVar.f56123m = (ImageView) convertView.findViewById(C8207R.id.ivPraise);
            kVar.f56124n = (TextView) convertView.findViewById(C8207R.id.tvPraise);
            kVar.f56125o = (RelativeLayout) convertView.findViewById(C8207R.id.rlReply);
            kVar.f56126p = (TextView) convertView.findViewById(C8207R.id.tvReply);
            kVar.f56127q = convertView.findViewById(C8207R.id.rlLastReply);
            kVar.f56128r = (TextView) convertView.findViewById(C8207R.id.tvFrom);
            kVar.f56129s = (FrameLayout) convertView.findViewById(C8207R.id.flAttachment);
            kVar.f56130t = (ViewAttachment) convertView.findViewById(C8207R.id.viewAttachment);
            convertView.setTag(kVar);
        } else {
            kVar = (k) convertView.getTag();
        }
        kVar.f56117g.setVisibility(8);
        m61295f(kVar.f56118h);
        m61295f(kVar.f56119i);
        m61295f(kVar.f56120j);
        kVar.f56121k.setVisibility(8);
        Topic topic = (Topic) getItem(position);
        if (topic == null) {
            return convertView;
        }
        kVar.f56111a.setImageResource(C25727R.drawable.icon_user_head_portrait);
        String strM98171b = ImageUrlBuilder.m98169l(topic.getPhoto()).m98180k(120).m98171b();
        kVar.f56111a.setTag(strM98171b);
        if (!C26117w.m106865q(strM98171b)) {
            String strM4697f = C3030c.m4697f(strM98171b);
            File file = new File(strM4697f);
            if (file.exists()) {
                this.f56082c.m105606k(Uri.fromFile(file).toString(), this.f56086g, this.f56084e, new a(strM98171b, kVar, strM4697f), null);
            } else {
                m61296g(kVar.f56111a, strM98171b, strM4697f);
            }
        }
        kVar.f56111a.setOnClickListener(new b(topic));
        kVar.f56112b.setText(topic.getCreaterName());
        kVar.f56112b.setOnClickListener(new c(topic));
        kVar.f56115e.setMaxLines(4);
        kVar.f56115e.setText(topic.getTitle());
        kVar.f56116f.setMaxLines(4);
        kVar.f56116f.setText(topic.getContent());
        if (C26117w.m106865q(topic.getTitle())) {
            kVar.f56115e.setVisibility(8);
        } else {
            kVar.f56115e.setVisibility(0);
        }
        if (C26117w.m106865q(topic.getContent())) {
            kVar.f56116f.setVisibility(8);
        } else {
            kVar.f56116f.setVisibility(0);
        }
        if (topic.getContent_imgs() == null || topic.getContent_imgs().isEmpty()) {
            if (kVar.f56115e.getVisibility() == 0) {
                kVar.f56115e.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
                measuredHeight = (int) (kVar.f56115e.getMeasuredHeight() / C6514d.m23595d(this.f56080a, 18.0f));
            } else {
                measuredHeight = 0;
            }
            if (measuredHeight < 4) {
                kVar.f56116f.setMaxLines(4 - measuredHeight);
            } else {
                kVar.f56116f.setVisibility(8);
            }
        } else if (kVar.f56115e.getVisibility() == 0) {
            kVar.f56115e.setMaxLines(1);
            kVar.f56116f.setVisibility(8);
        } else {
            kVar.f56116f.setMaxLines(1);
        }
        kVar.f56122l.setVisibility(0);
        if (topic.isShowPraiseCount()) {
            kVar.f56124n.setText("" + topic.getS_praiseCount2());
        } else {
            kVar.f56124n.setText("");
        }
        kVar.f56125o.setVisibility(0);
        if (topic.getShowReplyPart() == 1) {
            kVar.f56126p.setText("" + topic.getS_replyCount2());
        } else {
            kVar.f56126p.setText("");
        }
        if (topic.getIsPraise() == 0) {
            kVar.f56123m.setImageResource(C8207R.drawable.ic_do_praise);
        } else {
            kVar.f56123m.setImageResource(C8207R.drawable.ic_do_praised);
        }
        kVar.f56122l.setOnClickListener(new d(topic));
        kVar.f56125o.setOnClickListener(new e(topic));
        kVar.f56114d.setText(topic.getCreaterFacility());
        m61299j(kVar, topic);
        kVar.f56128r.setText(topic.getCircle() != null ? topic.getCircle().getcName() : "");
        kVar.f56127q.setOnClickListener(new f(topic));
        m61298i(kVar, topic.getContent_imgs());
        m61297h(kVar, topic);
        return convertView;
    }

    /* renamed from: h */
    public final void m61297h(k viewHolder, Topic topic) {
        viewHolder.f56129s.setVisibility(8);
        viewHolder.f56130t.setVisibility(8);
        if (topic.getAttachment() == null || topic.getAttachment().isEmpty()) {
            return;
        }
        viewHolder.f56130t.mo38883c(topic.getAttachment().get(0), true);
        viewHolder.f56130t.setVisibility(0);
        viewHolder.f56129s.setVisibility(0);
    }

    /* renamed from: i */
    public final void m61298i(final k viewHolder, final List<TopicImage> imgData) {
        if (imgData == null || imgData.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<TopicImage> it = imgData.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getImgUrl());
        }
        int i11 = 0;
        while (i11 < imgData.size() && i11 < 3) {
            ImageView imageView = i11 == 0 ? viewHolder.f56118h : i11 == 1 ? viewHolder.f56119i : i11 == 2 ? viewHolder.f56120j : null;
            imageView.setTag(imgData.get(i11).getLitimg());
            if (!C26117w.m106865q(imgData.get(i11).getLitimg())) {
                this.f56082c.m105607l(imgData.get(i11).getLitimg(), new g(imageView));
            }
            imageView.setOnClickListener(new h(i11, arrayList));
            imageView.setVisibility(0);
            i11++;
        }
        viewHolder.f56117g.setVisibility(0);
        if (imgData.size() > 3) {
            viewHolder.f56121k.setVisibility(0);
        }
    }

    /* renamed from: k */
    public void m61300k(j topicItemListener) {
        this.f56085f = topicItemListener;
    }

    /* renamed from: l */
    public final void m61301l(int offset, ArrayList<String> imageUrlList) {
        TopicImageViewerActivity.m60132C5(this.f56080a, imageUrlList, offset);
    }

    /* renamed from: e */
    public final String m61294e(long time) {
        long jCurrentTimeMillis = System.currentTimeMillis() - time;
        if (jCurrentTimeMillis <= 60000) {
            return C6759c.m24570a().getString(C8207R.string.pcenter_replyme_Justnow);
        }
        if (jCurrentTimeMillis < 3600000) {
            return C6759c.m24570a().getString(C8207R.string.pcenter_replyme_minutesago);
        }
        if (jCurrentTimeMillis < 86400000) {
            if (jCurrentTimeMillis < 7200000 && jCurrentTimeMillis >= 3600000) {
                return C6759c.m24570a().getString(C8207R.string.comment_hrs_agaio);
            }
            return C6759c.m24570a().getString(C8207R.string.pcenter_replyme_hoursago);
        }
        if (new SimpleDateFormat(C17202j.f61501f).format(new Date()).toString().equals(new SimpleDateFormat(C17202j.f61501f).format(new Date(time)).toString())) {
            return new SimpleDateFormat(C17202j.f61500e).format(new Date(time)).toString();
        }
        return new SimpleDateFormat(C37317b.f137893b).format(new Date(time)).toString();
    }

    /* renamed from: j */
    public final void m61299j(k viewHolder, Topic item) {
        if (item.getUpdate_time() > 0) {
            viewHolder.f56113c.setText(m61294e(item.getCreate_time()));
            viewHolder.f56113c.setVisibility(0);
        } else {
            viewHolder.f56113c.setText("");
            viewHolder.f56113c.setVisibility(8);
        }
    }
}
