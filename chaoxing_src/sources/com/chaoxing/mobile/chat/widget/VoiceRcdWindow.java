package com.chaoxing.mobile.chat.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.internal.view.SupportMenu;
import com.chaoxing.core.util.C6783l;
import com.chaoxing.mobile.C8207R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class VoiceRcdWindow extends LinearLayout {

    /* renamed from: f */
    public static final int[] f34421f = {C8207R.drawable.amp1, C8207R.drawable.amp2, C8207R.drawable.amp3, C8207R.drawable.amp4, C8207R.drawable.amp5, C8207R.drawable.amp6, C8207R.drawable.amp7};

    /* renamed from: a */
    public ImageView f34422a;

    /* renamed from: b */
    public TextView f34423b;

    /* renamed from: c */
    public boolean f34424c;

    /* renamed from: d */
    public int f34425d;

    /* renamed from: e */
    public boolean f34426e;

    public VoiceRcdWindow(Context context) {
        super(context);
        this.f34424c = false;
        this.f34425d = 1;
        this.f34426e = false;
    }

    /* renamed from: a */
    public void m38933a(int time) {
        this.f34426e = true;
        this.f34423b.setText(getResources().getString(C8207R.string.can_record_time, Integer.valueOf(time)));
        this.f34423b.setTextColor(-1);
    }

    /* renamed from: b */
    public boolean m38934b() {
        return this.f34424c;
    }

    public void setCancelRecord(boolean cancelRecord) {
        if (this.f34426e) {
            return;
        }
        this.f34424c = cancelRecord;
        this.f34423b.setText(cancelRecord ? C8207R.string.release_to_cancel : C8207R.string.move_up_to_cancel);
        this.f34423b.setTextColor(cancelRecord ? SupportMenu.CATEGORY_MASK : -1);
    }

    public void setVoiceLevel(int voiceLevel) {
        if (voiceLevel < 0) {
            voiceLevel = 0;
        } else {
            int[] iArr = f34421f;
            if (voiceLevel >= iArr.length) {
                voiceLevel = iArr.length - 1;
            }
        }
        this.f34425d = voiceLevel;
        this.f34422a.setImageResource(f34421f[voiceLevel]);
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f34422a = (ImageView) C6783l.m24761k(this, C8207R.id.voice_rcd_hint_anim);
        this.f34423b = (TextView) C6783l.m24761k(this, C8207R.id.voice_rcd_normal_wording);
    }

    @Override // android.view.View
    public void setVisibility(int visibility) {
        super.setVisibility(visibility);
        this.f34426e = false;
    }

    public VoiceRcdWindow(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f34424c = false;
        this.f34425d = 1;
        this.f34426e = false;
    }
}
