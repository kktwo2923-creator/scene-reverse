package a;

import android.os.Build;
import android.view.View;

/* loaded from: classes.dex */
public class lv1 extends kv1 {
    public static boolean h = true;

    @Override // a.nv1
    public void Q(View view, int i) {
        if (Build.VERSION.SDK_INT == 28) {
            super.Q(view, i);
        } else if (h) {
            try {
                view.setTransitionVisibility(i);
            } catch (NoSuchMethodError unused) {
                h = false;
            }
        }
    }
}
