package com.chaoxing.core.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.CompoundButton;
import android.widget.ToggleButton;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class XToggleButton extends ToggleButton {

    /* renamed from: a */
    public InterfaceC6818a f21231a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.core.widget.XToggleButton$a */
    public interface InterfaceC6818a {
        /* renamed from: a */
        boolean m24967a(CompoundButton buttonView, boolean isChecked);
    }

    public XToggleButton(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
    }

    public XToggleButton(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    public void setBeforeCheckedChangeListener(InterfaceC6818a beforeCheckedChangeListener) {
        this.f21231a = beforeCheckedChangeListener;
    }

    public XToggleButton(Context context) {
        super(context);
    }

    @Override // android.widget.ToggleButton, android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean checked) {
        if (isChecked() != checked) {
            InterfaceC6818a interfaceC6818a = this.f21231a;
            if (interfaceC6818a != null) {
                if (interfaceC6818a.m24967a(this, checked)) {
                    super.setChecked(checked);
                    return;
                }
                return;
            }
            super.setChecked(checked);
        }
    }
}
