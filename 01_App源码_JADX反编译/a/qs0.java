package a;

import android.content.Context;
import com.omarea.model.AppInfo;
import com.omarea.ui.apps.Games;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class qs0 extends om1 implements as0 {
    public int g;
    public final /* synthetic */ Games h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qs0(Games games, kz kzVar) {
        super(2, kzVar);
        this.h = games;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new qs0(this.h, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        m00 m00Var = m00.c;
        int i = this.g;
        if (i == 0) {
            xk1.B1(obj);
            Games games = this.h;
            Context context = games.getContext();
            xk1.z(context, "context");
            ArrayList f = new sp(context, true).f();
            Context context2 = games.getContext();
            xk1.z(context2, "context");
            String[] a2 = new bk(context2).a();
            ArrayList arrayList = new ArrayList();
            Iterator it = f.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (!sq.Z1(a2, ((AppInfo) next).getPackageName())) {
                    arrayList.add(next);
                }
            }
            ArrayList arrayList2 = new ArrayList(sq.Y1(arrayList, 10));
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                AppInfo appInfo = (AppInfo) it2.next();
                wh whVar = new wh();
                whVar.setAppName(appInfo.getAppName());
                whVar.setPackageName(appInfo.getPackageName());
                whVar.setSelected(false);
                arrayList2.add(whVar);
            }
            ArrayList arrayList3 = new ArrayList(arrayList2);
            j40 j40Var = za0.f763a;
            y01 y01Var = a11.f10a;
            ps0 ps0Var = new ps0(games, arrayList3, null);
            this.g = 1;
            if (q30.L1(y01Var, ps0Var, this) == m00Var) {
                return m00Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            xk1.B1(obj);
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((qs0) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
