package a;

import android.graphics.Rect;
import android.view.MenuItem;
import android.view.View;
import com.omarea.krscript.model.ShellHandlerBase;

/* loaded from: classes.dex */
public final class nu implements Runnable {
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ nu(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.c = i;
        this.g = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.c;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                ou ouVar = (ou) obj3;
                if (ouVar != null) {
                    ux0 ux0Var = (ux0) this.g;
                    ((pu) ux0Var.d).C = true;
                    ouVar.b.c(false);
                    ((pu) ux0Var.d).C = false;
                }
                MenuItem menuItem = (MenuItem) obj2;
                if (menuItem.isEnabled() && menuItem.hasSubMenu()) {
                    ((o21) obj).q(menuItem, null, 4);
                    break;
                }
                break;
            default:
                ((bq0) obj3).getClass();
                bq0.g((View) obj2, (Rect) obj);
                break;
        }
    }
}
