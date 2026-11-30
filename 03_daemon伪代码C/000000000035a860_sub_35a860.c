// sub_35a860 at 0x35a860, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_35a860()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_35aa3c:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18;
            continue;
        }
    }
label_35a98c:
    *(void*)(x4 + (x2 << 3)) = x3;
label_35a990:
    x0 = stack_60;
    x1 = stack_40;
    x2 = stack_88;
    x10 = stack_38;
label_35a9a0:
    x4 = *(void*)(x0 + 0xb8);
    if (x4 == 0) {
        x3 = 2;
        x4 = 1;
    } else {
        x4 = *(void*)(x4 + 0x68);
        if (x4 == 0) {
            x3 = 2;
            x4 = 1;
        } else {
            x3 = 3;
            x4 = 4;
        }
    }
    sub_358bc0(x0, x1, x3, x4);
    x4 = stack_88;
    x5 = 0x11e8;
    x5 = x4 + x5;
    x6 = stack_40;
    x6 &= 1;
    x7 = *(void*)(x5 + (x6 << 3));
    x7 += 1;
    *(void*)(x5 + (x6 << 3)) = x7;
    x3 = sp + 0x48;
    *(void*)(x3)[0] = xzr; *(void*)(x3)[1] = xzr;
    *(void*)(x3 + 16) = xzr;
    x4 = *(void*)(x4);
    stack_48 = x4;
    x4 = stack_38;
    stack_50[0] = x7; stack_50[1] = x4;
    x4 = 3;
    sub_358eb0(x0, x1, 12, x3, x4, x4);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_70 = x30;
    stack_8 = x29;
    stack_78 = x0;
    stack_88 = x2;
    stack_40 = x1;
    x27 = *(void*)(x2);
    x7 = 0x11d8;
    x7 = x2 + x7;
    x8 = -0x5555555555555555;
    __asm("umulh x9, x1, x8");
    x10 = x9 & -2;
    x9 = x10 + ((uint64_t)x9 >> 1);
    x9 = x1 - x9;
    x9 = x7 + (x9 << 2);
    x10 = *(void*)(x2 + 0x11f8);
    stack_38 = x10;
    x11 = -1;
    *(void*)(x2 + 0x11f8) = x11;
    w11 = *(void*)(x9);
    if (w11 == 0) {
        w11 = *(uint64_t*)0x6e55b0;
        if (((w11 >> 0) & 1) == 0) {
            x11 = 1;
            while (true) {
                __asm("ldaxr w27, [x9]");
                if (w27 != wzr) {
                    break;
                } else {
                    __asm("stlxr w27, w11, [x9]");
                    if (x27 == 0) break;
                    continue;
                }
                break;
            }
            __asm("cset x12, eq");
        } else {
            x11 = 1;
            w27 = wzr;
            __asm("casal w27, w11, [x9]");
            __asm("cset x12, eq");
        }
        if (((w12 >> 0) & 1) != 0) {
            x9 = 0x11e8;
            x9 = x2 + x9;
            xzr = x1 + 1;
            x11 = 4;
            __asm("csinc x11, x11, x1, eq");
            x13 = x11 & 1;
            *(void*)(x9 + (x13 << 3)) = xzr;
            __asm("umulh x8, x11, x8");
            x9 = x8 & -2;
            x8 = x9 + ((uint64_t)x8 >> 1);
            x8 = x11 - x8;
            x7 += (x8 << 2);
            *(void*)(x7) = wzr;
        }
        if (((w12 >> 0) & 1) != 0) {
            stack_60 = x0;
            x27 = *(void*)(x0);
            x27 = x2 + 0x1000;
            x7 = x0 + 0x328;
            x8 = x1 & 1;
            x7 += (x8 << 4);
            x0 = sub_35c160(x0, x1, xzr, *(void*)(x7), *(void*)(x2), 4, *(void*)(x27 + 0x201));
            if (x0 == 0) {
                goto label_35a990;
            } else {
                x4 = x0 + 0x328;
                x5 = x1 & 1;
                x4 += (x5 << 4);
                if (x2 >= 2 /* unsigned */) {
                    sub_36bea0();
                    goto label_35aa3c;
                } else {
                    goto label_35a98c;
                }
            }
        }
    }
    goto label_35a9a0;
}

