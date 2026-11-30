package a;

import android.content.Context;
import android.content.Intent;
import com.omarea.Scene;
import com.omarea.vtools.R;

/* loaded from: classes.dex */
public final class c1 extends om1 implements as0 {
    public final /* synthetic */ mz g;
    public final /* synthetic */ Context h;
    public final /* synthetic */ Runnable i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(mz mzVar, Context context, Runnable runnable, kz kzVar) {
        super(2, kzVar);
        this.g = mzVar;
        this.h = context;
        this.i = runnable;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new c1(this.g, this.h, this.i, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        this.g.getClass();
        Context context = this.h;
        if (mz.Q(context)) {
            try {
                this.i.run();
            } catch (Throwable th) {
                xk1.R(th);
            }
        } else {
            try {
                fq fqVar = Scene.e;
                String string = context.getString(R.string.accessibility_please_activate);
                xk1.z(string, "context.getString(R.stri…sibility_please_activate)");
                nv1.Y(string, 0);
                context.startActivity(new Intent("android.settings.ACCESSIBILITY_SETTINGS"));
            } catch (Exception unused) {
            }
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        c1 c1Var = (c1) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        c1Var.e(ur1Var);
        return ur1Var;
    }
}
