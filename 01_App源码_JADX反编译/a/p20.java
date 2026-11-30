package a;

import android.animation.ObjectAnimator;
import android.content.pm.PackageManager;
import android.graphics.drawable.Drawable;
import android.util.Property;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import androidx.viewpager.widget.ViewPager;
import com.omarea.Scene;
import com.omarea.common.ui.SelectView;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.model.ChargeStatSession;
import com.omarea.model.PowerStatSession;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityChargeStat;
import com.omarea.vtools.activities.ActivityFreezeApps;
import com.omarea.vtools.activities.ActivityPowerStat;
import com.omarea.vtools.activities.ActivityThreadsStat;
import java.nio.ByteBuffer;
import java.nio.channels.SocketChannel;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class p20 extends tx0 implements wr0 {
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p20(int i, Object obj) {
        super(1);
        this.d = i;
        this.e = obj;
    }

    public final Integer a(ByteBuffer byteBuffer) {
        int i = this.d;
        Object obj = this.e;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                xk1.A(byteBuffer, "readBuffer");
                vr1 vr1Var = (vr1) obj;
                xk1.x(vr1Var);
                byte[] bArr = new byte[byteBuffer.capacity()];
                try {
                    xk1.C1("input");
                    throw null;
                } catch (Exception unused) {
                    try {
                        vr1Var.b = true;
                        vr1Var.f659a.close();
                    } catch (Exception unused2) {
                    }
                    return -1;
                }
            default:
                xk1.A(byteBuffer, "readBuffer");
                SocketChannel socketChannel = (SocketChannel) obj;
                xk1.x(socketChannel);
                return Integer.valueOf(socketChannel.read(byteBuffer));
        }
    }

    public final void c(boolean z) {
        int i = this.d;
        Object obj = this.e;
        switch (i) {
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                SelectView selectView = (SelectView) obj;
                int i2 = SelectView.g;
                selectView.getClass();
                float f = z ? 180.0f : 0.0f;
                ImageView imageView = selectView.f;
                if (imageView.getRotation() != f) {
                    ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) View.ROTATION, imageView.getRotation(), f).setDuration(200L).start();
                    break;
                }
                break;
            default:
                ViewPager viewPager = (ViewPager) obj;
                viewPager.v = false;
                viewPager.u(z ? 1 : 0, 0, true, false);
                break;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x0103, code lost:
    
        if (r0 == null) goto L41;
     */
    @Override // a.wr0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(Object obj) {
        Drawable b2;
        String str;
        ur1 ur1Var = ur1.f627a;
        int i = this.d;
        boolean z = true;
        Object obj2 = this.e;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                return a((ByteBuffer) obj);
            case 1:
                return a((ByteBuffer) obj);
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                c(((Boolean) obj).booleanValue());
                return ur1Var;
            case 3:
                String str2 = (String) obj;
                xk1.A(str2, "resourceName");
                if (!am1.z2(str2, "mtrl_") && !am1.z2(str2, "abc_") && !((sd1) obj2).c(str2) && !am1.z2(str2, "path_password") && !am1.z2(str2, "xp_") && !am1.z2(str2, "com_google_") && !am1.z2(str2, "config_") && !am1.z2(str2, "cmd_")) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                xw0 xw0Var = (xw0) obj;
                xk1.A(xw0Var, "$this$null");
                xw0Var.w("scenes", (HashMap) obj2);
                return ur1Var;
            case 5:
                y61 y61Var = (y61) obj;
                xk1.A(y61Var, "it");
                String str3 = (String) y61Var.d;
                int i2 = h81.d;
                ((h81) obj2).getClass();
                String str4 = str3 != null ? str3 : "";
                return am1.k2(0, str4, false, new char[]{',', '\"', '\n', '\r'}) >= 0 ? dl1.i("\"", am1.t2(str4, "\"", "\"\""), "\"") : str4;
            case ShellHandlerBase.EVENT_WRITE /* 6 */:
                ChargeStatSession chargeStatSession = (ChargeStatSession) obj;
                xk1.A(chargeStatSession, "it");
                ActivityChargeStat activityChargeStat = (ActivityChargeStat) obj2;
                activityChargeStat.y = chargeStatSession.session;
                activityChargeStat.x = false;
                activityChargeStat.r();
                return ur1Var;
            case 7:
                br1 br1Var = (br1) obj;
                xk1.A(br1Var, "node");
                Object obj3 = br1Var.e;
                ff1 ff1Var = obj3 instanceof ff1 ? (ff1) obj3 : null;
                if (ff1Var == null || (b2 = ((zf0) obj2).b2(ff1Var)) == null) {
                    return null;
                }
                String B2 = am1.B2(ff1Var.b, '.', "");
                Locale locale = Locale.ROOT;
                String l = dl1.l(locale, "ROOT", B2, locale, "this as java.lang.String).toLowerCase(locale)");
                if (ff1Var.f154a || (!rg0.b.contains(l) && !rg0.c.contains(l))) {
                    z = false;
                }
                return new zq1(b2, z);
            case 8:
                int intValue = ((Number) obj).intValue();
                if (intValue != 0) {
                    return String.valueOf(intValue);
                }
                String string = ((ActivityFreezeApps) obj2).getString(R.string.freezer_timeout_unlimited);
                xk1.z(string, "getString(R.string.freezer_timeout_unlimited)");
                return string;
            case 9:
                pb1 pb1Var = (pb1) obj;
                xk1.A(pb1Var, "it");
                int c = pb1Var.c();
                if (c == 0) {
                    Iterator it = ((sj1) obj2).iterator();
                    while (it.hasNext()) {
                        ((View) it.next()).setVisibility(0);
                    }
                } else if (c == 1) {
                    for (View view : (sj1) obj2) {
                        view.setVisibility(xk1.g(view.getTag(), "chart") ? 0 : 8);
                    }
                } else if (c == 2) {
                    for (View view2 : (sj1) obj2) {
                        view2.setVisibility(xk1.g(view2.getTag(), "text") ? 0 : 8);
                    }
                }
                return ur1Var;
            case 10:
                PowerStatSession powerStatSession = (PowerStatSession) obj;
                xk1.A(powerStatSession, "it");
                ActivityPowerStat activityPowerStat = (ActivityPowerStat) obj2;
                activityPowerStat.A = powerStatSession.session;
                activityPowerStat.s();
                return ur1Var;
            case 11:
                MenuItem menuItem = (MenuItem) obj;
                xk1.A(menuItem, "menuItem");
                ActivityThreadsStat activityThreadsStat = (ActivityThreadsStat) obj2;
                ex0[] ex0VarArr = ActivityThreadsStat.v;
                CharSequence title = activityThreadsStat.getTitle();
                if (title != null && (str = title.toString()) != null) {
                    if (str.length() == 0) {
                        str = null;
                        break;
                    }
                }
                str = "Threads";
                String format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(Long.valueOf(System.currentTimeMillis()));
                xk1.z(format, "SimpleDateFormat(\"yyyy-M…d HH:mm:ss\").format(time)");
                String f = wk1.f(str, " ", format);
                Pattern compile = Pattern.compile(":");
                xk1.z(compile, "compile(pattern)");
                xk1.A(f, "input");
                String replaceAll = compile.matcher(f).replaceAll("-");
                xk1.z(replaceAll, "nativePattern.matcher(in…).replaceAll(replacement)");
                int itemId = menuItem.getItemId();
                if (itemId == R.id.action_export_img) {
                    ActivityThreadsStat.p(activityThreadsStat, new i9(activityThreadsStat, 3, replaceAll));
                } else if (itemId == R.id.action_export_csv) {
                    List r = activityThreadsStat.r();
                    if (r.isEmpty()) {
                        fq fqVar = Scene.e;
                        String string2 = activityThreadsStat.getString(R.string.fps_export_fail);
                        xk1.z(string2, "getString(R.string.fps_export_fail)");
                        nv1.Y(string2, 0);
                        return Boolean.TRUE;
                    }
                    int i3 = w80.f674a;
                    String string3 = activityThreadsStat.getString(R.string.fps_export_csv);
                    xk1.z(string3, "getString(R.string.fps_export_csv)");
                    String string4 = activityThreadsStat.getString(R.string.fps_export_confirm);
                    xk1.z(string4, "getString(R.string.fps_export_confirm)");
                    nv1.j(activityThreadsStat, string3, dl1.m(new Object[]{replaceAll}, 1, string4, "format(format, *args)"), new yc0(activityThreadsStat, r, replaceAll, 20), null);
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 12:
                ep1 ep1Var = (ep1) obj;
                xk1.A(ep1Var, "thread");
                wi0 wi0Var = (wi0) obj2;
                wi0Var.m = ep1Var;
                wi0Var.l = true;
                wi0Var.f.setVisibility(8);
                wi0Var.g.setVisibility(0);
                wi0Var.e.setVisibility(0);
                wi0Var.h.setText("");
                String str5 = ep1Var.j;
                if (str5 == null) {
                    xk1.C1("comm");
                    throw null;
                }
                wi0Var.d.setText(str5 + "\nTID " + ep1Var.f135a);
                wi0Var.o = 250L;
                wi0Var.e();
                return ur1Var;
            case 13:
                c(((Boolean) obj).booleanValue());
                return ur1Var;
            case 14:
                String str6 = (String) obj;
                xk1.A(str6, "it");
                try {
                    CharSequence loadLabel = ((PackageManager) obj2).getApplicationInfo(str6, 0).loadLabel((PackageManager) obj2);
                    xk1.z(loadLabel, "{\n                pm.get…adLabel(pm)\n            }");
                    return loadLabel;
                } catch (Exception unused) {
                    return str6;
                }
            case 15:
                return obj == ((e) obj2) ? "(this Collection)" : String.valueOf(obj);
            case 16:
                String str7 = (String) obj;
                xk1.A(str7, "it");
                ((ArrayList) obj2).add(str7);
                return ur1Var;
            case 17:
                int intValue2 = ((Number) obj).intValue();
                i11 i11Var = ((h11) obj2).c;
                Matcher matcher = i11Var.f233a;
                int start = matcher.start(intValue2);
                int end = matcher.end(intValue2);
                qv0 qv0Var = end <= Integer.MIN_VALUE ? qv0.f : new qv0(start, end - 1, 1);
                if (Integer.valueOf(qv0Var.c).intValue() < 0) {
                    return null;
                }
                String group = i11Var.f233a.group(intValue2);
                xk1.z(group, "matchResult.group(index)");
                return new g11(group, qv0Var);
            default:
                qv0 qv0Var2 = (qv0) obj;
                xk1.A(qv0Var2, "it");
                return am1.A2((CharSequence) obj2, qv0Var2);
        }
    }
}
