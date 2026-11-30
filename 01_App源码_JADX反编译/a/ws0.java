package a;

import android.content.Context;
import android.content.SharedPreferences;
import com.omarea.model.AppInfo;
import com.omarea.ui.apps.Games;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class ws0 extends om1 implements as0 {
    public int g;
    public final /* synthetic */ SharedPreferences h;
    public final /* synthetic */ Games i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ws0(SharedPreferences sharedPreferences, Games games, kz kzVar) {
        super(2, kzVar);
        this.h = sharedPreferences;
        this.i = games;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new ws0(this.h, this.i, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        Games games = this.i;
        m00 m00Var = m00.c;
        int i = this.g;
        try {
            if (i == 0) {
                xk1.B1(obj);
                String string = this.h.getString(games.j, "");
                xk1.x(string);
                List w2 = am1.w2(string, new String[]{","}, 0, 6);
                Context context = games.getContext();
                xk1.z(context, "context");
                String[] a2 = new bk(context).a();
                int length = a2.length;
                if (a2.length > 1) {
                    sq.l2(a2, new vs0(w2, length, 0));
                }
                Context context2 = games.getContext();
                xk1.z(context2, "context");
                sp spVar = new sp(context2, true);
                ArrayList arrayList = new ArrayList();
                for (String str : a2) {
                    AppInfo c = spVar.c(str);
                    if (c != null) {
                        arrayList.add(c);
                    }
                }
                j40 j40Var = za0.f763a;
                y01 y01Var = a11.f10a;
                us0 us0Var = new us0(games, arrayList, a2, null);
                this.g = 1;
                if (q30.L1(y01Var, us0Var, this) == m00Var) {
                    return m00Var;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                xk1.B1(obj);
            }
        } catch (Exception e) {
            e.getStackTrace();
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((ws0) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
