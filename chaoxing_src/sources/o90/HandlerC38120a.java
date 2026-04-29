package o90;

import android.content.Context;
import android.os.HandlerThread;
import android.os.Message;
import android.text.TextUtils;
import com.iflytek.cloud.ErrorCode;
import com.iflytek.cloud.SpeechError;
import com.iflytek.cloud.SpeechListener;
import com.iflytek.cloud.SpeechUtility;
import com.iflytek.cloud.msc.module.z895z;
import com.iflytek.cloud.msc.util.log.DebugLog;
import java.io.IOException;
import m90.C37700a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: o90.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class HandlerC38120a extends z895z {

    /* renamed from: a */
    private SpeechListener f140725a;

    /* renamed from: b */
    private C38121b f140726b;

    /* renamed from: c */
    private String f140727c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: o90.a$a */
    public class a {

        /* renamed from: a */
        public byte[] f140728a;

        /* renamed from: b */
        public String f140729b;

        public a(byte[] bArr, String str) {
            this.f140728a = bArr;
            this.f140729b = str;
        }

        /* renamed from: a */
        public String m156907a() {
            return this.f140729b;
        }

        /* renamed from: b */
        public byte[] m156908b() {
            return this.f140728a;
        }
    }

    public HandlerC38120a(Context context, C37700a c37700a, HandlerThread handlerThread) {
        super(context, handlerThread);
        this.f140725a = null;
        this.f140726b = new C38121b();
        this.f140727c = null;
        setParams(c37700a);
    }

    /* renamed from: a */
    public void m156904a(SpeechListener speechListener) {
        this.f140725a = speechListener;
        sendMsg(11);
    }

    @Override // com.iflytek.cloud.msc.module.z895z
    public String getClientID() {
        return null;
    }

    @Override // com.iflytek.cloud.msc.module.z895z
    public String getSessionID() {
        return null;
    }

    /* renamed from: a */
    public void m156905a(SpeechListener speechListener, String str) {
        setStatus(z895z.z235z.start);
        this.f140727c = "sch";
        this.f140725a = speechListener;
        sendMsg(obtainMessage(12, str));
    }

    @Override // com.iflytek.cloud.msc.module.z895z
    public void onEnd(SpeechError speechError) {
        super.onEnd(speechError);
        if (this.f140725a != null && !this.mUserCancel) {
            this.f140725a.onCompleted(speechError);
        }
    }

    @Override // com.iflytek.cloud.msc.module.z895z
    public void onMsgProcess(Message message) throws Throwable {
        byte[] bArrM156913e;
        super.onMsgProcess(message);
        if (SpeechUtility.getUtility() == null) {
            DebugLog.LogE("MscCommon process while utility is null!");
            exit(new SpeechError(ErrorCode.ERROR_LOGIN));
            return;
        }
        switch (message.what) {
            case 10:
                a aVar = (a) message.obj;
                if (aVar.m156908b() != null && aVar.m156908b().length > 0) {
                    bArrM156913e = this.f140726b.m156913e(this.mContext, aVar.m156907a(), aVar.m156908b(), this);
                    break;
                } else {
                    throw new SpeechError(20009);
                }
                break;
            case 11:
                bArrM156913e = this.f140726b.m156911c(this.mContext, this);
                break;
            case 12:
                String str = (String) message.obj;
                if (!TextUtils.isEmpty(str)) {
                    setStatus(z895z.z235z.waitresult);
                    bArrM156913e = this.f140726b.m156912d(this.mContext, this, str);
                    break;
                } else {
                    throw new SpeechError(20009);
                }
            default:
                bArrM156913e = null;
                break;
        }
        if (bArrM156913e != null) {
            if (this.f140725a != null && !this.mUserCancel) {
                this.f140725a.onBufferReceived(bArrM156913e);
            }
            exit(null);
            return;
        }
        throw new SpeechError(20004);
    }

    public HandlerC38120a(Context context, C37700a c37700a) {
        super(context);
        this.f140725a = null;
        this.f140726b = new C38121b();
        this.f140727c = null;
        setParams(c37700a);
    }

    /* renamed from: a */
    public void m156906a(SpeechListener speechListener, String str, byte[] bArr) {
        this.f140727c = "uup";
        this.f140725a = speechListener;
        sendMsg(obtainMessage(10, new a(bArr, str)));
    }

    /* renamed from: a */
    public SpeechError m156903a(String str, String str2) {
        this.f140727c = "auth";
        try {
            C38121b.m156909a(this.mContext, str, str2, this);
            return null;
        } catch (SpeechError e11) {
            DebugLog.LogE(e11);
            DebugLog.LogD(getTag() + " occur Error = " + e11.toString());
            return e11;
        } catch (IOException e12) {
            DebugLog.LogE(e12);
            SpeechError speechError = new SpeechError(20010);
            DebugLog.LogD(getTag() + " occur Error = " + speechError.toString());
            return speechError;
        } catch (Exception e13) {
            DebugLog.LogE(e13);
            SpeechError speechError2 = new SpeechError(21003);
            DebugLog.LogD(getTag() + " occur Error = " + speechError2.toString());
            return speechError2;
        }
    }
}
