package com.chaoxing.mobile.group.widget;

import android.content.Context;
import android.graphics.Color;
import android.text.Editable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ForegroundColorSpan;
import android.text.style.UnderlineSpan;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import com.chaoxing.android.log.AbstractC6346o;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.input.CInputEditText;
import com.chaoxing.libhtmleditor.C7662R;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.AtToInfo;
import com.fanzhou.util.C26109o;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class AtToInBlueEditText extends CInputEditText {

    /* renamed from: A */
    public ActionMode.Callback f56915A;

    /* renamed from: B */
    public ActionMode f56916B;

    /* renamed from: C */
    public TextWatcher f56917C;

    /* renamed from: h */
    public final String f56918h;

    /* renamed from: i */
    public InterfaceC15967d f56919i;

    /* renamed from: j */
    public ArrayList<AtToInfo> f56920j;

    /* renamed from: k */
    public boolean f56921k;

    /* renamed from: l */
    public boolean f56922l;

    /* renamed from: m */
    public boolean f56923m;

    /* renamed from: n */
    public boolean f56924n;

    /* renamed from: o */
    public boolean f56925o;

    /* renamed from: p */
    public int f56926p;

    /* renamed from: q */
    public int f56927q;

    /* renamed from: r */
    public int f56928r;

    /* renamed from: s */
    public int f56929s;

    /* renamed from: t */
    public boolean f56930t;

    /* renamed from: u */
    public boolean f56931u;

    /* renamed from: v */
    public boolean f56932v;

    /* renamed from: w */
    public boolean f56933w;

    /* renamed from: x */
    public int f56934x;

    /* renamed from: y */
    public boolean f56935y;

    /* renamed from: z */
    public boolean f56936z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.widget.AtToInBlueEditText$a */
    public class MenuItemOnMenuItemClickListenerC15964a implements MenuItem.OnMenuItemClickListener {
        public MenuItemOnMenuItemClickListenerC15964a() {
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            NBSActionInstrumentation.onMenuItemClickEnter(menuItem);
            if (AtToInBlueEditText.this.f56916B != null) {
                AtToInBlueEditText.this.f56915A.onActionItemClicked(AtToInBlueEditText.this.f56916B, menuItem);
            }
            AtToInBlueEditText.this.m61787u();
            NBSActionInstrumentation.onMenuItemClickExit();
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.widget.AtToInBlueEditText$b */
    public class MenuItemOnMenuItemClickListenerC15965b implements MenuItem.OnMenuItemClickListener {
        public MenuItemOnMenuItemClickListenerC15965b() {
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            NBSActionInstrumentation.onMenuItemClickEnter(menuItem);
            if (AtToInBlueEditText.this.f56916B != null) {
                AtToInBlueEditText.this.f56915A.onActionItemClicked(AtToInBlueEditText.this.f56916B, menuItem);
            }
            AtToInBlueEditText.this.m61787u();
            NBSActionInstrumentation.onMenuItemClickExit();
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.widget.AtToInBlueEditText$c */
    public class C15966c implements TextWatcher {
        public C15966c() {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s11, int start, int count, int after) {
            boolean zM61785s = AtToInBlueEditText.this.m61785s();
            if ((after <= 0 && count <= 0) || !zM61785s) {
                AtToInBlueEditText.this.f56930t = false;
            } else {
                AtToInBlueEditText.this.f56929s = start;
                AtToInBlueEditText.this.f56930t = true;
            }
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s11, int start, int before, int count) {
            if (AtToInBlueEditText.this.f56930t) {
                AtToInBlueEditText.m61772f(AtToInBlueEditText.this, count);
            }
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
            C6335d.m22919d().mo22905d("MyEditText", "afterTextChanged >>> " + s11.toString());
            UnderlineSpan[] underlineSpanArr = (UnderlineSpan[]) s11.getSpans(0, s11.length(), UnderlineSpan.class);
            if (underlineSpanArr != null && underlineSpanArr.length > 0) {
                return;
            }
            if (AtToInBlueEditText.this.f56930t) {
                AtToInBlueEditText.this.m61777k(s11);
            } else {
                AtToInBlueEditText.this.setCursorPosition(s11.toString());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.widget.AtToInBlueEditText$d */
    public interface InterfaceC15967d {
        /* renamed from: a */
        void m61792a();
    }

    public AtToInBlueEditText(Context context) {
        this(context, null);
    }

    public AtToInBlueEditText(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f56918h = "@";
        this.f56921k = true;
        this.f56926p = 0;
        this.f56930t = true;
        this.f56932v = false;
        this.f56933w = false;
        this.f56917C = new C15966c();
        m61784r(context);
    }

    /* renamed from: f */
    public static /* synthetic */ int m61772f(AtToInBlueEditText atToInBlueEditText, int i11) {
        int i12 = atToInBlueEditText.f56929s + i11;
        atToInBlueEditText.f56929s = i12;
        return i12;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCursorPosition(String content) {
        try {
            setSelection(this.f56929s);
        } catch (Exception e11) {
            setSelection(content.length());
            e11.printStackTrace();
        }
    }

    @Override // android.widget.TextView
    public void addTextChangedListener(TextWatcher watcher) {
        TextWatcher textWatcher = this.f56917C;
        if (watcher == textWatcher) {
            super.addTextChangedListener(textWatcher);
        } else {
            super.removeTextChangedListener(textWatcher);
            super.addTextChangedListener(watcher);
        }
    }

    public String getAtToNameJsonString() {
        ArrayList<AtToInfo> arrayList = this.f56920j;
        return (arrayList == null || arrayList.isEmpty()) ? "" : C41243d.m166798a().m107913D(this.f56920j);
    }

    public String getAtToNamesStr() {
        StringBuilder sb2 = new StringBuilder();
        Iterator<AtToInfo> it = this.f56920j.iterator();
        while (it.hasNext()) {
            sb2.append(it.next().getDisplayName());
        }
        return sb2.toString();
    }

    public List<AtToInfo> getRemindList() {
        return this.f56920j;
    }

    /* renamed from: l */
    public void m61778l() {
        this.f56920j.clear();
    }

    /* renamed from: m */
    public final void m61779m(Menu menu) {
        if (menu == null) {
            return;
        }
        int i11 = 0;
        while (i11 < menu.size()) {
            try {
                MenuItem item = menu.getItem(i11);
                if (item != null) {
                    String string = item.getTitle().toString();
                    String string2 = getContext().getString(C8207R.string.paste_as_plain_text);
                    String string3 = getContext().getString(C8207R.string.paste);
                    String string4 = getContext().getString(C7662R.string.clip_board);
                    if (!TextUtils.isEmpty(string) && TextUtils.equals(string, string2)) {
                        menu.removeItem(item.getItemId());
                    } else if (!TextUtils.isEmpty(string) && TextUtils.equals(string, string3)) {
                        menu.removeItem(item.getItemId());
                    } else if (!TextUtils.isEmpty(string) && TextUtils.equals(string, string4)) {
                        menu.removeItem(item.getItemId());
                    }
                    i11--;
                }
                i11++;
            } catch (Exception e11) {
                e11.printStackTrace();
                return;
            }
        }
    }

    /* renamed from: n */
    public final void m61780n(Editable s11) {
        ArrayList<AtToInfo> arrayList;
        if (this.f56922l && (arrayList = this.f56920j) != null && !arrayList.isEmpty()) {
            int i11 = 0;
            int i12 = 0;
            while (true) {
                if (i11 >= this.f56920j.size()) {
                    break;
                }
                int length = this.f56920j.get(i11).getDisplayName().length();
                i12 += length;
                if (this.f56927q + 1 <= i12) {
                    this.f56922l = false;
                    int i13 = i12 - length;
                    this.f56920j.remove(i11);
                    try {
                        AbstractC6346o abstractC6346oM22919d = C6335d.m22919d();
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(" delete ^^^^^  start=");
                        sb2.append(i13);
                        sb2.append(" end");
                        int i14 = (length + i13) - 1;
                        sb2.append(i14);
                        abstractC6346oM22919d.mo22905d("MyEditText", sb2.toString());
                        s11.delete(i13, i14);
                        break;
                    } catch (Exception e11) {
                        e11.printStackTrace();
                    }
                } else {
                    i11++;
                }
            }
        }
        this.f56922l = false;
    }

    /* renamed from: p */
    public final void m61782p(Editable s11) {
        this.f56929s = this.f56927q;
        ArrayList<AtToInfo> arrayList = this.f56920j;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        this.f56927q++;
        for (int i11 = 0; i11 < this.f56920j.size(); i11++) {
            SparseIntArray startAndEndPosition = this.f56920j.get(i11).getStartAndEndPosition();
            int i12 = 0;
            while (true) {
                if (i12 < startAndEndPosition.size()) {
                    int iKeyAt = startAndEndPosition.keyAt(i12);
                    int iValueAt = startAndEndPosition.valueAt(i12);
                    int i13 = this.f56927q;
                    if (i13 <= iKeyAt || i13 > iValueAt) {
                        i12++;
                    } else {
                        this.f56922l = false;
                        if (startAndEndPosition.size() == 1) {
                            this.f56920j.remove(i11);
                        } else {
                            startAndEndPosition.removeAt(i12);
                        }
                        try {
                            C6335d.m22919d().mo22905d("MyEditText", " delete ^^^^^  start=" + iKeyAt + " end=" + iValueAt);
                            this.f56929s = iKeyAt;
                            s11.delete(iKeyAt, iValueAt + (-1));
                        } catch (Exception e11) {
                            e11.printStackTrace();
                        }
                    }
                }
            }
        }
    }

    /* renamed from: q */
    public final void m61783q(Editable s11) {
        ArrayList<AtToInfo> arrayList;
        if (this.f56923m || this.f56926p <= 0 || (arrayList = this.f56920j) == null || arrayList.isEmpty()) {
            this.f56926p = 0;
        } else {
            m61781o(s11);
        }
        if (this.f56923m) {
            this.f56923m = false;
        }
    }

    /* renamed from: r */
    public final void m61784r(Context context) {
        this.f56920j = new ArrayList<>();
        addTextChangedListener(this.f56917C);
    }

    /* renamed from: s */
    public final boolean m61785s() {
        return this.f56933w != this.f56930t;
    }

    public void setCallbackListener(InterfaceC15967d callbackListener) {
        this.f56919i = callbackListener;
    }

    public void setIsEditState(boolean isEditState) {
        this.f56924n = isEditState;
        this.f56921k = !isEditState;
    }

    public void setProhibitReplyPasting(int prohibitReplyPasting) {
        this.f56934x = prohibitReplyPasting;
    }

    public void setUserRole(boolean isRoleStudent) {
        this.f56935y = isRoleStudent;
    }

    @Override // android.view.View
    public ActionMode startActionMode(ActionMode.Callback callback, int type) {
        this.f56915A = callback;
        ActionMode actionModeStartActionMode = super.startActionMode(callback, type);
        if (this.f56934x != 1 || !this.f56935y) {
            return actionModeStartActionMode;
        }
        if (actionModeStartActionMode != null && actionModeStartActionMode.getMenu() != null) {
            m61779m(actionModeStartActionMode.getMenu());
        }
        return m61789w(actionModeStartActionMode);
    }

    /* renamed from: u */
    public void m61787u() {
        ActionMode actionMode = this.f56916B;
        if (actionMode != null) {
            actionMode.finish();
            this.f56916B = null;
        }
    }

    /* renamed from: v */
    public void m61788v(int index) {
        this.f56920j.remove(index);
    }

    /* renamed from: w */
    public ActionMode m61789w(ActionMode actionMode) {
        if (actionMode != null) {
            this.f56916B = actionMode;
            Menu menu = actionMode.getMenu();
            for (int i11 = 0; i11 < menu.size(); i11++) {
                MenuItem item = menu.getItem(i11);
                if (TextUtils.equals(item.getTitle().toString(), getContext().getString(C8207R.string.paste))) {
                    item.setOnMenuItemClickListener(new MenuItemOnMenuItemClickListenerC15964a());
                } else if (TextUtils.equals(item.getTitle().toString(), getContext().getString(C8207R.string.paste_as_plain_text))) {
                    item.setOnMenuItemClickListener(new MenuItemOnMenuItemClickListenerC15965b());
                }
            }
            actionMode.invalidate();
        }
        return actionMode;
    }

    /* renamed from: x */
    public final boolean m61790x() {
        boolean z11 = this.f56932v;
        boolean z12 = this.f56931u;
        return z11 != z12 || z12;
    }

    /* renamed from: y */
    public final void m61791y(Editable s11) {
        int iIndexOf;
        ArrayList<AtToInfo> arrayList = this.f56920j;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        SpannableString spannableString = new SpannableString(s11);
        Iterator<AtToInfo> it = this.f56920j.iterator();
        while (true) {
            int length = 0;
            if (!it.hasNext()) {
                break;
            }
            AtToInfo next = it.next();
            SparseIntArray sparseIntArray = new SparseIntArray();
            while (length < s11.length() && (iIndexOf = s11.toString().indexOf(next.getDisplayName(), length)) >= 0) {
                this.f56925o = true;
                int length2 = next.getDisplayName().length() + iIndexOf;
                sparseIntArray.put(iIndexOf, length2);
                spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FF0099FF")), iIndexOf, length2, 33);
                length = iIndexOf + next.getDisplayName().length();
            }
            next.setStartAndEndPosition(sparseIntArray);
        }
        if (this.f56925o) {
            setText(spannableString);
            this.f56926p = 0;
        }
        try {
            setSelection(this.f56929s);
        } catch (Exception e11) {
            e11.printStackTrace();
            setSelection(s11.length());
        }
    }

    public String getReplyContent() {
        return getText().toString();
    }

    /* renamed from: k */
    public final void m61777k(CharSequence content) {
        SparseIntArray sparseIntArrayM61786t = m61786t(content);
        SpannableString spannableString = new SpannableString(content);
        spannableString.setSpan(new ForegroundColorSpan(getCurrentTextColor()), 0, content.length(), 33);
        if (sparseIntArrayM61786t != null && sparseIntArrayM61786t.size() > 0) {
            this.f56931u = true;
            for (int i11 = 0; i11 < sparseIntArrayM61786t.size(); i11++) {
                int iKeyAt = sparseIntArrayM61786t.keyAt(i11);
                spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FF0099FF")), iKeyAt, sparseIntArrayM61786t.get(iKeyAt), 33);
            }
        } else {
            this.f56931u = false;
        }
        if (m61790x()) {
            this.f56933w = true;
            setText(spannableString);
            setCursorPosition(content.toString());
        } else {
            this.f56933w = false;
        }
        this.f56932v = this.f56931u;
    }

    /* renamed from: o */
    public final void m61781o(Editable s11) {
        this.f56929s = getSelectionStart();
        int selectionStart = getSelectionStart() - this.f56926p;
        Iterator<AtToInfo> it = this.f56920j.iterator();
        while (it.hasNext()) {
            SparseIntArray startAndEndPosition = it.next().getStartAndEndPosition();
            int i11 = 0;
            while (true) {
                if (i11 >= startAndEndPosition.size()) {
                    break;
                }
                if (selectionStart > startAndEndPosition.keyAt(i11) && selectionStart < startAndEndPosition.valueAt(i11)) {
                    this.f56929s = selectionStart;
                    int i12 = this.f56926p;
                    this.f56926p = -1;
                    try {
                        s11.delete(selectionStart, i12 + selectionStart);
                        break;
                    } catch (Exception e11) {
                        e11.printStackTrace();
                    }
                } else {
                    i11++;
                }
            }
        }
    }

    /* renamed from: t */
    public final SparseIntArray m61786t(CharSequence content) {
        return C26109o.m106687g(content);
    }

    public AtToInBlueEditText(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f56918h = "@";
        this.f56921k = true;
        this.f56926p = 0;
        this.f56930t = true;
        this.f56932v = false;
        this.f56933w = false;
        this.f56917C = new C15966c();
        m61784r(context);
    }
}
