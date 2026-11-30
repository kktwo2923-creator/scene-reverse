package androidx.lifecycle;

import a.ba1;
import a.dy0;
import a.fv0;
import a.hy0;
import a.iy0;
import a.qp;
import a.ud0;
import a.xk1;
import a.z91;
import android.app.Application;
import android.content.Context;
import android.os.Handler;
import java.util.List;

/* loaded from: classes.dex */
public final class ProcessLifecycleInitializer implements fv0 {
    @Override // a.fv0
    public final List a() {
        return ud0.c;
    }

    @Override // a.fv0
    public final Object b(Context context) {
        xk1.A(context, "context");
        qp c = qp.c(context);
        xk1.z(c, "getInstance(context)");
        if (!c.b.contains(ProcessLifecycleInitializer.class)) {
            throw new IllegalStateException("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml".toString());
        }
        if (!iy0.f266a.getAndSet(true)) {
            Context applicationContext = context.getApplicationContext();
            xk1.y(applicationContext, "null cannot be cast to non-null type android.app.Application");
            ((Application) applicationContext).registerActivityLifecycleCallbacks(new hy0());
        }
        ba1 ba1Var = ba1.k;
        ba1Var.getClass();
        ba1Var.g = new Handler();
        ba1Var.h.e(dy0.ON_CREATE);
        Context applicationContext2 = context.getApplicationContext();
        xk1.y(applicationContext2, "null cannot be cast to non-null type android.app.Application");
        ((Application) applicationContext2).registerActivityLifecycleCallbacks(new z91(ba1Var));
        return ba1Var;
    }
}
