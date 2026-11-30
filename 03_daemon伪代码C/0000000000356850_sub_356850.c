// sub_356850 at 0x356850, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_356850()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        x17 = sp - 0x60;
        if (x17 <= x16 /* unsigned */) {
label_356a54:
            stack_8[0] = x0; stack_8[1] = x1;
            stack_18[0] = x2; stack_18[1] = x3;
            sub_369b70(x0, x1, x2, x30, x4, w5);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18[0]; x3 = stack_18[1];
            x4 = stack_28;
            w5 = stack_30;
            continue;
        }
    }
label_356920:
    stack_20[0] = x0; stack_20[1] = x1;
    x3 = stack_108;
    x4 = *(void*)(x3 + 0x150);
    x4 -= 1;
    x5 = x3;
    x6 = sp + 0x78;
    *(void*)(x6)[0] = xzr; *(void*)(x6)[1] = xzr;
    *(void*)(x6 + 16)[0] = xzr; *(void*)(x6 + 16)[1] = xzr;
    *(void*)(x6 + 0x20)[0] = xzr; *(void*)(x6 + 0x20)[1] = xzr;
    *(void*)(x6 + 0x30)[0] = xzr; *(void*)(x6 + 0x30)[1] = xzr;
    *(void*)(x6 + 0x40)[0] = xzr; *(void*)(x6 + 0x40)[1] = xzr;
    *(void*)(x6 + 0x50)[0] = xzr; *(void*)(x6 + 0x50)[1] = xzr;
    x7 = sp + 0x78;
    x8 = sp + 0x20;
    0 = *(void*)(x8)[0]; 0 = *(void*)(x8)[1];
    *(void*)(x7)[0] = 0; *(void*)(x7)[1] = 0;
    0 = *(void*)(x8 + 0x20)[0]; 0 = *(void*)(x8 + 0x20)[1];
    *(void*)(x7 + 0x20)[0] = 0; *(void*)(x7 + 0x20)[1] = 0;
    x25 = *(void*)(x8 + 0x40);
    *(void*)(x7 + 0x40) = x25;
    stack_c0[0] = x3; stack_c0[1] = x4;
    w3 = stack_110;
    stack_d1 = w3;
    x0 = stack_e8;
    0 = *(void*)(x6)[0]; 0 = *(void*)(x6)[1];
    *(void*)(x0)[0] = 0; *(void*)(x0)[1] = 0;
    0 = *(void*)(x6 + 0x20)[0]; 0 = *(void*)(x6 + 0x20)[1];
    *(void*)(x0 + 0x20)[0] = 0; *(void*)(x0 + 0x20)[1] = 0;
    0 = *(void*)(x6 + 0x40)[0]; 0 = *(void*)(x6 + 0x40)[1];
    *(void*)(x0 + 0x40)[0] = 0; *(void*)(x0 + 0x40)[1] = 0;
    x3 = stack_30;
    x4 = stack_70;
    if (x4 != x3) {
label_3569d4:
        x3 = xzr;
    } else {
        x3 = stack_48;
        x6 = stack_68;
        if (x6 != x3) {
            goto label_3569d4;
        } else {
            x3 = *(void*)(x5 + 0x70);
            if (x4 != x3) {
                goto label_3569d4;
            } else {
                x3 = *(void*)(x5 + 0x68);
                __asm("cset x3, eq");
            }
        }
    }
    sub_356a80(x0, 1, x3);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_e0 = x30;
    stack_8 = x29;
    if (x28 == x4) {
        x6 = *(void*)(x28 + 0x30);
        x6 = *(void*)(x6 + 0xb8);
        if (x28 == x6) {
label_356a40:
            sub_365130("", 0x2c);
            goto label_356a54;
        }
    }
    xzr = x1 + 1;
    if (xzr != 0) {
        x6 = x2;
        x2 = x1;
        x1 = x6;
    } else {
        xzr = x2 + 1;
        if (xzr != 0) {
            x6 = x2;
            x2 = x1;
            x1 = x6;
        } else {
            x1 = *(void*)(x4 + 0x68);
            if (x1 == 0) {
                x1 = *(void*)(x4 + 0x38)[0]; x2 = *(void*)(x4 + 0x38)[1];
                x3 = *(void*)(x4 + 0x58);
            } else {
                x2 = *(void*)(x4 + 0x70);
                x3 = xzr;
            }
        }
    }
    stack_e8 = x0;
    stack_108 = x4;
    stack_110 = w5;
    stack_70 = x2;
    stack_68 = x1;
    x6 = sp + 0x20;
    *(void*)(x6)[0] = xzr; *(void*)(x6)[1] = xzr;
    *(void*)(x6 + 16)[0] = xzr; *(void*)(x6 + 16)[1] = xzr;
    *(void*)(x6 + 0x20)[0] = xzr; *(void*)(x6 + 0x20)[1] = xzr;
    *(void*)(x6 + 0x30)[0] = xzr; *(void*)(x6 + 0x30)[1] = xzr;
    *(void*)(x6 + 0x40) = xzr;
    stack_30 = x2;
    stack_40[0] = x3; stack_40[1] = x1;
    if (x2 == 0) {
        x1 = *(void*)(x1);
        stack_30 = x1;
        stack_40 = xzr;
    }
    x0 = sub_367bd0(stack_30);
    if (x0 == 0) {
        w0 = stack_110;
        if (((w0 >> 1) & 1) == 0) {
            x2 = stack_108;
            x27 = *(void*)(x2);
        }
        if ((w0 & 3) == 0) {
            sub_365130("pcowner diedterminated/setgroupscomplex128t.Kind == start-scan%s (%d/%d)kretprobe+uretprobe+tc/ingresstcx/egressclassifi...", 10);
            goto label_356a40;
        } else {
            x0 = stack_e8;
            *(void*)(x0)[0] = xzr; *(void*)(x0)[1] = xzr;
            *(void*)(x0 + 16)[0] = xzr; *(void*)(x0 + 16)[1] = xzr;
            *(void*)(x0 + 0x20)[0] = xzr; *(void*)(x0 + 0x20)[1] = xzr;
            *(void*)(x0 + 0x30)[0] = xzr; *(void*)(x0 + 0x30)[1] = xzr;
            *(void*)(x0 + 0x40)[0] = xzr; *(void*)(x0 + 0x40)[1] = xzr;
            *(void*)(x0 + 0x50)[0] = xzr; *(void*)(x0 + 0x50)[1] = xzr;
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        }
    } else {
        goto label_356920;
    }
}

