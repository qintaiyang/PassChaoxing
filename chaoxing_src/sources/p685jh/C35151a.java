package p685jh;

import android.app.Activity;
import android.hardware.Camera;
import com.chaoxing.facedetection.widget.CameraView;
import com.chaoxing.mobile.exam.face.window.ExamFaceWindow;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: jh.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C35151a {

    /* renamed from: a */
    public ExamFaceWindow f132743a;

    /* renamed from: b */
    public b f132744b;

    /* renamed from: c */
    public final CameraView.AbstractC6911b f132745c = new a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: jh.a$a */
    public class a extends CameraView.AbstractC6911b {
        public a() {
        }

        @Override // com.chaoxing.facedetection.widget.CameraView.AbstractC6911b
        /* renamed from: a */
        public void mo25255a(CameraView cameraView) {
            if (C35151a.this.f132744b != null) {
                C35151a.this.f132744b.mo47031a();
            }
        }

        @Override // com.chaoxing.facedetection.widget.CameraView.AbstractC6911b
        /* renamed from: b */
        public void mo25256b(Exception e11) {
            if (C35151a.this.f132744b != null) {
                C35151a.this.f132744b.mo47033c(C35151a.this.f132743a == null || C35151a.this.f132743a.m47070i(), e11.getMessage());
            }
        }

        @Override // com.chaoxing.facedetection.widget.CameraView.AbstractC6911b
        /* renamed from: c */
        public void mo25301c(CameraView cameraView) {
            if (C35151a.this.f132744b != null) {
                C35151a.this.f132744b.mo47034d(C35151a.this.f132743a == null || C35151a.this.f132743a.m47070i());
            }
        }

        @Override // com.chaoxing.facedetection.widget.CameraView.AbstractC6911b
        /* renamed from: f */
        public void mo25302f(CameraView cameraView, byte[] data) {
            if (C35151a.this.f132744b != null) {
                C35151a.this.f132744b.mo47032b(data, cameraView.getFacing() == 1, cameraView.getCamera() != null ? cameraView.getCamera().getParameters().getPreviewSize() : null, 17, cameraView.getCameraDisplayOrientation());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: jh.a$b */
    public interface b {
        /* renamed from: a */
        void mo47031a();

        /* renamed from: b */
        void mo47032b(byte[] data, boolean isFacing, Camera.Size previewSize, int format, int displayOrientation);

        /* renamed from: c */
        void mo47033c(boolean isFacing, String error);

        /* renamed from: d */
        void mo47034d(boolean isFacing);
    }

    /* renamed from: c */
    public void m139499c(int cameraId) {
        ExamFaceWindow examFaceWindow = this.f132743a;
        if (examFaceWindow != null) {
            examFaceWindow.m47067e(cameraId);
        }
    }

    /* renamed from: d */
    public void m139500d() {
        ExamFaceWindow examFaceWindow = this.f132743a;
        if (examFaceWindow != null) {
            examFaceWindow.m47068g();
        }
    }

    /* renamed from: e */
    public void m139501e() {
        ExamFaceWindow examFaceWindow = this.f132743a;
        if (examFaceWindow != null) {
            examFaceWindow.getCameraView().mo25486e(this.f132745c);
            this.f132743a.m47072k();
            this.f132743a = null;
        }
        this.f132744b = null;
    }

    /* renamed from: f */
    public void m139502f(b faceCameraCallback) {
        this.f132744b = faceCameraCallback;
    }

    /* renamed from: g */
    public void m139503g(Activity activity, int screenOrientation) {
        if (this.f132743a == null) {
            ExamFaceWindow examFaceWindow = new ExamFaceWindow(activity);
            this.f132743a = examFaceWindow;
            examFaceWindow.getCameraView().mo25482a(this.f132745c);
            this.f132743a.m47073l(true, screenOrientation);
        }
        this.f132743a.m47074m();
    }
}
