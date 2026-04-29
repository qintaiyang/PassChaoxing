package d10;

import com.baidu.platform.comapi.UIMsg;
import java.util.HashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: d10.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class AbstractC32374a {

    /* renamed from: a */
    public static final HashMap f125320a;

    static {
        HashMap map = new HashMap();
        f125320a = map;
        map.put(500, "系统错误");
        map.put(501, "链接中断");
        map.put(502, "链接关闭");
        map.put(503, "加入会议失败");
        map.put(504, "发布音频流失败");
        map.put(505, "发布视频流失败");
        map.put(506, "发布桌面共享流失败");
        map.put(507, "取消发布音频流失败");
        map.put(508, "取消发布视频流失败");
        map.put(509, "取消发布桌面共享流失败");
        map.put(510, "订阅音频流失败");
        map.put(511, "订阅视频流失败");
        map.put(512, "订阅桌面共享流失败");
        map.put(513, "取消订阅音频流失败");
        map.put(514, "取消订阅视频流失败");
        map.put(515, "取消订阅桌面共享流失败");
        map.put(516, "摄像头切换失败");
        map.put(517, "restart ice 失败");
        map.put(518, "发送端媒体共享异常");
        map.put(519, "接收端媒体共享异常");
        map.put(520, "切换大小流失败");
        map.put(521, "相机被占用");
        map.put(522, "屏幕共享被占用");
        map.put(Integer.valueOf(UIMsg.MsgDefine.MSG_COMMON_ENGINE), "采集音频异常");
        map.put(524, "采集音频异常");
    }

    /* renamed from: a */
    public static String m131938a(int i11) {
        return (String) f125320a.get(Integer.valueOf(i11));
    }
}
