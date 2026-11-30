package a;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Paint;
import android.os.Build;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.widget.ImageView;
import android.widget.TextView;
import com.omarea.Scene;
import com.omarea.krscript.model.PageNode;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.scene_mode.BypassTileService;
import com.omarea.sysmbol.PerfOptionsRender;
import com.omarea.ui.BatteryView;
import com.omarea.ui.FloatMonitorBatteryView;
import com.omarea.ui.FloatMonitorChartView;
import com.omarea.ui.TreemapView;
import com.omarea.ui.ZRamStateView;
import com.omarea.ui.power.PowerStatView;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityAppDetails;
import com.omarea.vtools.activities.ActivityFastShare;
import com.omarea.vtools.activities.ActivityFilesTreemap;
import com.omarea.vtools.activities.ActivityFpsSession;
import com.omarea.vtools.activities.ActivityMiuiCloudProfile;
import com.omarea.vtools.activities.ActivityMonitorDesigner;
import com.omarea.vtools.activities.ActivityPerfOptions;
import com.omarea.vtools.activities.ActivityPowerModeTile;
import com.omarea.vtools.activities.ActivityProcess;
import com.omarea.vtools.services.QuickPanelService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* loaded from: classes.dex */
public final class wf1 extends tx0 implements lr0 {
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wf1(int i, Object obj) {
        super(0);
        this.d = i;
        this.e = obj;
    }

    public final Paint a() {
        int i = this.d;
        Object obj = this.e;
        switch (i) {
            case 9:
                Paint paint = new Paint(1);
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeCap(Paint.Cap.ROUND);
                paint.setStrokeWidth(((BatteryView) obj).o);
                return paint;
            case 10:
                Paint paint2 = new Paint(1);
                paint2.setStyle(Paint.Style.STROKE);
                paint2.setStrokeCap(Paint.Cap.ROUND);
                paint2.setStrokeWidth(((FloatMonitorBatteryView) obj).o);
                return paint2;
            case 11:
                Paint paint3 = new Paint(1);
                paint3.setStyle(Paint.Style.STROKE);
                paint3.setStrokeCap(Paint.Cap.ROUND);
                paint3.setStrokeWidth(((FloatMonitorChartView) obj).o);
                return paint3;
            case 12:
                Paint paint4 = new Paint(1);
                paint4.setStyle(Paint.Style.STROKE);
                paint4.setStrokeCap(Paint.Cap.ROUND);
                paint4.setStrokeWidth(((ZRamStateView) obj).o);
                return paint4;
            case 13:
            default:
                Paint paint5 = new Paint(1);
                paint5.setStyle(Paint.Style.STROKE);
                paint5.setStrokeCap(Paint.Cap.ROUND);
                paint5.setStrokeWidth(((com.omarea.ui.fw.FloatMonitorChartView) obj).o);
                return paint5;
            case 14:
                Paint paint6 = new Paint(1);
                paint6.setStyle(Paint.Style.STROKE);
                paint6.setStrokeCap(Paint.Cap.ROUND);
                paint6.setStrokeWidth(((com.omarea.ui.fw.FloatMonitorBatteryView) obj).o);
                return paint6;
        }
    }

