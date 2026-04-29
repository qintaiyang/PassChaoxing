package com.chaoxing.mobile.group.widget;

import android.content.Context;
import android.graphics.Color;
import android.text.Editable;
import android.text.SpannableString;
import android.text.TextWatcher;
import android.text.style.ForegroundColorSpan;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.widget.EditText;
import com.chaoxing.android.log.AbstractC6346o;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.group.AtToInfo;
import com.fanzhou.util.C26117w;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class AtToEditText extends EditText {

    /* renamed from: a */
    public final String f56901a;

    /* renamed from: b */
    public InterfaceC15963b f56902b;

    /* renamed from: c */
    public ArrayList<AtToInfo> f56903c;

    /* renamed from: d */
    public boolean f56904d;

    /* renamed from: e */
    public boolean f56905e;

    /* renamed from: f */
    public boolean f56906f;

    /* renamed from: g */
    public boolean f56907g;

    /* renamed from: h */
    public boolean f56908h;

    /* renamed from: i */
    public int f56909i;

    /* renamed from: j */
    public int f56910j;

    /* renamed from: k */
    public int f56911k;

    /* renamed from: l */
    public int f56912l;

    /* renamed from: m */
    public TextWatcher f56913m;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.widget.AtToEditText$a */
    public class C15962a implements TextWatcher {
        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s11, int start, int count, int after) {
            if (count - after != 1) {
                AtToEditText.this.f56905e = false;
            } else {
                AtToEditText.this.f56905e = true;
                AtToEditText.this.f56910j = start;
            }
        }

        public C15962a() {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s11, int start, int before, int count) {
            if (count <= 0 || AtToEditText.this.f56908h) {
                return;
            }
            AtToEditText.this.f56909i = count;
            AtToEditText.this.f56911k = start;
            String strSubstring = s11.toString().substring(start, start + 1);
            if (AtToEditText.this.f56904d && count == 1 && C26117w.m106852d(strSubstring, "@") && AtToEditText.this.f56902b != null) {
                AtToEditText.this.f56902b.m61767a();
            }
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
            C6335d.m22919d().mo22905d("MyEditText", "afterTextChanged >>> " + s11.toString());
            if (s11.length() <= 0) {
                return;
            }
            if (AtToEditText.this.f56908h) {
                AtToEditText.this.f56908h = false;
                return;
            }
            if (AtToEditText.this.f56909i < 0) {
                AtToEditText.this.f56909i = 0;
                return;
            }
            if (AtToEditText.this.f56905e) {
                AtToEditText.this.m61762r(s11);
                AtToEditText.this.f56905e = false;
            }
            AtToEditText.this.m61763s(s11);
            AtToEditText.this.m61766v(s11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.widget.AtToEditText$b */
    public interface InterfaceC15963b {
        /* renamed from: a */
        void m61767a();
    }

    public AtToEditText(Context context) {
        this(context, null);
    }

    public void setAtToData(List<AtToInfo> atTos) {
        this.f56906f = true;
        this.f56903c.clear();
        this.f56903c.addAll(atTos);
    }

    public void setSelectedAtToData(ArrayList<AtToInfo> list) {
        this.f56906f = true;
        StringBuilder sb2 = new StringBuilder(getText());
        StringBuilder sb3 = new StringBuilder();
        Iterator<AtToInfo> it = list.iterator();
        while (it.hasNext()) {
            AtToInfo next = it.next();
            Iterator<AtToInfo> it2 = this.f56903c.iterator();
            boolean z11 = false;
            while (it2.hasNext()) {
                AtToInfo next2 = it2.next();
                if (C26117w.m106852d(next.getUid(), next2.getUid()) || C26117w.m106852d(next.getPuid(), next2.getPuid())) {
                    z11 = true;
                }
            }
            if (!z11) {
                this.f56903c.add(next);
            }
            sb3.append(next.getDisplayName());
        }
        int i11 = this.f56911k;
        sb2.replace(i11, i11 + 1, sb3.toString());
        this.f56912l = this.f56911k + sb3.length();
        setText(sb2.toString());
    }

    public AtToEditText(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f56901a = "@";
        this.f56904d = true;
        this.f56909i = 0;
        this.f56913m = new C15962a();
        m61764t(context);
    }

    public String getAtToNameJsonString() {
        ArrayList<AtToInfo> arrayList = this.f56903c;
        return (arrayList == null || arrayList.isEmpty()) ? "" : C41243d.m166798a().m107913D(this.f56903c);
    }

    public String getAtToNamesStr() {
        StringBuilder sb2 = new StringBuilder();
        Iterator<AtToInfo> it = this.f56903c.iterator();
        while (it.hasNext()) {
            sb2.append(it.next().getDisplayName());
        }
        return sb2.toString();
    }

    public List<AtToInfo> getRemindList() {
        return this.f56903c;
    }

    /* renamed from: n */
    public void m61758n(AtToInfo atToInfo) {
        this.f56903c.add(atToInfo);
    }

    /* renamed from: o */
    public void m61759o() {
        this.f56903c.clear();
    }

    /* renamed from: p */
    public final void m61760p(Editable s11) {
        ArrayList<AtToInfo> arrayList;
        if (this.f56905e && (arrayList = this.f56903c) != null && !arrayList.isEmpty()) {
            int i11 = 0;
            int i12 = 0;
            while (true) {
                if (i11 >= this.f56903c.size()) {
                    break;
                }
                int length = this.f56903c.get(i11).getDisplayName().length();
                i12 += length;
                if (this.f56910j + 1 <= i12) {
                    this.f56905e = false;
                    int i13 = i12 - length;
                    this.f56903c.remove(i11);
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
        this.f56905e = false;
    }

    /* renamed from: r */
    public final void m61762r(Editable s11) {
        this.f56912l = this.f56910j;
        ArrayList<AtToInfo> arrayList = this.f56903c;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        this.f56910j++;
        for (int i11 = 0; i11 < this.f56903c.size(); i11++) {
            SparseIntArray startAndEndPosition = this.f56903c.get(i11).getStartAndEndPosition();
            int i12 = 0;
            while (true) {
                if (i12 < startAndEndPosition.size()) {
                    int iKeyAt = startAndEndPosition.keyAt(i12);
                    int iValueAt = startAndEndPosition.valueAt(i12);
                    int i13 = this.f56910j;
                    if (i13 <= iKeyAt || i13 > iValueAt) {
                        i12++;
                    } else {
                        this.f56905e = false;
                        if (startAndEndPosition.size() == 1) {
                            this.f56903c.remove(i11);
                        } else {
                            startAndEndPosition.removeAt(i12);
                        }
                        try {
                            C6335d.m22919d().mo22905d("MyEditText", " delete ^^^^^  start=" + iKeyAt + " end=" + iValueAt);
                            this.f56912l = iKeyAt;
                            s11.delete(iKeyAt, iValueAt + (-1));
                        } catch (Exception e11) {
                            e11.printStackTrace();
                        }
                    }
                }
            }
        }
    }

    /* renamed from: s */
    public final void m61763s(Editable s11) {
        ArrayList<AtToInfo> arrayList;
        if (this.f56906f || this.f56909i <= 0 || (arrayList = this.f56903c) == null || arrayList.isEmpty()) {
            this.f56909i = 0;
        } else {
            m61761q(s11);
        }
        if (this.f56906f) {
            this.f56906f = false;
        }
    }

    public void setCallbackListener(InterfaceC15963b callbackListener) {
        this.f56902b = callbackListener;
    }

    public void setIsEditState(boolean isEditState) {
        this.f56907g = isEditState;
        this.f56904d = !isEditState;
    }

    /* renamed from: t */
    public final void m61764t(Context context) {
        this.f56903c = new ArrayList<>();
        addTextChangedListener(this.f56913m);
    }

    /* renamed from: u */
    public void m61765u(int index) {
        this.f56903c.remove(index);
    }

    /* renamed from: v */
    public final void m61766v(Editable s11) {
        int iIndexOf;
        ArrayList<AtToInfo> arrayList = this.f56903c;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        SpannableString spannableString = new SpannableString(s11);
        Iterator<AtToInfo> it = this.f56903c.iterator();
        while (true) {
            int length = 0;
            if (!it.hasNext()) {
                break;
            }
            AtToInfo next = it.next();
            SparseIntArray sparseIntArray = new SparseIntArray();
            while (length < s11.length() && (iIndexOf = s11.toString().indexOf(next.getDisplayName(), length)) >= 0) {
                this.f56908h = true;
                int length2 = next.getDisplayName().length() + iIndexOf;
                sparseIntArray.put(iIndexOf, length2);
                spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FF0066CC")), iIndexOf, length2, 33);
                length = iIndexOf + next.getDisplayName().length();
            }
            next.setStartAndEndPosition(sparseIntArray);
        }
        if (this.f56908h) {
            setText(spannableString);
            this.f56909i = 0;
        }
        try {
            setSelection(this.f56912l);
        } catch (Exception e11) {
            e11.printStackTrace();
            setSelection(s11.length());
        }
    }

    public String getReplyContent() {
        return getText().toString();
    }

    /* renamed from: q */
    public final void m61761q(Editable s11) {
        this.f56912l = getSelectionStart();
        int selectionStart = getSelectionStart() - this.f56909i;
        Iterator<AtToInfo> it = this.f56903c.iterator();
        while (it.hasNext()) {
            SparseIntArray startAndEndPosition = it.next().getStartAndEndPosition();
            int i11 = 0;
            while (true) {
                if (i11 >= startAndEndPosition.size()) {
                    break;
                }
                if (selectionStart > startAndEndPosition.keyAt(i11) && selectionStart < startAndEndPosition.valueAt(i11)) {
                    this.f56912l = selectionStart;
                    int i12 = this.f56909i;
                    this.f56909i = -1;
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

    public AtToEditText(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f56901a = "@";
        this.f56904d = true;
        this.f56909i = 0;
        this.f56913m = new C15962a();
        m61764t(context);
    }
}
