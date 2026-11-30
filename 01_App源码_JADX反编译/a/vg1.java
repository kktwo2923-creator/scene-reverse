package a;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.ArraySet;
import com.omarea.krscript.model.ShellHandlerBase;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes.dex */
public final class vg1 implements uu0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f646a;
    public final SharedPreferences b;
    public final ArrayList c;

    public vg1(Context context, int i) {
        this.f646a = i;
        if (i != 1) {
            xk1.A(context, "context");
            this.b = context.getSharedPreferences("scene_actions_enter", 0);
            ArrayList h = new n1(context, 11).h();
            ArrayList arrayList = new ArrayList(sq.Y1(h, 10));
            Iterator it = h.iterator();
            while (it.hasNext()) {
                h30 h30Var = (h30) it.next();
                h30 h30Var2 = new h30();
                h30Var2.b(h30Var.c);
                h30Var2.a(h30Var.d);
                arrayList.add(h30Var2);
            }
            this.c = arrayList;
            return;
        }
        xk1.A(context, "context");
        this.b = context.getSharedPreferences("scene_actions_exit", 0);
        ArrayList h2 = new n1(context, 11).h();
        ArrayList arrayList2 = new ArrayList(sq.Y1(h2, 10));
        Iterator it2 = h2.iterator();
        while (it2.hasNext()) {
            h30 h30Var3 = (h30) it2.next();
            h30 h30Var4 = new h30();
            h30Var4.b(h30Var3.c);
            h30Var4.a(h30Var3.d);
            arrayList2.add(h30Var4);
        }
        this.c = arrayList2;
    }

    public final Set a(String str) {
        int i = this.f646a;
        SharedPreferences sharedPreferences = this.b;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                Set<String> stringSet = sharedPreferences.getStringSet(str, null);
                if (stringSet == null) {
                    break;
                }
                break;
            default:
                Set<String> stringSet2 = sharedPreferences.getStringSet(str, null);
                if (stringSet2 == null) {
                    break;
                }
                break;
        }
        return new ArraySet();
    }

    public final ArrayList b(String str) {
        ArrayList arrayList = this.c;
        switch (this.f646a) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                Set a2 = a(str);
                ArrayList arrayList2 = new ArrayList();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    if (a2.contains(((h30) next).d)) {
                        arrayList2.add(next);
                    }
                }
                return arrayList2;
            default:
                Set a3 = a(str);
                ArrayList arrayList3 = new ArrayList();
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    Object next2 = it2.next();
                    if (a3.contains(((h30) next2).d)) {
                        arrayList3.add(next2);
                    }
                }
                return arrayList3;
        }
    }

    public final void c(String str, ArraySet arraySet) {
        int i = this.f646a;
        SharedPreferences sharedPreferences = this.b;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                if (arraySet.size() != 0) {
                    sharedPreferences.edit().putStringSet(str, arraySet).apply();
                    break;
                } else {
                    sharedPreferences.edit().remove(str).apply();
                    break;
                }
            default:
                if (arraySet.size() != 0) {
                    sharedPreferences.edit().putStringSet(str, arraySet).apply();
                    break;
                } else {
                    sharedPreferences.edit().remove(str).apply();
                    break;
                }
        }
    }
}
