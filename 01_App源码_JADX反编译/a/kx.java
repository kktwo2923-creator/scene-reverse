package a;

import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.util.AttributeSet;
import android.util.Xml;
import com.omarea.Scene;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.model.AppInfo;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityFastShare;
import com.omarea.vtools.activities.ActivityFileSelector;
import com.omarea.vtools.activities.ActivityInstaller;
import com.omarea.vtools.activities.ActivityMiuiThermal;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes.dex */
public final class kx implements b90, m50 {

    /* renamed from: a, reason: collision with root package name */
    public int f334a;
    public final Object b;
    public Object c;

    public /* synthetic */ kx(int i) {
        if (i != 2) {
            this.b = new Path();
            this.c = new float[512];
        } else {
            this.b = new rt();
            this.c = rt.d();
            this.f334a = rt.h(0);
        }
    }

    public kx(Shader shader, ColorStateList colorStateList, int i) {
        this.b = shader;
        this.c = colorStateList;
        this.f334a = i;
    }

    public /* synthetic */ kx(Object obj, int i, Object obj2) {
        this.f334a = i;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:111:0x01c8, code lost:
    
        throw new org.xmlpull.v1.XmlPullParserException(r2.getPositionDescription() + ": <item> tag requires a 'color' attribute and a 'offset' attribute!");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static kx c(Resources resources, int i, Resources.Theme theme) {
        int next;
        float f;
        int i2;
        float f2;
        float f3;
        float f4;
        float f5;
        int i3;
        Shader radialGradient;
        XmlResourceParser xml = resources.getXml(i);
        AttributeSet asAttributeSet = Xml.asAttributeSet(xml);
        do {
            next = xml.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next != 2) {
            throw new XmlPullParserException("No start tag found");
        }
        String name = xml.getName();
        name.getClass();
        if (!name.equals("gradient")) {
            if (name.equals("selector")) {
                ColorStateList b = xw.b(resources, xml, asAttributeSet, theme);
                return new kx((Shader) null, b, b.getDefaultColor());
            }
            throw new XmlPullParserException(xml.getPositionDescription() + ": unsupported complex color tag " + name);
        }
        String name2 = xml.getName();
        if (!name2.equals("gradient")) {
            throw new XmlPullParserException(xml.getPositionDescription() + ": invalid gradient color tag " + name2);
        }
        TypedArray S0 = q30.S0(resources, theme, asAttributeSet, gb1.d);
        float f6 = !q30.t0(xml, "startX") ? 0.0f : S0.getFloat(8, 0.0f);
        float f7 = !q30.t0(xml, "startY") ? 0.0f : S0.getFloat(9, 0.0f);
        float f8 = !q30.t0(xml, "endX") ? 0.0f : S0.getFloat(10, 0.0f);
        float f9 = !q30.t0(xml, "endY") ? 0.0f : S0.getFloat(11, 0.0f);
        float f10 = !q30.t0(xml, "centerX") ? 0.0f : S0.getFloat(3, 0.0f);
        float f11 = !q30.t0(xml, "centerY") ? 0.0f : S0.getFloat(4, 0.0f);
        int i4 = !q30.t0(xml, "type") ? 0 : S0.getInt(2, 0);
        int color = !q30.t0(xml, "startColor") ? 0 : S0.getColor(0, 0);
        boolean t0 = q30.t0(xml, "centerColor");
        int color2 = !q30.t0(xml, "centerColor") ? 0 : S0.getColor(7, 0);
        int color3 = !q30.t0(xml, "endColor") ? 0 : S0.getColor(1, 0);
        if (q30.t0(xml, "tileMode")) {
            f = f10;
            i2 = S0.getInt(6, 0);
        } else {
            f = f10;
            i2 = 0;
        }
        if (q30.t0(xml, "gradientRadius")) {
            f2 = f11;
            f3 = S0.getFloat(5, 0.0f);
        } else {
            f2 = f11;
            f3 = 0.0f;
        }
        S0.recycle();
        int depth = xml.getDepth() + 1;
        float f12 = f3;
        ArrayList arrayList = new ArrayList(20);
        float f13 = f9;
        ArrayList arrayList2 = new ArrayList(20);
        while (true) {
            int next2 = xml.next();
            f4 = f8;
            if (next2 == 1) {
                f5 = f7;
                break;
            }
            int depth2 = xml.getDepth();
            f5 = f7;
            if (depth2 < depth && next2 == 3) {
                break;
            }
            if (next2 == 2 && depth2 <= depth && xml.getName().equals("item")) {
                TypedArray S02 = q30.S0(resources, theme, asAttributeSet, gb1.e);
                boolean hasValue = S02.hasValue(0);
                boolean hasValue2 = S02.hasValue(1);
                if (!hasValue || !hasValue2) {
                    break;
                }
                int color4 = S02.getColor(0, 0);
                float f14 = S02.getFloat(1, 0.0f);
                S02.recycle();
                arrayList2.add(Integer.valueOf(color4));
                arrayList.add(Float.valueOf(f14));
            }
            f8 = f4;
            f7 = f5;
        }
        sn snVar = arrayList2.size() > 0 ? new sn(arrayList2, arrayList) : null;
        if (snVar == null) {
            snVar = t0 ? new sn(color, color2, color3) : new sn(color, color3);
        }
        if (i4 == 1) {
            float f15 = f;
            float f16 = f2;
            i3 = 0;
            if (f12 <= 0.0f) {
                throw new XmlPullParserException("<gradient> tag requires 'gradientRadius' attribute with radial type");
            }
            radialGradient = new RadialGradient(f15, f16, f12, (int[]) snVar.d, (float[]) snVar.e, i2 != 1 ? i2 != 2 ? Shader.TileMode.CLAMP : Shader.TileMode.MIRROR : Shader.TileMode.REPEAT);
        } else if (i4 != 2) {
            i3 = 0;
            radialGradient = new LinearGradient(f6, f5, f4, f13, (int[]) snVar.d, (float[]) snVar.e, i2 != 1 ? i2 != 2 ? Shader.TileMode.CLAMP : Shader.TileMode.MIRROR : Shader.TileMode.REPEAT);
        } else {
            i3 = 0;
            radialGradient = new SweepGradient(f, f2, (int[]) snVar.d, (float[]) snVar.e);
        }
        return new kx(radialGradient, (ColorStateList) null, i3);
    }

    @Override // a.b90
    public void a(ArrayList arrayList, boolean[] zArr) {
        int i = this.f334a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                xk1.A(arrayList, "selected");
                ArrayList arrayList2 = new ArrayList();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    String str = ((mj1) it.next()).c;
                    if (str != null) {
                        arrayList2.add(str);
                    }
                }
                String[] strArr = (String[]) arrayList2.toArray(new String[0]);
                if (strArr.length != 0) {
                    int i2 = w80.f674a;
                    w51 w51Var = (w51) obj;
                    q30.K0(q30.b(za0.b), null, new eg0(w51Var, (String) obj2, strArr, nv1.K(w51Var.f673a, null), null), 3);
                    break;
                } else {
                    fq fqVar = Scene.e;
                    String string = ((w51) obj).f673a.getString(R.string.file_open_select_split);
                    xk1.z(string, "context.getString(R.string.file_open_select_split)");
                    nv1.Y(string, 0);
                    break;
                }
            case 1:
                xk1.A(arrayList, "selected");
                q30.U = ((mj1) ww.w2(arrayList)).c;
                q30.K0(q30.b(za0.b), null, new qv((rv) obj2, null), 3);
                break;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                xk1.A(arrayList, "selected");
                ArrayList arrayList3 = new ArrayList();
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    String str2 = ((mj1) it2.next()).c;
                    if (str2 != null) {
                        arrayList3.add(str2);
                    }
                }
                String[] strArr2 = (String[]) arrayList3.toArray(new String[0]);
                if (strArr2.length != 0) {
                    ActivityInstaller activityInstaller = (ActivityInstaller) obj;
                    int i3 = ActivityInstaller.k;
                    activityInstaller.getClass();
                    q30.K0(q30.b(za0.b), null, new nb(activityInstaller, (File) obj2, strArr2, null), 3);
                    break;
                } else {
                    fq fqVar2 = Scene.e;
                    ActivityInstaller activityInstaller2 = (ActivityInstaller) obj;
                    String string2 = activityInstaller2.getString(R.string.file_open_select_split);
                    xk1.z(string2, "getString(R.string.file_open_select_split)");
                    nv1.Y(string2, 0);
                    activityInstaller2.finish();
                    break;
                }
            default:
                xk1.A(arrayList, "selected");
                if (!arrayList.isEmpty()) {
                    String str3 = ((mj1) ww.w2(arrayList)).c;
                    xk1.x(str3);
                    CharSequence charSequence = (CharSequence) ((ArrayList) obj).get(Integer.parseInt(str3));
                    ActivityMiuiThermal activityMiuiThermal = (ActivityMiuiThermal) obj2;
                    Intent intent = new Intent(activityMiuiThermal, (Class<?>) ActivityFileSelector.class);
                    intent.putExtra("extension", "conf");
                    intent.putExtra("start", charSequence);
                    activityMiuiThermal.startActivityForResult(intent, activityMiuiThermal.f);
                    break;
                }
                break;
        }
    }

    @Override // a.m50
    public void b(ArrayList arrayList) {
        int i = this.f334a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                vl0 vl0Var = (vl0) obj2;
                ArrayList arrayList2 = new ArrayList(sq.Y1(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((wh) it.next()).getPackageName());
                }
                vl0Var.setValue(arrayList2);
                ((Runnable) obj).run();
                break;
            case 1:
                ArrayList arrayList3 = new ArrayList(sq.Y1(arrayList, 10));
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    arrayList3.add(((wh) it2.next()).getPackageName());
                }
                for (AppInfo appInfo : (List) obj2) {
                    appInfo.setSelected(arrayList3.contains(appInfo.getPackageName()));
                }
                SharedPreferences.Editor clear = ((SharedPreferences) obj).edit().clear();
                Iterator it3 = arrayList.iterator();
                while (it3.hasNext()) {
                    wh whVar = (wh) it3.next();
                    if (whVar.getSelected()) {
                        clear.putBoolean(whVar.getPackageName(), true);
                    }
                }
                clear.apply();
                break;
            default:
                if (!arrayList.isEmpty()) {
                    ((wr0) obj2).i(arrayList);
                    break;
                } else {
                    fq fqVar = Scene.e;
                    String string = ((ActivityFastShare) obj).getString(R.string.fs_no_app_selected);
                    xk1.z(string, "getString(R.string.fs_no_app_selected)");
                    nv1.Y(string, 0);
                    break;
                }
        }
    }

    public ArrayList d() {
        return (this.f334a < 2700000 || ((ArrayList) this.c).size() != 2) ? ((ArrayList) this.c).size() > 3 ? xk1.h(Integer.valueOf(Color.parseColor("#B177E3")), Integer.valueOf(Color.parseColor("#00d5d9")), Integer.valueOf(Color.parseColor("#00B9C2")), Integer.valueOf(Color.parseColor("#fc8a1b"))) : xk1.h(Integer.valueOf(Color.parseColor("#B177E3")), Integer.valueOf(Color.parseColor("#00d5d9")), Integer.valueOf(Color.parseColor("#fc8a1b")), Integer.valueOf(Color.parseColor("#fc8a1b"))) : xk1.h(Integer.valueOf(Color.parseColor("#00d5d9")), Integer.valueOf(Color.parseColor("#fc8a1b")), Integer.valueOf(Color.parseColor("#fc8a1b")), Integer.valueOf(Color.parseColor("#fc8a1b")));
    }

    public boolean e() {
        if (((Shader) this.b) == null) {
            Object obj = this.c;
            if (((ColorStateList) obj) != null && ((ColorStateList) obj).isStateful()) {
                return true;
            }
        }
        return false;
    }

    public boolean f(int[] iArr) {
        if (e()) {
            ColorStateList colorStateList = (ColorStateList) this.c;
            int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
            if (colorForState != this.f334a) {
                this.f334a = colorForState;
                return true;
            }
        }
        return false;
    }
}
