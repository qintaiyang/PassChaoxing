package r30;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Deprecated
/* renamed from: r30.z */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C39424z implements InterfaceC39398a {

    /* renamed from: b */
    public final RenderScript f143179b;

    /* renamed from: c */
    public final ScriptIntrinsicBlur f143180c;

    /* renamed from: d */
    public Allocation f143181d;

    /* renamed from: a */
    public final Paint f143178a = new Paint(2);

    /* renamed from: e */
    public int f143182e = -1;

    /* renamed from: f */
    public int f143183f = -1;

    @Override // r30.InterfaceC39398a
    /* renamed from: b */
    public boolean mo160185b() {
        return true;
    }

    @Override // r30.InterfaceC39398a
    /* renamed from: c */
    public void mo160186c(@NonNull Canvas canvas, @NonNull Bitmap bitmap) {
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, this.f143178a);
    }

    @Override // r30.InterfaceC39398a
    @NonNull
    /* renamed from: a */
    public Bitmap.Config mo160184a() {
        return Bitmap.Config.ARGB_8888;
    }

    @Override // r30.InterfaceC39398a
    /* renamed from: d */
    public Bitmap mo160187d(@NonNull Bitmap bitmap, float f11) {
        Allocation allocationCreateFromBitmap = Allocation.createFromBitmap(this.f143179b, bitmap);
        if (!m160236e(bitmap)) {
            Allocation allocation = this.f143181d;
            if (allocation != null) {
                allocation.destroy();
            }
            this.f143181d = Allocation.createTyped(this.f143179b, allocationCreateFromBitmap.getType());
            this.f143182e = bitmap.getWidth();
            this.f143183f = bitmap.getHeight();
        }
        this.f143180c.setRadius(Math.min(f11, 25.0f));
        this.f143180c.setInput(allocationCreateFromBitmap);
        this.f143180c.forEach(this.f143181d);
        this.f143181d.copyTo(bitmap);
        allocationCreateFromBitmap.destroy();
        return bitmap;
    }

    @Override // r30.InterfaceC39398a
    public final void destroy() {
        this.f143180c.destroy();
        this.f143179b.destroy();
        Allocation allocation = this.f143181d;
        if (allocation != null) {
            allocation.destroy();
        }
    }

    public C39424z(@NonNull Context context) {
        RenderScript renderScriptCreate = RenderScript.create(context);
        this.f143179b = renderScriptCreate;
        this.f143180c = ScriptIntrinsicBlur.create(renderScriptCreate, Element.U8_4(renderScriptCreate));
    }

    /* renamed from: e */
    public final boolean m160236e(@NonNull Bitmap bitmap) {
        if (bitmap.getHeight() == this.f143183f && bitmap.getWidth() == this.f143182e) {
            return true;
        }
        return false;
    }
}
