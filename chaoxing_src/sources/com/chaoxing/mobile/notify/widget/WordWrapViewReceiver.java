package com.chaoxing.mobile.notify.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.model.AttChatGroup;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.notify.C19065e;
import com.chaoxing.mobile.notify.bean.NoticePersonnelInfo;
import com.chaoxing.mobile.notify.p239ui.ContactsCompletionAdapter;
import com.chaoxing.study.contacts.CommonReceiver;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.ContactsDepartmentInfo;
import com.chaoxing.study.contacts.MultipleUnitsInfo;
import com.chaoxing.study.contacts.SelDataInfo;
import com.chaoxing.study.contacts.SelPersonInfo;
import com.chaoxing.study.contacts.bean.AllowConfig;
import com.chaoxing.study.contacts.manager.C24184c;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.greenrobot.eventbus.EventBus;
import p658ik.C33983e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class WordWrapViewReceiver extends ViewGroup implements AdapterView.OnItemClickListener {

    /* renamed from: v */
    public static final int f72438v = 0;

    /* renamed from: w */
    public static final int f72439w = 1;

    /* renamed from: a */
    public int f72440a;

    /* renamed from: b */
    public int f72441b;

    /* renamed from: c */
    public int f72442c;

    /* renamed from: d */
    public int f72443d;

    /* renamed from: e */
    public int f72444e;

    /* renamed from: f */
    public List<Integer> f72445f;

    /* renamed from: g */
    public List<NoticePersonnelInfo> f72446g;

    /* renamed from: h */
    public SelPersonInfo f72447h;

    /* renamed from: i */
    public InterfaceC19724g f72448i;

    /* renamed from: j */
    public ContactsCompletionInputView f72449j;

    /* renamed from: k */
    public boolean f72450k;

    /* renamed from: l */
    public View f72451l;

    /* renamed from: m */
    public TextView f72452m;

    /* renamed from: n */
    public View f72453n;

    /* renamed from: o */
    public boolean f72454o;

    /* renamed from: p */
    public int f72455p;

    /* renamed from: q */
    public View f72456q;

    /* renamed from: r */
    public boolean f72457r;

    /* renamed from: s */
    public int f72458s;

    /* renamed from: t */
    public boolean f72459t;

    /* renamed from: u */
    public View.OnLongClickListener f72460u;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.widget.WordWrapViewReceiver$a */
    public class ViewOnKeyListenerC19718a implements View.OnKeyListener {
        public ViewOnKeyListenerC19718a() {
        }

        @Override // android.view.View.OnKeyListener
        public boolean onKey(View v11, int keyCode, KeyEvent event) {
            if (keyCode != 67 || event.getAction() != 0 || WordWrapViewReceiver.this.f72449j.getSelectionEnd() != 0) {
                return false;
            }
            SelDataInfo selDataInfo = WordWrapViewReceiver.this.f72447h.getSelDataInfo();
            if (selDataInfo.size() <= 0) {
                return false;
            }
            Parcelable obj = selDataInfo.get(selDataInfo.size() - 1).getObj();
            if (WordWrapViewReceiver.this.m77678h(obj)) {
                return true;
            }
            WordWrapViewReceiver.this.f72447h.removeItem(obj);
            WordWrapViewReceiver.this.m77687q();
            WordWrapViewReceiver.this.f72449j.requestFocus();
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.widget.WordWrapViewReceiver$b */
    public class ViewOnClickListenerC19719b implements View.OnClickListener {
        public ViewOnClickListenerC19719b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (WordWrapViewReceiver.this.f72448i != null) {
                WordWrapViewReceiver.this.f72448i.mo77665d();
                WordWrapViewReceiver.this.requestFocus();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.widget.WordWrapViewReceiver$c */
    public class ViewOnLongClickListenerC19720c implements View.OnLongClickListener {
        public ViewOnLongClickListenerC19720c() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v11) {
            NBSActionInstrumentation.onLongClickEventEnter(v11);
            if (!WordWrapViewReceiver.this.f72454o) {
                NBSActionInstrumentation.onLongClickEventExit();
                return false;
            }
            int size = WordWrapViewReceiver.this.f72447h.getSelDataInfo().size();
            int i11 = 0;
            while (i11 < size) {
                i11++;
                View childAt = WordWrapViewReceiver.this.getChildAt(i11);
                if (childAt instanceof ItemReceiver) {
                    ((ItemReceiver) childAt).setSelected(false);
                }
            }
            Bitmap bitmapM77683m = WordWrapViewReceiver.this.m77683m(v11);
            v11.setVisibility(4);
            EventBus.getDefault().post(new C33983e(WordWrapViewReceiver.this.getContext(), bitmapM77683m, WordWrapViewReceiver.this.f72455p, WordWrapViewReceiver.this.indexOfChild(v11)));
            NBSActionInstrumentation.onLongClickEventExit();
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.widget.WordWrapViewReceiver$d */
    public class ViewOnClickListenerC19721d implements View.OnClickListener {
        public ViewOnClickListenerC19721d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            WordWrapViewReceiver.this.m77680j();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.widget.WordWrapViewReceiver$e */
    public class ViewOnClickListenerC19722e implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ItemReceiver f72465a;

        public ViewOnClickListenerC19722e(final ItemReceiver val$itemReceiver) {
            this.f72465a = val$itemReceiver;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (!WordWrapViewReceiver.this.f72450k) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            int size = WordWrapViewReceiver.this.f72447h.getSelDataInfo().size();
            int i11 = 0;
            while (i11 < size) {
                i11++;
                View childAt = WordWrapViewReceiver.this.getChildAt(i11);
                if (childAt instanceof ItemReceiver) {
                    ItemReceiver itemReceiver = (ItemReceiver) childAt;
                    if (itemReceiver == this.f72465a && !itemReceiver.isSelected()) {
                        itemReceiver.setSelected(true);
                    } else {
                        itemReceiver.setSelected(false);
                    }
                }
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.widget.WordWrapViewReceiver$f */
    public class ViewOnClickListenerC19723f implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Parcelable f72467a;

        public ViewOnClickListenerC19723f(final Parcelable val$obj) {
            this.f72467a = val$obj;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            WordWrapViewReceiver.this.f72447h.removeItem(this.f72467a);
            Parcelable parcelable = this.f72467a;
            if (parcelable instanceof ContactPersonInfo) {
                ContactPersonInfo contactPersonInfo = (ContactPersonInfo) parcelable;
                if (WordWrapViewReceiver.this.f72448i != null) {
                    WordWrapViewReceiver.this.f72448i.mo77662a(contactPersonInfo);
                }
            } else if (parcelable instanceof Clazz) {
                Clazz clazz = (Clazz) parcelable;
                if (WordWrapViewReceiver.this.f72448i != null) {
                    WordWrapViewReceiver.this.f72448i.mo77663b(clazz);
                }
            }
            WordWrapViewReceiver.this.m77687q();
            WordWrapViewReceiver.this.f72449j.requestFocus();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.widget.WordWrapViewReceiver$g */
    public interface InterfaceC19724g {
        /* renamed from: a */
        void mo77662a(ContactPersonInfo personInfo);

        /* renamed from: b */
        void mo77663b(Clazz clazz);

        /* renamed from: c */
        void mo77664c();

        /* renamed from: d */
        void mo77665d();
    }

    public WordWrapViewReceiver(Context context) {
        this(context, null);
    }

    /* renamed from: g */
    public final void m77677g() {
        SelPersonInfo selPersonInfo;
        this.f72457r = false;
        int i11 = this.f72442c;
        int measuredWidth = getMeasuredWidth();
        int childCount = getChildCount();
        this.f72456q.measure(0, 0);
        int measuredWidth2 = this.f72456q.getMeasuredWidth();
        int i12 = 1;
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = getChildAt(i13);
            int i14 = this.f72440a;
            int i15 = this.f72441b;
            childAt.setPadding(i14, i15, i14, i15);
            childAt.measure(0, 0);
            int measuredWidth3 = childAt.getMeasuredWidth();
            int i16 = this.f72443d + measuredWidth3 + i11;
            if (i16 > measuredWidth) {
                if (i12 == 5 && (selPersonInfo = this.f72447h) != null && selPersonInfo.getSelDataInfo().size() >= i13) {
                    if (i11 + measuredWidth2 + this.f72443d > measuredWidth) {
                        this.f72458s = i13 - 2;
                    } else {
                        this.f72458s = i13 - 1;
                    }
                    this.f72457r = true;
                }
                i12++;
                i11 = measuredWidth3 + this.f72442c;
            } else {
                i11 = i16;
            }
            if (i12 > 5) {
                return;
            }
        }
    }

    /* renamed from: j */
    public void m77680j() {
        for (int i11 = 0; i11 < this.f72447h.getSelDataInfo().size(); i11++) {
            Parcelable obj = this.f72447h.getSelDataInfo().get(i11).getObj();
            if (obj instanceof ContactPersonInfo) {
                ContactPersonInfo contactPersonInfo = (ContactPersonInfo) obj;
                InterfaceC19724g interfaceC19724g = this.f72448i;
                if (interfaceC19724g != null) {
                    interfaceC19724g.mo77662a(contactPersonInfo);
                }
            } else if (obj instanceof Clazz) {
                Clazz clazz = (Clazz) obj;
                InterfaceC19724g interfaceC19724g2 = this.f72448i;
                if (interfaceC19724g2 != null) {
                    interfaceC19724g2.mo77663b(clazz);
                }
            }
        }
        this.f72447h.clear();
        m77687q();
        this.f72449j.requestFocus();
    }

    public WordWrapViewReceiver(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f72440a = 0;
        this.f72441b = 0;
        this.f72442c = 0;
        this.f72443d = 0;
        this.f72444e = 0;
        this.f72445f = new ArrayList();
        this.f72450k = true;
        this.f72454o = true;
        this.f72455p = 0;
        this.f72460u = new ViewOnLongClickListenerC19720c();
        m77686p(context);
    }

    /* renamed from: h */
    public final boolean m77678h(Parcelable obj) {
        return obj instanceof ContactPersonInfo ? ((ContactPersonInfo) obj).getOpt() == 1 : (obj instanceof CommonReceiver) && ((CommonReceiver) obj).getOpt() == 1;
    }

    /* renamed from: i */
    public final boolean m77679i(String id2, int type) {
        if (C33960f.m137131g(this.f72446g)) {
            return false;
        }
        Iterator<NoticePersonnelInfo> it = this.f72446g.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            NoticePersonnelInfo next = it.next();
            if (next.getType() == type) {
                if (type == 1) {
                    if (C26117w.m106852d(id2, next.getPuid())) {
                        if (next.getOpt() == 1) {
                            return true;
                        }
                    }
                } else if (type == 2) {
                    if (C26117w.m106852d(id2, next.getCircleId())) {
                        if (next.getOpt() == 1) {
                            return true;
                        }
                    }
                } else if (type == 3) {
                    if (C26117w.m106852d(id2, next.getDeptId())) {
                        if (next.getOpt() == 1) {
                            return true;
                        }
                    }
                } else if (type == 4) {
                    if (C26117w.m106852d(id2, next.getClazzId())) {
                        if (next.getOpt() == 1) {
                            return true;
                        }
                    }
                } else if (type == 6 && C26117w.m106852d(id2, next.getChatId())) {
                    if (next.getOpt() == 1) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* renamed from: k */
    public final View m77681k() {
        ItemReceiver itemReceiver = new ItemReceiver(getContext());
        itemReceiver.f72122b.setVisibility(8);
        itemReceiver.f72121a.setText("一键清除");
        itemReceiver.f72121a.setTextColor(getResources().getColor(C8207R.color.blue_0099ff));
        itemReceiver.f72124d.setBackgroundResource(C8207R.drawable.bg_receiver_item_clear);
        ((RelativeLayout.LayoutParams) itemReceiver.f72124d.getLayoutParams()).leftMargin = (int) C6514d.m23592a(getContext(), 9.0f);
        itemReceiver.setOnClickListener(new ViewOnClickListenerC19721d());
        return itemReceiver;
    }

    /* renamed from: l */
    public final View m77682l() {
        TextView textView = new TextView(getContext());
        textView.setTextColor(getContext().getResources().getColor(C8207R.color.blue_0099ff));
        textView.setTextSize(14.0f);
        textView.setText(getContext().getString(C8207R.string.string_home_record_show));
        textView.setPadding((int) C6514d.m23592a(getContext(), 5.0f), 0, 0, 0);
        return textView;
    }

    /* renamed from: m */
    public Bitmap m77683m(View itemView) {
        if (itemView == null) {
            return null;
        }
        itemView.setPressed(false);
        itemView.setDrawingCacheEnabled(true);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(itemView.getDrawingCache());
        itemView.setDrawingCacheEnabled(false);
        return bitmapCreateBitmap;
    }

    /* renamed from: n */
    public final View m77684n(Parcelable obj) {
        ItemReceiver itemReceiver = new ItemReceiver(getContext());
        itemReceiver.f72122b.setVisibility(8);
        itemReceiver.setOnClickListener(new ViewOnClickListenerC19722e(itemReceiver));
        itemReceiver.setOnLongClickListener(this.f72460u);
        if (obj instanceof Group) {
            itemReceiver.f72121a.setText(((Group) obj).getName());
            m77688r(itemReceiver.f72123c, 2);
        } else if (obj instanceof ContactPersonInfo) {
            ContactPersonInfo contactPersonInfo = (ContactPersonInfo) obj;
            String strM74967b = C19065e.m74966a().m74967b(contactPersonInfo);
            TextView textView = itemReceiver.f72121a;
            if (TextUtils.isEmpty(strM74967b)) {
                strM74967b = contactPersonInfo.getShowName(getContext());
            }
            textView.setText(strM74967b);
            if (contactPersonInfo.getOpen() == 2) {
                m77688r(itemReceiver.f72123c, 16);
            } else {
                m77688r(itemReceiver.f72123c, 1);
            }
        } else if (obj instanceof ContactsDepartmentInfo) {
            itemReceiver.f72121a.setText(((ContactsDepartmentInfo) obj).getName());
            m77688r(itemReceiver.f72123c, 16);
        } else if (obj instanceof Clazz) {
            itemReceiver.f72121a.setText(((Clazz) obj).name);
            m77688r(itemReceiver.f72123c, 4);
        } else if (obj instanceof AttChatGroup) {
            itemReceiver.f72121a.setText(((AttChatGroup) obj).getGroupName());
            m77688r(itemReceiver.f72123c, 6);
        } else if (obj instanceof CommonReceiver) {
            CommonReceiver commonReceiver = (CommonReceiver) obj;
            itemReceiver.f72121a.setText(commonReceiver.getName());
            if (commonReceiver.getType() == 14 || commonReceiver.getType() == 17 || commonReceiver.getType() == 18) {
                m77688r(itemReceiver.f72123c, 14);
            } else {
                m77688r(itemReceiver.f72123c, 15);
            }
        }
        itemReceiver.f72122b.setOnClickListener(new ViewOnClickListenerC19723f(obj));
        if (m77678h(obj)) {
            itemReceiver.setOnClickListener(null);
            itemReceiver.setOnLongClickListener(null);
        }
        return itemReceiver;
    }

    /* renamed from: o */
    public void m77685o(boolean expand) {
        if (this.f72447h == null) {
            return;
        }
        if (expand) {
            this.f72457r = false;
        } else {
            m77677g();
        }
        m77687q();
    }

    @Override // android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        this.f72445f.clear();
        int i11 = this.f72442c;
        int size = View.MeasureSpec.getSize(widthMeasureSpec);
        int childCount = getChildCount();
        int iIntValue = 0;
        if (this.f72444e == 0) {
            int i12 = 0;
            for (int i13 = 0; i13 < childCount; i13++) {
                View childAt = getChildAt(i13);
                if (childAt.getVisibility() == 0) {
                    if (this.f72457r && i13 > this.f72458s) {
                        break;
                    }
                    int i14 = this.f72440a;
                    int i15 = this.f72441b;
                    childAt.setPadding(i14, i15, i14, i15);
                    childAt.measure(0, 0);
                    int measuredWidth = childAt.getMeasuredWidth();
                    int measuredHeight = childAt.getMeasuredHeight();
                    i11 += this.f72443d + measuredWidth;
                    if (i11 > size) {
                        i11 = this.f72442c + measuredWidth;
                        this.f72445f.add(Integer.valueOf(i12));
                        i12 = 0;
                    }
                    if (measuredHeight > i12) {
                        i12 = measuredHeight;
                    }
                }
            }
            this.f72445f.add(Integer.valueOf(i12));
        }
        Iterator<Integer> it = this.f72445f.iterator();
        while (it.hasNext()) {
            iIntValue = iIntValue + it.next().intValue() + this.f72443d;
        }
        setMeasuredDimension(size, iIntValue - this.f72443d);
    }

    /* renamed from: r */
    public final void m77688r(ImageView icon, int type) {
        if (icon != null) {
            icon.setVisibility(0);
            if (type == 2) {
                icon.setImageResource(C8207R.drawable.icon_receiver_group);
                return;
            }
            if (type == 1) {
                icon.setImageResource(C8207R.drawable.icon_receiver_person);
                return;
            }
            if (type == 4) {
                icon.setImageResource(C8207R.drawable.icon_receiver_clazz);
                return;
            }
            if (type == 6) {
                icon.setImageResource(C8207R.drawable.icon_receiver_chatgroup);
            } else if (type == 14 || type == 15 || type == 16) {
                icon.setImageResource(C8207R.drawable.icon_receiver_unit_dept);
            }
        }
    }

    public void setAllowDrag(boolean allowDrag) {
        this.f72454o = allowDrag;
    }

    public void setCanChangeReceiver(boolean canChangeReceiver) {
        this.f72450k = canChangeReceiver;
        if (canChangeReceiver) {
            return;
        }
        this.f72449j.setVisibility(8);
        setFocusable(false);
        setClickable(false);
    }

    public void setFocus(boolean focus) {
        this.f72459t = focus;
    }

    public void setItemListener(InterfaceC19724g itemListener) {
        this.f72448i = itemListener;
    }

    public void setSelPersonInfo(SelPersonInfo selPersonInfo) {
        this.f72447h = selPersonInfo;
    }

    public void setSummeryData(List<NoticePersonnelInfo> infoList) {
        this.f72446g = infoList;
    }

    public void setTextStr(int str) {
        this.f72452m.setText(str);
    }

    public void setType(int type) {
        this.f72455p = type;
    }

    /* renamed from: a */
    public static /* synthetic */ void m77671a(WordWrapViewReceiver wordWrapViewReceiver, View view) {
        wordWrapViewReceiver.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        wordWrapViewReceiver.f72449j.setSelection(0);
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
        NBSActionInstrumentation.onItemClickEnter(view, position);
        Object itemAtPosition = parent.getItemAtPosition(position);
        if (itemAtPosition instanceof ContactsCompletionAdapter.EmptyItem) {
            NBSActionInstrumentation.onItemClickExit();
            return;
        }
        if (itemAtPosition instanceof MultipleUnitsInfo) {
            MultipleUnitsInfo multipleUnitsInfo = (MultipleUnitsInfo) itemAtPosition;
            CommonReceiver commonReceiver = new CommonReceiver();
            commonReceiver.setId(multipleUnitsInfo.getFid());
            commonReceiver.setName(multipleUnitsInfo.getName());
            if (!C26117w.m106867s(multipleUnitsInfo.getFid()) && C26117w.m106867s(multipleUnitsInfo.getServiceId())) {
                commonReceiver.setType(14);
            } else {
                commonReceiver.setType(15);
            }
            int iM98467l = C24184c.m98451m(getContext()).m98467l();
            C6335d.m22919d().m23008u().mo22935D("MultipleUnitsInfo onItemClick fromPick=" + iM98467l);
            AllowConfig allowConfigM98474t = C24184c.m98451m(getContext()).m98474t(multipleUnitsInfo.getFid(), iM98467l);
            if (allowConfigM98474t != null) {
                C6335d.m22919d().m23008u().mo22935D("MultipleUnitsInfo onItemClick Contacts=" + allowConfigM98474t.getContacts() + " Structure= " + allowConfigM98474t.getStructure());
                if (allowConfigM98474t.getContacts() == 1 && allowConfigM98474t.getStructure() == 1) {
                    commonReceiver.setType(18);
                } else if (allowConfigM98474t.getContacts() == 1) {
                    commonReceiver.setType(17);
                } else if (allowConfigM98474t.getStructure() == 1) {
                    commonReceiver.setType(14);
                }
            }
            commonReceiver.setExt(multipleUnitsInfo.getServiceId());
            this.f72447h.addItem(commonReceiver);
        } else {
            this.f72447h.addItem(itemAtPosition);
        }
        m77687q();
        this.f72449j.requestFocus();
        NBSActionInstrumentation.onItemClickExit();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int l11, int t11, int r11, int b11) {
        int childCount = getChildCount();
        int i11 = r11 - l11;
        if (this.f72444e == 0) {
            int i12 = this.f72442c;
            int i13 = 1;
            for (int i14 = 0; i14 < childCount; i14++) {
                View childAt = getChildAt(i14);
                if (childAt.getVisibility() == 0) {
                    if (this.f72457r && i14 > this.f72458s) {
                        int measuredWidth = this.f72456q.getMeasuredWidth();
                        int measuredHeight = this.f72456q.getMeasuredHeight();
                        int i15 = i12 + this.f72443d + measuredWidth;
                        int iIntValue = 0;
                        for (int i16 = 0; i16 < i13; i16++) {
                            iIntValue += this.f72445f.get(i16).intValue();
                            if (i16 < i13 - 1) {
                                iIntValue += this.f72443d;
                            }
                        }
                        int iIntValue2 = (this.f72445f.get(i13 - 1).intValue() - measuredHeight) / 2;
                        this.f72456q.layout(i15 - measuredWidth, (iIntValue - measuredHeight) - iIntValue2, i15, iIntValue - iIntValue2);
                        return;
                    }
                    int measuredWidth2 = childAt.getMeasuredWidth();
                    int measuredHeight2 = childAt.getMeasuredHeight();
                    if (i14 == 0) {
                        i12 += measuredWidth2;
                    } else {
                        i12 += this.f72443d + measuredWidth2;
                    }
                    if (i12 > i11) {
                        i12 = this.f72442c + measuredWidth2;
                        i13++;
                    }
                    int iIntValue3 = 0;
                    for (int i17 = 0; i17 < i13; i17++) {
                        iIntValue3 += this.f72445f.get(i17).intValue();
                        if (i17 < i13 - 1) {
                            iIntValue3 += this.f72443d;
                        }
                    }
                    int iIntValue4 = (this.f72445f.get(i13 - 1).intValue() - measuredHeight2) / 2;
                    if (childAt == this.f72453n && i12 < i11) {
                        i12 = i11;
                    }
                    childAt.layout(i12 - measuredWidth2, (iIntValue3 - measuredHeight2) - iIntValue4, i12, iIntValue3 - iIntValue4);
                }
            }
        }
    }

    /* renamed from: p */
    public final void m77686p(Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(C8207R.layout.item_notice_receiver, (ViewGroup) this, false);
        TextView textView = (TextView) viewInflate.findViewById(C8207R.id.tv_name);
        this.f72452m = textView;
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.notify.widget.v
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WordWrapViewReceiver.m77671a(this.f72585a, view);
            }
        });
        addView(viewInflate);
        View viewM77682l = m77682l();
        this.f72456q = viewM77682l;
        viewM77682l.setVisibility(8);
        addView(this.f72456q);
        ContactsCompletionInputView contactsCompletionInputView = new ContactsCompletionInputView(getContext());
        this.f72449j = contactsCompletionInputView;
        contactsCompletionInputView.setOnItemClickListener(this);
        this.f72449j.setOnKeyListener(new ViewOnKeyListenerC19718a());
        addView(this.f72449j, new ViewGroup.LayoutParams(-2, -2));
        View viewM77681k = m77681k();
        this.f72451l = viewM77681k;
        viewM77681k.setVisibility(8);
        addView(this.f72451l);
        View viewInflate2 = LayoutInflater.from(context).inflate(C8207R.layout.item_notice_receiver_add, (ViewGroup) this, false);
        this.f72453n = viewInflate2;
        viewInflate2.setOnClickListener(new ViewOnClickListenerC19719b());
        this.f72453n.setVisibility(8);
        addView(this.f72453n);
    }

    /* renamed from: q */
    public void m77687q() {
        for (int childCount = getChildCount() - 5; childCount > 0; childCount--) {
            removeViewAt(childCount);
        }
        this.f72449j.getText().clear();
        int i11 = 0;
        while (i11 < this.f72447h.getSelDataInfo().size()) {
            View viewM77684n = m77684n(this.f72447h.getSelDataInfo().get(i11).getObj());
            i11++;
            addView(viewM77684n, i11);
        }
        if (!this.f72457r) {
            this.f72456q.setVisibility(8);
        } else {
            this.f72456q.setVisibility(0);
        }
        if (!this.f72457r && this.f72450k && this.f72459t) {
            this.f72449j.setVisibility(0);
        } else {
            this.f72449j.setVisibility(8);
        }
        if (!this.f72457r && this.f72450k && this.f72459t && this.f72447h.getSelDataInfo().size() >= 10) {
            this.f72451l.setVisibility(0);
        } else {
            this.f72451l.setVisibility(8);
        }
        if (!this.f72457r && this.f72450k && this.f72459t) {
            this.f72453n.setVisibility(0);
        } else {
            this.f72453n.setVisibility(8);
        }
        requestLayout();
        InterfaceC19724g interfaceC19724g = this.f72448i;
        if (interfaceC19724g != null) {
            interfaceC19724g.mo77664c();
        }
    }
}
