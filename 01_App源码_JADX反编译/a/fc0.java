package a;

import android.app.Activity;
import android.app.FragmentManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.graphics.Path;
import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Selection;
import android.text.Spannable;
import android.util.Log;
import android.view.inputmethod.InputConnection;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.activities.ActivityFileSelector;
import com.omarea.vtools.activities.ActivityPerfOptions;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;

/* loaded from: classes.dex */
public class fc0 implements m31, ka1, ku1 {
    public static fc0 d;
    public final int c;

    public /* synthetic */ fc0(int i) {
        this.c = i;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fc0(int i, int i2) {
        this(0);
        this.c = i;
        switch (i) {
            case 1:
                this(1);
                break;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                this(2);
                break;
            case 3:
                this(3);
                break;
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                this(4);
                break;
            case 5:
                this(5);
                break;
            case ShellHandlerBase.EVENT_WRITE /* 6 */:
                this(6);
                break;
            case 7:
                this(7);
                break;
            case 8:
                this(8);
                break;
            case 9:
                this(9);
                break;
            case 10:
                this(10);
                break;
            case 11:
            default:
                break;
            case 12:
                this(12);
                break;
            case 13:
                this(13);
                break;
            case 14:
                this(14);
                break;
            case 15:
                this(15);
                break;
            case 16:
                this(16);
                break;
            case 17:
                this(17);
                break;
            case 18:
                this(18);
                break;
            case 19:
                this(19);
                break;
            case 20:
                this(20);
                break;
            case 21:
                this(21);
                break;
            case 22:
                this(22);
                break;
            case 23:
                this(23);
                break;
            case 24:
                this(24);
                break;
            case 25:
                this(25);
                break;
            case 26:
                this(26);
                break;
            case 27:
                this(27);
                break;
            case 28:
                this(28);
                break;
            case 29:
                this(29);
                break;
        }
    }

    public /* synthetic */ fc0(int i, Object obj) {
        this.c = i;
    }

    public static uf1 c(Bundle bundle, Bundle bundle2) {
        if (bundle == null) {
            if (bundle2 == null) {
                return new uf1();
            }
            HashMap hashMap = new HashMap();
            for (String str : bundle2.keySet()) {
                xk1.z(str, "key");
                hashMap.put(str, bundle2.get(str));
            }
            return new uf1(hashMap);
        }
        ArrayList parcelableArrayList = bundle.getParcelableArrayList("keys");
        ArrayList parcelableArrayList2 = bundle.getParcelableArrayList("values");
        if (parcelableArrayList == null || parcelableArrayList2 == null || parcelableArrayList.size() != parcelableArrayList2.size()) {
            throw new IllegalStateException("Invalid bundle passed as restored state".toString());
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size = parcelableArrayList.size();
        for (int i = 0; i < size; i++) {
            Object obj = parcelableArrayList.get(i);
            xk1.y(obj, "null cannot be cast to non-null type kotlin.String");
            linkedHashMap.put((String) obj, parcelableArrayList2.get(i));
        }
        return new uf1(linkedHashMap);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void e(Activity activity, dy0 dy0Var) {
        xk1.A(activity, "activity");
        xk1.A(dy0Var, "event");
        if (activity instanceof ly0) {
            fy0 lifecycle = ((ly0) activity).getLifecycle();
            if (lifecycle instanceof androidx.lifecycle.a) {
                ((androidx.lifecycle.a) lifecycle).e(dy0Var);
            }
        }
    }

    public static Intent f(Context context, String str) {
        xk1.A(context, "context");
        Intent intent = new Intent(context, (Class<?>) ActivityFileSelector.class);
        intent.putExtra("mode", ActivityFileSelector.o);
        if (str != null && str.length() != 0) {
            intent.putExtra("title", str);
        }
        return intent;
    }

    public static Path h(float f, float f2, float f3, float f4) {
        Path path = new Path();
        path.moveTo(f, f2);
        path.lineTo(f3, f4);
        return path;
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x004b, code lost:
    
        if (java.lang.Character.isHighSurrogate(r5) != false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0088, code lost:
    
        if (java.lang.Character.isLowSurrogate(r5) != false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x007b, code lost:
    
        if (r11 != false) goto L48;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m(InputConnection inputConnection, Editable editable, int i, int i2, boolean z) {
        int min;
        Object obj = xc0.i;
        if (editable == null || inputConnection == null || i < 0 || i2 < 0) {
            return false;
        }
        int selectionStart = Selection.getSelectionStart(editable);
        int selectionEnd = Selection.getSelectionEnd(editable);
        if (selectionStart == -1 || selectionEnd == -1 || selectionStart != selectionEnd) {
            return false;
        }
        if (z) {
            int max = Math.max(i, 0);
            int length = editable.length();
            if (selectionStart >= 0 && length >= selectionStart && max >= 0) {
                loop0: while (true) {
                    boolean z2 = false;
                    while (true) {
                        if (max == 0) {
                            break loop0;
                        }
                        selectionStart--;
                        if (selectionStart >= 0) {
                            char charAt = editable.charAt(selectionStart);
                            if (z2) {
                                break;
                            }
                            if (!Character.isSurrogate(charAt)) {
                                max--;
                            } else {
                                if (Character.isHighSurrogate(charAt)) {
                                    break loop0;
                                }
                                z2 = true;
                            }
                        } else if (!z2) {
                            selectionStart = 0;
                        }
                    }
                    max--;
                }
            }
            selectionStart = -1;
            int max2 = Math.max(i2, 0);
            min = editable.length();
            if (selectionEnd >= 0 && min >= selectionEnd && max2 >= 0) {
                loop2: while (true) {
                    boolean z3 = false;
                    while (true) {
                        if (max2 == 0) {
                            min = selectionEnd;
                            break loop2;
                        }
                        if (selectionEnd < min) {
                            char charAt2 = editable.charAt(selectionEnd);
                            if (z3) {
                                break;
                            }
                            if (!Character.isSurrogate(charAt2)) {
                                max2--;
                                selectionEnd++;
                            } else {
                                if (Character.isLowSurrogate(charAt2)) {
                                    break loop2;
                                }
                                selectionEnd++;
                                z3 = true;
                            }
                        }
                    }
                    max2--;
                    selectionEnd++;
                }
            }
            min = -1;
            if (selectionStart == -1 || min == -1) {
                return false;
            }
        } else {
            selectionStart = Math.max(selectionStart - i, 0);
            min = Math.min(selectionEnd + i2, editable.length());
        }
        qr1[] qr1VarArr = (qr1[]) editable.getSpans(selectionStart, min, qr1.class);
        if (qr1VarArr == null || qr1VarArr.length <= 0) {
            return false;
        }
        for (qr1 qr1Var : qr1VarArr) {
            int spanStart = editable.getSpanStart(qr1Var);
            int spanEnd = editable.getSpanEnd(qr1Var);
            selectionStart = Math.min(spanStart, selectionStart);
            min = Math.max(spanEnd, min);
        }
        int max3 = Math.max(selectionStart, 0);
        int min2 = Math.min(min, editable.length());
        inputConnection.beginBatchEdit();
        editable.delete(max3, min2);
        inputConnection.endBatchEdit();
        return true;
    }

    public static void p(Activity activity) {
        xk1.A(activity, "activity");
        if (Build.VERSION.SDK_INT >= 29) {
            wd1.Companion.getClass();
            activity.registerActivityLifecycleCallbacks(new wd1());
        }
        FragmentManager fragmentManager = activity.getFragmentManager();
        if (fragmentManager.findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag") == null) {
            fragmentManager.beginTransaction().add(new xd1(), "androidx.lifecycle.LifecycleDispatcher.report_fragment_tag").commit();
            fragmentManager.executePendingTransactions();
        }
    }

    public static void r(Context context, int i, String str, String str2) {
        xk1.A(str, "store");
        Intent intent = new Intent(context, (Class<?>) ActivityPerfOptions.class);
        intent.putExtra("config", i);
        intent.putExtra("store", str);
        intent.putExtra("title", str2);
        context.startActivity(intent);
    }

    public static void s(Context context, ww0 ww0Var, String str, String str2) {
        xk1.A(context, "context");
        xk1.A(str, "store");
        Intent intent = new Intent(context, (Class<?>) ActivityPerfOptions.class);
        intent.putExtra("configJson", ww0Var.toString());
        intent.putExtra("store", str);
        intent.putExtra("title", str2);
        context.startActivity(intent);
    }

    @Override // a.m31
    public void a(o21 o21Var, boolean z) {
    }

    @Override // a.ku1
    public hu1 b(Class cls) {
        switch (this.c) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                return new ro0(true);
            default:
                return new c01();
        }
    }

    public InputFilter[] g(InputFilter[] inputFilterArr) {
        return inputFilterArr;
    }

    @Override // a.ka1
    public void i() {
        switch (this.c) {
            case 23:
                break;
            default:
                Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
                break;
        }
    }

    public Boolean j() {
        switch (this.c) {
            case 28:
                return rh0.D;
            default:
                return qh0.e;
        }
    }

    @Override // a.ka1
    public void k(int i, Object obj) {
        String str;
        switch (this.c) {
            case 23:
                break;
            default:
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
                if (i != 6 && i != 7 && i != 8) {
                    Log.d("ProfileInstaller", str);
                    break;
                } else {
                    Log.e("ProfileInstaller", str, (Throwable) obj);
                    break;
                }
                break;
        }
    }

    public Signature[] l(PackageManager packageManager, String str) {
        return packageManager.getPackageInfo(str, 64).signatures;
    }

    public void n(int i) {
    }

    @Override // a.m31
    public boolean o(o21 o21Var) {
        return false;
    }

    public boolean q(Spannable spannable) {
        return false;
    }

    public void t(boolean z) {
    }

    public void u(boolean z) {
    }

    public void v(boolean z) {
    }

    public void w(boolean z) {
    }

    public void x() {
    }

    public void y(int i) {
    }
}
