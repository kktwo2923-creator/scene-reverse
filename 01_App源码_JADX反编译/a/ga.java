package a;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.omarea.model.FpsWatchSession;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityFpsSessions;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class ga extends om1 implements as0 {
    public ArrayList g;
    public pp h;
    public q01 i;
    public Drawable j;
    public Iterator k;
    public FpsWatchSession l;
    public int m;
    public final /* synthetic */ ActivityFpsSessions n;
    public final /* synthetic */ boolean o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ga(ActivityFpsSessions activityFpsSessions, boolean z, kz kzVar) {
        super(2, kzVar);
        this.n = activityFpsSessions;
        this.o = z;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new ga(this.n, this.o, kzVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00ec  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x00bf -> B:13:0x00c9). Please report as a decompilation issue!!! */
    @Override // a.nr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(Object obj) {
        Drawable b;
        ArrayList arrayList;
        pp ppVar;
        ga gaVar;
        q01 q01Var;
        Iterator it;
        m00 m00Var = m00.c;
        int i = this.m;
        if (i == 0) {
            xk1.B1(obj);
            f30 f30Var = f30.f142a;
            this.m = 1;
            if (f30Var.J(1000, this) == m00Var) {
                return m00Var;
            }
        } else if (i == 1) {
            xk1.B1(obj);
        } else {
            if (i != 2) {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                xk1.B1(obj);
                return ur1.f627a;
            }
            FpsWatchSession fpsWatchSession = this.l;
            Iterator it2 = this.k;
            Drawable drawable = this.j;
            q01 q01Var2 = this.i;
            pp ppVar2 = this.h;
            ArrayList arrayList2 = this.g;
            xk1.B1(obj);
            ArrayList arrayList3 = arrayList2;
            pp ppVar3 = ppVar2;
            q01 q01Var3 = q01Var2;
            Drawable drawable2 = drawable;
            Iterator it3 = it2;
            FpsWatchSession fpsWatchSession2 = fpsWatchSession;
            m00 m00Var2 = m00Var;
            ga gaVar2 = this;
            lp lpVar = (lp) obj;
            if (xk1.g(lpVar.f353a, fpsWatchSession2.packageName)) {
                fpsWatchSession2.appName = lpVar.f353a;
                Drawable drawable3 = lpVar.b;
                if (drawable3 == null) {
                    drawable3 = drawable2;
                }
                fpsWatchSession2.appIcon = drawable3;
            } else {
                String str = fpsWatchSession2.packageName;
                xk1.z(str, "it.packageName");
                lp X1 = q01Var3.X1(str);
                fpsWatchSession2.appName = X1.f353a;
                Drawable drawable4 = X1.b;
                if (drawable4 == null) {
                    drawable4 = drawable2;
                }
                fpsWatchSession2.appIcon = drawable4;
            }
            gaVar = gaVar2;
            m00Var = m00Var2;
            it = it3;
            b = drawable2;
            q01Var = q01Var3;
            ppVar = ppVar3;
            arrayList = arrayList3;
            if (it.hasNext()) {
                FpsWatchSession fpsWatchSession3 = (FpsWatchSession) it.next();
                String str2 = fpsWatchSession3.packageName;
                xk1.z(str2, "it.packageName");
                t40 Z1 = ppVar.Z1(str2);
                gaVar.g = arrayList;
                gaVar.h = ppVar;
                gaVar.i = q01Var;
                gaVar.j = b;
                gaVar.k = it;
                gaVar.l = fpsWatchSession3;
                gaVar.m = 2;
                Object o = Z1.o(gaVar);
                if (o == m00Var) {
                    return m00Var;
                }
                m00 m00Var3 = m00Var;
                gaVar2 = gaVar;
                obj = o;
                arrayList3 = arrayList;
                ppVar3 = ppVar;
                q01Var3 = q01Var;
                drawable2 = b;
                it3 = it;
                fpsWatchSession2 = fpsWatchSession3;
                m00Var2 = m00Var3;
                lp lpVar2 = (lp) obj;
                if (xk1.g(lpVar2.f353a, fpsWatchSession2.packageName)) {
                }
                gaVar = gaVar2;
                m00Var = m00Var2;
                it = it3;
                b = drawable2;
                q01Var = q01Var3;
                ppVar = ppVar3;
                arrayList = arrayList3;
                if (it.hasNext()) {
                    j40 j40Var = za0.f763a;
                    y01 y01Var = a11.f10a;
                    fa faVar = new fa(gaVar.n, arrayList, null);
                    gaVar.g = null;
                    gaVar.h = null;
                    gaVar.i = null;
                    gaVar.j = null;
                    gaVar.k = null;
                    gaVar.l = null;
                    gaVar.m = 3;
                    if (q30.L1(y01Var, faVar, gaVar) == m00Var) {
                        return m00Var;
                    }
                    return ur1.f627a;
                }
            }
        }
        h81 h81Var = this.n.p;
        if (h81Var == null) {
            xk1.C1("fpsWatchStore");
            throw null;
        }
        ArrayList T = h81Var.T();
        if (this.n.s != T.size() || this.o) {
            pp ppVar4 = new pp(this.n.getContext(), 0, 6, 0);
            q01 q01Var4 = new q01(this.n.getContext(), false, 6);
            Context context = this.n.getContext();
            Object obj2 = gz.f201a;
            b = ez.b(context, R.drawable.process_android);
            Iterator it4 = T.iterator();
            arrayList = T;
            ppVar = ppVar4;
            gaVar = this;
            q01Var = q01Var4;
            it = it4;
            if (it.hasNext()) {
            }
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((ga) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
