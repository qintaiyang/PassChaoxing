package com.chaoxing.mobile.notify.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import ax.C2815a;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.core.util.C6784m;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.main.C16970h;
import com.chaoxing.mobile.notify.bean.Folders;
import com.chaoxing.mobile.notify.bean.NoticeFiltersInfo;
import com.chaoxing.mobile.util.C22796u;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ViewNoticeFolderItem extends LinearLayout {

    /* renamed from: u */
    public static final String f72312u = "ViewNoticeFolderItem";

    /* renamed from: a */
    public TextView f72313a;

    /* renamed from: b */
    public TextView f72314b;

    /* renamed from: c */
    public TextView f72315c;

    /* renamed from: d */
    public TextView f72316d;

    /* renamed from: e */
    public TextView f72317e;

    /* renamed from: f */
    public TextView f72318f;

    /* renamed from: g */
    public ImageView f72319g;

    /* renamed from: h */
    public View f72320h;

    /* renamed from: i */
    public View f72321i;

    /* renamed from: j */
    public ImageView f72322j;

    /* renamed from: k */
    public CheckBox f72323k;

    /* renamed from: l */
    public View f72324l;

    /* renamed from: m */
    public Context f72325m;

    /* renamed from: n */
    public ImageView f72326n;

    /* renamed from: o */
    public InterfaceC19703e f72327o;

    /* renamed from: p */
    public TextView f72328p;

    /* renamed from: q */
    public View f72329q;

    /* renamed from: r */
    public View f72330r;

    /* renamed from: s */
    public TextView f72331s;

    /* renamed from: t */
    public TextView f72332t;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.widget.ViewNoticeFolderItem$a */
    public class C19699a extends C2815a<ArrayList<NoticeFiltersInfo>> {
        public C19699a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.widget.ViewNoticeFolderItem$b */
    public class ViewOnClickListenerC19700b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Folders f72334a;

        public ViewOnClickListenerC19700b(final Folders val$folders) {
            this.f72334a = val$folders;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (CommonUtils.isFastClick()) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            if (ViewNoticeFolderItem.this.f72327o != null) {
                if (this.f72334a.getTop() == 0) {
                    ViewNoticeFolderItem.this.f72327o.mo76099L8(this.f72334a);
                } else {
                    ViewNoticeFolderItem.this.f72327o.mo76143x5(this.f72334a);
                }
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.widget.ViewNoticeFolderItem$c */
    public class ViewOnClickListenerC19701c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Folders f72336a;

        public ViewOnClickListenerC19701c(final Folders val$folders) {
            this.f72336a = val$folders;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (CommonUtils.isFastClick()) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            InterfaceC19703e interfaceC19703e = ViewNoticeFolderItem.this.f72327o;
            if (interfaceC19703e != null) {
                interfaceC19703e.mo76111e2(this.f72336a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.widget.ViewNoticeFolderItem$d */
    public class ViewOnClickListenerC19702d implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Folders f72338a;

        public ViewOnClickListenerC19702d(final Folders val$folders) {
            this.f72338a = val$folders;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (CommonUtils.isFastClick()) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            InterfaceC19703e interfaceC19703e = ViewNoticeFolderItem.this.f72327o;
            if (interfaceC19703e != null) {
                interfaceC19703e.mo76130q4(this.f72338a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.widget.ViewNoticeFolderItem$e */
    public interface InterfaceC19703e {
        /* renamed from: L8 */
        void mo76099L8(Folders folders);

        /* renamed from: e2 */
        void mo76111e2(Folders folders);

        /* renamed from: q4 */
        void mo76130q4(Folders folders);

        /* renamed from: x5 */
        void mo76143x5(Folders folders);
    }

    public ViewNoticeFolderItem(Context context) {
        this(context, null);
    }

    /* renamed from: d */
    public void m77624d() {
        setOrientation(1);
        LayoutInflater.from(getContext()).inflate(C8207R.layout.item_noticefolder, this);
        this.f72320h = findViewById(C8207R.id.itemContainer);
        this.f72321i = findViewById(C8207R.id.viewFront);
        this.f72322j = (ImageView) findViewById(C8207R.id.ivIcon);
        this.f72313a = (TextView) findViewById(C8207R.id.tvName);
        this.f72314b = (TextView) findViewById(C8207R.id.tvStick);
        this.f72315c = (TextView) findViewById(C8207R.id.tvEdit);
        this.f72316d = (TextView) findViewById(C8207R.id.tvTag);
        this.f72318f = (TextView) findViewById(C8207R.id.tv_num_count);
        this.f72319g = (ImageView) findViewById(C8207R.id.icon_next);
        this.f72317e = (TextView) findViewById(C8207R.id.tvDelete);
        this.f72323k = (CheckBox) findViewById(C8207R.id.cb_selected);
        this.f72324l = findViewById(C8207R.id.vCheckArea);
        this.f72326n = (ImageView) findViewById(C8207R.id.iv_sort);
        this.f72328p = (TextView) findViewById(C8207R.id.tv_unread_count);
        this.f72330r = findViewById(C8207R.id.llKeywords);
        this.f72332t = (TextView) findViewById(C8207R.id.tvKeywords);
        this.f72329q = findViewById(C8207R.id.llFrom);
        this.f72331s = (TextView) findViewById(C8207R.id.tvFrom);
    }

    public ViewNoticeFolderItem(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f72325m = context;
        m77624d();
    }

    private void setListener(Folders folders) {
        this.f72314b.setOnClickListener(new ViewOnClickListenerC19700b(folders));
        this.f72315c.setOnClickListener(new ViewOnClickListenerC19701c(folders));
        this.f72317e.setOnClickListener(new ViewOnClickListenerC19702d(folders));
    }

    /* renamed from: a */
    public void m77621a() {
        this.f72320h.setBackgroundResource(C16970h.m65785g(this.f72325m, C8207R.drawable.background));
        this.f72321i.setBackgroundResource(C16970h.m65785g(this.f72325m, C25727R.drawable.selector_list_item));
        this.f72318f.setTextColor(C16970h.m65782d(this.f72325m, C8207R.color.CommentTextColor2));
        this.f72313a.setTextColor(C16970h.m65782d(this.f72325m, C8207R.color.CommentTextColor));
    }

    /* renamed from: b */
    public final List<String> m77622b(String extendParams) {
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArray = new JSONObject(extendParams).getJSONArray("keyword");
            if (jSONArray != null) {
                for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i11);
                    if (jSONObjectOptJSONObject != null) {
                        arrayList.add(jSONObjectOptJSONObject.optString("keyword"));
                    }
                }
            }
            return arrayList;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return arrayList;
        }
    }

    /* renamed from: e */
    public void m77625e(Folders folders, boolean choiceModel) {
        C22796u.m91479f(this.f72313a, folders.getFolderName());
        this.f72313a.setText(folders.getFolderName());
        this.f72318f.setText(folders.getNoticeCount() + "");
        boolean z11 = false;
        this.f72316d.setVisibility(folders.getTop() == 1 ? 0 : 8);
        if (folders.getTop() == 1) {
            this.f72313a.setPadding(0, 0, (int) C6514d.m23592a(getContext(), 34.0f), 0);
        } else {
            this.f72313a.setPadding(0, 0, (int) C6514d.m23592a(getContext(), 2.0f), 0);
        }
        if (folders.getNoReadCount() > 0) {
            this.f72328p.setVisibility(0);
            this.f72328p.setText(folders.getNoReadCount() + "");
        } else {
            this.f72328p.setVisibility(8);
        }
        this.f72321i.setBackgroundResource(C25727R.drawable.selector_list_note_item);
        if (choiceModel) {
            this.f72323k.setVisibility(0);
            this.f72326n.setVisibility(0);
            this.f72319g.setVisibility(8);
            this.f72318f.setVisibility(8);
        } else {
            this.f72323k.setVisibility(8);
            this.f72326n.setVisibility(8);
            this.f72319g.setVisibility(0);
            this.f72318f.setVisibility(0);
        }
        if (TextUtils.isEmpty(folders.getNoticeFilters())) {
            C6784m.m24778n(this.f72329q, 8);
            C6784m.m24778n(this.f72330r, 8);
        } else {
            StringBuilder sb2 = new StringBuilder();
            StringBuilder sb3 = new StringBuilder();
            List<NoticeFiltersInfo> listM77623c = m77623c(folders.getNoticeFilters());
            C6335d.m22919d().m23008u().mo22909i(f72312u, " noticeFilters== " + listM77623c);
            if (listM77623c != null) {
                for (NoticeFiltersInfo noticeFiltersInfo : listM77623c) {
                    if (!TextUtils.isEmpty(noticeFiltersInfo.getName())) {
                        sb2.append(noticeFiltersInfo.getName());
                        sb2.append("、");
                    }
                    if (!TextUtils.isEmpty(noticeFiltersInfo.getKeyword())) {
                        sb3.append(noticeFiltersInfo.getKeyword());
                        sb3.append("、");
                    } else if (!TextUtils.isEmpty(noticeFiltersInfo.getExtendParams())) {
                        List<String> listM77622b = m77622b(noticeFiltersInfo.getExtendParams());
                        if (!C33960f.m137131g(listM77622b)) {
                            Iterator<String> it = listM77622b.iterator();
                            while (it.hasNext()) {
                                sb3.append(it.next());
                                sb3.append("、");
                            }
                        }
                    }
                }
                if (TextUtils.isEmpty(sb2) || sb2.length() <= 0) {
                    C6784m.m24778n(this.f72329q, 8);
                } else {
                    this.f72329q.setVisibility(0);
                    this.f72331s.setText(this.f72325m.getString(C8207R.string.notice_specify_sender) + sb2.substring(0, sb2.length() - 1));
                }
                if (TextUtils.isEmpty(sb3) || sb3.length() <= 0) {
                    C6784m.m24778n(this.f72330r, 8);
                } else {
                    this.f72330r.setVisibility(0);
                    this.f72332t.setText(this.f72325m.getString(C8207R.string.notice_specify_keyword) + sb3.substring(0, sb3.length() - 1));
                }
            }
        }
        if (this.f72329q.getVisibility() == 0 && this.f72330r.getVisibility() == 0) {
            z11 = true;
        }
        m77626f(folders, z11);
        setListener(folders);
    }

    /* renamed from: f */
    public final void m77626f(Folders folders, boolean isIncrease) {
        int i11;
        int i12;
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f72320h.getLayoutParams();
        if (folders.getSendFolder() == 1) {
            this.f72314b.setVisibility(8);
            this.f72315c.setVisibility(8);
            i12 = 0;
        } else {
            if (folders.getTop() == 0) {
                this.f72314b.getLayoutParams().width = (int) C6514d.m23592a(this.f72325m, 56.0f);
                this.f72314b.setText(this.f72325m.getString(C8207R.string.grouplist_Top));
                this.f72314b.setVisibility(0);
                i11 = 56;
            } else {
                this.f72314b.getLayoutParams().width = (int) C6514d.m23592a(this.f72325m, 86.0f);
                this.f72314b.setText(this.f72325m.getString(C8207R.string.grouplist_Unpin));
                this.f72314b.setVisibility(0);
                i11 = 86;
            }
            i12 = i11 + 56;
            this.f72315c.setVisibility(0);
        }
        this.f72317e.setVisibility(0);
        layoutParams.rightMargin = (int) ((-C6514d.m23592a(this.f72325m, i12 + 56)) - 1.0f);
        layoutParams.height = (int) C6514d.m23592a(this.f72325m, isIncrease ? 86.0f : 65.0f);
        this.f72320h.setLayoutParams(layoutParams);
    }

    public void setNoticeFolderItemListener(InterfaceC19703e noticeFolderItemListener) {
        this.f72327o = noticeFolderItemListener;
    }

    /* renamed from: c */
    public final List<NoticeFiltersInfo> m77623c(String noticeFilters) {
        if (TextUtils.isEmpty(noticeFilters)) {
            return null;
        }
        try {
            return (ArrayList) C41243d.m166798a().m107934q(noticeFilters, new C19699a());
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }
}
