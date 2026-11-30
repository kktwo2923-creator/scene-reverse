package a;

import android.widget.Toast;
import com.omarea.model.ProcessInfo;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityProcess;

/* loaded from: classes.dex */
public final class cf extends om1 implements as0 {
    public final /* synthetic */ ProcessInfo g;
    public final /* synthetic */ ActivityProcess h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cf(ProcessInfo processInfo, ActivityProcess activityProcess, kz kzVar) {
        super(2, kzVar);
        this.g = processInfo;
        this.h = activityProcess;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new cf(this.g, this.h, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        ActivityProcess activityProcess = this.h;
        ProcessInfo processInfo = this.g;
        if (processInfo != null) {
            try {
                ActivityProcess.q(activityProcess, processInfo);
            } catch (Throwable th) {
                xk1.R(th);
            }
        } else {
            Toast.makeText(activityProcess, activityProcess.getString(R.string.process_not_found), 0).show();
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        cf cfVar = (cf) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        cfVar.e(ur1Var);
        return ur1Var;
    }
}
