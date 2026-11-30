package a;

import android.content.Intent;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.activities.ActivityEditor;
import com.omarea.vtools.activities.ActivityMagisk;

/* loaded from: classes.dex */
public final class tb extends tx0 implements wr0 {
    public final /* synthetic */ int d;
    public final /* synthetic */ ActivityMagisk e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tb(ActivityMagisk activityMagisk, int i) {
        super(1);
        this.d = i;
        this.e = activityMagisk;
    }

    public final void a(ff1 ff1Var) {
        int i = this.d;
        ActivityMagisk activityMagisk = this.e;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                xk1.A(ff1Var, "file");
                Intent intent = new Intent(activityMagisk, (Class<?>) ActivityEditor.class);
                intent.putExtra("file", ff1Var.c);
                intent.putExtra("rootMode", true);
                activityMagisk.startActivity(intent);
                break;
            default:
                xk1.A(ff1Var, "file");
                mz.j(ff1Var.c);
                al alVar = activityMagisk.e;
                xk1.x(alVar);
                alVar.w();
                break;
        }
    }

    @Override // a.wr0
    public final /* bridge */ /* synthetic */ Object i(Object obj) {
        ur1 ur1Var = ur1.f627a;
        switch (this.d) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                a((ff1) obj);
                break;
            default:
                a((ff1) obj);
                break;
        }
        return ur1Var;
    }
}
