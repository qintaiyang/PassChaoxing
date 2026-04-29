package com.chaoxing.mobile.note.p238ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.util.SparseIntArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.C8280a;
import com.chaoxing.mobile.chat.util.SmileUtils;
import com.chaoxing.mobile.group.Reply4ReplyMe;
import com.chaoxing.mobile.group.ReplyMe;
import com.chaoxing.mobile.group.SubjectReplyMe;
import com.chaoxing.mobile.group.Topic4ReplyMe;
import com.chaoxing.mobile.group.TopicImage;
import com.chaoxing.mobile.group.User4AtMe;
import com.chaoxing.mobile.group.branch.C14125v;
import com.chaoxing.mobile.group.p230ui.TopicImageViewerActivity;
import com.chaoxing.mobile.notify.p239ui.NoticeListActivity;
import com.chaoxing.study.mine.C24702w;
import com.fanzhou.C25727R;
import com.fanzhou.common.PreviewConfig;
import com.fanzhou.util.C26109o;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.CircleImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.note.ui.f0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C18509f0 extends ArrayAdapter<ReplyMe> {

    /* renamed from: e */
    public static int f66736e = C8207R.layout.item_reply_me;

    /* renamed from: a */
    public Context f66737a;

    /* renamed from: b */
    public LayoutInflater f66738b;

    /* renamed from: c */
    public String f66739c;

    /* renamed from: d */
    public k f66740d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.f0$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ List f66741a;

        /* renamed from: b */
        public final /* synthetic */ int f66742b;

        public a(final List val$imgData, final int val$index) {
            this.f66741a = val$imgData;
            this.f66742b = val$index;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C18509f0.this.m72653g(this.f66741a, this.f66742b);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.f0$b */
    public class b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f66744a;

        public b(final int val$finalUid) {
            this.f66744a = val$finalUid;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C18509f0.this.m72654h(this.f66744a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.f0$c */
    public class c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f66746a;

        public c(final int val$finalUid) {
            this.f66746a = val$finalUid;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C18509f0.this.m72654h(this.f66746a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.f0$d */
    public class d implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ReplyMe f66748a;

        public d(final ReplyMe val$item) {
            this.f66748a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C18509f0.this.f66740d != null) {
                C18509f0.this.f66740d.m72666b(this.f66748a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.f0$e */
    public class e implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ReplyMe f66750a;

        public e(final ReplyMe val$item) {
            this.f66750a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C18509f0.this.f66740d != null) {
                C18509f0.this.f66740d.m72665a(this.f66750a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.f0$f */
    public class f implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ReplyMe f66752a;

        public f(final ReplyMe val$item) {
            this.f66752a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            int replyType = this.f66752a.getReplyType();
            if (replyType == 0) {
                replyType = 1;
            }
            if (replyType == 1) {
                C14125v.m54296k(C18509f0.this.getContext(), this.f66752a.getCircle().getcId() + "", null, this.f66752a.getCircle().getcName());
            } else if (replyType == 2) {
                Intent intent = new Intent(C18509f0.this.f66737a, (Class<?>) ShareNoteListActivity.class);
                intent.putExtra("noteBookCid", this.f66752a.getNotebook().getCid());
                intent.putExtra("noteBookName", this.f66752a.getNotebook().getName());
                if (!Activity.class.isInstance(C18509f0.this.f66737a)) {
                    intent.addFlags(268435456);
                }
                C18509f0.this.f66737a.startActivity(intent);
            } else if (replyType == 3) {
                Intent intent2 = new Intent(C18509f0.this.f66737a, (Class<?>) NoticeListActivity.class);
                if (!Activity.class.isInstance(C18509f0.this.f66737a)) {
                    intent2.addFlags(268435456);
                }
                C18509f0.this.f66737a.startActivity(intent2);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.f0$g */
    public class g implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ List f66754a;

        public g(final List val$replyImgs) {
            this.f66754a = val$replyImgs;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            C18509f0.this.m72653g(this.f66754a, 0);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.f0$h */
    public class h implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ List f66756a;

        public h(final List val$finalImages) {
            this.f66756a = val$finalImages;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            C18509f0.this.m72653g(this.f66756a, 0);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.f0$i */
    public class i implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ String f66758a;

        public i(final String val$cover) {
            this.f66758a = val$cover;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ArrayList arrayList = new ArrayList();
            TopicImage topicImage = new TopicImage();
            topicImage.setImgUrl(this.f66758a);
            arrayList.add(topicImage);
            C18509f0.this.m72653g(arrayList, 0);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.f0$j */
    public class j implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ReplyMe f66760a;

        public j(final ReplyMe val$item) {
            this.f66760a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C14125v.m54296k(C18509f0.this.getContext(), this.f66760a.getCircle().getcId() + "", null, this.f66760a.getCircle().getcName());
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.f0$k */
    public interface k {
        /* renamed from: a */
        void m72665a(ReplyMe replyMe);

        /* renamed from: b */
        void m72666b(ReplyMe replyMe);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.f0$l */
    public static class l {

        /* renamed from: a */
        public CircleImageView f66762a;

        /* renamed from: b */
        public TextView f66763b;

        /* renamed from: c */
        public TextView f66764c;

        /* renamed from: d */
        public TextView f66765d;

        /* renamed from: e */
        public RelativeLayout f66766e;

        /* renamed from: f */
        public TextView f66767f;

        /* renamed from: g */
        public TextView f66768g;

        /* renamed from: h */
        public RelativeLayout f66769h;

        /* renamed from: i */
        public RelativeLayout f66770i;

        /* renamed from: j */
        public TextView f66771j;

        /* renamed from: k */
        public RelativeLayout f66772k;

        /* renamed from: l */
        public ImageView f66773l;

        /* renamed from: m */
        public TextView f66774m;

        /* renamed from: n */
        public TextView f66775n;

        /* renamed from: o */
        public RelativeLayout f66776o;

        /* renamed from: p */
        public TextView f66777p;

        /* renamed from: q */
        public ImageView f66778q;

        /* renamed from: r */
        public ImageView f66779r;

        /* renamed from: s */
        public ImageView f66780s;

        /* renamed from: t */
        public ImageView f66781t;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        l lVar;
        String creater_name;
        String logo;
        int creater_id;
        if (convertView == null) {
            convertView = this.f66738b.inflate(f66736e, (ViewGroup) null);
            lVar = new l();
            lVar.f66762a = (CircleImageView) convertView.findViewById(C8207R.id.ivAvatar);
            lVar.f66763b = (TextView) convertView.findViewById(C8207R.id.tvAuthor);
            lVar.f66764c = (TextView) convertView.findViewById(C8207R.id.tvPublishTime);
            lVar.f66765d = (TextView) convertView.findViewById(C8207R.id.tvOrganization);
            lVar.f66766e = (RelativeLayout) convertView.findViewById(C8207R.id.rlAtMe);
            lVar.f66767f = (TextView) convertView.findViewById(C8207R.id.tvAtContent);
            lVar.f66769h = (RelativeLayout) convertView.findViewById(C8207R.id.rlAtImage);
            lVar.f66770i = (RelativeLayout) convertView.findViewById(C8207R.id.rlReply);
            lVar.f66771j = (TextView) convertView.findViewById(C8207R.id.tvReplyContent);
            lVar.f66772k = (RelativeLayout) convertView.findViewById(C8207R.id.rlReplyImage);
            lVar.f66773l = (ImageView) convertView.findViewById(C8207R.id.ivReplyImage);
            lVar.f66774m = (TextView) convertView.findViewById(C8207R.id.tvReplyImageAuth);
            lVar.f66775n = (TextView) convertView.findViewById(C8207R.id.tvGroup);
            lVar.f66776o = (RelativeLayout) convertView.findViewById(C8207R.id.rlReadStatus);
            lVar.f66777p = (TextView) convertView.findViewById(C8207R.id.tvAtFrom);
            lVar.f66768g = (TextView) convertView.findViewById(C8207R.id.tvAtTitle);
            lVar.f66778q = (ImageView) convertView.findViewById(C8207R.id.ivImage0);
            lVar.f66779r = (ImageView) convertView.findViewById(C8207R.id.ivImage1);
            lVar.f66780s = (ImageView) convertView.findViewById(C8207R.id.ivImage2);
            lVar.f66781t = (ImageView) convertView.findViewById(C8207R.id.ivMore);
            convertView.setTag(lVar);
        } else {
            lVar = (l) convertView.getTag();
        }
        lVar.f66777p.setVisibility(8);
        ReplyMe replyMe = (ReplyMe) getItem(position);
        lVar.f66776o.setVisibility(8);
        int replyType = replyMe.getReplyType();
        if (replyType == 0) {
            replyType = 1;
        }
        if (replyType == 1) {
            creater_id = replyMe.getReplyUid();
            logo = replyMe.getLogo();
            creater_name = replyMe.getReplyName();
        } else if (replyType == 2 || replyType == 3) {
            creater_id = replyMe.getCreater_id();
            logo = replyMe.getPhoto();
            creater_name = replyMe.getCreater_name();
        } else if (replyType == 4) {
            creater_id = replyMe.getReplyUid();
            logo = replyMe.getLogo();
            creater_name = replyMe.getReplyName();
        } else if (replyType == 5) {
            creater_id = replyMe.getCreater_id();
            logo = replyMe.getLogo();
            creater_name = replyMe.getCreater_name();
        } else {
            creater_name = "";
            logo = null;
            creater_id = 0;
        }
        C26119y.m106942q(this.f66737a, logo, lVar.f66762a, C25727R.drawable.icon_user_head_portrait);
        lVar.f66762a.setOnClickListener(new b(creater_id));
        lVar.f66763b.setText(creater_name);
        lVar.f66763b.setOnClickListener(new c(creater_id));
        lVar.f66765d.setText(replyMe.getCreaterFacility());
        if (C26117w.m106852d("超星集团", replyMe.getCreaterFacility())) {
            lVar.f66765d.setVisibility(8);
        } else {
            lVar.f66765d.setVisibility(0);
        }
        if (replyType == 4) {
            lVar.f66764c.setText(C26119y.m106916d(replyMe.getTopic().getCreate_time()));
        } else {
            lVar.f66764c.setText(C26119y.m106916d(replyMe.getCreate_time()));
        }
        lVar.f66768g.setVisibility(8);
        if (replyType == 4) {
            m72664s(lVar, replyMe);
        } else if (replyType == 5) {
            m72655j(lVar, replyMe);
            m72663r(lVar, replyMe);
        } else {
            m72655j(lVar, replyMe);
            m72660o(lVar, replyMe);
        }
        lVar.f66770i.setOnClickListener(null);
        if (replyType == 5) {
            lVar.f66770i.setOnClickListener(new d(replyMe));
            return convertView;
        }
        m72656k(lVar, replyMe);
        lVar.f66770i.setOnClickListener(new e(replyMe));
        return convertView;
    }

    public C18509f0(Context context, List<ReplyMe> replyMeList) {
        super(context, f66736e, replyMeList);
        this.f66737a = context;
        this.f66738b = LayoutInflater.from(context);
    }

    /* renamed from: i */
    public static List<Integer> m72650i(String text, String key, int fromIndex, List<Integer> result) {
        String upperCase = key.replaceAll(" ", "").toUpperCase();
        String upperCase2 = text.toUpperCase();
        int iIndexOf = upperCase2.indexOf(upperCase, fromIndex);
        if (iIndexOf >= 0) {
            result.add(Integer.valueOf(iIndexOf));
        }
        return (iIndexOf < 0 || iIndexOf == text.length() + (-1)) ? result : m72650i(upperCase2, upperCase, iIndexOf + 1, result);
    }

    /* renamed from: f */
    public final SpannableString m72652f(String text, String lightText, SpannableString span) {
        if (text == null) {
            text = "";
        }
        if (!C26117w.m106865q(lightText)) {
            String upperCase = lightText.toUpperCase();
            String upperCase2 = text.toUpperCase();
            ArrayList<Integer> arrayList = new ArrayList();
            m72650i(upperCase2, upperCase, 0, arrayList);
            for (Integer num : arrayList) {
                span.setSpan(new ForegroundColorSpan(Color.parseColor("#FF0066CC")), num.intValue(), num.intValue() + upperCase.length(), 33);
            }
        }
        return span;
    }

    /* renamed from: g */
    public final void m72653g(List<TopicImage> imageList, int offset) {
        if (imageList == null || imageList.isEmpty()) {
            return;
        }
        for (TopicImage topicImage : imageList) {
            PreviewConfig previewConfig = new PreviewConfig();
            previewConfig.setEdit(1);
            previewConfig.setShowOpt(1);
            topicImage.setConfig(previewConfig);
        }
        TopicImageViewerActivity.m60135G5(this.f66737a, imageList, offset, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0071  */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m72656k(l viewHolder, final ReplyMe item) {
        String name;
        String str = this.f66737a.getString(C8207R.string.pcenter_replyme_from) + " ";
        int replyType = item.getReplyType();
        if (replyType == 0) {
            replyType = 1;
        }
        viewHolder.f66775n.setVisibility(0);
        if (replyType == 1) {
            if (item.getCircle() != null) {
                name = item.getCircle().getcName();
                if (C26117w.m106867s(name) && item.getBizType() == 1) {
                    viewHolder.f66775n.setVisibility(8);
                    return;
                }
            } else {
                name = "";
            }
        } else if (replyType == 2) {
            if (item.getNotebook() != null) {
                name = item.getNotebook().getName();
            }
        } else if (replyType == 3) {
            name = "通知";
        } else if (replyType == 4) {
            name = item.getCircle().getcName();
        }
        if (name == null) {
            name = "未知来源";
        }
        SpannableString spannableString = new SpannableString(str + name);
        spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FF999999")), 0, str.length(), 33);
        spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FF0066CC")), str.length(), spannableString.length(), 33);
        viewHolder.f66775n.setText(spannableString);
        viewHolder.f66775n.setOnClickListener(new f(item));
    }

    /* renamed from: l */
    public final void m72657l(final l viewHolder, final List<TopicImage> imgData) {
        viewHolder.f66778q.setVisibility(8);
        viewHolder.f66779r.setVisibility(8);
        viewHolder.f66780s.setVisibility(8);
        viewHolder.f66781t.setVisibility(8);
        if (imgData == null || imgData.isEmpty()) {
            viewHolder.f66769h.setVisibility(8);
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (TopicImage topicImage : imgData) {
            if (topicImage != null) {
                arrayList.add(topicImage.getImgUrl());
            }
        }
        int i11 = 0;
        while (i11 < imgData.size() && i11 < 3) {
            ImageView imageView = i11 == 0 ? viewHolder.f66778q : i11 == 1 ? viewHolder.f66779r : i11 == 2 ? viewHolder.f66780s : null;
            int width = (int) ((C6515e.m23597b(C6515e.m23600e(this.f66737a)).getWidth() - C6514d.m23592a(this.f66737a, 60.0f)) / 3.0f);
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            layoutParams.width = width;
            layoutParams.height = width;
            imageView.setLayoutParams(layoutParams);
            C26119y.m106942q(this.f66737a, imgData.get(i11).getLitimg(), imageView, C8207R.drawable.ic_default_image);
            imageView.setOnClickListener(new a(imgData, i11));
            imageView.setVisibility(0);
            i11++;
        }
        viewHolder.f66769h.setVisibility(0);
        if (imgData.size() > 3) {
            viewHolder.f66781t.setVisibility(0);
        }
    }

    /* renamed from: n */
    public void m72659n(k itemClickListener) {
        this.f66740d = itemClickListener;
    }

    /* renamed from: o */
    public final void m72660o(l viewHolder, final ReplyMe item) {
        String creater_name;
        String content;
        List<TopicImage> img_data;
        String title;
        String creater_name2;
        List<TopicImage> img_data2;
        int replyType = item.getReplyType();
        if (replyType == 0) {
            replyType = 1;
        }
        Reply4ReplyMe reply = item.getReply();
        if (reply != null) {
            if (replyType == 1) {
                creater_name = reply.getName();
                content = reply.getrContent();
            } else if (replyType == 2 || replyType == 3) {
                creater_name = reply.getCreater_name();
                content = reply.getContent();
            } else {
                creater_name = "";
                content = creater_name;
            }
            img_data = reply.getImg_data();
        } else {
            creater_name = "";
            content = creater_name;
            img_data = null;
        }
        if (C26117w.m106867s(creater_name)) {
            int replyType2 = item.getReplyType();
            if (replyType2 == 0) {
                replyType2 = 1;
            }
            if (replyType2 == 1) {
                item.getTopic().getCreater_id();
                title = item.getTopic().gettTitle();
                if (C26117w.m106867s(title)) {
                    title = item.getTopic().getContent();
                }
                creater_name2 = item.getTopic().getName();
                img_data2 = item.getTopic().getImg_data();
            } else {
                if (replyType2 == 2) {
                    item.getNote().getCreater_id();
                    title = item.getNote().getTitle();
                    if (C26117w.m106867s(title)) {
                        title = item.getNote().getContent();
                    }
                    creater_name2 = item.getNote().getCreater_name();
                } else if (replyType2 == 3) {
                    item.getNotice().getCreater_id();
                    title = item.getNotice().getTitle();
                    if (C26117w.m106865q(title)) {
                        title = item.getNotice().getContent();
                    }
                    creater_name2 = item.getNotice().getCreater_name();
                } else {
                    title = "";
                    creater_name2 = title;
                }
                img_data2 = null;
            }
            if (C26117w.m106867s(title)) {
                viewHolder.f66771j.setVisibility(8);
            } else {
                String str = creater_name2 == null ? "" : creater_name2;
                String str2 = str + ("：" + title);
                SpannableString spannableString = new SpannableString(str2);
                spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FF0066CC")), 0, str.length(), 33);
                spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FF666666")), str.length(), str2.length(), 33);
                viewHolder.f66771j.setText(SmileUtils.getSmiledText(this.f66737a, C26117w.m106862n(spannableString, this.f66739c, Color.parseColor("#FFFF0000"))));
                viewHolder.f66771j.setVisibility(0);
            }
            if (img_data2 == null || img_data2.isEmpty()) {
                viewHolder.f66772k.setVisibility(8);
                viewHolder.f66774m.setVisibility(8);
            } else {
                C26119y.m106942q(this.f66737a, img_data2.get(0).getLitimg(), viewHolder.f66773l, C8207R.drawable.bg_img_default);
                String str3 = creater_name2 == null ? "" : creater_name2;
                String str4 = str3 + "的图片";
                SpannableString spannableString2 = new SpannableString(str4);
                spannableString2.setSpan(new ForegroundColorSpan(Color.parseColor("#FF0066CC")), 0, str3.length(), 33);
                spannableString2.setSpan(new ForegroundColorSpan(Color.parseColor("#FF666666")), str3.length(), str4.length(), 33);
                viewHolder.f66772k.setVisibility(0);
                viewHolder.f66774m.setText(spannableString2);
                if (viewHolder.f66771j.getVisibility() == 8) {
                    viewHolder.f66774m.setVisibility(0);
                } else {
                    viewHolder.f66774m.setVisibility(8);
                }
                viewHolder.f66773l.setOnClickListener(new h(img_data2));
            }
            if (viewHolder.f66771j.getVisibility() == 8 && viewHolder.f66772k.getVisibility() == 8) {
                m72661p(creater_name2 != null ? creater_name2 : "", "：[附件]", viewHolder, false);
            }
        } else {
            if (!C26117w.m106867s(content)) {
                m72661p(creater_name, "：" + content, viewHolder, true);
            } else if (reply.getrAttachment() == null || reply.getrAttachment().isEmpty()) {
                viewHolder.f66771j.setVisibility(8);
            } else {
                List<Attachment> list = reply.getrAttachment();
                m72661p(creater_name, "：[" + C8280a.m31748c(list.get(list.size() - 1)) + "]", viewHolder, false);
            }
            if (img_data == null || img_data.isEmpty()) {
                viewHolder.f66772k.setVisibility(8);
                viewHolder.f66774m.setVisibility(8);
            } else {
                TopicImage topicImage = img_data.get(0);
                viewHolder.f66772k.setVisibility(0);
                C26119y.m106942q(this.f66737a, topicImage.getLitimg(), viewHolder.f66773l, C8207R.drawable.bg_img_default);
                String str5 = creater_name != null ? creater_name : "";
                String str6 = str5 + "的图片";
                SpannableString spannableString3 = new SpannableString(str6);
                spannableString3.setSpan(new ForegroundColorSpan(Color.parseColor("#FF0066CC")), 0, str5.length(), 33);
                spannableString3.setSpan(new ForegroundColorSpan(Color.parseColor("#FF666666")), str5.length(), str6.length(), 33);
                viewHolder.f66774m.setText(spannableString3);
                if (viewHolder.f66771j.getVisibility() == 8) {
                    viewHolder.f66774m.setVisibility(0);
                } else {
                    viewHolder.f66774m.setVisibility(8);
                }
                viewHolder.f66773l.setOnClickListener(new g(img_data));
            }
        }
        viewHolder.f66770i.setVisibility(0);
    }

    /* renamed from: p */
    public final void m72661p(String text1, String text2, l viewHolder, boolean isNeedHightLight) {
        String str = text1 + text2;
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FF0066CC")), 0, text1.length(), 33);
        spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FF666666")), text1.length(), str.length(), 33);
        if (isNeedHightLight) {
            spannableString = C26117w.m106862n(spannableString, this.f66739c, Color.parseColor("#FFFF0000"));
        }
        viewHolder.f66771j.setText(SmileUtils.getSmiledText(this.f66737a, spannableString));
        viewHolder.f66771j.setVisibility(0);
    }

    /* renamed from: q */
    public void m72662q(String searchContent) {
        this.f66739c = searchContent;
    }

    /* renamed from: s */
    public final void m72664s(l viewHolder, final ReplyMe item) {
        String name;
        String content;
        String str;
        List<TopicImage> content_imgs;
        String str2;
        Topic4ReplyMe topic = item.getTopic();
        String str3 = null;
        if (topic != null) {
            name = topic.getName();
            content = topic.getContent();
            content_imgs = topic.getContent_imgs();
            str = topic.gettTitle();
        } else {
            name = "";
            content = name;
            str = content;
            content_imgs = null;
        }
        if (C26117w.m106867s(name)) {
            List<TopicImage> content_imgs2 = item.getTopic().getContent_imgs();
            String content2 = item.getTopic().gettTitle();
            if (C26117w.m106865q(content2)) {
                content2 = item.getTopic().getContent();
            }
            String name2 = item.getTopic().getName();
            if (C26117w.m106867s(content2)) {
                viewHolder.f66767f.setVisibility(8);
            } else {
                if (content_imgs2 == null || content_imgs2.isEmpty()) {
                    viewHolder.f66767f.setMaxLines(3);
                } else {
                    viewHolder.f66767f.setMaxLines(2);
                }
                String str4 = name2 != null ? name2 : "";
                String str5 = str4 + ("：" + content2);
                SpannableString spannableString = new SpannableString(str5);
                spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FF0066CC")), 0, str4.length(), 33);
                spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FF666666")), str4.length(), str5.length(), 33);
                viewHolder.f66767f.setText(SmileUtils.getSmiledText(this.f66737a, C26117w.m106862n(spannableString, this.f66739c, Color.parseColor("#FFFF0000"))));
                viewHolder.f66767f.setVisibility(0);
            }
            m72657l(viewHolder, content_imgs2);
            if (viewHolder.f66767f.getVisibility() == 8 && viewHolder.f66769h.getVisibility() == 8) {
                if (item.getReplyType() == 4) {
                    String name3 = item.getTopic().getName();
                    str3 = name3 + Constants.COLON_SEPARATOR + item.getTopic().gettTitle();
                    str2 = name3;
                } else {
                    str2 = null;
                }
                SpannableString spannableString2 = new SpannableString(str3);
                spannableString2.setSpan(new ForegroundColorSpan(Color.parseColor("#FF0066CC")), 0, str2.length(), 33);
                spannableString2.setSpan(new ForegroundColorSpan(Color.parseColor("#FF666666")), str2.length(), str3.length(), 33);
                viewHolder.f66767f.setText(SmileUtils.getSmiledText(this.f66737a, spannableString2));
                viewHolder.f66767f.setVisibility(0);
            }
        } else {
            if (C26117w.m106865q(content)) {
                viewHolder.f66767f.setVisibility(8);
            } else {
                m72651e(content, viewHolder.f66767f);
                viewHolder.f66767f.setVisibility(0);
                if (topic.getContent_imgs() == null || topic.getContent_imgs().isEmpty()) {
                    viewHolder.f66767f.setMaxLines(3);
                } else {
                    viewHolder.f66767f.setMaxLines(2);
                }
            }
            if (C26117w.m106865q(str)) {
                viewHolder.f66768g.setVisibility(8);
            } else {
                viewHolder.f66768g.setVisibility(0);
                m72651e(str, viewHolder.f66768g);
            }
            m72657l(viewHolder, content_imgs);
        }
        viewHolder.f66777p.setVisibility(0);
        SpannableString spannableString3 = new SpannableString("来自 " + item.getCircle().getcName());
        spannableString3.setSpan(new ForegroundColorSpan(Color.parseColor("#FF999999")), 0, 3, 33);
        spannableString3.setSpan(new ForegroundColorSpan(Color.parseColor("#FF0066CC")), 3, spannableString3.length(), 33);
        viewHolder.f66777p.setText(spannableString3);
        viewHolder.f66777p.setOnClickListener(new j(item));
        viewHolder.f66770i.setVisibility(8);
    }

    /* renamed from: e */
    public final void m72651e(String content, TextView tvContent) {
        SparseIntArray sparseIntArrayM106688h = C26109o.m106688h(content);
        SpannableString spannableString = new SpannableString(content);
        spannableString.setSpan(null, 0, content.length(), 33);
        if (sparseIntArrayM106688h != null && sparseIntArrayM106688h.size() > 0) {
            for (int i11 = 0; i11 < sparseIntArrayM106688h.size(); i11++) {
                int iKeyAt = sparseIntArrayM106688h.keyAt(i11);
                spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FF0066CC")), iKeyAt, sparseIntArrayM106688h.get(iKeyAt), 33);
            }
        }
        tvContent.setText(SmileUtils.getSmiledText(this.f66737a, spannableString));
    }

    /* renamed from: h */
    public final void m72654h(int uId) {
        getContext().startActivity(C24702w.m101055b(getContext(), null, uId + ""));
    }

    /* renamed from: j */
    public final void m72655j(l viewHolder, final ReplyMe item) {
        String content;
        int replyType = item.getReplyType();
        if (replyType == 0) {
            replyType = 1;
        }
        if (replyType == 1) {
            content = item.getReplyCon();
        } else if (replyType != 2 && replyType != 3 && replyType != 5) {
            content = "";
        } else {
            content = item.getContent();
        }
        if (C26117w.m106867s(content)) {
            List<Attachment> replyAttachment = item.getReplyAttachment();
            if (replyAttachment != null && !replyAttachment.isEmpty()) {
                String strM31748c = C8280a.m31748c(replyAttachment.get(replyAttachment.size() - 1));
                viewHolder.f66767f.setText("[" + strM31748c + "]");
            } else {
                viewHolder.f66767f.setText("");
                viewHolder.f66767f.setVisibility(8);
            }
        } else {
            SpannableString spannableString = new SpannableString(content);
            spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FF333333")), 0, content.length(), 33);
            List<User4AtMe> users = item.getUsers();
            item.getType();
            if (users != null && !users.isEmpty()) {
                Iterator<User4AtMe> it = users.iterator();
                while (it.hasNext()) {
                    spannableString = m72652f(content, "@" + it.next().getName(), spannableString);
                }
            }
            viewHolder.f66767f.setText(SmileUtils.getSmiledText(this.f66737a, C26117w.m106862n(spannableString, this.f66739c, Color.parseColor("#FFFF0000"))));
            if (item.getImg_data() != null && !item.getImg_data().isEmpty()) {
                viewHolder.f66767f.setMaxLines(2);
            } else {
                viewHolder.f66767f.setMaxLines(3);
            }
            viewHolder.f66767f.setVisibility(0);
        }
        m72657l(viewHolder, item.getImg_data());
    }

    /* renamed from: m */
    public final void m72658m(l viewHolder, ReplyMe item) {
        if (item.getIsRead() == 1) {
            viewHolder.f66776o.setVisibility(8);
        } else {
            viewHolder.f66776o.setVisibility(0);
        }
    }

    /* renamed from: r */
    public final void m72663r(l viewHolder, final ReplyMe item) {
        SubjectReplyMe special = item.getSpecial();
        if (special == null) {
            viewHolder.f66770i.setVisibility(8);
            return;
        }
        viewHolder.f66773l.setOnClickListener(null);
        String courseName = special.getCourseName();
        String author = special.getAuthor();
        String cover = special.getCover();
        if (C26117w.m106867s(courseName)) {
            viewHolder.f66771j.setVisibility(8);
        } else {
            viewHolder.f66771j.setText(SmileUtils.getSmiledText(this.f66737a, courseName));
            viewHolder.f66771j.setVisibility(0);
        }
        if (C26117w.m106865q(author)) {
            viewHolder.f66775n.setVisibility(8);
        } else {
            viewHolder.f66775n.setText(author);
            viewHolder.f66775n.setVisibility(0);
        }
        if (C26117w.m106865q(cover)) {
            viewHolder.f66773l.setImageResource(C8207R.drawable.bg_img_default);
            viewHolder.f66774m.setVisibility(8);
        } else {
            C26119y.m106942q(this.f66737a, cover, viewHolder.f66773l, C8207R.drawable.bg_img_default);
            viewHolder.f66773l.setOnClickListener(new i(cover));
        }
        viewHolder.f66772k.setVisibility(0);
        viewHolder.f66773l.setVisibility(0);
        viewHolder.f66770i.setVisibility(0);
    }
}
