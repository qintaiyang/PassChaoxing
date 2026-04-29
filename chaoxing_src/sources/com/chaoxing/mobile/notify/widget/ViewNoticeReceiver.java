package com.chaoxing.mobile.notify.widget;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.core.util.C6784m;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.library.helper.C8162a;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.model.AttChatGroup;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.notify.bean.NoticePersonnelInfo;
import com.chaoxing.mobile.notify.bean.SelReceiverInfo;
import com.chaoxing.mobile.notify.widget.ContactsCompletionInputView;
import com.chaoxing.mobile.notify.widget.WordWrapViewReceiver;
import com.chaoxing.study.contacts.C24169d;
import com.chaoxing.study.contacts.CommonReceiver;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.ContactsDepartmentInfo;
import com.chaoxing.study.contacts.SelDataInfo;
import com.chaoxing.study.contacts.SelPersonInfo;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ViewNoticeReceiver extends LinearLayout {

    /* renamed from: a */
    public int f72396a;

    /* renamed from: b */
    public int f72397b;

    /* renamed from: c */
    public WordWrapViewReceiver f72398c;

    /* renamed from: d */
    public WordWrapViewReceiver f72399d;

    /* renamed from: e */
    public View f72400e;

    /* renamed from: f */
    public View f72401f;

    /* renamed from: g */
    public final Context f72402g;

    /* renamed from: h */
    public InterfaceC19714c f72403h;

    /* renamed from: i */
    public int f72404i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.widget.ViewNoticeReceiver$a */
    public class C19712a implements WordWrapViewReceiver.InterfaceC19724g {
        public C19712a() {
        }

        @Override // com.chaoxing.mobile.notify.widget.WordWrapViewReceiver.InterfaceC19724g
        /* renamed from: a */
        public void mo77662a(ContactPersonInfo personInfo) {
            if (ViewNoticeReceiver.this.f72403h != null) {
                ViewNoticeReceiver.this.f72403h.mo75435a(personInfo);
            }
        }

        @Override // com.chaoxing.mobile.notify.widget.WordWrapViewReceiver.InterfaceC19724g
        /* renamed from: b */
        public void mo77663b(Clazz clazz) {
            if (ViewNoticeReceiver.this.f72403h != null) {
                ViewNoticeReceiver.this.f72403h.mo75436b(clazz);
            }
        }

        @Override // com.chaoxing.mobile.notify.widget.WordWrapViewReceiver.InterfaceC19724g
        /* renamed from: c */
        public void mo77664c() {
            if (ViewNoticeReceiver.this.f72403h != null) {
                ViewNoticeReceiver.this.f72403h.mo75437c();
            }
        }

        @Override // com.chaoxing.mobile.notify.widget.WordWrapViewReceiver.InterfaceC19724g
        /* renamed from: d */
        public void mo77665d() {
            if (ViewNoticeReceiver.this.f72403h != null) {
                ViewNoticeReceiver.this.f72403h.mo75439e(true);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.widget.ViewNoticeReceiver$b */
    public class C19713b implements WordWrapViewReceiver.InterfaceC19724g {
        public C19713b() {
        }

        @Override // com.chaoxing.mobile.notify.widget.WordWrapViewReceiver.InterfaceC19724g
        /* renamed from: a */
        public void mo77662a(ContactPersonInfo personInfo) {
            if (ViewNoticeReceiver.this.f72403h != null) {
                ViewNoticeReceiver.this.f72403h.mo75435a(personInfo);
            }
        }

        @Override // com.chaoxing.mobile.notify.widget.WordWrapViewReceiver.InterfaceC19724g
        /* renamed from: b */
        public void mo77663b(Clazz clazz) {
            if (ViewNoticeReceiver.this.f72403h != null) {
                ViewNoticeReceiver.this.f72403h.mo75436b(clazz);
            }
        }

        @Override // com.chaoxing.mobile.notify.widget.WordWrapViewReceiver.InterfaceC19724g
        /* renamed from: c */
        public void mo77664c() {
            if (ViewNoticeReceiver.this.f72403h != null) {
                ViewNoticeReceiver.this.f72403h.mo75437c();
            }
        }

        @Override // com.chaoxing.mobile.notify.widget.WordWrapViewReceiver.InterfaceC19724g
        /* renamed from: d */
        public void mo77665d() {
            if (ViewNoticeReceiver.this.f72403h != null) {
                ViewNoticeReceiver.this.f72403h.mo75439e(false);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.widget.ViewNoticeReceiver$c */
    public interface InterfaceC19714c {
        /* renamed from: a */
        void mo75435a(ContactPersonInfo personInfo);

        /* renamed from: b */
        void mo75436b(Clazz clazz);

        /* renamed from: c */
        void mo75437c();

        /* renamed from: d */
        void mo75438d(int offset);

        /* renamed from: e */
        void mo75439e(boolean receiver);
    }

    public ViewNoticeReceiver(Context context) {
        this(context, null);
    }

    /* renamed from: d */
    public static /* synthetic */ void m77641d(ViewNoticeReceiver viewNoticeReceiver) {
        InterfaceC19714c interfaceC19714c;
        int[] iArr = new int[2];
        viewNoticeReceiver.f72398c.f72449j.getLocationOnScreen(iArr);
        int height = (int) ((C6515e.m23597b(C6515e.m23600e(viewNoticeReceiver.getContext())).getHeight() - viewNoticeReceiver.f72404i) - C6514d.m23592a(viewNoticeReceiver.f72402g, 48.0f));
        int iM23599d = (int) (C6515e.m23599d(viewNoticeReceiver.f72402g) + C6514d.m23592a(viewNoticeReceiver.f72402g, 48.0f) + viewNoticeReceiver.f72398c.f72449j.getMeasuredHeight());
        int i11 = iArr[1];
        if (i11 > height) {
            InterfaceC19714c interfaceC19714c2 = viewNoticeReceiver.f72403h;
            if (interfaceC19714c2 != null) {
                interfaceC19714c2.mo75438d(i11 - height);
                return;
            }
            return;
        }
        if (i11 >= iM23599d || (interfaceC19714c = viewNoticeReceiver.f72403h) == null) {
            return;
        }
        interfaceC19714c.mo75438d(i11 - iM23599d);
    }

    /* renamed from: g */
    public static /* synthetic */ void m77644g(ViewNoticeReceiver viewNoticeReceiver) {
        InterfaceC19714c interfaceC19714c;
        int[] iArr = new int[2];
        viewNoticeReceiver.f72399d.f72449j.getLocationOnScreen(iArr);
        int height = (int) ((C6515e.m23597b(C6515e.m23600e(viewNoticeReceiver.f72402g)).getHeight() - viewNoticeReceiver.f72404i) - C6514d.m23592a(viewNoticeReceiver.f72402g, 48.0f));
        int iM23599d = (int) (C6515e.m23599d(viewNoticeReceiver.f72402g) + C6514d.m23592a(viewNoticeReceiver.f72402g, 48.0f) + viewNoticeReceiver.f72399d.f72449j.getMeasuredHeight());
        int i11 = iArr[1];
        if (i11 > height) {
            InterfaceC19714c interfaceC19714c2 = viewNoticeReceiver.f72403h;
            if (interfaceC19714c2 != null) {
                interfaceC19714c2.mo75438d(i11 - height);
                return;
            }
            return;
        }
        if (i11 >= iM23599d || (interfaceC19714c = viewNoticeReceiver.f72403h) == null) {
            return;
        }
        interfaceC19714c.mo75438d(i11 - iM23599d);
    }

    /* renamed from: q */
    public final int m77654q(View view) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        return iArr[1];
    }

    /* renamed from: s */
    public final int m77656s(Rect[] rects, float x11, float y11) {
        if (rects == null) {
            return -1;
        }
        for (int i11 = 0; i11 < rects.length; i11++) {
            if (rects[i11].contains((int) x11, (int) y11)) {
                return i11;
            }
        }
        return -1;
    }

    /* renamed from: w */
    public void m77660w(int x11, int y11, int type, int index) {
        Rect rect = new Rect(this.f72398c.getLeft(), m77654q(this.f72398c), this.f72398c.getRight(), m77654q(this.f72398c) + this.f72398c.getHeight());
        Rect rect2 = new Rect(this.f72399d.getLeft(), m77654q(this.f72399d), this.f72399d.getRight(), m77654q(this.f72399d) + this.f72399d.getHeight());
        int size = this.f72398c.f72447h.getSelDataInfo().size();
        Rect[] rectArr = new Rect[size];
        int i11 = 0;
        while (i11 < size) {
            int i12 = i11 + 1;
            View childAt = this.f72398c.getChildAt(i12);
            rectArr[i11] = new Rect(childAt.getLeft() + this.f72396a, m77654q(childAt), childAt.getRight() + this.f72396a, m77654q(childAt) + childAt.getHeight());
            i11 = i12;
        }
        int size2 = this.f72399d.f72447h.getSelDataInfo().size();
        Rect[] rectArr2 = new Rect[size2];
        int i13 = 0;
        while (i13 < size2) {
            int i14 = i13 + 1;
            View childAt2 = this.f72399d.getChildAt(i14);
            rectArr2[i13] = new Rect(childAt2.getLeft() + this.f72396a, m77654q(childAt2), childAt2.getRight() + this.f72396a, m77654q(childAt2) + childAt2.getHeight());
            i13 = i14;
            size2 = size2;
        }
        boolean zContains = rect.contains(x11, y11);
        boolean zContains2 = rect2.contains(x11, y11);
        float f11 = x11;
        float f12 = y11;
        int iM77656s = m77656s(rectArr, f11, f12);
        int iM77656s2 = m77656s(rectArr2, f11, f12);
        if (type == 0) {
            this.f72398c.f72449j.setVisibility(0);
            this.f72398c.getChildAt(index).setVisibility(0);
            SelDataInfo selDataInfo = this.f72398c.f72447h.getSelDataInfo();
            if (zContains) {
                if (iM77656s != -1) {
                    SelReceiverInfo selReceiverInfoRemove = selDataInfo.remove(index - 1);
                    if (iM77656s < selDataInfo.size()) {
                        selDataInfo.add(iM77656s, selReceiverInfoRemove);
                    } else {
                        selDataInfo.add(selReceiverInfoRemove);
                    }
                    this.f72398c.m77687q();
                    return;
                }
                return;
            }
            if (zContains2) {
                SelReceiverInfo selReceiverInfo = selDataInfo.get(index - 1);
                Parcelable obj = selReceiverInfo.getObj();
                this.f72398c.f72447h.removeItem(obj);
                this.f72398c.m77687q();
                if (m77648k(selReceiverInfo, this.f72399d.f72447h)) {
                    return;
                }
                if (iM77656s2 != -1) {
                    this.f72399d.f72447h.getSelDataInfo().add(iM77656s2, selReceiverInfo);
                    this.f72399d.f72447h.addItem(obj);
                } else {
                    this.f72399d.f72447h.getSelDataInfo().add(selReceiverInfo);
                    this.f72399d.f72447h.addItem(obj);
                }
                this.f72399d.m77687q();
                return;
            }
            return;
        }
        this.f72399d.f72449j.setVisibility(0);
        this.f72399d.getChildAt(index).setVisibility(0);
        SelDataInfo selDataInfo2 = this.f72399d.f72447h.getSelDataInfo();
        if (zContains2) {
            if (iM77656s2 != -1) {
                SelReceiverInfo selReceiverInfoRemove2 = selDataInfo2.remove(index - 1);
                if (iM77656s2 < selDataInfo2.size()) {
                    selDataInfo2.add(iM77656s2, selReceiverInfoRemove2);
                } else {
                    selDataInfo2.add(selReceiverInfoRemove2);
                }
                this.f72399d.m77687q();
                return;
            }
            return;
        }
        if (zContains) {
            SelReceiverInfo selReceiverInfo2 = selDataInfo2.get(index - 1);
            Parcelable obj2 = selReceiverInfo2.getObj();
            this.f72399d.f72447h.removeItem(obj2);
            this.f72399d.m77687q();
            if (m77648k(selReceiverInfo2, this.f72398c.f72447h)) {
                return;
            }
            if (iM77656s != -1) {
                this.f72398c.f72447h.getSelDataInfo().add(iM77656s, selReceiverInfo2);
                this.f72398c.f72447h.addItem(obj2);
            } else {
                this.f72398c.f72447h.getSelDataInfo().add(selReceiverInfo2);
                this.f72398c.f72447h.addItem(obj2);
            }
            this.f72398c.m77687q();
        }
    }

    public ViewNoticeReceiver(Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: a */
    public static /* synthetic */ void m77638a(ViewNoticeReceiver viewNoticeReceiver, boolean z11) {
        if (!z11) {
            viewNoticeReceiver.getClass();
            return;
        }
        viewNoticeReceiver.f72399d.f72449j.getLocationOnScreen(new int[2]);
        int iM23599d = (int) (((r0[1] - C6515e.m23599d(viewNoticeReceiver.f72402g)) - C6514d.m23592a(viewNoticeReceiver.f72402g, 73.0f)) + (viewNoticeReceiver.f72399d.f72449j.getMeasuredHeight() / 2));
        InterfaceC19714c interfaceC19714c = viewNoticeReceiver.f72403h;
        if (interfaceC19714c != null) {
            interfaceC19714c.mo75438d(iM23599d);
        }
    }

    /* renamed from: b */
    public static /* synthetic */ boolean m77639b(ViewNoticeReceiver viewNoticeReceiver, Activity activity, boolean z11, int i11) {
        viewNoticeReceiver.f72404i = i11;
        return false;
    }

    /* renamed from: c */
    public static /* synthetic */ void m77640c(ViewNoticeReceiver viewNoticeReceiver, boolean z11) {
        if (!z11) {
            viewNoticeReceiver.getClass();
            return;
        }
        viewNoticeReceiver.f72398c.f72449j.getLocationOnScreen(new int[2]);
        int iM23599d = (int) (((r0[1] - C6515e.m23599d(viewNoticeReceiver.f72402g)) - C6514d.m23592a(viewNoticeReceiver.f72402g, 73.0f)) + (viewNoticeReceiver.f72398c.f72449j.getMeasuredHeight() / 2));
        InterfaceC19714c interfaceC19714c = viewNoticeReceiver.f72403h;
        if (interfaceC19714c != null) {
            interfaceC19714c.mo75438d(iM23599d);
        }
    }

    /* renamed from: e */
    public static /* synthetic */ void m77642e(ViewNoticeReceiver viewNoticeReceiver, boolean z11) {
        if (z11) {
            viewNoticeReceiver.getClass();
        } else {
            viewNoticeReceiver.m77652o();
        }
    }

    /* renamed from: f */
    public static /* synthetic */ void m77643f(ViewNoticeReceiver viewNoticeReceiver, boolean z11) {
        if (z11) {
            viewNoticeReceiver.getClass();
        } else {
            viewNoticeReceiver.m77653p();
        }
    }

    /* renamed from: l */
    public void m77649l() {
        this.f72399d.m77680j();
    }

    /* renamed from: m */
    public void m77650m() {
        this.f72398c.m77680j();
    }

    /* renamed from: n */
    public void m77651n() {
        this.f72398c.m77685o(false);
        this.f72399d.m77685o(false);
    }

    /* renamed from: o */
    public final void m77652o() {
        this.f72398c.f72449j.requestFocus();
        ContactsCompletionInputView contactsCompletionInputView = this.f72398c.f72449j;
        contactsCompletionInputView.setSelection(contactsCompletionInputView.getText().length());
        C8162a.m31305e(this.f72398c.f72449j);
        C24169d.m98307S(this.f72402g).m98365h0(null);
    }

    /* renamed from: p */
    public final void m77653p() {
        this.f72399d.f72449j.requestFocus();
        ContactsCompletionInputView contactsCompletionInputView = this.f72399d.f72449j;
        contactsCompletionInputView.setSelection(contactsCompletionInputView.getText().length());
        C8162a.m31305e(this.f72399d.f72449j);
        C24169d.m98307S(this.f72402g).m98365h0(null);
    }

    /* renamed from: r */
    public Point m77655r(int type, int index) {
        Point point = new Point();
        if (type == 0) {
            View childAt = this.f72398c.getChildAt(index);
            point.x = childAt.getLeft() + this.f72396a + (childAt.getWidth() / 2);
            point.y = (int) (((m77654q(childAt) - C6515e.m23599d(getContext())) - C6514d.m23592a(getContext(), 48.0f)) + (childAt.getHeight() / 2));
            return point;
        }
        View childAt2 = this.f72399d.getChildAt(index);
        point.x = childAt2.getLeft() + this.f72396a + (childAt2.getWidth() / 2);
        point.y = (int) (((m77654q(childAt2) - C6515e.m23599d(getContext())) - C6514d.m23592a(getContext(), 48.0f)) + (childAt2.getHeight() / 2));
        return point;
    }

    public void setReceiverListener(InterfaceC19714c receiverListener) {
        this.f72403h = receiverListener;
    }

    public void setViewWordwrapCsVisibility(boolean visible) {
        C6784m.m24779o(this.f72399d, visible);
        C6784m.m24779o(this.f72401f, visible);
    }

    /* renamed from: t */
    public final void m77657t(Context context) {
        this.f72396a = (int) C6514d.m23592a(context, 15.0f);
        this.f72397b = (int) C6514d.m23592a(context, 6.0f);
        this.f72398c = new WordWrapViewReceiver(context);
        this.f72399d = new WordWrapViewReceiver(context);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        int i11 = this.f72396a;
        layoutParams.leftMargin = i11;
        layoutParams.rightMargin = i11;
        int i12 = this.f72397b;
        layoutParams.topMargin = i12;
        layoutParams.bottomMargin = i12;
        View view = new View(context);
        this.f72400e = view;
        view.setBackgroundColor(Color.parseColor("#99ccff"));
        View view2 = new View(context);
        this.f72401f = view2;
        view2.setBackgroundColor(Color.parseColor("#99ccff"));
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, 1);
        int i13 = this.f72396a;
        layoutParams2.leftMargin = i13;
        layoutParams2.rightMargin = i13;
        addView(this.f72398c, layoutParams);
        addView(this.f72400e, layoutParams2);
        addView(this.f72399d, layoutParams);
        addView(this.f72401f, layoutParams2);
        this.f72399d.setType(1);
        C8162a.m31304d((Activity) context, new C8162a.d() { // from class: com.chaoxing.mobile.notify.widget.s
            @Override // com.chaoxing.library.helper.C8162a.d
            /* renamed from: Y0 */
            public final boolean mo31060Y0(Activity activity, boolean z11, int i14) {
                return ViewNoticeReceiver.m77639b(this.f72581a, activity, z11, i14);
            }
        });
    }

    /* renamed from: u */
    public void m77658u(boolean allowDrag, final boolean canChangeReceiver, boolean showCc) {
        this.f72398c.setTextStr(C8207R.string.pcenter_message_Tosomeone_d);
        this.f72399d.setTextStr(C8207R.string.pcenter_message_Duplicate);
        if (allowDrag) {
            this.f72398c.setAllowDrag(false);
            this.f72399d.setAllowDrag(false);
        }
        if (canChangeReceiver) {
            this.f72398c.f72453n.setVisibility(8);
            this.f72398c.setClickable(false);
            this.f72398c.setCanChangeReceiver(false);
            this.f72398c.setAllowDrag(false);
            this.f72399d.f72453n.setVisibility(8);
            this.f72399d.setClickable(false);
            this.f72399d.setCanChangeReceiver(false);
            this.f72399d.setAllowDrag(false);
            if (showCc) {
                this.f72399d.setVisibility(8);
                this.f72401f.setVisibility(8);
            }
        } else {
            this.f72399d.f72453n.setVisibility(8);
        }
        this.f72398c.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.notify.widget.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewNoticeReceiver.m77645h(this.f72572a, canChangeReceiver, view);
            }
        });
        this.f72399d.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.notify.widget.n
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewNoticeReceiver.m77646i(this.f72574a, canChangeReceiver, view);
            }
        });
        this.f72398c.f72449j.setOnPopStateChangeListener(new ContactsCompletionInputView.InterfaceC19662b() { // from class: com.chaoxing.mobile.notify.widget.o
            @Override // com.chaoxing.mobile.notify.widget.ContactsCompletionInputView.InterfaceC19662b
            /* renamed from: a */
            public final void mo77498a(boolean z11) {
                ViewNoticeReceiver.m77640c(this.f72576a, z11);
            }
        });
        this.f72399d.f72449j.setOnPopStateChangeListener(new ContactsCompletionInputView.InterfaceC19662b() { // from class: com.chaoxing.mobile.notify.widget.p
            @Override // com.chaoxing.mobile.notify.widget.ContactsCompletionInputView.InterfaceC19662b
            /* renamed from: a */
            public final void mo77498a(boolean z11) {
                ViewNoticeReceiver.m77638a(this.f72577a, z11);
            }
        });
        this.f72398c.setItemListener(new C19712a());
        this.f72399d.setItemListener(new C19713b());
    }

    /* renamed from: v */
    public void m77659v(boolean receiver, SelPersonInfo selPersonInfo) {
        if (receiver) {
            this.f72398c.setSelPersonInfo(selPersonInfo);
            this.f72398c.m77687q();
        } else {
            this.f72399d.setSelPersonInfo(selPersonInfo);
            this.f72399d.m77687q();
        }
    }

    /* renamed from: x */
    public void m77661x(List<NoticePersonnelInfo> sendsList, List<NoticePersonnelInfo> toccsList) {
        this.f72398c.setSummeryData(sendsList);
        this.f72399d.setSummeryData(toccsList);
    }

    public ViewNoticeReceiver(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        setOrientation(1);
        m77657t(context);
        this.f72402g = context;
    }

    /* renamed from: h */
    public static /* synthetic */ void m77645h(final ViewNoticeReceiver viewNoticeReceiver, final boolean z11, View view) {
        viewNoticeReceiver.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        viewNoticeReceiver.f72399d.setFocus(false);
        viewNoticeReceiver.f72398c.setFocus(true);
        viewNoticeReceiver.f72399d.m77685o(false);
        viewNoticeReceiver.f72398c.m77685o(true);
        viewNoticeReceiver.postDelayed(new Runnable() { // from class: com.chaoxing.mobile.notify.widget.q
            @Override // java.lang.Runnable
            public final void run() {
                ViewNoticeReceiver.m77642e(this.f72578a, z11);
            }
        }, 100L);
        viewNoticeReceiver.postDelayed(new Runnable() { // from class: com.chaoxing.mobile.notify.widget.r
            @Override // java.lang.Runnable
            public final void run() {
                ViewNoticeReceiver.m77641d(this.f72580a);
            }
        }, 200L);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: i */
    public static /* synthetic */ void m77646i(final ViewNoticeReceiver viewNoticeReceiver, final boolean z11, View view) {
        viewNoticeReceiver.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        viewNoticeReceiver.f72398c.setFocus(false);
        viewNoticeReceiver.f72399d.setFocus(true);
        viewNoticeReceiver.f72398c.m77685o(false);
        viewNoticeReceiver.f72399d.m77685o(true);
        viewNoticeReceiver.postDelayed(new Runnable() { // from class: com.chaoxing.mobile.notify.widget.t
            @Override // java.lang.Runnable
            public final void run() {
                ViewNoticeReceiver.m77643f(this.f72582a, z11);
            }
        }, 100L);
        viewNoticeReceiver.postDelayed(new Runnable() { // from class: com.chaoxing.mobile.notify.widget.u
            @Override // java.lang.Runnable
            public final void run() {
                ViewNoticeReceiver.m77644g(this.f72584a);
            }
        }, 200L);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: k */
    public final boolean m77648k(SelReceiverInfo info, SelPersonInfo selPersonInfo) {
        Parcelable obj = info.getObj();
        if (obj instanceof ContactPersonInfo) {
            Iterator<ContactPersonInfo> it = selPersonInfo.list_person.iterator();
            while (it.hasNext()) {
                if (it.next().equals(obj)) {
                    return true;
                }
            }
            return false;
        }
        if (obj instanceof Clazz) {
            Iterator<Clazz> it2 = selPersonInfo.list_clazz.iterator();
            while (it2.hasNext()) {
                if (it2.next().equals(obj)) {
                    return true;
                }
            }
            return false;
        }
        if (obj instanceof AttChatGroup) {
            Iterator<AttChatGroup> it3 = selPersonInfo.list_chat_group.iterator();
            while (it3.hasNext()) {
                if (it3.next().equals(obj)) {
                    return true;
                }
            }
            return false;
        }
        if (obj instanceof Group) {
            Iterator<Group> it4 = selPersonInfo.list_group.iterator();
            while (it4.hasNext()) {
                if (it4.next().equals(obj)) {
                    return true;
                }
            }
            return false;
        }
        if (obj instanceof ContactsDepartmentInfo) {
            Iterator<ContactsDepartmentInfo> it5 = selPersonInfo.list_dept.iterator();
            while (it5.hasNext()) {
                if (it5.next().equals(obj)) {
                    return true;
                }
            }
            return false;
        }
        if (obj instanceof CommonReceiver) {
            Iterator<CommonReceiver> it6 = selPersonInfo.list_common.iterator();
            while (it6.hasNext()) {
                if (it6.next().equals(obj)) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }
}
