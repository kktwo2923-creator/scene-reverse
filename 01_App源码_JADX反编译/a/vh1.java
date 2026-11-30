package a;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ShortcutInfo;
import android.content.pm.ShortcutManager;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import com.omarea.Scene;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityApplications;
import com.omarea.vtools.activities.ActivityChargeStat;
import com.omarea.vtools.activities.ActivityCpuControl;
import com.omarea.vtools.activities.ActivityFiles;
import com.omarea.vtools.activities.ActivityFpsSessions;
import com.omarea.vtools.activities.ActivityFreezeApps;
import com.omarea.vtools.activities.ActivityPowerStat;
import com.omarea.vtools.activities.ActivityProcess;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public final class vh1 {

    /* renamed from: a, reason: collision with root package name */
    public final Context f647a;
    public final String b;
    public final String c;
    public final Set d;
    public final Set e;
    public final ArrayList f;

    public vh1(Context context) {
        xk1.A(context, "context");
        this.f647a = context;
        this.b = "shortcuts";
        String concat = ActivityFreezeApps.class.getName().concat("2");
        this.c = concat;
        this.d = xk1.t1(null, null, null, null);
        Set entrySet = sq.e2(new y61(ActivityProcess.class.getName(), Integer.valueOf(R.drawable.ic_processes)), new y61(ActivityFiles.class.getName(), Integer.valueOf(R.drawable.icon_folder)), new y61(concat, Integer.valueOf(R.drawable.ic_freezer)), new y61(ActivityApplications.class.getName(), Integer.valueOf(R.drawable.ic_menu_modules)), new y61(ActivityPowerStat.class.getName(), Integer.valueOf(R.drawable.ic_bat_stats)), new y61(ActivityChargeStat.class.getName(), Integer.valueOf(R.drawable.ic_menu_charge)), new y61(ActivityCpuControl.class.getName(), Integer.valueOf(R.drawable.ic_menu_cpu)), new y61(ActivityFpsSessions.class.getName(), Integer.valueOf(R.drawable.fw_float_fps))).entrySet();
        xk1.z(entrySet, "hashMapOf<String, Int>(\n…w_float_fps\n    ).entries");
        this.e = entrySet;
        this.f = xk1.h(c(ActivityProcess.class.getName(), R.string.menu_processes), c(ActivityFiles.class.getName(), R.string.menu_files), c(concat, R.string.menu_freeze), c(ActivityApplications.class.getName(), R.string.menu_applictions), c(ActivityPowerStat.class.getName(), R.string.menu_power_utilization), c(ActivityChargeStat.class.getName(), R.string.menu_charge), c(ActivityCpuControl.class.getName(), R.string.menu_core_control), c(ActivityFpsSessions.class.getName(), R.string.menu_fps_chart));
    }

    public final ArrayList a() {
        mj1 mj1Var;
        Object obj;
        fq fqVar = Scene.e;
        String F = nv1.F(this.b, null);
        Iterable<String> w2 = F != null ? am1.w2(F, new String[]{","}, 0, 6) : this.d;
        ArrayList arrayList = new ArrayList(sq.Y1(w2, 10));
        for (String str : w2) {
            if (str == null || str.length() == 0) {
                mj1Var = null;
            } else {
                Iterator it = this.f.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it.next();
                    if (xk1.g(((mj1) obj).c, str)) {
                        break;
                    }
                }
                mj1Var = (mj1) obj;
            }
            arrayList.add(mj1Var);
        }
        return new ArrayList(ww.P2(arrayList));
    }

    public final int b(String str) {
        Object obj;
        Iterator it = this.e.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (xk1.g(((Map.Entry) obj).getKey(), str)) {
                break;
            }
        }
        Map.Entry entry = (Map.Entry) obj;
        Integer num = entry != null ? (Integer) entry.getValue() : null;
        return num == null ? R.drawable.icon_add : num.intValue();
    }

    public final mj1 c(String str, int i) {
        String string = this.f647a.getString(i);
        xk1.z(string, "context.getString(id)");
        mj1 mj1Var = new mj1(string, str);
        mj1Var.b = str;
        return mj1Var;
    }

    public final void d(int i, mj1 mj1Var) {
        String str;
        ArrayList a2 = a();
        while (a2.size() < 4) {
            a2.add(null);
        }
        a2.set(i, mj1Var);
        fq fqVar = Scene.e;
        ArrayList arrayList = new ArrayList(sq.Y1(a2, 10));
        Iterator it = a2.iterator();
        while (it.hasNext()) {
            mj1 mj1Var2 = (mj1) it.next();
            if (mj1Var2 == null || (str = mj1Var2.c) == null) {
                str = "";
            }
            arrayList.add(str);
        }
        nv1.P(this.b, ww.B2(arrayList, ",", null, null, null, 62));
        Context context = this.f647a;
        ShortcutManager shortcutManager = (ShortcutManager) context.getSystemService(ShortcutManager.class);
        ArrayList arrayList2 = new ArrayList();
        int color = context.getColor(R.color.colorAccent);
        Iterator it2 = a2.iterator();
        while (it2.hasNext()) {
            mj1 mj1Var3 = (mj1) it2.next();
            if (mj1Var3 != null) {
                Drawable drawable = context.getDrawable(b(mj1Var3.c));
                if (drawable == null) {
                    throw new IllegalStateException("Required value was null.".toString());
                }
                Drawable mutate = drawable.mutate();
                xk1.z(mutate, "checkNotNull(context.getDrawable(icon)).mutate()");
                mutate.setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN));
                int intrinsicWidth = mutate.getIntrinsicWidth();
                if (intrinsicWidth < 1) {
                    intrinsicWidth = 1;
                }
                int intrinsicHeight = mutate.getIntrinsicHeight();
                int i2 = intrinsicHeight >= 1 ? intrinsicHeight : 1;
                Bitmap createBitmap = Bitmap.createBitmap(intrinsicWidth, i2, Bitmap.Config.ARGB_8888);
                xk1.z(createBitmap, "createBitmap(width, heig… Bitmap.Config.ARGB_8888)");
                Canvas canvas = new Canvas(createBitmap);
                mutate.setBounds(0, 0, intrinsicWidth, i2);
                mutate.draw(canvas);
                Icon createWithBitmap = Icon.createWithBitmap(createBitmap);
                xk1.z(createWithBitmap, "createWithBitmap(bitmap)");
                ShortcutInfo.Builder icon = new ShortcutInfo.Builder(context, String.valueOf(mj1Var3.f378a)).setShortLabel(String.valueOf(mj1Var3.f378a)).setLongLabel(String.valueOf(mj1Var3.f378a)).setDisabledMessage("Disabled").setIcon(createWithBitmap);
                Intent intent = new Intent("android.intent.action.VIEW");
                String packageName = context.getPackageName();
                String str2 = mj1Var3.c;
                xk1.x(str2);
                intent.setComponent(new ComponentName(packageName, str2));
                arrayList2.add(icon.setIntent(intent).build());
            }
        }
        if (shortcutManager == null) {
            throw new IllegalStateException("Required value was null.".toString());
        }
        shortcutManager.setDynamicShortcuts(arrayList2);
    }
}
