package p510da;

import android.app.Application;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: da.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public abstract class AbstractC32509a {

    /* renamed from: e */
    public static final b f125828e = new a();

    /* renamed from: a */
    public final Application f125829a;

    /* renamed from: b */
    public final String f125830b;

    /* renamed from: c */
    public final b f125831c;

    /* renamed from: d */
    public final C32510b f125832d = new C32510b(this);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: da.a$a */
    public class a implements b {
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: da.a$b */
    public interface b {
    }

    /* renamed from: e */
    public abstract void mo32537e();

    @NonNull
    /* renamed from: a */
    public <T extends b> T m132347a() {
        return (T) this.f125831c;
    }

    @NonNull
    /* renamed from: b */
    public C32510b m132348b() {
        return this.f125832d;
    }

    @NonNull
    /* renamed from: c */
    public Application m132349c() {
        return this.f125829a;
    }

    @NonNull
    /* renamed from: d */
    public String m132350d() {
        return this.f125830b;
    }

    public AbstractC32509a(@NonNull Application application, @NonNull String name, @NonNull b bridge) {
        this.f125829a = application;
        this.f125830b = name;
        this.f125831c = bridge;
    }
}
