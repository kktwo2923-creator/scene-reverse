// sub_358bc0 at 0x358bc0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_358bc0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_358e80:
            stack_8[0] = x0; stack_8[1] = x1;
            stack_19 = w3;
            sub_369b70(x0, x1, w2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            w2 = stack_18;
            w3 = stack_19;
            continue;
        }
    }
label_358e5c:
    *(void*)(x4 + (x2 << 3)) = x3;
label_358e60:
    x0 = stack_50;
    x1 = stack_48;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_60 = x30;
    stack_8 = x29;
    stack_68 = x0;
    x9 = *(void*)(x0 + 0xd0);
    if (x9 == 0) {
        x10 = xzr;
    } else {
        x10 = 0x11d8;
        x10 = x9 + x10;
        x11 = -0x5555555555555555;
        __asm("umulh x11, x1, x11");
        x12 = x11 & -2;
        x11 = x12 + ((uint64_t)x11 >> 1);
        x11 = x1 - x11;
        x10 += (x11 << 2);
        w10 = *(void*)(x10);
        __asm("cset x10, eq");
    }
    stack_48 = x1;
    stack_50 = x0;
    if (((w10 >> 0) & 1) == 0) {
        x13 = 1;
        x15 = 4;
    } else {
        x27 = *(void*)(x9);
        x10 = 0x11d8;
        x10 = x9 + x10;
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
        if (((w14 >> 0) & 1) == 0) {
            x15 = 4;
        } else {
            x12 = 0x11e8;
            x12 = x9 + x12;
            xzr = x1 + 1;
            x15 = 4;
            __asm("csinc x16, x15, x1, eq");
            x17 = x16 & 1;
            *(void*)(x12 + (x17 << 3)) = xzr;
            __asm("umulh x11, x11, x16");
            x12 = x11 & -2;
            x11 = x12 + ((uint64_t)x11 >> 1);
            x11 = x16 - x11;
            x10 += (x11 << 2);
            *(void*)(x10) = wzr;
        }
        if (((w14 >> 0) & 1) != 0) {
            stack_78 = w2;
            x27 = x9 + 0x1000;
            x7 = x0 + 0x328;
            x8 = x1 & 1;
            x7 += (x8 << 4);
            x7 = *(void*)(x7);
            x0 = sub_35c160(x0, x1, xzr, x7, *(void*)(x9), x3, *(void*)(x27 + 0x201));
            if (x0 == 0) {
label_358d24:
                x0 = stack_50;
                x1 = stack_48;
                w2 = stack_78;
                x13 = 1;
                x15 = 4;
            } else {
                x9 = x0 + 0x328;
                x10 = x1 & 1;
                x9 += (x10 << 4);
                if (x2 >= 2 /* unsigned */) {
label_358e78:
                    sub_36bea0();
                    goto label_358e80;
                } else {
                    *(void*)(x9 + (x2 << 3)) = x3;
                    goto label_358d24;
                }
            }
        }
    }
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
        x14 = x12 & -2;
        x12 = x14 + ((uint64_t)x12 >> 1);
        x12 = x1 - x12;
        x12 = x10 + (x12 << 2);
        w14 = *(uint64_t*)0x6e55b0;
        if (((w14 >> 0) & 1) == 0) {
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
            w27 = wzr;
            __asm("casal w27, w13, [x12]");
            __asm("cset x14, eq");
        }
        if (((w14 >> 0) & 1) != 0) {
            x12 = x9 + 0x1a8;
            xzr = x1 + 1;
            __asm("csinc x13, x15, x1, eq");
            x15 = x13 & 1;
            *(void*)(x12 + (x15 << 3)) = xzr;
            __asm("umulh x11, x11, x13");
            x12 = x11 & -2;
            x11 = x12 + ((uint64_t)x11 >> 1);
            x11 = x13 - x11;
            x10 += (x11 << 2);
            *(void*)(x10) = wzr;
        }
        if (((w14 >> 0) & 1) != 0) {
            x9 = x0 + 0x328;
            x10 = x1 & 1;
            x9 += (x10 << 4);
            x8 = xzr;
            x0 = sub_35bf40(x0, x1, xzr, *(void*)(x9), *(void*)(x9 + 0x98), *(void*)(x0 + 0x40), x2, *(void*)(x9 + 0xba));
            if (x0 == 0) {
                goto label_358e60;
            } else {
                x4 = x0 + 0x328;
                x5 = x1 & 1;
                x4 += (x5 << 4);
                if (x2 >= 2 /* unsigned */) {
                    sub_36bea0();
                    goto label_358e78;
                } else {
                    goto label_358e5c;
                }
            }
        }
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

