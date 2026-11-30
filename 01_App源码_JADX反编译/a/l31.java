package a;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import android.view.MenuItem;
import android.widget.PopupWindow;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public final class l31 extends uz0 implements v21 {
    public static final Method F;
    public v21 E;

    static {
        try {
            if (Build.VERSION.SDK_INT <= 28) {
                F = PopupWindow.class.getDeclaredMethod("setTouchModal", Boolean.TYPE);
            }
        } catch (NoSuchMethodException unused) {
            Log.i("MenuPopupWindow", "Could not find method setTouchModal() on PopupWindow. Oh well.");
        }
    }

    @Override // a.uz0
    public final yb0 a(Context context, boolean z) {
        k31 k31Var = new k31(context, z);
        k31Var.setHoverListener(this);
        return k31Var;
    }

    @Override // a.v21
    public final void h(o21 o21Var, w21 w21Var) {
        v21 v21Var = this.E;
        if (v21Var != null) {
            v21Var.h(o21Var, w21Var);
        }
    }

    @Override // a.v21
    public final void q(o21 o21Var, MenuItem menuItem) {
        v21 v21Var = this.E;
        if (v21Var != null) {
            v21Var.q(o21Var, menuItem);
        }
    }
}
