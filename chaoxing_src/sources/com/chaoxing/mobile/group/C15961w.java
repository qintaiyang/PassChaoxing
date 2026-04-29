package com.chaoxing.mobile.group;

import android.content.Context;
import android.graphics.Color;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.util.SparseIntArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.core.util.C6784m;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.C8280a;
import com.chaoxing.mobile.chat.util.SmileUtils;
import com.chaoxing.mobile.common.C10882d;
import com.chaoxing.mobile.group.p230ui.TopicImageViewerActivity;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.chaoxing.study.contacts.C24207u;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.fanzhou.C25727R;
import com.fanzhou.common.PreviewConfig;
import com.fanzhou.util.C26109o;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.CircleImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.group.w */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C15961w extends BaseAdapter {

    /* renamed from: g */
    public static final int f56837g = 1;

    /* renamed from: h */
    public static final int f56838h = 2;

    /* renamed from: i */
    public static final int f56839i = 3;

    /* renamed from: j */
    public static final int f56840j = 4;

    /* renamed from: k */
    public static final int f56841k = 5;

    /* renamed from: l */
    public static final int f56842l = 6;

    /* renamed from: a */
    public final Context f56843a;

    /* renamed from: b */
    public List<ReplyMe> f56844b;

    /* renamed from: c */
    public String f56845c;

    /* renamed from: d */
    public boolean f56846d = true;

    /* renamed from: e */
    public long f56847e = 0;

    /* renamed from: f */
    public o f56848f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.w$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ List f56849a;

        /* renamed from: b */
        public final /* synthetic */ int f56850b;

        public a(final List val$imgData, final int val$index) {
            this.f56849a = val$imgData;
            this.f56850b = val$index;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C15961w.this.m61732m(this.f56849a, this.f56850b);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.w$b */
    public class b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f56852a;

        public b(final int val$uid) {
            this.f56852a = val$uid;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C15961w.this.f56848f != null) {
                C15961w.this.f56848f.mo52237c(this.f56852a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.w$c */
    public class c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f56854a;

        public c(final int val$puid) {
            this.f56854a = val$puid;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C15961w.this.f56848f != null) {
                C15961w.this.f56848f.mo52236b(this.f56854a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.w$d */
    public class d implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f56856a;

        /* renamed from: b */
        public final /* synthetic */ int f56857b;

        public d(final int val$isAnonymous, final int val$uid) {
            this.f56856a = val$isAnonymous;
            this.f56857b = val$uid;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (this.f56856a == 1) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            if (C15961w.this.f56848f != null) {
                C15961w.this.f56848f.mo52237c(this.f56857b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.w$e */
    public class e implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f56859a;

        /* renamed from: b */
        public final /* synthetic */ int f56860b;

        public e(final int val$isAnonymous, final int val$puid) {
            this.f56859a = val$isAnonymous;
            this.f56860b = val$puid;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (this.f56859a == 1) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            if (C15961w.this.f56848f != null) {
                C15961w.this.f56848f.mo52236b(this.f56860b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.w$f */
    public class f implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ReplyMe f56862a;

        public f(final ReplyMe val$item) {
            this.f56862a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C15961w.this.f56848f != null) {
                C15961w.this.f56848f.mo52235a(this.f56862a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.w$g */
    public class g implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ReplyMe f56864a;

        public g(final ReplyMe val$item) {
            this.f56864a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C15961w.this.f56848f != null) {
                C15961w.this.f56848f.mo52235a(this.f56864a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.w$h */
    public class h implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ReplyMe f56866a;

        public h(final ReplyMe val$item) {
            this.f56866a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C15961w.this.f56848f != null) {
                C15961w.this.f56848f.mo52235a(this.f56866a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.w$i */
    public class i implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ReplyMe f56868a;

        public i(final ReplyMe val$item) {
            this.f56868a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C15961w.this.f56848f != null) {
                C15961w.this.f56848f.mo52235a(this.f56868a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.w$j */
    public class j implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ReplyMe f56870a;

        public j(final ReplyMe val$item) {
            this.f56870a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C15961w.this.f56848f != null) {
                C15961w.this.f56848f.mo52235a(this.f56870a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.w$k */
    public class k implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ReplyMe f56872a;

        public k(final ReplyMe val$item) {
            this.f56872a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C15961w.this.f56848f != null) {
                C15961w.this.f56848f.mo52238d(this.f56872a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.w$l */
    public class l implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ List f56874a;

        public l(final List val$replyImgs) {
            this.f56874a = val$replyImgs;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            C15961w.this.m61732m(this.f56874a, 0);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.w$m */
    public class m implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ List f56876a;

        public m(final List val$finalImages) {
            this.f56876a = val$finalImages;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            C15961w.this.m61732m(this.f56876a, 0);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.w$n */
    public class n implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ReplyMe f56878a;

        public n(final ReplyMe val$item) {
            this.f56878a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C15961w.this.f56848f != null) {
                C15961w.this.f56848f.mo52238d(this.f56878a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.w$o */
    public interface o {
        /* renamed from: a */
        void mo52235a(ReplyMe replyMe);

        /* renamed from: b */
        void mo52236b(int puid);

        /* renamed from: c */
        void mo52237c(int uid);

        /* renamed from: d */
        void mo52238d(ReplyMe item);
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.w$p */
    public static class p {

        /* renamed from: a */
        public CircleImageView f56880a;

        /* renamed from: b */
        public TextView f56881b;

        /* renamed from: c */
        public TextView f56882c;

        /* renamed from: d */
        public TextView f56883d;

        /* renamed from: e */
        public TextView f56884e;

        /* renamed from: f */
        public RelativeLayout f56885f;

        /* renamed from: g */
        public TextView f56886g;

        /* renamed from: h */
        public TextView f56887h;

        /* renamed from: i */
        public RelativeLayout f56888i;

        /* renamed from: j */
        public RelativeLayout f56889j;

        /* renamed from: k */
        public TextView f56890k;

        /* renamed from: l */
        public RelativeLayout f56891l;

        /* renamed from: m */
        public ImageView f56892m;

        /* renamed from: n */
        public TextView f56893n;

        /* renamed from: o */
        public TextView f56894o;

        /* renamed from: p */
        public RelativeLayout f56895p;

        /* renamed from: q */
        public TextView f56896q;

        /* renamed from: r */
        public ImageView f56897r;

        /* renamed from: s */
        public ImageView f56898s;

        /* renamed from: t */
        public ImageView f56899t;

        /* renamed from: u */
        public ImageView f56900u;

        public p(View rootView) {
            this.f56880a = (CircleImageView) rootView.findViewById(C8207R.id.ivAvatar);
            this.f56881b = (TextView) rootView.findViewById(C8207R.id.tvAuthor);
            this.f56883d = (TextView) rootView.findViewById(C8207R.id.tvPublishTime);
            this.f56884e = (TextView) rootView.findViewById(C8207R.id.tvOrganization);
            this.f56885f = (RelativeLayout) rootView.findViewById(C8207R.id.rlAtMe);
            this.f56886g = (TextView) rootView.findViewById(C8207R.id.tvAtContent);
            this.f56888i = (RelativeLayout) rootView.findViewById(C8207R.id.rlAtImage);
            this.f56889j = (RelativeLayout) rootView.findViewById(C8207R.id.rlReply);
            this.f56890k = (TextView) rootView.findViewById(C8207R.id.tvReplyContent);
            this.f56891l = (RelativeLayout) rootView.findViewById(C8207R.id.rlReplyImage);
            this.f56892m = (ImageView) rootView.findViewById(C8207R.id.ivReplyImage);
            this.f56893n = (TextView) rootView.findViewById(C8207R.id.tvReplyImageAuth);
            this.f56894o = (TextView) rootView.findViewById(C8207R.id.tvGroup);
            this.f56895p = (RelativeLayout) rootView.findViewById(C8207R.id.rlReadStatus);
            this.f56896q = (TextView) rootView.findViewById(C8207R.id.tvAtFrom);
            this.f56887h = (TextView) rootView.findViewById(C8207R.id.tvAtTitle);
            this.f56882c = (TextView) rootView.findViewById(C8207R.id.tvNotePartContent);
            this.f56897r = (ImageView) rootView.findViewById(C8207R.id.ivImage0);
            this.f56898s = (ImageView) rootView.findViewById(C8207R.id.ivImage1);
            this.f56899t = (ImageView) rootView.findViewById(C8207R.id.ivImage2);
            this.f56900u = (ImageView) rootView.findViewById(C8207R.id.ivMore);
        }
    }

    /* renamed from: n */
    public static List<Integer> m61712n(String text, String key, int fromIndex, List<Integer> result) {
        String upperCase = key.replaceAll(" ", "").toUpperCase();
        String upperCase2 = text.toUpperCase();
        int iIndexOf = upperCase2.indexOf(upperCase, fromIndex);
        if (iIndexOf >= 0) {
            result.add(Integer.valueOf(iIndexOf));
        }
        return (iIndexOf < 0 || iIndexOf == text.length() + (-1)) ? result : m61712n(upperCase2, upperCase, iIndexOf + 1, result);
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0339  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x031c  */
    /* renamed from: A */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m61713A(p viewHolder, final ReplyMe item) {
        String strM61723d;
        String content;
        List<TopicImage> img_data;
        String content2;
        String strM61723d2;
        List<TopicImage> img_data2;
        String name;
        int replyType = item.getReplyType();
        if (replyType == 0) {
            replyType = 1;
        }
        Reply4ReplyMe reply = item.getReply();
        if (reply != null) {
            if (replyType == 1 || replyType == 6) {
                name = reply.getName();
                content = reply.getrContent();
            } else if (replyType == 2 || replyType == 3) {
                name = reply.getCreater_name();
                content = reply.getContent();
            } else {
                name = "";
                content = name;
            }
            img_data = reply.getImg_data();
            strM61723d = m61723d(reply.getCreater_id(), name);
        } else {
            strM61723d = "";
            content = strM61723d;
            img_data = null;
        }
        if (C26117w.m106867s(strM61723d)) {
            int replyType2 = item.getReplyType();
            if (replyType2 == 0) {
                replyType2 = 1;
            }
            if (replyType2 == 1 || replyType2 == 6) {
                if (item.getTopic() != null) {
                    int creater_id = item.getTopic().getCreater_id();
                    content2 = item.getTopic().gettTitle();
                    if (C26117w.m106867s(content2)) {
                        content2 = item.getTopic().getContent();
                    }
                    strM61723d2 = m61723d(creater_id, item.getTopic().getName());
                    img_data2 = item.getTopic().getImg_data();
                    if (C26117w.m106867s(content2)) {
                        String str = strM61723d2 == null ? "" : strM61723d2;
                        String str2 = str + (": " + content2);
                        SpannableString spannableString = new SpannableString(str2);
                        spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FF0099FF")), 0, str.length(), 33);
                        spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FF666666")), str.length(), str2.length(), 33);
                        viewHolder.f56890k.setText(SmileUtils.getSmiledText(this.f56843a, C26117w.m106862n(spannableString, this.f56845c, Color.parseColor("#FFFF0000"))));
                        viewHolder.f56890k.setVisibility(0);
                    } else {
                        viewHolder.f56890k.setVisibility(8);
                    }
                    if (img_data2 != null || img_data2.isEmpty()) {
                        viewHolder.f56891l.setVisibility(8);
                        viewHolder.f56893n.setVisibility(8);
                    } else {
                        TopicImage topicImage = img_data2.get(0);
                        C26119y.m106942q(this.f56843a, ImageUrlBuilder.m98169l(topicImage.getLitimg()).m98178i(topicImage.getWidth(), topicImage.getHeight(), 320).m98171b(), viewHolder.f56892m, C8207R.drawable.bg_img_default);
                        String str3 = strM61723d2 == null ? "" : strM61723d2;
                        String str4 = str3 + "的图片";
                        SpannableString spannableString2 = new SpannableString(str4);
                        spannableString2.setSpan(new ForegroundColorSpan(Color.parseColor("#FF0099FF")), 0, str3.length(), 33);
                        spannableString2.setSpan(new ForegroundColorSpan(Color.parseColor("#FF666666")), str3.length(), str4.length(), 33);
                        viewHolder.f56891l.setVisibility(0);
                        viewHolder.f56893n.setText(spannableString2);
                        if (viewHolder.f56890k.getVisibility() == 8) {
                            viewHolder.f56893n.setVisibility(0);
                        } else {
                            viewHolder.f56893n.setVisibility(8);
                        }
                        viewHolder.f56892m.setOnClickListener(new m(img_data2));
                    }
                    if (viewHolder.f56890k.getVisibility() == 8 && viewHolder.f56891l.getVisibility() == 8) {
                        m61714B(strM61723d2 != null ? strM61723d2 : "", ": [附件]", viewHolder, false);
                    }
                }
            } else if (replyType2 == 2) {
                if (item.getNote() != null) {
                    int creater_id2 = item.getNote().getCreater_id();
                    content2 = item.getNote().getTitle();
                    if (C26117w.m106867s(content2)) {
                        content2 = item.getNote().getContent();
                    }
                    strM61723d2 = m61723d(creater_id2, item.getNote().getCreater_name());
                }
                img_data2 = null;
                if (C26117w.m106867s(content2)) {
                }
                if (img_data2 != null) {
                    viewHolder.f56891l.setVisibility(8);
                    viewHolder.f56893n.setVisibility(8);
                    if (viewHolder.f56890k.getVisibility() == 8) {
                        m61714B(strM61723d2 != null ? strM61723d2 : "", ": [附件]", viewHolder, false);
                    }
                }
            } else {
                if (replyType2 == 3 && item.getNotice() != null) {
                    int creater_id3 = item.getNotice().getCreater_id();
                    content2 = item.getNotice().getTitle();
                    if (C26117w.m106865q(content2)) {
                        content2 = item.getNotice().getContent();
                    }
                    strM61723d2 = m61723d(creater_id3, item.getNotice().getCreater_name());
                }
                img_data2 = null;
                if (C26117w.m106867s(content2)) {
                }
                if (img_data2 != null) {
                }
            }
            strM61723d2 = "";
            content2 = strM61723d2;
            img_data2 = null;
            if (C26117w.m106867s(content2)) {
            }
            if (img_data2 != null) {
            }
        } else {
            if (!C26117w.m106867s(content)) {
                m61714B(strM61723d, ": " + content, viewHolder, true);
            } else if (reply.getrAttachment() == null || reply.getrAttachment().isEmpty()) {
                viewHolder.f56890k.setVisibility(8);
            } else {
                List<Attachment> list = reply.getrAttachment();
                m61714B(strM61723d, ": [" + C8280a.m31748c(list.get(list.size() - 1)) + "]", viewHolder, false);
            }
            if (img_data == null || img_data.isEmpty()) {
                viewHolder.f56891l.setVisibility(8);
                viewHolder.f56893n.setVisibility(8);
            } else {
                TopicImage topicImage2 = img_data.get(0);
                viewHolder.f56891l.setVisibility(0);
                C26119y.m106942q(this.f56843a, ImageUrlBuilder.m98169l(topicImage2.getLitimg()).m98178i(topicImage2.getWidth(), topicImage2.getHeight(), 320).m98171b(), viewHolder.f56892m, C8207R.drawable.bg_img_default);
                String str5 = strM61723d != null ? strM61723d : "";
                String str6 = str5 + "的图片";
                SpannableString spannableString3 = new SpannableString(str6);
                spannableString3.setSpan(new ForegroundColorSpan(Color.parseColor("#FF0099FF")), 0, str5.length(), 33);
                spannableString3.setSpan(new ForegroundColorSpan(Color.parseColor("#FF666666")), str5.length(), str6.length(), 33);
                viewHolder.f56893n.setText(spannableString3);
                if (viewHolder.f56890k.getVisibility() == 8) {
                    viewHolder.f56893n.setVisibility(0);
                } else {
                    viewHolder.f56893n.setVisibility(8);
                }
                viewHolder.f56892m.setOnClickListener(new l(img_data));
            }
        }
        viewHolder.f56889j.setVisibility(0);
    }

    /* renamed from: B */
    public final void m61714B(String text1, String text2, p viewHolder, boolean isNeedHightLight) {
        String str = text1 + text2;
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FF0099FF")), 0, text1.length(), 33);
        spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FF666666")), text1.length(), str.length(), 33);
        if (isNeedHightLight) {
            spannableString = C26117w.m106862n(spannableString, this.f56845c, Color.parseColor("#FFFF0000"));
        }
        viewHolder.f56890k.setText(SmileUtils.getSmiledText(this.f56843a, spannableString));
        viewHolder.f56890k.setVisibility(0);
    }

    /* renamed from: C */
    public void m61715C(String searchContent) {
        this.f56845c = searchContent;
    }

    /* renamed from: D */
    public void m61716D(boolean showUnReadTag) {
        this.f56846d = showUnReadTag;
    }

    /* renamed from: I */
    public final void m61721I(p holder, String avatarUrl) {
        C26119y.m106942q(this.f56843a, avatarUrl, holder.f56880a, C25727R.drawable.icon_user_head_portrait);
    }

    /* renamed from: c */
    public final void m61722c(p holder) {
        holder.f56887h.setVisibility(8);
        holder.f56882c.setVisibility(8);
        holder.f56896q.setVisibility(8);
        holder.f56889j.setOnClickListener(null);
        holder.f56894o.setVisibility(8);
        holder.f56895p.setVisibility(8);
    }

    @NonNull
    /* renamed from: f */
    public final View.OnClickListener m61725f(final int uid) {
        return new b(uid);
    }

    @NonNull
    /* renamed from: g */
    public final View.OnClickListener m61726g(final int uid, int isAnonymous) {
        return new d(isAnonymous, uid);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f56844b.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        return this.f56844b.get(position);
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        p pVar;
        if (convertView == null) {
            convertView = LayoutInflater.from(this.f56843a).inflate(C8207R.layout.item_reply_me, (ViewGroup) null);
            pVar = new p(convertView);
            convertView.setTag(pVar);
        } else {
            pVar = (p) convertView.getTag();
        }
        ReplyMe replyMe = (ReplyMe) getItem(position);
        m61722c(pVar);
        if (this.f56846d) {
            m61744z(pVar, replyMe);
        }
        int replyType = replyMe.getReplyType();
        if (replyType == 0) {
            replyType = 1;
        }
        if (replyType == 1 || replyType == 6) {
            m61720H(pVar, replyMe);
            return convertView;
        }
        if (replyType == 2) {
            m61738t(pVar, replyMe);
            return convertView;
        }
        if (replyType == 3) {
            m61739u(pVar, replyMe);
            return convertView;
        }
        if (replyType == 4) {
            m61733o(pVar, replyMe);
            return convertView;
        }
        if (replyType == 5) {
            m61717E(pVar, replyMe);
        }
        return convertView;
    }

    @NonNull
    /* renamed from: h */
    public final View.OnClickListener m61727h(final int puid) {
        return new c(puid);
    }

    @NonNull
    /* renamed from: i */
    public final View.OnClickListener m61728i(final int puid, int isAnonymous) {
        return new e(isAnonymous, puid);
    }

    /* renamed from: j */
    public long m61729j() {
        return this.f56847e;
    }

    /* renamed from: l */
    public final SpannableString m61731l(String text, String lightText, SpannableString span) {
        if (text == null) {
            text = "";
        }
        if (!C26117w.m106865q(lightText)) {
            String upperCase = lightText.toUpperCase();
            String upperCase2 = text.toUpperCase();
            ArrayList<Integer> arrayList = new ArrayList();
            m61712n(upperCase2, upperCase, 0, arrayList);
            for (Integer num : arrayList) {
                span.setSpan(new ForegroundColorSpan(Color.parseColor("#FF0099FF")), num.intValue(), num.intValue() + upperCase.length(), 33);
            }
        }
        return span;
    }

    /* renamed from: m */
    public final void m61732m(List<TopicImage> imageList, int offset) {
        if (imageList == null || imageList.isEmpty()) {
            return;
        }
        for (TopicImage topicImage : imageList) {
            PreviewConfig previewConfig = new PreviewConfig();
            previewConfig.setEdit(1);
            previewConfig.setShowOpt(1);
            topicImage.setConfig(previewConfig);
        }
        TopicImageViewerActivity.m60135G5(this.f56843a, imageList, offset, false);
    }

    /* renamed from: r */
    public final void m61736r(final p viewHolder, final List<TopicImage> imgData) {
        viewHolder.f56897r.setVisibility(8);
        viewHolder.f56898s.setVisibility(8);
        viewHolder.f56899t.setVisibility(8);
        viewHolder.f56900u.setVisibility(8);
        if (imgData == null || imgData.isEmpty()) {
            viewHolder.f56888i.setVisibility(8);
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
            ImageView imageView = i11 == 0 ? viewHolder.f56897r : i11 == 1 ? viewHolder.f56898s : i11 == 2 ? viewHolder.f56899t : null;
            int width = (int) ((C6515e.m23597b(C6515e.m23600e(this.f56843a)).getWidth() - C6514d.m23592a(this.f56843a, 60.0f)) / 3.0f);
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            layoutParams.width = width;
            layoutParams.height = width;
            imageView.setLayoutParams(layoutParams);
            TopicImage topicImage2 = imgData.get(i11);
            C26119y.m106942q(this.f56843a, ImageUrlBuilder.m98169l(topicImage2.getImgUrl()).m98178i(topicImage2.getWidth(), topicImage2.getHeight(), 320).m98171b(), imageView, C8207R.drawable.ic_default_image);
            imageView.setOnClickListener(new a(imgData, i11));
            imageView.setVisibility(0);
            i11++;
        }
        viewHolder.f56888i.setVisibility(0);
        if (imgData.size() > 3) {
            viewHolder.f56900u.setVisibility(0);
        }
    }

    /* renamed from: s */
    public final void m61737s(p viewHolder) {
        String str = this.f56843a.getString(C8207R.string.pcenter_replyme_from) + " ";
        String string = this.f56843a.getString(C8207R.string.pcenter_replyme_note);
        viewHolder.f56894o.setText(str + string);
        viewHolder.f56894o.setVisibility(0);
    }

    /* renamed from: v */
    public void m61740v(o onReplyMeListListener) {
        this.f56848f = onReplyMeListListener;
    }

    /* renamed from: x */
    public final void m61742x(p holder, long time) {
        holder.f56883d.setText(C26119y.m106918e(time));
    }

    /* renamed from: y */
    public void m61743y(long pReadStateValue) {
        this.f56847e = pReadStateValue;
    }

    public C15961w(Context context, List<ReplyMe> lists) {
        this.f56843a = context;
        this.f56844b = lists;
        if (lists == null) {
            this.f56844b = new ArrayList();
        }
    }

    /* renamed from: E */
    public final void m61717E(p holder, final ReplyMe item) {
        String logo = item.getLogo();
        int creater_id = item.getCreater_id();
        m61721I(holder, ImageUrlBuilder.m98169l(logo).m98180k(120).m98171b());
        holder.f56880a.setOnClickListener(m61725f(creater_id));
        holder.f56881b.setText(m61723d(creater_id, item.getCreater_name()));
        holder.f56881b.setOnClickListener(m61725f(creater_id));
        m61741w(holder, item);
        m61742x(holder, item.getCreate_time());
        m61734p(holder, item, item.getContent());
        m61718F(holder, item);
        holder.f56889j.setOnClickListener(new f(item));
    }

    /* renamed from: F */
    public final void m61718F(p viewHolder, final ReplyMe item) {
        SubjectReplyMe special = item.getSpecial();
        if (special == null) {
            viewHolder.f56889j.setVisibility(8);
            return;
        }
        String courseName = special.getCourseName();
        String author = special.getAuthor();
        String cover = special.getCover();
        if (C26117w.m106867s(courseName)) {
            viewHolder.f56890k.setVisibility(8);
        } else {
            viewHolder.f56890k.setText(SmileUtils.getSmiledText(this.f56843a, courseName));
            viewHolder.f56890k.setVisibility(0);
        }
        if (C26117w.m106865q(author)) {
            viewHolder.f56894o.setVisibility(8);
        } else {
            viewHolder.f56894o.setText(author);
            viewHolder.f56894o.setVisibility(0);
        }
        if (C26117w.m106865q(cover)) {
            viewHolder.f56892m.setImageResource(C8207R.drawable.bg_img_default);
            viewHolder.f56893n.setVisibility(8);
        } else {
            C26119y.m106942q(this.f56843a, ImageUrlBuilder.m98169l(cover).m98179j(true).m98171b(), viewHolder.f56892m, C8207R.drawable.bg_img_default);
        }
        viewHolder.f56891l.setVisibility(0);
        viewHolder.f56892m.setVisibility(0);
        viewHolder.f56889j.setVisibility(0);
    }

    /* renamed from: G */
    public final void m61719G(p viewHolder, final ReplyMe item) {
        String content;
        List<TopicImage> content_imgs;
        String str;
        Topic4ReplyMe topic = item.getTopic();
        if (topic != null) {
            content = topic.getContent();
            content_imgs = topic.getContent_imgs();
            str = topic.gettTitle();
        } else {
            content = "";
            content_imgs = null;
            str = "";
        }
        if (!C26117w.m106865q(str)) {
            viewHolder.f56887h.setVisibility(0);
            m61730k(str, viewHolder.f56887h);
        } else {
            viewHolder.f56887h.setVisibility(8);
        }
        if (C26117w.m106865q(content)) {
            viewHolder.f56886g.setVisibility(8);
        } else {
            m61730k(content, viewHolder.f56886g);
            viewHolder.f56886g.setVisibility(0);
            if (topic.getContent_imgs() != null && !topic.getContent_imgs().isEmpty()) {
                viewHolder.f56886g.setMaxLines(2);
            } else {
                viewHolder.f56886g.setMaxLines(3);
            }
        }
        m61736r(viewHolder, content_imgs);
        if (item.getCircle() != null) {
            m61735q(viewHolder, item, item.getCircle().getcName());
        }
        viewHolder.f56889j.setVisibility(8);
        viewHolder.f56896q.setVisibility(0);
        SpannableString spannableString = new SpannableString("来自 " + item.getCircle().getcName());
        spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FF999999")), 0, 3, 33);
        spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FF0099FF")), 3, spannableString.length(), 33);
        viewHolder.f56896q.setText(spannableString);
        viewHolder.f56896q.setOnClickListener(new n(item));
    }

    /* renamed from: H */
    public final void m61720H(p holder, final ReplyMe item) {
        String logo = item.getLogo();
        int replyUid = item.getReplyUid();
        int replyPuid = item.getReplyPuid();
        String strM61723d = m61723d(replyUid, item.getReplyName());
        m61721I(holder, ImageUrlBuilder.m98169l(logo).m98180k(120).m98171b());
        if (replyPuid > 0) {
            holder.f56880a.setOnClickListener(m61728i(replyPuid, item.getIsAnonymous()));
            holder.f56881b.setText(strM61723d);
            holder.f56881b.setOnClickListener(m61728i(replyPuid, item.getIsAnonymous()));
        } else {
            holder.f56880a.setOnClickListener(m61726g(replyUid, item.getIsAnonymous()));
            holder.f56881b.setText(strM61723d);
            holder.f56881b.setOnClickListener(m61726g(replyUid, item.getIsAnonymous()));
        }
        m61741w(holder, item);
        m61742x(holder, item.getCreate_time());
        m61734p(holder, item, item.getReplyCon());
        m61713A(holder, item);
        if (item.getCircle() != null) {
            String str = item.getCircle().getcName();
            if (C26117w.m106867s(str) && item.getBizType() == 1) {
                holder.f56894o.setVisibility(8);
            } else {
                m61735q(holder, item, str);
            }
        }
        holder.f56889j.setOnClickListener(new j(item));
    }

    /* renamed from: d */
    public final String m61723d(int tuid, String name) {
        String strValueOf;
        try {
            strValueOf = String.valueOf(tuid);
        } catch (Exception unused) {
            strValueOf = "";
        }
        return m61724e(strValueOf, name);
    }

    /* renamed from: e */
    public final String m61724e(String tuid, String name) {
        ContactPersonInfo contactPersonInfoM98786J;
        if (!C26117w.m106867s(tuid) && (contactPersonInfoM98786J = C24207u.m98746M(this.f56843a).m98786J(tuid)) != null && !C26117w.m106867s(contactPersonInfoM98786J.getAlias())) {
            return contactPersonInfoM98786J.getAlias();
        }
        return name;
    }

    /* renamed from: k */
    public final void m61730k(String content, TextView tvContent) {
        SparseIntArray sparseIntArrayM106688h = C26109o.m106688h(content);
        SpannableString spannableString = new SpannableString(content);
        spannableString.setSpan(null, 0, content.length(), 33);
        if (sparseIntArrayM106688h != null && sparseIntArrayM106688h.size() > 0) {
            for (int i11 = 0; i11 < sparseIntArrayM106688h.size(); i11++) {
                int iKeyAt = sparseIntArrayM106688h.keyAt(i11);
                spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FF0099FF")), iKeyAt, sparseIntArrayM106688h.get(iKeyAt), 33);
            }
        }
        tvContent.setText(SmileUtils.getSmiledText(this.f56843a, spannableString));
    }

    /* renamed from: o */
    public final void m61733o(p holder, final ReplyMe item) {
        String logo = item.getLogo();
        int replyUid = item.getReplyUid();
        int replyPuid = item.getReplyPuid();
        String strM61723d = m61723d(item.getReplyUid(), item.getReplyName());
        m61721I(holder, ImageUrlBuilder.m98169l(logo).m98180k(120).m98171b());
        if (replyPuid > 0) {
            holder.f56880a.setOnClickListener(m61728i(replyPuid, item.getIsAnonymous()));
            holder.f56881b.setText(strM61723d);
            holder.f56881b.setOnClickListener(m61728i(replyPuid, item.getIsAnonymous()));
        } else {
            holder.f56880a.setOnClickListener(m61726g(replyUid, item.getIsAnonymous()));
            holder.f56881b.setText(strM61723d);
            holder.f56881b.setOnClickListener(m61726g(replyUid, item.getIsAnonymous()));
        }
        m61741w(holder, item);
        m61742x(holder, item.getTopic().getCreate_time());
        m61719G(holder, item);
        holder.f56889j.setOnClickListener(new g(item));
    }

    /* renamed from: p */
    public final void m61734p(p viewHolder, final ReplyMe item, String content) {
        if (C26117w.m106867s(content)) {
            List<Attachment> replyAttachment = item.getReplyAttachment();
            if (replyAttachment != null && !replyAttachment.isEmpty()) {
                String strM31748c = C8280a.m31748c(replyAttachment.get(replyAttachment.size() - 1));
                viewHolder.f56886g.setText("[" + strM31748c + "]");
            } else {
                viewHolder.f56886g.setText("");
                viewHolder.f56886g.setVisibility(8);
            }
        } else {
            SpannableString spannableString = new SpannableString(content);
            spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FF333333")), 0, content.length(), 33);
            List<User4AtMe> users = item.getUsers();
            item.getType();
            if (users != null && !users.isEmpty()) {
                Iterator<User4AtMe> it = users.iterator();
                while (it.hasNext()) {
                    spannableString = m61731l(content, "@" + it.next().getName(), spannableString);
                }
            }
            viewHolder.f56886g.setText(SmileUtils.getSmiledText(this.f56843a, C26117w.m106862n(spannableString, this.f56845c, Color.parseColor("#FFFF0000"))));
            if (item.getImg_data() != null && !item.getImg_data().isEmpty()) {
                viewHolder.f56886g.setMaxLines(2);
            } else {
                viewHolder.f56886g.setMaxLines(3);
            }
            viewHolder.f56886g.setVisibility(0);
        }
        m61736r(viewHolder, item.getImg_data());
    }

    /* renamed from: q */
    public final void m61735q(p viewHolder, final ReplyMe item, String text2) {
        if (C26117w.m106867s(text2)) {
            text2 = "未知来源";
        }
        viewHolder.f56894o.setVisibility(0);
        String str = this.f56843a.getString(C8207R.string.pcenter_replyme_from) + " ";
        SpannableString spannableString = new SpannableString(str + text2);
        spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FF999999")), 0, str.length(), 33);
        if (item.getCircle() != null && item.getCircle().getShowCircleLink() == 0) {
            spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FF999999")), str.length(), spannableString.length(), 33);
            viewHolder.f56894o.setText(spannableString);
        } else {
            spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FF0099FF")), str.length(), spannableString.length(), 33);
            viewHolder.f56894o.setText(spannableString);
            viewHolder.f56894o.setOnClickListener(new k(item));
        }
    }

    /* renamed from: t */
    public final void m61738t(p holder, final ReplyMe item) {
        String photo = item.getPhoto();
        int creater_id = item.getCreater_id();
        String creater_name = item.getCreater_name();
        m61721I(holder, ImageUrlBuilder.m98169l(photo).m98180k(120).m98171b());
        holder.f56880a.setOnClickListener(m61725f(creater_id));
        holder.f56881b.setText(m61723d(creater_id, creater_name));
        holder.f56881b.setOnClickListener(m61725f(creater_id));
        m61741w(holder, item);
        m61742x(holder, item.getCreate_time());
        m61734p(holder, item, item.getContent());
        m61713A(holder, item);
        C6784m.m24779o(holder.f56882c, !C26117w.m106867s(item.getNotePartContent()));
        C6784m.m24777m(holder.f56882c, item.getNotePartContent());
        if (item.getNotebook() != null) {
            m61735q(holder, item, item.getNotebook().getName());
        } else {
            m61737s(holder);
        }
        holder.f56889j.setOnClickListener(new i(item));
    }

    /* renamed from: u */
    public final void m61739u(p holder, final ReplyMe item) {
        String photo = item.getPhoto();
        int creater_id = item.getCreater_id();
        String creater_name = item.getCreater_name();
        m61721I(holder, ImageUrlBuilder.m98169l(photo).m98180k(120).m98171b());
        holder.f56880a.setOnClickListener(m61725f(creater_id));
        holder.f56881b.setText(m61723d(creater_id, creater_name));
        holder.f56881b.setOnClickListener(m61725f(creater_id));
        m61741w(holder, item);
        m61742x(holder, item.getCreate_time());
        m61734p(holder, item, item.getContent());
        m61713A(holder, item);
        m61735q(holder, item, "通知");
        holder.f56889j.setOnClickListener(new h(item));
    }

    /* renamed from: w */
    public final void m61741w(p holder, ReplyMe item) {
        if (AccountManager.m97946E().m97969F().getFid().equals(C10882d.f36811a)) {
            holder.f56884e.setVisibility(8);
        } else {
            holder.f56884e.setText(item.getCreaterFacility());
            holder.f56884e.setVisibility(8);
        }
    }

    /* renamed from: z */
    public final void m61744z(p viewHolder, ReplyMe item) {
        if (item.getIsRead() == 1) {
            viewHolder.f56895p.setVisibility(8);
        } else if (item.getInsert_time() > this.f56847e) {
            viewHolder.f56895p.setVisibility(0);
        } else {
            viewHolder.f56895p.setVisibility(8);
        }
    }
}
