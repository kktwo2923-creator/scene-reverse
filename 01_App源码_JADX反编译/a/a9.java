package a;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.omarea.Scene;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.model.AppInfo;
import com.omarea.model.FpsWatchSession;
import com.omarea.model.SceneConfigInfo;
import com.omarea.ui.SwitchOptionItemView;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityFpsSession;
import com.omarea.vtools.activities.ActivityFpsSessions;
import com.omarea.vtools.activities.ActivitySwap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Timer;

/* loaded from: classes.dex */
public final /* synthetic */ class a9 implements View.OnClickListener {
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ a9(mx1 mx1Var, Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.c = i;
        this.h = mx1Var;
        this.e = obj;
        this.f = obj2;
        this.g = obj3;
        this.d = obj4;
    }

    public /* synthetic */ a9(u80 u80Var, ActivityFpsSession activityFpsSession, FpsWatchSession fpsWatchSession, ef1 ef1Var, sd1 sd1Var) {
        this.c = 2;
        this.e = u80Var;
        this.d = activityFpsSession;
        this.f = fpsWatchSession;
        this.g = ef1Var;
        this.h = sd1Var;
    }

    public /* synthetic */ a9(EditText editText, sd1 sd1Var, u80 u80Var, ActivityFpsSession activityFpsSession, String str) {
        this.c = 1;
        this.f = editText;
        this.g = sd1Var;
        this.h = u80Var;
        this.d = activityFpsSession;
        this.e = str;
    }

    public /* synthetic */ a9(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i) {
        this.c = i;
        this.e = obj;
        this.f = obj2;
        this.g = obj3;
        this.d = obj4;
        this.h = obj5;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String str;
        Long l;
        NetworkCapabilities networkCapabilities;
        int i = 6;
        int i2 = 3;
        int i3 = 0;
        switch (this.c) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                String str2 = (String) this.e;
                String str3 = (String) this.f;
                ArrayList<mj1> arrayList = (ArrayList) this.g;
                ActivityFpsSession activityFpsSession = (ActivityFpsSession) this.d;
                Runnable runnable = (Runnable) this.h;
                ex0[] ex0VarArr = ActivityFpsSession.R0;
                xk1.A(str2, "$chartOptionalKey");
                xk1.A(str3, "$chartOptionalNormal");
                xk1.A(arrayList, "$optional");
                xk1.A(activityFpsSession, "this$0");
                xk1.A(runnable, "$optionalApply");
                ed1 ed1Var = new ed1();
                fq fqVar = Scene.e;
                String F = nv1.F(str2, str3);
                xk1.x(F);
                ed1Var.c = am1.w2(F, new String[]{","}, 0, 6);
                for (mj1 mj1Var : arrayList) {
                    mj1Var.d = ww.v2((Iterable) ed1Var.c, mj1Var.c);
                }
                new a90(activityFpsSession.getThemeMode().f553a, arrayList, true, new l71(ed1Var, arrayList, str2, runnable, 1), 7).W(activityFpsSession.getSupportFragmentManager(), "fps-chart");
                return;
            case 1:
                EditText editText = (EditText) this.f;
                sd1 sd1Var = (sd1) this.g;
                u80 u80Var = (u80) this.h;
                ActivityFpsSession activityFpsSession2 = (ActivityFpsSession) this.d;
                String str4 = (String) this.e;
                ex0[] ex0VarArr2 = ActivityFpsSession.R0;
                xk1.A(sd1Var, "$reg");
                xk1.A(u80Var, "$dialog");
                xk1.A(activityFpsSession2, "this$0");
                Editable text = editText.getText();
                if (text == null || (str = text.toString()) == null) {
                    str = "";
                }
                i11 a2 = sd1Var.a(0, str);
                String a3 = a2 != null ? a2.a() : null;
                if (a3 != null) {
                    q30.K0(q30.b(za0.b), null, new q9(str4, a3, activityFpsSession2, null), 3);
                    u80Var.a();
                    return;
                } else {
                    fq fqVar2 = Scene.e;
                    String string = activityFpsSession2.getString(R.string.fps_pk_invalid_uri);
                    xk1.z(string, "getString(R.string.fps_pk_invalid_uri)");
                    nv1.Y(string, 0);
                    return;
                }
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                u80 u80Var2 = (u80) this.e;
                ActivityFpsSession activityFpsSession3 = (ActivityFpsSession) this.d;
                FpsWatchSession fpsWatchSession = (FpsWatchSession) this.f;
                wr0 wr0Var = (wr0) this.g;
                sd1 sd1Var2 = (sd1) this.h;
                ex0[] ex0VarArr3 = ActivityFpsSession.R0;
                xk1.A(u80Var2, "$dialog");
                xk1.A(activityFpsSession3, "this$0");
                xk1.A(fpsWatchSession, "$item");
                xk1.A(wr0Var, "$toPK");
                xk1.A(sd1Var2, "$reg");
                u80Var2.a();
                af1 af1Var = new af1(activityFpsSession3, wr0Var, sd1Var2, 4);
                String str5 = fpsWatchSession.packageName;
                xk1.z(str5, "item.packageName");
                Long l2 = fpsWatchSession.sessionId;
                xk1.z(l2, "item.sessionId");
                long longValue = l2.longValue();
                View inflate = LayoutInflater.from(activityFpsSession3).inflate(R.layout.dialog_fps_session_choose, (ViewGroup) null);
                ArrayList T = new h81(activityFpsSession3).T();
                ArrayList arrayList2 = new ArrayList();
                Iterator it = T.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    FpsWatchSession fpsWatchSession2 = (FpsWatchSession) next;
                    if (xk1.g(fpsWatchSession2.packageName, str5) && ((l = fpsWatchSession2.sessionId) == null || l.longValue() != longValue)) {
                        arrayList2.add(next);
                    }
                }
                ArrayList arrayList3 = new ArrayList(arrayList2);
                pp ppVar = new pp(activityFpsSession3, i3, i, i3);
                q01 q01Var = new q01(activityFpsSession3, false, 6);
                Object obj = gz.f201a;
                Drawable b = ez.b(activityFpsSession3, R.drawable.process_android);
                LinearLayoutManager linearLayoutManager = new LinearLayoutManager(1);
                int i4 = w80.f674a;
                xk1.z(inflate, "view");
                q30.K0(q30.b(za0.b), null, new g80(arrayList3, ppVar, q01Var, b, inflate, linearLayoutManager, nv1.m(activityFpsSession3, inflate, true), af1Var, null), 3);
                return;
            case 3:
                SwitchOptionItemView switchOptionItemView = (SwitchOptionItemView) this.e;
                SwitchOptionItemView switchOptionItemView2 = (SwitchOptionItemView) this.f;
                SwitchOptionItemView switchOptionItemView3 = (SwitchOptionItemView) this.g;
                ActivityFpsSessions activityFpsSessions = (ActivityFpsSessions) this.d;
                u80 u80Var3 = (u80) this.h;
                ex0[] ex0VarArr4 = ActivityFpsSessions.t;
                xk1.A(activityFpsSessions, "this$0");
                xk1.A(u80Var3, "$dialog");
                boolean z = switchOptionItemView.i;
                fq fqVar3 = Scene.e;
                nv1.E().edit().putBoolean("auto_upload", z).apply();
                nv1.E().edit().putBoolean("sync_delete_cloud", switchOptionItemView2.i).apply();
                if (switchOptionItemView3.i) {
                    Object systemService = activityFpsSessions.getSystemService("connectivity");
                    xk1.y(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
                    ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
                    Network activeNetwork = connectivityManager.getActiveNetwork();
                    if (activeNetwork == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) == null || !networkCapabilities.hasTransport(1)) {
                        int i5 = w80.f674a;
                        String string2 = activityFpsSessions.getString(R.string.fps_upload_5g);
                        xk1.z(string2, "getString(R.string.fps_upload_5g)");
                        String string3 = activityFpsSessions.getString(R.string.fps_upload_5g_desc);
                        xk1.z(string3, "getString(R.string.fps_upload_5g_desc)");
                        nv1.j(activityFpsSessions, string2, string3, new aa(activityFpsSessions, r5), null);
                    } else {
                        activityFpsSessions.q = q30.K0(q30.b(za0.b), null, new ia(activityFpsSessions, null), 3);
                    }
                } else {
                    sl1 sl1Var = activityFpsSessions.q;
                    if (sl1Var != null) {
                        q30.k(sl1Var);
                    }
                    activityFpsSessions.q = null;
                }
                u80Var3.a();
                return;
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                u80 u80Var4 = (u80) this.e;
                SeekBar seekBar = (SeekBar) this.f;
                SwitchOptionItemView switchOptionItemView4 = (SwitchOptionItemView) this.g;
                TextView textView = (TextView) this.d;
                ActivitySwap activitySwap = (ActivitySwap) this.h;
                ex0[] ex0VarArr5 = ActivitySwap.X;
                xk1.A(u80Var4, "$dialog");
                xk1.A(activitySwap, "this$0");
                u80Var4.a();
                int progress = seekBar.getProgress() * 128;
                boolean z2 = switchOptionItemView4.i;
                CharSequence text2 = textView.getText();
                StringBuilder sb = new StringBuilder();
                sb.append((Object) text2);
                String sb2 = sb.toString();
                ta1 ta1Var = activitySwap.N;
                if (ta1Var == null) {
                    xk1.C1("processBarDialog");
                    throw null;
                }
                String string4 = activitySwap.getString(R.string.zram_resizing);
                xk1.z(string4, "getString(R.string.zram_resizing)");
                ta1Var.b(string4);
                SharedPreferences sharedPreferences = activitySwap.O;
                if (sharedPreferences == null) {
                    xk1.C1("swapConfig");
                    throw null;
                }
                sharedPreferences.edit().putInt("zram_size", progress).putBoolean("zram", z2).putString("comp_algorithm", sb2).apply();
                new Thread(new Thread(new b50(activitySwap, sb2, progress, i2))).start();
                return;
            case 5:
                u80 u80Var5 = (u80) this.e;
                SeekBar seekBar2 = (SeekBar) this.f;
                SeekBar seekBar3 = (SeekBar) this.g;
                SeekBar seekBar4 = (SeekBar) this.d;
                ActivitySwap activitySwap2 = (ActivitySwap) this.h;
                ex0[] ex0VarArr6 = ActivitySwap.X;
                xk1.A(u80Var5, "$dialog");
                xk1.A(activitySwap2, "this$0");
                u80Var5.a();
                int progress2 = seekBar2.getProgress();
                int progress3 = seekBar3.getProgress();
                int progress4 = seekBar4.getProgress();
                SharedPreferences sharedPreferences2 = activitySwap2.O;
                if (sharedPreferences2 == null) {
                    xk1.C1("swapConfig");
                    throw null;
                }
                SharedPreferences.Editor putInt = sharedPreferences2.edit().putInt("swappiness", progress2).putInt("extra_free_kbytes", progress3);
                lx0 lx0Var = lx0.f363a;
                lx0.l("/proc/sys/vm/swappiness", String.valueOf(progress2));
                lx0.l("/proc/sys/vm/extra_free_kbytes", String.valueOf(progress3));
                if (seekBar4.isEnabled()) {
                    lx0.l("/proc/sys/vm/watermark_scale_factor", String.valueOf(progress4));
                    putInt.putInt("watermark_scale", progress4);
                }
                putInt.apply();
                fq fqVar4 = Scene.e;
                nv1.M(new yg(activitySwap2, r5));
                return;
            case ShellHandlerBase.EVENT_WRITE /* 6 */:
                u80 u80Var6 = (u80) this.e;
                k50 k50Var = (k50) this.f;
                Display display = (Display) this.g;
                Point point = (Point) this.d;
                DisplayMetrics displayMetrics = (DisplayMetrics) this.h;
                xk1.A(u80Var6, "$dialogInstance");
                xk1.A(k50Var, "this$0");
                xk1.A(display, "$display");
                xk1.A(point, "$point");
                xk1.A(displayMetrics, "$dm");
                if (u80Var6.f609a.isShowing()) {
                    try {
                        u80Var6.a();
                    } catch (Exception unused) {
                    }
                }
                f30.l(2000L, "wm size reset\nwm density reset\nwm overscan reset\n");
                display.getRealSize(point);
                new Handler(Looper.getMainLooper()).postDelayed(new yc0(k50Var, point, displayMetrics, 21), 1000L);
                return;
            case 7:
                u80 u80Var7 = (u80) this.e;
                SwitchOptionItemView switchOptionItemView5 = (SwitchOptionItemView) this.f;
                SwitchOptionItemView switchOptionItemView6 = (SwitchOptionItemView) this.g;
                SwitchOptionItemView switchOptionItemView7 = (SwitchOptionItemView) this.d;
                e60 e60Var = (e60) this.h;
                xk1.A(u80Var7, "$dialog");
                xk1.A(e60Var, "this$0");
                u80Var7.a();
                boolean z3 = switchOptionItemView5.i;
                boolean z4 = switchOptionItemView6.i;
                boolean z5 = switchOptionItemView7.i;
                r5 = Build.VERSION.SDK_INT < 28 ? 0 : 1;
                StringBuilder sb3 = new StringBuilder();
                f30 f30Var = f30.f142a;
                boolean g = xk1.g(f30.u(), "adb");
                Iterator it2 = e60Var.b.iterator();
                while (it2.hasNext()) {
                    AppInfo appInfo = (AppInfo) it2.next();
                    String packageName = appInfo.getPackageName();
                    if (z3) {
                        if (!appInfo.suspended.booleanValue()) {
                            sb3.append("echo '[suspend " + appInfo.getAppName() + "]'\n");
                            sb3.append("pm suspend " + packageName + "\n");
                        }
                    } else if (r5 != 0) {
                        Boolean bool = appInfo.suspended;
                        xk1.z(bool, "item.suspended");
                        if (bool.booleanValue()) {
                            sb3.append("echo '[unsuspend " + appInfo.getAppName() + "]'\n");
                            sb3.append("am kill " + packageName + " 2>/dev/null\n");
                            sb3.append("pm unsuspend " + packageName + "\n");
                            sb3.append("su 1000 -c 'pm unsuspend " + packageName + "' 2>/dev/null\n");
                        }
                    }
                    if (z4) {
                        Boolean bool2 = appInfo.enabled;
                        xk1.z(bool2, "item.enabled");
                        if (bool2.booleanValue()) {
                            dl1.u("echo '[disable ", appInfo.getAppName(), "]'\n", sb3);
                            if (g) {
                                dl1.u("pm disable-user ", packageName, "\n", sb3);
                            } else {
                                dl1.u("pm disable ", packageName, "\n", sb3);
                            }
                        }
                    } else if (!appInfo.enabled.booleanValue()) {
                        sb3.append("echo '[enable " + appInfo.getAppName() + "]'\n");
                        sb3.append("pm enable " + packageName + "\n");
                    }
                    if (z5) {
                        sb3.append("echo '[hide " + appInfo.getAppName() + "]'\n");
                        sb3.append("pm hide " + packageName + "\n");
                    }
                }
                sb3.append("echo '[operation completed]'\n");
                e60Var.l(sb3);
                return;
            case 8:
                zc1 zc1Var = (zc1) this.e;
                CompoundButton compoundButton = (CompoundButton) this.f;
                ql qlVar = (ql) this.g;
                cd1 cd1Var = (cd1) this.d;
                ed1 ed1Var2 = (ed1) this.h;
                xk1.A(zc1Var, "$double");
                xk1.A(qlVar, "this$0");
                xk1.A(cd1Var, "$unit");
                xk1.A(ed1Var2, "$alertDialog");
                zc1Var.c = compoundButton.isChecked();
                ((SharedPreferences) qlVar.e).edit().putInt((String) pc0.c.a(), cd1Var.c).putBoolean((String) pc0.e.a(), zc1Var.c).putBoolean((String) pc0.d.a(), true).apply();
                u80 u80Var8 = (u80) ed1Var2.c;
                if (u80Var8 != null) {
                    u80Var8.a();
                    return;
                }
                return;
            case 9:
                Runnable runnable2 = (Runnable) this.h;
                SceneConfigInfo sceneConfigInfo = (SceneConfigInfo) this.e;
                fv fvVar = (fv) this.f;
                sj0 sj0Var = (sj0) this.g;
                ed1 ed1Var3 = (ed1) this.d;
                WindowManager windowManager = sj0.n;
                xk1.A(runnable2, "$hapticFeedback");
                xk1.A(fvVar, "$store");
                xk1.A(sj0Var, "this$0");
                xk1.A(ed1Var3, "$selectedMode");
                runnable2.run();
                xk1.y(view, "null cannot be cast to non-null type android.widget.CompoundButton");
                sceneConfigInfo.aloneLight = ((CompoundButton) view).isChecked();
                fvVar.p(sceneConfigInfo);
                sj0.d((String) ed1Var3.c);
                return;
            case 10:
                Runnable runnable3 = (Runnable) this.h;
                Context context = (Context) this.e;
                SceneConfigInfo sceneConfigInfo2 = (SceneConfigInfo) this.f;
                fv fvVar2 = (fv) this.g;
                sj0 sj0Var2 = (sj0) this.d;
                WindowManager windowManager2 = sj0.n;
                xk1.A(runnable3, "$hapticFeedback");
                xk1.A(context, "$context");
                xk1.A(fvVar2, "$store");
                xk1.A(sj0Var2, "this$0");
                runnable3.run();
                xk1.y(view, "null cannot be cast to non-null type android.widget.CompoundButton");
                CompoundButton compoundButton2 = (CompoundButton) view;
                boolean isChecked = compoundButton2.isChecked();
                if (!isChecked || mz.A(context)) {
                    sceneConfigInfo2.disNotice = isChecked;
                    fvVar2.p(sceneConfigInfo2);
                    sj0.d(sj0Var2.b());
                    return;
                } else {
                    try {
                        context.startActivity(new Intent("android.settings.ACTION_NOTIFICATION_LISTENER_SETTINGS"));
                    } catch (Exception unused2) {
                    }
                    dl1.r(context, R.string.scene_need_notic_listing, context, 0);
                    compoundButton2.setChecked(false);
                    return;
                }
            default:
                ListView listView = (ListView) this.e;
                TextView textView2 = (TextView) this.f;
                ImageView imageView = (ImageView) this.g;
                ImageView imageView2 = (ImageView) this.d;
                bk0 bk0Var = (bk0) this.h;
                uh0 uh0Var = bk0.g;
                xk1.A(listView, "$process_list");
                xk1.A(textView2, "$btnProcessFilter");
                xk1.A(imageView, "$btnClose");
                xk1.A(imageView2, "$btnMinimize");
                xk1.A(bk0Var, "this$0");
                if (listView.getVisibility() != 0) {
                    listView.setVisibility(0);
                    textView2.setVisibility(0);
                    imageView.setVisibility(0);
                    Context context2 = bk0Var.f50a;
                    Object obj2 = gz.f201a;
                    imageView2.setImageDrawable(ez.b(context2, R.drawable.dialog_minimize));
                    bk0Var.c();
                    return;
                }
                listView.setVisibility(8);
                textView2.setVisibility(8);
                imageView.setVisibility(8);
                Context context3 = bk0Var.f50a;
                Object obj3 = gz.f201a;
                imageView2.setImageDrawable(ez.b(context3, R.drawable.dialog_maximize));
                Timer timer = bk0.l;
                if (timer != null) {
                    timer.cancel();
                    bk0.l = null;
                    return;
                }
                return;
        }
    }
}
