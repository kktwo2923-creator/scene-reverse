package a;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.util.Log;
import android.util.TypedValue;
import java.io.IOException;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes.dex */
public abstract class oe1 {

    /* renamed from: a, reason: collision with root package name */
    public static final ThreadLocal f435a = new ThreadLocal();
    public static final WeakHashMap b = new WeakHashMap(0);
    public static final Object c = new Object();

    public static Typeface a(Context context, int i) {
        if (context.isRestricted()) {
            return null;
        }
        return b(context, i, new TypedValue(), 0, null, false, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x00be A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Typeface b(Context context, int i, TypedValue typedValue, int i2, xk1 xk1Var, boolean z, boolean z2) {
        Resources resources = context.getResources();
        resources.getValue(i, typedValue, true);
        CharSequence charSequence = typedValue.string;
        if (charSequence == null) {
            throw new Resources.NotFoundException("Resource \"" + resources.getResourceName(i) + "\" (" + Integer.toHexString(i) + ") is not a Font: " + typedValue);
        }
        String charSequence2 = charSequence.toString();
        Typeface typeface = null;
        if (charSequence2.startsWith("res/")) {
            int i3 = typedValue.assetCookie;
            t01 t01Var = kr1.b;
            Typeface typeface2 = (Typeface) t01Var.a(kr1.b(resources, i, charSequence2, i3, i2));
            if (typeface2 != null) {
                if (xk1Var != null) {
                    xk1Var.s(typeface2);
                }
            } else if (!z2) {
                try {
                    if (charSequence2.toLowerCase().endsWith(".xml")) {
                        ll0 Y0 = q30.Y0(resources.getXml(i), resources);
                        if (Y0 == null) {
                            Log.e("ResourcesCompat", "Failed to find font-family tag");
                            if (xk1Var != null) {
                                xk1Var.r(-3);
                            }
                        } else {
                            typeface = kr1.a(context, Y0, resources, i, charSequence2, typedValue.assetCookie, i2, xk1Var, z);
                        }
                    } else {
                        int i4 = typedValue.assetCookie;
                        typeface2 = kr1.f326a.y(context, resources, i, charSequence2, i2);
                        if (typeface2 != null) {
                            t01Var.b(kr1.b(resources, i, charSequence2, i4, i2), typeface2);
                        }
                        if (xk1Var != null) {
                            if (typeface2 != null) {
                                xk1Var.s(typeface2);
                            } else {
                                xk1Var.r(-3);
                            }
                        }
                    }
                } catch (IOException e) {
                    Log.e("ResourcesCompat", "Failed to read xml resource ".concat(charSequence2), e);
                    if (xk1Var != null) {
                        xk1Var.r(-3);
                    }
                    if (typeface == null) {
                    }
                    return typeface;
                } catch (XmlPullParserException e2) {
                    Log.e("ResourcesCompat", "Failed to parse xml resource ".concat(charSequence2), e2);
                    if (xk1Var != null) {
                    }
                    if (typeface == null) {
                    }
                    return typeface;
                }
            }
            typeface = typeface2;
        } else if (xk1Var != null) {
            xk1Var.r(-3);
        }
        if (typeface == null || xk1Var != null || z2) {
            return typeface;
        }
        throw new Resources.NotFoundException("Font resource ID #0x" + Integer.toHexString(i) + " could not be retrieved.");
    }
}
