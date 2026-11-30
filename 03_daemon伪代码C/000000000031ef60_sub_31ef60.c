// sub_31ef60 at 0x31ef60, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_31ef60()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        x17 = sp - 0x60;
        if (x17 <= x16 /* unsigned */) {
label_31f1a4:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            continue;
        }
    }
label_31eff8:
    x6 = x2 + x6;
    w8 = *(void*)(x6);
    x9 = x0 & 7;
    x10 = 1;
    __asm("lsl x9, x10, x9");
    x8 &= x9;
    __asm("ubfx x8, x8, #0x0, #0x8");
    if (w8 != 0) {
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        w8 = *(uint64_t*)0x6e65b0;
        if (((w8 >> 0) & 1) == 0) {
            while (true) {
                __asm("ldaxrb w10, [x6]");
                x8 = x10 | x9;
                __asm("stlxrb w27, w8, [x6]");
                if (x27 == 0) break;
            }
        } else {
            __asm("ldsetalb w9, w8, [x6]");
        }
        x6 = *(void*)(x1 + 0x840);
        x6 = x7 + x6;
        *(void*)(x1 + 0x840) = x6;
        x6 = *(uint64_t*)0x6e70cc;
        if (w6 > 1) {
            x6 = x1 + 0x858;
            __asm("sbfiz x5, x5, #0x3, #0x8");
            x5 += (x5 << 2);
            x5 = x6 + x5;
            x6 = *(void*)(x5 + 0x20);
            x6 += 1;
            *(void*)(x5 + 0x20) = x6;
        }
        x5 = x0 & 0x1fff;
        x5 = x7 * x5;
        sub_31f340(x4, x5, x7, x1);
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    }
    stack_e0 = x30;
    stack_8 = x29;
    x4 = x0 & -0x2000;
    x5 = 0x1f80;
    x2 = x4 + x5;
    w5 = *(void*)(x2 + 0x7f);
    if (((w5 >> 0) & 1) != 0) {
label_31f190:
        sub_365130("", 0x19);
        goto label_31f1a4;
    }
    __asm("ubfx x5, x5, #0x1, #0x7");
    __asm("sxtb x6, w5");
    if (x6 >= 0x44 /* unsigned */) {
label_31f188:
        sub_36bea0(0x44);
        goto label_31f190;
    }
    x7 += 0xa00;
    w7 = *(void*)(x7 + (x6 << 1));
    x8 = x2 + 0x3f;
    w9 = *(uint64_t*)0x6e55b0;
    if (((w9 >> 0) & 1) == 0) {
        while (true) {
            __asm("ldaxrb w9, [x8]");
            __asm("stlxrb w27, wzr, [x8]");
            if (x27 == 0) break;
        }
    } else {
        __asm("swpalb wzr, w9, [x8]");
    }
    __asm("ubfx x8, x9, #0x0, #0x8");
    if (w8 != 2) {
        stack_f0 = x1;
        stack_40 = x4;
        stack_3f = w5;
        x5 += 0x8a0;
        w5 = *(void*)(x5 + (x6 << 2));
        x6 = x5;
        __asm("ubfiz x5, x5, #0xd, #0x20");
        x5 -= (x6 << 8);
        __asm("lsr x1, x5, #0x20");
        x3 = sp + 0x48;
        *(void*)(x3)[0] = xzr; *(void*)(x3)[1] = xzr;
        *(void*)(x3 + 16)[0] = xzr; *(void*)(x3 + 16)[1] = xzr;
        *(void*)(x3 + 0x20)[0] = xzr; *(void*)(x3 + 0x20)[1] = xzr;
        *(void*)(x3 + 0x30)[0] = xzr; *(void*)(x3 + 0x30)[1] = xzr;
        *(void*)(x3 + 0x40)[0] = xzr; *(void*)(x3 + 0x40)[1] = xzr;
        *(void*)(x3 + 0x50)[0] = xzr; *(void*)(x3 + 0x50)[1] = xzr;
        *(void*)(x3 + 0x60)[0] = xzr; *(void*)(x3 + 0x60)[1] = xzr;
        *(void*)(x3 + 0x70)[0] = xzr; *(void*)(x3 + 0x70)[1] = xzr;
        x0 = sub_31f1c0(x4, x1, x2, x3, x4, x5, x6, x7);
        if (x0 == 0) {
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        } else {
            x3 = stack_f0;
            x5 = *(void*)(x3 + 0x840);
            x1 = stack_c8;
            x5 = x1 * x0;
            *(void*)(x3 + 0x840) = x5;
            x5 = *(uint64_t*)0x6e70cc;
            if (w5 > 1) {
                x5 = x3 + 0x858;
                w6 = stack_3f;
                __asm("sbfiz x6, x6, #0x3, #0x8");
                x6 += (x6 << 2);
                x5 = x6 + x5;
                x6 = *(void*)(x5 + 16);
                x6 += 1;
                *(void*)(x5 + 16) = x6;
                x6 = *(void*)(x5 + 0x18);
                x6 += x0;
                *(void*)(x5 + 0x18) = x6;
            }
            sub_31f4d0(stack_40, x1, stack_d0, x3, sp + 0x48);
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        }
    } else {
        x6 = x0 & 0x1fff;
        __asm("ubfx x6, x6, #0x3, #0xd");
        if (x6 >= 0x3f /* unsigned */) {
            sub_36bea0(0x3f);
            goto label_31f188;
        } else {
            goto label_31eff8;
        }
    }
}

