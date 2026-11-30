package a;

import android.content.Context;
import android.content.SharedPreferences;
import android.view.KeyEvent;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.ui.apps.Games;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityFreezeApps;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class os0 implements m50 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f444a;
    public final /* synthetic */ KeyEvent.Callback b;

    public /* synthetic */ os0(KeyEvent.Callback callback, int i) {
        this.f444a = i;
        this.b = callback;
    }

    @Override // a.m50
    public final void b(ArrayList arrayList) {
        int i = this.f444a;
        KeyEvent.Callback callback = this.b;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                Games games = (Games) callback;
                ArrayList arrayList2 = new ArrayList(sq.Y1(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((wh) it.next()).getPackageName());
                }
                ArrayList arrayList3 = new ArrayList(arrayList2);
                ex0[] ex0VarArr = Games.l;
                games.getClass();
                if (arrayList3.size() > 0) {
                    Context context = games.getContext();
                    xk1.z(context, "context");
                    xk1.z(context.getResources().getStringArray(R.array.config_games_blacklist), "context.resources.getStr…y.config_games_blacklist)");
                    xk1.x(context.getPackageManager());
                    SharedPreferences sharedPreferences = context.getSharedPreferences("games", 0);
                    xk1.x(sharedPreferences);
                    SharedPreferences.Editor edit = sharedPreferences.edit();
                    Iterator it2 = arrayList3.iterator();
                    while (it2.hasNext()) {
                        edit.putBoolean((String) it2.next(), true);
                    }
                    edit.apply();
                    games.h();
                    break;
                }
                break;
            default:
                ActivityFreezeApps activityFreezeApps = (ActivityFreezeApps) callback;
                ArrayList arrayList4 = new ArrayList(sq.Y1(arrayList, 10));
                Iterator it3 = arrayList.iterator();
                while (it3.hasNext()) {
                    arrayList4.add(((wh) it3.next()).getPackageName());
                }
                activityFreezeApps.addFreezeApps(new ArrayList(arrayList4));
                break;
        }
    }
}
