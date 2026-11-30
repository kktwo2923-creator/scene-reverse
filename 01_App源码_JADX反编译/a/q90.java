package a;

import android.app.AlertDialog;
import android.content.Context;
import android.widget.Button;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class q90 extends om1 implements as0 {
    public int g;
    public final /* synthetic */ AlertDialog h;
    public final /* synthetic */ String i;
    public final /* synthetic */ Button j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q90(AlertDialog alertDialog, String str, Button button, kz kzVar) {
        super(2, kzVar);
        this.h = alertDialog;
        this.i = str;
        this.j = button;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new q90(this.h, this.i, this.j, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        m00 m00Var = m00.c;
        int i = this.g;
        Button button = this.j;
        int i2 = 1;
        try {
        } catch (Exception unused) {
            j40 j40Var = za0.f763a;
            y01 y01Var = a11.f10a;
            p90 p90Var = new p90(button, null);
            this.g = 2;
            if (q30.L1(y01Var, p90Var, this) == m00Var) {
                return m00Var;
            }
        }
        if (i == 0) {
            xk1.B1(obj);
            Context context = this.h.getContext();
            xk1.z(context, "context");
            ji1 ji1Var = new ji1(context);
            String str = this.i;
            xk1.A(str, "uid");
            FutureTask futureTask = new FutureTask(new ci1(ji1Var, str, i2));
            q30.K0(q30.b(za0.b), null, new fi1(futureTask, null), 3);
            Boolean bool = (Boolean) futureTask.get(5L, TimeUnit.SECONDS);
            y01 y01Var2 = a11.f10a;
            o90 o90Var = new o90(bool, button, null);
            this.g = 1;
            if (q30.L1(y01Var2, o90Var, this) == m00Var) {
                return m00Var;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                xk1.B1(obj);
                return ur1.f627a;
            }
            xk1.B1(obj);
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((q90) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
