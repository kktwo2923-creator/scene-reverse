// sub_33fc40 at 0x33fc40, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_33fc40(int64_t x0, int64_t x1, int64_t x2)
{
    stack_70 = x30;
    stack_8 = x29;
    stack_78 = x0;
    stack_80 = x1;
    stack_88 = x2;
    stack_30 = x28;
    x3 = *(void*)(x28 + 0x30);
    x4 = *(void*)(x3 + 0x108);
    x4 += 1;
    *(void*)(x3 + 0x108) = w4;
    x3 = -0x522;
    *(void*)(x28 + 16) = x3;
    x3 = 1;
    *(void*)(x28 + 0xb7) = w3;
    x3 = *(void*)(x28 + 0x30);
    x4 = *(void*)(x3 + 0xd0);
    w4 = *(void*)(x4 + 0x14);
    *(void*)(x3 + 0x314) = w4;
    x3 = *(void*)(x28 + 0x30);
    x3 = *(void*)(x3 + 0xd0);
    x27 = *(void*)(x3);
    w4 = *(void*)(x3 + 0x3560);
    if (w4 != 0) {
        x0 += 0x390;
        sub_3699f0(x0, x1, x2, x3);
        x0 = stack_78;
        x1 = stack_80;
        x2 = stack_88;
        x3 = stack_38;
    }
    x4 = stack_30;
    x4 = *(void*)(x4 + 0x30);
    sub_33fbd0(x0, x1, x2, x3);
    x3 = stack_80;
    x0 = stack_30;
    *(void*)(x0 + 0x68) = x3;
    x4 = stack_78;
    x5 = stack_88;
    *(void*)(x0 + 0x70)[0] = x4; *(void*)(x0 + 0x70)[1] = x5;
    x6 = *(void*)(x0);
    if (x3 < x6 /* unsigned */) {
label_33fd04:
        x1 = &sub_340030;
        stack_58[0] = x1; stack_58[1] = x0;
        x0 = sp + 0x58;
        sub_3699f0(x0);
        x0 = stack_30;
        x3 = stack_80;
        x4 = stack_78;
        x5 = stack_88;
    } else {
        x6 = *(void*)(x0 + 8);
        if (x3 > x6 /* unsigned */) {
            goto label_33fd04;
        }
    }
    x6 = *(void*)(x0 + 0x78);
    if (x6 == 0) {
label_33fd40:
        x7 = *(void*)(x0 + 8);
        if (x7 < x6 /* unsigned */) {
label_33fd4c:
            x1 = &sub_33fff0;
            stack_58[0] = x1; stack_58[1] = x0;
            x0 = sp + 0x58;
            sub_3699f0(x0);
            x0 = stack_30;
            x3 = stack_80;
            x4 = stack_78;
            x5 = stack_88;
        }
    } else {
        x7 = *(void*)(x0);
        if (x7 > x6 /* unsigned */) {
            goto label_33fd4c;
        } else {
            goto label_33fd40;
        }
    }
    w6 = *(uint64_t*)0x6bd530;
    if (((w6 >> 0) & 1) != 0) {
        x0 = sub_3596d0();
        x3 = stack_80;
        x4 = stack_78;
        x5 = stack_88;
        x2 = x0;
        x0 = stack_30;
    } else {
        x1 = xzr;
        x2 = xzr;
    }
    stack_20 = x1;
    stack_28 = x2;
    if (x1 != 0) {
        x0 = &sub_33ffb0;
        stack_40 = x0;
        stack_48[0] = x2; stack_48[1] = x1;
        x0 = sp + 0x40;
        sub_3699f0(x0);
        sub_33fbd0(stack_78, stack_80, stack_88);
        x0 = stack_30;
        x1 = stack_20;
        x2 = stack_28;
        x3 = stack_80;
        x4 = stack_78;
        x5 = stack_88;
    }
    x6 += 0x688;
    w6 = *(uint64_t*)0x6bd688;
    __asm("ubfx x6, x6, #0x0, #0x8");
    if (w6 != 0) {
        x0 = &sub_33ff70;
        stack_40 = x0;
        stack_48[0] = x2; stack_48[1] = x1;
        x0 = sp + 0x40;
        sub_3699f0(x0);
        sub_33fbd0(stack_78, stack_80, stack_88);
        x0 = stack_30;
        x1 = stack_20;
        x2 = stack_28;
        x3 = stack_80;
        x4 = stack_78;
        x5 = stack_88;
    }
    x6 = *(void*)(x0 + 0x188);
    if (x6 != 0) {
label_33fea4:
        sub_339050(x0, 2, 3);
        x0 = stack_30;
        x1 = stack_20;
        x2 = stack_28;
        x3 = stack_80;
        x4 = stack_78;
        x5 = stack_88;
    } else {
        x6 = x0 + 0x90;
        w7 = *(uint64_t*)0x6e55b0;
        if (((w7 >> 0) & 1) == 0) {
            x7 = 2;
            x8 = 3;
            while (true) {
                __asm("ldaxr w27, [x6]");
                if (w27 != w7) {
                    break;
                } else {
                    __asm("stlxr w27, w8, [x6]");
                    if (x27 == 0) break;
                    continue;
                }
                break;
            }
            __asm("cset x9, eq");
        } else {
            x7 = 2;
            x8 = 3;
            __asm("sxtw x27, w7");
            __asm("casal w27, w8, [x6]");
            __asm("cset x9, eq");
        }
        if (((w9 >> 0) & 1) == 0) {
            goto label_33fea4;
        }
    }
    if (x1 != 0) {
        w1 = *(void*)(x2 + 0x350);
        if (w1 == 0) {
            x1 = x2 + 0x320;
            *(void*)(x1) = wzr;
        } else {
            x1 -= 1;
            *(void*)(x2 + 0x350) = w1;
        }
        x1 = *(void*)(x2 + 0x108);
        x6 = x1 - 1;
        *(void*)(x2 + 0x108) = w6;
        if (w1 == 1) {
            w1 = *(void*)(x28 + 0xb1);
            if (((w1 >> 0) & 1) != 0) {
                x1 = -0x522;
                *(void*)(x28 + 16) = x1;
            }
        }
    }
    x1 += 0x698;
    w1 = *(uint64_t*)0x6bd698;
    __asm("ubfx x1, x1, #0x0, #0x8");
    if (w1 != 0) {
        x0 += 0x20;
        sub_3699f0(x0);
        sub_33fbd0(stack_78, stack_80, stack_88);
        x0 = stack_30;
    }
    x0 = *(void*)(x0 + 0x30);
    x1 = *(void*)(x0 + 0x108);
    x1 -= 1;
    *(void*)(x0 + 0x108) = w1;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

