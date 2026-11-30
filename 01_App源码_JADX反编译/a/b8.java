package a;

import android.content.Intent;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.activities.ActivityFileSelector;
import java.io.File;

/* loaded from: classes.dex */
public final class b8 extends tx0 implements wr0 {
    public final /* synthetic */ int d;
    public final /* synthetic */ ActivityFileSelector e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b8(ActivityFileSelector activityFileSelector, int i) {
        super(1);
        this.d = i;
        this.e = activityFileSelector;
    }

    @Override // a.wr0
    public final Object i(Object obj) {
        ur1 ur1Var = ur1.f627a;
        int i = this.d;
        ActivityFileSelector activityFileSelector = this.e;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                String str = (String) obj;
                xk1.A(str, "path");
                fc0 fc0Var = ActivityFileSelector.m;
                if (!((Boolean) activityFileSelector.l.a()).booleanValue()) {
                    wj wjVar = activityFileSelector.g;
                    xk1.x(wjVar);
                    wjVar.q(new File(nv1.s(str).c));
                    break;
                } else {
                    al alVar = activityFileSelector.h;
                    xk1.x(alVar);
                    alVar.v(nv1.s(str));
                    break;
                }
            default:
                ff1 ff1Var = (ff1) obj;
                xk1.A(ff1Var, "file");
                activityFileSelector.setResult(-1, new Intent().putExtra("file", ff1Var.c));
                activityFileSelector.finish();
                break;
        }
        return ur1Var;
    }
}