    @Override // a.lr0
    public final Object b() {
        Resources resources;
        Resources resources2;
        ur1 ur1Var = ur1.f627a;
        int i = this.d;
        Object obj = this.e;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                return xk1.t0((nu1) obj);
            case 1:
                ym1 ym1Var = fe1.d;
                if (!mz.z().b()) {
                    resources2 = super/*android.content.ContextWrapper*/.getResources();
                    return resources2;
                }
                resources = super/*android.content.ContextWrapper*/.getResources();
                xk1.z(resources, "super.getResources()");
                return new tg1(resources, mz.z());
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                return c();
            case 3:
                return c();
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                return c();
            case 5:
                switch (i) {
                    case 5:
                        return ((h81) obj).getWritableDatabase();
                    default:
                        return ((y81) obj).getWritableDatabase();
                }
            case ShellHandlerBase.EVENT_WRITE /* 6 */:
                switch (i) {
                    case 5:
                        return ((h81) obj).getWritableDatabase();
                    default:
                        return ((y81) obj).getWritableDatabase();
                }
            case 7:
                return c();
            case 8:
                return e();
            case 9:
                return a();
            case 10:
                return a();
            case 11:
                return a();
            case 12:
                return a();
            case 13:
                switch (i) {
                    case 13:
                        return ((zf0) obj).E.getPackageManager();
                    default:
                        return ((ActivityProcess) obj).getContext().getPackageManager();
                }
            case 14:
                return a();
            case 15:
                return a();
            case 16:
                Context context = ((PowerStatView) obj).getContext();
                xk1.z(context, "this.context");
                return new jv(context);
            case 17:
                return c();
            case 18:
                return e();
            case 19:
                f();
                return ur1Var;
            case 20:
                f();
                return ur1Var;
            case 21:
                f();
                return ur1Var;
            case 22:
                ActivityMiuiCloudProfile activityMiuiCloudProfile = (ActivityMiuiCloudProfile) obj;
                t81 t81Var = new t81(activityMiuiCloudProfile.getContext(), (ImageView) activityMiuiCloudProfile.e.a(ActivityMiuiCloudProfile.v[1]), 8388613);
                t81Var.a(R.menu.menu_miui_cloud);
                t81Var.d = new kf1(2, activityMiuiCloudProfile);
                return t81Var;
            case 23:
                return c();
            case 24:
                switch (i) {
                    case 13:
                        return ((zf0) obj).E.getPackageManager();
                    default:
                        return ((ActivityProcess) obj).getContext().getPackageManager();
                }
            case 25:
                f();
                return ur1Var;
            case 26:
                f();
                return ur1Var;
            case 27:
                f();
                return ur1Var;
            case 28:
                return c();
            default:
                f();
                return ur1Var;
        }
    }

    public final Boolean c() {
        int i = this.d;
        Object obj = this.e;
        switch (i) {
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                lx0 lx0Var = lx0.f363a;
                return Boolean.valueOf(lx0.a((String[]) ((kq1) obj).e) != null);
            case 3:
                ((BypassTileService) obj).c.getClass();
                return Boolean.valueOf(rs.b());
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                return Boolean.valueOf((sq.Z1(new String[]{"cliffs", "kalama", "cape", "waipio"}, mz.w()) || ((ze0) obj).e()) ? false : true);
            case 7:
                return Boolean.valueOf(sq.Z1(new String[]{"m2391", "m2392", "m2481", "m2468"}, (String) ((pd1) obj).e.a()));
            case 17:
                ActivityAppDetails activityAppDetails = (ActivityAppDetails) obj;
                xk1.A(activityAppDetails, "context");
                Object systemService = activityAppDetails.getSystemService("accessibility");
                xk1.y(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
                Iterator<AccessibilityServiceInfo> it = ((AccessibilityManager) systemService).getEnabledAccessibilityServiceList(-1).iterator();
                while (true) {
                    if (it.hasNext()) {
                        String id = it.next().getId();
                        xk1.z(id, "serviceInfo.id");
                        if (am1.e2(id, "AccessibilitySceneMode", false)) {
                        }
                    } else {
                        r1 = false;
                    }
                }
                return Boolean.valueOf(r1);
            case 23:
                fq fqVar = Scene.e;
                if (!nv1.E().getBoolean("dynamic_control", false) || (!nv1.E().getBoolean("daemon_auto", false) && !((Boolean) ((ActivityPowerModeTile) obj).c.a()).booleanValue())) {
                    r1 = false;
                }
                return Boolean.valueOf(r1);
            default:
                return Boolean.valueOf(((View) obj).performHapticFeedback(4));
        }
    }

    public final ArrayList e() {
        int i = this.d;
        Object obj = this.e;
        switch (i) {
            case 8:
                Context context = ((PerfOptionsRender) obj).getContext();
                xk1.z(context, "context");
                return new sp(context, false).f();
            default:
                return new sp(((ActivityFastShare) obj).getContext(), false).f();
        }
    }

    public final void f() {
        Object obj;
        Object obj2;
        Object obj3;
        int i = this.d;
        Object obj4 = this.e;
        switch (i) {
            case 19:
                ex0[] ex0VarArr = ActivityFilesTreemap.h;
                TreemapView p = ((ActivityFilesTreemap) obj4).p();
                br1 a2 = p.a();
                if (a2 != null) {
                    Iterator it = p.f.iterator();
                    while (it.hasNext()) {
                        ((br1) it.next()).c = null;
                    }
                    a2.c = null;
                    p.E.clear();
                    p.F.clear();
                    p.G.clear();
                    p.invalidate();
                    p.b(a2);
                    break;
                }
                break;
            case 20:
                ActivityFpsSession activityFpsSession = (ActivityFpsSession) obj4;
                ex0[] ex0VarArr2 = ActivityFpsSession.R0;
                activityFpsSession.getClass();
                ((TextView) activityFpsSession.d0.a(ActivityFpsSession.R0[64])).setText(activityFpsSession.v().getDisplayMode() == y00.d ? "CPU IPC" : "CPU Instructions(M)");
                break;
            case 21:
                ((xb) obj4).b(true);
                break;
            case 22:
            case 23:
            case 24:
            default:
                ((QuickPanelService) obj4).stopSelf();
                break;
            case 25:
                u90 u90Var = (u90) obj4;
                u90Var.b.startActivity(new Intent(u90Var.b, (Class<?>) ActivityMonitorDesigner.class));
                break;
            case 26:
                fc0 fc0Var = ActivityPerfOptions.f;
                pn pnVar = (pn) obj4;
                Activity activity = (Activity) pnVar.f467a;
                ld1 ld1Var = new ld1(activity);
                int i2 = 4;
                xw0[] xw0VarArr = new xw0[4];
                jd1 jd1Var = new jd1(ld1Var, 10);
                xw0 xw0Var = new xw0();
                jd1Var.i(xw0Var);
                if (ld1Var.b <= 120) {
                    xw0Var = null;
                }
                xw0VarArr[0] = xw0Var;
                int i3 = 11;
                jd1 jd1Var2 = new jd1(ld1Var, i3);
                xw0 xw0Var2 = new xw0();
                jd1Var2.i(xw0Var2);
                List list = ld1Var.c;
                Iterator it2 = list.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        obj = it2.next();
                        if (xk1.m1(((md1) obj).d) == 120) {
                        }
                    } else {
                        obj = null;
                    }
                }
                if (obj == null) {
                    xw0Var2 = null;
                }
                xw0VarArr[1] = xw0Var2;
                jd1 jd1Var3 = new jd1(ld1Var, 12);
                xw0 xw0Var3 = new xw0();
                jd1Var3.i(xw0Var3);
                Iterator it3 = list.iterator();
                while (true) {
                    if (it3.hasNext()) {
                        obj2 = it3.next();
                        if (xk1.m1(((md1) obj2).d) == 90) {
                        }
                    } else {
                        obj2 = null;
                    }
                }
                if (obj2 == null) {
                    xw0Var3 = null;
                }
                int i4 = 2;
                xw0VarArr[2] = xw0Var3;
                jd1 jd1Var4 = new jd1(ld1Var, 13);
                xw0 xw0Var4 = new xw0();
                jd1Var4.i(xw0Var4);
                Iterator it4 = list.iterator();
                while (true) {
                    if (it4.hasNext()) {
                        obj3 = it4.next();
                        if (xk1.m1(((md1) obj3).d) == 60) {
                        }
                    } else {
                        obj3 = null;
                    }
                }
                if (obj3 == null) {
                    xw0Var4 = null;
                }
                xw0VarArr[3] = xw0Var4;
                ArrayList arrayList = new ArrayList();
                for (int i5 = 0; i5 < 4; i5++) {
                    xw0 xw0Var5 = xw0VarArr[i5];
                    if (xw0Var5 != null) {
                        arrayList.add(xw0Var5);
                    }
                }
                String str = Build.MANUFACTURER;
                xk1.z(str, "MANUFACTURER");
                Locale locale = Locale.ENGLISH;
                xk1.g(dl1.l(locale, "ENGLISH", str, locale, "this as java.lang.String).toLowerCase(locale)"), "xiaomi");
                ww0 ww0Var = new ww0(new id1(ld1Var, arrayList, i4), new id1(ld1Var, arrayList, i2), new id1(ld1Var, arrayList, 6), new id1(ld1Var, arrayList, 9), new id1(ld1Var, arrayList, i3), new jd1(ld1Var, i2), new jd1(ld1Var, 7), new kd1(ld1Var, mz.I() && Build.VERSION.SDK_INT > 34, i4));
                String str2 = (String) pnVar.b;
                String string = ((Activity) pnVar.f467a).getString(R.string.schedule_feature_fps);
                xk1.z(string, "context.getString(R.string.schedule_feature_fps)");
                fc0Var.getClass();
                fc0.s(activity, ww0Var, str2, string);
                break;
            case 27:
                PageNode pageNode = new PageNode("");
                pageNode.setTitle("MIUI/HyperOS");
                pageNode.setPageConfigPath("file:///android_asset/kr-script/miui/miui-thermal.xml");
                new sn(((pp0) obj4).L()).C(pageNode, null);
                break;
        }
    }
}
