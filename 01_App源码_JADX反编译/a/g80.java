package a;

import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.omarea.model.FpsWatchSession;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class g80 extends om1 implements as0 {
    public pp g;
    public q01 h;
    public Drawable i;
    public Iterator j;
    public FpsWatchSession k;
    public int l;
    public final /* synthetic */ ArrayList m;
    public final /* synthetic */ pp n;
    public final /* synthetic */ q01 o;
    public final /* synthetic */ Drawable p;
    public final /* synthetic */ View q;
    public final /* synthetic */ LinearLayoutManager r;
    public final /* synthetic */ u80 s;
    public final /* synthetic */ wr0 t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g80(ArrayList arrayList, pp ppVar, q01 q01Var, Drawable drawable, View view, LinearLayoutManager linearLayoutManager, u80 u80Var, wr0 wr0Var, kz kzVar) {
        super(2, kzVar);
        this.m = arrayList;
        this.n = ppVar;
        this.o = q01Var;
        this.p = drawable;
        this.q = view;
        this.r = linearLayoutManager;
        this.s = u80Var;
        this.t = wr0Var;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new g80(this.m, this.n, this.o, this.p, this.q, this.r, this.s, this.t, kzVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0071 -> B:12:0x007a). Please report as a decompilation issue!!! */
    @Override // a.nr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(Object obj) {
        pp ppVar;
        Iterator it;
        g80 g80Var;
        q01 q01Var;
        Drawable drawable;
        m00 m00Var = m00.c;
        int i = this.l;
        if (i == 0) {
            xk1.B1(obj);
            Iterator it2 = this.m.iterator();
            pp ppVar2 = this.n;
            ppVar = ppVar2;
            it = it2;
            g80Var = this;
            q01Var = this.o;
            drawable = this.p;
            if (it.hasNext()) {
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                xk1.B1(obj);
                return ur1.f627a;
            }
            FpsWatchSession fpsWatchSession = this.k;
            Iterator it3 = this.j;
            Drawable drawable2 = this.i;
            q01 q01Var2 = this.h;
            pp ppVar3 = this.g;
            xk1.B1(obj);
            Object o = obj;
            pp ppVar4 = ppVar3;
            q01 q01Var3 = q01Var2;
            Drawable drawable3 = drawable2;
            Iterator it4 = it3;
            g80 g80Var2 = this;
            lp lpVar = (lp) o;
            if (xk1.g(lpVar.f353a, fpsWatchSession.packageName)) {
                fpsWatchSession.appName = lpVar.f353a;
                Drawable drawable4 = lpVar.b;
                if (drawable4 == null) {
                    drawable4 = drawable3;
                }
                fpsWatchSession.appIcon = drawable4;
            } else {
                String str = fpsWatchSession.packageName;
                xk1.z(str, "it.packageName");
                lp X1 = q01Var3.X1(str);
                fpsWatchSession.appName = X1.f353a;
                Drawable drawable5 = X1.b;
                if (drawable5 == null) {
                    drawable5 = drawable3;
                }
                fpsWatchSession.appIcon = drawable5;
            }
            g80Var = g80Var2;
            it = it4;
            drawable = drawable3;
            q01Var = q01Var3;
            ppVar = ppVar4;
            if (it.hasNext()) {
                FpsWatchSession fpsWatchSession2 = (FpsWatchSession) it.next();
                String str2 = fpsWatchSession2.packageName;
                xk1.z(str2, "it.packageName");
                t40 Z1 = ppVar.Z1(str2);
                g80Var.g = ppVar;
                g80Var.h = q01Var;
                g80Var.i = drawable;
                g80Var.j = it;
                g80Var.k = fpsWatchSession2;
                g80Var.l = 1;
                o = Z1.o(g80Var);
                if (o == m00Var) {
                    return m00Var;
                }
                Iterator it5 = it;
                g80Var2 = g80Var;
                fpsWatchSession = fpsWatchSession2;
                ppVar4 = ppVar;
                q01Var3 = q01Var;
                drawable3 = drawable;
                it4 = it5;
                lp lpVar2 = (lp) o;
                if (xk1.g(lpVar2.f353a, fpsWatchSession.packageName)) {
                }
                g80Var = g80Var2;
                it = it4;
                drawable = drawable3;
                q01Var = q01Var3;
                ppVar = ppVar4;
                if (it.hasNext()) {
                    ed1 ed1Var = new ed1();
                    j40 j40Var = za0.f763a;
                    y01 y01Var = a11.f10a;
                    f80 f80Var = new f80(g80Var.q, g80Var.r, g80Var.m, ed1Var, g80Var.s, g80Var.t, null);
                    g80Var.g = null;
                    g80Var.h = null;
                    g80Var.i = null;
                    g80Var.j = null;
                    g80Var.k = null;
                    g80Var.l = 2;
                    if (q30.L1(y01Var, f80Var, g80Var) == m00Var) {
                        return m00Var;
                    }
                    return ur1.f627a;
                }
            }
        }
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((g80) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
