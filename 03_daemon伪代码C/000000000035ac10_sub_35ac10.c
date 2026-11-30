// sub_35ac10 at 0x35ac10, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_35ac10()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_35ad8c:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            continue;
        }
    }
label_35ad58:
    *(void*)(x6 + (x2 << 3)) = x3;
label_35ad5c:
    x0 = stack_50;
    x1 = stack_48;
    sub_358eb0(x0, x1, 0x12, xzr, xzr, xzr);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_60 = x30;
    stack_8 = x29;
    stack_68 = x0;
    x9 = *(void*)(x0 + 0xb8);
    if (x9 == 0) {
        x10 = xzr;
    } else {
        x10 = x9 + 0x198;
        x11 = -0x5555555555555555;
        __asm("umulh x11, x1, x11");
        x12 = x11 & -2;
        x11 = x12 + ((uint64_t)x11 >> 1);
        x11 = x1 - x11;
        x10 += (x11 << 2);
        w10 = *(void*)(x10);
        __asm("cset x10, eq");
    }
    if (((w10 >> 0) & 1) != 0) {
        x27 = *(void*)(x9);
        x10 = x9 + 0x198;
        x11 = -0x5555555555555555;
        __asm("umulh x12, x1, x11");
        x13 = x12 & -2;
        x12 = x13 + ((uint64_t)x12 >> 1);
        x12 = x1 - x12;
        x12 = x10 + (x12 << 2);
        w13 = *(uint64_t*)0x6e55b0;
        if (((w13 >> 0) & 1) == 0) {
            x13 = 1;
            while (true) {
                __asm("ldaxr w27, [x12]");
                if (w27 != wzr) {
                    break;
                } else {
                    __asm("stlxr w27, w13, [x12]");
                    if (x27 == 0) break;
                    continue;
                }
                break;
            }
            __asm("cset x14, eq");
        } else {
            x13 = 1;
            w27 = wzr;
            __asm("casal w27, w13, [x12]");
            __asm("cset x14, eq");
        }
        if (((w14 >> 0) & 1) != 0) {
            x12 = x9 + 0x1a8;
            xzr = x1 + 1;
            x13 = 4;
            __asm("csinc x13, x13, x1, eq");
            x15 = x13 & 1;
            *(void*)(x12 + (x15 << 3)) = xzr;
            __asm("umulh x11, x13, x11");
            x12 = x11 & -2;
            x11 = x12 + ((uint64_t)x11 >> 1);
            x11 = x13 - x11;
            x10 += (x11 << 2);
            *(void*)(x10) = wzr;
        }
        if (((w14 >> 0) & 1) != 0) {
            stack_48 = x1;
            stack_50 = x0;
            x9 = x0 + 0x328;
            x10 = x1 & 1;
            x9 += (x10 << 4);
            x8 = xzr;
            x0 = sub_35bf40(x0, x1, xzr, *(void*)(x9), *(void*)(x9 + 0x98), *(void*)(x0 + 0x40), 3, xzr);
            if (x0 == 0) {
                goto label_35ad5c;
            } else {
                x6 = x0 + 0x328;
                x7 = x1 & 1;
                x6 += (x7 << 4);
                if (x2 >= 2 /* unsigned */) {
                    sub_36bea0();
                    goto label_35ad8c;
                } else {
                    goto label_35ad58;
                }
            }
        }
    }
    sub_358eb0(x0, x1, 0x12, xzr, xzr, xzr);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

