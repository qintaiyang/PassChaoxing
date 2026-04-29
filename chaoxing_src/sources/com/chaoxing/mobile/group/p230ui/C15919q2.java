package com.chaoxing.mobile.group.p230ui;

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
import com.chaoxing.mobile.note.p238ui.ShareNoteListActivity;
import com.chaoxing.mobile.notify.p239ui.NoticeListActivity;
import com.chaoxing.study.mine.C24702w;
import com.fanzhou.C25727R;
import com.fanzhou.common.PreviewConfig;
import com.fanzhou.image.loader.C25836a;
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
/* renamed from: com.chaoxing.mobile.group.ui.q2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C15919q2 extends ArrayAdapter<ReplyMe> {

    /* renamed from: f */
    public static int f56526f = C8207R.layout.item_reply_me;

    /* renamed from: a */
    public Context f56527a;

    /* renamed from: b */
    public C25836a f56528b;

    /* renamed from: c */
    public LayoutInflater f56529c;

    /* renamed from: d */
    public String f56530d;

    /* renamed from: e */
    public j f56531e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.q2$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f56532a;

        public a(final int val$finalUid) {
            this.f56532a = val$finalUid;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C15919q2.this.m61471h(this.f56532a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.q2$b */
    public class b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f56534a;

        public b(final int val$finalUid) {
            this.f56534a = val$finalUid;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C15919q2.this.m61471h(this.f56534a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.q2$c */
    public class c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ReplyMe f56536a;

        public c(final ReplyMe val$item) {
            this.f56536a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C15919q2.this.f56531e != null) {
                C15919q2.this.f56531e.m61483b(this.f56536a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.q2$d */
    public class d implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ReplyMe f56538a;

        public d(final ReplyMe val$item) {
            this.f56538a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C15919q2.this.f56531e != null) {
                C15919q2.this.f56531e.m61482a(this.f56538a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.q2$e */
    public class e implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ReplyMe f56540a;

        public e(final ReplyMe val$item) {
            this.f56540a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            int replyType = this.f56540a.getReplyType();
            if (replyType == 0) {
                replyType = 1;
            }
            if (replyType == 1) {
                C14125v.m54296k(C15919q2.this.getContext(), this.f56540a.getCircle().getcId() + "", null, this.f56540a.getCircle().getcName());
            } else if (replyType == 2) {
                Intent intent = new Intent(C15919q2.this.f56527a, (Class<?>) ShareNoteListActivity.class);
                intent.putExtra("noteBookCid", this.f56540a.getNotebook().getCid());
                intent.putExtra("noteBookName", this.f56540a.getNotebook().getName());
                if (!Activity.class.isInstance(C15919q2.this.f56527a)) {
                    intent.addFlags(268435456);
                }
                C15919q2.this.f56527a.startActivity(intent);
            } else if (replyType == 3) {
                Intent intent2 = new Intent(C15919q2.this.f56527a, (Class<?>) NoticeListActivity.class);
                if (!Activity.class.isInstance(C15919q2.this.f56527a)) {
                    intent2.addFlags(268435456);
                }
                C15919q2.this.f56527a.startActivity(intent2);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.q2$f */
    public class f implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ List f56542a;

        public f(final List val$replyImgs) {
            this.f56542a = val$replyImgs;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            C15919q2.this.m61470g(this.f56542a, 0);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.q2$g */
    public class g implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ List f56544a;

        public g(final List val$finalImages) {
            this.f56544a = val$finalImages;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            C15919q2.this.m61470g(this.f56544a, 0);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.q2$h */
    public class h implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ReplyMe f56546a;

        public h(final ReplyMe val$item) {
            this.f56546a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C14125v.m54296k(C15919q2.this.getContext(), this.f56546a.getCircle().getcId() + "", null, this.f56546a.getCircle().getcName());
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.q2$i */
    public class i implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ List f56548a;

        /* renamed from: b */
        public final /* synthetic */ int f56549b;

        public i(final List val$imgData, final int val$index) {
            this.f56548a = val$imgData;
            this.f56549b = val$index;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C15919q2.this.m61470g(this.f56548a, this.f56549b);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.q2$j */
    public interface j {
        /* renamed from: a */
        void m61482a(ReplyMe replyMe);

        /* renamed from: b */
        void m61483b(ReplyMe replyMe);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.q2$k */
    public static class k {

        /* renamed from: a */
        public CircleImageView f56551a;

        /* renamed from: b */
        public TextView f56552b;

        /* renamed from: c */
        public TextView f56553c;

        /* renamed from: d */
        public TextView f56554d;

        /* renamed from: e */
        public RelativeLayout f56555e;

        /* renamed from: f */
        public TextView f56556f;

        /* renamed from: g */
        public TextView f56557g;

        /* renamed from: h */
        public RelativeLayout f56558h;

        /* renamed from: i */
        public RelativeLayout f56559i;

        /* renamed from: j */
        public TextView f56560j;

        /* renamed from: k */
        public RelativeLayout f56561k;

        /* renamed from: l */
        public ImageView f56562l;

        /* renamed from: m */
        public TextView f56563m;

        /* renamed from: n */
        public TextView f56564n;

        /* renamed from: o */
        public RelativeLayout f56565o;

        /* renamed from: p */
        public TextView f56566p;

        /* renamed from: q */
        public ImageView f56567q;

        /* renamed from: r */
        public ImageView f56568r;

        /* renamed from: s */
        public ImageView f56569s;

        /* renamed from: t */
        public ImageView f56570t;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        k kVar;
        String creater_name;
        String logo;
        int creater_id;
        if (convertView == null) {
            convertView = this.f56529c.inflate(f56526f, (ViewGroup) null);
            kVar = new k();
            kVar.f56551a = (CircleImageView) convertView.findViewById(C8207R.id.ivAvatar);
            kVar.f56552b = (TextView) convertView.findViewById(C8207R.id.tvAuthor);
            kVar.f56553c = (TextView) convertView.findViewById(C8207R.id.tvPublishTime);
            kVar.f56554d = (TextView) convertView.findViewById(C8207R.id.tvOrganization);
            kVar.f56555e = (RelativeLayout) convertView.findViewById(C8207R.id.rlAtMe);
            kVar.f56556f = (TextView) convertView.findViewById(C8207R.id.tvAtContent);
            kVar.f56558h = (RelativeLayout) convertView.findViewById(C8207R.id.rlAtImage);
            kVar.f56559i = (RelativeLayout) convertView.findViewById(C8207R.id.rlReply);
            kVar.f56560j = (TextView) convertView.findViewById(C8207R.id.tvReplyContent);
            kVar.f56561k = (RelativeLayout) convertView.findViewById(C8207R.id.rlReplyImage);
            kVar.f56562l = (ImageView) convertView.findViewById(C8207R.id.ivReplyImage);
            kVar.f56563m = (TextView) convertView.findViewById(C8207R.id.tvReplyImageAuth);
            kVar.f56564n = (TextView) convertView.findViewById(C8207R.id.tvGroup);
            kVar.f56565o = (RelativeLayout) convertView.findViewById(C8207R.id.rlReadStatus);
            kVar.f56566p = (TextView) convertView.findViewById(C8207R.id.tvAtFrom);
            kVar.f56557g = (TextView) convertView.findViewById(C8207R.id.tvAtTitle);
            kVar.f56567q = (ImageView) convertView.findViewById(C8207R.id.ivImage0);
            kVar.f56568r = (ImageView) convertView.findViewById(C8207R.id.ivImage1);
            kVar.f56569s = (ImageView) convertView.findViewById(C8207R.id.ivImage2);
            kVar.f56570t = (ImageView) convertView.findViewById(C8207R.id.ivMore);
            convertView.setTag(kVar);
        } else {
            kVar = (k) convertView.getTag();
        }
        kVar.f56566p.setVisibility(8);
        ReplyMe replyMe = (ReplyMe) getItem(position);
        m61475m(kVar, replyMe);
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
        C26119y.m106942q(this.f56527a, logo, kVar.f56551a, C25727R.drawable.icon_user_head_portrait);
        kVar.f56551a.setOnClickListener(new a(creater_id));
        kVar.f56552b.setText(creater_name);
        kVar.f56552b.setOnClickListener(new b(creater_id));
        kVar.f56554d.setText(replyMe.getCreaterFacility());
        if (C26117w.m106852d("超星集团", replyMe.getCreaterFacility())) {
            kVar.f56554d.setVisibility(8);
        } else {
            kVar.f56554d.setVisibility(0);
        }
        if (replyType == 4) {
            kVar.f56553c.setText(C26119y.m106916d(replyMe.getTopic().getCreate_time()));
        } else {
            kVar.f56553c.setText(C26119y.m106916d(replyMe.getCreate_time()));
        }
        kVar.f56557g.setVisibility(8);
        if (replyType == 4) {
            m61481s(kVar, replyMe);
        } else if (replyType == 5) {
            m61472j(kVar, replyMe);
            m61480r(kVar, replyMe);
        } else {
            m61472j(kVar, replyMe);
            m61477o(kVar, replyMe);
        }
        kVar.f56559i.setOnClickListener(null);
        if (replyType == 5) {
            kVar.f56559i.setOnClickListener(new c(replyMe));
            return convertView;
        }
        m61473k(kVar, replyMe);
        kVar.f56559i.setOnClickListener(new d(replyMe));
        return convertView;
    }

    public C15919q2(Context context, List<ReplyMe> replyMeList) {
        super(context, f56526f, replyMeList);
        this.f56528b = C25836a.m105597h();
        this.f56527a = context;
        this.f56529c = LayoutInflater.from(context);
    }

    /* renamed from: i */
    public static List<Integer> m61467i(String text, String key, int fromIndex, List<Integer> result) {
        String upperCase = key.replaceAll(" ", "").toUpperCase();
        String upperCase2 = text.toUpperCase();
        int iIndexOf = upperCase2.indexOf(upperCase, fromIndex);
        if (iIndexOf >= 0) {
            result.add(Integer.valueOf(iIndexOf));
        }
        return (iIndexOf < 0 || iIndexOf == text.length() + (-1)) ? result : m61467i(upperCase2, upperCase, iIndexOf + 1, result);
    }

    /* renamed from: f */
    public final SpannableString m61469f(String text, String lightText, SpannableString span) {
        if (text == null) {
            text = "";
        }
        if (!C26117w.m106865q(lightText)) {
            String upperCase = lightText.toUpperCase();
            String upperCase2 = text.toUpperCase();
            ArrayList<Integer> arrayList = new ArrayList();
            m61467i(upperCase2, upperCase, 0, arrayList);
            for (Integer num : arrayList) {
                span.setSpan(new ForegroundColorSpan(Color.parseColor("#FF0066CC")), num.intValue(), num.intValue() + upperCase.length(), 33);
            }
        }
        return span;
    }

    /* renamed from: g */
    public final void m61470g(List<TopicImage> imageList, int offset) {
        if (imageList == null || imageList.isEmpty()) {
            return;
        }
        for (TopicImage topicImage : imageList) {
            PreviewConfig previewConfig = new PreviewConfig();
            previewConfig.setEdit(1);
            previewConfig.setShowOpt(1);
            topicImage.setConfig(previewConfig);
        }
        TopicImageViewerActivity.m60135G5(this.f56527a, imageList, offset, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0071  */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m61473k(k viewHolder, final ReplyMe item) {
        String name;
        String str = this.f56527a.getString(C8207R.string.pcenter_replyme_from) + " ";
        int replyType = item.getReplyType();
        if (replyType == 0) {
            replyType = 1;
        }
        viewHolder.f56564n.setVisibility(0);
        if (replyType == 1) {
            if (item.getCircle() != null) {
                name = item.getCircle().getcName();
                if (C26117w.m106867s(name) && item.getBizType() == 1) {
                    viewHolder.f56564n.setVisibility(8);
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
        viewHolder.f56564n.setText(spannableString);
        viewHolder.f56564n.setOnClickListener(new e(item));
    }

    /* renamed from: l */
    public final void m61474l(final k viewHolder, final List<TopicImage> imgData) {
        viewHolder.f56567q.setVisibility(8);
        viewHolder.f56568r.setVisibility(8);
        viewHolder.f56569s.setVisibility(8);
        viewHolder.f56570t.setVisibility(8);
        if (imgData == null || imgData.isEmpty()) {
            viewHolder.f56558h.setVisibility(8);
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
            ImageView imageView = i11 == 0 ? viewHolder.f56567q : i11 == 1 ? viewHolder.f56568r : i11 == 2 ? viewHolder.f56569s : null;
            int width = (int) ((C6515e.m23597b(C6515e.m23600e(this.f56527a)).getWidth() - C6514d.m23592a(this.f56527a, 60.0f)) / 3.0f);
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            layoutParams.width = width;
            layoutParams.height = width;
            imageView.setLayoutParams(layoutParams);
            C26119y.m106942q(this.f56527a, imgData.get(i11).getLitimg(), imageView, C8207R.drawable.ic_default_image);
            imageView.setOnClickListener(new i(imgData, i11));
            imageView.setVisibility(0);
            i11++;
        }
        viewHolder.f56558h.setVisibility(0);
        if (imgData.size() > 3) {
            viewHolder.f56570t.setVisibility(0);
        }
    }

    /* renamed from: n */
    public void m61476n(j itemClickListener) {
        this.f56531e = itemClickListener;
    }

    /* renamed from: o */
    public final void m61477o(k viewHolder, final ReplyMe item) {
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
                viewHolder.f56560j.setVisibility(8);
            } else {
                String str = creater_name2 == null ? "" : creater_name2;
                String str2 = str + ("：" + title);
                SpannableString spannableString = new SpannableString(str2);
                spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FF0066CC")), 0, str.length(), 33);
                spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FF666666")), str.length(), str2.length(), 33);
                viewHolder.f56560j.setText(SmileUtils.getSmiledText(this.f56527a, C26117w.m106862n(spannableString, this.f56530d, Color.parseColor("#FFFF0000"))));
                viewHolder.f56560j.setVisibility(0);
            }
            if (img_data2 == null || img_data2.isEmpty()) {
                viewHolder.f56561k.setVisibility(8);
                viewHolder.f56563m.setVisibility(8);
            } else {
                C26119y.m106942q(this.f56527a, img_data2.get(0).getLitimg(), viewHolder.f56562l, C8207R.drawable.bg_img_default);
                String str3 = creater_name2 == null ? "" : creater_name2;
                String str4 = str3 + "的图片";
                SpannableString spannableString2 = new SpannableString(str4);
                spannableString2.setSpan(new ForegroundColorSpan(Color.parseColor("#FF0066CC")), 0, str3.length(), 33);
                spannableString2.setSpan(new ForegroundColorSpan(Color.parseColor("#FF666666")), str3.length(), str4.length(), 33);
                viewHolder.f56561k.setVisibility(0);
                viewHolder.f56563m.setText(spannableString2);
                if (viewHolder.f56560j.getVisibility() == 8) {
                    viewHolder.f56563m.setVisibility(0);
                } else {
                    viewHolder.f56563m.setVisibility(8);
                }
                viewHolder.f56562l.setOnClickListener(new g(img_data2));
            }
            if (viewHolder.f56560j.getVisibility() == 8 && viewHolder.f56561k.getVisibility() == 8) {
                m61478p(creater_name2 != null ? creater_name2 : "", "：[附件]", viewHolder, false);
            }
        } else {
            if (!C26117w.m106867s(content)) {
                m61478p(creater_name, "：" + content, viewHolder, true);
            } else if (reply.getrAttachment() == null || reply.getrAttachment().isEmpty()) {
                viewHolder.f56560j.setVisibility(8);
            } else {
                List<Attachment> list = reply.getrAttachment();
                m61478p(creater_name, "：[" + C8280a.m31748c(list.get(list.size() - 1)) + "]", viewHolder, false);
            }
            if (img_data == null || img_data.isEmpty()) {
                viewHolder.f56561k.setVisibility(8);
                viewHolder.f56563m.setVisibility(8);
            } else {
                TopicImage topicImage = img_data.get(0);
                viewHolder.f56561k.setVisibility(0);
                C26119y.m106942q(this.f56527a, topicImage.getLitimg(), viewHolder.f56562l, C8207R.drawable.bg_img_default);
                String str5 = creater_name != null ? creater_name : "";
                String str6 = str5 + "的图片";
                SpannableString spannableString3 = new SpannableString(str6);
                spannableString3.setSpan(new ForegroundColorSpan(Color.parseColor("#FF0066CC")), 0, str5.length(), 33);
                spannableString3.setSpan(new ForegroundColorSpan(Color.parseColor("#FF666666")), str5.length(), str6.length(), 33);
                viewHolder.f56563m.setText(spannableString3);
                if (viewHolder.f56560j.getVisibility() == 8) {
                    viewHolder.f56563m.setVisibility(0);
                } else {
                    viewHolder.f56563m.setVisibility(8);
                }
                viewHolder.f56562l.setOnClickListener(new f(img_data));
            }
        }
        viewHolder.f56559i.setVisibility(0);
    }

    /* renamed from: p */
    public final void m61478p(String text1, String text2, k viewHolder, boolean isNeedHightLight) {
        String str = text1 + text2;
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FF0066CC")), 0, text1.length(), 33);
        spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FF666666")), text1.length(), str.length(), 33);
        if (isNeedHightLight) {
            spannableString = C26117w.m106862n(spannableString, this.f56530d, Color.parseColor("#FFFF0000"));
        }
        viewHolder.f56560j.setText(SmileUtils.getSmiledText(this.f56527a, spannableString));
        viewHolder.f56560j.setVisibility(0);
    }

    /* renamed from: q */
    public void m61479q(String searchContent) {
        this.f56530d = searchContent;
    }

    /* renamed from: s */
    public final void m61481s(k viewHolder, final ReplyMe item) {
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
                viewHolder.f56556f.setVisibility(8);
            } else {
                if (content_imgs2 == null || content_imgs2.isEmpty()) {
                    viewHolder.f56556f.setMaxLines(3);
                } else {
                    viewHolder.f56556f.setMaxLines(2);
                }
                String str4 = name2 != null ? name2 : "";
                String str5 = str4 + ("：" + content2);
                SpannableString spannableString = new SpannableString(str5);
                spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FF0066CC")), 0, str4.length(), 33);
                spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FF666666")), str4.length(), str5.length(), 33);
                viewHolder.f56556f.setText(SmileUtils.getSmiledText(this.f56527a, C26117w.m106862n(spannableString, this.f56530d, Color.parseColor("#FFFF0000"))));
                viewHolder.f56556f.setVisibility(0);
            }
            m61474l(viewHolder, content_imgs2);
            if (viewHolder.f56556f.getVisibility() == 8 && viewHolder.f56558h.getVisibility() == 8) {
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
                viewHolder.f56556f.setText(SmileUtils.getSmiledText(this.f56527a, spannableString2));
                viewHolder.f56556f.setVisibility(0);
            }
        } else {
            if (C26117w.m106865q(content)) {
                viewHolder.f56556f.setVisibility(8);
            } else {
                m61468e(content, viewHolder.f56556f);
                viewHolder.f56556f.setVisibility(0);
                if (topic.getContent_imgs() == null || topic.getContent_imgs().isEmpty()) {
                    viewHolder.f56556f.setMaxLines(3);
                } else {
                    viewHolder.f56556f.setMaxLines(2);
                }
            }
            if (C26117w.m106865q(str)) {
                viewHolder.f56557g.setVisibility(8);
            } else {
                viewHolder.f56557g.setVisibility(0);
                m61468e(str, viewHolder.f56557g);
            }
            m61474l(viewHolder, content_imgs);
        }
        viewHolder.f56566p.setVisibility(0);
        SpannableString spannableString3 = new SpannableString("来自 " + item.getCircle().getcName());
        spannableString3.setSpan(new ForegroundColorSpan(Color.parseColor("#FF999999")), 0, 3, 33);
        spannableString3.setSpan(new ForegroundColorSpan(Color.parseColor("#FF0066CC")), 3, spannableString3.length(), 33);
        viewHolder.f56566p.setText(spannableString3);
        viewHolder.f56566p.setOnClickListener(new h(item));
        viewHolder.f56559i.setVisibility(8);
    }

    /* renamed from: e */
    public final void m61468e(String content, TextView tvContent) {
        SparseIntArray sparseIntArrayM106688h = C26109o.m106688h(content);
        SpannableString spannableString = new SpannableString(content);
        spannableString.setSpan(null, 0, content.length(), 33);
        if (sparseIntArrayM106688h != null && sparseIntArrayM106688h.size() > 0) {
            for (int i11 = 0; i11 < sparseIntArrayM106688h.size(); i11++) {
                int iKeyAt = sparseIntArrayM106688h.keyAt(i11);
                spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FF0066CC")), iKeyAt, sparseIntArrayM106688h.get(iKeyAt), 33);
            }
        }
        tvContent.setText(SmileUtils.getSmiledText(this.f56527a, spannableString));
    }

    /* renamed from: h */
    public final void m61471h(int uId) {
        Intent intentM101055b = C24702w.m101055b(getContext(), null, uId + "");
        intentM101055b.putExtra("uid", uId + "");
        if (!Activity.class.isInstance(this.f56527a)) {
            intentM101055b.addFlags(268435456);
        }
        getContext().startActivity(intentM101055b);
    }

    /* renamed from: j */
    public final void m61472j(k viewHolder, final ReplyMe item) {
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
                viewHolder.f56556f.setText("[" + strM31748c + "]");
            } else {
                viewHolder.f56556f.setText("");
                viewHolder.f56556f.setVisibility(8);
            }
        } else {
            SpannableString spannableString = new SpannableString(content);
            spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FF333333")), 0, content.length(), 33);
            List<User4AtMe> users = item.getUsers();
            item.getType();
            if (users != null && !users.isEmpty()) {
                Iterator<User4AtMe> it = users.iterator();
                while (it.hasNext()) {
                    spannableString = m61469f(content, "@" + it.next().getName(), spannableString);
                }
            }
            viewHolder.f56556f.setText(SmileUtils.getSmiledText(this.f56527a, C26117w.m106862n(spannableString, this.f56530d, Color.parseColor("#FFFF0000"))));
            if (item.getImg_data() != null && !item.getImg_data().isEmpty()) {
                viewHolder.f56556f.setMaxLines(2);
            } else {
                viewHolder.f56556f.setMaxLines(3);
            }
            viewHolder.f56556f.setVisibility(0);
        }
        m61474l(viewHolder, item.getImg_data());
    }

    /* renamed from: m */
    public final void m61475m(k viewHolder, ReplyMe item) {
        if (item.getIsRead() == 1) {
            viewHolder.f56565o.setVisibility(8);
        } else {
            viewHolder.f56565o.setVisibility(0);
        }
    }

    /* renamed from: r */
    public final void m61480r(k viewHolder, final ReplyMe item) {
        SubjectReplyMe special = item.getSpecial();
        if (special == null) {
            viewHolder.f56559i.setVisibility(8);
            return;
        }
        String courseName = special.getCourseName();
        String author = special.getAuthor();
        String cover = special.getCover();
        if (C26117w.m106867s(courseName)) {
            viewHolder.f56560j.setVisibility(8);
        } else {
            viewHolder.f56560j.setText(SmileUtils.getSmiledText(this.f56527a, courseName));
            viewHolder.f56560j.setVisibility(0);
        }
        if (C26117w.m106865q(author)) {
            viewHolder.f56564n.setVisibility(8);
        } else {
            viewHolder.f56564n.setText(author);
            viewHolder.f56564n.setVisibility(0);
        }
        if (C26117w.m106865q(cover)) {
            viewHolder.f56562l.setImageResource(C8207R.drawable.bg_img_default);
            viewHolder.f56563m.setVisibility(8);
        } else {
            C26119y.m106942q(this.f56527a, cover, viewHolder.f56562l, C8207R.drawable.bg_img_default);
        }
        viewHolder.f56561k.setVisibility(0);
        viewHolder.f56562l.setVisibility(0);
        viewHolder.f56559i.setVisibility(0);
    }
}
