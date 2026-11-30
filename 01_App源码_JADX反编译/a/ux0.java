package a;

import android.content.ClipData;
import android.content.ClipDescription;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.SystemClock;
import android.util.Log;
import android.view.ContentInfo;
import android.view.GestureDetector;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputContentInfo;
import android.widget.TextView;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.profileinstaller.ProfileInstallReceiver;
import com.google.android.material.appbar.AppBarLayout;
import com.omarea.krscript.model.ShellHandlerBase;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Iterator;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public class ux0 implements v21, m31, m21, wo, z51, yy, dt0, iv0, b1, ka1 {
    public final /* synthetic */ int c;
    public final Object d;

    public ux0() {
        this.c = 10;
        this.d = new ConcurrentHashMap();
    }

    public /* synthetic */ ux0(int i, Object obj) {
        this.c = i;
        this.d = obj;
    }

    public ux0(xk1 xk1Var) {
        this.c = 9;
        this.d = xk1Var;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ux0(Context context, zv0 zv0Var) {
        this(context, zv0Var, 14);
        this.c = 14;
    }

    public ux0(Context context, zv0 zv0Var, int i) {
        this.c = i;
        if (i != 14) {
            this.d = new GestureDetector(context, zv0Var, null);
        } else {
            this.d = new ux0(context, zv0Var, 13);
        }
    }

    public ux0(ContentInfo contentInfo) {
        this.c = 12;
        contentInfo.getClass();
        this.d = uy.f(contentInfo);
    }

    public ux0(TextView textView) {
        this.c = 23;
        if (textView == null) {
            throw new NullPointerException("textView cannot be null");
        }
        this.d = new md0(textView);
    }

    public ux0(Object obj) {
        this.c = 17;
        this.d = (InputContentInfo) obj;
    }

    public ux0(ByteBuffer byteBuffer) {
        this.c = 22;
        this.d = byteBuffer;
        byteBuffer.order(ByteOrder.BIG_ENDIAN);
    }

    public static Object z(Object[] objArr, int i, fc0 fc0Var) {
        int i2;
        boolean z;
        int i3 = (i & 1) == 0 ? 400 : 700;
        boolean z2 = (i & 2) != 0;
        Object obj = null;
        int i4 = Integer.MAX_VALUE;
        for (Object obj2 : objArr) {
            int i5 = fc0Var.c;
            switch (i5) {
                case ShellHandlerBase.EVENT_START /* 0 */:
                    i2 = ((pl0) obj2).c;
                    break;
                default:
                    i2 = ((nl0) obj2).b;
                    break;
            }
            int abs = Math.abs(i2 - i3) * 2;
            switch (i5) {
                case ShellHandlerBase.EVENT_START /* 0 */:
                    z = ((pl0) obj2).d;
                    break;
                default:
                    z = ((nl0) obj2).c;
                    break;
            }
            int i6 = abs + (z == z2 ? 0 : 1);
            if (obj == null || i4 > i6) {
                obj = obj2;
                i4 = i6;
            }
        }
        return obj;
    }

    public pl0 A(int i, pl0[] pl0VarArr) {
        return (pl0) z(pl0VarArr, i, new fc0(0));
    }

    public final boolean B(MotionEvent motionEvent) {
        switch (this.c) {
            case 13:
                return ((GestureDetector) this.d).onTouchEvent(motionEvent);
            default:
                return ((ux0) ((dt0) this.d)).B(motionEvent);
        }
    }

    public final long C() {
        return ((ByteBuffer) this.d).getInt() & 4294967295L;
    }

    public final void D(int i) {
        Object obj = this.d;
        ((ByteBuffer) obj).position(((ByteBuffer) obj).position() + i);
    }

    @Override // a.m31
    public final void a(o21 o21Var, boolean z) {
        if (o21Var instanceof cm1) {
            o21Var.k().c(false);
        }
        m31 m31Var = ((l2) this.d).g;
        if (m31Var != null) {
            m31Var.a(o21Var, z);
        }
    }

    @Override // a.iv0
    public final void b() {
        switch (this.c) {
            case 17:
                ((InputContentInfo) this.d).requestPermission();
                break;
            default:
                ((iv0) this.d).b();
                break;
        }
    }

    @Override // a.yy
    public final ClipData c() {
        ClipData clip;
        clip = ((ContentInfo) this.d).getClip();
        return clip;
    }

    @Override // a.b1
    public final boolean d(View view) {
        ((DrawerLayout) this.d).getClass();
        if (!DrawerLayout.k(view) || ((DrawerLayout) this.d).g(view) == 2) {
            return false;
        }
        ((DrawerLayout) this.d).b(view);
        return true;
    }

    @Override // a.iv0
    public final Uri e() {
        switch (this.c) {
            case 17:
                return ((InputContentInfo) this.d).getLinkUri();
            default:
                return ((iv0) this.d).e();
        }
    }

    @Override // a.yy
    public final int f() {
        int flags;
        flags = ((ContentInfo) this.d).getFlags();
        return flags;
    }

    @Override // a.m21
    public final boolean g(o21 o21Var, MenuItem menuItem) {
        switch (this.c) {
            case 5:
                o2 o2Var = ((ActionMenuView) this.d).C;
                if (o2Var == null) {
                    return false;
                }
                Toolbar toolbar = ((wp1) o2Var).c;
                Iterator it = toolbar.I.b.iterator();
                if (it.hasNext()) {
                    dl1.t(it.next());
                    throw null;
                }
                aq1 aq1Var = toolbar.K;
                return aq1Var != null && ((cq1) aq1Var).c.b.onMenuItemSelected(0, menuItem);
            default:
                s81 s81Var = ((t81) this.d).d;
                if (s81Var != null) {
                    return s81Var.onMenuItemClick(menuItem);
                }
                return false;
        }
    }

    @Override // a.v21
    public final void h(o21 o21Var, w21 w21Var) {
        ((pu) this.d).i.removeCallbacksAndMessages(null);
        int size = ((pu) this.d).k.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (o21Var == ((ou) ((pu) this.d).k.get(i)).b) {
                break;
            } else {
                i++;
            }
        }
        if (i == -1) {
            return;
        }
        int i2 = i + 1;
        ((pu) this.d).i.postAtTime(new nu(this, i2 < ((pu) this.d).k.size() ? (ou) ((pu) this.d).k.get(i2) : null, w21Var, o21Var, 0), o21Var, SystemClock.uptimeMillis() + 200);
    }

    @Override // a.ka1
    public final void i() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override // a.yy
    public final ContentInfo j() {
        return (ContentInfo) this.d;
    }

    @Override // a.ka1
    public final void k(int i, Object obj) {
        String str;
        switch (i) {
            case 1:
                str = "RESULT_INSTALL_SUCCESS";
                break;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                str = "RESULT_ALREADY_INSTALLED";
                break;
            case 3:
                str = "RESULT_UNSUPPORTED_ART_VERSION";
                break;
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                str = "RESULT_NOT_WRITABLE";
                break;
            case 5:
                str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                break;
            case ShellHandlerBase.EVENT_WRITE /* 6 */:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case 7:
                str = "RESULT_IO_EXCEPTION";
                break;
            case 8:
                str = "RESULT_PARSE_EXCEPTION";
                break;
            case 9:
            default:
                str = "";
                break;
            case 10:
                str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                break;
            case 11:
                str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                break;
        }
        if (i == 6 || i == 7 || i == 8) {
            Log.e("ProfileInstaller", str, (Throwable) obj);
        } else {
            Log.d("ProfileInstaller", str);
        }
        ((ProfileInstallReceiver) this.d).setResultCode(i);
    }

    @Override // a.wo
    public void l(int i) {
    }

    @Override // a.wo
    public void m(int i) {
    }

    @Override // a.yy
    public final int n() {
        int source;
        source = ((ContentInfo) this.d).getSource();
        return source;
    }

    @Override // a.m31
    public final boolean o(o21 o21Var) {
        Object obj = this.d;
        if (o21Var == ((l2) obj).e) {
            return false;
        }
        ((cm1) o21Var).A.getClass();
        ((l2) obj).getClass();
        m31 m31Var = ((l2) this.d).g;
        if (m31Var != null) {
            return m31Var.o(o21Var);
        }
        return false;
    }

    @Override // a.iv0
    public final ClipDescription p() {
        switch (this.c) {
            case 17:
                return ((InputContentInfo) this.d).getDescription();
            default:
                return ((iv0) this.d).p();
        }
    }

    @Override // a.v21
    public final void q(o21 o21Var, MenuItem menuItem) {
        ((pu) this.d).i.removeCallbacksAndMessages(o21Var);
    }

    @Override // a.m21
    public final void r(o21 o21Var) {
        switch (this.c) {
            case 5:
                m21 m21Var = ((ActionMenuView) this.d).x;
                if (m21Var != null) {
                    m21Var.r(o21Var);
                    break;
                }
                break;
        }
    }

    @Override // a.iv0
    public final Object s() {
        return (InputContentInfo) this.d;
    }

    @Override // a.iv0
    public final Uri t() {
        switch (this.c) {
            case 17:
                return ((InputContentInfo) this.d).getContentUri();
            default:
                return ((iv0) this.d).t();
        }
    }

    public final String toString() {
        switch (this.c) {
            case 12:
                return "ContentInfoCompat{" + ((ContentInfo) this.d) + "}";
            default:
                return super.toString();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // a.z51
    public final lx1 u(View view, lx1 lx1Var) {
        int i = 0;
        switch (this.c) {
            case 8:
                CoordinatorLayout coordinatorLayout = (CoordinatorLayout) this.d;
                if (!x51.a(coordinatorLayout.p, lx1Var)) {
                    coordinatorLayout.p = lx1Var;
                    boolean z = lx1Var.d() > 0;
                    coordinatorLayout.q = z;
                    coordinatorLayout.setWillNotDraw(!z && coordinatorLayout.getBackground() == null);
                    ix1 ix1Var = lx1Var.f364a;
                    if (!ix1Var.m()) {
                        int childCount = coordinatorLayout.getChildCount();
                        while (i < childCount) {
                            View childAt = coordinatorLayout.getChildAt(i);
                            WeakHashMap weakHashMap = qt1.f501a;
                            if (!ys1.b(childAt) || ((sz) childAt.getLayoutParams()).f566a == null || !ix1Var.m()) {
                                i++;
                            }
                        }
                    }
                    coordinatorLayout.requestLayout();
                    break;
                }
                break;
            default:
                AppBarLayout appBarLayout = (AppBarLayout) this.d;
                appBarLayout.getClass();
                WeakHashMap weakHashMap2 = qt1.f501a;
                lx1 lx1Var2 = ys1.b(appBarLayout) ? lx1Var : null;
                if (!x51.a(appBarLayout.i, lx1Var2)) {
                    appBarLayout.i = lx1Var2;
                    if (appBarLayout.w != null && appBarLayout.getTopInset() > 0) {
                        i = 1;
                    }
                    appBarLayout.setWillNotDraw(i ^ 1);
                    appBarLayout.requestLayout();
                    break;
                }
                break;
        }
        return lx1Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Typeface v(Context context, ml0 ml0Var, Resources resources, int i) {
        long longValue;
        nl0 nl0Var = (nl0) z(ml0Var.f380a, i, new fc0(1));
        if (nl0Var == null) {
            return null;
        }
        int i2 = nl0Var.f;
        String str = nl0Var.f414a;
        Typeface y = kr1.f326a.y(context, resources, i2, str, i);
        if (y != null) {
            kr1.b.b(kr1.b(resources, i2, str, 0, i), y);
        }
        if (y != null) {
            try {
                Field declaredField = Typeface.class.getDeclaredField("native_instance");
                declaredField.setAccessible(true);
                longValue = ((Number) declaredField.get(y)).longValue();
            } catch (IllegalAccessException e) {
                Log.e("TypefaceCompatBaseImpl", "Could not retrieve font from family.", e);
            } catch (NoSuchFieldException e2) {
                Log.e("TypefaceCompatBaseImpl", "Could not retrieve font from family.", e2);
            }
            if (longValue != 0) {
                ((ConcurrentHashMap) this.d).put(Long.valueOf(longValue), ml0Var);
            }
            return y;
        }
        longValue = 0;
        if (longValue != 0) {
        }
        return y;
    }

    public Typeface w(Context context, pl0[] pl0VarArr, int i) {
        InputStream inputStream;
        InputStream inputStream2 = null;
        if (pl0VarArr.length < 1) {
            return null;
        }
        try {
            inputStream = context.getContentResolver().openInputStream(A(i, pl0VarArr).f466a);
            try {
                Typeface x = x(context, inputStream);
                q30.v(inputStream);
                return x;
            } catch (IOException unused) {
                q30.v(inputStream);
                return null;
            } catch (Throwable th) {
                th = th;
                inputStream2 = inputStream;
                q30.v(inputStream2);
                throw th;
            }
        } catch (IOException unused2) {
            inputStream = null;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public Typeface x(Context context, InputStream inputStream) {
        File n0 = q30.n0(context);
        if (n0 == null) {
            return null;
        }
        try {
            if (q30.C(n0, inputStream)) {
                return Typeface.createFromFile(n0.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            n0.delete();
        }
    }

    public Typeface y(Context context, Resources resources, int i, String str, int i2) {
        File n0 = q30.n0(context);
        if (n0 == null) {
            return null;
        }
        try {
            if (q30.B(n0, resources, i)) {
                return Typeface.createFromFile(n0.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            n0.delete();
        }
    }
}
