package a;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.util.DisplayMetrics;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.omarea.Scene;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.ui.SwitchOptionItemView;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityFpsSession;
import com.omarea.vtools.activities.ActivityMiuiCloudProfile;
import com.omarea.vtools.activities.ActivityOtherSettings;
import com.omarea.vtools.activities.ActivityPerfOptions;
import com.omarea.vtools.activities.ActivityThreadsStat;

/* loaded from: classes.dex */
public final class i9 extends tx0 implements lr0 {
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i9(Object obj, int i, Object obj2) {
        super(0);
        this.d = i;
        this.e = obj;
        this.f = obj2;
    }

    public final void a() {
        Object R;
        int i = this.d;
        int i2 = 1;
        Object obj = this.f;
        Object obj2 = this.e;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                ActivityFpsSession activityFpsSession = (ActivityFpsSession) obj2;
                String e = wk1.e((String) obj, ".jpg");
                ex0[] ex0VarArr = ActivityFpsSession.R0;
                int paddingTop = activityFpsSession.A().getPaddingTop();
                int paddingBottom = activityFpsSession.A().getPaddingBottom();
                int V = xk1.V(activityFpsSession, 16.0f);
                hm1 hm1Var = new hm1(activityFpsSession, activityFpsSession.getThemeMode());
                hm1Var.f = new le1(V, 5, activityFpsSession);
                hm1Var.e = new g8(activityFpsSession, paddingTop, paddingBottom, i2);
                hm1Var.l(activityFpsSession.A(), e);
                break;
            case 1:
                MenuItem menuItem = (MenuItem) obj;
                xk1.z(menuItem, "item");
                ((ActivityMiuiCloudProfile) obj2).onOptionsItemSelected(menuItem);
                break;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                ActivityOtherSettings activityOtherSettings = (ActivityOtherSettings) obj2;
                Bitmap bitmap = (Bitmap) ((ed1) obj).c;
                float f = 1;
                ym1 ym1Var = to1.f592a;
                try {
                    fq fqVar = Scene.e;
                    Object systemService = nv1.u().getSystemService("window");
                    xk1.y(systemService, "null cannot be cast to non-null type android.view.WindowManager");
                    DisplayMetrics displayMetrics = new DisplayMetrics();
                    ((WindowManager) systemService).getDefaultDisplay().getRealMetrics(displayMetrics);
                    R = new Point(displayMetrics.widthPixels, displayMetrics.heightPixels);
                } catch (Throwable th) {
                    R = xk1.R(th);
                }
                Object point = new Point(0, 0);
                if (R instanceof se1) {
                    R = point;
                }
                Point point2 = (Point) R;
                Bitmap d0 = xk1.d0(bitmap, Float.valueOf(f / (point2.y / point2.x)));
                fq fqVar2 = Scene.e;
                if (nv1.E().getBoolean("theme_bg_blur", false)) {
                    d0 = xk1.Z(d0, d0.getWidth() / 10, false);
                }
                ex0[] ex0VarArr2 = ActivityOtherSettings.t;
                activityOtherSettings.getClass();
                String str = sg0.f545a;
                nv1.N(d0, sg0.d(activityOtherSettings.getContext(), "windowBg.jpg"), Boolean.FALSE);
                nv1.E().edit().putInt("app_theme5", 10).apply();
                activityOtherSettings.q();
                break;
            case 3:
                final ActivityThreadsStat activityThreadsStat = (ActivityThreadsStat) obj2;
                String e2 = wk1.e((String) obj, ".jpg");
                ex0[] ex0VarArr3 = ActivityThreadsStat.v;
                androidx.recyclerview.widget.a layoutManager = activityThreadsStat.s().getLayoutManager();
                xk1.y(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                final LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
                final int W0 = linearLayoutManager.W0();
                View B = linearLayoutManager.B(W0);
                final int top = B != null ? B.getTop() : 0;
                final int paddingTop2 = activityThreadsStat.t().getPaddingTop();
                final int paddingBottom2 = activityThreadsStat.t().getPaddingBottom();
                final int V2 = xk1.V(activityThreadsStat, 16.0f);
                final ViewGroup.LayoutParams layoutParams = activityThreadsStat.t().getLayoutParams();
                ViewGroup.LayoutParams layoutParams2 = activityThreadsStat.s().getLayoutParams();
                xk1.y(layoutParams2, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                final LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) layoutParams2;
                final int i3 = layoutParams.height;
                final int i4 = layoutParams3.height;
                final float f2 = layoutParams3.weight;
                final boolean z = linearLayoutManager.y;
                hm1 hm1Var2 = new hm1(activityThreadsStat, activityThreadsStat.getThemeMode());
                hm1Var2.f = new Runnable() { // from class: a.gh
                    @Override // java.lang.Runnable
                    public final void run() {
                        ex0[] ex0VarArr4 = ActivityThreadsStat.v;
                        LinearLayoutManager linearLayoutManager2 = LinearLayoutManager.this;
                        xk1.A(linearLayoutManager2, "$layoutManager");
                        ActivityThreadsStat activityThreadsStat2 = activityThreadsStat;
                        xk1.A(activityThreadsStat2, "this$0");
                        LinearLayout.LayoutParams layoutParams4 = layoutParams3;
                        xk1.A(layoutParams4, "$recyclerLayoutParams");
                        linearLayoutManager2.y = true;
                        activityThreadsStat2.s().i0(0);
                        int computeVerticalScrollRange = activityThreadsStat2.s().computeVerticalScrollRange();
                        int height = activityThreadsStat2.s().getHeight();
                        if (computeVerticalScrollRange < height) {
                            computeVerticalScrollRange = height;
                        }
                        int height2 = ((activityThreadsStat2.t().getHeight() - activityThreadsStat2.s().getHeight()) - paddingTop2) - paddingBottom2;
                        layoutParams4.height = computeVerticalScrollRange;
                        layoutParams4.weight = 0.0f;
                        activityThreadsStat2.s().setLayoutParams(layoutParams4);
                        int i5 = height2 + computeVerticalScrollRange;
                        int i6 = V2;
                        int i7 = (i6 * 2) + i5;
                        ViewGroup.LayoutParams layoutParams5 = layoutParams;
                        layoutParams5.height = i7;
                        activityThreadsStat2.t().setLayoutParams(layoutParams5);
                        activityThreadsStat2.t().setPadding(activityThreadsStat2.t().getPaddingLeft(), i6, activityThreadsStat2.t().getPaddingRight(), i6);
                    }
                };
                hm1Var2.e = new Runnable() { // from class: a.hh
                    @Override // java.lang.Runnable
                    public final void run() {
                        ex0[] ex0VarArr4 = ActivityThreadsStat.v;
                        LinearLayout.LayoutParams layoutParams4 = layoutParams3;
                        xk1.A(layoutParams4, "$recyclerLayoutParams");
                        ActivityThreadsStat activityThreadsStat2 = activityThreadsStat;
                        xk1.A(activityThreadsStat2, "this$0");
                        LinearLayoutManager linearLayoutManager2 = linearLayoutManager;
                        xk1.A(linearLayoutManager2, "$layoutManager");
                        layoutParams4.height = i4;
                        layoutParams4.weight = f2;
                        activityThreadsStat2.s().setLayoutParams(layoutParams4);
                        ViewGroup.LayoutParams layoutParams5 = layoutParams;
                        layoutParams5.height = i3;
                        activityThreadsStat2.t().setLayoutParams(layoutParams5);
                        activityThreadsStat2.t().setPadding(activityThreadsStat2.t().getPaddingLeft(), paddingTop2, activityThreadsStat2.t().getPaddingRight(), paddingBottom2);
                        linearLayoutManager2.y = z;
                        int i5 = W0;
                        if (i5 >= 0) {
                            linearLayoutManager2.m1(i5, top);
                        }
                    }
                };
                hm1Var2.l(activityThreadsStat.t(), e2);
                break;
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                fc0 fc0Var = ActivityPerfOptions.f;
                SwitchOptionItemView switchOptionItemView = (SwitchOptionItemView) obj2;
                Context context = switchOptionItemView.getContext();
                xk1.z(context, "context");
                String str2 = (String) ((pn) obj).c;
                String string = switchOptionItemView.getContext().getString(R.string.schedule_bypass_power);
                xk1.z(string, "context.getString(R.string.schedule_bypass_power)");
                fc0Var.getClass();
                fc0.r(context, R.raw.perf_bypass_power, str2, string);
                break;
            default:
                ((gi0) obj2).f = 0;
                TextView[] textViewArr = (TextView[]) obj;
                int length = textViewArr.length;
                while (r5 < length) {
                    textViewArr[r5].setAlpha(0.3f);
                    r5++;
                }
                break;
        }
    }

    @Override // a.lr0
    public final /* bridge */ /* synthetic */ Object b() {
        ur1 ur1Var = ur1.f627a;
        switch (this.d) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                a();
                break;
            case 1:
                a();
                break;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                a();
                break;
            case 3:
                a();
                break;
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                a();
                break;
            default:
                a();
                break;
        }
        return ur1Var;
    }
}
