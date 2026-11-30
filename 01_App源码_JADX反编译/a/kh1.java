package a;

import android.content.ContentResolver;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.provider.Settings;
import android.util.ArraySet;
import android.util.Log;
import android.view.View;
import android.view.WindowManager;
import com.omarea.Scene;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.model.SceneConfigInfo;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* loaded from: classes.dex */
public final class kh1 {
    public static kh1 p;

    /* renamed from: a, reason: collision with root package name */
    public final Context f314a;
    public final fv b;
    public String c = "com.android.systemui";
    public final ContentResolver d;
    public final ArrayList e;
    public final ql f;
    public int g;
    public int h;
    public SceneConfigInfo i;
    public String j;
    public boolean k;
    public int l;
    public static final ga1 m = new ga1(17, 0);
    public static String n = "";
    public static final sd1 o = new sd1("^[A-Za-z0-9._]+$");
    public static final sd1 q = new sd1(" +");

    public kh1(Context context, fv fvVar) {
        this.f314a = context;
        this.b = fvVar;
        ContentResolver contentResolver = context.getContentResolver();
        xk1.z(contentResolver, "context.contentResolver");
        this.d = contentResolver;
        this.e = new ArrayList();
        this.f = new ql(24, 0);
        this.g = -1;
        this.h = -1;
        this.j = "none";
        this.l = -1;
    }

    public final void a(int i) {
        ContentResolver contentResolver = this.d;
        try {
            if (Settings.System.putInt(contentResolver, "screen_brightness_mode", 0)) {
                contentResolver.notifyChange(Settings.System.getUriFor("screen_brightness_mode"), null);
                if (i <= -1 || !Settings.System.putInt(contentResolver, "screen_brightness", i)) {
                    return;
                }
                contentResolver.notifyChange(Settings.System.getUriFor("screen_brightness"), null);
            }
        } catch (Exception unused) {
        }
    }

    public final void b() {
        ContentResolver contentResolver = this.d;
        if (this.g == -1) {
            try {
                this.g = Settings.System.getInt(contentResolver, "screen_brightness_mode");
                this.h = Settings.System.getInt(contentResolver, "screen_brightness");
            } catch (Settings.SettingNotFoundException e) {
                e.printStackTrace();
            }
        }
    }

    public final void c() {
        String string;
        if (xk1.g(this.j, "none")) {
            int i = Build.VERSION.SDK_INT;
            ContentResolver contentResolver = this.d;
            if (i >= 30) {
                string = xk1.g(Settings.Secure.getString(contentResolver, "location_mode"), "3") ? "gps" : "";
            } else {
                string = Settings.Secure.getString(contentResolver, "location_providers_allowed");
                xk1.z(string, "{\n                Settin…RS_ALLOWED)\n            }");
            }
            this.j = string;
        }
    }

