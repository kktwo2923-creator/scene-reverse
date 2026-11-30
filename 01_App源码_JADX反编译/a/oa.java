package a;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.drawable.Drawable;
import com.omarea.model.SceneConfigInfo;
import java.util.List;

/* loaded from: classes.dex */
public final class oa extends Thread {
    public final Context c;
    public final List d;
    public final Runnable e;
    public final boolean f;
    public final PackageManager g;

    public oa(Context context, List list, ja jaVar, boolean z) {
        xk1.A(context, "context");
        xk1.A(list, "selectedItems");
        this.c = context;
        this.d = list;
        this.e = jaVar;
        this.f = z;
        PackageManager packageManager = context.getPackageManager();
        xk1.z(packageManager, "context.packageManager");
        this.g = packageManager;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Drawable drawable;
        fv fvVar = new fv(this.c, 2);
        q01 q01Var = new q01(this.c, false, 6);
        for (String str : this.d) {
            SceneConfigInfo d = fvVar.d(str);
            d.freeze = true;
            if (fvVar.p(d)) {
                try {
                    drawable = this.g.getApplicationIcon(str);
                } catch (Exception unused) {
                    drawable = null;
                }
                if (drawable != null) {
                    q01Var.c2(drawable, str);
                }
                if (this.f) {
                    ga1 ga1Var = kh1.m;
                    ga1.s(str);
                } else {
                    ga1 ga1Var2 = kh1.m;
                    ga1.e(str);
                }
            }
        }
        fvVar.close();
        this.e.run();
    }
}
