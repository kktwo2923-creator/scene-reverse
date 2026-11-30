package a;

import android.app.Application;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.Toast;
import com.omarea.Scene;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.activities.ActivityQuickStart;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* loaded from: classes.dex */
public final class i2 implements Runnable {
    public final /* synthetic */ int c;
    public Object d;
    public final Object e;

    public i2(ActivityQuickStart activityQuickStart, String str) {
        this.c = 14;
        xk1.A(activityQuickStart, "context");
        this.d = str;
        this.e = new WeakReference(activityQuickStart);
    }

    public /* synthetic */ i2(Object obj, int i, Object obj2) {
        this.c = i;
        this.e = obj;
        this.d = obj2;
    }

    public /* synthetic */ i2(Object obj, Object obj2, int i) {
        this.c = i;
        this.d = obj;
        this.e = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m21 m21Var;
        int i = 0;
        switch (this.c) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                o21 o21Var = ((l2) this.e).e;
                if (o21Var != null && (m21Var = o21Var.e) != null) {
                    m21Var.r(o21Var);
                }
                View view = (View) ((l2) this.e).j;
                if (view != null && view.getWindowToken() != null) {
                    g2 g2Var = (g2) this.d;
                    if (!g2Var.b()) {
                        if (g2Var.f != null) {
                            g2Var.d(0, 0, false, false);
                        }
                    }
                    ((l2) this.e).u = (g2) this.d;
                }
                ((l2) this.e).w = null;
                return;
            case 1:
                ((jf) this.d).f280a = this.e;
                return;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                ((Application) this.d).unregisterActivityLifecycleCallbacks((jf) this.e);
                return;
            case 3:
                try {
                    Method method = kf.d;
                    if (method != null) {
                        method.invoke(this.d, this.e, Boolean.FALSE, "AppCompat recreation");
                    } else {
                        kf.e.invoke(this.d, this.e, Boolean.FALSE);
                    }
                    return;
                } catch (RuntimeException e) {
                    if (e.getClass() == RuntimeException.class && e.getMessage() != null && e.getMessage().startsWith("Unable to stop")) {
                        throw e;
                    }
                    return;
                } catch (Throwable th) {
                    Log.e("ActivityRecreator", "Exception while invoking performStopActivity", th);
                    return;
                }
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                up0.b((ArrayList) this.d, 4);
                return;
            case 5:
                ((o40) this.d).b();
                return;
            case ShellHandlerBase.EVENT_WRITE /* 6 */:
                ((ll1) this.d).c();
                return;
            case 7:
                ((WebView) ((dw1) ((aw1) this.e).c).c.d).evaluateJavascript(((String) ((aw1) this.e).b) + "(" + ((jw0) this.d) + ")", new zv1(0));
                return;
            case 8:
                ((WebView) ((bw1) this.e).f.c.d).evaluateJavascript(((bw1) this.e).e + "(" + ((jw0) this.d) + ")", new zv1(1));
                return;
            case 9:
                ((WebView) ((bw1) this.e).f.c.d).evaluateJavascript(((bw1) this.e).e + "(" + ((jw0) this.d) + ")", new zv1(2));
                return;
            case 10:
                ((WebView) ((cw1) this.e).h.c.d).evaluateJavascript(((cw1) this.e).d + "(" + ((jw0) this.d) + ")", new zv1(3));
                return;
            case 11:
                Toast.makeText(((ye0) this.e).b, "ExtractFail " + ((String) this.d), 1).show();
                return;
            case 12:
                a20 a20Var = (a20) this.d;
                a20Var.getClass();
                q30.K0(q30.b(za0.b), null, new z10(a20Var.f11a, null), 3);
                return;
            case 13:
                hm1 hm1Var = (hm1) this.e;
                ((ViewGroup) hm1Var.c).removeView((nt0) hm1Var.d);
                ((mt0) ((hm1) this.e).e).c((kt0) this.d);
                return;
            case 14:
                ActivityQuickStart activityQuickStart = (ActivityQuickStart) ((WeakReference) this.e).get();
                if (activityQuickStart != null) {
                    ex0[] ex0VarArr = ActivityQuickStart.f;
                    fq fqVar = Scene.e;
                    nv1.M(new z9(5, activityQuickStart));
                }
                ga1 ga1Var = kh1.m;
                ga1.v((String) this.d);
                fq fqVar2 = Scene.e;
                nv1.M(new z9(6, this));
                return;
            case 15:
                ((gu) ((fu) this.d)).x((zt0) this.e);
                return;
        }
        while (true) {
            try {
                ((Runnable) this.d).run();
            } catch (Throwable th2) {
                q30.r0(sd0.c, th2);
            }
            oy0 oy0Var = (oy0) this.e;
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = oy0.j;
            Runnable l = oy0Var.l();
            if (l == null) {
                return;
            }
            this.d = l;
            i++;
            if (i >= 16 && ((oy0) this.e).e.j()) {
                oy0 oy0Var2 = (oy0) this.e;
                oy0Var2.e.h(oy0Var2, this);
                return;
            }
        }
    }
}