    public final boolean d() {
        int i = Build.VERSION.SDK_INT;
        ContentResolver contentResolver = this.d;
        if (i >= 30) {
            return xk1.g(Settings.Secure.getString(contentResolver, "location_mode"), "3");
        }
        String string = Settings.Secure.getString(contentResolver, "location_providers_allowed");
        xk1.z(string, "getString(contentResolve…CATION_PROVIDERS_ALLOWED)");
        return am1.d2(string, "gps");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(boolean z, int i, kz kzVar) {
        dh1 dh1Var;
        int i2;
        kh1 kh1Var;
        kh1 kh1Var2;
        List list;
        ArrayList arrayList;
        Iterator it;
        String str;
        if (kzVar instanceof dh1) {
            dh1Var = (dh1) kzVar;
            int i3 = dh1Var.j;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                dh1Var.j = i3 - Integer.MIN_VALUE;
                Object obj = dh1Var.h;
                Object obj2 = m00.c;
                i2 = dh1Var.j;
                if (i2 != 0) {
                    xk1.B1(obj);
                    if (z || (kh1Var = p) == null) {
                        kh1Var2 = this;
                        list = null;
                        if (list == null) {
                            list = ud0.c;
                        }
                        ArrayList arrayList2 = (ArrayList) q30.r1(new gh1(2, null));
                        fq fqVar = Scene.e;
                        boolean t = nv1.t("freeze_suspend", Build.VERSION.SDK_INT >= 28);
                        arrayList = new ArrayList();
                        it = new fv(kh1Var2.f314a, 2).e().iterator();
                        while (it.hasNext()) {
                            String str2 = (String) it.next();
                            if (!list.contains(str2) && !arrayList2.contains(str2)) {
                                arrayList.add(str2);
                            }
                        }
                        if (arrayList.contains("com.android.vending")) {
                            arrayList.add("com.google.android.gsf");
                            arrayList.add("com.google.android.gsf.login");
                            arrayList.add("com.google.android.gms");
                            arrayList.add("com.google.android.play.games");
                            arrayList.add("com.google.android.syncadapters.contacts");
                        }
                        if (n.length() > 0) {
                            q30.r1(new eh1(2, null));
                        }
                        if (!arrayList.isEmpty()) {
                            if (t) {
                                str = "suspend";
                            } else {
                                f30 f30Var = f30.f142a;
                                str = xk1.g(f30.u(), "adb") ? "disable-user" : "disable";
                            }
                            StringBuilder sb = new StringBuilder();
                            Iterator it2 = arrayList.iterator();
                            while (it2.hasNext()) {
                                String str3 = (String) it2.next();
                                if (t) {
                                    sb.append(dl1.j("pm ", str, " ", str3, " 2>/dev/null\n"));
                                    sb.append("am force-stop " + str3 + " 2>/dev/null\n");
                                    dl1.u("am kill current ", str3, " 2>/dev/null\n", sb);
                                } else {
                                    sb.append(dl1.j("pm ", str, " ", str3, " 2>/dev/null\n"));
                                }
                            }
                            q30.r1(new fh1(sb, i > 0 ? i : 1, null));
                        }
                        return ur1.f627a;
                    }
                    dh1Var.f = this;
                    dh1Var.g = i;
                    dh1Var.j = 1;
                    obj = kh1Var.f(dh1Var);
                    if (obj == obj2) {
                        return obj2;
                    }
                    kh1Var2 = this;
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i = dh1Var.g;
                    kh1Var2 = dh1Var.f;
                    xk1.B1(obj);
                }
                list = (List) obj;
                if (list == null) {
                }
                ArrayList arrayList22 = (ArrayList) q30.r1(new gh1(2, null));
                fq fqVar2 = Scene.e;
                boolean t2 = nv1.t("freeze_suspend", Build.VERSION.SDK_INT >= 28);
                arrayList = new ArrayList();
                it = new fv(kh1Var2.f314a, 2).e().iterator();
                while (it.hasNext()) {
                }
                if (arrayList.contains("com.android.vending")) {
                }
                if (n.length() > 0) {
                }
                if (!arrayList.isEmpty()) {
                }
                return ur1.f627a;
            }
        }
        dh1Var = new dh1(this, kzVar);
        Object obj3 = dh1Var.h;
        Object obj22 = m00.c;
        i2 = dh1Var.j;
        if (i2 != 0) {
        }
        list = (List) obj3;
        if (list == null) {
        }
        ArrayList arrayList222 = (ArrayList) q30.r1(new gh1(2, null));
        fq fqVar22 = Scene.e;
        boolean t22 = nv1.t("freeze_suspend", Build.VERSION.SDK_INT >= 28);
        arrayList = new ArrayList();
        it = new fv(kh1Var2.f314a, 2).e().iterator();
        while (it.hasNext()) {
        }
        if (arrayList.contains("com.android.vending")) {
        }
        if (n.length() > 0) {
        }
        if (!arrayList.isEmpty()) {
        }
        return ur1.f627a;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Serializable f(kz kzVar) {
        hh1 hh1Var;
        int i;
        ArrayList arrayList;
        ArrayList arrayList2;
        kh1 kh1Var;
        if (kzVar instanceof hh1) {
            hh1Var = (hh1) kzVar;
            int i2 = hh1Var.k;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                hh1Var.k = i2 - Integer.MIN_VALUE;
                Object obj = hh1Var.i;
                m00 m00Var = m00.c;
                i = hh1Var.k;
                if (i != 0) {
                    xk1.B1(obj);
                    arrayList = new ArrayList();
                    ArrayList arrayList3 = this.e;
                    ArrayList arrayList4 = new ArrayList(sq.Y1(arrayList3, 10));
                    Iterator it = arrayList3.iterator();
                    while (it.hasNext()) {
                        arrayList4.add(((ah1) it.next()).b);
                    }
                    arrayList.addAll(arrayList4);
                    ArrayList e = new fv(this.f314a, 2).e();
                    ga1 ga1Var = m;
                    hh1Var.f = this;
                    hh1Var.g = arrayList;
                    hh1Var.h = e;
                    hh1Var.k = 1;
                    Serializable a2 = ga1.a(ga1Var, hh1Var);
                    if (a2 == m00Var) {
                        return m00Var;
                    }
                    arrayList2 = e;
                    obj = a2;
                    kh1Var = this;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    arrayList2 = hh1Var.h;
                    arrayList = hh1Var.g;
                    kh1Var = hh1Var.f;
                    xk1.B1(obj);
                }
                for (String str : (Iterable) obj) {
                    if (arrayList2.contains(str) && !arrayList.contains(str)) {
                        arrayList.add(str);
                        kh1Var.n(str);
                    }
                }
                return arrayList;
            }
        }
        hh1Var = new hh1(this, kzVar);
        Object obj2 = hh1Var.i;
        m00 m00Var2 = m00.c;
        i = hh1Var.k;
        if (i != 0) {
        }
        while (r7.hasNext()) {
        }
        return arrayList;
    }

