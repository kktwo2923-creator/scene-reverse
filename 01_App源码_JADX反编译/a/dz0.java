package a;

import android.content.Context;
import com.omarea.krscript.model.GroupNode;
import com.omarea.vtools.R;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class dz0 extends kz0 {
    public final boolean g;
    public final ArrayList h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dz0(Context context, boolean z, GroupNode groupNode) {
        super(context, z ? R.layout.kr_group_list_root : R.layout.kr_group_list_item, groupNode);
        xk1.A(context, "context");
        this.g = z;
        this.h = new ArrayList();
        c(groupNode.getTitle());
    }

    public final boolean e(String str) {
        Iterator it = this.h.iterator();
        while (it.hasNext()) {
            kz0 kz0Var = (kz0) it.next();
            if ((kz0Var instanceof cz0) && kz0Var.b.getKey().equals(str)) {
                cz0 cz0Var = (cz0) kz0Var;
                s61 s61Var = cz0Var.g;
                if (s61Var != null) {
                    s61Var.a(cz0Var);
                }
                return true;
            }
            if ((kz0Var instanceof dz0) && ((dz0) kz0Var).e(str)) {
                return true;
            }
        }
        return false;
    }

    public final void f() {
        Iterator it = this.h.iterator();
        while (it.hasNext()) {
            kz0 kz0Var = (kz0) it.next();
            if (kz0Var instanceof dz0) {
                ((dz0) kz0Var).f();
            } else {
                kz0Var.d();
            }
        }
    }

    public final void g(String[] strArr) {
        for (String str : strArr) {
            if (str.equals(this.b.getKey())) {
                f();
            } else {
                Iterator it = this.h.iterator();
                while (it.hasNext()) {
                    kz0 kz0Var = (kz0) it.next();
                    if (kz0Var instanceof dz0) {
                        ((dz0) kz0Var).g(strArr);
                    } else if (kz0Var.b.getKey().equals(str)) {
                        kz0Var.d();
                    }
                }
            }
        }
    }
}
