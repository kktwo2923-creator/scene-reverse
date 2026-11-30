package a;

import android.content.Context;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.omarea.ui.apps.Games;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class us0 extends om1 implements as0 {
    public final /* synthetic */ Games g;
    public final /* synthetic */ ArrayList h;
    public final /* synthetic */ String[] i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public us0(Games games, ArrayList arrayList, String[] strArr, kz kzVar) {
        super(2, kzVar);
        this.g = games;
        this.h = arrayList;
        this.i = strArr;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new us0(this.g, this.h, this.i, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        RecyclerView games;
        xk1.B1(obj);
        Games games2 = this.g;
        boolean isAttachedToWindow = games2.isAttachedToWindow();
        ur1 ur1Var = ur1.f627a;
        if (!isAttachedToWindow) {
            return ur1Var;
        }
        try {
            Context applicationContext = games2.getContext().getApplicationContext();
            xk1.z(applicationContext, "context.applicationContext");
            ii iiVar = new ii(applicationContext, this.h);
            uk1 uk1Var = new uk1(iiVar, games2.i);
            aw0 aw0Var = new aw0(uk1Var);
            games = games2.getGames();
            if (!(games.getLayoutManager() instanceof GridLayoutManager)) {
                games2.g(null);
            }
            games.setAdapter(iiVar);
            aw0Var.g(games);
            iiVar.m = new ss0(iiVar, games2);
            iiVar.n = new ts0(uk1Var, iiVar, games2);
        } catch (Exception unused) {
        }
        return ur1Var;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((us0) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