    public final void g(String str, boolean z) {
        xk1.A(str, "packageName");
        if (!xk1.g(this.c, str) || z) {
            synchronized (this) {
                try {
                    try {
                        this.c = str;
                        SceneConfigInfo sceneConfigInfo = this.i;
                        if (sceneConfigInfo != null && !xk1.g(sceneConfigInfo.packageName, str)) {
                            SceneConfigInfo sceneConfigInfo2 = this.i;
                            xk1.x(sceneConfigInfo2);
                            h(sceneConfigInfo2);
                        }
                        SceneConfigInfo d = this.b.d(str);
                        this.i = d;
                        if (d == null) {
                            k();
                            l();
                            j();
                        } else {
                            if (d.aloneLight) {
                                b();
                                SceneConfigInfo sceneConfigInfo3 = this.i;
                                xk1.x(sceneConfigInfo3);
                                a(sceneConfigInfo3.aloneLightValue);
                            } else {
                                l();
                            }
                            SceneConfigInfo sceneConfigInfo4 = this.i;
                            xk1.x(sceneConfigInfo4);
                            final int i = 0;
                            if (sceneConfigInfo4.showMonitor) {
                                if (!xk1.g(li0.z.g(), Boolean.TRUE)) {
                                    fq fqVar = Scene.e;
                                    nv1.M(new Runnable(this) { // from class: a.yg1
                                        public final /* synthetic */ kh1 d;

                                        {
                                            this.d = this;
                                        }

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            int i2 = i;
                                            kh1 kh1Var = this.d;
                                            switch (i2) {
                                                case ShellHandlerBase.EVENT_START /* 0 */:
                                                    xk1.A(kh1Var, "this$0");
                                                    kh1Var.k = new li0(kh1Var.f314a).b();
                                                    break;
                                                default:
                                                    xk1.A(kh1Var, "this$0");
                                                    new li0(kh1Var.f314a);
                                                    li0.a(true);
                                                    break;
                                            }
                                        }
                                    });
                                }
                            } else if (this.k) {
                                fq fqVar2 = Scene.e;
                                final int i2 = 1;
                                nv1.M(new Runnable(this) { // from class: a.yg1
                                    public final /* synthetic */ kh1 d;

                                    {
                                        this.d = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        int i22 = i2;
                                        kh1 kh1Var = this.d;
                                        switch (i22) {
                                            case ShellHandlerBase.EVENT_START /* 0 */:
                                                xk1.A(kh1Var, "this$0");
                                                kh1Var.k = new li0(kh1Var.f314a).b();
                                                break;
                                            default:
                                                xk1.A(kh1Var, "this$0");
                                                new li0(kh1Var.f314a);
                                                li0.a(true);
                                                break;
                                        }
                                    }
                                });
                                this.k = false;
                            }
                            SceneConfigInfo sceneConfigInfo5 = this.i;
                            xk1.x(sceneConfigInfo5);
                            if (sceneConfigInfo5.gpsOn) {
                                c();
                                if (!d()) {
                                    if (Build.VERSION.SDK_INT > 28) {
                                        f30 f30Var = f30.f142a;
                                        f30.l(2000L, "settings put secure location_mode 3");
                                    } else {
                                        f30 f30Var2 = f30.f142a;
                                        f30.l(2000L, "settings put secure location_providers_allowed +gps");
                                    }
                                }
                            } else {
                                k();
                            }
                            SceneConfigInfo sceneConfigInfo6 = this.i;
                            xk1.x(sceneConfigInfo6);
                            if (sceneConfigInfo6.disNotice) {
                                try {
                                    int i3 = Settings.Global.getInt(this.d, "heads_up_notifications_enabled");
                                    if (this.l < 0) {
                                        try {
                                            this.l = Settings.Global.getInt(this.d, "heads_up_notifications_enabled");
                                        } catch (Exception unused) {
                                        }
                                    }
                                    if (i3 != 0) {
                                        Settings.Global.putInt(this.d, "heads_up_notifications_enabled", 0);
                                        this.d.notifyChange(Settings.System.getUriFor("heads_up_notifications_enabled"), null);
                                    }
                                } catch (Exception unused2) {
                                }
                            } else {
                                j();
                            }
                            SceneConfigInfo sceneConfigInfo7 = this.i;
                            xk1.x(sceneConfigInfo7);
                            if (sceneConfigInfo7.freeze) {
                                n(str);
                            }
                            Context context = this.f314a;
                            xk1.A(context, "context");
                            SharedPreferences sharedPreferences = context.getSharedPreferences("scene_actions_enter", 0);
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
                            Set<String> stringSet = sharedPreferences.getStringSet(str, null);
                            if (stringSet == null) {
                                stringSet = new ArraySet<>();
                            }
                            q30.K0(q30.b(za0.b), null, new ih1(stringSet, str, null), 3);
                        }
                        o();
                    } catch (Exception e) {
                        Log.e(">>>>", e.getMessage());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final void h(SceneConfigInfo sceneConfigInfo) {
        if (sceneConfigInfo.freeze) {
            String str = sceneConfigInfo.packageName;
            xk1.z(str, "sceneConfigInfo.packageName");
            m(str);
        }
        if (sceneConfigInfo.aloneLight) {
            try {
                int i = Settings.System.getInt(this.d, "screen_brightness");
                if (i != sceneConfigInfo.aloneLightValue) {
                    sceneConfigInfo.aloneLightValue = i;
                    this.b.p(sceneConfigInfo);
                }
            } catch (Exception unused) {
            }
        }
        Context context = this.f314a;
        xk1.A(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences("scene_actions_exit", 0);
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
        String str2 = sceneConfigInfo.packageName;
        xk1.z(str2, "sceneConfigInfo.packageName");
        Set<String> stringSet = sharedPreferences.getStringSet(str2, null);
        if (stringSet == null) {
            stringSet = new ArraySet<>();
        }
        if (!stringSet.isEmpty()) {
            q30.K0(q30.b(za0.b), null, new jh1(sceneConfigInfo, stringSet, null), 3);
        }
    }

    public final ah1 i(String str) {
        xk1.A(str, "packageName");
        ArrayList arrayList = this.e;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ah1 ah1Var = (ah1) it.next();
            if (xk1.g(ah1Var.b, str)) {
                arrayList.remove(ah1Var);
                return ah1Var;
            }
        }
        return null;
    }

    public final void j() {
        ContentResolver contentResolver = this.d;
        try {
            int i = this.l;
            if (i > -1) {
                Settings.Global.putInt(contentResolver, "heads_up_notifications_enabled", i);
                contentResolver.notifyChange(Settings.System.getUriFor("heads_up_notifications_enabled"), null);
                this.l = -1;
            }
        } catch (Exception unused) {
        }
    }

    public final void k() {
        if (xk1.g(this.j, "none")) {
            return;
        }
        if (!am1.d2(this.j, "gps")) {
            if (am1.d2(this.j, "network")) {
                if (Build.VERSION.SDK_INT > 28) {
                    f30 f30Var = f30.f142a;
                    f30.l(2000L, "settings put secure location_mode 0");
                } else {
                    f30 f30Var2 = f30.f142a;
                    f30.l(2000L, "settings put secure location_providers_allowed -gps");
                }
            } else if (Build.VERSION.SDK_INT > 28) {
                f30 f30Var3 = f30.f142a;
                f30.l(2000L, "settings put secure location_mode 0");
            } else {
                f30 f30Var4 = f30.f142a;
                f30.l(2000L, "settings put secure location_providers_allowed -gps,-network");
            }
        }
        this.j = "none";
    }

    public final void l() {
        try {
            int i = this.g;
            ContentResolver contentResolver = this.d;
            if (i > -1) {
                Settings.System.putInt(contentResolver, "screen_brightness_mode", i);
                contentResolver.notifyChange(Settings.System.getUriFor("screen_brightness_mode"), null);
            }
            this.g = -1;
            int i2 = this.h;
            if (i2 > -1 && i == 0) {
                Settings.System.putInt(contentResolver, "screen_brightness", i2);
                contentResolver.notifyChange(Settings.System.getUriFor("screen_brightness"), null);
            }
            this.h = -1;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void m(String str) {
        xk1.A(str, "packageName");
        ah1 i = i(str);
        if (i == null) {
            i = new ah1();
        }
        i.f23a = System.currentTimeMillis();
        i.b = str;
        this.e.add(i);
    }

    public final void n(String str) {
        xk1.A(str, "packageName");
        i(str);
        ah1 ah1Var = new ah1();
        System.currentTimeMillis();
        ah1Var.f23a = -1L;
        ah1Var.b = str;
        this.e.add(ah1Var);
    }

    public final void o() {
        SceneConfigInfo sceneConfigInfo = this.i;
        if (sceneConfigInfo != null) {
            ql qlVar = this.f;
            qlVar.getClass();
            int i = sceneConfigInfo.screenOrientation;
            WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) qlVar.e;
            if (i != layoutParams.screenOrientation || ((View) qlVar.d) == null) {
                layoutParams.screenOrientation = i;
                fq fqVar = Scene.e;
                nv1.M(new le1(i, 7, qlVar));
            }
        }
    }
}
