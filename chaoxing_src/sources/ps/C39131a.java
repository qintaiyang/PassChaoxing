package ps;

import androidx.annotation.NonNull;
import com.chaoxing.android.cxscan.Code;
import com.chaoxing.study.course.scanner.InterfaceC24565a;
import com.chaoxing.study.course.scanner.Option;
import com.chaoxing.study.course.scanner.Student;
import com.chaoxing.study.course.scanner.activity.ActivityQuestion;
import java.util.List;
import java.util.Objects;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ps.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C39131a implements InterfaceC24565a {

    /* renamed from: a */
    public final ActivityQuestion f142281a;

    @Override // com.chaoxing.study.course.scanner.InterfaceC24565a
    /* renamed from: a */
    public Option mo100473a(@NonNull Code code) {
        List<Student> students = this.f142281a.getStudents();
        if (students == null) {
            return null;
        }
        for (Student student : students) {
            if (Objects.equals(student.getUid(), code.content)) {
                String optionString = Option.getOptionString(code);
                return new Option(student, student.getName(), code, Objects.equals(this.f142281a.getRightAnswer(), optionString), optionString);
            }
        }
        return null;
    }

    public C39131a(@NonNull ActivityQuestion activityQuestion) {
        this.f142281a = activityQuestion;
    }
}
