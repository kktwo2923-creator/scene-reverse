// sub_332c60 at 0x332c60, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_332c60()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        x17 = sp - 0x30;
        if (x17 <= x16 /* unsigned */) {
label_332e58:
            sub_369b70(w0, x1, x2, x30);
            x0 = stack_8;
            continue;
        }
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_b0 = x30;
    stack_8 = x29;
    x1 = *(void*)(x28 + 0x30);
    stack_98 = x1;
    *(void*)(x1 + 0x110) = w0;
    x2 = x1 + 0x524;
    stack_a0 = x2;
    w3 = *(void*)(x2);
    __asm("ubfx x3, x3, #0x0, #0x8");
    if (w3 != 0) {
        stack_b8 = w0;
        x0 = *(void*)(x1 + 0x520);
        *(void*)(x2) = wzr;
        *(void*)(x1 + 0x520) = wzr;
        sub_36c690(w0);
        x0 = stack_10;
        if (w0 != 0) {
label_332e44:
            sub_365130("", 12);
            goto label_332e58;
        } else {
            x0 = stack_b8;
            x1 = stack_98;
            x2 = stack_a0;
        }
    }
    if (w0 == 0) {
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        stack_78[0] = xzr; stack_78[1] = xzr;
        stack_88[0] = xzr; stack_88[1] = xzr;
        x2 = 0x3b9aca00;
        __asm("sdiv w2, w2, w0");
        __asm("sxtw x0, w0");
        x3 = 0x3b9aca00;
        __asm("sdiv x0, x3, x0");
        x4 = 0x44b82fa09b5a52cc;
        __asm("smulh x4, x0, x4");
        __asm("asr x4, x4, #0x1c");
        x4 -= ((int64_t)x0 >> 63);
        x0 = x4 * x3;
        x5 = *(void*)(x28 + 0x30);
        x6 = *(void*)(x5 + 0x668);
        x7 = 0x5f89e29b87429bd1;
        x6 -= x7;
        x7 = -0x18fc812e5f4bd725;
        x7 ^= x6;
        __asm("umulh x8, x6, x7");
        x7 = x6 * x7;
        x7 ^= x8;
        __asm("umull x2, w7, w2");
        __asm("lsr x2, x2, #0x20");
        x7 = x2 + 1;
        x8 = -0x768fa0bec94b5a68;
        __asm("umulh x7, x8, x7");
        __asm("lsr x7, x7, #0x1d");
        x2 = x7 * x3;
        x2 += 1;
        stack_88[0] = x7; stack_88[1] = x2;
        stack_78[0] = x4; stack_78[1] = x0;
        stack_34 = wzr;
        x0 = sp + 0x38;
        *(void*)(x0)[0] = xzr; *(void*)(x0)[1] = xzr;
        *(void*)(x0 + 16)[0] = xzr; *(void*)(x0 + 16)[1] = xzr;
        *(void*)(x0 + 0x20)[0] = xzr; *(void*)(x0 + 0x20)[1] = xzr;
        *(void*)(x0 + 0x30)[0] = xzr; *(void*)(x0 + 0x30)[1] = xzr;
        x2 = 0x40000001b;
        x1 = *(void*)(x1 + 0x40);
        stack_48 = w1;
        x1 = 3;
        stack_8 = w1;
        x1 = sp + 0x34;
        stack_10[0] = x0; stack_10[1] = x1;
        sub_36c650(x0, x1, x2, x3, x4, x5, x6);
        x0 = stack_20;
        if (w0 == 0) {
            x0 = stack_34;
            stack_8[0] = w0; stack_8[1] = wzr;
            x0 = sp + 0x78;
            stack_10[0] = x0; stack_10[1] = xzr;
            sub_36c670();
            x0 = stack_20;
            if (w0 != 0) {
                sub_365130("", 13);
                goto label_332e44;
            } else {
                x0 = stack_34;
                x1 = stack_98;
                *(void*)(x1 + 0x520) = w0;
                x0 = 1;
                x1 = stack_a0;
                *(void*)(x1) = w0;
                x29 = stack_8;
                x30 = stack_0;
                return x0;
            }
        } else {
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        }
    }
}

