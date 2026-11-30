package a;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Picture;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.omarea.vtools.R;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class hf0 extends rq1 {
    public static final String[] A = {"android:visibility:visibility", "android:visibility:parent"};
    public int z;

    public hf0(int i) {
        this.z = 3;
        if ((i & (-4)) != 0) {
            throw new IllegalArgumentException("Only MODE_IN and MODE_OUT flags are allowed");
        }
        this.z = i;
    }

    public static void H(yq1 yq1Var) {
        int visibility = yq1Var.b.getVisibility();
        HashMap hashMap = yq1Var.f748a;
        hashMap.put("android:visibility:visibility", Integer.valueOf(visibility));
        View view = yq1Var.b;
        hashMap.put("android:visibility:parent", view.getParent());
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        hashMap.put("android:visibility:screenLocation", iArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0059 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static tv1 J(yq1 yq1Var, yq1 yq1Var2) {
        tv1 tv1Var = new tv1();
        tv1Var.f598a = false;
        tv1Var.b = false;
        if (yq1Var != null) {
            HashMap hashMap = yq1Var.f748a;
            if (hashMap.containsKey("android:visibility:visibility")) {
                tv1Var.c = ((Integer) hashMap.get("android:visibility:visibility")).intValue();
                tv1Var.e = (ViewGroup) hashMap.get("android:visibility:parent");
                if (yq1Var2 != null) {
                    HashMap hashMap2 = yq1Var2.f748a;
                    if (hashMap2.containsKey("android:visibility:visibility")) {
                        tv1Var.d = ((Integer) hashMap2.get("android:visibility:visibility")).intValue();
                        tv1Var.f = (ViewGroup) hashMap2.get("android:visibility:parent");
                        if (yq1Var == null && yq1Var2 != null) {
                            int i = tv1Var.c;
                            int i2 = tv1Var.d;
                            if (i != i2 || tv1Var.e != tv1Var.f) {
                                if (i != i2) {
                                    if (i == 0) {
                                        tv1Var.b = false;
                                        tv1Var.f598a = true;
                                    } else if (i2 == 0) {
                                        tv1Var.b = true;
                                        tv1Var.f598a = true;
                                    }
                                } else if (tv1Var.f == null) {
                                    tv1Var.b = false;
                                    tv1Var.f598a = true;
                                } else if (tv1Var.e == null) {
                                    tv1Var.b = true;
                                    tv1Var.f598a = true;
                                }
                            }
                        } else if (yq1Var != null && tv1Var.d == 0) {
                            tv1Var.b = true;
                            tv1Var.f598a = true;
                        } else if (yq1Var2 == null && tv1Var.c == 0) {
                            tv1Var.b = false;
                            tv1Var.f598a = true;
                        }
                        return tv1Var;
                    }
                }
                tv1Var.d = -1;
                tv1Var.f = null;
                if (yq1Var == null) {
                }
                if (yq1Var != null) {
                }
                if (yq1Var2 == null) {
                    tv1Var.b = false;
                    tv1Var.f598a = true;
                }
                return tv1Var;
            }
        }
        tv1Var.c = -1;
        tv1Var.e = null;
        if (yq1Var2 != null) {
        }
        tv1Var.d = -1;
        tv1Var.f = null;
        if (yq1Var == null) {
        }
        if (yq1Var != null) {
        }
        if (yq1Var2 == null) {
        }
        return tv1Var;
    }

    public final ObjectAnimator I(View view, float f, float f2) {
        if (f == f2) {
            return null;
        }
        gv1.f198a.c0(view, f);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, gv1.b, f2);
        ofFloat.addListener(new pf0(view));
        a(new gf0(this, 0, view));
        return ofFloat;
    }

    @Override // a.rq1
    public final void d(yq1 yq1Var) {
        H(yq1Var);
    }

    @Override // a.rq1
    public final void g(yq1 yq1Var) {
        H(yq1Var);
        yq1Var.f748a.put("android:fade:transitionAlpha", Float.valueOf(gv1.f198a.b0(yq1Var.b)));
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0043, code lost:
    
        if (J(n(r3, false), q(r3, false)).f598a != false) goto L18;
     */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01f3  */
    @Override // a.rq1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Animator k(ViewGroup viewGroup, yq1 yq1Var, yq1 yq1Var2) {
        boolean z;
        View view;
        int i;
        Object obj;
        View view2;
        yq1 yq1Var3;
        View view3;
        float f;
        boolean z2;
        boolean z3;
        ViewGroup viewGroup2;
        int i2;
        Bitmap bitmap;
        float f2;
        hf0 hf0Var;
        float f3;
        ObjectAnimator objectAnimator;
        Float f4;
        tv1 J = J(yq1Var, yq1Var2);
        if (J.f598a && (J.e != null || J.f != null)) {
            boolean z4 = false;
            if (J.b) {
                if ((this.z & 1) == 1 && yq1Var2 != null) {
                    View view4 = yq1Var2.b;
                    if (yq1Var == null) {
                        View view5 = (View) view4.getParent();
                    }
                    float floatValue = (yq1Var == null || (f4 = (Float) yq1Var.f748a.get("android:fade:transitionAlpha")) == null) ? 0.0f : f4.floatValue();
                    objectAnimator = I(view4, floatValue != 1.0f ? floatValue : 0.0f, 1.0f);
                    return objectAnimator;
                }
                objectAnimator = null;
                return objectAnimator;
            }
            int i3 = J.d;
            if ((this.z & 2) == 2 && yq1Var != null) {
                View view6 = yq1Var2 != null ? yq1Var2.b : null;
                View view7 = yq1Var.b;
                View view8 = (View) view7.getTag(R.id.save_overlay_view);
                if (view8 != null) {
                    yq1Var3 = yq1Var;
                    i = i3;
                    obj = "android:fade:transitionAlpha";
                    f = 1.0f;
                    z4 = true;
                    view3 = null;
                } else {
                    if (view6 == null || view6.getParent() == null) {
                        if (view6 != null) {
                            z = false;
                            view = null;
                            if (z) {
                                if (view7.getParent() == null) {
                                    yq1Var3 = yq1Var;
                                    i = i3;
                                    obj = "android:fade:transitionAlpha";
                                    f = 1.0f;
                                    view3 = view;
                                    view8 = view7;
                                } else if (view7.getParent() instanceof View) {
                                    View view9 = (View) view7.getParent();
                                    if (J(q(view9, true), n(view9, true)).f598a) {
                                        i = i3;
                                        obj = "android:fade:transitionAlpha";
                                        view2 = view;
                                        int id = view9.getId();
                                        if (view9.getParent() == null && id != -1) {
                                            viewGroup.findViewById(id);
                                        }
                                        yq1Var3 = yq1Var;
                                        view8 = view6;
                                        view3 = view2;
                                        f = 1.0f;
                                        z4 = false;
                                    } else {
                                        boolean z5 = xq1.f722a;
                                        Matrix matrix = new Matrix();
                                        matrix.setTranslate(-view9.getScrollX(), -view9.getScrollY());
                                        lv1 lv1Var = gv1.f198a;
                                        lv1Var.d0(view7, matrix);
                                        lv1Var.e0(viewGroup, matrix);
                                        RectF rectF = new RectF(0.0f, 0.0f, view7.getWidth(), view7.getHeight());
                                        matrix.mapRect(rectF);
                                        int round = Math.round(rectF.left);
                                        int round2 = Math.round(rectF.top);
                                        int round3 = Math.round(rectF.right);
                                        int round4 = Math.round(rectF.bottom);
                                        ImageView imageView = new ImageView(view7.getContext());
                                        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                                        if (xq1.f722a) {
                                            z2 = !view7.isAttachedToWindow();
                                            z3 = viewGroup.isAttachedToWindow();
                                        } else {
                                            z2 = false;
                                            z3 = false;
                                        }
                                        boolean z6 = xq1.b;
                                        if (!z6 || !z2) {
                                            view2 = view;
                                            viewGroup2 = null;
                                            i2 = 0;
                                        } else if (z3) {
                                            ViewGroup viewGroup3 = (ViewGroup) view7.getParent();
                                            int indexOfChild = viewGroup3.indexOfChild(view7);
                                            viewGroup.getOverlay().add(view7);
                                            viewGroup2 = viewGroup3;
                                            view2 = view;
                                            i2 = indexOfChild;
                                        } else {
                                            i = i3;
                                            obj = "android:fade:transitionAlpha";
                                            view2 = view;
                                            bitmap = null;
                                            if (bitmap != null) {
                                                imageView.setImageBitmap(bitmap);
                                            }
                                            imageView.measure(View.MeasureSpec.makeMeasureSpec(round3 - round, 1073741824), View.MeasureSpec.makeMeasureSpec(round4 - round2, 1073741824));
                                            imageView.layout(round, round2, round3, round4);
                                            yq1Var3 = yq1Var;
                                            view8 = imageView;
                                            view3 = view2;
                                            f = 1.0f;
                                            z4 = false;
                                        }
                                        i = i3;
                                        int round5 = Math.round(rectF.width());
                                        int round6 = Math.round(rectF.height());
                                        if (round5 <= 0 || round6 <= 0) {
                                            obj = "android:fade:transitionAlpha";
                                            bitmap = null;
                                        } else {
                                            obj = "android:fade:transitionAlpha";
                                            float min = Math.min(1.0f, 1048576.0f / (round5 * round6));
                                            int round7 = Math.round(round5 * min);
                                            int round8 = Math.round(round6 * min);
                                            matrix.postTranslate(-rectF.left, -rectF.top);
                                            matrix.postScale(min, min);
                                            if (xq1.c) {
                                                Picture picture = new Picture();
                                                Canvas beginRecording = picture.beginRecording(round7, round8);
                                                beginRecording.concat(matrix);
                                                view7.draw(beginRecording);
                                                picture.endRecording();
                                                bitmap = Bitmap.createBitmap(picture);
                                            } else {
                                                bitmap = Bitmap.createBitmap(round7, round8, Bitmap.Config.ARGB_8888);
                                                Canvas canvas = new Canvas(bitmap);
                                                canvas.concat(matrix);
                                                view7.draw(canvas);
                                            }
                                        }
                                        if (z6 && z2) {
                                            viewGroup.getOverlay().remove(view7);
                                            viewGroup2.addView(view7, i2);
                                        }
                                        if (bitmap != null) {
                                        }
                                        imageView.measure(View.MeasureSpec.makeMeasureSpec(round3 - round, 1073741824), View.MeasureSpec.makeMeasureSpec(round4 - round2, 1073741824));
                                        imageView.layout(round, round2, round3, round4);
                                        yq1Var3 = yq1Var;
                                        view8 = imageView;
                                        view3 = view2;
                                        f = 1.0f;
                                        z4 = false;
                                    }
                                }
                            }
                            i = i3;
                            obj = "android:fade:transitionAlpha";
                            view2 = view;
                            yq1Var3 = yq1Var;
                            view8 = view6;
                            view3 = view2;
                            f = 1.0f;
                            z4 = false;
                        }
                    } else if (i3 == 4 || view7 == view6) {
                        view = view6;
                        z = false;
                        view6 = null;
                        if (z) {
                        }
                        i = i3;
                        obj = "android:fade:transitionAlpha";
                        view2 = view;
                        yq1Var3 = yq1Var;
                        view8 = view6;
                        view3 = view2;
                        f = 1.0f;
                        z4 = false;
                    }
                    z = true;
                    view6 = null;
                    view = null;
                    if (z) {
                    }
                    i = i3;
                    obj = "android:fade:transitionAlpha";
                    view2 = view;
                    yq1Var3 = yq1Var;
                    view8 = view6;
                    view3 = view2;
                    f = 1.0f;
                    z4 = false;
                }
                HashMap hashMap = yq1Var3.f748a;
                if (view8 == null) {
                    Object obj2 = obj;
                    if (view3 != null) {
                        int visibility = view3.getVisibility();
                        lv1 lv1Var2 = gv1.f198a;
                        lv1Var2.Q(view3, 0);
                        lv1Var2.getClass();
                        Float f5 = (Float) hashMap.get(obj2);
                        ObjectAnimator I = I(view3, f5 != null ? f5.floatValue() : f, 0.0f);
                        if (I != null) {
                            sv1 sv1Var = new sv1(view3, i);
                            I.addListener(sv1Var);
                            I.addPauseListener(sv1Var);
                            a(sv1Var);
                        } else {
                            lv1Var2.Q(view3, visibility);
                        }
                        return I;
                    }
                    return null;
                }
                if (!z4) {
                    int[] iArr = (int[]) hashMap.get("android:visibility:screenLocation");
                    int i4 = iArr[0];
                    int i5 = iArr[1];
                    int[] iArr2 = new int[2];
                    viewGroup.getLocationOnScreen(iArr2);
                    view8.offsetLeftAndRight((i4 - iArr2[0]) - view8.getLeft());
                    view8.offsetTopAndBottom((i5 - iArr2[1]) - view8.getTop());
                    viewGroup.getOverlay().add(view8);
                }
                gv1.f198a.getClass();
                Float f6 = (Float) hashMap.get(obj);
                if (f6 != null) {
                    f3 = f6.floatValue();
                    f2 = 0.0f;
                    hf0Var = this;
                } else {
                    f2 = 0.0f;
                    hf0Var = this;
                    f3 = f;
                }
                ObjectAnimator I2 = hf0Var.I(view8, f3, f2);
                if (z4) {
                    return I2;
                }
                if (I2 == null) {
                    viewGroup.getOverlay().remove(view8);
                    return I2;
                }
                view7.setTag(R.id.save_overlay_view, view8);
                hf0Var.a(new rv1(hf0Var, viewGroup, view8, view7));
                return I2;
            }
        }
        return null;
    }

    @Override // a.rq1
    public final /* bridge */ /* synthetic */ String[] p() {
        return A;
    }

    @Override // a.rq1
    public final boolean r(yq1 yq1Var, yq1 yq1Var2) {
        if (yq1Var == null && yq1Var2 == null) {
            return false;
        }
        if (yq1Var != null && yq1Var2 != null && yq1Var2.f748a.containsKey("android:visibility:visibility") != yq1Var.f748a.containsKey("android:visibility:visibility")) {
            return false;
        }
        tv1 J = J(yq1Var, yq1Var2);
        if (J.f598a) {
            return J.c == 0 || J.d == 0;
        }
        return false;
    }
}
