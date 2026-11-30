// sub_2fb8a0 at 0x2fb8a0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_2fb8a0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        x17 = sp - 0x20;
        if (x17 <= x16 /* unsigned */) {
            stack_8[0] = x0; stack_8[1] = x1;
            stack_18[0] = x2; stack_18[1] = x3;
            stack_28[0] = x4; stack_28[1] = x5;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18[0]; x3 = stack_18[1];
            x4 = stack_28[0]; x5 = stack_28[1];
            continue;
        } else {
            break;
        }
        break;
    }
    stack_a0 = x30;
    stack_8 = x29;
    stack_a8 = x0;
    stack_b8 = x2;
    stack_b0 = x1;
    stack_c8 = x4;
    stack_c0 = x3;
    x27 = "/proc/self/cgroup";
    x3 = *(void*)(x27)[0]; x4 = *(void*)(x27)[1];
    x27 = sp + 0x5e;
    *(void*)(x27)[0] = x3; *(void*)(x27)[1] = x4;
    x3 = 0x70756f7267632f;
    sub_2f9cd0(sp + 0x5e, 0x80000, xzr, x3, x4, x5);
    if (x1 == 2) {
        x27 += 0xa70;
        x2 = *(void*)(x27)[0]; x3 = *(void*)(x27)[1];
        x0 = xzr;
        x1 = xzr;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        if (x1 != 0) {
            x27 += 0xac0;
            x2 = *(void*)(x27)[0]; x3 = *(void*)(x27)[1];
            x0 = xzr;
            x1 = xzr;
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        } else {
            x1 += 0x6c8;
            sub_2fa160(x0, x1, stack_a8, stack_b0, stack_b8, stack_c0, stack_c8, stack_d0);
            if (x2 == 0) {
                stack_78 = x0;
                x0 = 0x39;
                stack_8 = x0;
                x0 = stack_80;
                stack_10[0] = x0; stack_10[1] = xzr;
                stack_20[0] = xzr; stack_20[1] = xzr;
                stack_30[0] = xzr; stack_30[1] = xzr;
                sub_2f9e40(x0, x1);
                x0 = stack_78;
                x1 = stack_70;
                x2 = xzr;
                x3 = xzr;
                x29 = stack_8;
                x30 = stack_0;
                return x0;
            } else {
                x0 = 0x39;
                stack_8 = x0;
                x0 = stack_80;
                stack_10[0] = x0; stack_10[1] = xzr;
                stack_20[0] = xzr; stack_20[1] = xzr;
                stack_30[0] = xzr; stack_30[1] = xzr;
                sub_2f9e40(x0, x1, x2, x3);
                x0 = xzr;
                x1 = xzr;
                x2 = stack_88;
                x3 = stack_90;
                x29 = stack_8;
                x30 = stack_0;
                return x0;
            }
        }
    }
}

