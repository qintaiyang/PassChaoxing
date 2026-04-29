package com.chaoxing.mobile.group.p230ui;

import android.content.Context;
import android.graphics.Color;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.chat.util.SmileUtils;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.TopicImage;
import com.chaoxing.mobile.group.bean.PariseItem;
import com.chaoxing.mobile.group.bean.PariseNote;
import com.chaoxing.mobile.group.bean.PariseNoteReply;
import com.chaoxing.mobile.group.bean.PariseNotice;
import com.chaoxing.mobile.group.bean.PariseNoticeReply;
import com.chaoxing.mobile.group.bean.PariseSpecial;
import com.chaoxing.mobile.group.bean.PariseSpecialReply;
import com.chaoxing.mobile.group.bean.PariseTopic;
import com.chaoxing.mobile.group.bean.PariseTopicReply;
import com.chaoxing.mobile.group.bean.PariseWeb;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.NoteImage;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.CircleImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.group.ui.k2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C15894k2 extends BaseAdapter {

    /* renamed from: g */
    public static final int f56337g = 30001;

    /* renamed from: h */
    public static final int f56338h = 30002;

    /* renamed from: i */
    public static final int f56339i = 30003;

    /* renamed from: j */
    public static final int f56340j = 30004;

    /* renamed from: k */
    public static final int f56341k = 30005;

    /* renamed from: l */
    public static final int f56342l = 30006;

    /* renamed from: m */
    public static final int f56343m = 30007;

    /* renamed from: n */
    public static final int f56344n = 30008;

    /* renamed from: o */
    public static final int f56345o = 30009;

    /* renamed from: a */
    public Context f56346a;

    /* renamed from: b */
    public LayoutInflater f56347b;

    /* renamed from: c */
    public List<PariseItem> f56348c;

    /* renamed from: d */
    public long f56349d;

    /* renamed from: e */
    public boolean f56350e = true;

    /* renamed from: f */
    public h f56351f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.k2$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PariseItem f56352a;

        public a(final PariseItem val$item) {
            this.f56352a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C15894k2.this.f56351f != null) {
                C15894k2.this.f56351f.mo59027c(this.f56352a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.k2$b */
    public class b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PariseItem f56354a;

        public b(final PariseItem val$item) {
            this.f56354a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C15894k2.this.f56351f != null) {
                C15894k2.this.f56351f.mo59027c(this.f56354a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.k2$c */
    public class c extends ClickableSpan {

        /* renamed from: a */
        public final /* synthetic */ PariseItem f56356a;

        public c(final PariseItem val$item) {
            this.f56356a = val$item;
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds2) {
            ds2.setColor(Color.parseColor("#FF0099FF"));
            ds2.setUnderlineText(false);
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            NBSActionInstrumentation.onClickEventEnter(widget);
            if (C15894k2.this.f56351f != null) {
                C15894k2.this.f56351f.mo59025a(this.f56356a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.k2$d */
    public class d extends ClickableSpan {

        /* renamed from: a */
        public final /* synthetic */ PariseItem f56358a;

        /* renamed from: b */
        public final /* synthetic */ i f56359b;

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds2) {
            ds2.setUnderlineText(false);
            ds2.setColor(Color.parseColor("#FF666666"));
        }

        public d(final PariseItem val$item, final i val$viewHolder) {
            this.f56358a = val$item;
            this.f56359b = val$viewHolder;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            NBSActionInstrumentation.onClickEventEnter(widget);
            if (C15894k2.this.f56351f != null) {
                C15894k2.this.f56351f.mo59026b(this.f56358a);
                this.f56359b.f56382o.setVisibility(8);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.k2$e */
    public class e implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PariseItem f56361a;

        /* renamed from: b */
        public final /* synthetic */ i f56362b;

        public e(final PariseItem val$item, final i val$viewHolder) {
            this.f56361a = val$item;
            this.f56362b = val$viewHolder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C15894k2.this.f56351f != null) {
                C15894k2.this.f56351f.mo59028d(this.f56361a);
                this.f56362b.f56382o.setVisibility(8);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.k2$f */
    public class f implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PariseItem f56364a;

        public f(final PariseItem val$item) {
            this.f56364a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C15894k2.this.f56351f != null) {
                C15894k2.this.f56351f.mo59025a(this.f56364a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.k2$g */
    public class g implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PariseItem f56366a;

        public g(final PariseItem val$item) {
            this.f56366a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C15894k2.this.f56351f != null) {
                C15894k2.this.f56351f.mo59025a(this.f56366a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.k2$h */
    public interface h {
        /* renamed from: a */
        void mo59025a(PariseItem item);

        /* renamed from: b */
        void mo59026b(PariseItem item);

        /* renamed from: c */
        void mo59027c(PariseItem item);

        /* renamed from: d */
        void mo59028d(PariseItem item);
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.k2$i */
    public static class i {

        /* renamed from: a */
        public CircleImageView f56368a;

        /* renamed from: b */
        public TextView f56369b;

        /* renamed from: c */
        public TextView f56370c;

        /* renamed from: d */
        public TextView f56371d;

        /* renamed from: e */
        public RelativeLayout f56372e;

        /* renamed from: f */
        public TextView f56373f;

        /* renamed from: g */
        public TextView f56374g;

        /* renamed from: h */
        public RelativeLayout f56375h;

        /* renamed from: i */
        public RelativeLayout f56376i;

        /* renamed from: j */
        public TextView f56377j;

        /* renamed from: k */
        public RelativeLayout f56378k;

        /* renamed from: l */
        public ImageView f56379l;

        /* renamed from: m */
        public TextView f56380m;

        /* renamed from: n */
        public TextView f56381n;

        /* renamed from: o */
        public RelativeLayout f56382o;

        /* renamed from: p */
        public TextView f56383p;

        /* renamed from: q */
        public ImageView f56384q;

        /* renamed from: r */
        public ImageView f56385r;

        /* renamed from: s */
        public ImageView f56386s;

        /* renamed from: t */
        public ImageView f56387t;

        /* renamed from: u */
        public View f56388u;

        public i(View convertView) {
            this.f56368a = (CircleImageView) convertView.findViewById(C8207R.id.ivAvatar);
            this.f56369b = (TextView) convertView.findViewById(C8207R.id.tvAuthor);
            this.f56370c = (TextView) convertView.findViewById(C8207R.id.tvPublishTime);
            this.f56371d = (TextView) convertView.findViewById(C8207R.id.tvOrganization);
            this.f56372e = (RelativeLayout) convertView.findViewById(C8207R.id.rlAtMe);
            this.f56373f = (TextView) convertView.findViewById(C8207R.id.tvAtContent);
            this.f56375h = (RelativeLayout) convertView.findViewById(C8207R.id.rlAtImage);
            this.f56376i = (RelativeLayout) convertView.findViewById(C8207R.id.rlReply);
            this.f56377j = (TextView) convertView.findViewById(C8207R.id.tvReplyContent);
            this.f56378k = (RelativeLayout) convertView.findViewById(C8207R.id.rlReplyImage);
            this.f56379l = (ImageView) convertView.findViewById(C8207R.id.ivReplyImage);
            this.f56380m = (TextView) convertView.findViewById(C8207R.id.tvReplyImageAuth);
            this.f56381n = (TextView) convertView.findViewById(C8207R.id.tvGroup);
            this.f56382o = (RelativeLayout) convertView.findViewById(C8207R.id.rlReadStatus);
            this.f56383p = (TextView) convertView.findViewById(C8207R.id.tvAtFrom);
            this.f56374g = (TextView) convertView.findViewById(C8207R.id.tvAtTitle);
            this.f56384q = (ImageView) convertView.findViewById(C8207R.id.ivImage0);
            this.f56385r = (ImageView) convertView.findViewById(C8207R.id.ivImage1);
            this.f56386s = (ImageView) convertView.findViewById(C8207R.id.ivImage2);
            this.f56387t = (ImageView) convertView.findViewById(C8207R.id.ivMore);
            this.f56388u = convertView.findViewById(C8207R.id.rlBody);
        }
    }

    /* renamed from: c */
    public long m61389c() {
        return this.f56349d;
    }

    /* renamed from: d */
    public final void m61390d(final i viewHolder, final PariseItem item) {
        viewHolder.f56371d.setVisibility(8);
        viewHolder.f56378k.setVisibility(8);
        viewHolder.f56388u.setOnClickListener(new e(item, viewHolder));
    }

    /* renamed from: e */
    public void m61391e(boolean isDefault) {
        this.f56350e = isDefault;
    }

    /* renamed from: f */
    public final void m61392f(final i viewHolder, final PariseItem item) {
        C26119y.m106940p(this.f56346a, item.getPraiserPic(), viewHolder.f56368a);
        viewHolder.f56368a.setOnClickListener(new g(item));
    }

    /* renamed from: g */
    public void m61393g(long pLastGetMsgListTime) {
        this.f56349d = pLastGetMsgListTime;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List<PariseItem> list = this.f56348c;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        return this.f56348c.get(position);
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        i iVar;
        if (convertView == null) {
            convertView = this.f56347b.inflate(C8207R.layout.item_unread_parise, (ViewGroup) null);
            iVar = new i(convertView);
            convertView.setTag(iVar);
        } else {
            iVar = (i) convertView.getTag();
        }
        PariseItem pariseItem = this.f56348c.get(position);
        m61390d(iVar, pariseItem);
        m61392f(iVar, pariseItem);
        m61398l(iVar, pariseItem);
        m61400n(iVar, pariseItem);
        m61399m(iVar, pariseItem);
        m61397k(iVar, pariseItem);
        m61396j(iVar, pariseItem);
        m61401o(iVar, pariseItem);
        m61395i(iVar, pariseItem);
        return convertView;
    }

    /* renamed from: h */
    public void m61394h(h onPariseListItemCallBack) {
        this.f56351f = onPariseListItemCallBack;
    }

    /* renamed from: k */
    public final void m61397k(final i viewHolder, final PariseItem item) {
        String str = this.f56346a.getString(C8207R.string.pcenter_replyme_from) + "  ";
        String name = "";
        int showCircleLink = -1;
        if (item.getResourceType() == 30001 || item.getResourceType() == 30002) {
            Group circle = item.getCircle();
            if (item.getTopic() != null && item.getTopic().getCircle() != null) {
                showCircleLink = item.getTopic().getCircle().getShowCircleLink();
            }
            if (circle != null) {
                name = circle.getName();
            }
        } else if (item.getResourceType() == 30003 || item.getResourceType() == 30004) {
            NoteBook notebook = item.getNotebook();
            if (notebook != null) {
                name = notebook.getName();
            }
        } else if (item.getResourceType() == 30009) {
            PariseWeb web = item.getWeb();
            if (web != null) {
                name = web.getTitle();
            }
        } else if (item.getResourceType() == 30005 || item.getResourceType() == 30006) {
            name = "通知";
        } else if (item.getResourceType() == 30008) {
            PariseSpecial special = item.getSpecial();
            if (special != null) {
                name = special.getName();
            }
        } else if (item.getResourceType() == 30007) {
            PariseSpecial special2 = item.getSpecial();
            if (special2 == null) {
                viewHolder.f56381n.setVisibility(8);
                return;
            }
            viewHolder.f56381n.setTextColor(Color.parseColor("#FF999999"));
            viewHolder.f56381n.setText(special2.getCreatorName());
            viewHolder.f56381n.setVisibility(0);
            return;
        }
        if (item.getResourceType() != 30001 && item.getResourceType() != 30002) {
            SpannableString spannableString = new SpannableString(str + name);
            spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FF999999")), 0, str.length(), 33);
            spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FF0099FF")), str.length(), spannableString.length(), 33);
            viewHolder.f56381n.setText(spannableString);
            viewHolder.f56381n.setOnClickListener(new b(item));
            return;
        }
        if (showCircleLink == 0) {
            SpannableString spannableString2 = new SpannableString(str + name);
            spannableString2.setSpan(new ForegroundColorSpan(Color.parseColor("#FF999999")), 0, str.length(), 33);
            spannableString2.setSpan(new ForegroundColorSpan(Color.parseColor("#FF999999")), str.length(), spannableString2.length(), 33);
            viewHolder.f56381n.setText(spannableString2);
            return;
        }
        SpannableString spannableString3 = new SpannableString(str + name);
        spannableString3.setSpan(new ForegroundColorSpan(Color.parseColor("#FF999999")), 0, str.length(), 33);
        spannableString3.setSpan(new ForegroundColorSpan(Color.parseColor("#FF0099FF")), str.length(), spannableString3.length(), 33);
        viewHolder.f56381n.setText(spannableString3);
        viewHolder.f56381n.setOnClickListener(new a(item));
    }

    /* renamed from: l */
    public final void m61398l(i viewHolder, final PariseItem item) {
        viewHolder.f56369b.setText(item.getPraiserName());
        viewHolder.f56369b.setOnClickListener(new f(item));
    }

    /* renamed from: n */
    public final void m61400n(i viewHolder, PariseItem item) {
        viewHolder.f56370c.setText(C26119y.m106918e(item.getCreateTime()));
    }

    public C15894k2(Context context, List<PariseItem> mPariseList) {
        this.f56346a = context;
        this.f56347b = LayoutInflater.from(context);
        this.f56348c = mPariseList;
    }

    /* renamed from: b */
    public final String m61388b(PariseItem item) {
        if (item.getResourceType() == 30001) {
            return "赞了你的话题";
        }
        if (item.getResourceType() == 30003) {
            return "赞了你的笔记";
        }
        if (item.getResourceType() != 30004 && item.getResourceType() != 30002 && item.getResourceType() != 30006 && item.getResourceType() != 30008) {
            if (item.getResourceType() == 30005) {
                return "赞了你的通知";
            }
            if (item.getResourceType() == 30007) {
                return "赞了你的专题";
            }
            if (item.getResourceType() == 30009) {
                return "赞了你的视频";
            }
            return "";
        }
        return "赞了你的回复";
    }

    /* renamed from: i */
    public final void m61395i(i viewHolder, PariseItem item) {
        TopicImage topicImage;
        List<TopicImage> imgData;
        TopicImage topicImage2;
        List<TopicImage> imgData2;
        List<TopicImage> imgData3;
        List<TopicImage> imgData4;
        List<TopicImage> imgData5;
        List<TopicImage> imgData6;
        List<TopicImage> content_imgs;
        if (item.getResourceType() == 30001) {
            PariseTopic topic = item.getTopic();
            if (topic != null && (content_imgs = topic.getContent_imgs()) != null && !content_imgs.isEmpty()) {
                topicImage = content_imgs.get(0);
            } else {
                return;
            }
        } else if (item.getResourceType() == 30003) {
            PariseNote note = item.getNote();
            if (note != null && (imgData6 = note.getImgData()) != null && !imgData6.isEmpty()) {
                topicImage = imgData6.get(0);
            } else {
                return;
            }
        } else if (item.getResourceType() == 30004) {
            PariseNoteReply noteReply = item.getNoteReply();
            if (noteReply != null && (imgData5 = noteReply.getImgData()) != null && !imgData5.isEmpty()) {
                topicImage = imgData5.get(0);
            } else {
                return;
            }
        } else if (item.getResourceType() == 30002) {
            PariseTopicReply topicReply = item.getTopicReply();
            if (topicReply != null && (imgData4 = topicReply.getImgData()) != null && !imgData4.isEmpty()) {
                topicImage = imgData4.get(0);
            } else {
                return;
            }
        } else if (item.getResourceType() == 30005) {
            PariseNotice notice = item.getNotice();
            if (notice != null && (imgData3 = notice.getImgData()) != null && !imgData3.isEmpty()) {
                topicImage = imgData3.get(0);
            } else {
                return;
            }
        } else {
            if (item.getResourceType() == 30009) {
                PariseWeb web = item.getWeb();
                if (web != null) {
                    topicImage2 = new TopicImage();
                    topicImage2.setLitimg(web.getLogo());
                } else {
                    return;
                }
            } else if (item.getResourceType() == 30006) {
                PariseNoticeReply noticeReply = item.getNoticeReply();
                if (noticeReply != null && (imgData2 = noticeReply.getImgData()) != null && !imgData2.isEmpty()) {
                    topicImage = imgData2.get(0);
                } else {
                    return;
                }
            } else if (item.getResourceType() == 30007) {
                PariseSpecial special = item.getSpecial();
                if (special != null) {
                    topicImage2 = new TopicImage();
                    topicImage2.setLitimg(special.getCover());
                } else {
                    return;
                }
            } else if (item.getResourceType() == 30008) {
                PariseSpecialReply specialReply = item.getSpecialReply();
                if (specialReply != null && (imgData = specialReply.getImgData()) != null && !imgData.isEmpty()) {
                    topicImage = imgData.get(0);
                } else {
                    return;
                }
            } else {
                topicImage = null;
            }
            topicImage = topicImage2;
        }
        if (topicImage != null) {
            C26119y.m106942q(this.f56346a, topicImage.getLitimg(), viewHolder.f56379l, C8207R.drawable.bg_img_default);
        } else {
            viewHolder.f56379l.setImageResource(C8207R.drawable.bg_img_default);
        }
        viewHolder.f56378k.setVisibility(0);
    }

    /* renamed from: j */
    public final void m61396j(i viewHolder, PariseItem item) {
        String desc = item.getDesc();
        if (C26117w.m106867s(desc)) {
            desc = m61388b(item);
        }
        viewHolder.f56373f.setText(desc);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003a A[PHI: r1 r7
  0x003a: PHI (r1v25 java.lang.String) = (r1v19 java.lang.String), (r1v31 java.lang.String) binds: [B:37:0x009a, B:10:0x0038] A[DONT_GENERATE, DONT_INLINE]
  0x003a: PHI (r7v7 java.lang.String) = (r7v5 java.lang.String), (r7v8 java.lang.String) binds: [B:37:0x009a, B:10:0x0038] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0044 A[PHI: r1
  0x0044: PHI (r1v24 java.lang.String) = 
  (r1v15 java.lang.String)
  (r1v16 java.lang.String)
  (r1v17 java.lang.String)
  (r1v18 java.lang.String)
  (r1v19 java.lang.String)
  (r1v31 java.lang.String)
 binds: [B:104:0x0190, B:89:0x0156, B:74:0x011c, B:59:0x00e2, B:44:0x00aa, B:14:0x0042] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004f A[PHI: r1
  0x004f: PHI (r1v23 java.lang.String) = 
  (r1v15 java.lang.String)
  (r1v15 java.lang.String)
  (r1v16 java.lang.String)
  (r1v16 java.lang.String)
  (r1v17 java.lang.String)
  (r1v17 java.lang.String)
  (r1v18 java.lang.String)
  (r1v18 java.lang.String)
  (r1v19 java.lang.String)
  (r1v19 java.lang.String)
  (r1v31 java.lang.String)
  (r1v31 java.lang.String)
 binds: [B:106:0x0194, B:108:0x019a, B:91:0x015a, B:93:0x0160, B:76:0x0120, B:78:0x0126, B:61:0x00e6, B:63:0x00ec, B:46:0x00ad, B:48:0x00b3, B:16:0x0046, B:18:0x004c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0032 A[PHI: r1 r6
  0x0032: PHI (r1v30 java.lang.String) = 
  (r1v15 java.lang.String)
  (r1v16 java.lang.String)
  (r1v17 java.lang.String)
  (r1v18 java.lang.String)
  (r1v19 java.lang.String)
  (r1v31 java.lang.String)
 binds: [B:100:0x0186, B:85:0x014c, B:70:0x0112, B:55:0x00d8, B:40:0x00a1, B:7:0x0030] A[DONT_GENERATE, DONT_INLINE]
  0x0032: PHI (r6v12 java.lang.String) = 
  (r6v1 java.lang.String)
  (r6v3 java.lang.String)
  (r6v5 java.lang.String)
  (r6v7 java.lang.String)
  (r6v9 java.lang.String)
  (r6v13 java.lang.String)
 binds: [B:100:0x0186, B:85:0x014c, B:70:0x0112, B:55:0x00d8, B:40:0x00a1, B:7:0x0030] A[DONT_GENERATE, DONT_INLINE]] */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m61399m(final i viewHolder, final PariseItem item) {
        String name;
        PariseSpecialReply specialReply;
        String content;
        String title;
        String str = "[附件]";
        String str2 = "[图片]";
        String str3 = "";
        if (item.getResourceType() == 30001) {
            PariseTopic topic = item.getTopic();
            if (topic == null) {
                name = "";
                str = name;
            } else {
                name = topic.getCreatorName();
                content = topic.getTitle();
                title = topic.getContent();
                List<TopicImage> content_imgs = topic.getContent_imgs();
                List<Attachment> attachment = topic.getAttachment();
                if (!C26117w.m106867s(content)) {
                    str = content;
                } else if (!C26117w.m106867s(title)) {
                    str = title;
                } else if (content_imgs != null && !content_imgs.isEmpty()) {
                    str = "[图片]";
                } else if (attachment == null || attachment.isEmpty()) {
                    str = "";
                }
            }
            str2 = str;
        } else if (item.getResourceType() == 30009) {
            PariseWeb web = item.getWeb();
            if (web != null) {
                String content2 = web.getContent();
                if (C26117w.m106867s(content2)) {
                    str2 = "";
                } else {
                    str2 = content2;
                }
                name = "";
            }
        } else if (item.getResourceType() == 30003) {
            PariseNote note = item.getNote();
            if (note != null) {
                name = note.getCreatorName();
                content = note.getContent();
                title = note.getTitle();
                ArrayList<NoteImage> imgs = note.getImgs();
                ArrayList<Attachment> attachment2 = note.getAttachment();
                if (C26117w.m106867s(title)) {
                    if (C26117w.m106867s(content)) {
                        if (imgs == null || imgs.isEmpty()) {
                            if (attachment2 == null || attachment2.isEmpty()) {
                            }
                        }
                    }
                }
            }
            str2 = str;
        } else if (item.getResourceType() == 30002) {
            PariseTopicReply topicReply = item.getTopicReply();
            if (topicReply != null) {
                name = topicReply.getCreatorName();
                content = topicReply.getContent();
                List<TopicImage> imgData = topicReply.getImgData();
                List<Attachment> attachment3 = topicReply.getAttachment();
                if (C26117w.m106867s(content)) {
                    if (imgData == null || imgData.isEmpty()) {
                        if (attachment3 == null || attachment3.isEmpty()) {
                        }
                    }
                }
            }
            str2 = str;
        } else if (item.getResourceType() == 30004) {
            PariseNoteReply noteReply = item.getNoteReply();
            if (noteReply != null) {
                name = noteReply.getName();
                content = noteReply.getContent();
                List<TopicImage> imgData2 = noteReply.getImgData();
                List<Attachment> attachment4 = noteReply.getAttachment();
                if (C26117w.m106867s(content)) {
                    if (imgData2 == null || imgData2.isEmpty()) {
                        if (attachment4 == null || attachment4.isEmpty()) {
                        }
                    }
                }
            }
            str2 = str;
        } else if (item.getResourceType() == 30005) {
            PariseNotice notice = item.getNotice();
            if (notice != null) {
                name = notice.getName();
                content = notice.getContent();
                List<TopicImage> imgData3 = notice.getImgData();
                ArrayList<Attachment> list_attachment = notice.getList_attachment();
                if (C26117w.m106867s(content)) {
                    if (imgData3 == null || imgData3.isEmpty()) {
                        if (list_attachment == null || list_attachment.isEmpty()) {
                        }
                    }
                }
            }
            str2 = str;
        } else if (item.getResourceType() == 30006) {
            PariseNoticeReply noticeReply = item.getNoticeReply();
            if (noticeReply != null) {
                name = noticeReply.getName();
                content = noticeReply.getContent();
                List<TopicImage> imgData4 = noticeReply.getImgData();
                ArrayList<Attachment> list_attachment2 = noticeReply.getList_attachment();
                if (C26117w.m106867s(content)) {
                    if (imgData4 == null || imgData4.isEmpty()) {
                        if (list_attachment2 == null || list_attachment2.isEmpty()) {
                        }
                    }
                }
            }
            str2 = str;
        } else {
            if (item.getResourceType() == 30007) {
                PariseSpecial special = item.getSpecial();
                if (special == null) {
                    viewHolder.f56377j.setVisibility(8);
                    return;
                } else {
                    viewHolder.f56377j.setText(special.getName());
                    viewHolder.f56377j.setVisibility(0);
                    return;
                }
            }
            if (item.getResourceType() != 30008 || (specialReply = item.getSpecialReply()) == null) {
                name = "";
                str2 = name;
            } else {
                String title2 = specialReply.getTitle();
                String creatorName = specialReply.getCreatorName();
                String content3 = specialReply.getContent();
                List<TopicImage> imgData5 = specialReply.getImgData();
                if (!C26117w.m106867s(title2)) {
                    str2 = title2;
                } else if (!C26117w.m106867s(content3)) {
                    name = creatorName;
                    str2 = content3;
                } else if (imgData5 == null || imgData5.isEmpty()) {
                    name = creatorName;
                    str2 = "";
                }
                name = creatorName;
            }
        }
        if (name != null) {
            str3 = name;
        }
        if (!C26117w.m106867s(str3)) {
            str3 = str3 + "：";
        }
        String str4 = str3 + str2;
        SpannableString spannableString = new SpannableString(str4);
        spannableString.setSpan(new c(item), 0, str3.length(), 33);
        spannableString.setSpan(new d(item, viewHolder), str3.length(), str4.length(), 33);
        viewHolder.f56377j.setText(SmileUtils.getSmiledText(this.f56346a, spannableString));
        viewHolder.f56377j.setVisibility(0);
    }

    /* renamed from: o */
    public final void m61401o(i viewHolder, PariseItem item) {
        if (item.getCreateTime() > this.f56349d && this.f56350e) {
            viewHolder.f56382o.setVisibility(0);
        } else {
            viewHolder.f56382o.setVisibility(8);
        }
    }
}
