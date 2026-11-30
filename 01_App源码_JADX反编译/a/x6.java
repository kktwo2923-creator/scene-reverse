package a;

import android.widget.TextView;
import com.omarea.vtools.activities.ActivityCpuControl;
import java.io.File;

/* loaded from: classes.dex */
public final class x6 extends om1 implements as0 {
    public final /* synthetic */ TextView g;
    public final /* synthetic */ ActivityCpuControl h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x6(TextView textView, ActivityCpuControl activityCpuControl, kz kzVar) {
        super(2, kzVar);
        this.g = textView;
        this.h = activityCpuControl;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new x6(this.g, this.h, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        boolean z2;
        xk1.B1(obj);
        File file = new File("/dev/cpuctl");
        if (file.exists() && file.isDirectory()) {
            z2 = true;
        } else {
            f30 f30Var = f30.f142a;
            z2 = am1.z2(f30.M("path-basic-info", "/dev/cpuctl", 10000L), "dir");
        }
        TextView textView = this.g;
        if (z2) {
            textView.setOnClickListener(new w6(textView, this.h, 0));
        } else {
            textView.setVisibility(8);
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        x6 x6Var = (x6) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        x6Var.e(ur1Var);
        return ur1Var;
    }
}
