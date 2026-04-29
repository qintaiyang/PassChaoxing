package com.chaoxing.mobile.study.home.mainpage2.widget;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.note.NoteGroup;
import com.chaoxing.mobile.settings.C22002o;
import com.chaoxing.mobile.study.home.mainpage2.widget.ShareNotePageIndicator;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import i80.AbstractC33877a;
import i80.InterfaceC33879c;
import i80.InterfaceC33880d;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import net.lucode.hackware.magicindicator.MagicIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ShareNotePageIndicator extends FrameLayout implements View.OnClickListener {

    /* renamed from: a */
    public MagicIndicator f83392a;

    /* renamed from: b */
    public TextView f83393b;

    /* renamed from: c */
    public ImageView f83394c;

    /* renamed from: d */
    public View f83395d;

    /* renamed from: e */
    public InterfaceC22583c f83396e;

    /* renamed from: f */
    public List<NoteGroup> f83397f;

    /* renamed from: g */
    public NoteGroup f83398g;

    /* renamed from: h */
    public AbstractC33877a f83399h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.widget.ShareNotePageIndicator$a */
    public class C22581a implements Comparator<NoteGroup> {
        public C22581a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(NoteGroup o12, NoteGroup o22) {
            if (C26117w.m106867s(o12.getGroupId()) && C26117w.m106867s(o22.getGroupId())) {
                return 0;
            }
            if (C26117w.m106867s(o12.getGroupId()) && !C26117w.m106867s(o22.getGroupId())) {
                return -1;
            }
            if (!C26117w.m106867s(o12.getGroupId()) && C26117w.m106867s(o22.getGroupId())) {
                return 1;
            }
            if (!C26117w.m106867s(o12.getGroupId()) && !C26117w.m106867s(o22.getGroupId()) && ShareNotePageIndicator.this.f83398g != null) {
                if (C26117w.m106852d(o12.getGroupId(), ShareNotePageIndicator.this.f83398g.getGroupId())) {
                    return -1;
                }
                if (C26117w.m106852d(o22.getGroupId(), ShareNotePageIndicator.this.f83398g.getGroupId())) {
                    return 1;
                }
            }
            return 0;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.widget.ShareNotePageIndicator$b */
    public class C22582b extends AbstractC33877a {
        @Override // i80.AbstractC33877a
        /* renamed from: b */
        public InterfaceC33879c mo21813b(Context context) {
            return null;
        }

        public C22582b() {
        }

        @Override // i80.AbstractC33877a
        /* renamed from: a */
        public int mo21812a() {
            if (ShareNotePageIndicator.this.f83397f == null || ShareNotePageIndicator.this.f83397f.isEmpty()) {
                return 0;
            }
            return ShareNotePageIndicator.this.f83397f.size();
        }

        @Override // i80.AbstractC33877a
        /* renamed from: c */
        public InterfaceC33880d mo21814c(Context context, final int index) {
            NoteGroup noteGroup = (NoteGroup) ShareNotePageIndicator.this.f83397f.get(index);
            String name = ((NoteGroup) ShareNotePageIndicator.this.f83397f.get(index)).getName();
            NoteChannelTitleView noteChannelTitleView = new NoteChannelTitleView(context);
            noteChannelTitleView.setTag(name);
            noteChannelTitleView.setNormalColor(Color.parseColor("#999999"));
            noteChannelTitleView.setSelectedColor(Color.parseColor("#FFFFFF"));
            if (name == null || !TextUtils.equals(name, context.getString(C8207R.string.pcenter_notes_all_all))) {
                noteChannelTitleView.setTitle(name != null ? name.toString() : "");
            } else {
                noteChannelTitleView.setTitle(context.getString(C8207R.string.pcenter_notes_all));
            }
            noteChannelTitleView.setTitleBackground(C8207R.drawable.selector_main_pager_title_bg);
            if (ShareNotePageIndicator.this.f83398g != null && noteGroup != null && ShareNotePageIndicator.this.f83398g.getId() == noteGroup.getId() && TextUtils.equals(ShareNotePageIndicator.this.f83398g.getGroupId(), noteGroup.getGroupId())) {
                ShareNotePageIndicator.this.f83392a.m156238c(index);
                ShareNotePageIndicator.this.setCurrentItem(index);
            }
            noteChannelTitleView.setOnClickListener(new View.OnClickListener() { // from class: zn.e
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ShareNotePageIndicator.C22582b.m90322i(this.f152463a, index, view);
                }
            });
            return noteChannelTitleView;
        }

        /* renamed from: i */
        public static /* synthetic */ void m90322i(C22582b c22582b, int i11, View view) {
            c22582b.getClass();
            NBSActionInstrumentation.onClickEventEnter(view);
            if (ShareNotePageIndicator.this.f83396e != null) {
                ShareNotePageIndicator.this.f83396e.mo71253P7((NoteGroup) ShareNotePageIndicator.this.f83397f.get(i11));
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.widget.ShareNotePageIndicator$c */
    public interface InterfaceC22583c {
        /* renamed from: E */
        void mo71243E(View view);

        /* renamed from: P7 */
        void mo71253P7(NoteGroup noteGroup);
    }

    public ShareNotePageIndicator(@NonNull Context context) {
        this(context, null);
    }

    public ShareNotePageIndicator(@NonNull Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: f */
    public NoteGroup m90314f(int type, String groupId) {
        for (NoteGroup noteGroup : this.f83397f) {
            if (noteGroup.getId() == type && m90313e(noteGroup.getGroupId(), groupId)) {
                return noteGroup;
            }
        }
        if (this.f83397f.isEmpty()) {
            return null;
        }
        return this.f83397f.get(0);
    }

    /* renamed from: g */
    public void m90315g(boolean withAnim) {
        setVisibility(8);
    }

    public NoteGroup getCurrentNoteGroup() {
        NoteGroup noteGroup = this.f83398g;
        if (noteGroup == null || noteGroup.getId() == 21) {
            this.f83398g = m90314f(1, "");
        }
        return this.f83398g;
    }

    public List<NoteGroup> getNoteGroups() {
        return this.f83397f;
    }

    /* renamed from: h */
    public final void m90316h() {
        this.f83393b.setOnClickListener(this);
    }

    /* renamed from: j */
    public void m90318j() {
        this.f83399h.m136930e();
    }

    /* renamed from: k */
    public void m90319k(boolean withAnim) {
        if (withAnim) {
            startAnimation(AnimationUtils.loadAnimation(getContext(), C8207R.anim.anim_indicator_in));
        }
        setVisibility(0);
    }

    /* renamed from: l */
    public final void m90320l() {
        Collections.sort(this.f83397f, new C22581a());
    }

    public void setCurrentItem(int index) {
        this.f83392a.m156238c(index);
    }

    public void setCurrentNoteGroup(NoteGroup currentNoteGroup) {
        this.f83398g = currentNoteGroup;
        if (C26117w.m106867s(currentNoteGroup.getGroupId())) {
            this.f83399h.m136930e();
        } else {
            m90320l();
            this.f83399h.m136930e();
        }
    }

    public void setNoteGroups(List<NoteGroup> groupList) {
        if (groupList == null || groupList.isEmpty()) {
            this.f83397f.clear();
        } else {
            this.f83397f.clear();
            for (NoteGroup noteGroup : groupList) {
                if (noteGroup.getId() != 21) {
                    this.f83397f.add(noteGroup);
                }
            }
        }
        m90320l();
        this.f83399h.m136930e();
    }

    public void setOnIndicatorCallback(InterfaceC22583c onIndicatorCallback) {
        this.f83396e = onIndicatorCallback;
    }

    public void setShowBottomDivider(boolean isShowBottomDivider) {
        this.f83395d.setVisibility(isShowBottomDivider ? 0 : 8);
    }

    public void setShowMoreButton(boolean isShowMoreButton) {
        this.f83393b.setVisibility(isShowMoreButton ? 0 : 8);
        this.f83394c.setVisibility(isShowMoreButton ? 0 : 8);
        ViewGroup.LayoutParams layoutParams = this.f83392a.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = isShowMoreButton ? (int) C6514d.m23592a(getContext(), 36.0f) : 0;
        }
    }

    public ShareNotePageIndicator(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f83397f = new ArrayList();
        this.f83399h = new C22582b();
        m90317i();
        m90316h();
    }

    /* renamed from: e */
    public final boolean m90313e(String str1, String str2) {
        if (TextUtils.isEmpty(str1) && TextUtils.isEmpty(str2)) {
            return true;
        }
        return TextUtils.equals(str1, str2);
    }

    /* renamed from: i */
    public final void m90317i() {
        View.inflate(getContext(), C8207R.layout.view_share_page_indicator, this);
        this.f83392a = (MagicIndicator) findViewById(C8207R.id.indicator_channel);
        this.f83393b = (TextView) findViewById(C8207R.id.tv_more);
        this.f83394c = (ImageView) findViewById(C8207R.id.iv_divider);
        if (!C22002o.m87784a().m87790f(getContext())) {
            this.f83394c.setImageResource(C8207R.drawable.mainpage_channel_mask);
        } else {
            this.f83394c.setImageResource(0);
        }
        this.f83395d = findViewById(C8207R.id.view_divider);
        CommonNavigator commonNavigator = new CommonNavigator(getContext());
        commonNavigator.setAdapter(this.f83399h);
        commonNavigator.setAdjustMode(false);
        commonNavigator.setIndicatorOnTop(false);
        this.f83392a.setNavigator(commonNavigator);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        InterfaceC22583c interfaceC22583c;
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.getId() == C8207R.id.tv_more && (interfaceC22583c = this.f83396e) != null) {
            interfaceC22583c.mo71243E(v11);
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}
