package p1094xp;

import android.annotation.TargetApi;
import android.content.Context;
import android.view.MotionEvent;
import com.chaoxing.mobile.widget.photoview.C23415a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@TargetApi(5)
/* renamed from: xp.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C41449b extends C41448a {

    /* renamed from: k */
    public static final int f150741k = -1;

    /* renamed from: i */
    public int f150742i;

    /* renamed from: j */
    public int f150743j;

    @Override // p1094xp.C41448a
    /* renamed from: c */
    public float mo167790c(MotionEvent ev2) {
        try {
            return ev2.getX(this.f150743j);
        } catch (Exception unused) {
            return ev2.getX();
        }
    }

    @Override // p1094xp.C41448a
    /* renamed from: d */
    public float mo167791d(MotionEvent ev2) {
        try {
            return ev2.getY(this.f150743j);
        } catch (Exception unused) {
            return ev2.getY();
        }
    }

    public C41449b(Context context) {
        super(context);
        this.f150742i = -1;
        this.f150743j = 0;
    }

    @Override // p1094xp.C41448a, p1094xp.InterfaceC41451d
    public boolean onTouchEvent(MotionEvent ev2) {
        int action = ev2.getAction() & 255;
        int i11 = 0;
        if (action != 0) {
            int i12 = 1;
            if (action != 1 && action != 3) {
                if (action == 6) {
                    int iM93968a = C23415a.m93968a(ev2.getAction());
                    if (ev2.getPointerId(iM93968a) == this.f150742i) {
                        if (iM93968a != 0) {
                            i12 = 0;
                        }
                        this.f150742i = ev2.getPointerId(i12);
                        this.f150735b = ev2.getX(i12);
                        this.f150736c = ev2.getY(i12);
                    }
                }
            } else {
                this.f150742i = -1;
            }
        } else {
            this.f150742i = ev2.getPointerId(0);
        }
        int i13 = this.f150742i;
        if (i13 != -1) {
            i11 = i13;
        }
        this.f150743j = ev2.findPointerIndex(i11);
        return super.onTouchEvent(ev2);
    }
}
